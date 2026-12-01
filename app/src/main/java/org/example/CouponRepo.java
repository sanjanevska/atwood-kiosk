package org.example;

import org.example.DatabaseConnector;
import java.sql.*;

public class CouponRepo {

    public static CouponModel findValidCoupon(String code) {
        String query = "SELECT * FROM Coupon WHERE code = ? AND is_active = TRUE " +
                       "AND (valid_from IS NULL OR valid_from <= CURDATE()) " +
                       "AND (valid_until IS NULL OR valid_until >= CURDATE())";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, code);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                CouponModel coupon = new CouponModel();
                coupon.setCode(rs.getString("code"));
                coupon.setDiscountPercent(rs.getDouble("discount_percent"));
                return coupon;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}

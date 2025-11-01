package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.Map;

/* renamed from: X.IxO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39941IxO {
    A03(2132025276, "AWAITING_PAYMENT", ServerW3CShippingAddressConstants.DEFAULT),
    A0E(2132025286, "PAID", ServerW3CShippingAddressConstants.DEFAULT),
    A0B(2132025284, "NEEDS_SHIPPING", ServerW3CShippingAddressConstants.DEFAULT),
    A0F(2132025288, "SHIPPED", ServerW3CShippingAddressConstants.DEFAULT),
    A04(2132025277, "CASH_ON_DELIVERY", ServerW3CShippingAddressConstants.DEFAULT),
    A05(2132025278, "COMPLETED", ServerW3CShippingAddressConstants.DEFAULT),
    A09(2132025282, "HOME_TOUR_SCHEDULED", "Rentals"),
    A08(2132025281, "HOME_TOUR_COMPLETED", "Rentals"),
    A0H(2132025290, "TEST_DRIVE_SCHEDULED", "Vehicles"),
    A0G(2132025289, "TEST_DRIVE_COMPLETED", "Vehicles"),
    A02(2132025275, "APPLICATION_RECEIVED", "Rentals"),
    A06(2132025279, "DEPOSIT_RECEIVED", "Rentals"),
    A0A(2132025283, "LEASE_SIGNED", "Rentals"),
    A0C(2132025285, "NOT_PURSUING", "Rentals"),
    A0D(2132025285, "NOT_PURSUING", "Vehicles"),
    A07(2132025280, "FOLLOW_UP_SCHEDULED", "Vehicles"),
    /* JADX INFO: Fake field, exist only in values array */
    EF282(2132025287, "SALE_PENDING", "Vehicles");

    public static final Map A00 = AnonymousClass001.A0w();
    public final String mLabelCategory;
    public final String mLabelType;
    public final int mStatusLabelId;

    static {
        for (EnumC39941IxO enumC39941IxO : values()) {
            A00.put(enumC39941IxO.mLabelType, enumC39941IxO);
        }
    }

    EnumC39941IxO(int i, String str, String str2) {
        this.mStatusLabelId = i;
        this.mLabelType = str;
        this.mLabelCategory = str2;
    }
}

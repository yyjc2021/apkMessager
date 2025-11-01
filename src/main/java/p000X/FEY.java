package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.ads.orderhistory.data.UserInboxOrderHistoryDataFetch;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEY extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;

    public FEY() {
        super("UserInboxOrderHistoryProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        String str = this.A00;
        if (str != null) {
            bundleA0G.putString("userId", str);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return UserInboxOrderHistoryDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEY fey = new FEY();
        ECF.A1J(context, fey);
        BitSet bitSetA16 = ECG.A16(1);
        fey.A00 = bundle.getString("userId");
        bitSetA16.set(0);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"userId"}, 1);
        return fey;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        return this == obj || ((obj instanceof FEY) && ((str = this.A00) == (str2 = ((FEY) obj).A00) || (str != null && str.equals(str2))));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A00;
        if (str != null) {
            sbA1D.append(" ");
            sbA1D.append("userId");
            sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA1D.append(str);
        }
        return sbA1D.toString();
    }
}

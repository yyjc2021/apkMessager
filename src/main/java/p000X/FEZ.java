package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.ads.orderhistory.data.ThreadOrderHistoryDataFetch;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEZ extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public FEZ() {
        super("ThreadOrderHistoryProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        String str = this.A00;
        if (str != null) {
            bundleA0G.putString("pageId", str);
        }
        String str2 = this.A01;
        if (str2 != null) {
            bundleA0G.putString("userId", str2);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return ThreadOrderHistoryDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEZ fez = new FEZ();
        ECF.A1J(context, fez);
        BitSet bitSetA16 = ECG.A16(2);
        fez.A00 = bundle.getString("pageId");
        bitSetA16.set(0);
        fez.A01 = bundle.getString("userId");
        bitSetA16.set(1);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"pageId", "userId"}, 2);
        return fez;
    }

    public boolean equals(Object obj) {
        FEZ fez;
        String str;
        String str2;
        String str3;
        String str4;
        return this == obj || ((obj instanceof FEZ) && (((str = this.A00) == (str2 = (fez = (FEZ) obj).A00) || (str != null && str.equals(str2))) && ((str3 = this.A01) == (str4 = fez.A01) || (str3 != null && str3.equals(str4)))));
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A00;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("pageId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        String str2 = this.A01;
        if (str2 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("userId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2, sbA1D);
        }
        return sbA1D.toString();
    }
}

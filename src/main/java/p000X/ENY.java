package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.bloks.messenger.hosting.screens.MSGBloksScreenDataFetch;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.BitSet;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class ENY extends C4N1 {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashMap A03;

    public ENY() {
        super("MSGBloksScreenProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return AbstractC93744aC.A03(this.A01, this.A02);
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        String str = this.A01;
        if (str != null) {
            bundleA0G.putString("appId", str);
        }
        bundleA0G.putLong("cacheTtl", this.A00);
        String str2 = this.A02;
        if (str2 != null) {
            bundleA0G.putString("dataCacheKey", str2);
        }
        HashMap map = this.A03;
        if (map != null) {
            bundleA0G.putSerializable("params", map);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return MSGBloksScreenDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        ENY eny = new ENY();
        ECF.A1J(context, eny);
        BitSet bitSetA16 = ECG.A16(2);
        eny.A01 = bundle.getString("appId");
        bitSetA16.set(0);
        eny.A00 = bundle.getLong("cacheTtl");
        eny.A02 = bundle.getString("dataCacheKey");
        bitSetA16.set(1);
        eny.A03 = (HashMap) bundle.getSerializable("params");
        AbstractC120205lZ.A00(bitSetA16, new String[]{"appId", "dataCacheKey"}, 2);
        return eny;
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        ENY eny = (ENY) c4n1;
        this.A00 = eny.A00;
        this.A03 = eny.A03;
    }

    public boolean equals(Object obj) {
        ENY eny;
        String str;
        String str2;
        String str3;
        String str4;
        return this == obj || ((obj instanceof ENY) && (((str = this.A01) == (str2 = (eny = (ENY) obj).A01) || (str != null && str.equals(str2))) && ((str3 = this.A02) == (str4 = eny.A02) || (str3 != null && str3.equals(str4)))));
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A02);
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A01;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("appId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("cacheTtl");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A00);
        String str2 = this.A02;
        if (str2 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("dataCacheKey", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2, sbA1D);
        }
        HashMap map = this.A03;
        if (map != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(map, "params", sbA1D);
        }
        return sbA1D.toString();
    }
}

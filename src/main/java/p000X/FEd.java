package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.bloks.facebook.data.BloksActionDataFetch;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class FEd extends C4N1 {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashMap A04;

    public FEd() {
        super("BloksActionProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{this.A02, this.A04, this.A03});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        String str = this.A02;
        if (str != null) {
            bundleA0G.putString("appId", str);
        }
        HashMap map = this.A04;
        if (map != null) {
            bundleA0G.putSerializable("params", map);
        }
        bundleA0G.putLong("secondsCacheIsValidFor", this.A00);
        bundleA0G.putLong("secondsUnderWhichToOnlyServeCache", this.A01);
        String str2 = this.A03;
        if (str2 != null) {
            bundleA0G.putString("versionId", str2);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return BloksActionDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEd fEd = new FEd();
        ECF.A1J(context, fEd);
        BitSet bitSetA16 = ECG.A16(2);
        fEd.A02 = bundle.getString("appId");
        bitSetA16.set(0);
        fEd.A04 = (HashMap) bundle.getSerializable("params");
        fEd.A00 = bundle.getLong("secondsCacheIsValidFor");
        fEd.A01 = bundle.getLong("secondsUnderWhichToOnlyServeCache");
        fEd.A03 = bundle.getString("versionId");
        bitSetA16.set(1);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"appId", "versionId"}, 2);
        return fEd;
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        FEd fEd = (FEd) c4n1;
        this.A00 = fEd.A00;
        this.A01 = fEd.A01;
    }

    public boolean equals(Object obj) {
        FEd fEd;
        String str;
        String str2;
        HashMap map;
        HashMap map2;
        if (this != obj) {
            if (!(obj instanceof FEd) || (((str = this.A02) != (str2 = (fEd = (FEd) obj).A02) && (str == null || !str.equals(str2))) || ((map = this.A04) != (map2 = fEd.A04) && (map == null || !map.equals(map2))))) {
                return false;
            }
            String str3 = this.A03;
            String str4 = fEd.A03;
            if (str3 != str4 && (str3 == null || !str3.equals(str4))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A04, this.A03});
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A02;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("appId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        HashMap map = this.A04;
        if (map != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(map, "params", sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("secondsCacheIsValidFor");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A00);
        sbA1D.append(" ");
        sbA1D.append("secondsUnderWhichToOnlyServeCache");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A01);
        String str2 = this.A03;
        if (str2 != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("versionId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str2, sbA1D);
        }
        return sbA1D.toString();
    }
}

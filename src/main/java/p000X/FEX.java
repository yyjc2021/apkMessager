package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.dogfoodingassistant.bottomsheet.DogfoodingAssistantSessionDataFetch;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEX extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;

    public FEX() {
        super("DogfoodingAssistantSessionProps");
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
            bundleA0G.putString("sessionId", str);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return DogfoodingAssistantSessionDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEX fex = new FEX();
        ECF.A1J(context, fex);
        BitSet bitSetA16 = ECG.A16(1);
        fex.A00 = bundle.getString("sessionId");
        bitSetA16.set(0);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"sessionId"}, 1);
        return fex;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        return this == obj || ((obj instanceof FEX) && ((str = this.A00) == (str2 = ((FEX) obj).A00) || (str != null && str.equals(str2))));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        String str = this.A00;
        if (str != null) {
            sbA1D.append(" ");
            sbA1D.append("sessionId");
            sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA1D.append(str);
        }
        return sbA1D.toString();
    }
}

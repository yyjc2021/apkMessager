package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.games.extension.discovery.components.GamesDiscoveryDataFetch;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEb extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A01;

    public FEb() {
        super("GamesDiscoveryProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(AbstractC93744aC.A1a(this.A01));
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("isInternalListEnabled", this.A01);
        String str = this.A00;
        if (str != null) {
            bundleA0G.putString("threadId", str);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return GamesDiscoveryDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEb fEb = new FEb();
        ECF.A1J(context, fEb);
        BitSet bitSetA16 = ECG.A16(1);
        fEb.A01 = bundle.getBoolean("isInternalListEnabled");
        bitSetA16.set(0);
        fEb.A00 = bundle.getString("threadId");
        AbstractC120205lZ.A00(bitSetA16, new String[]{"isInternalListEnabled"}, 1);
        return fEb;
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        this.A00 = ((FEb) c4n1).A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof FEb) && this.A01 == ((FEb) obj).A01);
    }

    public int hashCode() {
        return Arrays.hashCode(AbstractC93744aC.A1a(this.A01));
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        sbA1D.append(" ");
        sbA1D.append("isInternalListEnabled");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A01);
        String str = this.A00;
        if (str != null) {
            sbA1D.append(" ");
            AnonymousClass001.A1F("threadId", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, str, sbA1D);
        }
        return sbA1D.toString();
    }
}

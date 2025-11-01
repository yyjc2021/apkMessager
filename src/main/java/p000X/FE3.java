package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.media.resharehub.p053ui.ReshareHubDataFetch;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

/* loaded from: classes7.dex */
public final class FE3 extends AbstractC120455m1 {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReshareHubTabModel A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public FE3() {
        super("ReshareHubProps");
        ((AbstractC120455m1) this).A00 = -1;
    }

    public static FE3 A01(Context context, Bundle bundle) {
        FE3 fe3 = new FE3();
        ECF.A1J(context, fe3);
        if (bundle.containsKey("colorScheme")) {
            fe3.A02 = (MigColorScheme) bundle.getParcelable("colorScheme");
        }
        fe3.A00 = bundle.getInt("gridColumnNum");
        if (bundle.containsKey("tabModel")) {
            fe3.A01 = (ReshareHubTabModel) bundle.getParcelable("tabModel");
        }
        return fe3;
    }

    @Override // p000X.C4N1
    public long A04() {
        return ECK.A00();
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        MigColorScheme migColorScheme = this.A02;
        if (migColorScheme != null) {
            bundleA0G.putParcelable("colorScheme", migColorScheme);
        }
        bundleA0G.putInt("gridColumnNum", this.A00);
        ReshareHubTabModel reshareHubTabModel = this.A01;
        if (reshareHubTabModel != null) {
            bundleA0G.putParcelable("tabModel", reshareHubTabModel);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return ReshareHubDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        FE3 fe3 = (FE3) c4n1;
        this.A02 = fe3.A02;
        this.A00 = fe3.A00;
        this.A01 = fe3.A01;
    }

    @Override // p000X.AbstractC120455m1
    public long A0B() {
        return ECK.A00();
    }

    @Override // p000X.AbstractC120455m1
    public AbstractC49534NqB A0C(C46135Lrp c46135Lrp) {
        return FDw.create(c46135Lrp, this);
    }

    @Override // p000X.AbstractC120455m1
    public /* bridge */ /* synthetic */ AbstractC120455m1 A0D(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof FE3);
    }

    public int hashCode() {
        return ECK.A00();
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        MigColorScheme migColorScheme = this.A02;
        if (migColorScheme != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(migColorScheme, "colorScheme", sbA1D);
        }
        sbA1D.append(" ");
        sbA1D.append("gridColumnNum");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A00);
        ReshareHubTabModel reshareHubTabModel = this.A01;
        if (reshareHubTabModel != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(reshareHubTabModel, "tabModel", sbA1D);
        }
        return sbA1D.toString();
    }
}

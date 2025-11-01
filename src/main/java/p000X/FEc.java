package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.nativepagereply.contactstab.data.PageContactsDataFetch;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEc extends C4N1 {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    public FEc() {
        super("PageContactsProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(AnonymousClass001.A1Z(this.A00));
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("limit", this.A00);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            bundleA0G.putParcelable("pageFbUserSession", fbUserSession);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return PageContactsDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        FEc fEc = new FEc();
        ECF.A1J(context, fEc);
        String[] strArr = {"limit"};
        BitSet bitSetA16 = ECG.A16(1);
        fEc.A00 = bundle.getInt("limit");
        bitSetA16.set(0);
        if (bundle.containsKey("pageFbUserSession")) {
            fEc.A01 = (FbUserSession) bundle.getParcelable("pageFbUserSession");
        }
        AbstractC120205lZ.A00(bitSetA16, strArr, 1);
        return fEc;
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        this.A01 = ((FEc) c4n1).A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof FEc) && this.A00 == ((FEc) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1Z(this.A00));
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        sbA1D.append(" ");
        sbA1D.append("limit");
        sbA1D.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
        sbA1D.append(this.A00);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(fbUserSession, "pageFbUserSession", sbA1D);
        }
        return sbA1D.toString();
    }
}

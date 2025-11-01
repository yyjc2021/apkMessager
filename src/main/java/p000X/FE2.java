package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.nativepagereply.privatereply.commenttab.data.PrivateReplyCommentsDataFetch;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FE2 extends AbstractC120455m1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public FE2() {
        super("PrivateReplyCommentsProps");
        ((AbstractC120455m1) this).A00 = -1;
    }

    public static FE2 A01(Context context, Bundle bundle) {
        FE2 fe2 = new FE2();
        ECF.A1J(context, fe2);
        String[] strArr = {"fbUserSession"};
        BitSet bitSetA16 = ECG.A16(1);
        if (bundle.containsKey("colorScheme")) {
            fe2.A01 = (MigColorScheme) bundle.getParcelable("colorScheme");
        }
        if (bundle.containsKey("fbUserSession")) {
            fe2.A00 = (FbUserSession) bundle.getParcelable("fbUserSession");
            bitSetA16.set(0);
        }
        FEP.A01(bitSetA16, strArr, 1);
        return fe2;
    }

    @Override // p000X.C4N1
    public long A04() {
        return ECK.A00();
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        MigColorScheme migColorScheme = this.A01;
        if (migColorScheme != null) {
            bundleA0G.putParcelable("colorScheme", migColorScheme);
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            bundleA0G.putParcelable("fbUserSession", fbUserSession);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return PrivateReplyCommentsDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        FE2 fe2 = (FE2) c4n1;
        this.A01 = fe2.A01;
        this.A00 = fe2.A00;
    }

    @Override // p000X.AbstractC120455m1
    public long A0B() {
        return ECK.A00();
    }

    @Override // p000X.AbstractC120455m1
    public AbstractC49534NqB A0C(C46135Lrp c46135Lrp) {
        return C32384FDy.create(c46135Lrp, this);
    }

    @Override // p000X.AbstractC120455m1
    public /* bridge */ /* synthetic */ AbstractC120455m1 A0D(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof FE2);
    }

    public int hashCode() {
        return ECK.A00();
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        MigColorScheme migColorScheme = this.A01;
        if (migColorScheme != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(migColorScheme, "colorScheme", sbA1D);
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(fbUserSession, "fbUserSession", sbA1D);
        }
        return sbA1D.toString();
    }
}

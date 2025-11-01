package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.oxygen.preloads.integration.install.m4a.activity.Fb4aUnifiedInstallActivity;
import com.facebook.oxygen.preloads.integration.install.profile.ProfileData;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32226F6f extends C7TL {
    public Context A00;
    public Bundle A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC36428HSi A05;

    @Override // p000X.C7TL
    public boolean A01() {
        if (!((C111455Kn) C273418w.A0D(this.A03)).A08() || !((C111455Kn) C273418w.A0D(this.A03)).A09() || !this.A05.BYS()) {
            return false;
        }
        ((C111455Kn) C273418w.A0D(this.A03)).A06(this.A00, "com.facebook.katana");
        return true;
    }

    @Override // p000X.C7TL
    public boolean A02(Bundle bundle, FbUserSession fbUserSession, C34415GQg c34415GQg) throws IllegalAccessException, IllegalArgumentException {
        Integer num;
        Parcelable.Creator creator;
        C24750yX.A0G(bundle, 2);
        G1F g1f = (G1F) C273418w.A0D(this.A04);
        InterfaceC36428HSi interfaceC36428HSi = this.A05;
        C24750yX.A0G(interfaceC36428HSi, 2);
        Context context = g1f.A00;
        if (!GLz.A02(context) || !GLz.A01(context) || !interfaceC36428HSi.BYT()) {
            return false;
        }
        if (interfaceC36428HSi.BYR()) {
            num = C0RG.A00;
        } else if (interfaceC36428HSi.BYV()) {
            num = C0RG.A01;
        } else if (interfaceC36428HSi.BYU()) {
            num = C0RG.A0C;
        } else if (interfaceC36428HSi.D8q()) {
            num = C0RG.A0N;
        } else {
            if (!interfaceC36428HSi.D8d()) {
                Context context2 = g1f.A00;
                C34403GPs c34403GPs = new C34403GPs();
                c34403GPs.A00 = context2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34403GPs.A05 = "com.facebook.katana";
                return G1F.A00(fbUserSession, interfaceC36428HSi, g1f, c34415GQg, c34403GPs, "com.facebook.katana");
            }
            num = C0RG.A0Y;
        }
        Context context3 = g1f.A00;
        boolean zD8c = interfaceC36428HSi.D8c();
        C24750yX.A0G(context3, 1);
        C24750yX.A0G(num, 4);
        Intent intentA0E = C18N.A0E(context3, Fb4aUnifiedInstallActivity.class);
        intentA0E.addFlags(Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION);
        intentA0E.addFlags(65536);
        intentA0E.putExtra("utm", c34415GQg.A02());
        intentA0E.putExtra(C18M.A00(241), AbstractC26540CfO.A00(num));
        intentA0E.putExtra(AbstractC22351AkC.A00(740), zD8c);
        Object obj = ProfileData.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC22361AkM.A0i(ProfileData.class);
        }
        intentA0E.putExtra("profile_data", (Parcelable) AbstractC08260Ek.A01(creator, bundle.getParcelable("profile_data"), ProfileData.class));
        AbstractC10200Or.A08(context3, intentA0E);
        return true;
    }
}

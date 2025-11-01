package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;

/* renamed from: X.CxK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27551CxK {
    public final Context A00;
    public final FbUserSession A01;
    public final C4EB A02;
    public final ThreadKey A03;
    public final FNA A04;
    public final EnumC32502FMu A05;
    public final E8M A06;
    public final RestrictUserBottomSheetUserModel A07;
    public final Long A08;

    public C27551CxK(Context context, FbUserSession fbUserSession, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, E8M e8m, RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel, Long l) {
        AbstractC165637oT.A1P(context, fbUserSession, fna);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = restrictUserBottomSheetUserModel;
        this.A04 = fna;
        this.A05 = enumC32502FMu;
        this.A03 = threadKey;
        this.A08 = l;
        this.A06 = e8m;
        C1Dq c1DqA00 = C1Dq.A00(C28231Dh.A01(context, 65619));
        c1DqA00.A05(new C28352DVv(this, 9), "com.facebook.messaging.wellbeing.selfremediation.restrict.common.broadcast.RESTRICT_STATUS_UPDATED");
        this.A02 = c1DqA00.A02();
    }

    public final void A00(C0X0 c0x0, InterfaceC875145m interfaceC875145m) {
        C271918d c271918dA00 = C271918d.A00(82146);
        RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = this.A07;
        User user = restrictUserBottomSheetUserModel.A01;
        if (user != null) {
            c271918dA00.get();
            FbUserSession fbUserSession = this.A01;
            if (!user.A0r.A00(66)) {
                if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC22356AkH.A0a(C28061Ce.A01, AbstractC28041Cc.A0B.A06("restrict/").A06("restrict_nux_shown"), fbUserSession), false)) {
                    C28231DRd c28231DRd = new C28231DRd(this, 0);
                    C271918d c271918dA002 = C271918d.A00(82147);
                    if (interfaceC875145m != null) {
                        c271918dA002.get();
                        if (interfaceC875145m.Baj()) {
                            RestrictNuxFragment restrictNuxFragmentA00 = Cf8.A00(user);
                            restrictNuxFragmentA00.A00 = c28231DRd;
                            AbstractC22352AkD.A17(restrictNuxFragmentA00, interfaceC875145m, "restrict_nux_fragment");
                            return;
                        }
                        return;
                    }
                    if (c0x0 != null) {
                        c271918dA002.get();
                        RestrictNuxFragment restrictNuxFragmentA002 = Cf8.A00(user);
                        restrictNuxFragmentA002.A00 = c28231DRd;
                        restrictNuxFragmentA002.A0x(c0x0, "restrict_nux_fragment");
                        return;
                    }
                    return;
                }
            }
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        FNA fna = this.A04;
        EnumC32502FMu enumC32502FMu = this.A05;
        Cf6.A00(c0x0, interfaceC875145m, this.A03, fna, enumC32502FMu, this.A06, restrictUserBottomSheetUserModel, this.A08);
    }
}

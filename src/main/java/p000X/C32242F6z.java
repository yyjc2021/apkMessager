package p000X;

import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.F6z */
/* loaded from: classes7.dex */
public final class C32242F6z extends AEU implements CallerContextable {
    public static final CallerContext A01 = CallerContext.A06(C32242F6z.class);
    public static final String __redex_internal_original_name = "HolidayCardStyleRenderer";
    public final C0NH A00 = C18O.A0D();

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        FFb fFb = new FFb(viewGroup.getContext());
        fFb.A03 = (C5R1) C272118f.A01(66644);
        fFb.A0E(C01932._name_removed__res_0x7f1e0283);
        fFb.A02 = (FbDraweeView) AbstractC07540Bh.A02(fFb, R.id._name_removed__res_0x7f0b09eb);
        C32237F6u c32237F6u = new C32237F6u(fFb);
        c32237F6u.A00 = fFb.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32237F6u;
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        C32237F6u c32237F6u = (C32237F6u) jo0;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null) {
            this.A00.DBR(AnonymousClass001.A0Y(this), "Error parsing XMA.");
            return;
        }
        FFb fFb = (FFb) ((JO0) c32237F6u).A00;
        fFb.A00 = AbstractC165607oQ.A04(c119085j7A0x);
        fFb.A01 = AbstractC165607oQ.A05(c119085j7A0x);
        String strA15 = AbstractC165607oQ.A15(c119085j7A0x);
        if (strA15 != null) {
            FbDraweeView fbDraweeView = c32237F6u.A00;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA15);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fbDraweeView.A08(uriA04, A01);
        }
    }
}

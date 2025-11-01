package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DRr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28245DRr implements E8O {
    public final /* synthetic */ ActiveSessionsDetailMenuFragment A00;

    public C28245DRr(ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment) {
        this.A00 = activeSessionsDetailMenuFragment;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
        ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment = this.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29965E3g.A00(activeSessionsDetailMenuFragment, 19));
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        C28u c28u = C28u.CENTER;
        c2ggA05.A1o(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c2ggA05.A23(anonymousClass277, enumC45451zD.sizeRes);
        c2ggA05.A0R();
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A1r, c45761zkA0O);
        AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
        c2ggA05.A1a(c49332FjA0b);
        anonymousClass273A01.A2P(AbstractC165617oR.A0C(c2ggA05));
        CharSequence charSequenceA0K = c41681s6.A0K(activeSessionsDetailMenuFragment.A01 ? 2132030661 : 2132030654);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61692qy.A01(null, C0RG.A00, c28u, zA0Q ? 1 : 0), C0RG.A0F, 0, AbstractC165627oS.A0B()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q, false, zA0Q, false, false, false, false));
        anonymousClass273A01.A2V();
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A0a(56.0f);
        AbstractC93744aC.A1D(anonymousClass273A01, enumC45451zD);
        return anonymousClass273A01.A00;
    }
}

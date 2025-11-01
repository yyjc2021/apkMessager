package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.secrettypes.SecretString;

/* renamed from: X.8bn */
/* loaded from: classes5.dex */
public final class C179288bn implements InterfaceC22171Agz {
    public final C273418w A03 = C273518x.A00(16710);
    public final C273418w A02 = C273518x.A00(65663);
    public final C273418w A01 = C273318u.A00(68087);
    public final C273418w A00 = C273518x.A00(68133);

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) throws Resources.NotFoundException {
        C24750yX.A0G(c41681s6, 0);
        C18P.A1J(fbUserSession, interfaceC187048r6);
        FbUserSession fbUserSession2 = ((GE2) C1C7.A02(null, fbUserSession, 67625)).A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1641));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C62112rg.A03(new C9BJ(), c62112rgA0A, fbUserSession2);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1t(AnonymousClass277.LEFT, 60.0f);
        c26uA01.A1t(AnonymousClass277.RIGHT, 80.0f);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2R(C28u.FLEX_START);
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_START);
        int iCsG = interfaceC187048r6.B0P().CsG(EnumC45781zm.A0N);
        Drawable drawableA0A = AbstractC165617oR.A0D(this.A03).A0A(EnumC34131dQ.A28, iCsG);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(iCsG);
        c2ggA05.A2T(drawableA0A);
        c2ggA05.A2U(ImageView.ScaleType.FIT_END);
        c2ggA05.A0p(20.0f);
        c2ggA05.A0a(20.0f);
        anonymousClass273A01.A2P(AbstractC165617oR.A0C(c2ggA05));
        String string = AbstractC165607oQ.A09(c41681s6).getString(2132022542);
        C29T c29t = C29T.A04;
        anonymousClass273A01.A2P(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, c29t, AbstractC93734aB.A0m(interfaceC187048r6), null, string, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        String str;
        ThreadKey threadKey;
        SecretString secretStringA0F;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        if (!c181488gO.A0a) {
            Message message = c181488gO.A03;
            if (message == null || (secretStringA0F = message.A0F()) == null || (str = secretStringA0F.A00) == null) {
                str = "";
            }
            if (str.length() >= 15) {
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A02.A00.get();
                C28051Cd c28051Cd = C23A.A0F;
                C24750yX.A0D(c28051Cd);
                if (!fbSharedPreferences.Ac7(c28051Cd, false)) {
                    C179388bx c179388bx = (C179388bx) this.A01.A00.get();
                    C24750yX.A0B(message);
                    if (c179388bx.A00(fbUserSession, message)) {
                        C273418w.A0G(this.A00);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (!C24750yX.areEqual((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey), "272444046603812")) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}

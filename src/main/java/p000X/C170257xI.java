package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7xI */
/* loaded from: classes5.dex */
public final class C170257xI implements InterfaceC22237AiH {
    public boolean A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C143036mS A05;
    public final ThreadKey A06;
    public final C4H5 A07;
    public final InterfaceC90084Ig A08;
    public final FbUserSession A09;

    public C170257xI(Context context, FbUserSession fbUserSession, C143036mS c143036mS, ThreadKey threadKey, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(c143036mS, 6);
        this.A09 = fbUserSession;
        this.A01 = context;
        this.A06 = threadKey;
        this.A07 = c4h5;
        this.A08 = interfaceC90084Ig;
        this.A05 = c143036mS;
        this.A02 = C273518x.A00(68555);
        this.A04 = C273518x.A00(83159);
        this.A03 = C273318u.A00(67407);
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ int B2p(Context context, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC188538ue.A00(context, this, interfaceC22182AhB, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22237AiH
    public CharSequence B2u(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        boolean zA0U = C24750yX.A0U(fbUserSession, interfaceC21908AcS);
        Context context = this.A01;
        String strA0t = C18N.A0t(context, 2132026579);
        String strA0t2 = C18N.A0t(context, 2132026580);
        SpannableString spannableString = new SpannableString(AbstractC165617oR.A0s(context, strA0t, strA0t2, 2132026581));
        C9W7 c9w7 = new C9W7(fbUserSession, this, interfaceC21908AcS, context.getString(2132026581));
        int iA08 = AbstractC18130li.A08(spannableString, strA0t2, zA0U ? 1 : 0, zA0U);
        spannableString.setSpan(c9w7, iA08, strA0t2.length() + iA08, 33);
        return spannableString;
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C170307xN c170307xN = (C170307xN) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C170307xN.A01);
        return c170307xN != null && c170307xN.A00;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ boolean BZD() {
        return false;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
        if (this.A00) {
            return;
        }
        A0R a0r = (A0R) C273418w.A0D(this.A03);
        ThreadKey threadKey = this.A06;
        Long lA0j = AbstractC165617oR.A0j(threadKey);
        C2M9 c2m9 = threadKey.A06;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0r.A00), "messaging_ai_agent_interactions");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, "view_name", 8);
            c62112rgA0A.A0H("action_type");
            c62112rgA0A.A7f("selected_item", "meta_ai_intent_detection_long_press_mustache_text");
            AbstractC93734aB.A1K(c2m9 != null ? A0R.A00(c2m9) : null, c62112rgA0A);
            AbstractC165617oR.A13(c62112rgA0A, lA0j != null ? lA0j.toString() : null);
        }
        C22551AnW c22551AnW = (C22551AnW) C273418w.A0D(this.A04);
        int iA04 = c22551AnW.A04();
        C22551AnW.A03(c22551AnW);
        String strA0k = C18O.A0k(C1CO.A03(), 72904205107528029L);
        C22551AnW.A03(c22551AnW);
        String strA0k2 = C18O.A0k(C1CO.A03(), 72904205107724639L);
        C48c c48cEdit = C22551AnW.A01(c22551AnW).edit();
        c48cEdit.Ck8(C22551AnW.A02(c22551AnW).A00(strA0k), iA04 + 1);
        c48cEdit.CkB(C22551AnW.A02(c22551AnW).A00(strA0k2), System.currentTimeMillis());
        c48cEdit.commit();
        this.A00 = true;
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C24750yX.A0G(c187078r9, 0);
        c187078r9.A01(((C1280861m) C273418w.A0D(this.A02)).A01(this.A01, this.A09, this.A06));
    }
}

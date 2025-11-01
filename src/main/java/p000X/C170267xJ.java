package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7xJ */
/* loaded from: classes5.dex */
public final class C170267xJ implements InterfaceC22237AiH {
    public final ThreadKey A00;
    public final C4H5 A01;
    public final Context A02;
    public final FbUserSession A03;

    public C170267xJ(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5) {
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A00 = threadKey;
        this.A01 = c4h5;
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
        C24750yX.A0G(interfaceC21908AcS, 1);
        Context context = this.A02;
        C273418w c273418wA01 = C273318u.A01(context, 66203);
        AbstractC30254EFd abstractC30254EFdA01 = AbstractC165627oS.A0p().A01(context, new A7j(this, interfaceC21908AcS, 8), AbstractC165627oS.A0o(c273418wA01), C0RG.A00);
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A02(2132021955);
        c0dkA0H.A06(abstractC30254EFdA01, "[[Remix]]", context.getString(2132021954), 33);
        return c0dkA0H.A00();
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return C169917wk.A00.A01(this.A03, this.A00, interfaceC21908AcS);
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
        C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
        C1BN.A09();
        C45401z8.A09(c45401z8, "edited_with_ai_remix_receiver_mustache_impression_count", "edited_with_ai_remix_receiver_mustache_last_impression_time");
        C2J8 c2j8A10 = AbstractC165627oS.A10();
        ThreadKey threadKey = this.A00;
        Boolean boolValueOf = Boolean.valueOf(threadKey.A15());
        C2J8.A0B(C2ON.A0s, C2J9.A00(threadKey), c2j8A10, boolValueOf, "meta_ai_edit_with_ai_remix_mustache_text", C18O.A0g(threadKey), 1, 8);
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C187078r9.A00(c187078r9);
    }
}

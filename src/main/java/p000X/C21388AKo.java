package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AKo */
/* loaded from: classes5.dex */
public final class C21388AKo implements InterfaceC22237AiH {
    public final Context A00;
    public final FbUserSession A01;

    @NeverInline
    public C21388AKo(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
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
        return C18N.A0t(this.A00, 2132028946);
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC187088rA abstractC187088rA;
        C186228pe c186228pe;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
        return (interfaceC164647mXA0f instanceof C113955Wf) && (abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA0f) != null && (c186228pe = (C186228pe) abstractC187088rA.B09(C1295168c.A00)) != null && c186228pe.A00 == 3046 && !abstractC187088rA.A0F && C18N.A1X(C1CO.A03(), 72343286673450809L);
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BZD() {
        return false;
    }

    @Override // p000X.InterfaceC22237AiH
    public void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        C24750yX.A0I(c187078r9, interfaceC21908AcS);
        c187078r9.A01(BVO(interfaceC21908AcS));
    }
}

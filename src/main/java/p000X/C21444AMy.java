package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.AMy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21444AMy implements InterfaceC22152Agc {
    public final InterfaceC875945w A00;
    public final InterfaceC22078AfE A01;
    public final InterfaceC21903AcN A02;
    public final C168077td A03;
    public final C166287pm A04;

    @NeverInline
    public C21444AMy(InterfaceC875945w interfaceC875945w, InterfaceC22078AfE interfaceC22078AfE, C166287pm c166287pm) {
        C18Q.A0W(c166287pm, interfaceC22078AfE, interfaceC875945w);
        this.A04 = c166287pm;
        this.A01 = interfaceC22078AfE;
        this.A00 = interfaceC875945w;
        this.A03 = new C168077td();
        this.A02 = AnonymousClass709.A0q;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C113955Wf c113955Wf;
        InterfaceC118405he interfaceC118405heB09;
        C24750yX.A0H(c44101wk, 0, interfaceC21908AcS);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        if (!this.A03.BZY(interfaceC21908AcS, i) || !C18N.A1X(C1CO.A08(), 36320137535635471L) || (interfaceC118405heB09 = (c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00).B09(C68U.A00)) == null) {
            return null;
        }
        String str = ((AbstractC187088rA) c113955Wf).A08;
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        String str2 = c113955Wf.A0E;
        C6FS c6fsAX7 = interfaceC1519178w.AX7();
        C6FS c6fs = C6FS.A1W;
        AnonymousClass834 anonymousClass834A01 = c6fsAX7 == c6fs ? null : AnonymousClass833.A01(new C21260AEp(1, c113955Wf, interfaceC1519178w, this, fbUserSessionA09), str2);
        List<C186418px> list2 = c113955Wf.A0G;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
        for (C186418px c186418px : list2) {
            InterfaceC1519178w interfaceC1519178w2 = (InterfaceC1519178w) c186418px.A00;
            arrayListA1R.add(interfaceC1519178w2.AX7() == c6fs ? null : AnonymousClass833.A01(new C21260AEp(1, c113955Wf, interfaceC1519178w2, this, fbUserSessionA09), c186418px.A02));
        }
        C195009Hp c195009Hp = new C195009Hp(anonymousClass834A01, c113955Wf, str, arrayListA1R);
        OnXmaRendered.A00(this.A00, c113955Wf);
        return AbstractC165607oQ.A0X(C26D.A01(c44101wk, null, 0), ((C2YB) this.A04.A02.getValue()).Cpm(c44101wk, interfaceC118405heB09, c195009Hp));
    }
}

package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6BQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BQ implements InterfaceC163217k5 {
    @Override // p000X.InterfaceC163217k5
    public InterfaceC164647mX CjJ(C6BA c6ba, Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        InterfaceC1519178w interfaceC1519178w;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C113955Wf)) {
            return interfaceC164647mX;
        }
        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
        C186418px c186418px = (C186418px) AbstractC12100Xa.A0a(c113955Wf.A0G, 0);
        if (c186418px == null || (interfaceC1519178w = (InterfaceC1519178w) c186418px.A00) == null || !(interfaceC1519178w instanceof C130906Du)) {
            return interfaceC164647mX;
        }
        String str = ((C130906Du) interfaceC1519178w).A06;
        if (!AbstractC18140lj.A0c(str, C6FS.A0E.actionName, true) && !AbstractC18140lj.A0c(str, C6FS.A0F.actionName, true)) {
            return interfaceC164647mX;
        }
        C6FQ c6fq = new C6FQ(c113955Wf);
        c6fq.A05 = null;
        c6fq.A05(C17700kr.A00);
        return new C113955Wf(c6fq);
    }
}

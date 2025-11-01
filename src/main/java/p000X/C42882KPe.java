package p000X;

import java.util.List;

/* renamed from: X.KPe */
/* loaded from: classes8.dex */
public final class C42882KPe implements InterfaceC44565Kyl {
    public final /* synthetic */ JTa A00;

    public C42882KPe(JTa jTa) {
        this.A00 = jTa;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 X.JTa, still in use, count: 2, list:
          (r2v0 X.JTa) from 0x0016: IPUT (r0v3 boolean), (r2v0 X.JTa) X.JTa.A01 boolean
          (r2v0 X.JTa) from 0x0018: IGET (r2v0 X.JTa) A[WRAPPED] X.JTa.A04 X.0WC
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    @Override // p000X.InterfaceC44565Kyl
    public void CLg(p000X.C0VV r4) {
        /*
            r3 = this;
            r0 = 0
            p000X.C24750yX.A0G(r4, r0)
            X.0VR r0 = r4.A00
            int r1 = r0.A07()
            r0 = 8
            if (r1 != r0) goto L21
            X.JTa r2 = r3.A00
            boolean r1 = r2.A01
            r0 = r1 ^ 1
            if (r1 == r0) goto L21
            r2.A01 = r0
            X.0WC r1 = r2.A04
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.DG3(r0)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C42882KPe.CLg(X.0VV):void");
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
    }
}

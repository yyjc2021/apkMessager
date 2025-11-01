package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LDF implements InterfaceC50491OVd {
    public final /* synthetic */ LD4 A00;
    public final /* synthetic */ InterfaceC50491OVd A01;

    @NeverInline
    public LDF(LD4 ld4, InterfaceC50491OVd interfaceC50491OVd) {
        this.A00 = ld4;
        this.A01 = interfaceC50491OVd;
    }

    @Override // p000X.InterfaceC50491OVd
    public void CQ4(AbstractC36793HdN abstractC36793HdN) {
        LD4 ld4 = this.A00;
        if (ld4.A0D.getAndSet(abstractC36793HdN) != abstractC36793HdN) {
            C4D5 c4d5 = ld4.A01;
            if (c4d5 != null && (abstractC36793HdN instanceof C39371Ins)) {
                c4d5.A7e("action_load_step");
            }
            try {
                ld4.A0C.set(abstractC36793HdN.A00);
                ld4.A0B.set(ld4.A09.now());
            } finally {
                this.A01.CQ4(abstractC36793HdN);
            }
        }
    }
}

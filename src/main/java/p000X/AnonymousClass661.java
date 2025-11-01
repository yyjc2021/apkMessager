package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.661, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass661 extends C4DG {
    public final C1290065y A00;
    public final C29X A01;

    @NeverInline
    public AnonymousClass661(C29X c29x, C1290065y c1290065y) {
        this.A00 = c1290065y;
        this.A01 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A01, AnonymousClass663.A00, new C49402Fq(new C49392Fp(C49382Fo.A00, new InterfaceC90334Jk() { // from class: X.664
            @Override // p000X.InterfaceC90334Jk
            public /* bridge */ /* synthetic */ Object A8C(Context context) {
                AnonymousClass666 anonymousClass666 = new AnonymousClass666();
                if (true != anonymousClass666.A01) {
                    anonymousClass666.A01 = true;
                    anonymousClass666.invalidateSelf();
                }
                return anonymousClass666;
            }
        }, 3, false), new C186618qK(this, 36), c49352Fl.A02()));
    }
}

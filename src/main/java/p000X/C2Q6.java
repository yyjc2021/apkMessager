package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Q6 */
/* loaded from: classes2.dex */
public final class C2Q6 extends AbstractC90204Iv {
    public static final C2Q7 A02 = new C2Q7();
    public final C1GB A00;
    public final C89744Gn A01;

    @NeverInline
    public C2Q6(C2Q5 c2q5) {
        super.A00 = ((AbstractC882649h) c2q5).A00;
        C1GB c1gb = c2q5.A00;
        if (c1gb == null) {
            throw AnonymousClass001.A0P("Component must be provided.");
        }
        this.A00 = c1gb;
        this.A01 = c2q5.A01;
    }

    @Override // p000X.AbstractC90204Iv, p000X.C4Ln
    public C1GB AfI() {
        return this.A00;
    }

    @Override // p000X.AbstractC90204Iv, p000X.C4Ln
    public C89744Gn B9Z() {
        return this.A01;
    }

    @Override // p000X.AbstractC90204Iv, p000X.C4Ln
    public boolean Cq6() {
        return true;
    }

    @Override // p000X.C4Ln
    public String getName() {
        String simpleName = this.A00.getSimpleName();
        C24750yX.A0C(simpleName);
        return simpleName;
    }
}

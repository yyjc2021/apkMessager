package p000X;

import java.lang.annotation.Annotation;

/* renamed from: X.3tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83143tK extends AbstractC38401lN {
    public static final C83143tK A00 = new C83143tK(null);

    @Override // p000X.AbstractC38401lN
    public AbstractC38401lN A00(Annotation annotation) {
        Object obj = this.A00;
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        PKD pkd = new PKD(obj);
        pkd.A00 = clsAnnotationType;
        pkd.A01 = annotation;
        return pkd;
    }

    @Override // p000X.AbstractC38401lN
    public C57T A01() {
        return new C57T();
    }

    @Override // p000X.AbstractC38401lN
    public C4EZ A02() {
        return AbstractC38401lN.A01;
    }

    @Override // p000X.AbstractC38401lN
    public boolean A03(Annotation annotation) {
        return false;
    }
}

package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EYS extends C44n {
    public C44n A00;

    @NeverInline
    public EYS(C44n c44n) {
        Preconditions.checkNotNull(c44n);
        this.A00 = c44n;
    }

    @Override // p000X.C44n
    public Iterable A00() {
        return this.A00.A00();
    }

    @Override // p000X.C44n
    public String A01() {
        return AbstractC10760Rg.A0k("NOT (", this.A00.A01(), ")");
    }

    @Override // p000X.C44n
    public String[] A02() {
        return this.A00.A02();
    }
}

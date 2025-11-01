package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2HX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HX {
    public final int A00;
    public final int A01;
    public final boolean A02;
    public final Object A03;

    public C2HX(int i, int i2, Object obj) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = obj;
        this.A02 = false;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MeasureResult:[width ");
        sbA0k.append(this.A01);
        sbA0k.append(" height ");
        sbA0k.append(this.A00);
        sbA0k.append(" layoutData ");
        sbA0k.append(this.A03);
        sbA0k.append(" hadExceptions ");
        sbA0k.append(this.A02);
        return C18P.A0p(sbA0k);
    }

    @NeverInline
    public C2HX() {
        this.A01 = 0;
        this.A00 = 0;
        this.A03 = null;
        this.A02 = true;
    }
}

package p000X;

/* renamed from: X.AuX */
/* loaded from: classes6.dex */
public final class C22960AuX {
    public static final C22960AuX A02 = new C22960AuX(C0RG.A0C, 1.0E21f);
    public final float A00;
    public final Integer A01;

    public C22960AuX(Integer num, float f) {
        this.A00 = f;
        this.A01 = num;
    }

    public String toString() {
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            return Float.toString(this.A00);
        }
        if (iIntValue != 1) {
            return "auto";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("%", sbA0k);
    }
}

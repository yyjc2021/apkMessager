package p000X;

/* renamed from: X.2Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49652Gq {
    public static final C49652Gq A02;
    public static final C49652Gq A03 = new C49652Gq(C0RG.A00, Float.NaN);
    public final float A00;
    public final Integer A01;

    static {
        C24750yX.A0G(C0RG.A01, 2);
        A02 = new C49652Gq(C0RG.A0N, Float.NaN);
    }

    public C49652Gq(Integer num, float f) {
        C24750yX.A0G(num, 2);
        this.A00 = f;
        this.A01 = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C49652Gq)) {
            return false;
        }
        Integer num = this.A01;
        C49652Gq c49652Gq = (C49652Gq) obj;
        if (num == c49652Gq.A01) {
            return num == C0RG.A00 || num == C0RG.A0N || Float.compare(this.A00, c49652Gq.A00) == 0;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int iFloatToIntBits = Float.floatToIntBits(this.A00);
        switch (this.A01.intValue()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            default:
                i = 6;
                break;
        }
        return iFloatToIntBits + i;
    }

    public String toString() {
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            return "undefined";
        }
        if (iIntValue == 1) {
            return String.valueOf(this.A00);
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, '%');
    }
}

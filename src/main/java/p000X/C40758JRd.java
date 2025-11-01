package p000X;

/* renamed from: X.JRd */
/* loaded from: classes8.dex */
public final class C40758JRd {
    public final int A00;
    public final int A01;
    public final Integer A02;

    public C40758JRd(Integer num) {
        int i;
        int i2 = 1;
        C24750yX.A0G(num, 1);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                i2 = 3;
                if (iIntValue != 2) {
                    i = 4;
                    if (iIntValue == 3) {
                        this.A01 = 3;
                    } else {
                        if (iIntValue != 4) {
                            throw C18N.A16();
                        }
                        this.A01 = 9;
                        i = 16;
                    }
                } else {
                    this.A01 = 2;
                }
            } else {
                this.A01 = 1;
            }
            this.A00 = i2;
            this.A02 = num;
        }
        i = -1;
        this.A01 = -1;
        this.A00 = i;
        this.A02 = num;
    }
}

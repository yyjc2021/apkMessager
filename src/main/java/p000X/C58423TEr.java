package p000X;

import java.util.Arrays;

/* renamed from: X.TEr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58423TEr {
    public long A00;
    public final C58535TMf A01;
    public final C58535TMf A02;

    public C58423TEr() {
        Integer num = C0RG.A00;
        this.A01 = new C58535TMf(false, num);
        this.A02 = new C58535TMf(false, num);
    }

    public final void A00() {
        C58535TMf c58535TMf = this.A01;
        Sl2[] sl2Arr = c58535TMf.A07;
        Arrays.fill(sl2Arr, 0, sl2Arr.length, (Object) null);
        c58535TMf.A00 = 0;
        C58535TMf c58535TMf2 = this.A02;
        Sl2[] sl2Arr2 = c58535TMf2.A07;
        Arrays.fill(sl2Arr2, 0, sl2Arr2.length, (Object) null);
        c58535TMf2.A00 = 0;
        this.A00 = 0L;
    }
}

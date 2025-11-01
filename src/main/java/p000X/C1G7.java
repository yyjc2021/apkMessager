package p000X;

/* renamed from: X.1G7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1G7 {
    public final C28601Fl A00;
    public final C28601Fl A01;
    public final C28601Fl A02;
    public final C46D A03;

    public C1G7(C28601Fl c28601Fl, C28601Fl c28601Fl2, C28601Fl c28601Fl3, C46D c46d) {
        this.A00 = c28601Fl;
        this.A01 = c28601Fl2;
        this.A02 = c28601Fl3;
        this.A03 = c46d;
    }

    public void A00(C675834s c675834s) {
        Integer num;
        C1G8 c1g8 = c675834s.A00;
        if (c1g8 != null && c1g8.A01 != null) {
            C28601Fl c28601Fl = this.A00;
            C1G8 c1g8A00 = c28601Fl.A00();
            if (c1g8A00 != null) {
                C1G8 c1g82 = c675834s.A00;
                long j = c1g82.A00;
                long j2 = c1g8A00.A00;
                if (j >= j2) {
                    num = (j == j2 && c1g82.A01.equals(c1g8A00.A01)) ? C0RG.A0j : C0RG.A1G;
                }
            }
            c28601Fl.A04(c675834s.A00);
            ((C3JY) c675834s).A01 = C0RG.A0u;
            C28601Fl c28601Fl2 = this.A02;
            if (c28601Fl2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (c28601Fl2.A0B) {
                    c28601Fl2.A01 = Long.valueOf(jCurrentTimeMillis);
                    C06F c06fAQD = c28601Fl2.A07.AQD();
                    c06fAQD.A09(AbstractC93724aA.A00(1478), jCurrentTimeMillis);
                    c06fAQD.A05();
                }
            }
            this.A03.CcT(c1g8A00, c675834s.A00, C0RG.A01, c675834s.A03);
            return;
        }
        num = C0RG.A0Y;
        ((C3JY) c675834s).A01 = num;
    }
}

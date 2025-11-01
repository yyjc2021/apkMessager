package p000X;

/* loaded from: classes11.dex */
public final class TlW implements U8W {
    @Override // p000X.U8W
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        TL9 tl9;
        TD6 td6 = (TD6) obj;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj2;
        if (abstractC57240SjS instanceof SO0) {
            SO0 so0 = (SO0) abstractC57240SjS;
            String strA00 = C18M.A00(1070);
            if (so0.A02.A00.contains(strA00) != td6.A02) {
                tl9 = new TL9(td6);
                tl9.A02 = so0.A02.A00.contains(strA00);
                return new TD6(tl9.A00, tl9.A01, tl9.A02, tl9.A03);
            }
            return td6;
        }
        if (abstractC57240SjS instanceof C56660SNr) {
            C56660SNr c56660SNr = (C56660SNr) abstractC57240SjS;
            if (c56660SNr.A01) {
                tl9 = new TL9(td6);
                tl9.A00 = c56660SNr.A00;
                return new TD6(tl9.A00, tl9.A01, tl9.A02, tl9.A03);
            }
            return td6;
        }
        if (!(abstractC57240SjS instanceof SOR)) {
            if (abstractC57240SjS instanceof SNA) {
                tl9 = new TL9(td6);
                tl9.A03 = ((SNA) abstractC57240SjS).A00;
            }
            return td6;
        }
        SOR sor = (SOR) abstractC57240SjS;
        C1O1 c1o1 = new C1O1(td6.A01);
        AbstractC56224RyX.A1F(c1o1, sor.A01.A01, Long.valueOf(sor.A00));
        tl9 = new TL9(td6);
        tl9.A01 = c1o1;
        return new TD6(tl9.A00, tl9.A01, tl9.A02, tl9.A03);
    }
}

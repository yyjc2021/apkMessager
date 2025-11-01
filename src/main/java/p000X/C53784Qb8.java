package p000X;

/* renamed from: X.Qb8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53784Qb8 {
    public C53784Qb8(int i) {
    }

    public final /* synthetic */ int A00(Object obj) {
        return ((C54067Qna) obj).A05();
    }

    public final /* synthetic */ int A01(Object obj) {
        return ((C54067Qna) obj).A06();
    }

    public final /* synthetic */ C54067Qna A02(Object obj) {
        return ((PNC) obj).zzc;
    }

    public final /* bridge */ /* synthetic */ C54067Qna A03(Object obj) {
        PNC pnc = (PNC) obj;
        C54067Qna c54067Qna = pnc.zzc;
        if (c54067Qna != C54067Qna.A00()) {
            return c54067Qna;
        }
        C54067Qna c54067QnaA01 = C54067Qna.A01();
        pnc.zzc = c54067QnaA01;
        return c54067QnaA01;
    }

    public final /* bridge */ /* synthetic */ Object A04(Object obj, Object obj2) {
        C54067Qna c54067QnaA00 = C54067Qna.A00();
        if (!c54067QnaA00.equals(obj2)) {
            C54067Qna c54067Qna = (C54067Qna) obj2;
            if (c54067QnaA00.equals(obj)) {
                return C54067Qna.A02((C54067Qna) obj, c54067Qna);
            }
            ((C54067Qna) obj).A09(c54067Qna);
        }
        return obj;
    }

    public final /* synthetic */ void A05(InterfaceC56031Rud interfaceC56031Rud, Object obj) {
        ((C54067Qna) obj).A0A(interfaceC56031Rud);
    }

    public final void A06(Object obj) {
        ((PNC) obj).zzc.A07();
    }

    public final /* bridge */ /* synthetic */ void A07(Object obj, long j, int i) {
        ((C54067Qna) obj).A08(i << 3, Long.valueOf(j));
    }

    public final /* synthetic */ void A08(Object obj, Object obj2) {
        ((PNC) obj).zzc = (C54067Qna) obj2;
    }

    public C53784Qb8() {
        this(0);
    }
}

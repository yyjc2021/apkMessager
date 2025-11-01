package p000X;

/* renamed from: X.Jjn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41571Jjn {
    public final C273418w A00 = C273518x.A00(65723);

    public static final AbstractC62122ri A00(C41571Jjn c41571Jjn, String str) {
        C35291fi c35291fiA08 = ECH.A08(c41571Jjn.A00);
        if (C37642HuH.A00 == null) {
            synchronized (C37642HuH.class) {
                if (C37642HuH.A00 == null) {
                    C37642HuH.A00 = new C37642HuH(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C37642HuH.A00.A00.A3q(str);
        if (!abstractC62122riA3q.A0C()) {
            return null;
        }
        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_commerce");
        return abstractC62122riA3q;
    }
}

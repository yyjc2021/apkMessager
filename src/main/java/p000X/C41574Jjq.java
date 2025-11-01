package p000X;

/* renamed from: X.Jjq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41574Jjq {
    public final C273418w A00 = C273518x.A00(65723);

    public static final AbstractC62122ri A00(C41574Jjq c41574Jjq, String str) {
        C35291fi c35291fiA08 = ECH.A08(c41574Jjq.A00);
        if (C37646HuL.A00 == null) {
            synchronized (C37646HuL.class) {
                if (C37646HuL.A00 == null) {
                    C37646HuL.A00 = new C37646HuL(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C37646HuL.A00.A00.A3q(str);
        if (!abstractC62122riA3q.A0C()) {
            return null;
        }
        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "messenger_commerce");
        abstractC62122riA3q.A09("trigger", "fullscreen_player");
        return abstractC62122riA3q;
    }
}

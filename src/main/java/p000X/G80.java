package p000X;

/* loaded from: classes7.dex */
public final class G80 {
    public final C0M4 A00 = C271818c.A00(65723);

    public void A00(String str, String str2, String str3, String str4) {
        C35291fi c35291fi = (C35291fi) this.A00.get();
        if (EPX.A00 == null) {
            synchronized (EPX.class) {
                if (EPX.A00 == null) {
                    EPX.A00 = new EPX(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPX.A00, "messenger_link_open_thread");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("domain", str);
            abstractC62122riA0G.A09("target_fbid", str2);
            abstractC62122riA0G.A09("query", str3);
            abstractC62122riA0G.A09("vanity_name", str4);
            abstractC62122riA0G.A03();
        }
    }
}

package p000X;

import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;

/* renamed from: X.GJl */
/* loaded from: classes7.dex */
public final class C34351GJl {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, C2KS c2ks, C23277B0j c23277B0j, C34351GJl c34351GJl, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34351GJl.A00), C18M.A00(1692));
        if (c62112rgA0A.isSampled()) {
            ESK esk = new ESK();
            esk.A01(c2ks, "type");
            C18O.A10(new ESN(), esk, Long.valueOf(messengerStoryViewerLoggerData.A00));
            Long l = messengerStoryViewerLoggerData.A04;
            if (l != null) {
                ESM esm = new ESM();
                esm.A06("story_id", l);
                esk.A02(esm, "story");
            }
            Long l2 = messengerStoryViewerLoggerData.A02;
            if (l2 != null) {
                ESL esl = new ESL();
                esl.A06("id", l2);
                esk.A02(esl, AbstractC76793hO.A00(44));
            }
            if (enumC81693qi != null) {
                AbstractC22355AkG.A19(enumC81693qi, new ESJ(), esk);
            }
            ESI esi = new ESI();
            ECF.A1M(c2kn, esi);
            esi.A01(c2ko, "minor_surface");
            esi.A01(messengerStoryViewerLoggerData.A01.A00(), "entry_point");
            c62112rgA0A.A0B();
            C62112rg.A01(esi, esk, c62112rgA0A);
            c62112rgA0A.A7h(c23277B0j, "action_context");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, C2KS c2ks, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData) {
        C24750yX.A0G(messengerStoryViewerLoggerData, 3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1691));
        if (c62112rgA0A.isSampled()) {
            ESD esd = new ESD();
            esd.A01(c2ks, "type");
            C18O.A10(new ESH(), esd, Long.valueOf(messengerStoryViewerLoggerData.A00));
            Long l = messengerStoryViewerLoggerData.A04;
            if (l != null) {
                ESG esg = new ESG();
                esg.A06("story_id", l);
                esd.A02(esg, "story");
            }
            Long l2 = messengerStoryViewerLoggerData.A02;
            if (l2 != null) {
                ESF esf = new ESF();
                esf.A06("id", l2);
                esd.A02(esf, AbstractC76793hO.A00(44));
            }
            Long l3 = messengerStoryViewerLoggerData.A03;
            if (l3 != null) {
                ESE ese = new ESE();
                ese.A06(AbstractC76793hO.A00(191), l3);
                esd.A02(ese, "music");
            }
            if (enumC81693qi != null) {
                AbstractC22355AkG.A19(enumC81693qi, new ESC(), esd);
            }
            ESB esb = new ESB();
            ECF.A1M(c2kn, esb);
            esb.A01(c2ko, "minor_surface");
            esb.A01(messengerStoryViewerLoggerData.A01.A00(), "entry_point");
            c62112rgA0A.A0C();
            C62112rg.A01(esb, esd, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}

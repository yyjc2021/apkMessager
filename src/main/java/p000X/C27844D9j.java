package p000X;

/* renamed from: X.D9j */
/* loaded from: classes6.dex */
public final class C27844D9j {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static void A00(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, C62112rg c62112rg) {
        C23294B1a c23294B1a = new C23294B1a();
        c23294B1a.A02(null, "client_viewer_session");
        c62112rg.A5q(CNM.SINGLE_CLICK, "event_type");
        c62112rg.A7h(abstractC09640Lv, "surface");
        c62112rg.A7h(c23294B1a, "action_context");
        c62112rg.A7h(abstractC09640Lv2, "target");
        c62112rg.Beo();
    }

    public static void A01(EnumC26020CNu enumC26020CNu, CNa cNa, EnumC26021CNv enumC26021CNv, EnumC26015CNp enumC26015CNp, C27844D9j c27844D9j, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27844D9j.A00), "messenger_quicksnap_consumption_click_event");
        if (c62112rgA0A.isSampled()) {
            C23297B1d c23297B1d = new C23297B1d();
            c23297B1d.A01(enumC26015CNp, "type");
            C18O.A10(new C23298B1e(), c23297B1d, Long.valueOf(j));
            if (enumC26020CNu != null) {
                AbstractC22355AkG.A19(enumC26020CNu, new C23296B1c(), c23297B1d);
            }
            C23295B1b c23295B1b = new C23295B1b();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, c23295B1b);
            A00(c23295B1b, c23297B1d, c62112rgA0A);
        }
    }

    public static final void A02(EnumC26020CNu enumC26020CNu, CNa cNa, EnumC26021CNv enumC26021CNv, EnumC26015CNp enumC26015CNp, C27844D9j c27844D9j, C23880BPh c23880BPh) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27844D9j.A00), "messenger_quicksnap_consumption_click_event");
        if (c62112rgA0A.isSampled()) {
            C23297B1d c23297B1d = new C23297B1d();
            c23297B1d.A01(enumC26015CNp, "type");
            C18O.A10(new C23298B1e(), c23297B1d, Long.valueOf(c23880BPh.A00));
            if (enumC26020CNu != null) {
                AbstractC22355AkG.A19(enumC26020CNu, new C23296B1c(), c23297B1d);
            }
            C23295B1b c23295B1b = new C23295B1b();
            AbstractC22358AkJ.A15(cNa, enumC26021CNv, c23295B1b);
            A00(c23295B1b, c23297B1d, c62112rgA0A);
        }
    }

    public final void A03(C23880BPh c23880BPh) {
        A02(EnumC26020CNu.REACTION_BUTTON, CNa.QUICKSNAP_VIEWER, EnumC26021CNv.QUICKSNAP_REPLY_BAR, EnumC26015CNp.BUTTON, this, c23880BPh);
    }
}

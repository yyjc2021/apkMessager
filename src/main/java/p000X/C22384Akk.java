package p000X;

/* renamed from: X.Akk */
/* loaded from: classes6.dex */
public final class C22384Akk {
    public InterfaceC12540aG A00;
    public C40933JYn A01;
    public C40982JaC A02;

    public static final EnumC26017CNr A00(CKR ckr) {
        switch (ckr.ordinal()) {
            case 0:
                return EnumC26017CNr.ENTITY_LINK;
            case 1:
                return EnumC26017CNr.LONG_PRESS_MENU;
            case 2:
                return EnumC26017CNr.THREAD_INFO;
            case 3:
                return EnumC26017CNr.MUSTACHE_TEXT;
            case 4:
                return EnumC26017CNr.XMA;
            case 5:
            default:
                return EnumC26017CNr.UNREAD_DIVIDER;
            case 6:
                return EnumC26017CNr.FEED_DEEP_DIVE;
            case 7:
                return EnumC26017CNr.ADMIN_TEXT;
            case 8:
                return EnumC26017CNr.THREAD_DETERMINISTIC;
        }
    }

    public static final void A01(C4SO c4so, EnumC26017CNr enumC26017CNr, EnumC40070Izk enumC40070Izk, EnumC26019CNt enumC26019CNt, CO1 co1, C22384Akk c22384Akk, String str, String str2, String str3, String str4) {
        C56332fO c56332fO;
        C40982JaC c40982JaC = c22384Akk.A02;
        boolean z = c40982JaC.A0F;
        InterfaceC12540aG interfaceC12540aG = c22384Akk.A00;
        if (z) {
            c56332fO = new C56332fO(C18O.A0A(interfaceC12540aG, "instagram_direct_ai_task_client_event"), 67);
            if (!C0JZ.A00(c56332fO)) {
                return;
            }
            c56332fO.A08(enumC40070Izk, "event");
            c56332fO.A08(C4SO.A02, "task_name");
            if (str4 == null) {
                str4 = c40982JaC.A00();
            }
            c56332fO.A0C("thread_id", str4);
            c56332fO.A08(EnumC140696i7.A0D, "thread_type");
            c56332fO.A08(enumC26019CNt, "surface_type");
            c56332fO.A08(enumC26017CNr, "entrypoint_type");
            c56332fO.A08(co1, "target_area");
        } else {
            c56332fO = new C56332fO(C18O.A0A(interfaceC12540aG, AbstractC93724aA.A00(177)), 96);
            if (!C0JZ.A00(c56332fO)) {
                return;
            }
            c56332fO.A08(enumC40070Izk, "event");
            c56332fO.A08(c4so, "task_name");
            if (str4 == null) {
                str4 = c40982JaC.A00();
            }
            c56332fO.A0B("thread_fbid", C18O.A0c(str4));
            c56332fO.A08(enumC26019CNt, "surface_type");
            c56332fO.A08(enumC26017CNr, "entrypoint_type");
            c56332fO.A08(co1, "target_area");
            c56332fO.A0C("ai_task_frequency", str2);
            c56332fO.A0C(AbstractC165597oP.A00(55), str3);
            c56332fO.A0B("task_id", (str == null || str.length() == 0) ? null : C18O.A0c(str));
        }
        c56332fO.Beo();
    }

    public static final void A02(EnumC26017CNr enumC26017CNr, EnumC40070Izk enumC40070Izk, CO1 co1, C22384Akk c22384Akk) {
        A01(C4SO.A02, enumC26017CNr, enumC40070Izk, EnumC26019CNt.BOTTOM_SHEET, co1, c22384Akk, null, null, null, null);
    }

    public final void A03() {
        A02(A00(this.A02.A01), EnumC40070Izk.A09, CO1.A05, this);
    }
}

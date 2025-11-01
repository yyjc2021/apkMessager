package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6E implements HOV {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32832Fcz A01;

    public H6E(FbUserSession fbUserSession, C32832Fcz c32832Fcz) {
        this.A01 = c32832Fcz;
        this.A00 = fbUserSession;
    }

    public static GDH A00(C32819Fcg c32819Fcg) {
        GDH gdh = new GDH();
        gdh.A01(new H6C(c32819Fcg.A00, null, c32819Fcg.A03, c32819Fcg.A08.A01));
        return gdh;
    }

    public static H65 A01(HRZ hrz, C32819Fcg c32819Fcg, GDH gdh, String str) {
        gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, str, 4, -1));
        gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, AbstractC22351AkC.A00(41), 9, -1));
        return gdh.A00();
    }

    public static void A02(HRZ hrz, C32819Fcg c32819Fcg, GDH gdh, HOV hov) {
        gdh.A02(hov);
        gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, "Thread_Customizations", 5, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f2  */
    @Override // p000X.HOV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        C0K4 c0k4;
        C32819Fcg c32819Fcg;
        C35520Gtj c35520Gtj;
        H6D h6d;
        GDH gdhA00;
        int i;
        String str;
        H68 h68A00;
        H6D h6d2;
        H65 h65A01;
        H65 h65A00;
        BTQ btq;
        HRZ hrz;
        String str2;
        ThreadKey threadKey;
        Object objA4k;
        Capabilities capabilities;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        C32832Fcz c32832Fcz = this.A01;
        FbUserSession fbUserSession = this.A00;
        C32819Fcg c32819Fcg2 = c32832Fcz.A03;
        ThreadKey threadKey2 = c32819Fcg2.A08.A01;
        User user = c31753Es0.A01;
        ThreadSummary threadSummary = c31753Es0.A00;
        if (threadKey2.A15() && ((threadSummary != null && C2P5.A0G(threadSummary)) || (user != null && (capabilities = user.A0r) != null && capabilities.A00(64)))) {
            c0k4 = c32832Fcz.A05;
        } else if (threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A1O()) {
            c0k4 = c32832Fcz.A0H;
        } else {
            if (!threadKey2.A1N()) {
                if (threadKey2.A12()) {
                    if ((user != null ? user.A02() : null) == C2MA.NOT_BLOCKED || !((C34331dm) C273418w.A0D(c32832Fcz.A00)).A03(fbUserSession, 31)) {
                        GE9 ge9 = (GE9) C1C7.A02(null, fbUserSession, 81932);
                        c32819Fcg = c32832Fcz.A03;
                        boolean zA06 = ge9.A06(c32819Fcg.A08.A01);
                        C273418w.A0G(c32832Fcz.A01);
                        String strA00 = AbstractC22351AkC.A00(35);
                        h6d = new H6D(c32819Fcg, strA00);
                        GDH gdh = new GDH();
                        gdh.A01(new H6C(c32819Fcg.A00, c32819Fcg.A02, c32819Fcg.A03, c32819Fcg.A08.A01));
                        H6A h6a = new H6A(new C35520Gtj(c32819Fcg), c32819Fcg, strA00);
                        if (zA06) {
                            gdh.A01(h6a);
                            hrz = HRZ.A00;
                            gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, "Advanced_Crypto_One_To_One_Chat_Info", 24, -1));
                            gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, "Advanced_Crypto_One_To_One_Actions", 23, -1));
                            str2 = "Advanced_Crypto_One_To_One_Privacy_V2";
                        } else {
                            gdh.A01(h6a);
                            String strA002 = AbstractC22351AkC.A00(95);
                            hrz = HRZ.A00;
                            gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, strA002, 5, -1));
                            gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, "Advanced_Crypto_One_To_One_More_Actions", 1, -1));
                            str2 = "Advanced_Crypto_One_To_One_Privacy";
                        }
                        h65A00 = A01(hrz, c32819Fcg, gdh, str2);
                        c35520Gtj = new C35520Gtj(c32819Fcg);
                        btq = new BTQ(h6d, h65A00, new H6B(c35520Gtj, c32819Fcg));
                    } else {
                        c0k4 = c32832Fcz.A06;
                    }
                } else if (threadKey2.A11()) {
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (C5T5.A04(threadSummary, ECH.A0i(c32832Fcz.A02).A17)) {
                        C273418w.A0G(c32832Fcz.A01);
                        C32819Fcg c32819Fcg3 = c32832Fcz.A03;
                        C24750yX.A0G(c32819Fcg3, 0);
                        String strA003 = AbstractC56223RyW.A00(52);
                        h6d2 = new H6D(c32819Fcg3, strA003);
                        GDH gdh2 = new GDH();
                        gdh2.A01(new H6C(c32819Fcg3.A00, c32819Fcg3.A02, c32819Fcg3.A03, c32819Fcg3.A08.A01));
                        gdh2.A01(new H6A(new C35520Gtj(c32819Fcg3), c32819Fcg3, strA003));
                        HRZ hrz2 = HRZ.A00;
                        gdh2.A02(AbstractC33400Fp0.A00(hrz2, c32819Fcg3, "Advanced_Crypto_Group_Customization", 5, -1));
                        gdh2.A02(AbstractC33400Fp0.A00(hrz2, c32819Fcg3, "Advanced_Crypto_Group_Group_Info", 2, -1));
                        gdh2.A02(AbstractC33400Fp0.A00(hrz2, c32819Fcg3, "Advanced_Crypto_Group_More_Actions", 1, -1));
                        h65A01 = A01(hrz2, c32819Fcg3, gdh2, "Advanced_Crypto_Group_Privacy");
                        btq = new BTQ(h6d2, h65A01);
                    } else {
                        c0k4 = c32832Fcz.A04;
                    }
                } else if (threadKey2.A1K()) {
                    if (threadSummary != null) {
                        EnumC28011By enumC28011By = threadSummary.A0c;
                        if (enumC28011By != null && enumC28011By == EnumC28011By.A0E) {
                            c0k4 = c32832Fcz.A0D;
                        } else if (C2P5.A0G(threadSummary)) {
                            c0k4 = (ThreadKey.A0m(threadKey2) || ThreadKey.A0o(threadKey2) || ThreadKey.A0a(threadKey2) || ThreadKey.A0b(threadKey2)) ? c32832Fcz.A0E : c32832Fcz.A0A;
                        }
                    } else if (ThreadKey.A0b(threadKey2) || C2TH.A04(threadSummary)) {
                        c0k4 = c32832Fcz.A0I;
                    } else {
                        if (ThreadKey.A0q(threadKey2)) {
                            if ((user != null ? user.A02() : null) != C2MA.NOT_BLOCKED && ((C34331dm) C273418w.A0D(c32832Fcz.A00)).A03(fbUserSession, 31)) {
                                c0k4 = c32832Fcz.A0C;
                            } else if (user != null && user.A0D()) {
                                c0k4 = c32832Fcz.A0B;
                            } else if (threadSummary == null || !threadSummary.A2M) {
                                GE9 ge92 = (GE9) C1C7.A02(null, fbUserSession, 81932);
                                c32819Fcg = c32832Fcz.A03;
                                boolean zA062 = ge92.A06(c32819Fcg.A08.A01);
                                C273418w.A0G(c32832Fcz.A01);
                                c35520Gtj = new C35520Gtj(c32819Fcg);
                                h6d = new H6D(c32819Fcg, "MenuItems");
                                gdhA00 = A00(c32819Fcg);
                                gdhA00.A01(new H6A(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(113)));
                                i = -1;
                                H68 h68A002 = AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(102), -1, -1);
                                if (zA062) {
                                    gdhA00.A02(h68A002);
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Chat_Info", 24, -1));
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Canonical_One_To_One_Actions", 23, -1));
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Orders", 8, -1));
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Canonical_One_To_One_Privacy_V2", 4, 1));
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(41), 9, i));
                                    h65A00 = gdhA00.A00();
                                } else {
                                    A02(c35520Gtj, c32819Fcg, gdhA00, h68A002);
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(100), 1, -1));
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Orders", 8, -1));
                                    h68A00 = AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(101), 4, 1);
                                    gdhA00.A02(h68A00);
                                    gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(41), 9, i));
                                    h65A00 = gdhA00.A00();
                                }
                            } else {
                                c0k4 = c32832Fcz.A09;
                            }
                        } else if (!threadKey2.A1L() && !threadKey2.A1U()) {
                            if (ThreadKey.A0a(threadKey2) || ThreadKey.A0j(threadKey2)) {
                                C273418w.A0G(c32832Fcz.A01);
                                C35520Gtj c35520Gtj2 = new C35520Gtj(c32819Fcg2);
                                h6d2 = new H6D(c32819Fcg2, "MenuItems");
                                GDH gdhA002 = A00(c32819Fcg2);
                                gdhA002.A01(new H6A(c35520Gtj2, c32819Fcg2, "Group"));
                                A02(c35520Gtj2, c32819Fcg2, gdhA002, AbstractC33400Fp0.A00(c35520Gtj2, c32819Fcg2, "Community_Chats_Top", -1, -1));
                                gdhA002.A02(AbstractC33400Fp0.A00(c35520Gtj2, c32819Fcg2, "Group_Info", 2, -1));
                                gdhA002.A02(AbstractC33400Fp0.A00(c35520Gtj2, c32819Fcg2, "Community_Chats_More_Actions", 1, -1));
                                h65A01 = A01(c35520Gtj2, c32819Fcg2, gdhA002, "Community_Chats_Privacy");
                            } else {
                                Capabilities capabilities2 = c31753Es0.A02;
                                boolean zA13 = threadKey2.A13();
                                if (zA13 && capabilities2.A00(243)) {
                                    c0k4 = c32832Fcz.A0J;
                                } else if (zA13) {
                                    c0k4 = c32832Fcz.A07;
                                } else {
                                    boolean zA14 = threadKey2.A14();
                                    if (!zA14 || threadSummary == null || threadSummary.A1V == null) {
                                        if (!zA14) {
                                            if (!ThreadKey.A0o(threadKey2)) {
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                sbA0k.append("Unsupported thread type ");
                                                sbA0k.append(threadKey2);
                                                sbA0k.append(". Folder type ");
                                                throw AnonymousClass001.A0P(AnonymousClass001.A0b(threadSummary != null ? threadSummary.A0c : null, sbA0k));
                                            }
                                            C273418w.A0G(c32832Fcz.A01);
                                            C35520Gtj c35520Gtj3 = new C35520Gtj(c32819Fcg2);
                                            h6d2 = new H6D(c32819Fcg2, "MenuItems");
                                            GDH gdhA003 = A00(c32819Fcg2);
                                            gdhA003.A01(new H6A(c35520Gtj3, c32819Fcg2, "Marketplace"));
                                            A02(c35520Gtj3, c32819Fcg2, gdhA003, AbstractC33400Fp0.A00(c35520Gtj3, c32819Fcg2, "Marketplace_Top", -1, -1));
                                            gdhA003.A02(AbstractC33400Fp0.A00(c35520Gtj3, c32819Fcg2, "Group_Info", 2, -1));
                                            gdhA003.A02(AbstractC33400Fp0.A00(c35520Gtj3, c32819Fcg2, "Marketplace_More_Actions", 1, -1));
                                            h65A01 = A01(c35520Gtj3, c32819Fcg2, gdhA003, "Marketplace_Privacy");
                                        }
                                        if (threadSummary == null) {
                                        }
                                        c0k4 = c32832Fcz.A0F;
                                    } else {
                                        c0k4 = c32832Fcz.A08;
                                    }
                                }
                            }
                            btq = new BTQ(h6d2, h65A01);
                        } else if (threadSummary == null && C5T5.A04(threadSummary, ECH.A0i(c32832Fcz.A02).A17)) {
                            GE9 ge93 = (GE9) C1C7.A02(null, fbUserSession, 81932);
                            c32819Fcg = c32832Fcz.A03;
                            boolean zA063 = ge93.A06(c32819Fcg.A08.A01);
                            C273418w.A0G(c32832Fcz.A01);
                            c35520Gtj = new C35520Gtj(c32819Fcg);
                            h6d = new H6D(c32819Fcg, "MenuItems");
                            gdhA00 = A00(c32819Fcg);
                            gdhA00.A01(new H6A(c35520Gtj, c32819Fcg, "Group"));
                            i = -1;
                            gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Meta_AI", -1, -1));
                            H68 h68A003 = AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(99), -1, -1);
                            if (zA063) {
                                gdhA00.A02(h68A003);
                                A02(c35520Gtj, c32819Fcg, gdhA00, AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Group_Members", 26, -1));
                                gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Group_Info_V2", 2, -1));
                                gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Canonical_Group_Actions", 23, -1));
                                str = "Canonical_Group_Privacy_V2";
                            } else {
                                gdhA00.A02(h68A003);
                                A02(c35520Gtj, c32819Fcg, gdhA00, AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Workchat_Side_Chats_Section", 25, -1));
                                gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Group_Info", 2, -1));
                                gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, "Canonical_Group_More_Actions", 1, -1));
                                str = "Canonical_Group_Privacy";
                            }
                            h68A00 = AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, str, 4, -1);
                            gdhA00.A02(h68A00);
                            gdhA00.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819Fcg, AbstractC22351AkC.A00(41), 9, i));
                            h65A00 = gdhA00.A00();
                        } else {
                            c0k4 = c32832Fcz.A0F;
                        }
                        btq = new BTQ(h6d, h65A00, new H6B(c35520Gtj, c32819Fcg));
                    }
                } else if (threadSummary != null) {
                }
                H6D h6d3 = (H6D) btq.A00;
                HOV hov = (HOV) btq.A01;
                HOV hov2 = (HOV) btq.A02;
                objA4k = hov.A4k(c31753Es0, null);
                if (objA4k != null) {
                    throw AnonymousClass001.A0O();
                }
                List list = (List) objA4k;
                List listA00 = h6d3.A00(c31753Es0);
                List list2 = (List) hov2.A4k(c31753Es0, null);
                C18Q.A0W(list, listA00, list2);
                C34324GIf c34324GIf = new C34324GIf();
                c34324GIf.A01 = list;
                c34324GIf.A00 = listA00;
                c34324GIf.A02 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c34324GIf;
            }
            c0k4 = c32832Fcz.A0G;
        }
        btq = (BTQ) c0k4.getValue();
        H6D h6d32 = (H6D) btq.A00;
        HOV hov3 = (HOV) btq.A01;
        HOV hov22 = (HOV) btq.A02;
        objA4k = hov3.A4k(c31753Es0, null);
        if (objA4k != null) {
        }
    }
}

package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jcw */
/* loaded from: classes8.dex */
public abstract class AbstractC41147Jcw {
    public static final AbstractC37438Hqe A00(Context context, FragmentActivity fragmentActivity, InterfaceC44492KxZ interfaceC44492KxZ, KL1 kl1, String str) {
        AbstractC165637oT.A11(0, context, kl1, str);
        return AbstractC33121bL.A04(fragmentActivity, kl1, JHR.A00(str), C43984Kob.A00(interfaceC44492KxZ, 8));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, FragmentActivity fragmentActivity, MU6 mu6, InterfaceC44492KxZ interfaceC44492KxZ, KL1 kl1, String str, boolean z) {
        String str2;
        String str3;
        String str4;
        C42773KKu c42773KKu;
        InterfaceC30062E6z kl0;
        MU6 mu6A01 = mu6;
        String strA00 = JHR.A00(str);
        AnonymousClass473 anonymousClass473A01 = kl1.A01();
        if (mu6 == null) {
            OYW c49952O5p = z ? new C49952O5p(1.0f, false) : LE0.A00;
            int i = kl1.A00;
            Integer num = kl1.A01;
            ColorData colorDataA00 = AbstractC40517JHk.A00(context, EnumC40033Iyx.A1i);
            Integer numValueOf = Integer.valueOf(i);
            EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
            LFq lFq = LG4.A0b;
            MJA mja = LG4.A0Y;
            MJ6 mj6 = LG4.A0a;
            mu6A01 = AbstractC44828L7k.A01(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, mja, null, LEA.A03, mj6, lFq, c49952O5p, enumC39955Ixc, numValueOf, num, true, true);
        }
        C43984Kob c43984KobA00 = C43984Kob.A00(interfaceC44492KxZ, 8);
        switch (strA00.hashCode()) {
            case -2107026117:
                str2 = "PEOPLE_SUMMARY_IMPLEMENTATION";
                if (strA00.equals(str2)) {
                    kl0 = new KL0((C39661Isp) kl1, c43984KobA00);
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -1762295835:
                if (strA00.equals("DEP_ASK_META_AI_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39668Isw c39668Isw = (C39668Isw) kl1;
                    C24750yX.A0G(c39668Isw, 2);
                    C42771KKs c42771KKs = new C42771KKs();
                    c42771KKs.A01 = c43984KobA00;
                    c42771KKs.A00 = c39668Isw;
                    c42773KKu = c42771KKs;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -1652659777:
                if (strA00.equals("ARTIFACT_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39670Isy c39670Isy = (C39670Isy) kl1;
                    C24750yX.A0G(c39670Isy, 2);
                    C42769KKq c42769KKq = new C42769KKq();
                    c42769KKq.A01 = c43984KobA00;
                    c42769KKq.A00 = c39670Isy;
                    c42773KKu = c42769KKq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -1373753777:
                if (strA00.equals("META_AI_PSI_MESSAGES_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39669Isx c39669Isx = (C39669Isx) kl1;
                    C24750yX.A0G(c39669Isx, 2);
                    C42774KKv c42774KKv = new C42774KKv();
                    c42774KKv.A01 = c43984KobA00;
                    c42774KKv.A00 = c39669Isx;
                    c42773KKu = c42774KKv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -1319107088:
                if (strA00.equals("WRITE_WITH_AI_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39663Isr c39663Isr = (C39663Isr) kl1;
                    C24750yX.A0G(c39663Isr, 2);
                    C42775KKw c42775KKw = new C42775KKw();
                    c42775KKw.A01 = c43984KobA00;
                    c42775KKw.A00 = c39663Isr;
                    c42773KKu = c42775KKw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -1307066044:
                if (strA00.equals("AI_MEDIA_IMPLEMENTATION")) {
                    C39660Iso c39660Iso = (C39660Iso) kl1;
                    C24750yX.A0G(c39660Iso, 2);
                    C42768KKp c42768KKp = new C42768KKp();
                    c42768KKp.A01 = c43984KobA00;
                    c42768KKp.A00 = c39660Iso;
                    c42773KKu = c42768KKp;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -875682528:
                if (strA00.equals("META_AI_APP_INSTALL")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39665Ist c39665Ist = (C39665Ist) kl1;
                    C24750yX.A0G(c39665Ist, 2);
                    C42770KKr c42770KKr = new C42770KKr();
                    c42770KKr.A01 = c43984KobA00;
                    c42770KKr.A00 = c39665Ist;
                    c42773KKu = c42770KKr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -677857216:
                if (strA00.equals("AI_LOOKUP_IMPLEMENTATION")) {
                    C39664Iss c39664Iss = (C39664Iss) kl1;
                    C24750yX.A0G(c39664Iss, 2);
                    C42767KKo c42767KKo = new C42767KKo();
                    c42767KKo.A01 = c43984KobA00;
                    c42767KKo.A00 = c39664Iss;
                    c42773KKu = c42767KKo;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -595036756:
                str3 = "TASK_IMPLEMENTATION";
                if (strA00.equals(str3)) {
                    C07260Aa.A04(c43984KobA00, 1);
                    kl0 = new KL3((C39671Isz) kl1, c43984KobA00);
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -138246698:
                str4 = "P13N_TRANSPARENCY_IMPLEMENTATION";
                if (strA00.equals(str4)) {
                    kl0 = kl1;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case -98278139:
                if (strA00.equals("PERSISTENT_PROMPT_SHEET_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39662Isq c39662Isq = (C39662Isq) kl1;
                    C24750yX.A0G(c39662Isq, 2);
                    C42772KKt c42772KKt = new C42772KKt();
                    c42772KKt.A01 = c43984KobA00;
                    c42772KKt.A00 = c39662Isq;
                    c42773KKu = c42772KKt;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 2402146:
                if (strA00.equals("NOOP")) {
                    throw new C25040zi(C18M.A00(812));
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 356456382:
                str2 = "CONTEXTUAL_TASK_IMPLEMENTATION";
                if (strA00.equals(str2)) {
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 564223482:
                if (strA00.equals("DETERMINISTIC_THREAD_IMPLEMENTATION")) {
                    C07260Aa.A04(c43984KobA00, 1);
                    C39667Isv c39667Isv = (C39667Isv) kl1;
                    C24750yX.A0G(c39667Isv, 2);
                    C42773KKu c42773KKu2 = new C42773KKu();
                    c42773KKu2.A01 = c43984KobA00;
                    c42773KKu2.A00 = c39667Isv;
                    c42773KKu = c42773KKu2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kl0 = c42773KKu;
                    AbstractC47449MiJ.A00(context, mu6A01, kl0, anonymousClass473A01, new C36193HIv(context, fragmentActivity, kl1, interfaceC44492KxZ, str, 7));
                    return;
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 1118276764:
                str4 = "SBS_SURVEY_SHEET_IMPLEMENTATION";
                if (strA00.equals(str4)) {
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 1410162646:
                str4 = "AI_PLANNER_IMPLEMENTATION";
                if (strA00.equals(str4)) {
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            case 1562092788:
                str3 = "TASK_MANAGEMENT_IMPLEMENTATION";
                if (strA00.equals(str3)) {
                }
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
            default:
                throw C18O.A0T("No implementation bound to key: %s", new Object[]{strA00});
        }
    }
}

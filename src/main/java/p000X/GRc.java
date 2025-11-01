package p000X;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.google.common.collect.ImmutableList;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GRc {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public HNL A0C;

    public static final DialogInterfaceC37358Hog A00(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, HNM hnm, MigColorScheme migColorScheme, G4I g4i, GRc gRc, String str, String str2, String str3, String str4, String str5, int i, int i2) throws ParseException {
        C273418w.A0G(gRc.A06);
        ImmutableList immutableListA01 = ((GCY) C273418w.A0D(gRc.A05)).A01(threadKey);
        C32823Fcq c32823Fcq = new C32823Fcq();
        c32823Fcq.A04 = fbUserSession;
        c32823Fcq.A01 = context;
        c32823Fcq.A08 = threadKey;
        c32823Fcq.A0C = immutableListA01;
        c32823Fcq.A00 = i2;
        c32823Fcq.A0A = migColorScheme;
        c32823Fcq.A07 = enumC28011By;
        c32823Fcq.A0B = g4i;
        c32823Fcq.A05 = C273518x.A00(131187);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        while (c4ggA0e.hasNext()) {
            C35511Gta c35511Gta = (C35511Gta) c4ggA0e.next();
            if (!ThreadKey.A0i(c32823Fcq.A08) || c35511Gta.A01 != C0RG.A0Y) {
                C24750yX.A0F(c35511Gta);
                arrayListA0t.add(c35511Gta);
            }
        }
        int size = arrayListA0t.size();
        String[] strArr = new String[size];
        for (int i3 = 0; i3 < size; i3++) {
            strArr[i3] = ((C35511Gta) arrayListA0t.get(i3)).A02;
        }
        Context context2 = c32823Fcq.A01;
        C273318u.A05(context2, 68401);
        MigColorScheme migColorScheme2 = c32823Fcq.A0A;
        if (migColorScheme2 == null) {
            migColorScheme2 = (MigColorScheme) C273318u.A05(context2, 66203);
        }
        C23061AwO c23061AwOA01 = C93784aG.A01(context2, new GwO(c32823Fcq, arrayListA0t), migColorScheme2, AbstractC061004r.A07(strArr), c32823Fcq.A00);
        if (str != null) {
            LithoView lithoView = new LithoView(c32823Fcq.A01, (AttributeSet) null);
            C41681s6 c41681s6 = lithoView.A0A;
            C26u c26uA00 = C26D.A00(c41681s6);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme2, 0);
            c2heA0n.A2h(i);
            c2heA0n.A2U();
            c2heA0n.A2Y();
            EnumC45451zD enumC45451zD = EnumC45451zD.A06;
            AbstractC165617oR.A1D(c2heA0n, enumC45451zD);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
            int iA00 = enumC45451zD.A00();
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
            c2heA0n.A1t(anonymousClass277, iA00 + enumC45451zD2.A00());
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
            c2heA0n.A1t(anonymousClass2772, enumC45451zD.A00() + enumC45451zD2.A00());
            c26uA00.A2O(c2heA0n);
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme2, str, 0);
            c2heA0h.A2V();
            c2heA0h.A2c();
            AbstractC165617oR.A1D(c2heA0h, EnumC45451zD.A03);
            c2heA0h.A1t(anonymousClass277, enumC45451zD.A00() + enumC45451zD2.A00());
            c2heA0h.A1t(anonymousClass2772, enumC45451zD.A00() + enumC45451zD2.A00());
            c26uA00.A2O(c2heA0h);
            lithoView.A11(c26uA00.A00);
            ((HT8) c23061AwOA01).A00.A0E = lithoView;
        } else {
            c23061AwOA01.A0M(i);
        }
        c23061AwOA01.A0G(new DialogInterfaceOnClickListenerC34455GTk(c32823Fcq, str2, str3, str4, str5, arrayListA0t, i), context2.getString(2132021612));
        c23061AwOA01.A0E(c32823Fcq.A02, context2.getString(2132021593));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA01.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new GUW(arrayListA0t, c32823Fcq, 3));
        c32823Fcq.A03 = dialogInterfaceC37358HogA0L;
        c32823Fcq.A09 = hnm;
        c32823Fcq.A02 = new GTN();
        c32823Fcq.A06 = C273318u.A01(context, 101059);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32823Fcq.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, C35511Gta c35511Gta, FL9 fl9, EnumC32452FKu enumC32452FKu, GRc gRc, String str) {
        if (threadKey != null) {
            ((C34142G8t) C273418w.A0D(gRc.A07)).A00(threadKey, c35511Gta, fl9, enumC32452FKu, str, C18O.A1W(enumC28011By, EnumC28011By.A09));
        }
        if (enumC32452FKu == EnumC32452FKu.A03 || enumC32452FKu == EnumC32452FKu.A04) {
            gRc.A05(fbUserSession, threadKey, c35511Gta);
            if (threadKey == null) {
                GC7 gc7 = (GC7) AbstractC165617oR.A0m(gRc.A00, fbUserSession, 101048);
                NotificationSetting notificationSettingA00 = ECH.A0Q(gRc.A09).A00();
                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                c2l6A0v.A0s("enabled", notificationSettingA00.A03);
                c2l6A0v.A0o("mutedUntilSeconds", notificationSettingA00.A00);
                c2l6A0v.A0s("automaticallyMuted", notificationSettingA00.A01);
                c2l6A0v.A0s("chatheadDisabled", notificationSettingA00.A02);
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30494EPz.A00(ECH.A08(gc7.A01)), "toggle_notification_pref");
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A04(c2l6A0v, "after");
                    abstractC62122riA0G.A03();
                }
            }
        }
        EnumC32452FKu enumC32452FKu2 = EnumC32452FKu.A02;
        if (enumC32452FKu == enumC32452FKu2 || enumC32452FKu == EnumC32452FKu.A04) {
            if (threadKey != null) {
                A02(fbUserSession, threadKey, c35511Gta, gRc);
            } else if (enumC32452FKu == enumC32452FKu2 && ECJ.A1P(gRc.A00, 98344) && C18N.A1X(C273418w.A09(gRc.A04), 36316143216044614L)) {
                long jA00 = c35511Gta.A00.A00();
                C48c c48cA0A = C273418w.A0A(gRc.A02);
                c48cA0A.CkB(C1DM.A3P, jA00);
                c48cA0A.commit();
            }
        } else if (threadKey == null) {
        }
        HNL hnl = gRc.A0C;
        if (hnl != null) {
            hnl.CGe(fbUserSession, c35511Gta.A01);
        }
    }

    public static final void A02(FbUserSession fbUserSession, ThreadKey threadKey, C35511Gta c35511Gta, GRc gRc) {
        long jA00 = (c35511Gta != null ? c35511Gta.A00 : NotificationSetting.A06).A00();
        C28051Cd c28051Cd = C1DM.A08;
        C28051Cd c28051CdA05 = C5S3.A05(threadKey);
        C48c c48cA0A = C273418w.A0A(gRc.A02);
        c48cA0A.CkB(c28051CdA05, jA00);
        c48cA0A.commit();
        C32720Fa5 c32720Fa5 = (C32720Fa5) AbstractC165617oR.A0m(gRc.A00, fbUserSession, 98424);
        boolean zA1W = C18O.A1W(c35511Gta != null ? c35511Gta.A01 : null, C0RG.A0j);
        C877146l c877146l = (C877146l) C273418w.A0D(c32720Fa5.A01);
        String strA00 = C112785Qg.A00(c32720Fa5.A03, threadKey);
        Date dateA14 = ECI.A14(jA00);
        if (zA1W) {
            dateA14 = null;
        }
        c877146l.A0G(strA00, dateA14, 1);
    }

    public static final void A03(ThreadKey threadKey, NotificationSetting notificationSetting, GRc gRc) {
        if (threadKey != null) {
            C28051Cd c28051Cd = C1DM.A08;
            C28051Cd c28051CdA07 = C5S3.A07(threadKey);
            C48c c48cA0A = C273418w.A0A(gRc.A02);
            c48cA0A.CkB(c28051CdA07, notificationSetting.A00());
            c48cA0A.commit();
            ((C100884nR) C273418w.A0D(gRc.A0A)).A06("thread_mute", null);
            ((C100884nR) C273418w.A0D(gRc.A0A)).A06("thread_mute", threadKey.toString());
        } else {
            ((C100884nR) C273418w.A0D(gRc.A0A)).A06("global_mute", null);
        }
        ((C1OF) C273418w.A0D(gRc.A03)).A0N(false);
    }

    public final DialogInterfaceC37358Hog A04(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu, HNL hnl, HNM hnm, MigColorScheme migColorScheme, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.A0C = hnl;
        return A00(context, fbUserSession, enumC28011By, threadKey, hnm, migColorScheme, new G4I(fbUserSession, fl9, enumC32452FKu, this, str), this, str2, str3, str4, str5, str6, C2TH.A04(ECF.A0p(threadKey, AbstractC93754aD.A0m(this.A00, fbUserSession, 16671))) ? 2132034248 : 2132034247, i);
    }

    public final void A05(FbUserSession fbUserSession, ThreadKey threadKey, C35511Gta c35511Gta) {
        NotificationSetting notificationSetting;
        C1070751e c1070751eA0G;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        int iA02;
        MailboxCallback c28288DTi;
        C24750yX.A0G(c35511Gta, 1);
        if (threadKey != null) {
            C32720Fa5 c32720Fa5 = (C32720Fa5) AbstractC93754aD.A0m(this.A00, fbUserSession, 98424);
            notificationSetting = c35511Gta.A00;
            long j = notificationSetting.A00;
            boolean zA1W = C18O.A1W(c35511Gta.A01, C0RG.A0j);
            if (threadKey.A1D()) {
                if (zA1W) {
                    C37781kC c37781kC = (C37781kC) C273418w.A0D(c32720Fa5.A02);
                    long j2 = threadKey.A01;
                    interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                    c1070751eA0G = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    iA02 = AbstractC62092re.A02(c1070751eA0G, "runTamClientThreadMuteIndefinitely");
                    c28288DTi = new C59119TiW(c1070751eA0G, c37781kC, iA02, 11, j2);
                } else {
                    long jA00 = (j * 1000) - C273418w.A00(c32720Fa5.A00);
                    C37781kC c37781kC2 = (C37781kC) C273418w.A0D(c32720Fa5.A02);
                    long j3 = threadKey.A01;
                    interfaceExecutorC879147rA0P = C18N.A0P(c37781kC2, 0);
                    c1070751eA0G = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    iA02 = AbstractC62092re.A02(c1070751eA0G, "runTamClientThreadMuteUntil");
                    c28288DTi = new C28288DTi(c1070751eA0G, c37781kC2, iA02, 4, j3, jA00);
                }
                C18N.A1U(C18P.A1V(c1070751eA0G, interfaceExecutorC879147rA0P, c28288DTi, false), iA02);
            } else {
                c1070751eA0G = ((C877146l) C273418w.A0D(c32720Fa5.A01)).A0G(C112785Qg.A00(c32720Fa5.A03, threadKey), zA1W ? null : ECI.A14(j), 0);
            }
            C24750yX.A0F(c1070751eA0G);
        } else {
            HRV hrv = (HRV) AbstractC93744aC.A0f(this.A00, 98526);
            notificationSetting = c35511Gta.A00;
            hrv.DJD(fbUserSession, notificationSetting.A00);
        }
        ThreadKey threadKey2 = null;
        A03(threadKey == null ? null : C2PZ.A00(threadKey), notificationSetting, this);
        if (threadKey != null) {
            if (ThreadKey.A0q(threadKey)) {
                threadKey = ThreadKey.A0M(threadKey.A02, threadKey.A05);
            }
            threadKey2 = threadKey;
        }
        A03(threadKey2, notificationSetting, this);
    }
}

package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188108ti implements InterfaceC22152Agc {
    public static final CallerContext A0Z = CallerContext.A0B("VideoMessageRenderer");
    public static final C53F A0a;
    public boolean A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C145766rE A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final HV7 A0E;
    public final C207789tZ A0F;
    public final C188658uq A0G;
    public final InterfaceC22181AhA A0H;
    public final InterfaceC22189AhI A0I;
    public final InterfaceC147926v3 A0J;
    public final C0K4 A0K;
    public final C0K4 A0L;
    public final C0K4 A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final Fragment A0Q;
    public final C19p A0R;
    public final C273418w A0S;
    public final HRG A0T;
    public final InterfaceC21903AcN A0U;
    public final C46F A0V;
    public final InterfaceC22045Aeh A0W;
    public final AnonymousClass713 A0X;
    public final boolean A0Y;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A03(-16777216);
        A0a = new C53F(c53gA0E);
    }

    public C188108ti(Context context, Fragment fragment, HRG hrg, HV7 hv7, C207789tZ c207789tZ, C188658uq c188658uq, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC22181AhA interfaceC22181AhA, AnonymousClass713 anonymousClass713, InterfaceC22189AhI interfaceC22189AhI, InterfaceC147926v3 interfaceC147926v3, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A0O = z;
        this.A0Y = z2;
        this.A0T = hrg;
        this.A0X = anonymousClass713;
        this.A0H = interfaceC22181AhA;
        this.A0I = interfaceC22189AhI;
        this.A0E = hv7;
        this.A0P = z3;
        this.A0J = interfaceC147926v3;
        this.A0Q = fragment;
        this.A0V = c46f;
        this.A0W = interfaceC22045Aeh;
        this.A0N = z4;
        this.A0G = c188658uq;
        this.A0F = c207789tZ;
        this.A0U = AnonymousClass709.A0l;
        this.A0D = C273318u.A00(66687);
        Integer num = C0RG.A01;
        this.A0K = C187108rC.A06(num, this, 2);
        this.A0B = C273318u.A01(context, 66203);
        this.A07 = C273318u.A00(164136);
        this.A09 = C273318u.A00(67609);
        this.A08 = C273318u.A01(context, 69209);
        this.A0S = AbstractC93734aB.A0b();
        this.A06 = C273518x.A00(16691);
        this.A0C = C273518x.A00(69201);
        this.A0M = C187108rC.A06(num, this, 4);
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A0R = c19pA0L;
        this.A02 = c19pA0L.A02();
        this.A04 = C273518x.A00(65824);
        this.A05 = C273518x.A00(49291);
        this.A0L = C187108rC.A06(num, this, 3);
        this.A0A = C273518x.A00(69208);
        this.A03 = new C145766rE(EnumC145746rC.A02);
    }

    public static final C2CD A00(VideoAttachment videoAttachment, int i) {
        Uri uri = videoAttachment.A0B;
        if (uri == null) {
            return null;
        }
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A0C = new BPD(i, 1.0f, 16777215);
        return c2f8A01.A04();
    }

    private final C4ZN A01(InterfaceC21908AcS interfaceC21908AcS) {
        C142676lq c142676lq = (C142676lq) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C142676lq.A01);
        if ((c142676lq != null ? c142676lq.A00 : null) == EnumC142686lr.A03) {
            return ((C85Z) C273418w.A0D(this.A09)).A00();
        }
        return null;
    }

    private final InterfaceC90164Io A02() {
        return (InterfaceC90164Io) this.A0S.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C196529Nv A03(C44101wk c44101wk, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        boolean z2;
        boolean z3;
        Uri uri;
        C1282862g c1282862gB3z;
        C188728ux c188728ux = (C188728ux) C273418w.A0D(this.A0A);
        FbUserSession fbUserSession = this.A02;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C113945We c113945We = (C113945We) c131016Ek.A00;
        VideoAttachment videoAttachment = c113945We.A00;
        int iHashCode = videoAttachment.A0G.hashCode();
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322997986217659L)) {
            C273418w.A0C(c188728ux.A00).markerAnnotate(595461397, iHashCode, "player_type", "rvp");
        }
        C140766iF c140766iF = (C140766iF) c113945We.B09(C1296968u.A00);
        InterfaceC22189AhI interfaceC22189AhI = this.A0I;
        if (interfaceC22189AhI == null || (c1282862gB3z = interfaceC22189AhI.B3z(C41681s6.A00(c44101wk), C0RG.A0C)) == null) {
            z = false;
        } else {
            z = true;
            if (c1282862gB3z.A00 == null) {
            }
        }
        C142676lq c142676lq = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
        EnumC142686lr enumC142686lr = c142676lq != null ? c142676lq.A00 : null;
        boolean zA1W = C18O.A1W(enumC142686lr, EnumC142686lr.A03);
        C0K4 c0k4 = this.A0K;
        ((KHB) c0k4.getValue()).A02 = z;
        ((KHB) c0k4.getValue()).A01 = zA1W;
        C207789tZ c207789tZ = this.A0F;
        View.OnClickListener onClickListener = c207789tZ != null ? AbstractC169587wD.A00(interfaceC21908AcS) ? null : (View.OnClickListener) c207789tZ.A03.getValue() : null;
        ((KHB) c0k4.getValue()).A00 = onClickListener;
        if (!this.A00) {
            z2 = onClickListener != null;
        }
        this.A00 = z2;
        if (enumC142686lr == null) {
            z3 = z2;
        }
        C188738uz c188738uz = (C188738uz) C273418w.A0D(this.A0D);
        KHB khb = (KHB) c0k4.getValue();
        C273418w.A0G(this.A07);
        Context context = c44101wk.A0C;
        Fragment fragment = this.A0Q;
        Context context2 = this.A01;
        C28449Dau c28449Dau = new C28449Dau(context2, fbUserSession, C0RG.A01.intValue() != 0 ? "fullscreen_view" : "bottom_menu", "video");
        C18P.A1I(fbUserSession, context);
        KHA kha = new KHA();
        kha.A02 = fbUserSession;
        kha.A00 = context;
        kha.A01 = fragment;
        kha.A04 = c28449Dau;
        kha.A03 = C273318u.A01(context, 164135);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HV7 hv7 = this.A0E;
        C2CD c2cdA00 = A00(videoAttachment, 1);
        PlayerOrigin playerOrigin = PlayerOrigin.A0X;
        EnumC132026Jf enumC132026Jf = this.A0O ? EnumC132026Jf.A02 : EnumC132026Jf.A03;
        E94 e94 = ((C188668ur) this.A0M.getValue()).A01;
        C4ZN c4znA01 = A01(interfaceC21908AcS);
        boolean z4 = this.A0P;
        InterfaceC147926v3 interfaceC147926v3 = this.A0J;
        Map mapAyY = null;
        if (interfaceC147926v3 != null && (uri = videoAttachment.A0C) != null) {
            mapAyY = interfaceC147926v3.AyY(fbUserSession, c113945We, new C83B(AnonymousClass839.A00(context2, uri)), 0);
        }
        boolean zA05 = A05(c113945We);
        InterfaceC22046Aei interfaceC22046Aei = (InterfaceC22046Aei) this.A0L.getValue();
        String str = c113945We.A0A;
        C6BA c6ba = C6BA.A01;
        AbstractC165617oR.A1U(c188738uz, 4, e94);
        C24750yX.A0G(c6ba, 13);
        C24750yX.A0G(interfaceC22046Aei, 23);
        C196529Nv c196529Nv = new C196529Nv();
        c196529Nv.A00 = fbUserSession;
        c196529Nv.A0A = c113945We;
        c196529Nv.A06 = playerOrigin;
        c196529Nv.A0C = c188738uz;
        c196529Nv.A08 = khb;
        c196529Nv.A07 = kha;
        c196529Nv.A05 = enumC132026Jf;
        c196529Nv.A0D = e94;
        c196529Nv.A0E = c140766iF;
        c196529Nv.A01 = c2cdA00;
        c196529Nv.A04 = c6ba;
        c196529Nv.A02 = c4znA01;
        c196529Nv.A0K = z3;
        c196529Nv.A0I = true;
        c196529Nv.A0B = interfaceC22189AhI;
        c196529Nv.A03 = hv7;
        c196529Nv.A0J = z4;
        c196529Nv.A0G = mapAyY;
        c196529Nv.A0H = zA05;
        c196529Nv.A09 = interfaceC22046Aei;
        c196529Nv.A0F = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196529Nv;
    }

    private final boolean A04(C2ZY c2zy) {
        List listA1H = AbstractC16250gj.A1H(C2ZY.A08, C2ZY.A02, C2ZY.A06);
        if (!(C18N.A1X(C1CO.A03(), 72341079061502448L) && this.A0Y) && this.A0O) {
            return listA1H.contains(c2zy);
        }
        return true;
    }

    private final boolean A05(C113945We c113945We) {
        int iA08;
        EnumC116775eD enumC116775eD;
        C116785eE c116785eEA04;
        if (!this.A0O) {
            return false;
        }
        int i = (int) c113945We.A00.A07;
        if (i < 0) {
            i = 0;
        }
        List listA1H = AbstractC16250gj.A1H(C2ZY.A08, C2ZY.A02, C2ZY.A06);
        if (!C18N.A1X(A02(), 36322997987528389L) || listA1H.contains(c113945We.A04)) {
            String strA0k = C18O.A0k(A02(), 36885947940996753L);
            if (strA0k.length() > 0 && (c116785eEA04 = AbstractC116675e3.A04((enumC116775eD = EnumC116775eD.A0E), strA0k)) != null && c116785eEA04.A01 == enumC116775eD && AbstractC116675e3.A01(EnumC116765eC.A03, c116785eEA04, true) == 1) {
                return false;
            }
            C0M4 c0m4 = this.A04.A00;
            if (!((FbNetworkManager) c0m4.get()).A0P() || i <= 0 || (!C18N.A1X(A02(), 36322997986545342L) && ((iA08 = C18N.A08(A02(), 36604472961932496L)) <= 0 || i > iA08))) {
                if (((FbNetworkManager) c0m4.get()).A0S() && i > 0) {
                    if (!C18N.A1X(A02(), 36322997986610879L)) {
                        int iA082 = C18N.A08(A02(), 36604472961998033L);
                        if (iA082 > 0 && i <= iA082) {
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A0U;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0397  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C26u c26uA01;
        VideoAttachment videoAttachment;
        boolean z;
        boolean z2;
        C1GB c188218tu;
        boolean z3;
        String string;
        String str;
        HRG hrg;
        Integer num;
        C1GB c1730085z;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        C113945We c113945We = (C113945We) ((C131016Ek) interfaceC21908AcS).A00;
        VideoAttachment videoAttachment2 = c113945We.A00;
        AnonymousClass713 anonymousClass713 = this.A0X;
        if (anonymousClass713 == null || !anonymousClass713.A02(c113945We)) {
            C0K4 c0k4 = this.A0M;
            C188668ur c188668ur = (C188668ur) c0k4.getValue();
            if (c188668ur.A00 != null) {
                String str2 = videoAttachment2.A0G;
                C24750yX.A0C(str2);
                c188668ur.A02.put(str2, interfaceC21908AcS);
            }
            C0M4 c0m4 = this.A0A.A00;
            C188728ux c188728ux = (C188728ux) c0m4.get();
            FbUserSession fbUserSession = this.A02;
            String str3 = videoAttachment2.A0G;
            int iHashCode = str3.hashCode();
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36322997986217659L)) {
                C273418w.A0C(c188728ux.A00).markerStart(595461397, iHashCode);
            }
            InterfaceC22045Aeh interfaceC22045Aeh = this.A0W;
            Long lValueOf = interfaceC22045Aeh != null ? Long.valueOf(interfaceC22045Aeh.AZn(interfaceC21908AcS)) : null;
            C0M4 c0m42 = this.A05.A00;
            if (!((FbVpsController) c0m42.get()).A0K()) {
                ((FbVpsController) c0m42.get()).A0E((C50942OhO) AbstractC29061Hl.A06(fbUserSession, 147562));
            }
            c26uA01 = C26D.A01(c44101wk, null, 0);
            boolean z4 = this.A0O;
            boolean z5 = c113945We.A0F;
            InterfaceC90164Io interfaceC90164IoA02 = A02();
            if (!z4 ? !C18N.A1X(interfaceC90164IoA02, 36320455363543424L) : !C18N.A1X(interfaceC90164IoA02, 36320455363477887L)) {
                C188658uq c188658uq = this.A0G;
                C188728ux c188728ux2 = (C188728ux) c0m4.get();
                if (C1CO.A0C(36322997986217659L)) {
                    C273418w.A0C(c188728ux2.A00).markerAnnotate(595461397, iHashCode, "player_type", "groot");
                }
                C140766iF c140766iF = (C140766iF) c113945We.B09(C1296968u.A00);
                Uri uri = videoAttachment2.A0C;
                if (uri == null || (string = uri.toString()) == null || (str = c113945We.A0A) == null) {
                    videoAttachment = videoAttachment2;
                } else {
                    String strAWc = ((InterfaceC22046Aei) this.A0L.getValue()).AWc(c113945We.A04, string, str);
                    C140756iD c140756iD = new C140756iD(videoAttachment2);
                    c140756iD.A0C = C0C4.A04(strAWc);
                    videoAttachment = new VideoAttachment(c140756iD);
                }
                C6IC c6ic = new C6IC(null, AbstractC165627oS.A0N());
                C207789tZ c207789tZ = this.A0F;
                Object value = (c207789tZ == null || AbstractC169587wD.A00(interfaceC21908AcS)) ? null : c207789tZ.A03.getValue();
                C2CD c2cdA00 = A00(videoAttachment, 1);
                int iB7V = C18N.A1X(A02(), 36320455364002180L) ? AbstractC165627oS.A0o(this.A0B).B7V() : -16777216;
                Object objA00 = this.A03.A00("inlinePluginPack", new C22500Ame(iB7V, 5, value, this), new Object[]{value});
                EnumC132026Jf enumC132026Jf = z4 ? EnumC132026Jf.A02 : EnumC132026Jf.A03;
                InterfaceC147926v3 interfaceC147926v3 = this.A0J;
                Map mapAyY = null;
                if (interfaceC147926v3 != null && uri != null) {
                    mapAyY = interfaceC147926v3.AyY(fbUserSession, c113945We, new C83B(AnonymousClass839.A00(this.A01, uri)), 0);
                }
                boolean zA05 = A05(c113945We);
                C4ZN c4znA01 = A01(interfaceC21908AcS);
                C0M4 c0m43 = this.A06.A00;
                boolean zA06 = ((C40691qE) c0m43.get()).A06("messenger_video_placeholder");
                boolean zA062 = ((C40691qE) c0m43.get()).A06(C18N.A1X(A02(), 36310632781972437L) ? "semi_free_messenger_placeholder" : "messenger_video_placeholder");
                C0M4 c0m44 = this.A0D.A00;
                C188738uz c188738uz = (C188738uz) c0m44.get();
                boolean z6 = this.A0P;
                String str4 = c113945We.A0A;
                C24750yX.A0G(c188738uz, 6);
                int i2 = videoAttachment.A06;
                int i3 = videoAttachment.A03;
                C273418w.A0G(c188738uz.A00);
                C188158tn c188158tn = new C188158tn(i2, i3);
                C188168to c188168to = C188168to.A00;
                ImmutableMap.Builder builderA0O = C18O.A0O();
                if (zA06) {
                    builderA0O.put("HidePreviewPlayButton", Boolean.valueOf(zA06));
                }
                if (zA062) {
                    builderA0O.put("HideVideoCoverImage", Boolean.valueOf(zA062));
                }
                CallerContext callerContext = AbstractC188908vH.A00;
                C24750yX.A0C(callerContext);
                Boolean boolValueOf = Boolean.valueOf(z5);
                if (str4 != null) {
                    boolean z7 = str4.length() == 0;
                    C6J9 c6j9A02 = c188168to.A02(fbUserSession, callerContext, c2cdA00, c4znA01, c6ba, enumC132026Jf, c188158tn, videoAttachment, c140766iF, builderA0O, boolValueOf, Boolean.valueOf(!z7), mapAyY, z6, zA05);
                    ArrayList arrayListA1E = AbstractC16250gj.A1E((C8u4) objA00);
                    ArrayList arrayListA1E2 = AbstractC16250gj.A1E((InterfaceC44469KxB) C273418w.A0D(this.A08));
                    C188738uz c188738uz2 = (C188738uz) c0m44.get();
                    InterfaceC22189AhI interfaceC22189AhI = this.A0I;
                    HV7 hv7 = this.A0E;
                    PlayerOrigin playerOrigin = PlayerOrigin.A0Y;
                    C6I3 c6i3 = C6I3.A0F;
                    E94 e94 = ((C188668ur) c0k4.getValue()).A01;
                    boolean zA1X = C18N.A1X(A02(), 36320455363281278L);
                    boolean zA1X2 = C18N.A1X(A02(), 36320455363674497L);
                    if (C18N.A1X(A02(), 36322997986676416L)) {
                        ActivityManager activityManagerA0C = AbstractC165637oT.A0C(c44101wk.A0C.getApplicationContext());
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManagerA0C.getMemoryInfo(memoryInfo);
                        if (!z4) {
                            boolean z8 = C18N.A1X(C1CO.A03(), 72341079060453866L);
                            if (C18N.A1X(C1CO.A03(), 72341079061436911L)) {
                                boolean z9 = ((FbNetworkManager) C273418w.A0D(this.A04)).A0R();
                                if (!memoryInfo.lowMemory && z9 && A04(c113945We.A04)) {
                                    z = true;
                                    if (!z8) {
                                    }
                                    if (z4) {
                                        z2 = false;
                                        c188218tu = new C188218tu(fbUserSession, c2cdA00, c4znA01, hv7, c6ba, c6i3, enumC132026Jf, playerOrigin, c6j9A02, c6ic, c188658uq, videoAttachment, interfaceC22189AhI, c188738uz2, e94, c140766iF, boolValueOf, lValueOf, str4, arrayListA1E, arrayListA1E2, mapAyY, iB7V, zA06, zA062, zA1X, z6, zA05, zA1X2, z, z2);
                                    }
                                } else {
                                    z = false;
                                    if (z4 || !C18N.A1X(C1CO.A03(), 72341079059798502L)) {
                                        z2 = false;
                                        c188218tu = new C188218tu(fbUserSession, c2cdA00, c4znA01, hv7, c6ba, c6i3, enumC132026Jf, playerOrigin, c6j9A02, c6ic, c188658uq, videoAttachment, interfaceC22189AhI, c188738uz2, e94, c140766iF, boolValueOf, lValueOf, str4, arrayListA1E, arrayListA1E2, mapAyY, iB7V, zA06, zA062, zA1X, z6, zA05, zA1X2, z, z2);
                                    } else {
                                        String strA0k = C18O.A0k(C1CO.A03(), 72904029013410128L);
                                        EnumC116775eD enumC116775eD = EnumC116775eD.A0C;
                                        C116785eE c116785eEA04 = AbstractC116675e3.A04(enumC116775eD, strA0k);
                                        if (c116785eEA04 == null || c116785eEA04.A01 != enumC116775eD) {
                                            z3 = false;
                                            boolean zA04 = !C18N.A1X(C1CO.A03(), 72341079060257257L) ? A04(c113945We.A04) : true;
                                            if (z3) {
                                                z2 = true;
                                                if (!zA04) {
                                                }
                                                c188218tu = new C188218tu(fbUserSession, c2cdA00, c4znA01, hv7, c6ba, c6i3, enumC132026Jf, playerOrigin, c6j9A02, c6ic, c188658uq, videoAttachment, interfaceC22189AhI, c188738uz2, e94, c140766iF, boolValueOf, lValueOf, str4, arrayListA1E, arrayListA1E2, mapAyY, iB7V, zA06, zA062, zA1X, z6, zA05, zA1X2, z, z2);
                                            }
                                        } else {
                                            z3 = true;
                                            if (AbstractC116675e3.A01(EnumC116765eC.A03, c116785eEA04, true) != 1) {
                                            }
                                            if (!C18N.A1X(C1CO.A03(), 72341079060257257L)) {
                                            }
                                            if (z3) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return c26uA01.A00;
            }
            c188218tu = A03(c44101wk, interfaceC21908AcS);
            AbstractC138016dJ.A01(c188218tu, str3);
            c26uA01.A2P(c188218tu);
            C46F c46f = this.A0V;
            if (c46f == null || lValueOf == null) {
                MediaResource mediaResource = videoAttachment2.A0E;
                if (mediaResource != null && (hrg = this.A0T) != null && ((num = hrg.BFW(mediaResource).A03) == C0RG.A01 || num == C0RG.A0C)) {
                    C9JR c9jrA05 = C196869Pf.A05(c44101wk);
                    c9jrA05.A0R();
                    c9jrA05.A12(0.0f);
                    c9jrA05.A1v(AnonymousClass277.HORIZONTAL, 0.0f);
                    c9jrA05.A1A(C01882._name_removed__res_0x7f19001f);
                    c9jrA05.A01.A02 = mediaResource;
                    c9jrA05.A02.set(1);
                    int iB7P = AbstractC165627oS.A0o(this.A0B).B7P();
                    C196869Pf c196869Pf = c9jrA05.A01;
                    c196869Pf.A00 = iB7P;
                    BitSet bitSet = c9jrA05.A02;
                    bitSet.set(0);
                    c196869Pf.A01 = hrg;
                    bitSet.set(2);
                    AbstractC88894Cm.A03(bitSet, c9jrA05.A03);
                    c9jrA05.A0D();
                    c1730085z = c9jrA05.A01;
                }
                return c26uA01.A00;
            }
            c1730085z = new C1730085z(c46f, lValueOf.longValue());
        } else {
            C188738uz c188738uz3 = (C188738uz) C273418w.A0D(this.A0D);
            int i4 = videoAttachment2.A06;
            int i5 = videoAttachment2.A03;
            C273418w.A0G(c188738uz3.A00);
            C188158tn c188158tn2 = new C188158tn(i4, i5);
            C188358uM c188358uMA00 = C188158tn.A00(c188158tn2, Integer.MAX_VALUE);
            c26uA01 = C26D.A00(c44101wk);
            C28u c28u = C28u.CENTER;
            c26uA01.A2R(c28u);
            c26uA01.A2V();
            C53E c53eA06 = C53C.A06(c44101wk);
            c53eA06.A2T(A0Z);
            c53eA06.A2R(A0a);
            c53eA06.A2S(C53Y.A01(A00(videoAttachment2, 16)));
            c53eA06.A2O(c188158tn2.getAspectRatio());
            c53eA06.A1D(c188358uMA00.A01);
            c53eA06.A1C(c188358uMA00.A00);
            c53eA06.A0D();
            c26uA01.A2P(c53eA06.A00);
            C78993ln c78993lnA05 = C78983lm.A05(c44101wk);
            C78983lm c78983lm = c78993lnA05.A00;
            c78983lm.A00 = -1;
            c78983lm.A01 = ((AbstractC88894Cm) c78993lnA05).A02.A05(C01882._name_removed__res_0x7f19002f);
            c78993lnA05.A2T(C01882._name_removed__res_0x7f190027);
            c78993lnA05.A2S(C01872._name_removed__res_0x7f180036);
            c78993lnA05.A0R();
            c78993lnA05.A1o(c28u);
            c1730085z = c78993lnA05.A2O();
        }
        c26uA01.A2P(c1730085z);
        return c26uA01.A00;
    }
}

package p000X;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.JzT */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42210JzT implements View.OnClickListener {
    public final /* synthetic */ C42026Ju5 A00;

    public ViewOnClickListenerC42210JzT(C42026Ju5 c42026Ju5) {
        this.A00 = c42026Ju5;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x00cf A[PHI: r3
      0x00cf: PHI (r3v4 X.JuR) = (r3v2 X.JuR), (r3v2 X.JuR), (r3v34 X.JuR) binds: [B:257:0x0093, B:261:0x009d, B:266:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00d6 A[PHI: r2 r3
      0x00d6: PHI (r2v5 X.Ivw) = (r2v4 X.Ivw), (r2v4 X.Ivw), (r2v93 X.Ivw) binds: [B:259:0x0097, B:261:0x009d, B:266:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r3v3 X.JuR) = (r3v2 X.JuR), (r3v2 X.JuR), (r3v34 X.JuR) binds: [B:259:0x0097, B:261:0x009d, B:266:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x03f6 A[PHI: r2 r5 r6
      0x03f6: PHI (r2v53 com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment) = 
      (r2v102 com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment)
      (r2v103 com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment)
      (r2v104 com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment)
     binds: [B:375:0x03f4, B:355:0x0395, B:357:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x03f6: PHI (r5v7 java.lang.String) = (r5v6 java.lang.String), (r5v8 java.lang.String), (r5v8 java.lang.String) binds: [B:375:0x03f4, B:355:0x0395, B:357:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x03f6: PHI (r6v6 X.0X0) = (r6v5 X.0X0), (r6v7 X.0X0), (r6v7 X.0X0) binds: [B:375:0x03f4, B:355:0x0395, B:357:0x039b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        C42041JuR c42041JuR;
        EnumC39851Ivw enumC39851Ivw;
        C39192IiH c39192IiH;
        boolean z;
        C56332fO c56332fO;
        int i;
        C0X0 childFragmentManager;
        String str;
        Dialog dialog;
        MontageMagicModBackdropFragment montageMagicModBackdropFragment;
        Uri uri;
        C42349K4c c42349K4c;
        C42041JuR c42041JuR2;
        EnumC39851Ivw enumC39851Ivw2;
        EnumC39851Ivw enumC39851Ivw3;
        C43961wV c43961wV;
        C43961wV c43961wV2;
        C43961wV c43961wV3;
        C43961wV c43961wV4;
        int iA05 = C0DX.A05(742624958);
        C42026Ju5 c42026Ju5 = this.A00;
        if (view == c42026Ju5.A0O || view == c42026Ju5.A0P) {
            C42349K4c c42349K4cA01 = C41842JqN.A01(c42026Ju5);
            C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4cA01);
            C6HV c6hv = c42349K4cA01.A16.A01.A0A;
            C24750yX.A0G(c6hv, 1);
            C41951JsL.A00(c41951JsLA0l).A02(EnumC81693qi.A0M, c6hv);
            C41624Jkf.A01(c42349K4cA01.A1E, "add_doodle");
            c42349K4cA01.A1L.D9g();
            c42041JuR = c42349K4cA01.A11;
            EnumC39851Ivw enumC39851Ivw4 = c42041JuR.A0s;
            enumC39851Ivw = EnumC39851Ivw.A0C;
            if (enumC39851Ivw4 == enumC39851Ivw || ((c39192IiH = c42041JuR.A0m) != null && c39192IiH.isEnabled())) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
            } else {
                C42041JuR.A0G(c42041JuR, enumC39851Ivw);
            }
        } else if (view == c42026Ju5.A0T) {
            C42349K4c c42349K4cA012 = C41842JqN.A01(c42026Ju5);
            C41951JsL c41951JsLA0l2 = AbstractC36437HSs.A0l(c42349K4cA012);
            C6HV c6hv2 = c42349K4cA012.A16.A01.A0A;
            C41951JsL.A01(c41951JsLA0l2, c6hv2).A02(EnumC81693qi.A1n, c6hv2);
            C41624Jkf.A01(c42349K4cA012.A1E, "add_art");
            c42349K4cA012.A1L.D9g();
            C42041JuR c42041JuR3 = c42349K4cA012.A11;
            EnumC39851Ivw enumC39851Ivw5 = c42041JuR3.A0s;
            EnumC39851Ivw enumC39851Ivw6 = EnumC39851Ivw.A06;
            if (enumC39851Ivw5 == enumC39851Ivw6 || enumC39851Ivw5 == EnumC39851Ivw.A09 || enumC39851Ivw5 == EnumC39851Ivw.A08) {
                enumC39851Ivw6 = EnumC39851Ivw.A0I;
            }
            C42041JuR.A0H(c42041JuR3, enumC39851Ivw6);
        } else if (view == c42026Ju5.A0Z) {
            C42349K4c.A0F(C41842JqN.A00(c42026Ju5).A00);
        } else if (view == c42026Ju5.A0U) {
            C42349K4c c42349K4cA013 = C41842JqN.A01(c42026Ju5);
            C41951JsL c41951JsLA0l3 = AbstractC36437HSs.A0l(c42349K4cA013);
            C6HV c6hv3 = c42349K4cA013.A16.A01.A0A;
            C41951JsL.A01(c41951JsLA0l3, c6hv3).A02(EnumC81693qi.A1p, c6hv3);
            C41624Jkf.A01(c42349K4cA013.A1E, "add_text");
            c42349K4cA013.A1L.D9g();
            c42041JuR = c42349K4cA013.A11;
            EnumC39851Ivw enumC39851Ivw7 = c42041JuR.A0s;
            enumC39851Ivw = EnumC39851Ivw.A0Q;
            if (enumC39851Ivw7 == enumC39851Ivw) {
            }
        } else {
            if (view == c42026Ju5.A0Q) {
                C41975Jt3 c41975Jt3A00 = C41842JqN.A00(c42026Ju5);
                c42349K4c = c41975Jt3A00.A00;
                CallerContext callerContext = C42349K4c.A1j;
                J7F j7f = c42349K4c.A15;
                if (j7f != null && (c43961wV3 = j7f.A02) != null && c43961wV3.A06() && (c43961wV4 = j7f.A02) != null) {
                    c43961wV4.A03();
                }
                C41975Jt3.A02(c41975Jt3A00);
                c42041JuR2 = c42349K4c.A11;
                enumC39851Ivw2 = c42041JuR2.A0s;
                enumC39851Ivw3 = EnumC39851Ivw.A0N;
            } else if (view == c42026Ju5.A0V) {
                C42349K4c c42349K4cA014 = C41842JqN.A01(c42026Ju5);
                C41951JsL c41951JsLA0l4 = AbstractC36437HSs.A0l(c42349K4cA014);
                C6HV c6hv4 = c42349K4cA014.A16.A01.A0A;
                C41951JsL.A01(c41951JsLA0l4, c6hv4).A02(EnumC81693qi.A0b, c6hv4);
                C41624Jkf.A01(c42349K4cA014.A1E, "enter_crop_view");
                if (c42349K4cA014.A1L.A0Q.A06 != null) {
                    C0X0 childFragmentManager2 = c42349K4cA014.A1D.getChildFragmentManager();
                    String strA00 = AbstractC22351AkC.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
                    CanvasOverlayCropViewFragment canvasOverlayCropViewFragmentA06 = (CanvasOverlayCropViewFragment) childFragmentManager2.A0a(strA00);
                    if (canvasOverlayCropViewFragmentA06 == null) {
                        KDA kda = c42349K4cA014.A1L;
                        Uri uri2 = kda.A0Q.A06;
                        Preconditions.checkNotNull(uri2);
                        KD1 kd1 = kda.A0F;
                        canvasOverlayCropViewFragmentA06 = CanvasOverlayCropViewFragment.A06(kd1.A00, uri2, kd1.A06, null);
                    }
                    Dialog dialog2 = canvasOverlayCropViewFragmentA06.mDialog;
                    if (dialog2 == null || !dialog2.isShowing()) {
                        canvasOverlayCropViewFragmentA06.A0x(childFragmentManager2, strA00);
                        c42349K4cA014.A07.A02();
                    }
                    canvasOverlayCropViewFragmentA06.A0A = new KCV(c42349K4cA014);
                }
            } else if (view == c42026Ju5.A0c) {
                C41975Jt3 c41975Jt3A002 = C41842JqN.A00(c42026Ju5);
                C42349K4c c42349K4c2 = c41975Jt3A002.A00;
                CallerContext callerContext2 = C42349K4c.A1j;
                C41951JsL c41951JsLA0l5 = AbstractC36437HSs.A0l(c42349K4c2);
                C6HV c6hv5 = c42349K4c2.A16.A01.A0A;
                C24750yX.A0G(c6hv5, 0);
                C41951JsL.A00(c41951JsLA0l5).A02(EnumC81693qi.A1r, c6hv5);
                C41624Jkf.A01(c42349K4c2.A1E, "enter_trim_view");
                if (c42349K4c2.A11.A0s == EnumC39851Ivw.A0T) {
                    c42349K4c2.A0U();
                } else {
                    KDA kda2 = c42349K4c2.A1L;
                    if (kda2.A0Q.BNj() != null) {
                        kda2.D9g();
                        C5VS c5vs = new C5VS();
                        c5vs.A03(kda2.A0Q.BNj());
                        c5vs.A07(C5VO.A0I);
                        c5vs.A06(C5VT.A0B);
                        ((JYD) c42349K4c2.A0u.get()).A00(c42349K4c2.A06, new KCA(c41975Jt3A002, 0), AbstractC93734aB.A0p(c5vs));
                    }
                }
            } else if (view == c42026Ju5.A0S) {
                C42349K4c c42349K4cA015 = C41842JqN.A01(c42026Ju5);
                C42041JuR c42041JuR4 = c42349K4cA015.A11;
                if (c42041JuR4.A0s == EnumC39851Ivw.A0M) {
                    c42041JuR4.A0h();
                } else {
                    C41951JsL c41951JsLA0l6 = AbstractC36437HSs.A0l(c42349K4cA015);
                    C6HV c6hv6 = c42349K4cA015.A16.A01.A0A;
                    C24750yX.A0G(c6hv6, 1);
                    C41951JsL.A00(c41951JsLA0l6).A02(EnumC81693qi.A1P, c6hv6);
                    c42349K4cA015.A1L.D9g();
                    EnumC39884IwT enumC39884IwT = EnumC39884IwT.POLL;
                    G64 g64 = new G64();
                    g64.A03 = enumC39884IwT;
                    g64.A0F = enumC39884IwT.name;
                    ArtItem artItem = new ArtItem(g64);
                    c42041JuR4.A0p(artItem, new CompositionInfo(C0RG.A0u, C0RG.A0N, artItem.A09, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), null, false);
                }
            } else if (view == c42026Ju5.A0M) {
                C41975Jt3 c41975Jt3A003 = C41842JqN.A00(c42026Ju5);
                c42349K4c = c41975Jt3A003.A00;
                CallerContext callerContext3 = C42349K4c.A1j;
                J7F j7f2 = c42349K4c.A15;
                if (j7f2 != null && (c43961wV = j7f2.A02) != null && c43961wV.A06() && (c43961wV2 = j7f2.A02) != null) {
                    c43961wV2.A03();
                }
                C41975Jt3.A02(c41975Jt3A003);
                c42041JuR2 = c42349K4c.A11;
                enumC39851Ivw2 = c42041JuR2.A0s;
                enumC39851Ivw3 = EnumC39851Ivw.A05;
            } else if (view == c42026Ju5.A0N) {
                C41975Jt3 c41975Jt3A004 = C41842JqN.A00(c42026Ju5);
                C42349K4c c42349K4c3 = c41975Jt3A004.A00;
                CallerContext callerContext4 = C42349K4c.A1j;
                C42041JuR c42041JuR5 = c42349K4c3.A11;
                EnumC39851Ivw enumC39851Ivw8 = c42041JuR5.A0s;
                EnumC39851Ivw enumC39851Ivw9 = EnumC39851Ivw.A0A;
                if (enumC39851Ivw8 == enumC39851Ivw9) {
                    C42041JuR.A0H(c42041JuR5, EnumC39851Ivw.A0I);
                } else {
                    C42041JuR.A0G(c42041JuR5, enumC39851Ivw9);
                }
                C41951JsL c41951JsLA0l7 = AbstractC36437HSs.A0l(c42349K4c3);
                C6HV c6hv7 = c42349K4c3.A16.A01.A0A;
                C41951JsL.A01(c41951JsLA0l7, c6hv7).A02(EnumC81693qi.A0R, c6hv7);
                J7F j7f3 = c42349K4c3.A15;
                if (j7f3 != null) {
                    Uri uri3 = c42349K4c3.A1L.A0Q.A06;
                    if (uri3 == null || !((uri = j7f3.A00) == null || (!uri.equals(uri3)))) {
                        C43961wV c43961wV5 = j7f3.A02;
                        if (c43961wV5 != null) {
                            c43961wV5.A04();
                        }
                    } else {
                        BitmapUtil bitmapUtil = (BitmapUtil) c42349K4c3.A0B.get();
                        CallerContext callerContext5 = C42349K4c.A1j;
                        C0M4 c0m4 = c42349K4c3.A0J;
                        C1E6.A0C(c0m4, new KJI(uri3, c41975Jt3A004, 7), bitmapUtil.A07(uri3, callerContext5, (ExecutorService) c0m4.get()));
                    }
                    c41975Jt3A004.A04();
                    c41975Jt3A004.A03();
                }
            } else if (view == c42026Ju5.A0X) {
                C41975Jt3 c41975Jt3A005 = C41842JqN.A00(c42026Ju5);
                PrivacyContext privacyContext = AbstractC40549JIq.A00;
                Integer numA10 = AbstractC93734aB.A10();
                TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 2, new Object[]{numA10, 0L, (byte) 1, 0L, numA10, 0L, (byte) 1, 0L}, JJB.A00);
                C42349K4c c42349K4c4 = c41975Jt3A005.A00;
                CallerContext callerContext6 = C42349K4c.A1j;
                FbUserSession fbUserSession = c42349K4c4.A06;
                C27790D4i c27790D4i = (C27790D4i) C1C7.A04(fbUserSession, 82878);
                Object value = c27790D4i.A05.getValue();
                List list = (List) ((C27364CtT) C1C7.A04(fbUserSession, 82876)).A07.getValue();
                if (value == null || list.isEmpty()) {
                    C42041JuR c42041JuR6 = c42349K4c4.A11;
                    EnumC39851Ivw enumC39851Ivw10 = EnumC39851Ivw.A0J;
                    if (c42041JuR6.A0s != enumC39851Ivw10) {
                        C42041JuR.A0G(c42041JuR6, enumC39851Ivw10);
                    }
                    if (!((C27500CwD) c42349K4c4.A0L.get()).A00()) {
                        KDA kda3 = c42349K4c4.A1L;
                        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(kda3);
                        C42349K4c.A04(kda3.A0Q.A06, interfaceC44619KzdA00 != null ? interfaceC44619KzdA00.B5M() : null, c42349K4c4);
                    }
                } else {
                    Object value2 = c27790D4i.A09.getValue();
                    if (value2 == EnumC25943CKp.A03) {
                        childFragmentManager = c42349K4c4.A1D.getChildFragmentManager();
                        str = "MontageMagicModRestyleFragment";
                        MontageMagicModRestyleFragment montageMagicModRestyleFragment = (MontageMagicModRestyleFragment) childFragmentManager.A0a("MontageMagicModRestyleFragment");
                        MontageMagicModRestyleFragment montageMagicModRestyleFragment2 = montageMagicModRestyleFragment;
                        if (montageMagicModRestyleFragment == null) {
                            montageMagicModRestyleFragment2 = new MontageMagicModRestyleFragment();
                        }
                        KDA kda4 = c42349K4c4.A1L;
                        C24750yX.A0G(kda4, 0);
                        montageMagicModRestyleFragment2.A02 = kda4;
                        Dialog dialog3 = montageMagicModRestyleFragment2.mDialog;
                        montageMagicModBackdropFragment = montageMagicModRestyleFragment2;
                        if (dialog3 != null) {
                            montageMagicModBackdropFragment = montageMagicModRestyleFragment2;
                            if (!dialog3.isShowing()) {
                                montageMagicModBackdropFragment.A0x(childFragmentManager, str);
                                c42349K4c4.A07.A02();
                            }
                        }
                    } else if (value2 == EnumC25943CKp.A02) {
                        childFragmentManager = c42349K4c4.A1D.getChildFragmentManager();
                        str = "MontageMagicModBackdropFragment";
                        MontageMagicModBackdropFragment montageMagicModBackdropFragment2 = (MontageMagicModBackdropFragment) childFragmentManager.A0a("MontageMagicModBackdropFragment");
                        c42349K4c4.A1N = montageMagicModBackdropFragment2;
                        if (montageMagicModBackdropFragment2 == null) {
                            C43228KbF c43228KbF = new C43228KbF(c42349K4c4, 2);
                            montageMagicModBackdropFragment2 = new MontageMagicModBackdropFragment();
                            montageMagicModBackdropFragment2.A06 = c43228KbF;
                            c42349K4c4.A1N = montageMagicModBackdropFragment2;
                        }
                        KDA kda5 = c42349K4c4.A1L;
                        C24750yX.A0G(kda5, 0);
                        montageMagicModBackdropFragment2.A02 = kda5;
                        MontageMagicModBackdropFragment montageMagicModBackdropFragment3 = c42349K4c4.A1N;
                        Integer num = C6HW.A04(c42349K4c4.A1D.A0A) ? C0RG.A01 : C0RG.A00;
                        C24750yX.A0G(num, 0);
                        montageMagicModBackdropFragment3.A05 = num;
                        MontageMagicModBackdropFragment montageMagicModBackdropFragment4 = c42349K4c4.A1N;
                        if (!montageMagicModBackdropFragment4.isAdded() && ((dialog = montageMagicModBackdropFragment4.mDialog) == null || !dialog.isShowing())) {
                            montageMagicModBackdropFragment = c42349K4c4.A1N;
                            montageMagicModBackdropFragment.A0x(childFragmentManager, str);
                            c42349K4c4.A07.A02();
                        }
                    }
                }
            } else if (view == c42026Ju5.A0b) {
                C41842JqN.A01(c42026Ju5).A1O.A01(!r2.A03);
            } else if (view == c42026Ju5.A0a) {
                C42349K4c c42349K4cA016 = C41842JqN.A01(c42026Ju5);
                C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4cA016.A0Y.get();
                String str2 = c42349K4cA016.A1b;
                MontageComposerFragment montageComposerFragment = c42349K4cA016.A1D;
                C6HV c6hv8 = montageComposerFragment.A0A;
                boolean z2 = montageComposerFragment.A0B.A0W;
                C24750yX.A0G(c6hv8, 1);
                if (str2 != null && !C18P.A1Z(c41883Jr4.A03)) {
                    if (c6hv8 == C6HV.A16 || c6hv8 == C6HV.A17 || c6hv8 == C6HV.A0t || c6hv8 == C6HV.A0C || c6hv8 == C6HV.A0S || c6hv8 == C6HV.A0Q) {
                        c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1854)), 161);
                        if (C0JZ.A00(c56332fO)) {
                            if (z2) {
                                i = 0;
                            } else {
                                C6HW c6hw = C6HV.A00;
                                if (C6HW.A05(c6hv8)) {
                                    i = 1;
                                } else if (c6hv8 == C6HV.A0R || c6hv8 == C6HV.A0S || c6hv8 == C6HV.A0Q) {
                                    i = 2;
                                } else if (c6hv8 == C6HV.A08 || c6hv8 == C6HV.A0F) {
                                    i = 3;
                                } else {
                                    boolean zA09 = c6hw.A09(c6hv8);
                                    i = 999;
                                    if (zA09) {
                                        i = 5;
                                    }
                                }
                            }
                            AbstractC22363AkO.A19(c56332fO, "major_entry_point", i);
                            AbstractC22363AkO.A19(c56332fO, "minor_entry_point", 1);
                            c56332fO.A0C("creation_session_id", str2);
                            c56332fO.A0A("is_chathead", Boolean.valueOf(z2));
                            c56332fO.Beo();
                        }
                    } else {
                        c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1834)), 159);
                        if (C0JZ.A00(c56332fO)) {
                            c56332fO.A0C("creation_session_id", str2);
                            c56332fO.Beo();
                        }
                    }
                }
                C41951JsL c41951JsLA0l8 = AbstractC36437HSs.A0l(c42349K4cA016);
                C6HV c6hv9 = c42349K4cA016.A16.A01.A0A;
                C24750yX.A0G(c6hv9, 0);
                C41951JsL.A00(c41951JsLA0l8).A02(EnumC81693qi.A0i, c6hv9);
                C41624Jkf.A01(c42349K4cA016.A1E, "save_composition");
                if (c42349K4cA016.A1K == null) {
                    C4MP c4mp = (C4MP) AbstractC272018e.A05(585);
                    FbUserSession fbUserSession2 = c42349K4cA016.A06;
                    Context context = c42349K4cA016.A01;
                    CallerContext callerContext7 = C42349K4c.A1j;
                    C42041JuR c42041JuR7 = c42349K4cA016.A11;
                    KDA kda6 = c42349K4cA016.A1L;
                    C6HV c6hv10 = c42349K4cA016.A1D.A0A;
                    InterfaceC165107nL interfaceC165107nL = c42349K4cA016.A1W;
                    AbstractC272018e.A0F(c4mp);
                    try {
                        C24750yX.A0G(fbUserSession2, 1);
                        AbstractC22363AkO.A1V(context, callerContext7, c42041JuR7, kda6, c6hv10);
                        C24750yX.A0G(interfaceC165107nL, 7);
                        C40828JUf c40828JUf = new C40828JUf();
                        c40828JUf.A01 = fbUserSession2;
                        c40828JUf.A00 = context;
                        c40828JUf.A02 = callerContext7;
                        c40828JUf.A0B = c42041JuR7;
                        c40828JUf.A0C = kda6;
                        c40828JUf.A0D = c6hv10;
                        c40828JUf.A0E = interfaceC165107nL;
                        c40828JUf.A03 = C273318u.A00(82889);
                        c40828JUf.A0A = AbstractC165607oQ.A0J();
                        c40828JUf.A08 = C273518x.A00(16436);
                        c40828JUf.A04 = C273518x.A00(16414);
                        c40828JUf.A05 = C273518x.A00(66230);
                        c40828JUf.A07 = AbstractC36436HSr.A0e();
                        c40828JUf.A06 = C273318u.A01(context, 114882);
                        c40828JUf.A09 = C27791Ba.A00(context, 49494);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c42349K4cA016.A1K = c40828JUf;
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
                InterfaceC44639Kzy interfaceC44639KzyA03 = c42349K4cA016.A1G.A03();
                MontageBackgroundColor montageBackgroundColorA1X = (interfaceC44639KzyA03 == null || !(interfaceC44639KzyA03 instanceof C37790HxW)) ? null : ((C37790HxW) interfaceC44639KzyA03).A1X();
                boolean z3 = c42349K4cA016.A1L.A0Q.A0Y;
                C40828JUf c40828JUf2 = c42349K4cA016.A1K;
                Preconditions.checkNotNull(c40828JUf2);
                FbUserSession fbUserSession3 = c42349K4cA016.A06;
                if (z3) {
                    C24750yX.A0G(fbUserSession3, 0);
                    z = true;
                } else {
                    z = false;
                    C24750yX.A0G(fbUserSession3, 0);
                }
                C6F3 c6f3 = new C6F3();
                c6f3.A00 = 1;
                c6f3.A05 = true;
                c40828JUf2.A0E.AHe(new RequestPermissionsConfig(c6f3), new C39006Iee(fbUserSession3, c40828JUf2, montageBackgroundColorA1X, z), AbstractC105624xc.A00);
                ThreadKey threadKey = c42349K4cA016.A1D.A0B.A05;
                if (threadKey != null && threadKey.A15()) {
                    c42349K4cA016.A0k.get();
                    FbUserSession fbUserSession4 = c42349K4cA016.A06;
                    String lowerCase = JEH.A00(c42349K4cA016.A1L.A0Q.A0S).toLowerCase(Locale.US);
                    C24750yX.A0G(fbUserSession4, 0);
                    C24750yX.A0G(lowerCase, 1);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(325));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC93734aB.A1M(c62112rgA0A, ECE.A00(183));
                        c62112rgA0A.A7f("media_type", lowerCase);
                        c62112rgA0A.A7f("success", null);
                        c62112rgA0A.A7f("reason", null);
                        c62112rgA0A.Beo();
                    }
                }
            } else if (view == c42026Ju5.A0R) {
                C41842JqN.A00(c42026Ju5).A00.A0W();
            } else if (view == c42026Ju5.A0W) {
                C42349K4c c42349K4c5 = C41842JqN.A00(c42026Ju5).A00;
                C42349K4c.A0B(c42349K4c5);
                C2J8 c2j8 = (C2J8) c42349K4c5.A08.get();
                FbUserSession fbUserSession5 = c42349K4c5.A06;
                ThreadKey threadKey2 = c42349K4c5.A1D.A0B.A05;
                C24750yX.A0G(fbUserSession5, 0);
                C2J8.A0K(C2J9.A00(threadKey2), c2j8, AbstractC165647oU.A0W(threadKey2), "imagine_v2_edit_button");
            } else if (view == c42026Ju5.A0Y) {
                C42026Ju5.A02(view, this, c42026Ju5);
            }
            if (enumC39851Ivw2 == enumC39851Ivw3) {
                C42041JuR.A0H(c42041JuR2, EnumC39851Ivw.A0I);
            } else {
                C42041JuR.A0G(c42041JuR2, enumC39851Ivw3);
            }
            ((C41883Jr4) c42349K4c.A0Y.get()).A02(c42349K4c.A1b);
        }
        C0DX.A0B(-1863841334, iA05);
    }
}

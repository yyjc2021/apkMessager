package com.facebook.messaging.encryptedbackups.gdrive.flow;

import android.content.Context;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import p000X.AbstractC165627oS;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26621Cgl;
import p000X.AbstractC26688Chw;
import p000X.AbstractC63672uT;
import p000X.AbstractC79343mQ;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass416;
import p000X.BVO;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RN;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22500Ame;
import p000X.C22691Apr;
import p000X.C22712AqD;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C26203CYk;
import p000X.C26831CkG;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C29054DmG;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C42811uK;
import p000X.C463021w;
import p000X.C48227MwR;
import p000X.C4D0;
import p000X.C4DE;
import p000X.C53072Yi;
import p000X.C682739i;
import p000X.CTK;
import p000X.CX2;
import p000X.D92;
import p000X.DGA;
import p000X.DMH;
import p000X.DMI;
import p000X.DMJ;
import p000X.DMK;
import p000X.DML;
import p000X.DMM;
import p000X.DMN;
import p000X.DMR;
import p000X.DMU;
import p000X.E6W;
import p000X.ExecutorC28916Dir;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.LG0;
import p000X.MM4;
import p000X.Ma7;
import p000X.O3U;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class GoogleAuthController {
    public DGA A00;
    public C48227MwR A01;
    public C26831CkG A02;
    public InterfaceC43091uq A03;

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0047, code lost:
    
        if (r3 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0049, code lost:
    
        p000X.C24750yX.A0O("result");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC63672uT A00(Context context, GoogleAuthController googleAuthController, AuthorizationResult authorizationResult) {
        AbstractC63672uT c22w;
        C463021w c463021w = new C463021w();
        try {
            String str = authorizationResult.A03;
            if (str == null) {
                c463021w.Cka(DMM.A00);
            } else {
                if (authorizationResult.A05.contains("https://www.googleapis.com/auth/drive.appdata")) {
                    C24750yX.A0G(context, 0);
                    LG0.A07(context, str);
                    C48227MwR c48227MwR = googleAuthController.A01;
                    C53072Yi c53072Yi = new C53072Yi(str);
                    C26203CYk c26203CYk = new C26203CYk();
                    c26203CYk.A00 = c53072Yi;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C29677DwW c29677DwWA00 = C29677DwW.A00(c48227MwR, c26203CYk, 23);
                    AbstractC63672uT abstractC63672uT = null;
                    int i = 0;
                    while (true) {
                        if (i < 3) {
                            abstractC63672uT = (AbstractC63672uT) c29677DwWA00.invoke();
                            if (abstractC63672uT == null) {
                                break;
                            }
                            if (abstractC63672uT instanceof C22X) {
                                break;
                            }
                            i++;
                        }
                    }
                    if (abstractC63672uT instanceof C22X) {
                        c22w = new C22X(((C22X) abstractC63672uT).A00);
                    } else {
                        if (!(abstractC63672uT instanceof C22W)) {
                            throw C18N.A16();
                        }
                        c22w = new C22W(DML.A00);
                    }
                    CTK ctk = (CTK) c463021w.ABX(c22w);
                    c463021w.A00();
                    return new C22X(ctk);
                }
                c463021w.Cka(DMK.A00);
            }
            throw C0RU.createAndThrow();
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(c463021w, e);
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    public static final java.lang.Object A01(androidx.fragment.app.FragmentActivity r19, p000X.C4DE r20, com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController r21, java.lang.String r22, p000X.InterfaceC09350Kg r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController.A01(androidx.fragment.app.FragmentActivity, X.4DE, com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController, java.lang.String, X.0Kg, boolean):java.lang.Object");
    }

    private final Object A02(FragmentActivity fragmentActivity, C4DE c4de, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        C24750yX.A0C(googleApiAvailability);
        int iA04 = googleApiAvailability.A04(fragmentActivity);
        if (iA04 == 0) {
            return A01(fragmentActivity, c4de, this, str, interfaceC09350Kg, z);
        }
        boolean z2 = GooglePlayServicesUtil.A00;
        if (iA04 == 1 || iA04 == 2 || iA04 == 3 || iA04 == 9) {
            C26831CkG c26831CkG = this.A02;
            if (c26831CkG != null) {
                GoogleDriveViewData.A06(c26831CkG.A00, "SETUP_WITH_GDRIVE_GPLAY_RECOVERABLE_ERROR", "RESTORE_WITH_GDRIVE_GPLAY_RECOVERABLE_ERROR");
            }
            if (this.A00 != null) {
                C22500Ame c22500Ame = new C22500Ame(iA04, 4, fragmentActivity, googleApiAvailability);
                C24750yX.A0G(fragmentActivity, 0);
                AbstractC26621Cgl.A00(Lifecycle.State.STARTED, fragmentActivity, C0AR.A00, new C29054DmG(c22500Ame, null, 43));
            }
        } else {
            C26831CkG c26831CkG2 = this.A02;
            if (c26831CkG2 != null) {
                GoogleDriveViewData googleDriveViewData = c26831CkG2.A00;
                GoogleDriveViewData.A06(googleDriveViewData, "SETUP_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR", "RESTORE_WITH_GDRIVE_NO_GOOGLEPLAY_SERVICE_ERROR");
                String str2 = (String) AbstractC93744aC.A0h(AbstractC26688Chw.A01, iA04);
                if (str2 == null) {
                    str2 = "ERROR_GPLAY_OTHER";
                }
                int iOrdinal = googleDriveViewData.A0M.flowType.ordinal();
                if (iOrdinal == 0) {
                    CX2 cx2 = (CX2) C273418w.A0D(googleDriveViewData.A0A);
                    D92 d92 = (D92) C273418w.A0D(cx2.A01);
                    D92.A01(d92, new C22691Apr(iA04, 6, d92));
                    Boolean bool = cx2.A03;
                    if (bool == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (bool.booleanValue()) {
                        DMU dmuA0T = AbstractC22357AkI.A0T(cx2.A02);
                        C24750yX.A0G(cx2.A00, 0);
                        AbstractC93744aC.A0O(dmuA0T.A06).flowAnnotate(dmuA0T.A03, "GDRIVE_NO_SERVICE_ERROR_CODE", String.valueOf(iA04));
                    }
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    DMR dmrA0T = AbstractC22356AkH.A0T(googleDriveViewData.A0H);
                    AbstractC93744aC.A0O(dmrA0T.A03).flowAnnotate(dmrA0T.A02, "GDRIVE_NO_SERVICE_ERROR_CODE", String.valueOf(iA04));
                }
                GoogleDriveViewData.A06(googleDriveViewData, str2, str2);
            }
        }
        c4de.Cka(DMI.A00);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002f  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.21w, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(GoogleAuthController googleAuthController, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C463021w c463021w;
        GoogleAuthController googleAuthController2;
        if (C29007Dkx.A03(6, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(googleAuthController, interfaceC09350Kg, 6);
            }
        }
        Object objClB = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        ?? r3 = c29007Dkx.A00;
        try {
            if (r3 == 0) {
                C0AX.A01(objClB);
                C463021w c463021w2 = new C463021w();
                if (googleAuthController.A00 != null) {
                    throw C18N.A16();
                }
                c463021w2.Cka(DMH.A00);
                throw C0RU.createAndThrow();
            }
            if (r3 == 1 || r3 == 2) {
                c463021w = (C463021w) c29007Dkx.A02;
                googleAuthController2 = (GoogleAuthController) c29007Dkx.A01;
                C0AX.A01(objClB);
                InterfaceC43091uq interfaceC43091uq = googleAuthController2.A03;
                C29007Dkx.A00(googleAuthController2, c463021w, c29007Dkx, 3);
                objClB = interfaceC43091uq.ClB(c29007Dkx);
                if (objClB == c0ay) {
                    return c0ay;
                }
            } else {
                if (r3 != 3) {
                    throw AnonymousClass001.A0N();
                }
                c463021w = (C463021w) c29007Dkx.A02;
                googleAuthController2 = (GoogleAuthController) c29007Dkx.A01;
                C0AX.A01(objClB);
            }
            ActivityResult activityResult = (ActivityResult) objClB;
            C26831CkG c26831CkG = googleAuthController2.A02;
            if (c26831CkG != null) {
                GoogleDriveViewData.A06(c26831CkG.A00, "SETUP_WITH_GDRIVE_AUTH_INTENT_RESULT_RECEIVED", "RESTORE_WITH_GDRIVE_AUTH_INTENT_RESULT_RECEIVED");
            }
            c463021w.A00();
            return new C22X(activityResult);
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(r3, e);
        } catch (Throwable th) {
            r3.A00();
            Ma7.A00(th);
            throw th;
        }
    }

    public static final Object A04(AnonymousClass416 anonymousClass416, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        if (!anonymousClass416.A0E()) {
            C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
            anonymousClass416.A09(new O3U(c42811uKA0u, 3), ExecutorC28916Dir.A00);
            return c42811uKA0u.A0F();
        }
        Exception excA04 = anonymousClass416.A04();
        if (excA04 != null) {
            throw excA04;
        }
        if (!anonymousClass416.A05) {
            return anonymousClass416.A05();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Task ");
        sbA0k.append(anonymousClass416);
        throw new CancellationException(AnonymousClass001.A0e(" was cancelled normally.", sbA0k));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00bb: INVOKE (r6 I:X.21w) VIRTUAL call: X.21w.A00():void A[MD:():void (m)], block:B:122:0x00bb */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00c3: INVOKE (r0 I:X.22W) = (r6 I:X.21w), (r0 I:java.util.concurrent.CancellationException) STATIC call: X.2uT.A00(X.21w, java.util.concurrent.CancellationException):X.22W A[MD:(X.21w, java.util.concurrent.CancellationException):X.22W (m)], block:B:125:0x00c3 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00a3 A[Catch: all -> 0x00ba, 3mQ -> 0x00c2, TryCatch #4 {3mQ -> 0x00c2, all -> 0x00ba, blocks: (B:86:0x0055, B:93:0x0063, B:95:0x0071, B:97:0x0075, B:99:0x0079, B:112:0x009a, B:118:0x00b1, B:119:0x00b8, B:111:0x0097, B:103:0x0088, B:102:0x0086, B:115:0x00ab, B:117:0x00af, B:120:0x00b9, B:113:0x00a0, B:114:0x00a3), top: B:131:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0071 A[Catch: all -> 0x00ba, 3mQ -> 0x00c2, TryCatch #4 {3mQ -> 0x00c2, all -> 0x00ba, blocks: (B:86:0x0055, B:93:0x0063, B:95:0x0071, B:97:0x0075, B:99:0x0079, B:112:0x009a, B:118:0x00b1, B:119:0x00b8, B:111:0x0097, B:103:0x0088, B:102:0x0086, B:115:0x00ab, B:117:0x00af, B:120:0x00b9, B:113:0x00a0, B:114:0x00a3), top: B:131:0x001e }] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.21w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(FragmentActivity fragmentActivity, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        C463021w c463021wA00;
        ?? A00;
        C463021w c463021w;
        C4DE c4de;
        E6W bvo;
        E6W e6w;
        if (C22712AqD.A02(12, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 12);
            }
        }
        Object objA02 = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA02);
                c463021w = new C463021w();
                try {
                    c22712AqD.A01 = c463021w;
                    c22712AqD.A02 = this;
                    c22712AqD.A03 = c463021w;
                    c22712AqD.A00 = 1;
                    objA02 = A02(fragmentActivity, c463021w, str, c22712AqD, true);
                    if (objA02 == obj) {
                        return obj;
                    }
                    c4de = c463021w;
                } catch (Throwable th) {
                    th = th;
                    c4de = c463021w;
                    Ma7.A00(th);
                    C18960nH.A0Q("GoogleAuthController", th, "catchGmsExceptions");
                    if (!(th instanceof IOException)) {
                        bvo = new BVO((IOException) th);
                    } else if (th instanceof SecurityException) {
                        bvo = DML.A00;
                    } else if (th instanceof C682739i) {
                        C682739i c682739i = (C682739i) th;
                        Status status = c682739i.mStatus;
                        C24750yX.A0C(status);
                        int i3 = status.A00;
                        if (i3 == 5 || i3 == 16) {
                            e6w = DMJ.A00;
                        } else if (i3 != 12501) {
                            bvo = null;
                            if (bvo == null) {
                                bvo = new BVO(c682739i);
                            }
                        } else {
                            e6w = DMN.A00;
                        }
                        bvo = e6w;
                        if (bvo == null) {
                        }
                    } else {
                        if (!(th instanceof MM4)) {
                            throw th;
                        }
                        bvo = DML.A00;
                    }
                    c4de.Cka(bvo);
                    throw C0RU.createAndThrow();
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c4de = (C4DE) c22712AqD.A03;
                c463021w = (C463021w) c22712AqD.A01;
                try {
                    C0AX.A01(objA02);
                } catch (Throwable th2) {
                    th = th2;
                    Ma7.A00(th);
                    C18960nH.A0Q("GoogleAuthController", th, "catchGmsExceptions");
                    if (!(th instanceof IOException)) {
                    }
                    c4de.Cka(bvo);
                    throw C0RU.createAndThrow();
                }
            }
            CTK ctk = (CTK) objA02;
            c463021w.A00();
            return new C22X(ctk);
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(A00, e);
        } catch (Throwable th3) {
            c463021wA00.A00();
            Ma7.A00(th3);
            throw th3;
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00bc: INVOKE (r6 I:X.21w) VIRTUAL call: X.21w.A00():void A[MD:():void (m)], block:B:122:0x00bc */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00c4: INVOKE (r0 I:X.22W) = (r6 I:X.21w), (r0 I:java.util.concurrent.CancellationException) STATIC call: X.2uT.A00(X.21w, java.util.concurrent.CancellationException):X.22W A[MD:(X.21w, java.util.concurrent.CancellationException):X.22W (m)], block:B:125:0x00c4 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00a4 A[Catch: all -> 0x00bb, 3mQ -> 0x00c3, TryCatch #4 {3mQ -> 0x00c3, all -> 0x00bb, blocks: (B:86:0x0056, B:93:0x0064, B:95:0x0072, B:97:0x0076, B:99:0x007a, B:112:0x009b, B:118:0x00b2, B:119:0x00b9, B:111:0x0098, B:103:0x0089, B:102:0x0087, B:115:0x00ac, B:117:0x00b0, B:120:0x00ba, B:113:0x00a1, B:114:0x00a4), top: B:131:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0072 A[Catch: all -> 0x00bb, 3mQ -> 0x00c3, TryCatch #4 {3mQ -> 0x00c3, all -> 0x00bb, blocks: (B:86:0x0056, B:93:0x0064, B:95:0x0072, B:97:0x0076, B:99:0x007a, B:112:0x009b, B:118:0x00b2, B:119:0x00b9, B:111:0x0098, B:103:0x0089, B:102:0x0087, B:115:0x00ac, B:117:0x00b0, B:120:0x00ba, B:113:0x00a1, B:114:0x00a4), top: B:131:0x001e }] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.21w] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(FragmentActivity fragmentActivity, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22712AqD c22712AqD;
        C463021w c463021wA00;
        ?? A00;
        C463021w c463021w;
        C4DE c4de;
        E6W bvo;
        E6W e6w;
        if (C22712AqD.A02(11, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 11);
            }
        }
        Object objA02 = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA02);
                c463021w = new C463021w();
                try {
                    c22712AqD.A01 = c463021w;
                    c22712AqD.A02 = this;
                    c22712AqD.A03 = c463021w;
                    c22712AqD.A00 = 1;
                    objA02 = A02(fragmentActivity, c463021w, null, c22712AqD, z);
                    if (objA02 == obj) {
                        return obj;
                    }
                    c4de = c463021w;
                } catch (Throwable th) {
                    th = th;
                    c4de = c463021w;
                    Ma7.A00(th);
                    C18960nH.A0Q("GoogleAuthController", th, "catchGmsExceptions");
                    if (!(th instanceof IOException)) {
                        bvo = new BVO((IOException) th);
                    } else if (th instanceof SecurityException) {
                        bvo = DML.A00;
                    } else if (th instanceof C682739i) {
                        C682739i c682739i = (C682739i) th;
                        Status status = c682739i.mStatus;
                        C24750yX.A0C(status);
                        int i3 = status.A00;
                        if (i3 == 5 || i3 == 16) {
                            e6w = DMJ.A00;
                        } else if (i3 != 12501) {
                            bvo = null;
                            if (bvo == null) {
                                bvo = new BVO(c682739i);
                            }
                        } else {
                            e6w = DMN.A00;
                        }
                        bvo = e6w;
                        if (bvo == null) {
                        }
                    } else {
                        if (!(th instanceof MM4)) {
                            throw th;
                        }
                        bvo = DML.A00;
                    }
                    c4de.Cka(bvo);
                    throw C0RU.createAndThrow();
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c4de = (C4DE) c22712AqD.A03;
                c463021w = (C463021w) c22712AqD.A01;
                try {
                    C0AX.A01(objA02);
                } catch (Throwable th2) {
                    th = th2;
                    Ma7.A00(th);
                    C18960nH.A0Q("GoogleAuthController", th, "catchGmsExceptions");
                    if (!(th instanceof IOException)) {
                    }
                    c4de.Cka(bvo);
                    throw C0RU.createAndThrow();
                }
            }
            CTK ctk = (CTK) objA02;
            c463021w.A00();
            return new C22X(ctk);
        } catch (AbstractC79343mQ e) {
            return AbstractC63672uT.A00(A00, e);
        } catch (Throwable th3) {
            c463021wA00.A00();
            Ma7.A00(th3);
            throw th3;
        }
    }

    public final void A07(FragmentActivity fragmentActivity, Lifecycle lifecycle, C26831CkG c26831CkG, String str, C4D0 c4d0) {
        int iA0A = AbstractC165627oS.A0A(lifecycle, c26831CkG, 2);
        this.A02 = c26831CkG;
        C0RN c0rn = fragmentActivity.activityResultRegistry;
        InterfaceC43091uq interfaceC43091uq = this.A03;
        C29687Dwg c29687DwgA01 = C29687Dwg.A01(this, 25);
        AbstractC165627oS.A1R(c0rn, interfaceC43091uq, iA0A);
        DGA dga = new DGA();
        dga.A03 = str;
        dga.A02 = c0rn;
        dga.A06 = interfaceC43091uq;
        dga.A05 = c4d0;
        dga.A04 = c29687DwgA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lifecycle.addObserver(dga);
        this.A00 = dga;
    }
}

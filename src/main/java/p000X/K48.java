package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class K48 implements InterfaceC55901Rs3 {
    public final FbUserSession A00;
    public final /* synthetic */ C41793Jng A01;

    public K48(FbUserSession fbUserSession, C41793Jng c41793Jng) {
        this.A01 = c41793Jng;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C24750yX.A0G(exc, 0);
        C41793Jng c41793Jng = this.A01;
        c41793Jng.A04(true);
        c41793Jng.A0m.set(true);
        c41793Jng.A03();
        JNE jne = c41793Jng.A0U;
        if (jne != null) {
            Throwable th = new Throwable(exc);
            JND jnd = jne.A00.A01;
            if (jnd != null) {
                C18960nH.A0H(IYw.__redex_internal_original_name, "onCameraError", th);
                IYw iYw = jnd.A00;
                ((AbstractC37789HxV) iYw).A05 = false;
                if (EnumC40731qI.A03 == AbstractC40711qG.A00(iYw.getContext())) {
                    C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
                    if (c41976Jt4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c41976Jt4.A03();
                    return;
                }
                C41976Jt4 c41976Jt42 = ((AbstractC37789HxV) iYw).A02;
                if (c41976Jt42 != null) {
                    ((AbstractC37789HxV) iYw).A05 = false;
                    C42349K4c c42349K4c = c41976Jt42.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    C42016Jtr c42016Jtr = c42349K4c.A18;
                    if (c42016Jtr != null) {
                        c42016Jtr.A07();
                        c42349K4c.A1L.A03();
                    }
                }
                if (((AbstractC37789HxV) iYw).A00 < 3) {
                    ScheduledFuture scheduledFuture = ((AbstractC37789HxV) iYw).A04;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        ((AbstractC37789HxV) iYw).A04 = null;
                    }
                    ((AbstractC37789HxV) iYw).A04 = AbstractC93754aD.A0z(iYw.A0E).schedule(new KS0(iYw), 1000 * ((long) Math.pow(2.0d, ((AbstractC37789HxV) iYw).A00)), TimeUnit.MILLISECONDS);
                    ((AbstractC37789HxV) iYw).A00++;
                    return;
                }
                AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
                if (iYw.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                abstractC186918qp.A00.markerEnd(5505156, (short) 4);
                if (AbstractC52932Pvu.A00() || QV5.A00(iYw.requireContext().getPackageManager()).size() <= 0) {
                    C18960nH.A0Q(IYw.__redex_internal_original_name, th, "Camera error");
                    return;
                }
                C0NH c0nhA06 = C273418w.A06(iYw.A08);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                c0nhA06.DBR(IYw.__redex_internal_original_name, message);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    @Override // p000X.InterfaceC55901Rs3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bsp() {
        JND jnd;
        boolean z;
        String strA0g;
        C41793Jng c41793Jng = this.A01;
        c41793Jng.A0n = true;
        AbstractC186918qp.A00(c41793Jng.A0F).markerPoint(5505156, "CAMERA_FIRST_FRAME");
        C39193IiO c39193IiO = c41793Jng.A0T;
        if (c39193IiO != null) {
            c39193IiO.A0V(0);
        }
        c41793Jng.A0m.set(true);
        C40760JRf c40760JRf = c41793Jng.A0V;
        boolean zBXg = c41793Jng.A05() ? true : R7L.A00(c41793Jng.A07).BXg(1);
        if (c40760JRf.A00 != zBXg) {
            c40760JRf.A00 = zBXg;
            Iterator it = c40760JRf.A02.iterator();
            while (it.hasNext()) {
                ((InterfaceC44295KuG) it.next()).Bsi();
            }
        }
        boolean zBXJ = R7L.A00(c41793Jng.A07).BXJ();
        if (c40760JRf.A01 != zBXJ) {
            c40760JRf.A01 = zBXJ;
            Iterator it2 = c40760JRf.A02.iterator();
            while (it2.hasNext()) {
                ((InterfaceC44295KuG) it2.next()).Bsi();
            }
        }
        C41793Jng.A01(c41793Jng);
        if (c39193IiO != null) {
            c39193IiO.A0G.A03();
        }
        JNE jne = c41793Jng.A0U;
        if (jne == null || (jnd = jne.A00.A01) == null) {
            return;
        }
        IYw iYw = jnd.A00;
        ((AbstractC37789HxV) iYw).A05 = true;
        ((AbstractC37789HxV) iYw).A00 = 0;
        C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A18.A07();
            c42349K4c.A1L.A03();
            C0M4 c0m4 = c42349K4c.A0W;
            ((AbstractC186918qp) c0m4.get()).A00.markerEnd(5505156, (short) 2);
            ((AbstractC186918qp) c0m4.get()).A00.markerEnd(5505157, (short) 2);
            String str = c42349K4c.A1b;
            if (str != null) {
                C40912JXp c40912JXp = (C40912JXp) c42349K4c.A0N.get();
                C6HV c6hv = c42349K4c.A16.A01.A0A;
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                ThreadKey threadKey = montageComposerFragment.A0B.A05;
                if (montageComposerFragment.mDialog == null) {
                    z = montageComposerFragment.A1N();
                }
                if (c40912JXp.A01.A00(C1BN.A02())) {
                    return;
                }
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), C18M.A00(1830));
                EnumC77263iL enumC77263iL = null;
                if (threadKey != null) {
                    strA0g = C18O.A0g(threadKey);
                    if (!threadKey.A16()) {
                        strA0g = null;
                    }
                }
                EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
                if (threadKey != null && threadKey.A16()) {
                    enumC77263iL = enumC77263iLA00;
                }
                if (c62112rgA0A.isSampled()) {
                    AbstractC36435HSq.A1T(c62112rgA0A, str);
                    AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
                    c62112rgA0A.A5N("is_chathead", Boolean.valueOf(z));
                    AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
                    c62112rgA0A.A7f("thread_id", strA0g);
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
        this.A01.A0m.set(true);
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
        JND jnd;
        C41976Jt4 c41976Jt4;
        C41793Jng c41793Jng = this.A01;
        boolean zA05 = c41793Jng.A05();
        JY3 jy3 = c41793Jng.A0W;
        if (jy3 != null) {
            jy3.A00(zA05);
        }
        C18N.A1I(c41793Jng.A0d.edit(), AbstractC40562JJd.A00, zA05);
        if (c41793Jng.A0o) {
            c41793Jng.A0o = false;
        } else if (c41793Jng.A0M != null) {
            EnumC174368Cd enumC174368Cd = ((AbstractC51679OxY) R7L.A00(c41793Jng.A07)).A00 == 1 ? EnumC174368Cd.FRONT : EnumC174368Cd.BACK;
            R3N r3n = c41793Jng.A0M;
            C24750yX.A0K(r3n, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.cameracore.areffects.MessengerARController");
            EffectManifest effectManifest = r3n.A02;
            EnumC52154Pde enumC52154Pde = effectManifest == null ? EnumC52154Pde.UNSPECIFIED : effectManifest.specifiedCameraFacing;
            C52447PnX c52447PnX = r3n.A0A;
            C24750yX.A0F(enumC52154Pde);
            C24750yX.A0G(enumC52154Pde, 1);
            c52447PnX.A01.put(enumC52154Pde, enumC174368Cd);
        }
        JNE jne = c41793Jng.A0U;
        if (jne == null || (jnd = jne.A00.A01) == null || (c41976Jt4 = ((AbstractC37789HxV) jnd.A00).A02) == null) {
            return;
        }
        C42349K4c c42349K4c = c41976Jt4.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4c.A0Y.get();
        FbUserSession fbUserSession = c42349K4c.A06;
        J8Q j8q = c42349K4c.A16;
        C6HV c6hv = j8q.A01.A0A;
        String str = c42349K4c.A1b;
        boolean zA01 = j8q.A01();
        AbstractC93754aD.A1N(fbUserSession, c6hv, 1);
        if (C41883Jr4.A01(c41883Jr4) && str != null && !C18P.A1Z(c41883Jr4.A03)) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1829));
            if (c62112rgA0A.isSampled() && c62112rgA0A.isSampled()) {
                AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
                AbstractC36439HSu.A1L(c62112rgA0A, str, zA01);
                c62112rgA0A.Beo();
            }
        }
        C41624Jkf.A01(c42349K4c.A1E, "flip_camera");
        c42349K4c.A0S();
    }
}

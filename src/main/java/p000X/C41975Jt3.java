package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jt3 */
/* loaded from: classes8.dex */
public final class C41975Jt3 {
    public final /* synthetic */ C42349K4c A00;

    public C41975Jt3(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A00(C41975Jt3 c41975Jt3) {
        boolean z;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C42349K4c c42349K4c = c41975Jt3.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda = c42349K4c.A1L;
        J4O j4o = kda.A0L;
        if (j4o.A02) {
            z = j4o.A00;
        }
        boolean zA1b = AbstractC36437HSs.A1b(z);
        Set set = kda.A0P.A0C;
        if (zA1b) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A08(mediaResourceA0q);
                c5vsA00.A0Q = EnumC113715Vc.A04;
                builderA0x.add((Object) AbstractC93734aB.A0p(c5vsA00));
            }
        } else {
            builderA0x.addAll(set);
        }
        return builderA0x.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C41975Jt3 c41975Jt3) {
        AbstractC186918qp abstractC186918qp;
        int i;
        C42349K4c c42349K4c = c41975Jt3.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C6HV c6hv = c42349K4c.A16.A01.A0A;
        C41624Jkf.A01(c42349K4c.A1E, AbstractC76793hO.A00(91));
        if (c42349K4c.A1G.A03() instanceof C37791HxX) {
            KD6 kd6 = c42349K4c.A1L.A0P;
            if (kd6.A0D && !kd6.A0C.isEmpty()) {
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                if (!C6HW.A05(montageComposerFragment.A0A)) {
                    ImmutableList immutableListA00 = A00(c41975Jt3);
                    InterfaceC44588Kz8 interfaceC44588Kz8 = montageComposerFragment.A07;
                    if (interfaceC44588Kz8 != null) {
                        interfaceC44588Kz8.CGJ(immutableListA00);
                        return;
                    }
                    return;
                }
                KDA kda = c42349K4c.A1L;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) kda.A0P.A0C);
                C24750yX.A0G(immutableListCopyOf, 0);
                C41702Jm5 c41702Jm5 = kda.A0U;
                C40346JAp c40346JAp = (C40346JAp) C273418w.A0D(c41702Jm5.A03);
                FbUserSession fbUserSession = c41702Jm5.A01;
                ThreadKey threadKeyA00 = ((C868442g) C273418w.A0D(c41702Jm5.A04)).A00(fbUserSession);
                C24750yX.A0G(fbUserSession, 0);
                String strA00 = C51X.A00(c40346JAp.A07);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListCopyOf.iterator();
                while (it.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                    C5VS c5vsA00 = C5VS.A00();
                    if (mediaResourceA0q == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c5vsA00.A08(mediaResourceA0q);
                    c5vsA00.A0z = strA00;
                    c5vsA00.A0K = threadKeyA00;
                    c5vsA00.A1C = false;
                    arrayListA0t.add(AbstractC93734aB.A0p(c5vsA00));
                }
                A6P a6p = (A6P) C273418w.A0D(c40346JAp.A08);
                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t);
                Preconditions.checkArgument(!immutableListCopyOf2.isEmpty());
                ListenableFuture listenableFutureA09 = C1E6.A09(a6p.A0I(fbUserSession, threadKeyA00, immutableListCopyOf2, "", strA00, "", 0, false));
                C24750yX.A0C(listenableFutureA09);
                C42349K4c.A0K(c41702Jm5.A07.A00, C2AA.A01(new KJ7((Function1) C43835Km7.A00, 2), listenableFutureA09), false);
                return;
            }
        }
        int iIntValue = c42349K4c.A1L.A0Q.A0S.intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                abstractC186918qp = (AbstractC186918qp) c42349K4c.A0W.get();
                i = 5505087;
            }
            KDA kda2 = c42349K4c.A1L;
            kda2.A0R.A01(true);
            if (C6HV.A0B.equals(c6hv)) {
                kda2.A0U.A02(false);
                return;
            }
            ThreadKey threadKey = c42349K4c.A1D.A0B.A05;
            if (threadKey != null) {
                C42349K4c.A0K(c42349K4c, c42349K4c.A19.A03(c42349K4c.A06, threadKey, c42349K4c.A1X, !c42349K4c.A1L.A0F.BYg()), false);
                return;
            }
            return;
        }
        abstractC186918qp = (AbstractC186918qp) c42349K4c.A0W.get();
        i = 5505086;
        AbstractC186918qp.A02(abstractC186918qp, i);
        KDA kda22 = c42349K4c.A1L;
        kda22.A0R.A01(true);
        if (C6HV.A0B.equals(c6hv)) {
        }
    }

    public static void A02(C41975Jt3 c41975Jt3) {
        C53779Qay c53779Qay;
        C42349K4c c42349K4c = c41975Jt3.A00;
        KDA kda = c42349K4c.A1L;
        if (kda.A0E.A00.A00 != 2) {
            if (!kda.A0K.Ba8() && (c53779Qay = c42349K4c.A1I) != null) {
                C52829Pu8 c52829Pu8 = c53779Qay.A09;
                if (c52829Pu8 != null) {
                    c52829Pu8.A01();
                }
                C53779Qay.A00(c53779Qay.A01, c53779Qay);
            }
            KD9 kd9 = kda.A0Q;
            kd9.A0O = null;
            kd9.A0a = null;
            kda.D9g();
        }
    }

    public void A03() {
        RectF rectF;
        Integer num;
        J7F j7f;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KD1 kd1 = c42349K4c.A1L.A0F;
        if (kd1.A00 == null || (rectF = kd1.A01) == null || (num = kd1.A06) == null || (j7f = c42349K4c.A15) == null) {
            return;
        }
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView = j7f.A01;
        if (colorAdjustmentGLSurfaceView == null || colorAdjustmentGLSurfaceView.A00.A0B == null) {
            int iIntValue = num.intValue();
            if (colorAdjustmentGLSurfaceView != null) {
                colorAdjustmentGLSurfaceView.queueEvent(new KWX(rectF, colorAdjustmentGLSurfaceView, iIntValue));
                colorAdjustmentGLSurfaceView.requestRender();
            }
        }
    }

    public void A04() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        J7F j7f = c42349K4c.A15;
        if (j7f != null) {
            ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView = j7f.A01;
            if (colorAdjustmentGLSurfaceView == null || colorAdjustmentGLSurfaceView.A01 == null) {
                C4KU c4ku = (C4KU) c42349K4c.A0o.get();
                ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView2 = j7f.A01;
                if (colorAdjustmentGLSurfaceView2 != null) {
                    colorAdjustmentGLSurfaceView2.A00.A0D = c4ku;
                }
                C40652JMu c40652JMu = new C40652JMu(this);
                if (colorAdjustmentGLSurfaceView2 != null) {
                    colorAdjustmentGLSurfaceView2.A01 = c40652JMu;
                }
            }
        }
    }

    public void A05() {
        JVU jvu;
        boolean zA01;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C41624Jkf.A01(c42349K4c.A1E, "close");
        C41701Jm3 c41701Jm3 = c42349K4c.A1L.A0S;
        if (c41701Jm3.A09.BYH()) {
            zA01 = C41701Jm3.A00(c41701Jm3);
        } else {
            C42041JuR c42041JuR = c41701Jm3.A01;
            if (C42041JuR.A0N(c42041JuR) && C6HZ.A02.equals(c42041JuR.A0S.A00())) {
                C42041JuR.A0B(c42041JuR.A0a, c42041JuR);
                c42041JuR.A0V.A0U();
            } else {
                if (C42041JuR.A0J(c42041JuR)) {
                    return;
                }
                if (C42041JuR.A0L(c42041JuR) || c42041JuR.A14() || !(!C18N.A1X(C1CO.A08(), 36318986484333331L) || (jvu = c42041JuR.A0S) == null || (!KDC.A00(jvu.A00)))) {
                    c42041JuR.A0i();
                    return;
                } else {
                    JVU jvu2 = c42041JuR.A0S;
                    if (jvu2 != null) {
                        KDC.A00(jvu2.A00);
                    }
                }
            }
            if (c41701Jm3.A04.A00()) {
                return;
            } else {
                zA01 = C41701Jm3.A01(c41701Jm3, C0RG.A01);
            }
        }
        if (zA01) {
            return;
        }
        C42349K4c.A0A(c41701Jm3.A04.A00);
        C42349K4c.A08(c42349K4c);
        C42349K4c.A09(c42349K4c);
        C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4c);
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        C6HV c6hv = montageComposerFragment.A0A;
        C41951JsL.A01(c41951JsLA0l, c6hv).A00(EnumC81693qi.A0Q, C2KN.A0U, C2KO.A0i, C2KS.A06, c6hv);
        C40913JXq c40913JXq = (C40913JXq) c42349K4c.A0E.get();
        C6HV c6hv2 = montageComposerFragment.A0A;
        String str = c42349K4c.A1b;
        c40913JXq.A00(c6hv2, str, AbstractC76793hO.A00(MapboxConstants.ANIMATION_DURATION_SHORT));
        ThreadKey threadKey = montageComposerFragment.A0B.A05;
        if (threadKey == null || !C6HW.A04(montageComposerFragment.A0A)) {
            return;
        }
        ((C131586Hi) c42349K4c.A0G.get()).A02(threadKey.A06, C0RG.A0N, C0RG.A01, JEY.A00(montageComposerFragment.A0A), str);
    }

    public void A06() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        JNK jnk = c42349K4c.A1P;
        if (jnk.A00 == 0) {
            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
            if (C6HW.A04(montageComposerFragment.A0A)) {
                C42349K4c.A07(new InterfaceC44280Ku1() { // from class: X.KCX
                    @Override // p000X.InterfaceC44280Ku1
                    public final void ADM(Activity activity, Sticker sticker) {
                        C42349K4c c42349K4c2 = this.A00.A00;
                        CallerContext callerContext2 = C42349K4c.A1j;
                        InterfaceC44588Kz8 interfaceC44588Kz8 = c42349K4c2.A1D.A07;
                        if (interfaceC44588Kz8 != null) {
                            interfaceC44588Kz8.CWl(sticker);
                        }
                    }
                }, c42349K4c, C0RG.A15);
            }
            String str = c42349K4c.A1b;
            if (str != null) {
                C40912JXp c40912JXp = (C40912JXp) c42349K4c.A0N.get();
                KDA kda = c42349K4c.A1L;
                KD9 kd9 = kda.A0Q;
                int i = kd9.A00;
                MontageComposerFragment montageComposerFragment2 = c42349K4c.A1D;
                String string = new MediaResourceSendSource(AbstractC157977az.A01(montageComposerFragment2.A0A, i, AnonymousClass001.A1O(kd9.A0L.getVisibility())), AbstractC157977az.A02(i, false), kd9.A0T).toString();
                Set set = kda.A0P.A0C;
                long size = set.size();
                String strA00 = JEH.A00(kda.A0Q.A0S);
                FbUserSession fbUserSessionA02 = C1BN.A02();
                C40850JVc c40850JVc = c40912JXp.A01;
                if (!c40850JVc.A00(fbUserSessionA02)) {
                    String strA0i = C18P.A0i();
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40912JXp.A00), "ls_media_click_send");
                    C37709HvM c37709HvM = new C37709HvM();
                    C37708HvL c37708HvL = new C37708HvL();
                    c37708HvL.A07("composer_session_id", strA0i);
                    c37709HvM.A02(c37708HvL, "client_data");
                    C37712HvP c37712HvP = new C37712HvP();
                    C37711HvO c37711HvO = new C37711HvO();
                    c37711HvO.A06("total_media_count", Long.valueOf(size));
                    c37712HvP.A02(c37711HvO, "client_data");
                    C37707HvK c37707HvK = new C37707HvK();
                    c37707HvK.A07("entry_point", string);
                    c37707HvK.A07("mime_type", strA00);
                    C37710HvN c37710HvN = new C37710HvN();
                    if (AbstractC36436HSr.A1Y(c37710HvN, c62112rgA0A, "type", c40850JVc.A00 ? "AdvancedCrypto" : "Other")) {
                        c62112rgA0A.A7h(c37709HvM, "session_id");
                        c62112rgA0A.A7h(c37712HvP, "total_media_count");
                        c62112rgA0A.A7h(c37710HvN, "thread");
                        AbstractC36435HSq.A1T(c62112rgA0A, str);
                        c62112rgA0A.A7h(c37707HvK, "media");
                        c62112rgA0A.Beo();
                    }
                }
                ((C40913JXq) c42349K4c.A0E.get()).A01(montageComposerFragment2.A0A, str, "tap_share_action", ImmutableMap.m424of((Object) "num_media", (Object) String.valueOf(set.size())));
                int i2 = kda.A0Q.A00;
                if (i2 == 2 || i2 == 1) {
                    C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4c.A0Y.get();
                    J8Q j8q = c42349K4c.A16;
                    C6HV c6hv = j8q.A01.A0A;
                    boolean zA01 = j8q.A01();
                    ThreadKey threadKey = montageComposerFragment2.A0B.A05;
                    boolean zA1W = C18O.A1W(kda.A0Q.A0S, C0RG.A0C);
                    C24750yX.A0G(c6hv, 1);
                    if (!C18P.A1Z(c41883Jr4.A03) && c41883Jr4.A04) {
                        C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1835));
                        EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
                        if (c62112rgA0A2.isSampled()) {
                            AbstractC36435HSq.A1T(c62112rgA0A2, str);
                            C62112rg.A07(c62112rgA0A2, "major_entry_point", AbstractC41817JoA.A00(c6hv));
                            C62112rg.A07(c62112rgA0A2, "minor_entry_point", AbstractC41817JoA.A01(c6hv, true));
                            c62112rgA0A2.A5N("is_selfie_view", Boolean.valueOf(zA01));
                            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A2);
                            AbstractC36438HSt.A1I(c62112rgA0A2, threadKey != null && threadKey.A15());
                            c62112rgA0A2.A5q(zA1W ? EnumC40053IzT.VIDEO : EnumC40053IzT.PHOTO, "visual_type");
                            c62112rgA0A2.Beo();
                        }
                    }
                }
            }
            c42349K4c.A1c = ECE.A00(609);
            KDA kda2 = c42349K4c.A1L;
            c42349K4c.A1X = kda2.A0L.A01 ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
            if (((C131626Ho) c42349K4c.A0K.get()).A00(c42349K4c.A06)) {
                AbstractC131636Hp.A00(kda2.A0L.A01);
            }
            c42349K4c.A1i = kda2.A0W.A01;
            jnk.A00 = 1;
            if (AbstractC93734aB.A0S(c42349K4c.A0H).A0U()) {
                Iterator it = kda2.A0P.A0C.iterator();
                while (it.hasNext()) {
                    C5VO c5vo = AbstractC93734aB.A0q(it).A0R;
                    if (c5vo == C5VO.A0I || c5vo == C5VO.A07) {
                        C0M4 c0m4 = c42349K4c.A0y;
                        C79Y c79y = (C79Y) c0m4.get();
                        Context context = c42349K4c.A01;
                        c79y.A07(new K9M(this), "upload_video_interstitial", context.getString(2132026147), context.getString(2132026146));
                        ((C79Y) c0m4.get()).A05(montageComposerFragment.mFragmentManager, "upload_video_interstitial");
                        return;
                    }
                }
            }
            A01(this);
        }
    }
}

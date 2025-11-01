package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5fa */
/* loaded from: classes4.dex */
public final class C117455fa implements CallerContextable {
    public static final String __redex_internal_original_name = "RegularVideoUploadHandler";
    public Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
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
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final InterfaceC50553OYf A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final boolean shouldInitVideoLite;

    public C117455fa(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = C273318u.A00(65947);
        this.A05 = C273518x.A00(49526);
        this.A08 = C273518x.A00(132625);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 132626);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 132621);
        this.A07 = C273318u.A00(132649);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A04 = C27791Ba.A00(contextA00, 65619);
        this.A0B = C273518x.A00(132639);
        this.A0K = C273518x.A00(100972);
        this.A0H = C273518x.A00(16398);
        this.A0D = C273518x.A00(16433);
        this.A0F = C273518x.A00(132633);
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(300L, TimeUnit.SECONDS);
        this.A0J = c31701Wa.A02();
        this.A0E = C273318u.A00(114866);
        C273418w c273418wA00 = C273518x.A00(132668);
        this.A0A = c273418wA00;
        this.A0C = C273318u.A00(132624);
        this.A0G = C273518x.A00(132642);
        this.A0L = C273318u.A00(66038);
        this.A0I = C273518x.A00(32774);
        this.A0M = C273318u.A00(132648);
        c273418wA00.A00.get();
        this.shouldInitVideoLite = false;
        this.A02 = C273518x.A00(49410);
    }

    public static final C105094wT A00(C117455fa c117455fa) {
        return (C105094wT) C273418w.A0D(c117455fa.A0L);
    }

    public static final C117275fI A01(C117455fa c117455fa) {
        return (C117275fI) C273418w.A0D(c117455fa.A0M);
    }

    public static final GDM A02(C117455fa c117455fa) {
        return (GDM) C273418w.A0D(c117455fa.A0K);
    }

    public static final ListenableFuture A03(FbUserSession fbUserSession, C117455fa c117455fa, MediaResource mediaResource, long j, long j2, boolean z) {
        C105094wT c105094wTA00 = A00(c117455fa);
        String str = mediaResource.A10;
        String strA01 = c105094wTA00.A01(4, str);
        if (!c117455fa.A04(mediaResource, j, z)) {
            A02(c117455fa).A00(str);
            return C1FJ.A01;
        }
        A02(c117455fa).A01(str);
        if (strA01 != null) {
            A00(c117455fa).A06(strA01, null, 4, 1106);
        }
        A01(c117455fa).A08(fbUserSession, mediaResource, C0RG.A01, C0RG.A00);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("mediaResource", mediaResource);
        bundleA0G.putBoolean("transcode", true);
        bundleA0G.putBoolean(AbstractC44809L6o.A00(448), z);
        bundleA0G.putLong("estimatedBytes", j);
        bundleA0G.putLong("attempt_id", j2);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A08(C117455fa.class, "media_transcode"), (BlueServiceOperationFactory) C273418w.A0D(c117455fa.A03), C18M.A00(255), 927178172), true);
        C24750yX.A0C(c1ezA00);
        ((C117415fW) C273418w.A0D(c117455fa.A06)).A02(c1ezA00, mediaResource);
        return C2AA.A02(new H76(c117455fa, mediaResource, strA01), c1ezA00, C273418w.A0E(c117455fa.A0H));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A04(MediaResource mediaResource, long j, boolean z) {
        VideoTranscodeParams videoTranscodeParams;
        VideoTranscodeParams videoTranscodeParams2;
        boolean z2 = true;
        if (mediaResource.A0E == null && !mediaResource.A17 && !mediaResource.A18 && !C5VN.A02(mediaResource) && mediaResource.A0L == null) {
            if (!z) {
                NDS nds = (NDS) C273418w.A0D(this.A0G);
                FbUserSession fbUserSession = this.A01;
                if (mediaResource.A0R == C5VO.A0I && !C5VN.A08(mediaResource)) {
                    C0M4 c0m4 = nds.A02;
                    C4A5 c4a5A04 = C1CO.A04(c0m4);
                    C1DO c1do = C1DO.A0A;
                    if ((!C18N.A1V(c1do, c4a5A04, 72341328168360727L) || (videoTranscodeParams2 = mediaResource.A0W) == null || (videoTranscodeParams2.A02 == 1.0f && videoTranscodeParams2.A01 == 0.0f && videoTranscodeParams2.A03 == 0.0f && videoTranscodeParams2.A00 == 0.0f)) && (!C18N.A1V(c1do, C1CO.A04(c0m4), 72341328168950556L) || (videoTranscodeParams = mediaResource.A0W) == null || videoTranscodeParams.A04 == MessengerIgluFilter.A0A)) {
                        long j2 = mediaResource.A07;
                        if (j2 != 0) {
                            if (j < j2) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                long jAxI = mobileConfigUnsafeContext.AxI(36592614561219605L) * 1048576;
                                long jAxI2 = mobileConfigUnsafeContext.AxI(36592614561285142L) * 1048576;
                                if (j2 <= jAxI || (j > 0 && ((int) (((j2 - j) * 100) / j2)) < 10)) {
                                    z2 = false;
                                } else {
                                    C46799MQm c46799MQmA02 = nds.A03.A02(fbUserSession);
                                    Integer num = c46799MQmA02.A01;
                                    MGY mgy = c46799MQmA02.A00;
                                    if (num.equals(C0RG.A0C)) {
                                        if (!nds.A00.A0Q()) {
                                            jAxI = jAxI2;
                                        }
                                        int iOrdinal = mgy.ordinal();
                                        if ((iOrdinal == 5 || iOrdinal == 4) && j2 <= jAxI) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Uri uri = mediaResource.A0G;
                if (uri != null) {
                    uri.getEncodedPath();
                }
                if (!z2) {
                    ((C117255fF) C273418w.A0D(this.A08)).A01(mediaResource, null);
                }
                mediaResource.A01();
            }
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture A05(H9G h9g, MediaResource mediaResource) {
        boolean z;
        ListenableFuture listenableFutureA05;
        boolean z2;
        long j;
        boolean zA1V;
        ListenableFuture listenableFutureA03;
        MediaResource mediaResourceA00;
        C0M4 c0m4;
        ListenableFuture listenableFutureA00;
        ImmutableSet immutableSet = C7XD.A01;
        C5VO c5vo = mediaResource.A0R;
        if (!immutableSet.contains(c5vo)) {
            throw AbstractC93744aC.A0V();
        }
        C273418w.A0G(this.A0I);
        long jA00 = AbstractC09130Jc.A00();
        SettableFuture settableFutureA0f = C18N.A0f();
        C0M4 c0m42 = this.A0C.A00;
        C5fG c5fG = (C5fG) c0m42.get();
        FbUserSession fbUserSession = this.A01;
        C1C7.A04(fbUserSession, 132623);
        if (((C117255fF) c5fG.A00.get()).A00(mediaResource) != null) {
            boolean z3 = false;
            if (c5vo != null && c5vo != C5VO.A0B && c5vo != C5VO.A0C) {
                z3 = true;
            }
            z = z3;
        }
        C105094wT c105094wTA00 = A00(this);
        String str = mediaResource.A10;
        String strA01 = c105094wTA00.A01(4, str);
        if (strA01 != null) {
            A00(this).A06(strA01, null, 4, 1103);
        }
        if (!z || (listenableFutureA05 = A01(this).A05(fbUserSession, mediaResource)) == null) {
            if (strA01 != null) {
                A00(this).A06(strA01, null, 4, 1105);
            }
            listenableFutureA05 = null;
        } else if (strA01 != null) {
            A00(this).A06(strA01, null, 4, 1104);
        }
        if (listenableFutureA05 != null) {
            A02(this).A00(str);
            return listenableFutureA05;
        }
        C117275fI c117275fIA01 = A01(this);
        Integer num = C0RG.A00;
        c117275fIA01.A07(fbUserSession, mediaResource, C7VY.A00(null, settableFutureA0f, num, num));
        C0M4 c0m43 = this.A0B.A00;
        ((C117295fK) c0m43.get()).A0B(mediaResource, jA00);
        A01(this);
        if (!C117275fI.A01(mediaResource)) {
            A01(this).A0A(fbUserSession, mediaResource, null, settableFutureA0f);
            A02(this).A00(str);
            return settableFutureA0f;
        }
        C273418w.A0G(this.A0F);
        if (GPI.A00(mediaResource)) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("mediaResource", mediaResource);
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A08(C117455fa.class, "media_dedupe"), (BlueServiceOperationFactory) C273418w.A0D(this.A03), C18M.A00(476), 1752852296), true);
            C24750yX.A0C(c1ezA00);
            ((C117415fW) C273418w.A0D(this.A06)).A02(c1ezA00, mediaResource);
            O4D o4d = O4D.A00;
            C0M4 c0m44 = this.A0H.A00;
            C2AH c2ahA02 = C2AA.A02(o4d, c1ezA00, (Executor) c0m44.get());
            String strA012 = A00(this).A01(4, str);
            if (strA012 != null) {
                A00(this).A06(strA012, C24750yX.A07(2L), 4, 1103);
            }
            C1E6.A0E(new H90(this, mediaResource, fbUserSession, settableFutureA0f, strA012, 1), c2ahA02, (Executor) c0m44.get());
        }
        boolean zContains = C7XD.A02.contains(c5vo);
        if (C7XD.A00.contains(mediaResource.A0y) || !zContains) {
            z2 = AnonymousClass001.A1S(mediaResource.A0L);
        }
        C34338GIu c34338GIu = (C34338GIu) C273418w.A0D(this.A07);
        try {
            C30252EFb c30252EFb = (C30252EFb) c34338GIu.A04.submit(new HGH(3, c34338GIu, fbUserSession, mediaResource)).get(300L, TimeUnit.MILLISECONDS);
            j = c30252EFb == null ? -1L : c30252EFb.A00;
        } catch (InterruptedException e) {
            C18960nH.A05(C34338GIu.class, "Timed out.", e);
            j = -2;
        } catch (Exception e2) {
            C18960nH.A05(C34338GIu.class, "Cannot estimate num bytes in Media.", e2);
            j = -3;
        }
        C5fG c5fG2 = (C5fG) c0m42.get();
        boolean z4 = false;
        if (j > 0) {
            C0M4 c0m45 = c5fG2.A01;
            C05E c05e = (C05E) c0m45.get();
            Integer num2 = C0RG.A01;
            if ((c05e.A07(num2) > 0 || ((C05E) c0m45.get()).A07(num) > 0) && (((C05E) c0m45.get()).A09(num2, j) || ((C05E) c0m45.get()).A09(num, j))) {
                z4 = true;
            }
        }
        if (mediaResource.A0L != null && ThreadKey.A0p(mediaResource.A0K)) {
            zA1V = true;
        } else if (c5vo != C5VO.A0I || mediaResource.A0X != null) {
            zA1V = false;
        } else if (ThreadKey.A0p(mediaResource.A0K)) {
            boolean zA02 = C5VN.A02(mediaResource);
            C273418w.A0G(this.A0A);
            C4A5 c4a5A03 = C1CO.A03();
            zA1V = zA02 ? C18N.A1V(C1DO.A0A, c4a5A03, 72341405476854660L) : C18N.A1X(c4a5A03, 72341328167705360L);
        } else {
            C273418w.A0G(this.A0A);
            zA1V = false;
        }
        if (zA1V) {
            boolean zA04 = A04(mediaResource, j, z4);
            GDM gdmA02 = A02(this);
            if (zA04) {
                C273418w.A0C(gdmA02.A01).markerPoint(481247024, C18P.A06(str), "media_videolite_enabled");
            } else {
                gdmA02.A00(str);
            }
            A01(this).A08(fbUserSession, mediaResource, num, num);
            if (zA04) {
                A01(this).A08(fbUserSession, mediaResource, C0RG.A01, num);
            }
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putParcelable("mediaResource", mediaResource);
            bundleA0G2.putLong("attempt_id", jA00);
            bundleA0G2.putBoolean("skip_transcode", !zA04);
            bundleA0G2.putSerializable(ECE.A00(82), h9g);
            bundleA0G2.putString("trace_id", null);
            BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273418w.A0D(this.A03);
            String strA00 = C18M.A00(612);
            C1EZ c1ezA002 = C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession, CallerContext.A08(C117455fa.class, strA00), blueServiceOperationFactory, strA00, -1020877839), true);
            C24750yX.A0C(c1ezA002);
            ((C117415fW) C273418w.A0D(this.A06)).A02(c1ezA002, mediaResource);
            C159897eY c159897eY = new Function() { // from class: X.7eY
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ Object apply(Object obj) {
                    OperationResult operationResult = (OperationResult) obj;
                    C24750yX.A0G(operationResult, 0);
                    Object objA09 = operationResult.A09();
                    C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.ui.media.attachments.model.MediaUploadResult");
                    return objA09;
                }
            };
            c0m4 = this.A0H.A00;
            listenableFutureA00 = C2AA.A02(c159897eY, c1ezA002, (Executor) c0m4.get());
        } else {
            if (!z2) {
                A02(this).A00(str);
                listenableFutureA03 = C1FJ.A01;
            } else if (!z || (mediaResourceA00 = ((C117255fF) C273418w.A0D(this.A08)).A00(mediaResource)) == null) {
                listenableFutureA03 = A03(fbUserSession, this, mediaResource, j, jA00, z4);
            } else {
                C40728JPx c40728JPx = (C40728JPx) C273418w.A0D(this.A0E);
                ListenableFuture listenableFutureSubmit = c40728JPx.A01.submit(new CallableC43209Kar(fbUserSession, c40728JPx, mediaResourceA00));
                C24750yX.A0C(listenableFutureSubmit);
                listenableFutureA03 = C2AA.A00(new C35929H7t(this, mediaResource, j, jA00, z4), listenableFutureSubmit, C273418w.A0E(this.A0H));
            }
            C187888sk c187888sk = new C187888sk(new C22549AnT(23, fbUserSession, mediaResource, this), 1);
            c0m4 = this.A0H.A00;
            listenableFutureA00 = C2AA.A00(new C35933H7x(3, jA00, fbUserSession, h9g, this, mediaResource), C2AA.A00(c187888sk, listenableFutureA03, (Executor) c0m4.get()), (Executor) c0m4.get());
            C24750yX.A0F(listenableFutureA00);
            C7Qi c7QiA00 = C117295fK.A00((C117295fK) c0m43.get(), mediaResource);
            if (c7QiA00 != null) {
                c7QiA00.A01.A0G("is_segmented_upload", false);
            }
        }
        C1E6.A0E(new H8S(3, fbUserSession, mediaResource, settableFutureA0f, h9g, this), listenableFutureA00, (Executor) c0m4.get());
        return settableFutureA0f;
    }
}

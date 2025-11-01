package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.K4a */
/* loaded from: classes8.dex */
public final class C42347K4a implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageComposerCompositionMessageController";
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C42041JuR A07;
    public MontageComposerFragment A08;
    public C41977Jt8 A09;
    public C53779Qay A0A;
    public KDA A0B;
    public JY3 A0C;
    public boolean A0D;

    private C2AC A00(FbUserSession fbUserSession, ThreadKey threadKey, EnumC113715Vc enumC113715Vc) {
        C40346JAp c40346JAp = (C40346JAp) this.A05.get();
        KDA kda = this.A0B;
        KD9 kd9 = kda.A0Q;
        Uri uri = kd9.A06;
        int i = kd9.A00;
        MontageComposerFragment montageComposerFragment = this.A08;
        C6HV c6hv = montageComposerFragment.A0A;
        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(c6hv, i, true), AbstractC157977az.A02(i, false), kd9.A0T);
        KD9 kd92 = kda.A0Q;
        MediaResourceCameraPosition mediaResourceCameraPositionA00 = AbstractC157977az.A00(kd92.A00);
        C5VV c5vv = kd92.A0P;
        EnumC131556Ha enumC131556HaA0B = kd92.A0B();
        MediaResource mediaResource = montageComposerFragment.A0B.A0G;
        C18O.A1M(fbUserSession, 0, c5vv);
        C24750yX.A0G(enumC113715Vc, 7);
        ListenableFuture listenableFutureA09 = C1E6.A09(uri);
        C2AH c2ahA0Z = ECJ.A0Z(c40346JAp.A01, new C42727KIz(fbUserSession, (JTO) C273418w.A0D(c40346JAp.A02), new C40825JUc(null, c5vv, C5VT.A0S, enumC113715Vc, mediaResourceCameraPositionA00, mediaResourceSendSource, AbstractC93754aD.A0s(enumC131556HaA0B), null, null, null, 0, 0)), listenableFutureA09);
        C24750yX.A0F(c2ahA0Z);
        return C2AA.A00(AbstractC36439HSu.A0Y(threadKey, fbUserSession, c40346JAp, mediaResource, false), c2ahA0Z, C1E5.A01);
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00bc: INVOKE (r8 I:X.2D2) STATIC call: X.2D2.A04(X.2D2):void A[MD:(X.2D2):void (m)], block:B:21:0x00bc */
    public static ListenableFuture A01(FbUserSession fbUserSession, C2D2 c2d2, ThreadKey threadKey, C42347K4a c42347K4a, MediaResource mediaResource, boolean z) {
        C2D2 c2d2A04;
        C2AC c2acA01;
        try {
            if (!c42347K4a.A07.A0U().isEmpty()) {
                KDA kda = c42347K4a.A0B;
                AnimatedMediaPreprocessData animatedMediaPreprocessDataAL1 = kda.A04.AL1();
                C5VS c5vs = new C5VS();
                Uri uriBNj = kda.A0Q.BNj();
                Preconditions.checkNotNull(uriBNj);
                c5vs.A03(uriBNj);
                C5VO c5vo = C5VO.A0I;
                c5vs.A07(c5vo);
                c5vs.A0x = EnumC118355hZ.A04.value;
                c5vs.A0N = animatedMediaPreprocessDataAL1;
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                C40346JAp c40346JAp = (C40346JAp) c42347K4a.A05.get();
                MontageComposerFragment montageComposerFragment = c42347K4a.A08;
                MediaResource mediaResource2 = montageComposerFragment.A0B.A0G;
                KD9 kd9 = kda.A0Q;
                int i = kd9.A00;
                MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(montageComposerFragment.A0A, i, true), AbstractC157977az.A02(i, false), kd9.A0T);
                KD9 kd92 = kda.A0Q;
                c2acA01 = c40346JAp.A01(fbUserSession, c2d2, threadKey, kd92.A0B(), kd92.A0P, c5vo, mediaResourceA0p, mediaResource2, AbstractC157977az.A00(kd92.A00), mediaResourceSendSource, c42347K4a.A0C.A03);
            } else {
                C40346JAp c40346JAp2 = (C40346JAp) c42347K4a.A05.get();
                MontageComposerFragment montageComposerFragment2 = c42347K4a.A08;
                MediaResource mediaResource3 = montageComposerFragment2.A0B.A0G;
                KDA kda2 = c42347K4a.A0B;
                KD9 kd93 = kda2.A0Q;
                MediaResourceSendSource mediaResourceSendSourceA0c = AbstractC36439HSu.A0c(montageComposerFragment2.A0A, kd93.A0T, kd93.A00, z);
                KD9 kd94 = kda2.A0Q;
                c2acA01 = c40346JAp2.A01(fbUserSession, c2d2, threadKey, kd94.A0B(), kd94.A0P, C5VO.A0I, mediaResource, mediaResource3, AbstractC157977az.A00(kd94.A00), mediaResourceSendSourceA0c, c42347K4a.A0C.A03);
            }
            C2D2.A04(c2d2);
            return c2acA01;
        } catch (Throwable th) {
            C2D2.A04(c2d2A04);
            throw th;
        }
    }

    private ListenableFuture A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        KDA kda = this.A0B;
        AnimatedMediaPreprocessData animatedMediaPreprocessDataAL1 = kda.A04.AL1();
        Uri uriAMA = kda.A04.AMA();
        if (uriAMA == null) {
            return AbstractC165617oR.A0h(AnonymousClass001.A0T("Failed to generate optimistic video"));
        }
        C5VS c5vs = new C5VS();
        c5vs.A0G = uriAMA;
        C5VO c5vo = C5VO.A0I;
        c5vs.A07(c5vo);
        c5vs.A0x = EnumC118355hZ.A04.value;
        c5vs.A0N = animatedMediaPreprocessDataAL1;
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
        boolean zA1W = C18O.A1W(kda.A0Q.A0S, C0RG.A0N);
        C40346JAp c40346JAp = (C40346JAp) this.A05.get();
        MontageComposerFragment montageComposerFragment = this.A08;
        MediaResource mediaResource = montageComposerFragment.A0B.A0G;
        KD9 kd9 = kda.A0Q;
        int i = kd9.A00;
        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(montageComposerFragment.A0A, i, true), AbstractC157977az.A02(i, false), kd9.A0T);
        return c40346JAp.A01(fbUserSession, null, threadKey, kda.A0Q.A0B(), zA1W ? C5VV.A03 : kda.A0Q.A0P, c5vo, mediaResourceA0p, mediaResource, AbstractC157977az.A00(zA1W ? 4 : kda.A0Q.A00), mediaResourceSendSource, this.A0C.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:269:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture A03(final FbUserSession fbUserSession, final ThreadKey threadKey, EnumC113715Vc enumC113715Vc, boolean z) {
        boolean z2;
        C62082rd c62082rdA00;
        final C2D2 c2d2A0O;
        final boolean z3;
        C41630Jkl c41630Jkl;
        MessengerIgluFilter messengerIgluFilter;
        InterfaceC44616Kza interfaceC44616KzaA0W;
        int i;
        int width;
        int height;
        C37790HxW c37790HxW;
        View view;
        ListenableFuture listenableFutureA00;
        this.A0D = z;
        KDA kda = this.A0B;
        Integer num = kda.A0Q.A0S;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            MediaResource mediaResource = kda.A0J.A0I;
            return (mediaResource == null || AbstractC29281Ij.A0A(mediaResource.A02())) ? A00(fbUserSession, threadKey, enumC113715Vc) : ((C40346JAp) this.A05.get()).A02(fbUserSession, threadKey, this.A0B.A0J.A0I, this.A08.A0B.A0G, false);
        }
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    throw C18O.A0W("Unsupported content type: ", JEH.A00(num));
                }
                InterfaceC44639Kzy interfaceC44639KzyA03 = this.A09.A03();
                if (interfaceC44639KzyA03 instanceof C37790HxW) {
                    c37790HxW = (C37790HxW) interfaceC44639KzyA03;
                } else if (!(interfaceC44639KzyA03 instanceof C37788HxU)) {
                    c37790HxW = null;
                }
                if (c37790HxW != null) {
                    this.A07.A0q(c37790HxW.A1X());
                }
                KDA kda2 = this.A0B;
                kda2.A0R.A01(true);
                C42041JuR c42041JuR = this.A07;
                if (!c42041JuR.A0U().isEmpty()) {
                    listenableFutureA00 = A02(fbUserSession, threadKey);
                } else {
                    CanvasEditorView canvasEditorView = c42041JuR.A0a;
                    if (canvasEditorView == null || canvasEditorView.getWidth() == 0 || canvasEditorView.getHeight() == 0) {
                        C40702JOu c40702JOu = (C40702JOu) this.A06.get();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("MediaEditorView not found, entry point: ");
                        C18N.A0I(c40702JOu.A00).DBI(__redex_internal_original_name, AnonymousClass001.A0b(this.A08.A0A, sbA0k));
                        view = kda2.A0V.A00;
                    } else {
                        view = c42041JuR.A0a;
                    }
                    C2D2 c2d2A0O2 = c42041JuR.A0O(view.getWidth(), view.getHeight(), 0);
                    try {
                        C40346JAp c40346JAp = (C40346JAp) this.A05.get();
                        MontageComposerFragment montageComposerFragment = this.A08;
                        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(montageComposerFragment.A0A, 4, true), C5VZ.A03, null);
                        MediaResourceCameraPosition mediaResourceCameraPosition = new MediaResourceCameraPosition(EnumC113705Vb.A04);
                        C5VV c5vv = C5VV.A04;
                        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A07;
                        KD9 kd9 = kda2.A0Q;
                        listenableFutureA00 = c40346JAp.A00(fbUserSession, c2d2A0O2, threadKey, enumC131556Ha, c5vv, enumC113715Vc, montageComposerFragment.A0B.A0G, mediaResourceCameraPosition, mediaResourceSendSource, kd9.A0V, kd9.A0U, kd9.A00);
                    } finally {
                        C2D2.A04(c2d2A0O2);
                    }
                }
                if (c37790HxW != null) {
                    MontageBackgroundColor montageBackgroundColor = new MontageBackgroundColor();
                    montageBackgroundColor.A01 = new int[]{0, 0};
                    c42041JuR.A0q(montageBackgroundColor);
                    kda2.AFO();
                }
                return listenableFutureA00;
            }
            KD9 kd92 = kda.A0Q;
            Preconditions.checkState(kd92.BYn());
            MontageBackgroundColor montageBackgroundColor2 = kd92.A0O;
            int i2 = 0;
            boolean zA1S = AnonymousClass001.A1S(montageBackgroundColor2);
            C42041JuR c42041JuR2 = this.A07;
            Integer numValueOf = null;
            if (c42041JuR2.A10()) {
                if (zA1S) {
                    CanvasEditorView canvasEditorView2 = c42041JuR2.A0a;
                    width = canvasEditorView2.getWidth();
                    height = canvasEditorView2.getHeight();
                } else {
                    KD9 kd93 = kda.A0Q;
                    C40310J9f c40310J9fA00 = AbstractC40417JDm.A00(kd93.A0L, kd93.A0P, kd93.A04, kd93.A02, kd93.A03, kd93.A00);
                    i2 = c40310J9fA00.A01;
                    if (i2 == 0) {
                        i = 0;
                    } else if (i2 == 1) {
                        i = 90;
                    } else if (i2 == 2) {
                        i = 180;
                    } else {
                        if (i2 != 3) {
                            throw AnonymousClass001.A0L("Invalid rotation.");
                        }
                        i = 270;
                    }
                    numValueOf = Integer.valueOf(i);
                    width = c40310J9fA00.A02;
                    height = c40310J9fA00.A00;
                }
                c2d2A0O = c42041JuR2.A0O(width, height, i2);
            } else {
                c2d2A0O = null;
            }
            final C5VS c5vs = new C5VS();
            Uri uriBNj = kda.A0Q.BNj();
            Preconditions.checkNotNull(uriBNj);
            c5vs.A03(uriBNj);
            c5vs.A07(C5VO.A0I);
            c5vs.A06(C5VT.A03);
            c5vs.A0g = numValueOf;
            c5vs.A1D = true;
            CanvasEditorView canvasEditorView3 = kda.A0Q.A0L;
            String strA0e = canvasEditorView3.A0H;
            if (strA0e == null) {
                strA0e = C18O.A0e();
                canvasEditorView3.A0H = strA0e;
            }
            c5vs.A11 = strA0e;
            if (threadKey != null && ((C131626Ho) C272118f.A01(69506)).A01(fbUserSession, threadKey)) {
                C24750yX.A0G(enumC113715Vc, 0);
                c5vs.A0Q = enumC113715Vc;
            }
            KDA kda3 = this.A0B;
            if (kda3.A0Q.A0O != null) {
                this.A04.get();
                if (C81463qK.A01(fbUserSession)) {
                    int[] iArr = kda3.A0Q.A0O.A01;
                    C24750yX.A0G(iArr, 1);
                    MessengerIgluFilter messengerIgluFilter2 = MessengerIgluFilter.A0A;
                    VideoTranscodeParams videoTranscodeParams = new VideoTranscodeParams();
                    videoTranscodeParams.A05 = iArr;
                    videoTranscodeParams.A02 = 1.0f;
                    videoTranscodeParams.A01 = 0.0f;
                    videoTranscodeParams.A00 = 0.0f;
                    videoTranscodeParams.A03 = 0.0f;
                    videoTranscodeParams.A04 = messengerIgluFilter2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C42041JuR c42041JuR3 = this.A07;
                    AbstractC42001JtZ abstractC42001JtZAvn = (C42041JuR.A06(c42041JuR3) != C0RG.A0C || (interfaceC44616KzaA0W = c42041JuR3.A0a.A0W()) == null) ? null : interfaceC44616KzaA0W.Avn();
                    if (c42041JuR3.A11() && abstractC42001JtZAvn != null) {
                        this.A04.get();
                        if (C18N.A1X(C1CO.A05(fbUserSession), 72341328168360727L)) {
                            Layer layer = abstractC42001JtZAvn.A06;
                            float f = layer.A03;
                            CanvasEditorView canvasEditorView4 = c42041JuR3.A0a;
                            float fA03 = AbstractC36436HSr.A03(canvasEditorView4, f) * 2.0f;
                            float fA04 = AbstractC36436HSr.A04(canvasEditorView4, layer.A04) * AbstractC36436HSr.A03(canvasEditorView4, AbstractC36435HSq.A05(canvasEditorView4)) * 2.0f;
                            videoTranscodeParams.A02 = layer.A00;
                            videoTranscodeParams.A01 = -layer.A02;
                            videoTranscodeParams.A00 = fA03;
                            videoTranscodeParams.A03 = -fA04;
                        }
                    }
                    C42041JuR c42041JuR4 = this.A07;
                    if (c42041JuR4.A12() && (c41630Jkl = c42041JuR4.A0P) != null && (messengerIgluFilter = c41630Jkl.A04.A01) != null) {
                        videoTranscodeParams.A04 = messengerIgluFilter;
                    }
                    c5vs.A0W = videoTranscodeParams;
                }
            }
            if (c42041JuR2.A14()) {
                Preconditions.checkNotNull(c42041JuR2.A0R);
                C40756JRb c40756JRb = c42041JuR2.A0R.A08.A02;
                if (c40756JRb != null && c40756JRb.A02) {
                    c5vs.A02 = c40756JRb.A01;
                    c5vs.A01 = c40756JRb.A00;
                }
            }
            if (c42041JuR2.A10()) {
                z3 = c42041JuR2.A14();
            }
            return (c42041JuR2.A11() || c42041JuR2.A12()) ? ((AnonymousClass469) this.A02.get()).submit(new Callable() { // from class: X.Kb0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C42347K4a c42347K4a = this;
                    C2D2 c2d2 = c2d2A0O;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C5VS c5vs2 = c5vs;
                    boolean z4 = z3;
                    ThreadKey threadKey2 = threadKey;
                    C24750yX.A0G(fbUserSession2, 1);
                    C22380Akg c22380Akg = new C22380Akg(fbUserSession2, c2d2, (InterfaceC09350Kg) null, 18);
                    C0AR c0ar = C0AR.A00;
                    c5vs2.A0E = (Uri) AbstractC102924rJ.A00(c0ar, c22380Akg);
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs2);
                    Context context = c42347K4a.A00;
                    CallerContext callerContextA06 = CallerContext.A06(C42347K4a.class);
                    C24750yX.A0G(context, 2);
                    c5vs2.A0F = (Uri) AbstractC102924rJ.A00(c0ar, new C29049DmB(callerContextA06, mediaResourceA0p, context, fbUserSession2, null, 2));
                    return C42347K4a.A01(fbUserSession2, c2d2, threadKey2, c42347K4a, AbstractC93734aB.A0p(c5vs2), z4).get();
                }
            }) : A01(fbUserSession, c2d2A0O, threadKey, this, AbstractC93734aB.A0p(c5vs), z3);
        }
        KDA kda4 = this.A0B;
        boolean z4 = false;
        if (kda4.A0K.Ba8() || this.A0D || kda4.A0Q.A00 == 6) {
            z2 = true;
        } else {
            z2 = false;
            if (this.A07.A12()) {
            }
        }
        boolean z5 = (kda4.A0Q.A06 == null || this.A07.A10() || z2) ? false : true;
        MediaResource mediaResource2 = kda4.A0J.A0I;
        if (mediaResource2 != null && threadKey == mediaResource2.A0K && !AbstractC29281Ij.A0A(mediaResource2.A02())) {
            z4 = true;
        }
        if (this.A0A != null && kda4.A0K.Ba8()) {
            Preconditions.checkNotNull(threadKey);
            SettableFuture settableFutureA0f = C18N.A0f();
            C53779Qay c53779Qay = this.A0A;
            if (c53779Qay == null) {
                settableFutureA0f.setFuture(AbstractC165617oR.A0h(AnonymousClass001.A0T("mPostCaptureEffectViewController is null")));
                return settableFutureA0f;
            }
            C53779Qay.A01(new C42547KBt(fbUserSession, threadKey, this, enumC113715Vc, settableFutureA0f), c53779Qay);
            return settableFutureA0f;
        }
        if (z5) {
            this.A04.get();
            C6HV c6hv = this.A08.A0A;
            C24750yX.A0G(fbUserSession, 0);
            if (!C6HW.A03(c6hv) || !C18N.A1X(C1CO.A03(), 72341671764827609L)) {
                return z4 ? ((C40346JAp) this.A05.get()).A02(fbUserSession, threadKey, this.A0B.A0J.A0I, this.A08.A0B.A0G, false) : A00(fbUserSession, threadKey, enumC113715Vc);
            }
        }
        if (!this.A07.A0U().isEmpty()) {
            return A02(fbUserSession, threadKey);
        }
        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(this.A0B);
        View viewBNo = interfaceC44619KzdA00 != null ? interfaceC44619KzdA00.BNo() : null;
        C41977Jt8 c41977Jt8 = this.A09;
        if (c41977Jt8.A03() != null && c41977Jt8.A03().Adx() == C6HZ.A03) {
            C37443Hqk c37443Hqk = c41977Jt8.A06;
            viewBNo = null;
            if (c37443Hqk != null && (c62082rdA00 = C37443Hqk.A00(c37443Hqk, c41977Jt8.A09.A0I())) != null) {
                viewBNo = c62082rdA00.mView;
            }
        }
        return C2AA.A00(new KJF(3, fbUserSession, threadKey, this, enumC113715Vc), ECI.A0o(this.A02, new KJ7(this, 0), C1E6.A09(viewBNo)), C1E5.A01);
    }
}

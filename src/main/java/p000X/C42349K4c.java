package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.fragment.MusicPostSelectionBottomSheetFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.InteractiveAddYoursStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMentionStickerLayer;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.facebook.messaging.photos.editing.photolayer.photopicker.PhotoPickerBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.UserKey;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.K4c */
/* loaded from: classes8.dex */
public final class C42349K4c implements CallerContextable {
    public static final CallerContext A1j = CallerContext.A06(C42349K4c.class);
    public static final String __redex_internal_original_name = "MontageComposerController";
    public long A00;
    public Context A01;
    public View A02;
    public ViewGroup A03;
    public ViewGroup A04;
    public ConstraintLayout A05;
    public FbUserSession A06;
    public C93814aK A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public C0M4 A0b;
    public C0M4 A0c;
    public C0M4 A0d;
    public C0M4 A0e;
    public C0M4 A0f;
    public C0M4 A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C0M4 A0j;
    public C0M4 A0k;
    public C0M4 A0l;
    public C0M4 A0m;
    public C0M4 A0n;
    public C0M4 A0o;
    public C0M4 A0p;
    public C0M4 A0q;
    public C0M4 A0r;
    public C0M4 A0s;
    public C0M4 A0t;
    public C0M4 A0u;
    public C0M4 A0v;
    public C0M4 A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public C0M4 A0z;
    public EGk A10;
    public C42041JuR A11;
    public J28 A12;
    public C37791HxX A13;
    public C41910JrZ A14;
    public J7F A15;
    public J8Q A16;
    public JTP A17;
    public C42016Jtr A18;
    public C42347K4a A19;
    public C40647JMp A1A;
    public C41976Jt4 A1B;
    public C40903JXg A1C;
    public MontageComposerFragment A1D;
    public C41624Jkf A1E;
    public C37227Hkr A1F;
    public C41977Jt8 A1G;
    public J60 A1H;
    public C53779Qay A1I;
    public CanvasEditorView A1J;
    public C40828JUf A1K;
    public KDA A1L;
    public JT9 A1M;
    public MontageMagicModBackdropFragment A1N;
    public JY3 A1O;
    public JNK A1P;
    public C7XX A1Q;
    public JYW A1R;
    public C23101Ax8 A1S;
    public C23101Ax8 A1T;
    public GSn A1U;
    public C57792iM A1V;
    public InterfaceC165107nL A1W;
    public EnumC113715Vc A1X;
    public AbstractC1521779z A1Y;
    public C43961wV A1Z;
    public EnumC40731qI A1a;
    public String A1b;
    public String A1c;
    public Executor A1d;
    public InterfaceC12750aj A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;

    /* JADX WARN: Removed duplicated region for block: B:85:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(C42349K4c c42349K4c) {
        int iBND;
        double d;
        int i;
        C42041JuR c42041JuR = c42349K4c.A11;
        if (c42041JuR.A14()) {
            Preconditions.checkNotNull(c42041JuR.A0R);
            C40756JRb c40756JRb = c42041JuR.A0R.A08.A02;
            if (c40756JRb != null && c40756JRb.A00 - c40756JRb.A01 > 0) {
                if (c42041JuR.A14()) {
                    Preconditions.checkNotNull(c42041JuR.A0R);
                    C40756JRb c40756JRb2 = c42041JuR.A0R.A08.A02;
                    i = c40756JRb2 != null ? c40756JRb2.A00 - c40756JRb2.A01 : -1;
                }
                return i;
            }
        }
        KD9 kd9 = c42349K4c.A1L.A0Q;
        double d2 = 0.0d;
        if (kd9.BYn()) {
            CanvasEditorView canvasEditorView = kd9.A0L;
            if (canvasEditorView.A0W() != null) {
                InterfaceC44616Kza interfaceC44616KzaA0W = canvasEditorView.A0W();
                if (interfaceC44616KzaA0W == null || interfaceC44616KzaA0W.BND() != 0) {
                    InterfaceC44616Kza interfaceC44616KzaA0W2 = canvasEditorView.A0W();
                    if (interfaceC44616KzaA0W2 != null) {
                        iBND = interfaceC44616KzaA0W2.BND();
                        d = iBND / 1000.0d;
                        if (Double.valueOf(d) != null) {
                            d2 = d;
                        }
                    }
                } else {
                    VideoPlayerParams videoPlayerParams = kd9.A0Q;
                    if (videoPlayerParams != null) {
                        iBND = videoPlayerParams.A0O;
                        d = iBND / 1000.0d;
                        if (Double.valueOf(d) != null) {
                        }
                    }
                }
            }
        }
        return (long) (d2 * 1000.0d);
    }

    public static long A01(C42349K4c c42349K4c) {
        if (c42349K4c.A1L.A0Q.A0S == C0RG.A0C) {
            return Math.min(A00(c42349K4c), ((InterfaceC44442Kwk) c42349K4c.A0T.get()).Bj5(c42349K4c.A06, c42349K4c.A1D.A0A));
        }
        return 15000L;
    }

    public static J6F A02(C42349K4c c42349K4c) {
        FbUserSession fbUserSession = c42349K4c.A06;
        C24750yX.A0G(fbUserSession, 1);
        C6HV c6hv = c42349K4c.A1D.A0A;
        KDA kda = c42349K4c.A1L;
        C24750yX.A0G(kda.A0Q.A0S, 0);
        int i = kda.A0Q.A01;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        J6F j6f = new J6F();
        j6f.A00 = i;
        j6f.A04 = c6hv;
        j6f.A05 = false;
        j6f.A03 = null;
        j6f.A07 = null;
        j6f.A01 = scaleType;
        j6f.A06 = false;
        j6f.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j6f;
    }

    private void A03() {
        if (this.A1Y == null) {
            CanvasEditorView canvasEditorView = this.A1J;
            if (canvasEditorView.A0W() != null) {
                this.A1Y = new C39140IhC(this, 12);
                canvasEditorView.A0W().CmK(this.A1Y);
            }
        }
    }

    public static void A04(Uri uri, C2D2 c2d2, C42349K4c c42349K4c) {
        if (uri == null || c2d2 == null || !c2d2.A0A()) {
            return;
        }
        String strA0s = AbstractC93744aC.A0s(uri);
        FbUserSession fbUserSession = c42349K4c.A06;
        C27784D4a c27784D4a = (C27784D4a) C1C7.A04(fbUserSession, 82877);
        BTR btr = new BTR(strA0s, uri, 11);
        KD9 kd9 = c42349K4c.A1L.A0Q;
        int i = kd9.A00;
        C5VV c5vv = kd9.A0P;
        EnumC131556Ha enumC131556HaA0B = kd9.A0B();
        AbstractC22360AkL.A1O(c5vv, enumC131556HaA0B);
        BQ2 bq2 = new BQ2();
        bq2.A01 = btr;
        bq2.A00 = i;
        bq2.A03 = c5vv;
        bq2.A02 = enumC131556HaA0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c27784D4a.A02.D60(bq2);
        c27784D4a.A03.D60(c2d2);
        ((MagicModUploadImageService) c42349K4c.A0M.get()).A03(fbUserSession, new BTR(strA0s, AbstractC22353AkE.A0D(c2d2)));
    }

    public static void A05(C62112rg c62112rg, MontagePostReliabilityLogging montagePostReliabilityLogging) {
        c62112rg.A7f("target_id", montagePostReliabilityLogging.A00());
        c62112rg.A7f(ECE.A00(445), montagePostReliabilityLogging.A04);
        c62112rg.A7f(ECE.A00(467), montagePostReliabilityLogging.A03);
        c62112rg.A6Z("payload", montagePostReliabilityLogging.A01);
        c62112rg.A0E(ECE.A00(555));
        c62112rg.A7f(ECE.A00(489), null);
    }

    public static void A06(final C42041JuR c42041JuR, final C42349K4c c42349K4c, final MusicData musicData, final long j) {
        if (musicData == null) {
            j = C42041JuR.A02(c42041JuR) != null ? C42041JuR.A02(c42041JuR).A01 : 0L;
            musicData = c42041JuR.A0T();
            if (musicData == null) {
                return;
            }
        }
        c42349K4c.A0Z.get();
        if (C18N.A1X(C1CO.A05(c42349K4c.A06), 72341328168098580L)) {
            c42349K4c.A0N(musicData, j);
        } else {
            c42349K4c.A1d.execute(new Runnable() { // from class: X.KXq
                public static final String __redex_internal_original_name = "MontageComposerController$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    C42349K4c c42349K4c2 = c42349K4c;
                    C42041JuR c42041JuR2 = c42041JuR;
                    MusicData musicData2 = musicData;
                    long j2 = j;
                    long jA01 = C42349K4c.A01(c42349K4c2);
                    C0X0 childFragmentManager = c42349K4c2.A1D.getChildFragmentManager();
                    C43234KbL c43234KbL = new C43234KbL(c42041JuR2, c42349K4c2, 1);
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    AbstractC26450Cdh.A00(childFragmentManager, c42041JuR2, musicData2, c43234KbL, jA01, j2);
                }
            });
        }
    }

    public static void A07(InterfaceC44280Ku1 interfaceC44280Ku1, C42349K4c c42349K4c, Integer num) {
        View viewBNo;
        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(c42349K4c.A1L);
        Uri uriBME = null;
        if (interfaceC44619KzdA00 != null) {
            viewBNo = interfaceC44619KzdA00.BNo();
            uriBME = interfaceC44619KzdA00.BME();
        } else {
            viewBNo = null;
        }
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        FragmentActivity activity = montageComposerFragment.getActivity();
        if (viewBNo == null || uriBME == null) {
            return;
        }
        ThreadKey threadKey = montageComposerFragment.A0B.A05;
        if (threadKey != null) {
            ((C131586Hi) c42349K4c.A0G.get()).A02(threadKey.A06, num, C0RG.A0N, JEY.A00(montageComposerFragment.A0A), c42349K4c.A1b);
        }
        BitmapUtil bitmapUtil = (BitmapUtil) c42349K4c.A0B.get();
        CallerContext callerContext = A1j;
        C0M4 c0m4 = c42349K4c.A0t;
        C1E6.A0C(c0m4, new HXI(4, activity, interfaceC44280Ku1, c42349K4c), bitmapUtil.A07(uriBME, callerContext, (ExecutorService) c0m4.get()));
    }

    public static void A08(C42349K4c c42349K4c) {
        FbUserSession fbUserSession = c42349K4c.A06;
        C27784D4a c27784D4a = (C27784D4a) C1C7.A04(fbUserSession, 82877);
        C27364CtT c27364CtT = (C27364CtT) C1C7.A04(fbUserSession, 82876);
        C27790D4i c27790D4i = (C27790D4i) C1C7.A04(fbUserSession, 82878);
        c27364CtT.A04.D60(C17700kr.A00);
        c27790D4i.A01();
        c27784D4a.A01();
    }

    public static void A09(C42349K4c c42349K4c) {
        KD1 kd1 = c42349K4c.A1L.A0F;
        C2D2 c2d2 = kd1.A03;
        if (c2d2 != null) {
            c2d2.close();
        }
        kd1.A03 = null;
        C42041JuR c42041JuR = c42349K4c.A11;
        CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
        if (circularArtPickerView != null) {
            circularArtPickerView.A0H = null;
        }
        Iterator itA0u = C18O.A0u(c42041JuR.A0o.A0f);
        while (itA0u.hasNext()) {
            AbstractC42001JtZ abstractC42001JtZ = (AbstractC42001JtZ) itA0u.next();
            if (abstractC42001JtZ instanceof C38796IaB) {
                C38796IaB c38796IaB = (C38796IaB) abstractC42001JtZ;
                c38796IaB.A01.setImageDrawable(null);
                C2D2.A04(c38796IaB.A02);
                c38796IaB.A02 = null;
            }
        }
        c42349K4c.A1D.A10();
    }

    public static void A0A(C42349K4c c42349K4c) {
        Integer num;
        GSn gSn = c42349K4c.A1U;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1175));
        MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = GSn.A00(gSn);
        if (c62112rgA0A.isSampled() && ((num = montagePostReliabilityLoggingA00.A02) == C0RG.A00 || num == C0RG.A01)) {
            GSn.A03(c62112rgA0A, gSn, montagePostReliabilityLoggingA00);
            A05(c62112rgA0A, montagePostReliabilityLoggingA00);
            c62112rgA0A.Beo();
            GSn.A05(gSn, C0RG.A0N);
        }
        C0M4 c0m4 = c42349K4c.A0b;
        JWB jwb = (JWB) c0m4.get();
        if (jwb.A01.length() != 0) {
            jwb.A01 = "";
        }
        ((JWB) c0m4.get()).A00 = null;
    }

    public static void A0B(C42349K4c c42349K4c) {
        C22367AkT c22367AkTA0G = C18O.A0G();
        KDA kda = c42349K4c.A1L;
        Uri uri = kda.A0Q.A06;
        if (c22367AkTA0G == null || uri == null) {
            return;
        }
        BSV bsv = new BSV((EditWithAiE2eeParams) null, (Integer) null, (Integer) null, "", uri.toString(), "", false);
        boolean zA1P = AnonymousClass001.A1P(kda.A0Q.A00, 6);
        Context context = c42349K4c.A01;
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        c22367AkTA0G.A07(context, montageComposerFragment.getChildFragmentManager(), null, bsv, montageComposerFragment.A0B.A05, CKZ.A0G, null, c42349K4c.A1b, C18O.A0e(), new C43232KbJ(c42349K4c, 0), zA1P, false, false);
    }

    public static void A0C(C42349K4c c42349K4c) {
        MontageFeedbackOverlay montageFeedbackOverlay = c42349K4c.A1D.A0B.A0F;
        if (montageFeedbackOverlay == null || montageFeedbackOverlay.A00 == null) {
            return;
        }
        EnumC39884IwT enumC39884IwT = EnumC39884IwT.ADD_YOURS;
        G64 g64 = new G64();
        g64.A03 = enumC39884IwT;
        String str = enumC39884IwT.name;
        g64.A0F = str;
        g64.A07 = montageFeedbackOverlay;
        c42349K4c.A11.A0p(new ArtItem(g64), new CompositionInfo(C0RG.A0u, C0RG.A0N, str, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), null, true);
    }

    public static void A0D(C42349K4c c42349K4c) {
        MontageMusicSticker montageMusicSticker;
        MontageFeedbackOverlay montageFeedbackOverlay = c42349K4c.A1D.A0B.A0F;
        if (montageFeedbackOverlay == null || (montageMusicSticker = montageFeedbackOverlay.A08) == null) {
            return;
        }
        C23101Ax8 c23101Ax8 = c42349K4c.A1S;
        MusicData musicData = montageMusicSticker.A05;
        if (musicData != null) {
            c23101Ax8.A01.A00(montageMusicSticker, musicData);
        }
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) c23101Ax8.A01.A01.getValue();
        if (musicStickerPickerUiState != null) {
            c42349K4c.A0N(musicStickerPickerUiState.A04, musicStickerPickerUiState.A01);
        }
    }

    public static void A0E(C42349K4c c42349K4c) {
        ((AbstractC186918qp) c42349K4c.A0W.get()).A00.markerEnd(5505156, (short) 4);
        KDA kda = c42349K4c.A1L;
        kda.BSP();
        c42349K4c.A11.A0h();
        c42349K4c.A11.A0Z();
        kda.A02();
        JTP.A00(c42349K4c.A17);
    }

    public static void A0F(final C42349K4c c42349K4c) {
        C6HV c6hv = c42349K4c.A16.A01.A0A;
        C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4c);
        C24750yX.A0G(c6hv, 0);
        C41951JsL.A00(c41951JsLA0l).A02(EnumC81693qi.A09, c6hv);
        final C42041JuR c42041JuR = c42349K4c.A11;
        if (C42041JuR.A02(c42041JuR) == null) {
            A0G(c42349K4c);
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.KRk
            public static final String __redex_internal_original_name = "MontageComposerController$$ExternalSyntheticLambda9";

            @Override // java.lang.Runnable
            public final void run() {
                C42349K4c.A0G(this.A00);
            }
        };
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(c42349K4c.A01, 66204);
        final MusicData musicDataA0T = c42041JuR.A0T();
        final long j = C42041JuR.A02(c42041JuR) != null ? C42041JuR.A02(c42041JuR).A01 : 0L;
        C0X0 childFragmentManager = c42349K4c.A1D.getChildFragmentManager();
        long jA01 = A01(c42349K4c);
        C43234KbL c43234KbL = new C43234KbL(c42041JuR, c42349K4c, 0);
        Function0 function0 = new Function0() { // from class: X.KbN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C42349K4c.A06(c42041JuR, c42349K4c, musicDataA0T, j);
                return C0Es.A00;
            }
        };
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        C24750yX.A0H(childFragmentManager, 0, migColorScheme);
        final MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment = new MusicPostSelectionBottomSheetFragment();
        musicPostSelectionBottomSheetFragment.overrideColorScheme = migColorScheme;
        musicPostSelectionBottomSheetFragment.A02 = childFragmentManager;
        musicPostSelectionBottomSheetFragment.A01 = jA01;
        musicPostSelectionBottomSheetFragment.A03 = c42041JuR;
        musicPostSelectionBottomSheetFragment.A05 = runnable;
        musicPostSelectionBottomSheetFragment.A04 = musicDataA0T;
        musicPostSelectionBottomSheetFragment.A07 = c43234KbL;
        musicPostSelectionBottomSheetFragment.A00 = j;
        musicPostSelectionBottomSheetFragment.A06 = function0;
        c42349K4c.A1d.execute(new Runnable() { // from class: X.KRj
            public static final String __redex_internal_original_name = "MontageComposerController$$ExternalSyntheticLambda12";

            @Override // java.lang.Runnable
            public final void run() {
                MusicPostSelectionBottomSheetFragment musicPostSelectionBottomSheetFragment2 = musicPostSelectionBottomSheetFragment;
                C0X0 c0x0 = musicPostSelectionBottomSheetFragment2.A02;
                if (c0x0 != null && c0x0.A0a("MusicPostSelectionBottomSheetFragment") == null && C0A8.A01(c0x0)) {
                    musicPostSelectionBottomSheetFragment2.A0x(c0x0, "MusicPostSelectionBottomSheetFragment");
                }
            }
        });
    }

    public static void A0G(final C42349K4c c42349K4c) {
        C42041JuR c42041JuR = c42349K4c.A11;
        c42041JuR.A0b();
        c42041JuR.A0c();
        c42349K4c.A03();
        long jA01 = A01(c42349K4c);
        C43233KbK c43233KbK = new C43233KbK(c42349K4c, 1);
        final MusicPickerBottomSheetFragment musicPickerBottomSheetFragmentA00 = MusicPickerBottomSheetFragment.A0K.A00(null, null, C0RG.A00, new C43228KbF(c42349K4c, 1), c43233KbK, jA01);
        c42349K4c.A1d.execute(new Runnable() { // from class: X.KUg
            public static final String __redex_internal_original_name = "MontageComposerController$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                musicPickerBottomSheetFragmentA00.A1c(this.A00.A1D.getChildFragmentManager());
            }
        });
    }

    public static void A0H(final C42349K4c c42349K4c, final int i) {
        ((C1CI) c42349K4c.A0A.get()).A04(new Runnable() { // from class: X.KUf
            public static final String __redex_internal_original_name = "MontageComposerController$$ExternalSyntheticLambda13";

            @Override // java.lang.Runnable
            public final void run() {
                C42349K4c c42349K4c2 = this.A01;
                AbstractC165607oQ.A1D(c42349K4c2.A01, i, 0);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0I(C42349K4c c42349K4c, JZM jzm) {
        if (EnumC40731qI.A03 != c42349K4c.A1a && c42349K4c.A0c()) {
            KDA kda = c42349K4c.A1L;
            if (kda.A0T.BYH()) {
                if ((c42349K4c.A1g || !jzm.A03) && !AbstractC41100Jc9.A00(jzm.A01)) {
                    if (kda.A0H.A02.BNr().getVisibility() == 0) {
                        c42349K4c.A0Z.get();
                        if (C18N.A1X(C1CO.A05(c42349K4c.A06), 72341328167901970L)) {
                            c42349K4c.A07.A02();
                        }
                    }
                    if (!jzm.A03) {
                        c42349K4c.A07.A04();
                    }
                }
            }
        }
        c42349K4c.A1g = jzm.A03;
    }

    public static void A0J(C42349K4c c42349K4c, MediaResource mediaResource) {
        BitmapUtil bitmapUtil = (BitmapUtil) c42349K4c.A0B.get();
        Uri uri = mediaResource.A0G;
        CallerContext callerContext = A1j;
        C0M4 c0m4 = c42349K4c.A0J;
        C1E6.A0C(c0m4, new HXI(3, mediaResource, C1CO.A08(), c42349K4c), bitmapUtil.A07(uri, callerContext, (ExecutorService) c0m4.get()));
    }

    public static void A0K(C42349K4c c42349K4c, ListenableFuture listenableFuture, boolean z) {
        if (C6HW.A03(c42349K4c.A1D.A0A)) {
            c42349K4c.A0Z.get();
            if (C18N.A1X(C1CO.A05(c42349K4c.A06), 72341328169933604L)) {
                c42349K4c.A11.A0k();
            }
        }
        C1E6.A0E(new H91(1, c42349K4c, z), listenableFuture, c42349K4c.A1d);
    }

    public static void A0L(C42349K4c c42349K4c, boolean z) {
        KDA kda = c42349K4c.A1L;
        KD9 kd9 = kda.A0Q;
        Uri uriBNj = kd9.BNj();
        if (uriBNj == null) {
            uriBNj = kd9.A06;
        }
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        FragmentActivity activity = montageComposerFragment.getActivity();
        if (activity != null) {
            C23101Ax8 c23101Ax8 = c42349K4c.A1T;
            C6HV c6hv = montageComposerFragment.A0A;
            FbUserSession fbUserSession = c42349K4c.A06;
            String str = c42349K4c.A1b;
            MediaResource mediaResource = kda.A0J.A0I;
            c42349K4c.A0F.get();
            C42041JuR c42041JuR = c42349K4c.A11;
            MessengerStoryCreationLoggerData messengerStoryCreationLoggerDataA02 = C41951JsL.A02(c42041JuR.A0n, C42041JuR.A07(c42041JuR), A00(c42349K4c));
            Integer num = z ? C0RG.A01 : C0RG.A00;
            AbstractC22361AkM.A0y(2, c6hv, fbUserSession, str);
            C24750yX.A0G(num, 9);
            C38287IEw c38287IEw = new C38287IEw();
            c38287IEw.A01 = activity;
            c38287IEw.A04 = c6hv;
            c38287IEw.A00 = 7379;
            c38287IEw.A03 = fbUserSession;
            c38287IEw.A08 = str;
            c38287IEw.A06 = mediaResource;
            c38287IEw.A02 = uriBNj;
            c38287IEw.A05 = messengerStoryCreationLoggerDataA02;
            c38287IEw.A07 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A00);
            C24750yX.A0G(abstractC63382trA02, 1);
            AbstractC42681u7.A02(null, null, new C22380Akg(c38287IEw, c23101Ax8, (InterfaceC09350Kg) null, 20), AbstractC42831uN.A03(abstractC63382trA02, ViewModelKt.getViewModelScope(c23101Ax8)), 3);
        }
    }

    public static void A0M(C42349K4c c42349K4c, boolean z, boolean z2) {
        KD5 kd5 = c42349K4c.A1L.A0K;
        kd5.A00 = z ? 1 : 0;
        FbUserSession fbUserSession = kd5.A03;
        if (!z) {
            KD5.A04(fbUserSession, kd5);
        } else if (z2) {
            KD5.A03(fbUserSession, kd5);
        } else {
            KD5.A02(fbUserSession, kd5);
        }
    }

    private void A0N(MusicData musicData, long j) {
        if (musicData != null) {
            A03();
            C42041JuR c42041JuR = this.A11;
            c42041JuR.A0s(musicData, j, A01(this));
            this.A0Z.get();
            if (C18N.A1V(C1DO.A0A, AbstractC93734aB.A0o(this.A06, 0), 72341328168098580L)) {
                MontageFeedbackOverlay montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageMusicSticker(new MontageStickerOverlayBounds(0.0d, 0.0d, 0.0d, 0.0d, 0.0d), CL0.A02, musicData, "", "", null, "", "", C42041JuR.A02(c42041JuR) != null ? C42041JuR.A02(c42041JuR).A00 : 0L, C42041JuR.A02(c42041JuR) != null ? C42041JuR.A02(c42041JuR).A01 : 0L));
                EnumC39884IwT enumC39884IwT = EnumC39884IwT.MUSIC;
                G64 g64 = new G64();
                g64.A03 = enumC39884IwT;
                String str = enumC39884IwT.name;
                g64.A0F = str;
                g64.A07 = montageFeedbackOverlay;
                c42041JuR.A0p(new ArtItem(g64), new CompositionInfo(C0RG.A0u, C0RG.A0N, str, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), null, true);
            }
        }
    }

    public static boolean A0O(C42349K4c c42349K4c) {
        MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
        if (montageComposerFragment.A03 != null) {
            c42349K4c.A0v.get();
            if (C18N.A1X(C1CO.A0B(c42349K4c.A06, 0), 36323023754841842L)) {
                c42349K4c.A0x.get();
                Integer num = montageComposerFragment.A03.A1O;
                if (num == null) {
                    return false;
                }
                int iIntValue = num.intValue();
                return (iIntValue & 1) == 1 && (iIntValue & 3) != 3;
            }
        }
        return false;
    }

    public static boolean A0P(C42349K4c c42349K4c) {
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0B();
        }
        c42349K4c.A1L.A0J.A0I = null;
        C273418w.A0C(((QF2) c42349K4c.A0g.get()).A00).markerEnd(5505185, (short) 4);
        C6HV c6hv = c42349K4c.A1D.A0A;
        if (C6HV.A0B.equals(c6hv) || C6HV.A0h.equals(c6hv) || C6HV.A0q.equals(c6hv) || C6HW.A07(c6hv) || C6HV.A0t.equals(c6hv) || C6HV.A17.equals(c6hv) || C6HV.A0u.equals(c6hv) || C6HV.A0S.equals(c6hv) || C6HV.A0Q.equals(c6hv) || C6HV.A0K.equals(c6hv) || C6HV.A05.equals(c6hv) || C6HV.A0x.equals(c6hv) || C6HV.A19.equals(c6hv) || C6HV.A04.equals(c6hv) || c6hv == C6HV.A0E || c6hv == C6HV.A0L || c6hv == C6HV.A0J) {
            return false;
        }
        c42349K4c.A0V();
        C42041JuR c42041JuR = c42349K4c.A11;
        JXB jxb = c42041JuR.A0X;
        if (jxb != null) {
            jxb.A01();
        }
        JXB jxb2 = c42041JuR.A0W;
        if (jxb2 != null) {
            jxb2.A01();
        }
        if (C18N.A1X(C81463qK.A00(c42041JuR.A0b), 36312054407500198L) && C6HW.A03(c42041JuR.A0e)) {
            c42041JuR.A0U = null;
        }
        C53779Qay c53779Qay = c42349K4c.A1I;
        if (c53779Qay != null) {
            ((C470925g) C273418w.A0D(c53779Qay.A03)).A00();
            C43961wV c43961wV = c53779Qay.A0F;
            if (c43961wV != null) {
                c43961wV.A03();
            }
            C52829Pu8 c52829Pu8 = c53779Qay.A09;
            if (c52829Pu8 != null) {
                c52829Pu8.A03.A03();
            }
            C52829Pu8 c52829Pu82 = c53779Qay.A09;
            if (c52829Pu82 != null) {
                c52829Pu82.A00();
            }
            c53779Qay.A0D = null;
            c53779Qay.A0B = null;
            c53779Qay.A0E = null;
            c53779Qay.A0C = null;
        }
        C6HZ c6hzA04 = c41977Jt8.A04();
        C6HZ c6hz = C6HZ.A02;
        if (c6hzA04 == c6hz) {
            AbstractC37789HxV abstractC37789HxVA00 = C41910JrZ.A00(c42349K4c);
            if (c42349K4c.A0c()) {
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                if (montageComposerFragment.A0B.A0I.contains(c6hz)) {
                    MontageComposerFragment.A0A(montageComposerFragment);
                }
            }
            AbstractC186918qp abstractC186918qp = (AbstractC186918qp) c42349K4c.A0W.get();
            boolean zA05 = C6HW.A05(c42349K4c.A1D.A0A);
            QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
            quickPerformanceLogger.markerStart(5505157);
            quickPerformanceLogger.markerTag(5505157, zA05 ? "inbox" : "composer");
            abstractC37789HxVA00.A1Y();
            A0C(c42349K4c);
            A0D(c42349K4c);
        } else if (c42349K4c.A0c() && c41977Jt8.A04() == C6HZ.A04) {
            MontageComposerFragment montageComposerFragment2 = c42349K4c.A1D;
            if (montageComposerFragment2.A0B.A0I.contains(c6hz)) {
                MontageComposerFragment.A0A(montageComposerFragment2);
            }
        }
        return true;
    }

    public static boolean A0Q(C42349K4c c42349K4c, EffectItem effectItem, C209529xi c209529xi) {
        KDA kda = c42349K4c.A1L;
        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(kda);
        if (kda.A0T.A01) {
            return false;
        }
        if (effectItem == null || c209529xi == null || !effectItem.A0m) {
            C53779Qay c53779Qay = c42349K4c.A1I;
            if (c53779Qay != null) {
                C52829Pu8 c52829Pu8 = c53779Qay.A09;
                if (c52829Pu8 != null) {
                    c52829Pu8.A01();
                }
                C53779Qay.A00(c53779Qay.A01, c53779Qay);
            }
            if ((effectItem != null && c209529xi != null) || interfaceC44619KzdA00 == null) {
                return false;
            }
            interfaceC44619KzdA00.BSR();
            return false;
        }
        C53432QHb c53432QHb = new C53432QHb(interfaceC44619KzdA00, c42349K4c);
        C53779Qay c53779Qay2 = c42349K4c.A1I;
        if (c53779Qay2 == null) {
            return true;
        }
        c53779Qay2.A0D = c209529xi;
        c53779Qay2.A0B = effectItem;
        C52829Pu8 c52829Pu82 = c53779Qay2.A09;
        if (c52829Pu82 == null) {
            return true;
        }
        C53916QiY c53916QiY = c52829Pu82.A03;
        R2F r2f = c53916QiY.A04;
        if (r2f == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C174978Eu c174978Eu = c53916QiY.A0O;
        if (c174978Eu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AHP ahp = new AHP(c209529xi, new P1u(c53432QHb, c53916QiY, 2));
        C8D2 c8d2 = r2f.A02;
        if (c8d2 == null) {
            return true;
        }
        c8d2.A0O(ahp, c174978Eu);
        return true;
    }

    public C6HZ A0R() {
        MontageComposerFragment montageComposerFragment = this.A1D;
        MontageComposerFragmentParams montageComposerFragmentParams = montageComposerFragment.A0B;
        if (montageComposerFragmentParams.A0A == C6HZ.A02 && montageComposerFragmentParams.A04 != null && !montageComposerFragment.A0C.A05.equals(AbstractC22351AkC.A00(167))) {
            ImmutableList immutableList = montageComposerFragmentParams.A0I;
            C6HZ c6hz = C6HZ.A04;
            if (immutableList.contains(c6hz) && !this.A1f) {
                return c6hz;
            }
        }
        MontageComposerFragmentParams montageComposerFragmentParams2 = montageComposerFragment.A0B;
        return montageComposerFragmentParams2.A0I.contains(montageComposerFragmentParams2.A0A) ? montageComposerFragment.A0B.A0A : C6HZ.A05;
    }

    public void A0S() {
        C41999JtV c41999JtV;
        if (this.A1L.A0P.A0D) {
            C37791HxX c37791HxX = this.A13;
            if (c37791HxX != null && (c41999JtV = c37791HxX.A03) != null) {
                FbUserSession fbUserSession = c37791HxX.A00;
                AnonymousClass066.A00(fbUserSession);
                c41999JtV.A07(fbUserSession);
            }
            this.A1B.A06(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00c5 A[EDGE_INSN: B:168:0x00c5->B:156:0x00c5 BREAK  A[LOOP:0: B:152:0x00b5->B:169:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0T() {
        boolean z;
        boolean z2;
        KDA kda = this.A1L;
        JQF jqf = kda.A0W;
        if (!jqf.A00) {
            if (!jqf.A01) {
                boolean z3 = A0O(this);
                kda.A09(z3, false);
            }
        }
        JZM jzmAl3 = kda.A0G.Al3();
        C41977Jt8 c41977Jt8 = this.A1G;
        c41977Jt8.A07(c41977Jt8.A04(), jzmAl3);
        A0I(this, jzmAl3);
        KDA kda2 = this.A1L;
        JZM jzmAl32 = kda2.A0G.Al3();
        InterfaceC44639Kzy interfaceC44639KzyA03 = this.A1G.A03();
        if (interfaceC44639KzyA03 != null) {
            C6HZ c6hz = C6HZ.A02;
            C6HZ c6hzAdx = interfaceC44639KzyA03.Adx();
            if (c6hz == c6hzAdx || C6HZ.A06 == c6hzAdx) {
                z = false;
            } else {
                z = true;
                if (C6HZ.A03 == c6hzAdx) {
                }
            }
        }
        boolean zBRE = kda2.A0Q.BRE();
        EnumC39851Ivw enumC39851Ivw = jzmAl32.A01;
        EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0I;
        boolean zA0I = AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{enumC39851Ivw2, EnumC39851Ivw.A0B});
        boolean z4 = jzmAl32.A04;
        if (z && !zBRE && zA0I && !this.A1g && !z4) {
            kda.BSP();
        }
        boolean zA00 = KDC.A00(this);
        ConstraintLayout constraintLayout = this.A05;
        if (zA00) {
            constraintLayout.setVisibility(0);
            this.A02.setVisibility(0);
            this.A04.setBackgroundColor(-16777216);
        } else {
            constraintLayout.setVisibility(8);
            this.A04.setBackgroundColor(0);
        }
        c41977Jt8.A09.setImportantForAccessibility(AbstractC36437HSs.A05((this.A1L.A0Q.A0L.getVisibility() != 0 ? 0 : 1) ^ 1));
        if (jzmAl3.A01 == enumC39851Ivw2) {
            C42041JuR c42041JuR = this.A11;
            if (c42041JuR.A0y()) {
                C4GG it = c42041JuR.A0V().iterator();
                while (it.hasNext()) {
                    if (((MontageFeedbackOverlay) it.next()).A0D != null) {
                        break;
                    }
                }
                if (c42041JuR.A0n.A03(InteractiveAddYoursStickerLayer.class).isEmpty() || !c42041JuR.A0n.A03(InteractiveMentionStickerLayer.class).isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                    if (!c42041JuR.A0n.A03(MediaOverlayLayer.class).isEmpty()) {
                    }
                }
            } else if (c42041JuR.A0n.A03(InteractiveAddYoursStickerLayer.class).isEmpty()) {
                z2 = true;
            }
            G9a g9a = (G9a) this.A0m.get();
            IFA ifa = g9a.A00;
            boolean z5 = ifa.A02;
            boolean z6 = ifa.A03;
            boolean z7 = ifa.A04;
            String str = ifa.A00;
            C24750yX.A0G(str, 3);
            g9a.A00 = new IFA(str, z5, z6, z7, z2);
            A0X();
        }
    }

    public void A0U() {
        this.A11.A0h();
        this.A1L.A0P.A01();
        C42041JuR c42041JuR = this.A11;
        if (C42041JuR.A02(c42041JuR) != null) {
            long jA01 = A01(this);
            MusicStickerPickerUiState musicStickerPickerUiStateA02 = C42041JuR.A02(c42041JuR);
            if (musicStickerPickerUiStateA02 != null) {
                long j = musicStickerPickerUiStateA02.A01;
                long j2 = j + jA01;
                MusicData musicData = musicStickerPickerUiStateA02.A04;
                long j3 = musicData.A00;
                long j4 = j2 > j3 ? j3 - jA01 : j;
                JYV jyv = c42041JuR.A0T;
                if (jyv != null) {
                    jyv.A02(c42041JuR.A0T(), j4, jA01);
                }
                CL0 cl0 = musicStickerPickerUiStateA02.A03;
                MontageStickerOverlayBounds montageStickerOverlayBounds = musicStickerPickerUiStateA02.A02;
                boolean z = musicStickerPickerUiStateA02.A05;
                C24750yX.A0G(cl0, 0);
                c42041JuR.A0f.A01.A00.D60(new MusicStickerPickerUiState(montageStickerOverlayBounds, cl0, musicData, j4, jA01, z));
            }
            c42041JuR.A0f();
            c42041JuR.A0g();
        }
    }

    public void A0V() {
        KDA kda = this.A1L;
        KD1 kd1 = kda.A0F;
        C2D2 c2d2 = kd1.A03;
        if (c2d2 != null) {
            c2d2.close();
        }
        kd1.A03 = null;
        C42041JuR c42041JuR = this.A11;
        c42041JuR.A0n.A04();
        C39192IiH c39192IiH = c42041JuR.A0m;
        if (c39192IiH != null) {
            c39192IiH.A0U();
        }
        C39191IiG c39191IiG = c42041JuR.A0l;
        if (c39191IiG != null) {
            c39191IiG.A0U();
        }
        C41801Jno c41801Jno = c42041JuR.A0R;
        if (c41801Jno != null) {
            c41801Jno.A06(c42041JuR.A0G);
        }
        C41630Jkl c41630Jkl = c42041JuR.A0P;
        if (c41630Jkl != null) {
            C41630Jkl.A00(c41630Jkl);
            C38288IEy c38288IEy = c41630Jkl.A04;
            MessengerIgluFilter messengerIgluFilter = MessengerIgluFilter.A0A;
            c38288IEy.A01 = messengerIgluFilter;
            MessengerIgluFilter messengerIgluFilterA00 = messengerIgluFilter.A00();
            C24750yX.A0G(messengerIgluFilterA00, 0);
            c38288IEy.A02 = messengerIgluFilterA00;
            c38288IEy.A03 = messengerIgluFilter;
            c38288IEy.A00 = 0.0f;
        }
        c42041JuR.A0d();
        c42041JuR.A0h();
        this.A1Z.A03();
        CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
        if (circularArtPickerView != null) {
            View view = circularArtPickerView.A02;
            if (view != null) {
                view.setSelected(false);
            }
            circularArtPickerView.A02 = null;
        }
        A0M(this, KDC.A00(this), true);
        A0M(this, KDC.A00(this), false);
        kda.A0Q.A0C();
        kda.A0B.A0F = false;
        A08(this);
        C41977Jt8 c41977Jt8 = this.A1G;
        c41977Jt8.A05();
        this.A1O.A01(false);
        J7F j7f = this.A15;
        if (j7f != null) {
            j7f.A00();
        }
        if (this.A1G.A04() == C6HZ.A02) {
            KD5 kd5 = kda.A0K;
            if (kd5.A0E != null) {
                kd5.A01 = SystemClock.elapsedRealtime();
            }
            A0a(EnumC39741IuA.A02);
            kda.A03();
        } else {
            kda.BSP();
        }
        if (A0c()) {
            InterfaceC12750aj interfaceC12750aj = this.A1e;
            EnumC39923Ix6 enumC39923Ix6 = ((C40265J7g) interfaceC12750aj.get()).A03;
            if (enumC39923Ix6 == null) {
                enumC39923Ix6 = ((C40265J7g) interfaceC12750aj.get()).A04;
            }
            c41977Jt8.A06(enumC39923Ix6);
        }
    }

    public void A0W() {
        AbstractC272018e.A05(147912);
        MontageComposerFragment montageComposerFragment = this.A1D;
        C6HV c6hv = montageComposerFragment.A0A;
        C24750yX.A0G(c6hv, 1);
        C42041JuR c42041JuR = this.A11;
        c42041JuR.getClass();
        C40646JMo c40646JMo = new C40646JMo(c42041JuR);
        C0X0 childFragmentManager = montageComposerFragment.getChildFragmentManager();
        C24750yX.A0G(childFragmentManager, 0);
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable(AbstractC22351AkC.A00(345), c6hv);
        PhotoPickerBottomSheetFragment photoPickerBottomSheetFragment = new PhotoPickerBottomSheetFragment();
        photoPickerBottomSheetFragment.setArguments(bundleA0G);
        photoPickerBottomSheetFragment.A01 = c40646JMo;
        photoPickerBottomSheetFragment.A0x(childFragmentManager, "PhotoPickerBottomSheetFragment");
    }

    public void A0X() {
        IZ6 iz6;
        C42016Jtr c42016Jtr = this.A18;
        C6HZ c6hzA04 = c42016Jtr.A0C.A04();
        IZU izu = (IZU) c42016Jtr.A0H.get(c6hzA04);
        if (izu == null || !izu.A0R(c6hzA04, c42016Jtr.A0A.A1L.A0G.Al3()) || (iz6 = izu.A0A) == null) {
            return;
        }
        iz6.A0S();
    }

    public void A0Y(EnumC39923Ix6 enumC39923Ix6) {
        if (A0c()) {
            this.A1G.A06(enumC39923Ix6);
            this.A11.A0n(enumC39923Ix6);
        }
        C41977Jt8 c41977Jt8 = this.A1G;
        if (c41977Jt8 != null && c41977Jt8.A04() == C6HZ.A02 && AbstractC36435HSq.A0v(this.A0Z).A07()) {
            C41910JrZ.A00(this).A1Z(enumC39923Ix6);
        }
    }

    public void A0Z(C40821JTx c40821JTx, MediaResource mediaResource, int i) {
        Uri uri = mediaResource.A0E;
        Integer num = mediaResource.A0h;
        if (uri != null) {
            int iA03 = C18P.A03(num);
            C42041JuR c42041JuR = this.A11;
            C40823JTz c40823JTz = new C40823JTz(EnumC39770Iud.CENTER, FKQ.CENTER, FKR.CENTER, 1.0f, 1.0f, 0.0f, 0.0f);
            ImageLayer imageLayer = new ImageLayer(null, c40823JTz, c40823JTz, uri.toString(), null, iA03, 1.0f, false, false, true);
            imageLayer.A0J = true;
            c42041JuR.A0n.A05(imageLayer);
        }
        if (mediaResource.A18) {
            this.A1O.A01(true);
        }
        if (mediaResource.A02 != -1 || mediaResource.A01 != -2) {
            ((JYD) this.A0u.get()).A00(this.A06, new KC9(this, mediaResource), mediaResource);
        }
        KDA kda = this.A1L;
        FbUserSession fbUserSession = this.A06;
        boolean zA08 = C6HV.A00.A08(this.A1D.A0A);
        Message message = this.A1D.A0B.A04;
        C24750yX.A0G(fbUserSession, 0);
        kda.A0J.A02(fbUserSession, c40821JTx, message, mediaResource, i, zA08);
    }

    public void A0a(EnumC39741IuA enumC39741IuA) {
        MontageComposerFragment montageComposerFragment;
        FragmentActivity activity;
        C41624Jkf c41624Jkf = this.A1E;
        FbUserSession fbUserSession = this.A06;
        if (!c41624Jkf.A06) {
            ((C1SJ) c41624Jkf.A00.get()).A0A(null, null, fbUserSession, AnonymousClass001.A0Z(enumC39741IuA, "reveal_state_", AnonymousClass001.A0k()), "montage_composer", C41624Jkf.A00(c41624Jkf));
            ((C35221fa) c41624Jkf.A01.get()).A0A(C41624Jkf.A00(c41624Jkf));
        }
        if (this.A1G.A04() != C6HZ.A02 || !this.A1f) {
            ViewGroup viewGroup = this.A03;
            if (viewGroup.getWidth() == 0 && viewGroup.getHeight() == 0) {
                ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                C42016Jtr c42016Jtr = this.A18;
                ViewTreeObserverOnGlobalLayoutListenerC42261K0s viewTreeObserverOnGlobalLayoutListenerC42261K0s = new ViewTreeObserverOnGlobalLayoutListenerC42261K0s();
                viewTreeObserverOnGlobalLayoutListenerC42261K0s.A01 = AbstractC93734aB.A1C(viewGroup);
                viewTreeObserverOnGlobalLayoutListenerC42261K0s.A00 = AbstractC93734aB.A1C(c42016Jtr);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC42261K0s);
            } else {
                this.A18.A07();
            }
        }
        C0M4 c0m4 = this.A0b;
        JWB jwb = (JWB) c0m4.get();
        if (jwb.A01.length() <= 0) {
            jwb.A01 = C18P.A0i();
        }
        MontageComposerFragment montageComposerFragment2 = this.A1D;
        if (C6HW.A03(montageComposerFragment2.A0A)) {
            this.A0V.get();
            String str = ((JWB) c0m4.get()).A01;
            C6HV c6hv = montageComposerFragment2.A0A;
            C24750yX.A0H(fbUserSession, 0, c6hv);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1488));
            if (c62112rgA0A.isSampled()) {
                C37705HvI c37705HvI = new C37705HvI();
                c37705HvI.A03(AbstractC93724aA.A00(1575), true);
                C37706HvJ c37706HvJ = new C37706HvJ();
                c37706HvJ.A07(ECE.A00(27), str);
                c37706HvJ.A05(ECE.A00(648), Integer.valueOf(GR0.A00(c6hv)));
                c62112rgA0A.A7h(c37705HvI, "media");
                c62112rgA0A.A7h(c37706HvJ, "story");
                c62112rgA0A.Beo();
            }
        }
        JWB jwb2 = (JWB) c0m4.get();
        J29 j29 = new J29();
        j29.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jwb2.A00 = j29;
        c0m4.get();
        GSn gSn = this.A1U;
        int i = this.A1L.A0Q.A00;
        C6HV c6hv2 = montageComposerFragment2.A0A;
        this.A0S.get();
        ImmutableList immutableList = C2A7.A06;
        UserKey userKey = (UserKey) ECF.A1B();
        String str2 = ((JWB) c0m4.get()).A01;
        Message message = montageComposerFragment2.A0B.A04;
        C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(381));
        GSn.A04(message, c6hv2, gSn, userKey, str2, i);
        MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = GSn.A00(gSn);
        if (c62112rgA0A2.isSampled() && (c6hv2 == null || (!C6HV.A00.A09(c6hv2) && c6hv2 != C6HV.A0H))) {
            GSn.A03(c62112rgA0A2, gSn, montagePostReliabilityLoggingA00);
            A05(c62112rgA0A2, montagePostReliabilityLoggingA00);
            c62112rgA0A2.A0D("is_homebase");
            c62112rgA0A2.A0D(ECE.A00(562));
            c62112rgA0A2.Beo();
            GSn.A05(gSn, C0RG.A00);
        }
        boolean z = enumC39741IuA == EnumC39741IuA.A02;
        MontageComposerFragment montageComposerFragment3 = this.A1D;
        if (montageComposerFragment3 != null && montageComposerFragment3.mDialog == null && montageComposerFragment3.A1N() && (activity = (montageComposerFragment = this.A1D).getActivity()) != null && activity.getWindow() != null) {
            montageComposerFragment.getActivity().getWindow().setSoftInputMode(z ? 32 : 16);
        }
        C41977Jt8 c41977Jt8 = this.A1G;
        C6HZ c6hzA04 = c41977Jt8.A04();
        JZM jzmAl3 = this.A1L.A0G.Al3();
        C37443Hqk c37443Hqk = c41977Jt8.A06;
        if (c37443Hqk != null) {
            C4GG it = c37443Hqk.A00.A05().iterator();
            while (it.hasNext()) {
                ((InterfaceC44639Kzy) it.next()).Bwv(enumC39741IuA);
            }
        }
        Iterator it2 = c41977Jt8.A0A.iterator();
        while (it2.hasNext()) {
            AbstractC36435HSq.A0u(it2).A0J(c6hzA04, jzmAl3, enumC39741IuA);
        }
    }

    public void A0b(boolean z) {
        C6HZ c6hzA0R = A0R();
        if (c6hzA0R.equals(C6HZ.A05)) {
            return;
        }
        this.A1G.A08(c6hzA0R, z);
    }

    public boolean A0c() {
        return AbstractC36435HSq.A0v(this.A0Z).A06();
    }
}

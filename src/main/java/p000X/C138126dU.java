package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.photos.view.VideoMessageItem;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.attachment.video.VideoMessageContainer$VideoState;
import com.facebook.messaging.threadview.messagelist.item.video.duration.ThreadViewVideoDurationInfoButton;
import com.facebook.messaging.threadview.messagelist.item.video.topgradient.ThreadViewVideoTopGradientTint;
import com.facebook.messaging.threadview.messagelist.item.video.uploadprogress.ThreadViewVideoUploadProgressText;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.threadview.ThreadViewVideoStateButton;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.video.plugins.subtitle.SubtitlePlugin;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.6dU */
/* loaded from: classes4.dex */
public final class C138126dU extends C39187IiC implements CallerContextable {
    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView";
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public ColorDrawable A06;
    public Handler A07;
    public LayoutInflater A08;
    public View A09;
    public View A0A;
    public InputMethodManager A0B;
    public ImageView A0C;
    public ImageView A0D;
    public SeekBar A0E;
    public TextView A0F;
    public TextView A0G;
    public C0X0 A0H;
    public FbUserSession A0I;
    public C4EB A0J;
    public C49Y A0K;
    public C84553wO A0L;
    public C186188pa A0M;
    public C186188pa A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public VideoAttachmentData A0S;
    public C118295hQ A0T;
    public C138196db A0U;
    public C138226de A0V;
    public C123085qr A0W;
    public XMACacheData A0X;
    public C131646Hq A0Y;
    public Message A0Z;
    public C6XU A0a;
    public AnonymousClass947 A0b;
    public C138606eO A0c;
    public C138246dg A0d;
    public C138216dd A0e;
    public C138236df A0f;
    public C8W1 A0g;
    public ThreadViewVideoDurationInfoButton A0h;
    public C138576eJ A0i;
    public C138506e9 A0j;
    public C138566eH A0k;
    public ThreadViewVideoUploadProgressText A0l;
    public C138586eL A0m;
    public C138176dZ A0n;
    public ThreadViewVideoAttachmentRichPlayer A0o;
    public InterfaceC164857ms A0p;
    public C138256dh A0q;
    public C138596eN A0r;
    public C181488gO A0s;
    public C138266di A0t;
    public C51p A0u;
    public C113475Ty A0v;
    public C113465Tw A0w;
    public C138186da A0x;
    public ThreadViewVideoStateButton A0y;
    public C133746Pz A0z;
    public VideoPlayerParams A10;
    public RichVideoPlayer A11;
    public ViewOnClickListenerC34501GaZ A12;
    public C39187IiC A13;
    public C138206dc A14;
    public C137946dB A15;
    public Runnable A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;
    public boolean A1D;
    public ImageView A1E;
    public ImageView A1F;
    public ImageView A1G;
    public C8W1 A1H;
    public FbTextView A1I;
    public boolean A1J;
    public final View.OnClickListener A1K;
    public final View.OnClickListener A1L;
    public final View.OnClickListener A1M;
    public final L0J A1N;
    public final C273418w A1O;
    public final C273418w A1P;
    public final C273418w A1Q;
    public final C273418w A1R;
    public final C273418w A1S;
    public final C273418w A1T;
    public final C273418w A1U;
    public final C273418w A1V;
    public final C273418w A1W;
    public final C273418w A1X;
    public final C273418w A1Y;
    public final C273418w A1Z;
    public final C273418w A1a;
    public final C83383tz A1b;
    public final AnonymousClass947 A1c;
    public final C138136dV A1d;
    public final View.OnClickListener A1e;
    public final L77 A1f;
    public static final CallerContext A1h = CallerContext.A0B("com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer");
    public static final CallerContext A1g = CallerContext.A08(C138126dU.class, "video_cover");
    public static final C273418w A1i = C273518x.A00(16494);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0349 A[Catch: all -> 0x0405, TRY_ENTER, TryCatch #1 {all -> 0x0405, blocks: (B:81:0x00df, B:83:0x0235, B:148:0x0404, B:84:0x023d, B:86:0x0283, B:87:0x0288, B:89:0x028c, B:90:0x0294, B:92:0x029e, B:94:0x02a7, B:96:0x0317, B:98:0x031d, B:100:0x0321, B:101:0x0324, B:103:0x0328, B:104:0x0330, B:106:0x0334, B:107:0x0342, B:110:0x0349, B:112:0x0351, B:113:0x0354, B:115:0x035a, B:116:0x035c, B:118:0x0362, B:119:0x0364, B:121:0x036a, B:122:0x036c, B:124:0x0372, B:125:0x0374, B:127:0x037a, B:129:0x0388, B:131:0x0396, B:135:0x03a3, B:137:0x03cb, B:138:0x03d0, B:140:0x03d4, B:141:0x03d9, B:144:0x03f8, B:147:0x0401, B:91:0x0299), top: B:154:0x00df, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03f8 A[Catch: all -> 0x0405, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0405, blocks: (B:81:0x00df, B:83:0x0235, B:148:0x0404, B:84:0x023d, B:86:0x0283, B:87:0x0288, B:89:0x028c, B:90:0x0294, B:92:0x029e, B:94:0x02a7, B:96:0x0317, B:98:0x031d, B:100:0x0321, B:101:0x0324, B:103:0x0328, B:104:0x0330, B:106:0x0334, B:107:0x0342, B:110:0x0349, B:112:0x0351, B:113:0x0354, B:115:0x035a, B:116:0x035c, B:118:0x0362, B:119:0x0364, B:121:0x036a, B:122:0x036c, B:124:0x0372, B:125:0x0374, B:127:0x037a, B:129:0x0388, B:131:0x0396, B:135:0x03a3, B:137:0x03cb, B:138:0x03d0, B:140:0x03d4, B:141:0x03d9, B:144:0x03f8, B:147:0x0401, B:91:0x0299), top: B:154:0x00df, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C138126dU(FbUserSession fbUserSession, Context context) {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer;
        C138606eO c138606eO;
        super(context);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A1O = C273518x.A00(67673);
        this.A1P = C273518x.A00(32879);
        this.A1W = C273518x.A00(16759);
        this.A1a = C273518x.A00(101334);
        this.A1Z = C273518x.A00(66680);
        this.A1V = C273518x.A00(68841);
        this.A1Y = C273518x.A00(16758);
        this.A1b = (C83383tz) AbstractC272018e.A05(100073);
        this.A1U = C273518x.A00(66230);
        this.A1X = C273518x.A00(98435);
        this.A1f = (L77) C272118f.A01(65777);
        this.A1S = C273518x.A00(67028);
        this.A1T = C273518x.A00(67425);
        this.A1Q = C273318u.A00(68575);
        this.A1R = C273518x.A00(68126);
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A05 = -1L;
        this.A1d = new C138136dV(this);
        this.A1N = new L0J() { // from class: X.6dW
            public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$zeroPlayVideoListener$1";

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) {
                Message message;
                String str;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A0Z != null) {
                    ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = c138126dU.A0o;
                    if (threadViewVideoAttachmentRichPlayer2 == null) {
                        C24750yX.A0O("threadViewRichPlayer");
                        throw C0RU.createAndThrow();
                    }
                    threadViewVideoAttachmentRichPlayer2.A05.ChJ(EnumC105054wK.A2g);
                    C138246dg c138246dg = c138126dU.A0d;
                    if (c138246dg == null || (message = c138126dU.A0Z) == null || (str = message.A1q) == null) {
                        return;
                    }
                    c138246dg.A00 = str;
                    c138246dg.A01.remove(str);
                }
            }
        };
        this.A1K = new ViewOnClickListenerC34479Ga9(this, 10);
        this.A1L = new ViewOnClickListenerC34479Ga9(this, 11);
        this.A1e = new ViewOnClickListenerC34479Ga9(this, 9);
        this.A1c = new AnonymousClass947() { // from class: X.6dX
            @Override // p000X.AnonymousClass947, p000X.AbstractViewOnTouchListenerC187858sh
            public void A00(View view, MotionEvent motionEvent) {
                InterfaceC164857ms interfaceC164857ms;
                VideoAttachmentData videoAttachmentData;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (!c138126dU.A1A && (interfaceC164857ms = c138126dU.A0p) != null && (videoAttachmentData = c138126dU.A0S) != null) {
                    interfaceC164857ms.CDT(motionEvent, view, videoAttachmentData);
                }
                super.A00(view, motionEvent);
            }

            @Override // p000X.AnonymousClass947
            public void A01(MotionEvent motionEvent) {
                AnonymousClass947 anonymousClass947;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A1A || (anonymousClass947 = c138126dU.A0b) == null) {
                    return;
                }
                anonymousClass947.A01(motionEvent);
            }

            @Override // p000X.AnonymousClass947
            public void A02(MotionEvent motionEvent) {
                AnonymousClass947 anonymousClass947;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A1A || (anonymousClass947 = c138126dU.A0b) == null) {
                    return;
                }
                anonymousClass947.A02(motionEvent);
            }

            @Override // p000X.AnonymousClass947
            public void A03(View view) {
                AnonymousClass947 anonymousClass947;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A1A || (anonymousClass947 = c138126dU.A0b) == null) {
                    return;
                }
                anonymousClass947.A03(view);
            }

            @Override // p000X.AnonymousClass947
            public void A04(View view) {
                AnonymousClass947 anonymousClass947;
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A1A || (anonymousClass947 = c138126dU.A0b) == null) {
                    return;
                }
                anonymousClass947.A04(view);
            }

            @Override // p000X.AnonymousClass947
            public void A05(View view, MotionEvent motionEvent) {
                C138126dU c138126dU = this.A00;
                CallerContext callerContext = C138126dU.A1h;
                if (c138126dU.A1A || view == null) {
                    return;
                }
                c138126dU.A1L.onClick(view);
            }

            @Override // p000X.AnonymousClass947
            public boolean A06() {
                return true;
            }
        };
        this.A1M = new ViewOnClickListenerC34479Ga9(this, 12);
        C02M.A05("ThreadViewVideoAttachmentView.init", 1284835857);
        try {
            this.A0I = fbUserSession;
            this.A0O = C273518x.A00(131160);
            this.A0n = (C138176dZ) AbstractC272018e.A05(101127);
            this.A0K = (C49Y) C28231Dh.A01(context, 65619);
            this.A07 = (Handler) AbstractC272018e.A05(16396);
            this.A0B = (InputMethodManager) C28231Dh.A01(context, 131209);
            this.A08 = (LayoutInflater) C28231Dh.A01(context, 131212);
            this.A0W = (C123085qr) AbstractC272018e.A07(context, 99702);
            this.A0Y = (C131646Hq) AbstractC272018e.A05(66050);
            this.A0w = (C113465Tw) AbstractC272018e.A05(49282);
            this.A0T = (C118295hQ) AbstractC272018e.A07(context, 114961);
            this.A0N = (C186188pa) AbstractC272018e.A05(224);
            this.A0x = (C138186da) AbstractC272018e.A05(49450);
            this.A0M = (C186188pa) AbstractC272018e.A05(66360);
            this.A0U = (C138196db) AbstractC272018e.A05(67404);
            this.A14 = (C138206dc) AbstractC272018e.A05(67610);
            this.A0P = C273318u.A00(67899);
            this.A0e = (C138216dd) AbstractC272018e.A07(context, 100949);
            this.A0R = C273518x.A00(16710);
            this.A0u = (C51p) AbstractC272018e.A05(49243);
            this.A0V = (C138226de) AbstractC272018e.A07(context, 66504);
            this.A15 = (C137946dB) C1C7.A02(null, fbUserSession, 49369);
            this.A0L = (C84553wO) C28231Dh.A01(context, 67679);
            this.A0f = (C138236df) C1C7.A02(null, fbUserSession, 67155);
            this.A0d = (C138246dg) C28231Dh.A01(context, 49495);
            this.A0q = (C138256dh) C1C7.A02(null, fbUserSession, 101128);
            this.A0t = (C138266di) C1C7.A02(null, fbUserSession, 68341);
            this.A0a = (C6XU) C1C7.A02(null, fbUserSession, 68134);
            this.A0z = (C133746Pz) C28231Dh.A01(context, 49494);
            this.A0Q = C273518x.A00(16691);
            C30201ECu c30201ECu = new C30201ECu(this, 17);
            C30201ECu c30201ECu2 = new C30201ECu(this, 15);
            C30201ECu c30201ECu3 = new C30201ECu(this, 16);
            C30201ECu c30201ECu4 = new C30201ECu(this, 14);
            C49Y c49y = this.A0K;
            if (c49y == null) {
                C24750yX.A0O("localFbBroadcastManager");
            } else {
                C1Dq c1Dq = new C1Dq((C4DX) c49y);
                c1Dq.A05(c30201ECu, "com.facebook.orca.ACTION_MESSAGE_TYPE_UPDATED");
                c1Dq.A05(c30201ECu2, "com.facebook.orca.media.upload.PROCESS_MEDIA_TOTAL_PROGRESS");
                c1Dq.A05(c30201ECu3, "com.facebook.orca.media.upload.MEDIA_UPLOAD_STATUS_CHANGED");
                c1Dq.A05(c30201ECu4, "com.facebook.orca.media.xma.XMA_DASH_MANIFEST_UPDATE");
                C28301Dr c28301DrA02 = c1Dq.A02();
                this.A0J = c28301DrA02;
                c28301DrA02.Cm1();
                A0T(C01932._name_removed__res_0x7f1e0593);
                this.A11 = (RichVideoPlayer) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0e1f);
                this.A0A = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1840);
                RichVideoPlayer richVideoPlayer = this.A11;
                if (richVideoPlayer != null) {
                    richVideoPlayer.setOnTouchListener(this.A1c);
                }
                C186188pa c186188pa = this.A0N;
                if (c186188pa == null) {
                    C24750yX.A0O("threadViewVideoAttachmentRichPlayerProvider");
                } else {
                    RichVideoPlayer richVideoPlayer2 = this.A11;
                    AbstractC272018e.A0F(c186188pa);
                    try {
                        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = new ThreadViewVideoAttachmentRichPlayer(context, fbUserSession, richVideoPlayer2);
                        AbstractC272018e.A0D();
                        this.A0o = threadViewVideoAttachmentRichPlayer2;
                        RichVideoPlayer richVideoPlayer3 = this.A11;
                        if (richVideoPlayer3 != null) {
                            final Context context2 = richVideoPlayer3.getContext();
                            C24750yX.A0C(context2);
                            richVideoPlayer3.A0R(new VideoPlugin(context2));
                            richVideoPlayer3.A0R(new C138286dl(context2));
                            richVideoPlayer3.A0R(new CoverImagePlugin(context2, A1h));
                            richVideoPlayer3.A0R(new SubtitlePlugin(context2));
                            richVideoPlayer3.A0R(new LoadingSpinnerPlugin(context2) { // from class: X.6e4
                                public C1A9 A00;
                                public final boolean A01;

                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    boolean zA1V;
                                    C24750yX.A0G(context2, 1);
                                    C42411tf c42411tf = (C42411tf) LoadingSpinnerPlugin.A08.A00.get();
                                    if (c42411tf.A06) {
                                        zA1V = c42411tf.A05;
                                    } else {
                                        zA1V = C18N.A1V(C1DO.A09, c42411tf.A08, 72343136349005399L);
                                        c42411tf.A05 = zA1V;
                                        c42411tf.A06 = true;
                                    }
                                    super(context2, zA1V ? C01932._name_removed__res_0x7f1e0122 : C01932._name_removed__res_0x7f1e039d);
                                    C1A9 c1a9 = (C1A9) C272118f.A01(66220);
                                    this.A00 = c1a9;
                                    this.A01 = c1a9.A06(13, false);
                                }

                                @Override // p000X.AbstractC36482HUz
                                public void A0J() {
                                    if (this.A01) {
                                        ((LoadingSpinnerPlugin) this).A04.setVisibility(4);
                                    }
                                }

                                @Override // com.facebook.video.plugins.LoadingSpinnerPlugin, p000X.AbstractC36482HUz
                                public void A0N() {
                                    ((LoadingSpinnerPlugin) this).A04.setVisibility(4);
                                }

                                @Override // com.facebook.video.plugins.LoadingSpinnerPlugin, p000X.AbstractC36482HUz
                                public void A0d(C6J9 c6j9, boolean z) {
                                    ((LoadingSpinnerPlugin) this).A04.setVisibility(4);
                                }

                                @Override // com.facebook.video.plugins.LoadingSpinnerPlugin
                                public /* bridge */ /* synthetic */ C131896Is A0i() {
                                    return new C131896Is() { // from class: X.6e6
                                        {
                                            super(this.A00);
                                        }

                                        @Override // p000X.C131896Is
                                        /* renamed from: A07 */
                                        public void A06(C6IN c6in) {
                                            super.A06(c6in);
                                        }
                                    };
                                }
                            });
                            C138506e9 c138506e9 = new C138506e9(context2);
                            this.A0j = c138506e9;
                            richVideoPlayer3.A0R(c138506e9);
                            C138566eH c138566eH = new C138566eH(context2);
                            this.A0k = c138566eH;
                            richVideoPlayer3.A0R(c138566eH);
                            C138576eJ c138576eJ = new C138576eJ(context2);
                            this.A0i = c138576eJ;
                            richVideoPlayer3.A0R(c138576eJ);
                            C138586eL c138586eL = new C138586eL(context2);
                            this.A0m = c138586eL;
                            richVideoPlayer3.A0R(c138586eL);
                            C138596eN c138596eN = new C138596eN(context2);
                            this.A0r = c138596eN;
                            richVideoPlayer3.A0R(c138596eN);
                            this.A0c = new C138606eO(context2);
                            if (!A0P(this) && !A0O(this) && (c138606eO = this.A0c) != null) {
                                richVideoPlayer3.A0R(c138606eO);
                            }
                            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer3 = this.A0o;
                            if (threadViewVideoAttachmentRichPlayer3 == null) {
                                C24750yX.A0O("threadViewRichPlayer");
                            } else {
                                if (threadViewVideoAttachmentRichPlayer3.A06) {
                                    RichVideoPlayer richVideoPlayer4 = threadViewVideoAttachmentRichPlayer3.A05;
                                    richVideoPlayer4.A0R(new C39158Ihb(AbstractC93734aB.A0B(richVideoPlayer4)));
                                }
                                threadViewVideoAttachmentRichPlayer = this.A0o;
                                if (threadViewVideoAttachmentRichPlayer == null) {
                                    C24750yX.A0O("threadViewRichPlayer");
                                } else {
                                    ImageView imageViewA0F = threadViewVideoAttachmentRichPlayer.A05.A0F();
                                    if (imageViewA0F == null) {
                                        C24750yX.A0F(imageViewA0F);
                                    }
                                    this.A0D = imageViewA0F;
                                    C138506e9 c138506e92 = this.A0j;
                                    this.A0y = c138506e92 != null ? c138506e92.A03 : null;
                                    C138576eJ c138576eJ2 = this.A0i;
                                    this.A0h = c138576eJ2 != null ? c138576eJ2.A00 : null;
                                    C138586eL c138586eL2 = this.A0m;
                                    this.A0l = c138586eL2 != null ? c138586eL2.A00 : null;
                                    C138596eN c138596eN2 = this.A0r;
                                    this.A0G = c138596eN2 != null ? c138596eN2.A01 : null;
                                    ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer4 = this.A0o;
                                    if (threadViewVideoAttachmentRichPlayer4 != null) {
                                        C138136dV c138136dV = this.A1d;
                                        C24750yX.A0G(c138136dV, 0);
                                        threadViewVideoAttachmentRichPlayer4.A04.A00 = c138136dV;
                                        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer5 = this.A0o;
                                        if (threadViewVideoAttachmentRichPlayer5 != null) {
                                            View.OnClickListener onClickListener = this.A1L;
                                            C24750yX.A0G(onClickListener, 0);
                                            threadViewVideoAttachmentRichPlayer5.A05.setOnClickListener(onClickListener);
                                            C113465Tw c113465Tw = this.A0w;
                                            if (c113465Tw != null) {
                                                C113475Ty c113475Ty = new C113475Ty(c113465Tw);
                                                c113475Ty.A09(C865641e.A03(230.2d, 25.0d));
                                                c113475Ty.A0A(new HU3() { // from class: X.6Hz
                                                    @Override // p000X.HU3, p000X.InterfaceC164477mF
                                                    public void CVW(C113475Ty c113475Ty2) {
                                                        C24750yX.A0G(c113475Ty2, 0);
                                                        double d = c113475Ty2.A09.A00;
                                                        if (d == 0.0d) {
                                                            C138126dU.A08(this.A00);
                                                            return;
                                                        }
                                                        if (d == 1.0d) {
                                                            C138126dU c138126dU = this.A00;
                                                            CallerContext callerContext = C138126dU.A1h;
                                                            c138126dU.A1B = true;
                                                            Handler handler = c138126dU.A07;
                                                            if (handler != null) {
                                                                Runnable runnable = c138126dU.A16;
                                                                if (runnable == null) {
                                                                    C24750yX.A0O("updateVideoProgressRunnable");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                handler.post(runnable);
                                                            }
                                                        }
                                                    }

                                                    /* JADX WARN: Removed duplicated region for block: B:34:0x0107  */
                                                    @Override // p000X.HU3, p000X.InterfaceC164477mF
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public void CVa(C113475Ty c113475Ty2) {
                                                        int i;
                                                        C39187IiC c39187IiC;
                                                        float f;
                                                        float f2;
                                                        int i2;
                                                        int iRound;
                                                        C24750yX.A0G(c113475Ty2, 0);
                                                        C138126dU c138126dU = this.A00;
                                                        CallerContext callerContext = C138126dU.A1h;
                                                        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer6 = c138126dU.A0o;
                                                        if (threadViewVideoAttachmentRichPlayer6 == null) {
                                                            C24750yX.A0O("threadViewRichPlayer");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        RichVideoPlayer richVideoPlayer5 = threadViewVideoAttachmentRichPlayer6.A05;
                                                        if (c138126dU.A00 == -1.0f || c138126dU.A01 == -1.0f) {
                                                            richVideoPlayer5.getLocationInWindow(new int[2]);
                                                            c138126dU.A00 = r1[0];
                                                            c138126dU.A01 = r1[1];
                                                        }
                                                        float f3 = (float) c113475Ty2.A09.A00;
                                                        if (f3 != 0.0f) {
                                                            C138126dU.A03(c138126dU);
                                                            if (c138126dU.A02 == 0 || (i = c138126dU.A03) == 0 || (c39187IiC = c138126dU.A13) == null) {
                                                                return;
                                                            }
                                                            int height = (i * c39187IiC.getHeight()) / c138126dU.A02;
                                                            C24750yX.A0F(c138126dU.A13);
                                                            float width = (r0.getWidth() - height) / 2.0f;
                                                            int i3 = c138126dU.A02;
                                                            C39187IiC c39187IiC2 = c138126dU.A13;
                                                            C24750yX.A0F(c39187IiC2);
                                                            int width2 = (i3 * c39187IiC2.getWidth()) / c138126dU.A03;
                                                            C24750yX.A0F(c138126dU.A13);
                                                            float height2 = ((r0.getHeight() - width2) / 2.0f) + c138126dU.A04;
                                                            int i4 = c138126dU.A03;
                                                            int i5 = c138126dU.A02;
                                                            float f4 = i5 / i4;
                                                            C39187IiC c39187IiC3 = c138126dU.A13;
                                                            C24750yX.A0F(c39187IiC3);
                                                            if (c39187IiC3.getWidth() != 0) {
                                                                C39187IiC c39187IiC4 = c138126dU.A13;
                                                                C24750yX.A0F(c39187IiC4);
                                                                float height3 = c39187IiC4.getHeight();
                                                                C24750yX.A0F(c138126dU.A13);
                                                                if (f4 > height3 / r0.getWidth()) {
                                                                    C24750yX.A0F(c138126dU.A13);
                                                                    iRound = Math.round((r0.getHeight() - i5) * f3) + i5;
                                                                    i2 = (i4 * iRound) / i5;
                                                                    float f5 = c138126dU.A00;
                                                                    f = ((width - f5) * f3) + f5;
                                                                    float f6 = c138126dU.A01;
                                                                    f2 = ((c138126dU.A04 - f6) * f3) + f6;
                                                                } else {
                                                                    C24750yX.A0F(c138126dU.A13);
                                                                    int iRound2 = Math.round((r0.getWidth() - i4) * f3) + i4;
                                                                    int i6 = (i5 * iRound2) / i4;
                                                                    float f7 = c138126dU.A00;
                                                                    f = ((0.0f - f7) * f3) + f7;
                                                                    float f8 = c138126dU.A01;
                                                                    f2 = ((height2 - f8) * f3) + f8;
                                                                    i2 = iRound2;
                                                                    iRound = i6;
                                                                }
                                                            }
                                                            AbstractC36478HUu.A00(richVideoPlayer5, i2, iRound);
                                                            richVideoPlayer5.setX(f);
                                                            richVideoPlayer5.setY(f2 - c138126dU.A04);
                                                            if (c138126dU.A06 != null) {
                                                                float fA00 = AbstractC18590mV.A00(f3, 0.0f, 1.0f);
                                                                ImageView imageView = c138126dU.A0C;
                                                                if (imageView != null) {
                                                                    imageView.setAlpha(fA00);
                                                                }
                                                                TextView textView = c138126dU.A0F;
                                                                if (textView != null) {
                                                                    textView.setAlpha(fA00);
                                                                }
                                                                ColorDrawable colorDrawable = c138126dU.A06;
                                                                C24750yX.A0F(colorDrawable);
                                                                colorDrawable.mutate().setAlpha((int) (255.0f * fA00));
                                                            }
                                                        }
                                                    }
                                                });
                                                this.A0v = c113475Ty;
                                                this.A16 = new Runnable() { // from class: X.6eQ
                                                    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$init$2";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C138126dU c138126dU = this.A00;
                                                        CallerContext callerContext = C138126dU.A1h;
                                                        if (c138126dU.A1B) {
                                                            C138126dU.A0H(c138126dU);
                                                            C138126dU.A0F(c138126dU);
                                                            Handler handler = c138126dU.A07;
                                                            if (handler != null) {
                                                                Runnable runnable = c138126dU.A16;
                                                                if (runnable == null) {
                                                                    C24750yX.A0O("updateVideoProgressRunnable");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                handler.postDelayed(runnable, 42L);
                                                            }
                                                        }
                                                    }
                                                };
                                                ImageView imageView = this.A0D;
                                                if (imageView != null) {
                                                    imageView.setOnTouchListener(this.A1c);
                                                }
                                                ThreadViewVideoStateButton threadViewVideoStateButton = this.A0y;
                                                if (threadViewVideoStateButton != null) {
                                                    threadViewVideoStateButton.setOnClickListener(this.A1M);
                                                }
                                                this.A1O.A00.get();
                                                setTag(R.id._name_removed__res_0x7f0b0104, CallerContext.A0A(getClass(), "video_cover", "video_cover"));
                                                C02M.A00(-993048618);
                                                return;
                                            }
                                            C24750yX.A0O("springSystem");
                                        }
                                    }
                                }
                            }
                        } else {
                            threadViewVideoAttachmentRichPlayer = this.A0o;
                            if (threadViewVideoAttachmentRichPlayer == null) {
                            }
                        }
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            C02M.A00(303262654);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final VideoAttachmentData A00(Message message) {
        AnimatedMediaPreprocessData animatedMediaPreprocessData;
        String strA02;
        if (message != null) {
            ImmutableList immutableList = message.A18;
            if (!immutableList.isEmpty() && (animatedMediaPreprocessData = ((MediaResource) immutableList.get(0)).A0N) != null && AbstractC36434HSp.A00(18).equals(animatedMediaPreprocessData.A04) && (strA02 = AbstractC93734aB.A0r(immutableList, 0).A02()) != null && strA02.length() != 0) {
                C5QF c5qf = new C5QF(message);
                c5qf.A0H(ImmutableList.m410of());
                message = AbstractC93734aB.A0g(c5qf);
            }
        }
        C83343tv c83343tv = (C83343tv) this.A1P.A00.get();
        if (this.A0I != null) {
            return c83343tv.A0C(message);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public static final Integer A01(C138126dU c138126dU) {
        Message message;
        if (c138126dU.A1A) {
            return C0RG.A15;
        }
        if (c138126dU.A1D) {
            return C0RG.A0Y;
        }
        C8W1 c8w1 = c138126dU.A0g;
        if (c8w1 == C8W1.HIDDEN) {
            return C0RG.A1G;
        }
        if (c8w1 == C8W1.PREVIEW) {
            return C0RG.A1O;
        }
        Integer num = C0RG.A0N;
        if (c138126dU.A0S == null || (message = c138126dU.A0Z) == null) {
            return C0RG.A0u;
        }
        if (C2A7.A0n(message)) {
            C131646Hq c131646Hq = c138126dU.A0Y;
            if (c131646Hq != null) {
                ThreadKey threadKey = message.A0V;
                FbUserSession fbUserSession = c138126dU.A0I;
                if (fbUserSession != null) {
                    EnumC30327EIj enumC30327EIj = c131646Hq.A00(fbUserSession, threadKey).BMB(c138126dU.A0Z).A00;
                    AbstractC152457Bd abstractC152457Bd = AbstractC152457Bd.$redex_init_class;
                    switch (enumC30327EIj.ordinal()) {
                        case 0:
                        case 4:
                            break;
                        case 1:
                        case 2:
                        case 3:
                        default:
                            if (!A0S(c138126dU)) {
                                return C0RG.A00;
                            }
                            break;
                    }
                }
            }
            return C0RG.A01;
        }
        if (message.A04() == C2A9.A0A) {
            return C0RG.A0C;
        }
        C273418w c273418w = A1i;
        C273418w.A0C(c273418w).markerStart(238950334);
        C273418w.A0C(c273418w).markerAnnotate(238950334, "media_type", "video");
        C2A6 c2a6 = (C2A6) c138126dU.A1Y.A00.get();
        c138126dU.A1W.A00.get();
        Message message2 = c138126dU.A0Z;
        if (message2 == null) {
            C24750yX.A0F(message2);
        }
        FbUserSession fbUserSession2 = c138126dU.A0I;
        if (fbUserSession2 != null) {
            boolean zA0B = C2A7.A0B(fbUserSession2, message2);
            Integer num2 = C0RG.A0C;
            if (!zA0B && c2a6.A03(num2)) {
                return C0RG.A0j;
            }
            C273418w.A0C(c273418w).markerPoint(238950334, "didnt_pass_eligibility_check");
            C273418w.A0C(c273418w).markerEnd(238950334, (short) 2);
            return num;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    private final void A02() {
        if (this.A1F == null || this.A1I == null) {
            return;
        }
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
        String str = "threadViewRichPlayer";
        if (threadViewVideoAttachmentRichPlayer != null) {
            RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
            if (richVideoPlayer.B5z() == null) {
                return;
            }
            ImageView imageView = this.A1F;
            C24750yX.A0F(imageView);
            if (imageView.hasOnClickListeners() || this.A0H == null || this.A10 == null) {
                return;
            }
            FbUserSession fbUserSession = this.A0I;
            str = "fbUserSession";
            if (fbUserSession != null) {
                Context context = getContext();
                ImageView imageView2 = this.A1F;
                C24750yX.A0F(imageView2);
                C24750yX.A0G(imageView2, 3);
                C155837Qv c155837Qv = new C155837Qv();
                c155837Qv.A02 = fbUserSession;
                c155837Qv.A01 = imageView2;
                c155837Qv.A00 = C18N.A08(AbstractC93744aC.A0L(AbstractC93734aB.A0b()), 36593061232444600L);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0C(context);
                L6Q l6qB5z = richVideoPlayer.B5z();
                C24750yX.A0F(l6qB5z);
                FbTextView fbTextView = this.A1I;
                C24750yX.A0F(fbTextView);
                VideoPlayerParams videoPlayerParams = this.A10;
                C24750yX.A0F(videoPlayerParams);
                C6IC c6ic = richVideoPlayer.A0B;
                C24750yX.A0F(c6ic);
                C24750yX.A0G(l6qB5z, 3);
                C18P.A1K(fbTextView, videoPlayerParams);
                C24750yX.A0G(c6ic, 7);
                C7ZB c7zb = new C7ZB();
                c7zb.A01 = fbUserSession;
                c7zb.A00 = context;
                c7zb.A08 = l6qB5z;
                c7zb.A02 = fbTextView;
                c7zb.A04 = videoPlayerParams;
                c7zb.A07 = c155837Qv;
                c7zb.A06 = c6ic;
                c7zb.A0A = "";
                c7zb.A05 = (C115545c3) C272118f.A01(66680);
                c7zb.A03 = (JFW) AbstractC272018e.A05(148472);
                c7zb.A09 = (C40885JWo) C272118f.A01(99111);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                L6Q l6qB5z2 = richVideoPlayer.B5z();
                FbTextView fbTextView2 = this.A1I;
                C24750yX.A0F(fbTextView2);
                C0X0 c0x0 = this.A0H;
                C24750yX.A0F(c0x0);
                C18O.A1M(fbTextView2, 3, c0x0);
                ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ = new ViewOnClickListenerC34501GaZ();
                viewOnClickListenerC34501GaZ.A01 = fbUserSession;
                viewOnClickListenerC34501GaZ.A04 = l6qB5z2;
                viewOnClickListenerC34501GaZ.A02 = fbTextView2;
                viewOnClickListenerC34501GaZ.A00 = c0x0;
                viewOnClickListenerC34501GaZ.A03 = c7zb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A12 = viewOnClickListenerC34501GaZ;
                ImageView imageView3 = this.A1F;
                C24750yX.A0F(imageView3);
                imageView3.setOnClickListener(this.A12);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C138126dU c138126dU) {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer;
        String str;
        SeekBar seekBar;
        View viewFindViewById;
        ImageView imageView;
        VideoAttachmentData videoAttachmentData;
        SeekBar seekBar2;
        int i;
        C181488gO c181488gO;
        C0M4 c0m4;
        C0M4 c0m42;
        if (c138126dU.A13 == null) {
            Context context = c138126dU.getContext();
            C39187IiC c39187IiC = new C39187IiC(context);
            c138126dU.A13 = c39187IiC;
            c39187IiC.setTag(R.id._name_removed__res_0x7f0b08b9, AnonymousClass001.A0K());
            c138126dU.A06 = new ColorDrawable(context.getColor(C01872._name_removed__res_0x7f180337));
            C39187IiC c39187IiC2 = c138126dU.A13;
            C24750yX.A0F(c39187IiC2);
            c39187IiC2.setBackground(c138126dU.A06);
            LayoutInflater layoutInflater = c138126dU.A08;
            if (layoutInflater != null) {
                layoutInflater.inflate(C01932._name_removed__res_0x7f1e0594, c138126dU.A13);
            }
            C39187IiC c39187IiC3 = c138126dU.A13;
            C24750yX.A0F(c39187IiC3);
            ImageView imageView2 = (ImageView) c39187IiC3.findViewById(R.id._name_removed__res_0x7f0b0deb);
            c138126dU.A1E = imageView2;
            if (imageView2 != null) {
                imageView2.setOnClickListener(c138126dU.A1L);
            }
            C39187IiC c39187IiC4 = c138126dU.A13;
            C24750yX.A0F(c39187IiC4);
            ImageView imageView3 = (ImageView) c39187IiC4.findViewById(R.id._name_removed__res_0x7f0b0ded);
            c138126dU.A1G = imageView3;
            if (imageView3 == null || (c0m42 = c138126dU.A0R) == null) {
                C39187IiC c39187IiC5 = c138126dU.A13;
                C24750yX.A0F(c39187IiC5);
                View viewFindViewById2 = c39187IiC5.findViewById(R.id._name_removed__res_0x7f0b0def);
                C24750yX.A0K(viewFindViewById2, "null cannot be cast to non-null type android.widget.SeekBar");
                c138126dU.A0E = (SeekBar) viewFindViewById2;
                C39187IiC c39187IiC6 = c138126dU.A13;
                C24750yX.A0F(c39187IiC6);
                View viewFindViewById3 = c39187IiC6.findViewById(R.id._name_removed__res_0x7f0b0a74);
                C24750yX.A0K(viewFindViewById3, AbstractC165597oP.A00(26));
                c138126dU.A1I = (FbTextView) viewFindViewById3;
                C39187IiC c39187IiC7 = c138126dU.A13;
                C24750yX.A0F(c39187IiC7);
                c138126dU.A1F = (ImageView) c39187IiC7.findViewById(R.id._name_removed__res_0x7f0b0a73);
                c138126dU.A02();
                if (((C34581eE) C273418w.A0D(c138126dU.A1X)).A00() && (c181488gO = c138126dU.A0s) != null && c138126dU.A13 != null && c181488gO.A0a) {
                    if (c138126dU.A0I != null) {
                        if (C18N.A1X(C1CO.A08(), 36318471088256912L)) {
                            C39187IiC c39187IiC8 = c138126dU.A13;
                            C24750yX.A0F(c39187IiC8);
                            View viewFindViewById4 = c39187IiC8.findViewById(R.id._name_removed__res_0x7f0b015f);
                            C24750yX.A0C(viewFindViewById4);
                            View viewInflate = ((ViewStub) viewFindViewById4).inflate();
                            if (viewInflate != null && (c0m4 = c138126dU.A0R) != null) {
                                View viewFindViewById5 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b104d);
                                C24750yX.A0C(viewFindViewById5);
                                ((ImageView) viewFindViewById5).setImageDrawable(((C45761zk) c0m4.get()).A09(EnumC34131dQ.A7I));
                                View viewFindViewById6 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b104e);
                                C24750yX.A0C(viewFindViewById6);
                                ((TextView) viewFindViewById6).setText(c138126dU.getResources().getString(2132035256));
                                AbstractC93744aC.A18(viewInflate, c138126dU, 8);
                            }
                        }
                    }
                    str = "fbUserSession";
                }
                seekBar = c138126dU.A0E;
                if (seekBar != null) {
                    seekBar.setOnSeekBarChangeListener(new C34528Gb0(c138126dU));
                }
                C39187IiC c39187IiC9 = c138126dU.A13;
                C24750yX.A0F(c39187IiC9);
                viewFindViewById = c39187IiC9.findViewById(R.id._name_removed__res_0x7f0b0dee);
                c138126dU.A09 = viewFindViewById;
                if (viewFindViewById != null) {
                    AbstractC93744aC.A18(viewFindViewById, c138126dU, 6);
                }
                C39187IiC c39187IiC10 = c138126dU.A13;
                C24750yX.A0F(c39187IiC10);
                imageView = (ImageView) c39187IiC10.findViewById(R.id._name_removed__res_0x7f0b0df0);
                c138126dU.A0C = imageView;
                if (imageView != null) {
                    AbstractC93744aC.A18(imageView, c138126dU, 7);
                }
                videoAttachmentData = c138126dU.A0S;
                if (videoAttachmentData != null && (seekBar2 = c138126dU.A0E) != null && (i = videoAttachmentData.A04) > 0) {
                    seekBar2.setMax(i);
                }
                A0H(c138126dU);
                C39187IiC c39187IiC11 = c138126dU.A13;
                C24750yX.A0F(c39187IiC11);
                View viewFindViewById7 = c39187IiC11.findViewById(R.id._name_removed__res_0x7f0b0dec);
                C24750yX.A0K(viewFindViewById7, AbstractC36434HSp.A00(0));
                c138126dU.A0F = (TextView) viewFindViewById7;
                A0F(c138126dU);
                C39187IiC c39187IiC12 = c138126dU.A13;
                C24750yX.A0F(c39187IiC12);
                c39187IiC12.setOnClickListener(c138126dU.A1L);
                if (c138126dU.getRootView().findViewById(android.R.id.content) != null) {
                    C113475Ty c113475Ty = c138126dU.A0v;
                    if (c113475Ty != null) {
                        c113475Ty.A06(0.0d);
                        c113475Ty.A02();
                        return;
                    }
                    str = "fullScreenSpring";
                } else {
                    View viewFindViewById8 = c138126dU.getRootView().findViewById(android.R.id.content);
                    C24750yX.A0K(viewFindViewById8, AbstractC165597oP.A00(54));
                    ((ViewGroup) viewFindViewById8).addView(c138126dU.A13);
                    threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
                    if (threadViewVideoAttachmentRichPlayer == null) {
                        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
                        if (c138126dU.A13 == null || richVideoPlayer.getParent() == c138126dU.A13) {
                            return;
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(richVideoPlayer.getWidth(), richVideoPlayer.getHeight(), 17);
                        C39187IiC c39187IiC13 = c138126dU.A13;
                        C24750yX.A0F(c39187IiC13);
                        c39187IiC13.A0U(richVideoPlayer, layoutParams);
                        return;
                    }
                    str = "threadViewRichPlayer";
                }
            } else {
                imageView3.setImageDrawable(((C45761zk) c0m42.get()).A09(EnumC34131dQ.A2q));
                C272118f.A01(148084);
                if (c138126dU.A0I != null) {
                    ImageView imageView4 = c138126dU.A1G;
                    C24750yX.A0F(imageView4);
                    imageView4.setOnClickListener(c138126dU.A1e);
                    C39187IiC c39187IiC52 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC52);
                    View viewFindViewById22 = c39187IiC52.findViewById(R.id._name_removed__res_0x7f0b0def);
                    C24750yX.A0K(viewFindViewById22, "null cannot be cast to non-null type android.widget.SeekBar");
                    c138126dU.A0E = (SeekBar) viewFindViewById22;
                    C39187IiC c39187IiC62 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC62);
                    View viewFindViewById32 = c39187IiC62.findViewById(R.id._name_removed__res_0x7f0b0a74);
                    C24750yX.A0K(viewFindViewById32, AbstractC165597oP.A00(26));
                    c138126dU.A1I = (FbTextView) viewFindViewById32;
                    C39187IiC c39187IiC72 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC72);
                    c138126dU.A1F = (ImageView) c39187IiC72.findViewById(R.id._name_removed__res_0x7f0b0a73);
                    c138126dU.A02();
                    if (((C34581eE) C273418w.A0D(c138126dU.A1X)).A00()) {
                        if (c138126dU.A0I != null) {
                        }
                    }
                    seekBar = c138126dU.A0E;
                    if (seekBar != null) {
                    }
                    C39187IiC c39187IiC92 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC92);
                    viewFindViewById = c39187IiC92.findViewById(R.id._name_removed__res_0x7f0b0dee);
                    c138126dU.A09 = viewFindViewById;
                    if (viewFindViewById != null) {
                    }
                    C39187IiC c39187IiC102 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC102);
                    imageView = (ImageView) c39187IiC102.findViewById(R.id._name_removed__res_0x7f0b0df0);
                    c138126dU.A0C = imageView;
                    if (imageView != null) {
                    }
                    videoAttachmentData = c138126dU.A0S;
                    if (videoAttachmentData != null) {
                        seekBar2.setMax(i);
                    }
                    A0H(c138126dU);
                    C39187IiC c39187IiC112 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC112);
                    View viewFindViewById72 = c39187IiC112.findViewById(R.id._name_removed__res_0x7f0b0dec);
                    C24750yX.A0K(viewFindViewById72, AbstractC36434HSp.A00(0));
                    c138126dU.A0F = (TextView) viewFindViewById72;
                    A0F(c138126dU);
                    C39187IiC c39187IiC122 = c138126dU.A13;
                    C24750yX.A0F(c39187IiC122);
                    c39187IiC122.setOnClickListener(c138126dU.A1L);
                    if (c138126dU.getRootView().findViewById(android.R.id.content) != null) {
                    }
                }
                str = "fbUserSession";
            }
        } else {
            threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(C138126dU c138126dU) {
        if (c138126dU.A19) {
            A05(c138126dU);
            return;
        }
        C113475Ty c113475Ty = c138126dU.A0v;
        if (c113475Ty == null) {
            C24750yX.A0O("fullScreenSpring");
            throw C0RU.createAndThrow();
        }
        if (c113475Ty.A01 != 0.0d) {
            c138126dU.A1B = false;
            C39187IiC c39187IiC = c138126dU.A13;
            if (c39187IiC != null) {
                c39187IiC.setClickable(false);
            }
            AbstractC93754aD.A17(c138126dU.A09);
            ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ = c138126dU.A12;
            if (viewOnClickListenerC34501GaZ != null) {
                viewOnClickListenerC34501GaZ.A01();
            }
            A0L(c138126dU, false);
            c138126dU.A0Z(false);
            c113475Ty.A07(0.0d);
        }
    }

    public static final void A05(C138126dU c138126dU) throws NumberFormatException {
        C113475Ty c113475Ty = c138126dU.A0v;
        String str = "fullScreenSpring";
        if (c113475Ty != null) {
            if (c113475Ty.A01 == 1.0d) {
                c138126dU.A1B = false;
                C39187IiC c39187IiC = c138126dU.A13;
                if (c39187IiC != null) {
                    c39187IiC.setClickable(false);
                }
                AbstractC93754aD.A17(c138126dU.A09);
                ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ = c138126dU.A12;
                if (viewOnClickListenerC34501GaZ != null) {
                    viewOnClickListenerC34501GaZ.A01();
                }
                A0L(c138126dU, false);
                c138126dU.A0Z(false);
                c113475Ty.A07(0.0d);
                c113475Ty.A06(0.0d);
                c113475Ty.A02();
                A07(c138126dU);
                C39187IiC c39187IiC2 = c138126dU.A13;
                if (c39187IiC2 != null) {
                    c138126dU.post(new KSK(c39187IiC2));
                    c138126dU.A13 = null;
                }
                A08(c138126dU);
            }
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer != null) {
                threadViewVideoAttachmentRichPlayer.A05.Cgd(EnumC105054wK.A2g);
                return;
            }
            str = "threadViewRichPlayer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(C138126dU c138126dU) {
        VideoAttachmentData videoAttachmentData;
        L77 l77 = c138126dU.A1f;
        Context context = c138126dU.getContext();
        if (!l77.A09(AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            C51p c51p = c138126dU.A0u;
            if (c51p != null) {
                c51p.A00(context).AHf(new GzI(c138126dU), AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}));
                return;
            }
            return;
        }
        Message message = c138126dU.A0Z;
        if (message == null || (videoAttachmentData = c138126dU.A0S) == null) {
            return;
        }
        VideoMessageItem videoMessageItem = new VideoMessageItem(videoAttachmentData, message);
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_photo_view");
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = C6HV.A19;
        builder.A0D = C6HY.A02;
        builder.A04(AnonymousClass001.A0t());
        builder.A0A = C6HZ.A05;
        VideoAttachmentData videoAttachmentData2 = c138126dU.A0S;
        C24750yX.A0F(videoAttachmentData2);
        MediaResource mediaResource = videoAttachmentData2.A0I;
        if (mediaResource == null) {
            mediaResource = videoMessageItem.A00;
        }
        builder.A0G = mediaResource;
        builder.A0b = true;
        Message message2 = c138126dU.A0Z;
        C24750yX.A0F(message2);
        builder.A05 = message2.A0V;
        builder.A04 = c138126dU.A0Z;
        AbstractC10200Or.A09(context, MontageComposerActivity.A1A(context, builder.A00(), navigationTriggerA03));
    }

    public static final void A07(C138126dU c138126dU) {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        c138126dU.A0U(threadViewVideoAttachmentRichPlayer.A05, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    public static final void A08(C138126dU c138126dU) {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
        if (c138126dU.A13 != null) {
            float width = (r0.getWidth() - c138126dU.A03) / 2.0f;
            C24750yX.A0F(c138126dU.A13);
            richVideoPlayer.setX(width);
            richVideoPlayer.setY((r0.getHeight() - c138126dU.A02) / 2.0f);
            A07(c138126dU);
        }
        c138126dU.A00 = -1.0f;
        c138126dU.A01 = -1.0f;
        if (c138126dU.A1A) {
            A0I(c138126dU);
        }
        c138126dU.clearFocus();
        InterfaceC164857ms interfaceC164857ms = c138126dU.A0p;
        if (interfaceC164857ms != null) {
            interfaceC164857ms.C9S();
        }
    }

    public static final void A09(C138126dU c138126dU) {
        SeekBar seekBar;
        int i;
        c138126dU.A03 = c138126dU.getWidth();
        c138126dU.A02 = c138126dU.getHeight();
        View viewFindViewById = c138126dU.getRootView().findViewById(android.R.id.content);
        if (viewFindViewById != null) {
            int[] iArr = new int[2];
            viewFindViewById.getLocationOnScreen(iArr);
            c138126dU.A04 = iArr[1] + viewFindViewById.getPaddingTop();
        } else {
            c138126dU.A04 = 0;
        }
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        if (threadViewVideoAttachmentRichPlayer.A05.Bbl()) {
            A0B(c138126dU);
        } else {
            A0C(c138126dU);
        }
        c138126dU.A02();
        VideoAttachmentData videoAttachmentData = c138126dU.A0S;
        if (videoAttachmentData != null && (seekBar = c138126dU.A0E) != null && (i = videoAttachmentData.A04) > 0) {
            seekBar.setMax(i);
        }
        A0H(c138126dU);
        A0F(c138126dU);
        C39187IiC c39187IiC = c138126dU.A13;
        if (c39187IiC != null) {
            c39187IiC.setOnClickListener(c138126dU.A1L);
        }
        View view = c138126dU.A09;
        if (view != null) {
            view.setVisibility(0);
        }
        c138126dU.A0Z(true);
        c138126dU.setFocusableInTouchMode(true);
        c138126dU.requestFocus();
    }

    public static final void A0A(C138126dU c138126dU) {
        Message message;
        C84553wO c84553wO = c138126dU.A0L;
        if (c84553wO != null && c84553wO.A04) {
            c138126dU.A18 = true;
            InputMethodManager inputMethodManager = c138126dU.A0B;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(c138126dU.getWindowToken(), 0);
                return;
            }
            return;
        }
        C113475Ty c113475Ty = c138126dU.A0v;
        if (c113475Ty == null) {
            C24750yX.A0O("fullScreenSpring");
            throw C0RU.createAndThrow();
        }
        if (c113475Ty.A01 != 1.0d) {
            InterfaceC164857ms interfaceC164857ms = c138126dU.A0p;
            if (interfaceC164857ms != null && (message = c138126dU.A0Z) != null) {
                interfaceC164857ms.C9R(message);
            }
            A09(c138126dU);
            c113475Ty.A07(1.0d);
        }
    }

    public static final void A0B(C138126dU c138126dU) {
        ImageView imageView = c138126dU.A0C;
        if (imageView != null) {
            imageView.setImageResource(C01892.orca_message_item_video_player_pause_button);
            ImageView imageView2 = c138126dU.A0C;
            C24750yX.A0F(imageView2);
            imageView2.setContentDescription(c138126dU.getResources().getString(2132035208));
        }
    }

    public static final void A0C(C138126dU c138126dU) {
        ImageView imageView = c138126dU.A0C;
        if (imageView != null) {
            imageView.setImageResource(C01892.orca_message_item_video_player_play_button);
            ImageView imageView2 = c138126dU.A0C;
            C24750yX.A0F(imageView2);
            imageView2.setContentDescription(c138126dU.getResources().getString(2132035211));
        }
    }

    public static final void A0D(C138126dU c138126dU) {
        C131646Hq c131646Hq;
        Message message = c138126dU.A0Z;
        if (message == null || (c131646Hq = c138126dU.A0Y) == null || message.A18.isEmpty()) {
            return;
        }
        Message message2 = c138126dU.A0Z;
        ThreadKey threadKey = message2 != null ? message2.A0V : null;
        FbUserSession fbUserSession = c138126dU.A0I;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        HRG hrgA00 = c131646Hq.A00(fbUserSession, threadKey);
        Message message3 = c138126dU.A0Z;
        C24750yX.A0F(message3);
        double dB7l = hrgA00.B7l((MediaResource) C18N.A0p(message3.A18));
        if (dB7l >= 0.0d) {
            ThreadViewVideoStateButton threadViewVideoStateButton = c138126dU.A0y;
            if (threadViewVideoStateButton != null) {
                threadViewVideoStateButton.A05.setProgress(dB7l * 90.0d);
            }
            ThreadViewVideoUploadProgressText threadViewVideoUploadProgressText = c138126dU.A0l;
            C24750yX.A0F(threadViewVideoUploadProgressText);
            threadViewVideoUploadProgressText.A00 = dB7l;
            ThreadViewVideoUploadProgressText.A00(threadViewVideoUploadProgressText);
        }
    }

    public static final void A0E(C138126dU c138126dU) {
        String strLocaleSafe;
        A0M(c138126dU, true);
        A0I(c138126dU);
        VideoAttachmentData videoAttachmentData = c138126dU.A0S;
        if (videoAttachmentData != null) {
            ThreadViewVideoStateButton threadViewVideoStateButton = c138126dU.A0y;
            if (threadViewVideoStateButton != null) {
                threadViewVideoStateButton.A00 = videoAttachmentData.A06;
            }
            ThreadViewVideoDurationInfoButton threadViewVideoDurationInfoButton = c138126dU.A0h;
            if (threadViewVideoDurationInfoButton != null) {
                long j = videoAttachmentData.A04;
                FbTextView fbTextView = threadViewVideoDurationInfoButton.A02;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long hours = timeUnit.toHours(j) % 24;
                long minutes = timeUnit.toMinutes(j) % 60;
                long seconds = timeUnit.toSeconds(j) % 60;
                if (hours == 0) {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d:%02d", Long.valueOf(minutes), Long.valueOf(seconds));
                } else {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AbstractC165597oP.A00(239), Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds));
                }
                if (strLocaleSafe == null) {
                    C24750yX.A0F(strLocaleSafe);
                }
                fbTextView.setText(strLocaleSafe);
            }
            MediaResource mediaResource = videoAttachmentData.A0I;
            if (mediaResource != null) {
                ThreadViewVideoUploadProgressText threadViewVideoUploadProgressText = c138126dU.A0l;
                if (threadViewVideoUploadProgressText == null) {
                    C24750yX.A0F(threadViewVideoUploadProgressText);
                }
                int i = (int) mediaResource.A07;
                if (threadViewVideoUploadProgressText.A02 != C0RG.A01) {
                    threadViewVideoUploadProgressText.A01 = i;
                    ThreadViewVideoUploadProgressText.A00(threadViewVideoUploadProgressText);
                }
            }
        }
    }

    public static final void A0F(C138126dU c138126dU) {
        TextView textView = c138126dU.A0F;
        if (textView != null) {
            C36480HUx c36480HUx = (C36480HUx) C273418w.A0D(c138126dU.A1a);
            if (c138126dU.A0o == null) {
                C24750yX.A0O("threadViewRichPlayer");
                throw C0RU.createAndThrow();
            }
            textView.setText(c36480HUx.A00(r0.A05.Ahp()));
        }
    }

    public static final void A0G(C138126dU c138126dU) {
        TextView textView = c138126dU.A0F;
        if (textView == null || c138126dU.A0E == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(9));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        SeekBar seekBar = c138126dU.A0E;
        C24750yX.A0F(seekBar);
        Rect bounds = seekBar.getThumb().getBounds();
        C24750yX.A0C(bounds);
        int i = bounds.right + bounds.left;
        SeekBar seekBar2 = c138126dU.A0E;
        C24750yX.A0F(seekBar2);
        int thumbOffset = ((i + seekBar2.getThumbOffset()) + 1) >> 1;
        C24750yX.A0F(c138126dU.A0F);
        marginLayoutParams.leftMargin = (int) Math.max(0.0d, thumbOffset - (r0.getWidth() >> 1));
        TextView textView2 = c138126dU.A0F;
        C24750yX.A0F(textView2);
        textView2.setLayoutParams(marginLayoutParams);
    }

    public static final void A0H(C138126dU c138126dU) {
        VideoAttachmentData videoAttachmentData = c138126dU.A0S;
        SeekBar seekBar = c138126dU.A0E;
        if (videoAttachmentData == null) {
            if (seekBar != null) {
                seekBar.setVisibility(8);
            }
            ImageView imageView = c138126dU.A1E;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = c138126dU.A1G;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
                return;
            }
            return;
        }
        if (seekBar != null) {
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer == null) {
                C24750yX.A0O("threadViewRichPlayer");
                throw C0RU.createAndThrow();
            }
            int iAhp = threadViewVideoAttachmentRichPlayer.A05.Ahp();
            SeekBar seekBar2 = c138126dU.A0E;
            C24750yX.A0F(seekBar2);
            seekBar2.setProgress(iAhp);
            A0G(c138126dU);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0I(C138126dU c138126dU) {
        ThreadViewVideoStateButton threadViewVideoStateButton;
        C273418w c273418w;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        String str;
        int i;
        Integer numA01 = A01(c138126dU);
        c138126dU.A1V.A00.get();
        AbstractC152457Bd abstractC152457Bd = AbstractC152457Bd.$redex_init_class;
        switch (numA01.intValue()) {
            case 0:
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.A03.setImageDrawable(null);
                    threadViewVideoStateButton.A02.setContentDescription(null);
                    threadViewVideoStateButton.A06.A03();
                    AbstractC93754aD.A17(threadViewVideoStateButton.A01);
                }
                c273418w = A1i;
                quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                str = "video_is_uploading_no_placeholder";
                quickPerformanceLoggerA0C.markerPoint(238950334, str);
                C273418w.A0C(c273418w).markerEnd(238950334, (short) 2);
                A0D(c138126dU);
                if (numA01 == C0RG.A0u) {
                    ImageView imageView = c138126dU.A0D;
                    i = 8;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                } else {
                    if (numA01 != C0RG.A15 && numA01 != C0RG.A1G && numA01 != C0RG.A1O) {
                        ImageView imageView2 = c138126dU.A0D;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                        if (threadViewVideoStateButton != null) {
                            threadViewVideoStateButton.setVisibility(0);
                        }
                        TextView textView = c138126dU.A0G;
                        if (textView == null) {
                            C24750yX.A0F(textView);
                        }
                        textView.setVisibility(0);
                        A0J(c138126dU);
                        return;
                    }
                    ImageView imageView3 = c138126dU.A0D;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    i = 8;
                }
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.setVisibility(i);
                }
                TextView textView2 = c138126dU.A0G;
                C24750yX.A0F(textView2);
                textView2.setVisibility(i);
                return;
            case 1:
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.A03.setImageDrawable(null);
                    threadViewVideoStateButton.A02.setContentDescription(null);
                    threadViewVideoStateButton.A06.A03();
                    AbstractC93754aD.A17(threadViewVideoStateButton.A01);
                }
                c273418w = A1i;
                quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                str = "video_is_sending_no_placeholder";
                quickPerformanceLoggerA0C.markerPoint(238950334, str);
                C273418w.A0C(c273418w).markerEnd(238950334, (short) 2);
                A0D(c138126dU);
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView22 = c138126dU.A0G;
                C24750yX.A0F(textView22);
                textView22.setVisibility(i);
                return;
            case 2:
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.A05.setProgress(100L);
                    threadViewVideoStateButton.A03.setImageResource(C01892.orca_video_message_item_retry);
                    ThreadViewVideoStateButton.A01(threadViewVideoStateButton, 2132035237);
                }
                C273418w c273418w2 = A1i;
                C273418w.A0C(c273418w2).markerPoint(238950334, "video_failed");
                C273418w.A0C(c273418w2).markerEnd(238950334, (short) 3);
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView222 = c138126dU.A0G;
                C24750yX.A0F(textView222);
                textView222.setVisibility(i);
                return;
            case 3:
                C273418w c273418w3 = A1i;
                C273418w.A0C(c273418w3).markerPoint(238950334, "video_is_playable_no_placeholder");
                C273418w.A0C(c273418w3).markerEnd(238950334, (short) 2);
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    if (c138126dU.A0I != null) {
                        threadViewVideoStateButton.A0V();
                    }
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView2222 = c138126dU.A0G;
                C24750yX.A0F(textView2222);
                textView2222.setVisibility(i);
                return;
            case 4:
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    if (c138126dU.A0I != null) {
                        threadViewVideoStateButton.A0U();
                    }
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                C273418w c273418w4 = A1i;
                C273418w.A0C(c273418w4).markerPoint(238950334, "video_need_user_request_no_placeholder");
                C273418w.A0C(c273418w4).markerEnd(238950334, (short) 2);
                ImageView imageView4 = c138126dU.A0D;
                if (imageView4 != null) {
                    imageView4.setOnClickListener(null);
                }
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView22222 = c138126dU.A0G;
                C24750yX.A0F(textView22222);
                textView22222.setVisibility(i);
                return;
            case 5:
                C273418w c273418w5 = A1i;
                C273418w.A0C(c273418w5).markerPoint(238950334, "set_video_placeholder_visible");
                C273418w.A0C(c273418w5).markerEnd(238950334, (short) 2);
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.A05.setProgress(0L);
                    Context context = threadViewVideoStateButton.getContext();
                    AbstractC93744aC.A17(context);
                    threadViewVideoStateButton.A03.setVisibility(8);
                    threadViewVideoStateButton.A02.setVisibility(8);
                    threadViewVideoStateButton.A06.A03();
                    if (threadViewVideoStateButton.A01 == null) {
                        View view = new View(context);
                        threadViewVideoStateButton.A01 = view;
                        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        threadViewVideoStateButton.A01.setBackgroundDrawable(new C36485HVc(context, C0RG.A0C));
                        threadViewVideoStateButton.addView(threadViewVideoStateButton.A01);
                    }
                    threadViewVideoStateButton.A01.setVisibility(0);
                    threadViewVideoStateButton.A02.setContentDescription(threadViewVideoStateButton.getResources().getString(2132035211));
                }
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView222222 = c138126dU.A0G;
                C24750yX.A0F(textView222222);
                textView222222.setVisibility(i);
                return;
            default:
                C273418w c273418w6 = A1i;
                C273418w.A0C(c273418w6).markerPoint(238950334, "video_failed");
                C273418w.A0C(c273418w6).markerEnd(238950334, (short) 3);
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                    threadViewVideoStateButton.A03.setImageDrawable(null);
                    threadViewVideoStateButton.A02.setContentDescription(null);
                    threadViewVideoStateButton.A06.A03();
                    AbstractC93754aD.A17(threadViewVideoStateButton.A01);
                }
                if (numA01 == C0RG.A0u) {
                }
                if (threadViewVideoStateButton != null) {
                }
                TextView textView2222222 = c138126dU.A0G;
                C24750yX.A0F(textView2222222);
                textView2222222.setVisibility(i);
                return;
        }
    }

    public static final void A0J(C138126dU c138126dU) throws Resources.NotFoundException {
        TextView textView;
        String strA00;
        if (c138126dU.A0S != null) {
            c138126dU.A1V.A00.get();
            textView = c138126dU.A0G;
            if (textView == null) {
                C24750yX.A0F(textView);
            }
            VideoAttachmentData videoAttachmentData = c138126dU.A0S;
            if (videoAttachmentData == null) {
                C24750yX.A0F(videoAttachmentData);
            }
            strA00 = ((C36480HUx) c138126dU.A1a.A00.get()).A00(videoAttachmentData.A04);
        } else {
            textView = c138126dU.A0G;
            C24750yX.A0F(textView);
            strA00 = null;
        }
        textView.setText(strA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0K(C138126dU c138126dU) {
        String str;
        char c;
        int i;
        ListenableFuture listenableFutureSubmit;
        Drawable[] drawableArr;
        ImageView imageView;
        ThreadViewVideoStateButton threadViewVideoStateButton;
        TextView textView;
        C0M4 c0m4;
        if (c138126dU.A0S != null) {
            if (c138126dU.A0I != null) {
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310632781906900L) && (c0m4 = c138126dU.A0Q) != null && ((C40691qE) c0m4.get()).A06("semi_free_messenger_placeholder")) {
                    return;
                }
                C8W1 c8w1 = c138126dU.A0g;
                if (c8w1 == null) {
                    VideoAttachmentData videoAttachmentData = c138126dU.A0S;
                    if (videoAttachmentData == null) {
                        C24750yX.A0F(videoAttachmentData);
                    }
                    String str2 = videoAttachmentData.A0M;
                    if (str2 != null && str2.length() != 0) {
                        boolean z = c138126dU.A1A;
                        str = "threadViewRichPlayer";
                        C138176dZ c138176dZ = c138126dU.A0n;
                        if (z) {
                            if (c138176dZ != null && c138126dU.A0D != null) {
                                VideoAttachmentData videoAttachmentData2 = c138126dU.A0S;
                                if (videoAttachmentData2 == null) {
                                    C24750yX.A0F(videoAttachmentData2);
                                }
                                String str3 = videoAttachmentData2.A0M;
                                if (str3 == null) {
                                    C24750yX.A0F(str3);
                                }
                                c = 0;
                                C24750yX.A0G(str3, 0);
                                listenableFutureSubmit = c138176dZ.A00.submit(new CallableC21674AVu(str3, 16));
                                C24750yX.A0C(listenableFutureSubmit);
                                i = 1;
                                drawableArr = new Drawable[i];
                                C1E6.A0E(new EG8(drawableArr, 5), listenableFutureSubmit, c138176dZ.A01);
                                if (drawableArr[c] != null) {
                                    if (c138126dU.A0o != null) {
                                        C24750yX.A0D(InterfaceC84623wX.A01);
                                    }
                                }
                            }
                        } else if (c138176dZ != null && c138126dU.A0D != null) {
                            VideoAttachmentData videoAttachmentData3 = c138126dU.A0S;
                            if (videoAttachmentData3 == null) {
                                C24750yX.A0F(videoAttachmentData3);
                            }
                            String str4 = videoAttachmentData3.A0M;
                            if (str4 == null) {
                                C24750yX.A0F(str4);
                            }
                            c = 0;
                            C24750yX.A0G(str4, 0);
                            i = 1;
                            listenableFutureSubmit = c138176dZ.A00.submit(new CallableC21674AVu(str4, 1));
                            C24750yX.A0C(listenableFutureSubmit);
                            drawableArr = new Drawable[i];
                            C1E6.A0E(new EG8(drawableArr, 5), listenableFutureSubmit, c138176dZ.A01);
                            if (drawableArr[c] != null) {
                            }
                        }
                    } else if (c138126dU.A1D) {
                        ImageView imageView2 = c138126dU.A0D;
                        if (imageView2 != null) {
                            C1078054i c1078054i = new C1078054i(C01903.placeholder_bg);
                            C53G c53gA00 = C53T.A00(C53F.A0P);
                            c53gA00.A01(InterfaceC84623wX.A01);
                            AbstractC1286864n.A05(imageView2, new C53F(c53gA00), c1078054i, A1g);
                        }
                    }
                    imageView = c138126dU.A0D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    threadViewVideoStateButton = c138126dU.A0y;
                    if (threadViewVideoStateButton != null) {
                        threadViewVideoStateButton.setVisibility(0);
                    }
                    textView = c138126dU.A0G;
                    if (textView == null) {
                        C24750yX.A0F(textView);
                    }
                    textView.setVisibility(0);
                    return;
                }
                if (c8w1 == C8W1.PREVIEW) {
                    c138126dU.A0N(true);
                    return;
                } else if (c8w1 != C8W1.REVEALED) {
                    return;
                }
                c138126dU.A0N(false);
                imageView = c138126dU.A0D;
                if (imageView != null) {
                }
                threadViewVideoStateButton = c138126dU.A0y;
                if (threadViewVideoStateButton != null) {
                }
                textView = c138126dU.A0G;
                if (textView == null) {
                }
                textView.setVisibility(0);
                return;
            }
            str = "fbUserSession";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A0L(C138126dU c138126dU, boolean z) {
        int i;
        ImageView imageView;
        ImageView imageView2;
        SeekBar seekBar = c138126dU.A0E;
        if (z) {
            i = 0;
            if (seekBar != null) {
                seekBar.setVisibility(0);
                ImageView imageView3 = c138126dU.A1E;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                if (c138126dU.A0Z != null && AnonymousClass039.A00(c138126dU.getContext(), Activity.class) != null && c138126dU.A0e != null) {
                    Message message = c138126dU.A0Z;
                    C24750yX.A0F(message);
                    if (C138216dd.A00(c138126dU.A0S, message) && (imageView2 = c138126dU.A1G) != null) {
                        imageView2.setVisibility(0);
                    }
                }
                C0M4 c0m4 = c138126dU.A0O;
                if (c0m4 != null) {
                    c138126dU.A05 = C18P.A0D(c0m4);
                }
            }
            ImageView imageView4 = c138126dU.A0C;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            TextView textView = c138126dU.A0F;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (c138126dU.A1F == null) {
                return;
            }
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU.A0o;
            if (threadViewVideoAttachmentRichPlayer == null) {
                C24750yX.A0O("threadViewRichPlayer");
                throw C0RU.createAndThrow();
            }
            if (threadViewVideoAttachmentRichPlayer.A05.B5z() == null) {
                return;
            } else {
                imageView = c138126dU.A1F;
            }
        } else {
            i = 8;
            if (seekBar != null) {
                seekBar.setVisibility(8);
                ImageView imageView5 = c138126dU.A1E;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                ImageView imageView6 = c138126dU.A1G;
                if (imageView6 != null) {
                    imageView6.setVisibility(8);
                }
            }
            ImageView imageView7 = c138126dU.A0C;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            TextView textView2 = c138126dU.A0F;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            imageView = c138126dU.A1F;
            if (imageView == null) {
                return;
            }
        }
        C24750yX.A0F(imageView);
        imageView.setVisibility(i);
    }

    public static final void A0M(C138126dU c138126dU, boolean z) {
        A0K(c138126dU);
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        c1i7.A03("UpdateVideoPlayer");
        c1i7.A03 = "Other";
        c1i7.A02("ForUiThread");
        c1i7.A01 = new EM7(c138126dU, z);
        ((C1IT) c138126dU.A1S.A00.get()).A03(c1i7.A01(), "None");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0N(boolean z) {
        AbstractC201269gn abstractC201269gn;
        ContextChain contextChain;
        C181488gO c181488gO;
        ImageView imageView;
        ThreadSummary threadSummary;
        Long l;
        Uri uri;
        VideoAttachmentData videoAttachmentData = this.A0S;
        if (videoAttachmentData == null) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        MediaResource mediaResource = videoAttachmentData.A0I;
        if (mediaResource != null && (uri = mediaResource.A0F) != null) {
            builder.add((Object) uri);
        }
        Uri uri2 = videoAttachmentData.A0F;
        if (uri2 != null) {
            builder.add((Object) uri2);
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = immutableListBuild.iterator();
        while (it.hasNext()) {
            C2CD c2cdA00 = C2CD.A00((Uri) it.next());
            if (c2cdA00 != null) {
                arrayList.add(c2cdA00);
            }
        }
        C2CD[] c2cdArr = (C2CD[]) arrayList.toArray(new C2CD[0]);
        if (c2cdArr == null) {
            return;
        }
        if (!this.A1A) {
            if (z) {
                abstractC201269gn = this.A14;
            }
            contextChain = new ContextChain((ContextChain) null, "i", __redex_internal_original_name);
            c181488gO = this.A0s;
            if (c181488gO != null && (threadSummary = c181488gO.A05) != null && (l = threadSummary.A1Y) != null) {
                contextChain.A01("thread_id", l);
            }
            CallerContext callerContextA01 = CallerContext.A01(A1g, contextChain);
            imageView = this.A0D;
            if (imageView == null) {
                AnonymousClass541 anonymousClass541A00 = C53Y.A00(c2cdArr);
                C53G c53gA00 = C53T.A00(C53F.A0P);
                c53gA00.A04(C01872._name_removed__res_0x7f180225);
                c53gA00.A02(C01872._name_removed__res_0x7f180225);
                AbstractC1286864n.A05(imageView, new C53F(c53gA00), anonymousClass541A00, callerContextA01);
                return;
            }
            return;
        }
        abstractC201269gn = this.A0U;
        if (abstractC201269gn != null) {
            c2cdArr = abstractC201269gn.A01(new C177848Xf(null, c2cdArr)).A01;
        }
        contextChain = new ContextChain((ContextChain) null, "i", __redex_internal_original_name);
        c181488gO = this.A0s;
        if (c181488gO != null) {
            contextChain.A01("thread_id", l);
        }
        CallerContext callerContextA012 = CallerContext.A01(A1g, contextChain);
        imageView = this.A0D;
        if (imageView == null) {
        }
    }

    public static final boolean A0O(C138126dU c138126dU) {
        C181488gO c181488gO = c138126dU.A0s;
        if ((c181488gO != null ? c181488gO.A05 : null) != null) {
            ThreadSummary threadSummary = c181488gO != null ? c181488gO.A05 : null;
            C24750yX.A0F(threadSummary);
            Capabilities capabilities = threadSummary.A13;
            if (capabilities != null && capabilities.A00(136) && c138126dU.A1b.A04) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0P(C138126dU c138126dU) {
        C181488gO c181488gO = c138126dU.A0s;
        if ((c181488gO != null ? c181488gO.A05 : null) != null) {
            ThreadSummary threadSummary = c181488gO != null ? c181488gO.A05 : null;
            C24750yX.A0F(threadSummary);
            Capabilities capabilities = threadSummary.A13;
            if (capabilities != null && capabilities.A00(136) && c138126dU.A1b.A05) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0Q(C138126dU c138126dU) {
        Message message;
        C181488gO c181488gO = c138126dU.A0s;
        if (c181488gO == null || c181488gO.A04.A02(AbstractC165597oP.A00(27))) {
            return false;
        }
        C181488gO c181488gO2 = c138126dU.A0s;
        C24750yX.A0F(c181488gO2);
        return (!C2TH.A09(c181488gO2.A05) || c138126dU.A0H == null || (message = c138126dU.A0Z) == null || message.A0V == null) ? false : true;
    }

    public static final boolean A0R(C138126dU c138126dU) {
        Message message = c138126dU.A0Z;
        if (message == null) {
            return false;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        C118265hN c118265hNBG0 = interfaceC22304AjR != null ? interfaceC22304AjR.BG0() : null;
        C0X0 c0x0 = c138126dU.A0H;
        if (c0x0 == null || c118265hNBG0 == null) {
            return false;
        }
        C201109gP c201109gPA11 = ((HTL) AbstractC272018e.A05(115491)).A11(c138126dU.getContext());
        FbUserSession fbUserSession = c138126dU.A0I;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c201109gPA11.A00(c138126dU, c0x0, fbUserSession, c118265hNBG0, message, message.A0V);
        return true;
    }

    public static final boolean A0S(C138126dU c138126dU) {
        C131646Hq c131646Hq;
        Message message;
        if (c138126dU.A0S == null || (c131646Hq = c138126dU.A0Y) == null || (message = c138126dU.A0Z) == null) {
            return false;
        }
        ThreadKey threadKey = message.A0V;
        FbUserSession fbUserSession = c138126dU.A0I;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        HRG hrgA00 = c131646Hq.A00(fbUserSession, threadKey);
        VideoAttachmentData videoAttachmentData = c138126dU.A0S;
        C24750yX.A0F(videoAttachmentData);
        return hrgA00.B7l(videoAttachmentData.A0I) == 1.0d;
    }

    public final VideoMessageContainer$VideoState A0V() {
        Message message;
        String str;
        C138246dg c138246dg = this.A0d;
        boolean z = c138246dg != null && ((message = this.A0Z) == null || (str = message.A1q) == null || !c138246dg.A01.contains(str));
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        int iAhp = threadViewVideoAttachmentRichPlayer.A05.Ahp();
        VideoMessageContainer$VideoState videoMessageContainer$VideoState = new VideoMessageContainer$VideoState();
        videoMessageContainer$VideoState.A01 = z;
        videoMessageContainer$VideoState.A00 = iAhp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return videoMessageContainer$VideoState;
    }

    public final void A0W() {
        C138246dg c138246dg;
        Message message = this.A0Z;
        String str = message != null ? message.A1q : null;
        A03(this);
        if (str == null || (c138246dg = this.A0d) == null) {
            return;
        }
        Set set = c138246dg.A01;
        if (set.contains(str)) {
            return;
        }
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        threadViewVideoAttachmentRichPlayer.A05.ChJ(EnumC105054wK.A08);
        c138246dg.A00 = str;
        set.remove(str);
        A0B(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0X(Message message) {
        VideoAttachmentData videoAttachmentData;
        boolean z;
        Message message2;
        C0M4 c0m4;
        String str;
        C131646Hq c131646Hq;
        if (this.A0Z == message && this.A1D == this.A1J && this.A0g == this.A1H) {
            return;
        }
        this.A1J = this.A1D;
        this.A1H = this.A0g;
        this.A0Z = message;
        this.A0X = null;
        VideoAttachmentData videoAttachmentDataA00 = A00(message);
        MediaResource mediaResource = videoAttachmentDataA00 != null ? videoAttachmentDataA00.A0I : null;
        if (message == null || mediaResource == null || !C5VN.A03(mediaResource) || (c131646Hq = this.A0Y) == null) {
            VideoAttachmentData videoAttachmentData2 = this.A0S;
            this.A0S = videoAttachmentDataA00;
            if (videoAttachmentDataA00 != null || videoAttachmentData2 == null || (str = videoAttachmentDataA00.A0K) == null || str.length() == 0 || !str.equals(videoAttachmentData2.A0K)) {
                A0E(this);
                videoAttachmentData = this.A0S;
                if (videoAttachmentData == null || (c0m4 = this.A0P) == null || videoAttachmentData.A0G != AnonymousClass492.FACEBOOK_STORY_ATTACHMENT) {
                    boolean z2 = false;
                    if (this.A0Z != null) {
                        return;
                    }
                    C123085qr c123085qr = this.A0W;
                    if (c123085qr == null) {
                        z = this.A1D;
                        ThreadViewVideoStateButton threadViewVideoStateButton = this.A0y;
                        if (z) {
                        }
                        message2 = this.A0Z;
                        if (message2 == null) {
                        }
                        if (C2A7.A0Q(message2)) {
                        }
                        this.A1C = z2;
                        return;
                    }
                    CallerContext callerContextA06 = CallerContext.A06(C138126dU.class);
                    Integer num = C0RG.A0u;
                    Message message3 = this.A0Z;
                    C2N6.A07(callerContextA06, "callerContext");
                    C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
                    FbUserSession fbUserSession = this.A0I;
                    if (fbUserSession != null) {
                        C123085qr.A04(fbUserSession, callerContextA06, c123085qr, message3, num, false, false);
                        z = this.A1D;
                        ThreadViewVideoStateButton threadViewVideoStateButton2 = this.A0y;
                        if (z) {
                            if (threadViewVideoStateButton2 != null) {
                                threadViewVideoStateButton2.setOnClickListener(this.A1M);
                            }
                        } else if (threadViewVideoStateButton2 != null) {
                            if (this.A0I != null) {
                                threadViewVideoStateButton2.A0U();
                            }
                        }
                        message2 = this.A0Z;
                        if (message2 == null) {
                            C24750yX.A0F(message2);
                        }
                        if (C2A7.A0Q(message2)) {
                            Message message4 = this.A0Z;
                            C24750yX.A0F(message4);
                            if (!C2A7.A0R(message4)) {
                                z2 = true;
                            }
                        }
                        this.A1C = z2;
                        return;
                    }
                } else {
                    c0m4.get();
                    if (this.A0I != null) {
                    }
                }
            } else {
                VideoAttachmentData videoAttachmentData3 = this.A0S;
                C24750yX.A0F(videoAttachmentData3);
                if (videoAttachmentData3.A04 == videoAttachmentData2.A04) {
                    VideoAttachmentData videoAttachmentData4 = this.A0S;
                    C24750yX.A0F(videoAttachmentData4);
                    if (videoAttachmentData4.A00() != null) {
                        VideoAttachmentData videoAttachmentData5 = this.A0S;
                        C24750yX.A0F(videoAttachmentData5);
                        VideoDataSource videoDataSourceA00 = videoAttachmentData5.A00();
                        C24750yX.A0F(videoDataSourceA00);
                        if (!videoDataSourceA00.equals(videoAttachmentData2.A00())) {
                            A0M(this, false);
                        }
                        videoAttachmentData = this.A0S;
                        if (videoAttachmentData == null) {
                            boolean z22 = false;
                            if (this.A0Z != null) {
                            }
                        }
                    }
                }
            }
        } else {
            ThreadKey threadKey = message.A0V;
            if ((threadKey != null && (threadKey.A15() || threadKey.A1E() || threadKey.A1D())) || ((C54182bI) C273418w.A0D(this.A1T)).A00(threadKey)) {
                C18960nH.A0E(__redex_internal_original_name, "Msys media upload manage does not support resolve uploaded attachments.");
                return;
            }
            FbUserSession fbUserSession2 = this.A0I;
            if (fbUserSession2 != null) {
                Message messageCsP = c131646Hq.A00(fbUserSession2, threadKey).CsP(message);
                this.A0Z = messageCsP;
                videoAttachmentDataA00 = A00(messageCsP);
                VideoAttachmentData videoAttachmentData22 = this.A0S;
                this.A0S = videoAttachmentDataA00;
                if (videoAttachmentDataA00 != null) {
                    A0E(this);
                    videoAttachmentData = this.A0S;
                    if (videoAttachmentData == null) {
                    }
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    public final void A0Y(EnumC105054wK enumC105054wK) {
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
        if (richVideoPlayer.isPlaying()) {
            richVideoPlayer.Cgd(enumC105054wK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0126 A[PHI: r23
      0x0126: PHI (r23v2 boolean) = (r23v1 boolean), (r23v4 boolean), (r23v4 boolean) binds: [B:104:0x00b3, B:105:0x00b5, B:106:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0Z(boolean z) throws NumberFormatException {
        C6I3 c6i3;
        C6I3 c6i32;
        C6I3 c6i33;
        C6I3 c6i34;
        final boolean z2;
        final String strA00;
        String str;
        C138506e9 c138506e9 = this.A0j;
        C24750yX.A0F(c138506e9);
        c138506e9.A01 = z;
        AbstractC93754aD.A13(AbstractC93734aB.A0B(c138506e9));
        C138506e9.A00(c138506e9);
        C138596eN c138596eN = this.A0r;
        C24750yX.A0F(c138596eN);
        c138596eN.A00 = z;
        C138596eN.A00(c138596eN);
        C138606eO c138606eO = this.A0c;
        C24750yX.A0F(c138606eO);
        if (this.A0I == null) {
            str = "fbUserSession";
        } else {
            c138606eO.A01 = z;
            L6R l6r = ((AbstractC36482HUz) c138606eO).A07;
            if (l6r != null) {
                if (!z) {
                    boolean z3 = c138606eO.A00.isSelected();
                    l6r.D1c(EnumC105054wK.A1L, z3);
                }
            }
            C138606eO.A00(c138606eO);
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
            if (threadViewVideoAttachmentRichPlayer != null) {
                RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
                richVideoPlayer.A0K(z ? C6I3.A09 : C6I3.A0F);
                if (z) {
                    c6i3 = C6I3.A09;
                    c6i34 = c6i3;
                    c6i33 = C6I3.A0F;
                    c6i32 = c6i33;
                    z2 = false;
                } else {
                    c6i3 = C6I3.A0F;
                    c6i32 = c6i3;
                    c6i33 = C6I3.A09;
                    c6i34 = c6i33;
                    z2 = true;
                }
                L6Q l6qB5z = richVideoPlayer.B5z();
                if (l6qB5z != null && l6qB5z.BNR() != null) {
                    L6Q l6qB5z2 = richVideoPlayer.B5z();
                    C24750yX.A0F(l6qB5z2);
                    VideoPlayerParams videoPlayerParamsBNR = l6qB5z2.BNR();
                    final C115545c3 c115545c3 = (C115545c3) C273418w.A0D(threadViewVideoAttachmentRichPlayer.A03);
                    FbUserSession fbUserSession = threadViewVideoAttachmentRichPlayer.A00;
                    C24750yX.A0F(videoPlayerParamsBNR);
                    C77173i9 c77173i9 = videoPlayerParamsBNR.A0d;
                    final String str2 = videoPlayerParamsBNR.A0u;
                    PlayerOrigin playerOrigin = richVideoPlayer.A0l;
                    String str3 = EnumC105054wK.A2g.value;
                    int iAhp = richVideoPlayer.Ahp();
                    L6Q l6qB5z3 = richVideoPlayer.B5z();
                    C24750yX.A0F(l6qB5z3);
                    int iAva = l6qB5z3.Ava();
                    Set set = C115545c3.A1B;
                    final boolean z4 = false;
                    if (!z2) {
                        if (c6i3 != c6i32) {
                            z4 = true;
                            if (c6i3 == c6i34) {
                            }
                        }
                        if (playerOrigin != null) {
                            strA00 = C18M.A00(2231);
                            if (!videoPlayerParamsBNR.A1U) {
                            }
                            AbstractC93754aD.A0I(c115545c3.A0V).post(new Runnable() { // from class: X.3aD
                                public static final String __redex_internal_original_name = "VideoLoggingUtils$logNavigationEvent$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    if (!z4) {
                                        Boolean boolValueOf = Boolean.valueOf(z2);
                                        mapA0w.put("suppress_obc", boolValueOf);
                                        C115545c3 c115545c32 = c115545c3;
                                        Set set2 = C115545c3.A1B;
                                        ((C1SJ) C273418w.A0D(c115545c32.A0M)).A0F(strA00, mapA0w);
                                        C0M4 c0m4 = c115545c32.A0N.A00;
                                        ((C35221fa) c0m4.get()).A06("suppress_obc", boolValueOf);
                                        ((C35221fa) c0m4.get()).A05("not_activity_or_fragment");
                                        return;
                                    }
                                    String str4 = str2;
                                    mapA0w.put("content_id", str4);
                                    C115545c3 c115545c33 = c115545c3;
                                    Set set3 = C115545c3.A1B;
                                    C1SJ c1sj = (C1SJ) C273418w.A0D(c115545c33.A0M);
                                    String str5 = strA00;
                                    c1sj.A0G(str5, mapA0w, true);
                                    C0M4 c0m42 = c115545c33.A0N.A00;
                                    ((C35221fa) c0m42.get()).A06("content_id", str4);
                                    ((C35221fa) c0m42.get()).A09(str5, "not_activity_or_fragment");
                                }
                            });
                            String str4 = c6i33.value;
                            C2R7 c2r7A00 = AbstractC115555c4.A00(C0RG.A0B);
                            AbstractC93764aE.A0q(c2r7A00, "previous_player_format", str4, iAhp, iAva);
                            c2r7A00.A0E("video_play_reason", str3);
                            AbstractC50963Ohj.A02(c2r7A00, videoPlayerParamsBNR, str2);
                            C115545c3.A09(c2r7A00, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str2, null, videoPlayerParamsBNR.A1i, false);
                        }
                    } else if (c6i3 == c6i34) {
                        if (playerOrigin != null || c6i33 == c6i34) {
                            strA00 = C18M.A00(2231);
                            if (!videoPlayerParamsBNR.A1U) {
                                strA00 = C18M.A00(1354);
                            } else if (videoPlayerParamsBNR.A0o != null) {
                                strA00 = "watch_party_fullscreen_player";
                            } else if (videoPlayerParamsBNR.A1M) {
                                strA00 = C18M.A00(1477);
                            } else if (!videoPlayerParamsBNR.A1Z && videoPlayerParamsBNR.A0X == C6J4.RTC_HUDDLE) {
                                if (videoPlayerParamsBNR.A1a) {
                                    strA00 = "live_huddle_fullscreen_player";
                                } else if (videoPlayerParamsBNR.A0Y == C6J2.VOD_READY) {
                                    strA00 = "recorded_huddle_fullscreen_player";
                                }
                            }
                        } else if (c115545c3.A0o) {
                            strA00 = StringFormatUtil.formatStrLocaleSafe("Video:%s:%s", playerOrigin.A00, c6i3);
                            C24750yX.A0F(strA00);
                        } else {
                            strA00 = "video";
                        }
                        AbstractC93754aD.A0I(c115545c3.A0V).post(new Runnable() { // from class: X.3aD
                            public static final String __redex_internal_original_name = "VideoLoggingUtils$logNavigationEvent$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                if (!z4) {
                                    Boolean boolValueOf = Boolean.valueOf(z2);
                                    mapA0w.put("suppress_obc", boolValueOf);
                                    C115545c3 c115545c32 = c115545c3;
                                    Set set2 = C115545c3.A1B;
                                    ((C1SJ) C273418w.A0D(c115545c32.A0M)).A0F(strA00, mapA0w);
                                    C0M4 c0m4 = c115545c32.A0N.A00;
                                    ((C35221fa) c0m4.get()).A06("suppress_obc", boolValueOf);
                                    ((C35221fa) c0m4.get()).A05("not_activity_or_fragment");
                                    return;
                                }
                                String str42 = str2;
                                mapA0w.put("content_id", str42);
                                C115545c3 c115545c33 = c115545c3;
                                Set set3 = C115545c3.A1B;
                                C1SJ c1sj = (C1SJ) C273418w.A0D(c115545c33.A0M);
                                String str5 = strA00;
                                c1sj.A0G(str5, mapA0w, true);
                                C0M4 c0m42 = c115545c33.A0N.A00;
                                ((C35221fa) c0m42.get()).A06("content_id", str42);
                                ((C35221fa) c0m42.get()).A09(str5, "not_activity_or_fragment");
                            }
                        });
                        String str42 = c6i33.value;
                        C2R7 c2r7A002 = AbstractC115555c4.A00(C0RG.A0B);
                        AbstractC93764aE.A0q(c2r7A002, "previous_player_format", str42, iAhp, iAva);
                        c2r7A002.A0E("video_play_reason", str3);
                        AbstractC50963Ohj.A02(c2r7A002, videoPlayerParamsBNR, str2);
                        C115545c3.A09(c2r7A002, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str2, null, videoPlayerParamsBNR.A1i, false);
                    }
                }
                C138576eJ c138576eJ = this.A0i;
                C24750yX.A0F(c138576eJ);
                ThreadViewVideoDurationInfoButton threadViewVideoDurationInfoButton = c138576eJ.A00;
                if (z) {
                    threadViewVideoDurationInfoButton.setVisibility(8);
                } else {
                    C273418w.A0G(threadViewVideoDurationInfoButton.A00);
                }
                C138566eH c138566eH = this.A0k;
                C24750yX.A0F(c138566eH);
                ThreadViewVideoTopGradientTint threadViewVideoTopGradientTint = c138566eH.A00;
                if (z) {
                    threadViewVideoTopGradientTint.setVisibility(8);
                    return;
                } else {
                    C273418w.A0G(threadViewVideoTopGradientTint.A00);
                    return;
                }
            }
            str = "threadViewRichPlayer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
            C113475Ty c113475Ty = this.A0v;
            if (c113475Ty == null) {
                C24750yX.A0O("fullScreenSpring");
                throw C0RU.createAndThrow();
            }
            if (c113475Ty.A01 == 1.0d) {
                A04(this);
                return true;
            }
        }
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 82) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-679868742);
        super.onAttachedToWindow();
        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
        if (threadViewVideoAttachmentRichPlayer == null) {
            C24750yX.A0O("threadViewRichPlayer");
            throw C0RU.createAndThrow();
        }
        threadViewVideoAttachmentRichPlayer.A05.Cub(EnumC105054wK.A08, 0);
        A0K(this);
        C4EB c4eb = this.A0J;
        C24750yX.A0F(c4eb);
        c4eb.Cm1();
        C0DX.A0C(-2105558199, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws NumberFormatException {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        A05(this);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(395185706);
        super.onDetachedFromWindow();
        C39187IiC c39187IiC = this.A13;
        if (c39187IiC != null) {
            post(new KSK(c39187IiC));
            this.A13 = null;
        }
        C137946dB c137946dB = this.A15;
        if (c137946dB != null) {
            c137946dB.A03(this.A1N, "");
        }
        C4EB c4eb = this.A0J;
        C24750yX.A0F(c4eb);
        c4eb.DGl();
        Handler handler = this.A07;
        if (handler != null) {
            Runnable runnable = this.A16;
            if (runnable == null) {
                C24750yX.A0O("updateVideoProgressRunnable");
                throw C0RU.createAndThrow();
            }
            handler.removeCallbacks(runnable);
        }
        C0DX.A0C(2051925521, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006d  */
    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        C113475Ty c113475Ty;
        C84553wO c84553wO;
        VideoAttachmentData videoAttachmentData = this.A0S;
        String str = "fullScreenSpring";
        if (videoAttachmentData == null) {
            super.onMeasure(i, i2);
            c113475Ty = this.A0v;
            if (c113475Ty != null) {
                if (c113475Ty.A09.A00 != 0.0d) {
                    setMeasuredDimension(this.A03, this.A02);
                }
                if (!this.A18 || (c84553wO = this.A0L) == null || c84553wO.A04) {
                    return;
                }
                this.A18 = false;
                A0A(this);
                return;
            }
        } else {
            C113475Ty c113475Ty2 = this.A0v;
            if (c113475Ty2 != null) {
                if (c113475Ty2.A09.A00 != 1.0d) {
                    int i3 = videoAttachmentData.A0C;
                    int i4 = videoAttachmentData.A08;
                    FbUserSession fbUserSession = this.A0I;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                    } else if (i3 != 0 && i4 != 0) {
                        C178518aJ c178518aJ = (C178518aJ) C1C7.A02(null, fbUserSession, 68333);
                        int suggestedMinimumWidth = getSuggestedMinimumWidth();
                        Context context = getContext();
                        C24750yX.A0C(context);
                        Point pointA00 = c178518aJ.A00(context, i, i3, i4, suggestedMinimumWidth, false);
                        int i5 = pointA00.x;
                        int i6 = pointA00.y;
                        ImageView imageView = this.A0D;
                        if (imageView != null) {
                            AbstractC36478HUu.A00(imageView, i5, i6);
                        }
                        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
                        if (threadViewVideoAttachmentRichPlayer == null) {
                            str = "threadViewRichPlayer";
                        } else {
                            AbstractC36478HUu.A00(threadViewVideoAttachmentRichPlayer.A05, i5, i6);
                            View view = this.A0A;
                            if (view != null) {
                                AbstractC36478HUu.A00(view, i5, i6);
                            }
                            super.onMeasure(i, i2);
                            c113475Ty = this.A0v;
                            if (c113475Ty != null) {
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        String str;
        super.onStartTemporaryDetach();
        C113475Ty c113475Ty = this.A0v;
        if (c113475Ty == null) {
            str = "fullScreenSpring";
        } else {
            if (c113475Ty.A01 != 0.0d) {
                return;
            }
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
            if (threadViewVideoAttachmentRichPlayer != null) {
                threadViewVideoAttachmentRichPlayer.A05.Cgd(EnumC105054wK.A08);
                return;
            }
            str = "threadViewRichPlayer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (i == 4 || i == 8) {
            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = this.A0o;
            if (threadViewVideoAttachmentRichPlayer == null) {
                C24750yX.A0O("threadViewRichPlayer");
                throw C0RU.createAndThrow();
            }
            threadViewVideoAttachmentRichPlayer.A05.Cgd(EnumC105054wK.A08);
        }
    }
}

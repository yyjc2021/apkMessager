package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.plugins.mediaediting.plugins.defaultlayers.preprocessor.HTMomentsMediaEditingDefaultLayersPreprocessorImplementation;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.media.editing.trimmer.MultimediaVideoScrubberView;
import com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.doodle.TextColorLayout;
import com.facebook.messaging.montage.composer.guidelines.GuidelinesOverlayView;
import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.PlaceholderItem;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.ColorAdjustmentControlsLayout;
import com.facebook.messaging.photos.editing.ColorAdjustmentSliderView;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.InteractiveAddYoursStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMentionStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMusicStickerLayer;
import com.facebook.messaging.photos.editing.InteractivePollStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.messaging.photos.editing.LocationSmartStickerLayer;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.facebook.messaging.photos.editing.MontageStickerLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.resources.p103ui.FbSwitch;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.widget.text.BetterEditTextView;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuR */
/* loaded from: classes8.dex */
public final class C42041JuR {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public Context A0A;
    public Resources A0B;
    public Uri A0C;
    public View A0D;
    public ViewGroup A0E;
    public ViewGroup A0F;
    public FbUserSession A0G;
    public C84553wO A0H;
    public HTL A0I;
    public HTL A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public HighlightsMomentData A0O;
    public C41630Jkl A0P;
    public J24 A0Q;
    public C41801Jno A0R;
    public JVU A0S;
    public JYV A0T;
    public C41707JmA A0U;
    public CircularArtPickerView A0V;
    public JXB A0W;
    public JXB A0X;
    public C41094Jc3 A0Y;
    public JE3 A0Z;
    public CanvasEditorView A0a;
    public C81463qK A0b;
    public GuidelinesOverlayView A0c;
    public MentionSuggestionView A0d;
    public C6HV A0e;
    public C23101Ax8 A0f;
    public C1079354x A0g;
    public MontageBackgroundColor A0h;
    public C41718JmO A0i;
    public GQP A0j;
    public C41879Jqz A0k;
    public C39191IiG A0l;
    public C39192IiH A0m;
    public C40994JaO A0n;
    public C42348K4b A0o;
    public TextStylesLayout A0p;
    public InterfaceC44303KuO A0q;
    public TextLayer A0r;
    public EnumC39851Ivw A0s;
    public EnumC39851Ivw A0t;
    public EFY A0u;
    public C43961wV A0v;
    public C43961wV A0w;
    public C43961wV A0x;
    public C43961wV A0y;
    public C43961wV A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public EnumC39923Ix6 A13;

    public static int A00(C42041JuR c42041JuR) {
        return c42041JuR.A0n.A06.size();
    }

    private C37229Hkt A01() {
        C39192IiH c39192IiH = this.A0m;
        if (c39192IiH == null || !c39192IiH.A0W()) {
            return null;
        }
        return this.A0m.A01;
    }

    public static MusicStickerPickerUiState A02(C42041JuR c42041JuR) {
        return (MusicStickerPickerUiState) c42041JuR.A0f.A01.A01.getValue();
    }

    public static J6J A03(View view, C42041JuR c42041JuR) {
        J6J j6j = new J6J();
        j6j.A06 = false;
        j6j.A04 = null;
        Preconditions.checkNotNull(view);
        j6j.A03 = view;
        j6j.A02 = 0;
        j6j.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        j6j.A05 = c42041JuR.A0h;
        return j6j;
    }

    public static TextLayer A04(C42041JuR c42041JuR) {
        if (C0DB.A01(c42041JuR.A0n.A01) || !(c42041JuR.A0n.A00() instanceof TextLayer)) {
            return null;
        }
        return (TextLayer) c42041JuR.A0n.A00();
    }

    public static AbstractC42001JtZ A05(C42041JuR c42041JuR) {
        InterfaceC44619Kzd interfaceC44619KzdA0V;
        if (A06(c42041JuR) == C0RG.A0C) {
            InterfaceC44616Kza interfaceC44616KzaA0W = c42041JuR.A0a.A0W();
            if (interfaceC44616KzaA0W != null) {
                return interfaceC44616KzaA0W.Avn();
            }
            return null;
        }
        if (A06(c42041JuR) != C0RG.A01 || (interfaceC44619KzdA0V = c42041JuR.A0a.A0V()) == null) {
            return null;
        }
        return interfaceC44619KzdA0V.Avn();
    }

    public static Integer A06(C42041JuR c42041JuR) {
        JVU jvu = c42041JuR.A0S;
        if (jvu == null) {
            return null;
        }
        C42349K4c c42349K4c = jvu.A00;
        CallerContext callerContext = C42349K4c.A1j;
        return c42349K4c.A1L.A0Q.A0S;
    }

    public static Long A07(C42041JuR c42041JuR) {
        if (c42041JuR.A0T() == null) {
            return null;
        }
        return Long.valueOf(c42041JuR.A0T().A01);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A08(int i, int i2) {
        boolean z;
        JUT jut;
        boolean z2;
        Long lA0g;
        Long lA0g2;
        C41801Jno c41801Jno = this.A0R;
        if (c41801Jno != null && c41801Jno.A02.equals(this.A0C)) {
            this.A0R.A08.A04 = this.A12;
            return;
        }
        if (A14()) {
            return;
        }
        JTN jtn = new JTN();
        if (i == -1) {
            z = i2 != -1;
        }
        C40756JRb c40756JRb = new C40756JRb(z, i2, i);
        jtn.A04 = this.A12;
        jtn.A00 = this.A05;
        jtn.A01 = this.A06;
        jtn.A02 = c40756JRb;
        jtn.A03 = c40756JRb.A02;
        HTL htl = this.A0I;
        CanvasEditorView canvasEditorView = this.A0a;
        Uri uri = this.A0C;
        EFY efy = this.A0u;
        C43961wV c43961wV = this.A0z;
        FbUserSession fbUserSession = this.A0G;
        C6HV c6hv = this.A0e;
        AbstractC272018e.A0F(htl);
        try {
            C41801Jno c41801Jno2 = new C41801Jno();
            c41801Jno2.A06 = C271818c.A00(131131);
            c41801Jno2.A07 = C271918d.A00(83179);
            c41801Jno2.A00 = 0;
            c41801Jno2.A03 = fbUserSession;
            c41801Jno2.A05 = AbstractC36435HSq.A0s(540);
            c41801Jno2.A04 = AbstractC36435HSq.A0s(539);
            c41801Jno2.A0H = (ExecutorService) C272118f.A01(16422);
            Preconditions.checkNotNull(canvasEditorView);
            c41801Jno2.A0C = canvasEditorView;
            c41801Jno2.A0G = c43961wV;
            c41801Jno2.A02 = uri;
            c41801Jno2.A0F = efy;
            c41801Jno2.A08 = jtn;
            c41801Jno2.A01 = canvasEditorView.getContext();
            c41801Jno2.A0D = c6hv;
            J6R j6r = c41801Jno2.A0B;
            if (j6r != null) {
                jut = new JUT();
                jut.A05 = null;
                jut.A04 = null;
                jut.A09 = false;
                jut.A08 = false;
                jut.A06 = false;
                jut.A07 = false;
                jut.A02 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                jut.A00 = -1;
                jut.A01 = -1;
                jut.A03 = 0;
                jut.A05 = j6r.A05;
                jut.A04 = j6r.A04;
                jut.A09 = j6r.A09;
                jut.A08 = j6r.A08;
                jut.A06 = j6r.A06;
                jut.A07 = j6r.A07;
                jut.A02 = j6r.A02;
                jut.A00 = j6r.A00;
                jut.A01 = j6r.A01;
                jut.A03 = j6r.A03;
                Preconditions.checkNotNull(canvasEditorView.A0W());
                jut.A03 = canvasEditorView.A0W().Ahp();
            } else if (C6HW.A03(c6hv)) {
                c41801Jno2.A07.get();
                boolean z3 = C18N.A1X(C1CO.A05(c41801Jno2.A03), 72341328168360727L);
                jut = new JUT();
                jut.A09 = true;
                jut.A07 = !z3;
                JTN jtn2 = c41801Jno2.A08;
                jut.A00 = jtn2.A00;
                jut.A01 = jtn2.A01;
                jut.A03 = C41801Jno.A00(c41801Jno2).Ahp();
            }
            J6R j6r2 = new J6R();
            j6r2.A05 = jut.A05;
            j6r2.A04 = jut.A04;
            j6r2.A09 = jut.A09;
            j6r2.A08 = jut.A08;
            j6r2.A06 = jut.A06;
            j6r2.A07 = jut.A07;
            j6r2.A02 = jut.A02;
            j6r2.A00 = jut.A00;
            j6r2.A01 = jut.A01;
            j6r2.A03 = jut.A03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c41801Jno2.A0B = j6r2;
            MultimediaVideoScrubberView multimediaVideoScrubberView = (MultimediaVideoScrubberView) c41801Jno2.A0G.A01();
            HTL htl2 = c41801Jno2.A05;
            Context context = c41801Jno2.A01;
            Uri uri2 = c41801Jno2.A02;
            Op0 op0 = Op0.A03;
            C40756JRb c40756JRb2 = c41801Jno2.A08.A02;
            J6R j6r3 = c41801Jno2.A0B;
            Preconditions.checkNotNull(j6r3);
            InterfaceC44616Kza interfaceC44616KzaA00 = C41801Jno.A00(c41801Jno2);
            File fileA03 = c41801Jno2.A03(fbUserSession);
            AbstractC272018e.A0F(htl2);
            try {
                C41919Jrk c41919Jrk = new C41919Jrk();
                c41919Jrk.A0D = C271918d.A00(83179);
                c41919Jrk.A0C = fbUserSession;
                HTL htlA0s = AbstractC36435HSq.A0s(543);
                HTL htlA0H = AbstractC22355AkG.A0H(542);
                c41919Jrk.A07 = context;
                c41919Jrk.A0F = c41801Jno2;
                c41919Jrk.A0R = j6r3.A06;
                c41919Jrk.A04 = j6r3.A00;
                c41919Jrk.A05 = j6r3.A01;
                c41919Jrk.A0S = j6r3.A07;
                c41919Jrk.A0O = interfaceC44616KzaA00;
                c41919Jrk.A0L = multimediaVideoScrubberView.A00;
                c41919Jrk.A0P = multimediaVideoScrubberView.A01;
                c41919Jrk.A0N = c40756JRb2;
                if (c40756JRb2 != null) {
                    z2 = c40756JRb2.A02;
                }
                c41919Jrk.A0U = z2;
                int iA06 = AbstractC36440HSv.A06(context);
                c41919Jrk.A01 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
                c41919Jrk.A03 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                c41919Jrk.A02 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190014);
                c41919Jrk.A00 = iA06 * 2;
                c41919Jrk.A0V = j6r3.A09;
                AbstractC272018e.A0F(htlA0s);
                K4R k4r = new K4R();
                AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16397);
                Executor executor = (Executor) C272118f.A01(16398);
                C4KU c4ku = (C4KU) AbstractC36436HSr.A0p();
                HTL htlA0s2 = AbstractC36435HSq.A0s(541);
                C40693JOk c40693JOk = (C40693JOk) AbstractC272018e.A05(114793);
                k4r.A05 = uri2;
                k4r.A0A = op0;
                k4r.A0D = fileA03;
                k4r.A0C = anonymousClass469;
                k4r.A0E = executor;
                k4r.A06 = c4ku;
                k4r.A07 = htlA0s2;
                k4r.A09 = c40693JOk;
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(context, uri2);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                k4r.A04 = (strExtractMetadata == null || (lA0g2 = AbstractC18180ln.A0g(strExtractMetadata)) == null) ? 0L : lA0g2.longValue();
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                if (strExtractMetadata2 != null) {
                    AbstractC18180ln.A0e(strExtractMetadata2);
                }
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata3 != null) {
                    AbstractC18180ln.A0e(strExtractMetadata3);
                }
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata4 != null) {
                    AbstractC18180ln.A0e(strExtractMetadata4);
                }
                k4r.A00 = 1.0f;
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c41919Jrk.A0M = k4r;
                MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                mediaMetadataRetriever2.setDataSource(context, uri2);
                String strExtractMetadata5 = mediaMetadataRetriever2.extractMetadata(9);
                c41919Jrk.A06 = (strExtractMetadata5 == null || (lA0g = AbstractC18180ln.A0g(strExtractMetadata5)) == null) ? 0L : lA0g.longValue();
                try {
                    mediaMetadataRetriever2.release();
                } catch (Exception unused2) {
                }
                C40914JXr c40914JXr = new C40914JXr();
                c41919Jrk.A0J = c40914JXr;
                int i3 = j6r3.A02;
                int i4 = c41919Jrk.A04;
                J3E j3e = new J3E();
                j3e.A01 = i3;
                j3e.A00 = i4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41919Jrk.A0K = j3e;
                C41686Jln c41686Jln = new C41686Jln();
                c41686Jln.A00 = iA06;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41919Jrk.A0G = c41686Jln;
                C40625JLt c40625JLt = new C40625JLt(c41919Jrk);
                C40292J8n c40292J8n = new C40292J8n();
                RunnableC42922KRa runnableC42922KRa = new RunnableC42922KRa(c40292J8n);
                c40292J8n.A07 = runnableC42922KRa;
                c40292J8n.A08 = runnableC42922KRa;
                c40292J8n.A06 = c40625JLt;
                c40292J8n.A04 = c40914JXr;
                c40292J8n.A02 = c41801Jno2;
                c40292J8n.A03 = c41686Jln;
                c40292J8n.A00 = new Handler();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41919Jrk.A0H = c40292J8n;
                C40626JLu c40626JLu = new C40626JLu(c41919Jrk);
                AbstractC272018e.A0F(htlA0H);
                J6G j6g = new J6G();
                j6g.A05 = new Timer();
                j6g.A06 = (Executor) C272118f.A01(16398);
                j6g.A01 = c41686Jln;
                j6g.A02 = c40914JXr;
                j6g.A03 = j3e;
                j6g.A04 = c40626JLu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c41919Jrk.A0I = j6g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c41801Jno2.A0A = c41919Jrk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0R = c41801Jno2;
            } catch (Throwable th) {
                throw th;
            } finally {
                AbstractC272018e.A0D();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void A09(Uri uri, C42041JuR c42041JuR, EFY efy, int i, boolean z) {
        c42041JuR.A0C = uri;
        c42041JuR.A0u = efy;
        c42041JuR.A12 = z;
        c42041JuR.A05 = i;
        c42041JuR.A0N.get();
        c42041JuR.A06 = (int) Math.max(1.0d, Math.round(EFZ.A00() / 1048576.0d));
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x038e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0A(ViewGroup viewGroup, C42041JuR c42041JuR) {
        int color;
        int i;
        Integer num;
        G64 g64;
        String str;
        ArtItem artItem;
        C41896JrH c41896JrH;
        EnumC39878IwN enumC39878IwN;
        Integer num2;
        Integer num3;
        if (c42041JuR.A0U == null) {
            AbstractC272018e.A05(114805);
            Context context = viewGroup.getContext();
            SlidingViewGroup slidingViewGroup = (SlidingViewGroup) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00bb, viewGroup, false);
            C6HV c6hv = c42041JuR.A0e;
            FbUserSession fbUserSession = c42041JuR.A0G;
            C24750yX.A0G(slidingViewGroup, 2);
            AbstractC22360AkL.A1P(c6hv, fbUserSession);
            C41707JmA c41707JmA = new C41707JmA();
            c41707JmA.A09 = fbUserSession;
            Context contextA00 = FbInjector.A00();
            c41707JmA.A04 = contextA00;
            c41707JmA.A0M = (C40429JDy) AbstractC272018e.A05(114799);
            c41707JmA.A0G = C273518x.A00(32821);
            c41707JmA.A0H = C273318u.A00(114800);
            c41707JmA.A0F = C273518x.A00(69521);
            c41707JmA.A0K = new JN3();
            c41707JmA.A05 = viewGroup;
            c41707JmA.A0D = slidingViewGroup;
            BetterEditTextView betterEditTextView = (BetterEditTextView) slidingViewGroup.findViewById(R.id._name_removed__res_0x7f0b13d2);
            c41707JmA.A0O = betterEditTextView;
            if (!slidingViewGroup.A0H) {
                slidingViewGroup.A0H = true;
                slidingViewGroup.requestLayout();
            }
            slidingViewGroup.A04(new InterfaceC44231KtD[]{C41707JmA.A0R, C41707JmA.A0Q}, true);
            slidingViewGroup.A07 = new I0H(c41707JmA);
            c41707JmA.A0P = new RunnableC42938KRq(c41707JmA);
            slidingViewGroup.A08 = new K64(c41707JmA);
            c41707JmA.A0E = new BPD(20, 4.0f, context.getColor(C01872._name_removed__res_0x7f18006d));
            c41707JmA.A01 = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19004c);
            C41707JmA.A00(c41707JmA);
            viewGroup.addView(slidingViewGroup);
            c41707JmA.A06 = (LinearLayout) slidingViewGroup.findViewById(R.id._name_removed__res_0x7f0b0587);
            if (!C6HW.A03(c6hv) || (color = context.getColor(C01872._name_removed__res_0x7f18006e)) == 0) {
                color = context.getColor(C01872._name_removed__res_0x7f18006c);
            }
            c41707JmA.A03 = color;
            MontageBackgroundColor montageBackgroundColor = new MontageBackgroundColor();
            montageBackgroundColor.A01 = new int[]{color, color};
            c41707JmA.A0N = montageBackgroundColor;
            ViewPager viewPager = (ViewPager) slidingViewGroup.findViewById(R.id._name_removed__res_0x7f0b108c);
            c41707JmA.A08 = viewPager;
            C37627Hu0 c37627Hu0 = new C37627Hu0();
            c37627Hu0.A05 = fbUserSession;
            c37627Hu0.A0E = C273518x.A00(83181);
            c37627Hu0.A06 = C273318u.A00(100770);
            c37627Hu0.A07 = C273318u.A00(66745);
            c37627Hu0.A08 = C273318u.A00(114801);
            c37627Hu0.A09 = C273318u.A00(114803);
            c37627Hu0.A0A = AbstractC22354AkF.A0D();
            c37627Hu0.A0F = AbstractC29061Hl.A00(contextA00, fbUserSession, 66676);
            c37627Hu0.A04 = FbInjector.A00();
            c37627Hu0.A0B = C273318u.A01(contextA00, 100773);
            c37627Hu0.A02 = -1;
            c37627Hu0.A03 = -1;
            c37627Hu0.A00 = -1;
            c37627Hu0.A0L = true;
            boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(AbstractC1277960g.A00), 36323539149803812L);
            c37627Hu0.A0D = C273318u.A00(147849);
            c37627Hu0.A0C = AbstractC36436HSr.A0e();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c37627Hu0.A01 = 0;
            c37627Hu0.A0I = c6hv;
            if (((C2Vc) C273418w.A0D(c37627Hu0.A0F)).A02("messenger_camera_recent_art_v1").isPresent()) {
                arrayListA0t.add(contextA00.getResources().getString(2132027151));
                int i2 = c37627Hu0.A01;
                c37627Hu0.A01 = i2 + 1;
                c37627Hu0.A02 = i2;
            }
            arrayListA0t.add(contextA00.getResources().getString(2132027155));
            int i3 = c37627Hu0.A01;
            c37627Hu0.A01 = i3 + 1;
            c37627Hu0.A03 = i3;
            arrayListA0t.add(contextA00.getResources().getString(2132027146));
            int i4 = c37627Hu0.A01;
            int i5 = i4 + 1;
            c37627Hu0.A01 = i5;
            c37627Hu0.A00 = i4;
            if (zA1X) {
                arrayListA0t.add("Avatar");
                i5++;
                c37627Hu0.A01 = i5;
            }
            if (i5 <= 0) {
                throw C18N.A0k();
            }
            String[] strArr = new String[i5];
            c37627Hu0.A0M = strArr;
            arrayListA0t.toArray(strArr);
            Optional optionalA02 = ((C2Vc) C273418w.A0D(c37627Hu0.A0F)).A02("messenger_camera_recent_art_v1");
            String str2 = optionalA02.isPresent() ? (String) optionalA02.get() : "";
            Context context2 = c37627Hu0.A04;
            C24750yX.A0B(context2);
            C37528HsN c37528HsN = (C37528HsN) C28231Dh.A01(context2, 114802);
            FbUserSession fbUserSession2 = c37627Hu0.A05;
            C6HV c6hv2 = c37627Hu0.A0I;
            C24750yX.A0G(fbUserSession2, 0);
            List listA07 = AbstractC29281Ij.A07(str2, ',');
            c37528HsN.A07.clear();
            int iA05 = AnonymousClass001.A05(listA07);
            if (iA05 >= 0) {
                while (true) {
                    int i6 = iA05 - 1;
                    String strA0w = C18N.A0w(listA07, iA05);
                    if (strA0w != null && !AbstractC18130li.A0Q(strA0w) && !strA0w.equals(StrictModeDI.empty)) {
                        String strA0w2 = C18N.A0w(AbstractC29281Ij.A07(strA0w, ':'), 0);
                        String strA0w3 = C18N.A0w(AbstractC29281Ij.A07(strA0w, ':'), 1);
                        C24750yX.A0F(strA0w2);
                        int iHashCode = strA0w2.hashCode();
                        if (iHashCode == 101) {
                            if (strA0w2.equals("e")) {
                                num = C0RG.A00;
                            }
                            switch (num.intValue()) {
                            }
                        } else if (iHashCode == 115) {
                            if (strA0w2.equals(MDp.__redex_internal_original_name)) {
                                num = C0RG.A0N;
                            }
                            switch (num.intValue()) {
                            }
                        } else if (iHashCode == 3370) {
                            if (strA0w2.equals("is")) {
                                num = C0RG.A0Y;
                            }
                            switch (num.intValue()) {
                            }
                        } else if (iHashCode == 3494) {
                            if (strA0w2.equals("ms")) {
                                num = C0RG.A01;
                            }
                            switch (num.intValue()) {
                            }
                        } else if (iHashCode != 3680) {
                            num = (iHashCode == 114185 && strA0w2.equals("ssi")) ? C0RG.A0j : C0RG.A0u;
                            switch (num.intValue()) {
                                case 0:
                                    c41896JrH = new C41896JrH(c37528HsN, C2IP.A03((C2IP) AbstractC165627oS.A0y(c37528HsN.A02), strA0w3));
                                    num2 = c41896JrH.A02;
                                    num3 = C0RG.A01;
                                    if ((num2 != num3 || !AbstractC40428JDx.A00(c41896JrH.A00) || AbstractC1277960g.A00(fbUserSession2)) && (num2 == C0RG.A00 || num2 == num3 || num2 == C0RG.A0C || num2 == C0RG.A0Y || num2 == C0RG.A0j)) {
                                        C37528HsN.A01(fbUserSession2, c41896JrH, c37528HsN);
                                        break;
                                    }
                                    break;
                                case 1:
                                    G64 g642 = new G64();
                                    g642.A0F = strA0w3;
                                    g642.A04 = new C40763JRi(null, null, null);
                                    artItem = new ArtItem(g642);
                                    c41896JrH = new C41896JrH(c37528HsN, artItem);
                                    num2 = c41896JrH.A02;
                                    num3 = C0RG.A01;
                                    if (num2 != num3) {
                                        C37528HsN.A01(fbUserSession2, c41896JrH, c37528HsN);
                                        break;
                                    } else {
                                        C37528HsN.A01(fbUserSession2, c41896JrH, c37528HsN);
                                    }
                                case 2:
                                    if (strA0w3 == null) {
                                        enumC39878IwN = EnumC39878IwN.LOCATION;
                                        g64 = new G64();
                                        g64.A06 = enumC39878IwN;
                                        str = enumC39878IwN.name;
                                        g64.A0F = str;
                                        artItem = new ArtItem(g64);
                                        c41896JrH = new C41896JrH(c37528HsN, artItem);
                                        num2 = c41896JrH.A02;
                                        num3 = C0RG.A01;
                                        if (num2 != num3) {
                                        }
                                    } else {
                                        int iHashCode2 = strA0w3.hashCode();
                                        if (iHashCode2 == 98) {
                                            if (strA0w3.equals("b")) {
                                                enumC39878IwN = EnumC39878IwN.BATTERY;
                                            }
                                            g64 = new G64();
                                            g64.A06 = enumC39878IwN;
                                            str = enumC39878IwN.name;
                                            g64.A0F = str;
                                            artItem = new ArtItem(g64);
                                            c41896JrH = new C41896JrH(c37528HsN, artItem);
                                            num2 = c41896JrH.A02;
                                            num3 = C0RG.A01;
                                            if (num2 != num3) {
                                            }
                                        } else if (iHashCode2 != 100) {
                                            if (iHashCode2 == 116 && strA0w3.equals("t")) {
                                                enumC39878IwN = EnumC39878IwN.TIME;
                                            }
                                            g64 = new G64();
                                            g64.A06 = enumC39878IwN;
                                            str = enumC39878IwN.name;
                                            g64.A0F = str;
                                            artItem = new ArtItem(g64);
                                            c41896JrH = new C41896JrH(c37528HsN, artItem);
                                            num2 = c41896JrH.A02;
                                            num3 = C0RG.A01;
                                            if (num2 != num3) {
                                            }
                                        } else {
                                            if (strA0w3.equals("d")) {
                                                enumC39878IwN = EnumC39878IwN.DATE;
                                            }
                                            g64 = new G64();
                                            g64.A06 = enumC39878IwN;
                                            str = enumC39878IwN.name;
                                            g64.A0F = str;
                                            artItem = new ArtItem(g64);
                                            c41896JrH = new C41896JrH(c37528HsN, artItem);
                                            num2 = c41896JrH.A02;
                                            num3 = C0RG.A01;
                                            if (num2 != num3) {
                                            }
                                        }
                                    }
                                    break;
                                case 4:
                                    if (c6hv2 != null && C6HV.A00.A08(c6hv2)) {
                                        EnumC39884IwT enumC39884IwT = C24750yX.areEqual(strA0w3, "m") ? EnumC39884IwT.MENTION : EnumC39884IwT.POLL;
                                        g64 = new G64();
                                        g64.A03 = enumC39884IwT;
                                        str = enumC39884IwT.name;
                                        g64.A0F = str;
                                        artItem = new ArtItem(g64);
                                        c41896JrH = new C41896JrH(c37528HsN, artItem);
                                        num2 = c41896JrH.A02;
                                        num3 = C0RG.A01;
                                        if (num2 != num3) {
                                        }
                                    }
                                    break;
                            }
                        } else {
                            if (strA0w2.equals("ss")) {
                                num = C0RG.A0C;
                            }
                            switch (num.intValue()) {
                            }
                        }
                    }
                    if (i6 >= 0) {
                        iA05 = i6;
                    }
                }
            }
            c37528HsN.A07();
            C273418w.A0G(c37627Hu0.A0C);
            FbUserSession fbUserSession3 = c37627Hu0.A05;
            if (C81463qK.A02(fbUserSession3, c37627Hu0.A0I)) {
                AbstractC165617oR.A19(c37627Hu0.A0C, fbUserSession3, 0);
                if (!C18N.A1X(C1CO.A03(), 72341328170326824L)) {
                    C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                    if (c45611zV.A0H()) {
                        Executor executorA1F = AbstractC93734aB.A1F(16437);
                        Context context3 = c37627Hu0.A04;
                        C24750yX.A0B(context3);
                        ListenableFuture listenableFutureA0D = c45611zV.A0D(context3, fbUserSession3);
                        listenableFutureA0D.addListener(new RunnableC43011KUl(c37627Hu0, listenableFutureA0D), executorA1F);
                    }
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c41707JmA.A0L = c37627Hu0;
            c37627Hu0.A0G = new JN0(c41707JmA);
            c37627Hu0.A0H = new JN1(c41707JmA);
            viewPager.A0T(c37627Hu0);
            TabbedViewPagerIndicator tabbedViewPagerIndicator = (TabbedViewPagerIndicator) slidingViewGroup.findViewById(R.id._name_removed__res_0x7f0b108d);
            c41707JmA.A0C = tabbedViewPagerIndicator;
            K36 k36 = new K36(c41707JmA, 1);
            ViewPager viewPager2 = tabbedViewPagerIndicator.A03;
            if (viewPager2 != null) {
                viewPager2.A0U(k36);
            }
            tabbedViewPagerIndicator.A0A.add(k36);
            tabbedViewPagerIndicator.A07(viewPager);
            tabbedViewPagerIndicator.A06(0);
            tabbedViewPagerIndicator.A05();
            int i7 = c37627Hu0.A01;
            switch (((i7 <= 1 || !C24750yX.areEqual(String.valueOf(c37627Hu0.A0M[0]), contextA00.getResources().getString(2132027151))) ? C0RG.A01 : C0RG.A0C).intValue()) {
                case 0:
                    i = -1;
                    break;
                case 1:
                    i = 0;
                    break;
                case 2:
                    i = 1;
                    break;
                default:
                    i = 2;
                    break;
            }
            viewPager.A0M(i);
            tabbedViewPagerIndicator.setVisibility(i7 > 1 ? 0 : 8);
            RecyclerView recyclerView = (RecyclerView) slidingViewGroup.findViewById(R.id._name_removed__res_0x7f0b13e0);
            c41707JmA.A07 = recyclerView;
            recyclerView.A19((C4K7) C273418w.A0D(c41707JmA.A0H));
            Drawable background = betterEditTextView.getBackground();
            Drawable drawableMutate = background.mutate();
            int color2 = context.getColor(C01872._name_removed__res_0x7f180003);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            drawableMutate.setColorFilter(color2, mode);
            betterEditTextView.setBackground(background);
            Drawable[] compoundDrawables = betterEditTextView.getCompoundDrawables();
            C24750yX.A0C(compoundDrawables);
            compoundDrawables[0].mutate().setColorFilter(context.getColor(C01872._name_removed__res_0x7f180003), mode);
            betterEditTextView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
            C42131JyC.A00(betterEditTextView, c41707JmA, 4);
            ((C37517HsC) C273418w.A0D(c41707JmA.A0H)).A00 = new JN2(c41707JmA);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(c41707JmA.A05.getContext(), 6);
            RecyclerView recyclerView2 = c41707JmA.A07;
            recyclerView2.A1G(gridLayoutManager);
            gridLayoutManager.A03 = new C36975HgP(c41707JmA, 3);
            Context context4 = c41707JmA.A04;
            AbstractC36441HSw.A0K(context4, context4.getResources(), recyclerView2, C01882._name_removed__res_0x7f190014, C01882._name_removed__res_0x7f190014);
            recyclerView2.A1J(new C36749Hce(c41707JmA, 1));
            ((C209409xW) C273418w.A0D(c41707JmA.A0F)).A01(fbUserSession);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42041JuR.A0U = c41707JmA;
            c41707JmA.A0I = new C40622JLq(c42041JuR);
            c41707JmA.A0J = new JVM(c42041JuR);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void A0B(ViewGroup viewGroup, C42041JuR c42041JuR) {
        if (c42041JuR.A0V == null) {
            CircularArtPickerView circularArtPickerView = (CircularArtPickerView) ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e00f6, viewGroup, false);
            c42041JuR.A0V = circularArtPickerView;
            viewGroup.addView(circularArtPickerView);
            CircularArtPickerView circularArtPickerView2 = c42041JuR.A0V;
            FbUserSession fbUserSession = c42041JuR.A0G;
            AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(535));
            try {
                C37523HsI c37523HsI = new C37523HsI();
                c37523HsI.A0B = false;
                c37523HsI.A00 = -1;
                c37523HsI.A04 = C271818c.A00(114819);
                c37523HsI.A01 = fbUserSession;
                c37523HsI.A06 = C271918d.A00(16396);
                c37523HsI.A05 = ECG.A0B();
                c37523HsI.A02 = C271818c.A00(16406);
                c37523HsI.A03 = C271918d.A00(114839);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                circularArtPickerView2.A0F = c37523HsI;
                c37523HsI.A09 = new JN9(circularArtPickerView2);
                circularArtPickerView2.A0i.A19(c37523HsI);
                c42041JuR.A0V.setVisibility(8);
                CircularArtPickerView circularArtPickerView3 = c42041JuR.A0V;
                circularArtPickerView3.A0D = new JYU(c42041JuR);
                circularArtPickerView3.A0C = new JYU(c42041JuR);
                JVU jvu = c42041JuR.A0S;
                if (jvu != null) {
                    C42349K4c c42349K4c = jvu.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    ImmutableSet immutableSetA1S = c42349K4c.A1D.A1S();
                    J7k j7k = circularArtPickerView3.A0I;
                    if (j7k != null) {
                        j7k.A09 = immutableSetA1S;
                    }
                }
                EnumC39923Ix6 enumC39923Ix6 = c42041JuR.A13;
                if (enumC39923Ix6 != null) {
                    c42041JuR.A0n(enumC39923Ix6);
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    public static void A0C(C42041JuR c42041JuR) {
        C43961wV c43961wV;
        String str;
        View view;
        if (c42041JuR.A0d != null || (c43961wV = c42041JuR.A0x) == null) {
            return;
        }
        MentionSuggestionView mentionSuggestionView = (MentionSuggestionView) c43961wV.A01();
        c42041JuR.A0d = mentionSuggestionView;
        FbUserSession fbUserSession = c42041JuR.A0G;
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        C0M4 c0m4 = mentionSuggestionView.A02;
        if (c0m4 != null) {
            c0m4.get();
            C32960Fg4 c32960Fg4 = new C32960Fg4();
            c32960Fg4.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) new C35323Gq5(fbUserSession, c32960Fg4));
            ImmutableList immutableListA01 = C1C4.A01(builder);
            C5a c5a = new C5a(0);
            C38819IaY c38819IaY = new C38819IaY(fbUserSession, mentionSuggestionView);
            AbstractC272018e.A05(99232);
            Context context = mentionSuggestionView.getContext();
            GLC glc = new GLC(c5a, "composer_mention_suggestion");
            glc.A01(c38819IaY);
            glc.A02(immutableListA01);
            mentionSuggestionView.A06 = C34259GFd.A00(context, fbUserSession, glc);
            MentionSuggestionView.A01(fbUserSession, mentionSuggestionView, C18N.A0c());
            if (mentionSuggestionView.A01 != null && mentionSuggestionView.A07 != null) {
                if (!C18N.A1X(AbstractC165617oR.A0Q(mentionSuggestionView.A0A), 72341328168295190L) && (view = mentionSuggestionView.A01) != null) {
                    view.setVisibility(0);
                }
                C0M4 c0m42 = mentionSuggestionView.A03;
                str = "mentionReshareSettingHelper";
                if (c0m42 != null) {
                    String strA00 = ((C34193GBw) c0m42.get()).A00();
                    boolean zEquals = "ALLOW".equals(strA00);
                    boolean zEquals2 = "NONE".equals(strA00);
                    FbSwitch fbSwitch = mentionSuggestionView.A07;
                    if (fbSwitch == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    fbSwitch.setChecked(zEquals || zEquals2);
                    if (zEquals2) {
                        C0M4 c0m43 = mentionSuggestionView.A03;
                        if (c0m43 != null) {
                            ((C34193GBw) c0m43.get()).A01(true);
                            C0M4 c0m44 = mentionSuggestionView.A04;
                            if (c0m44 == null) {
                                str = "montagePreferenceChangeLogger";
                            } else {
                                c0m44.get();
                            }
                        }
                    }
                    FbSwitch fbSwitch2 = mentionSuggestionView.A07;
                    if (fbSwitch2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    fbSwitch2.setOnCheckedChangeListener(new K1P(fbUserSession, mentionSuggestionView, 0));
                }
            }
            c42041JuR.A0d.A05 = new C40618JLm(c42041JuR);
            return;
        }
        str = "contactsDataSourceProvider";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static void A0D(C42041JuR c42041JuR) {
        BaseItem baseItem;
        View view;
        ArtPickerSection artPickerSection;
        A0B(c42041JuR.A0a, c42041JuR);
        if (c42041JuR.A11) {
            c42041JuR.A0V.setVisibility(0);
            c42041JuR.A0V.setTranslationX(0.0f);
            CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
            if (circularArtPickerView == null || circularArtPickerView.A0i.A00 != 0) {
                circularArtPickerView.A0V();
            } else {
                circularArtPickerView.post(new KRY(c42041JuR));
            }
            CircularArtPickerView circularArtPickerView2 = c42041JuR.A0V;
            View view2 = circularArtPickerView2.A02;
            if (view2 == null || (baseItem = (BaseItem) view2.getTag(R.id._name_removed__res_0x7f0b0ed9)) == null || !(baseItem instanceof ArtItem) || circularArtPickerView2.A0D == null || (view = circularArtPickerView2.A02) == null || (artPickerSection = (ArtPickerSection) view.getTag(R.id._name_removed__res_0x7f0b0eda)) == null) {
                return;
            }
            circularArtPickerView2.A0D.A00((ArtItem) baseItem, ((JWB) circularArtPickerView2.A0b.get()).A00(artPickerSection, baseItem), null);
        }
    }

    public static void A0E(C42041JuR c42041JuR, C40784JSd c40784JSd, J60 j60) {
        EnumC39833Ive enumC39833Ive;
        JVU jvu = c42041JuR.A0S;
        if (jvu == null || jvu.A00() != C6HZ.A06) {
            return;
        }
        for (int i = 0; i < A00(c42041JuR); i++) {
            Layer layerA01 = c42041JuR.A0n.A01(i);
            if (layerA01 instanceof TextLayer) {
                TextLayer textLayer = (TextLayer) layerA01;
                textLayer.A07 = j60.A04;
                EnumC39833Ive enumC39833Ive2 = EnumC39833Ive.A07;
                C41734Jmf c41734Jmf = textLayer.A0K;
                c41734Jmf.A03(enumC39833Ive2);
                if (textLayer.A0B != C0RG.A00) {
                    textLayer.A04 = c40784JSd.A02;
                    c41734Jmf.A03(EnumC39833Ive.A06);
                    textLayer.A03 = c40784JSd.A00;
                    enumC39833Ive = EnumC39833Ive.A03;
                } else {
                    textLayer.A04 = c40784JSd.A01;
                    enumC39833Ive = EnumC39833Ive.A06;
                }
                c41734Jmf.A03(enumC39833Ive);
                if (!c42041JuR.A0b.A0B(c42041JuR.A0G, c42041JuR.A0e)) {
                    textLayer.A0B(j60.A00, j60.A02, j60.A01);
                    textLayer.A06 = j60.A03;
                    c41734Jmf.A03(EnumC39833Ive.A02);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(C42041JuR c42041JuR, TextLayer textLayer) {
        JVU jvu;
        boolean z = true;
        textLayer.A03(true);
        if (C6HV.A00.A08(c42041JuR.A0e) && C18N.A1X(C81463qK.A00(c42041JuR.A0b), 2342157112320794732L) && (jvu = c42041JuR.A0S) != null) {
            C42349K4c c42349K4c = jvu.A00;
            CallerContext callerContext = C42349K4c.A1j;
            if (c42349K4c.A1D.A1S().contains(EnumC84593wU.A0G)) {
            }
        } else {
            z = false;
        }
        textLayer.A0E = z;
        JVU jvu2 = c42041JuR.A0S;
        if (jvu2 != null) {
            C42349K4c c42349K4c2 = jvu2.A00;
            CallerContext callerContext2 = C42349K4c.A1j;
            J60 j60 = c42349K4c2.A1H;
            if (j60 != null) {
                textLayer.A07 = j60.A04;
                EnumC39833Ive enumC39833Ive = EnumC39833Ive.A07;
                C41734Jmf c41734Jmf = textLayer.A0K;
                c41734Jmf.A03(enumC39833Ive);
                textLayer.A0B(j60.A00, j60.A02, j60.A01);
                textLayer.A06 = j60.A03;
                c41734Jmf.A03(EnumC39833Ive.A02);
            }
        }
        c42041JuR.A0n.A05(textLayer);
        c42041JuR.A0r = textLayer;
        TextStylesLayout textStylesLayout = c42041JuR.A0p;
        if (textStylesLayout != null) {
            int i = textLayer.A05;
            TextColorLayout textColorLayout = textStylesLayout.A05;
            C37621Htu c37621Htu = textColorLayout.A02;
            if (c37621Htu != null) {
                c37621Htu.A0J(i);
            }
            ViewPager viewPager = textColorLayout.A01;
            if (viewPager != null) {
                viewPager.A0S(0, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:301:0x0254 A[Catch: OutOfMemoryError -> 0x0293, all -> 0x0444, TryCatch #1 {OutOfMemoryError -> 0x0293, blocks: (B:273:0x0177, B:275:0x0186, B:277:0x01b6, B:279:0x01ba, B:281:0x01c0, B:283:0x01ce, B:285:0x01d6, B:287:0x01da, B:289:0x01e0, B:291:0x01ec, B:292:0x01f2, B:294:0x020f, B:296:0x0213, B:298:0x0217, B:299:0x024a, B:301:0x0254, B:302:0x0262, B:304:0x0271, B:305:0x0275, B:308:0x028c), top: B:384:0x0177, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0271 A[Catch: OutOfMemoryError -> 0x0293, all -> 0x0444, TryCatch #1 {OutOfMemoryError -> 0x0293, blocks: (B:273:0x0177, B:275:0x0186, B:277:0x01b6, B:279:0x01ba, B:281:0x01c0, B:283:0x01ce, B:285:0x01d6, B:287:0x01da, B:289:0x01e0, B:291:0x01ec, B:292:0x01f2, B:294:0x020f, B:296:0x0213, B:298:0x0217, B:299:0x024a, B:301:0x0254, B:302:0x0262, B:304:0x0271, B:305:0x0275, B:308:0x028c), top: B:384:0x0177, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x028c A[Catch: OutOfMemoryError -> 0x0293, all -> 0x0444, TryCatch #1 {OutOfMemoryError -> 0x0293, blocks: (B:273:0x0177, B:275:0x0186, B:277:0x01b6, B:279:0x01ba, B:281:0x01c0, B:283:0x01ce, B:285:0x01d6, B:287:0x01da, B:289:0x01e0, B:291:0x01ec, B:292:0x01f2, B:294:0x020f, B:296:0x0213, B:298:0x0217, B:299:0x024a, B:301:0x0254, B:302:0x0262, B:304:0x0271, B:305:0x0275, B:308:0x028c), top: B:384:0x0177, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0G(C42041JuR c42041JuR, EnumC39851Ivw enumC39851Ivw) {
        Context context;
        C43961wV c43961wV;
        JVL jvl;
        Integer num;
        C2D2 c2d2A03;
        C2D2 c2d2Cix;
        MontageBackgroundColor montageBackgroundColorA1X;
        Canvas canvasA0D;
        Bitmap bitmapA0D;
        int[] iArr;
        JVU jvu;
        int i;
        C43961wV c43961wV2;
        Preconditions.checkNotNull(enumC39851Ivw);
        EnumC39851Ivw enumC39851Ivw2 = c42041JuR.A0s;
        if (enumC39851Ivw2 != enumC39851Ivw) {
            c42041JuR.A0t = enumC39851Ivw2;
            c42041JuR.A0s = enumC39851Ivw;
            if (enumC39851Ivw == EnumC39851Ivw.A0Q) {
                if (c42041JuR.A0p == null && (c43961wV2 = c42041JuR.A0y) != null) {
                    TextStylesLayout textStylesLayout = (TextStylesLayout) c43961wV2.A01();
                    c42041JuR.A0p = textStylesLayout;
                    JVU jvu2 = c42041JuR.A0S;
                    if (jvu2 != null) {
                        C42349K4c c42349K4c = jvu2.A00;
                        CallerContext callerContext = C42349K4c.A1j;
                        J60 j60 = c42349K4c.A1H;
                        if (j60 != null) {
                            textStylesLayout.A0H(j60);
                            if (c42041JuR.A0S.A00() == C6HZ.A06) {
                                TextStylesLayout textStylesLayout2 = c42041JuR.A0p;
                                textStylesLayout2.A04 = (C40784JSd) C18N.A0p(j60.A05);
                                TextStylesLayout.A02(textStylesLayout2);
                            }
                        }
                    }
                    C81463qK c81463qK = c42041JuR.A0b;
                    FbUserSession fbUserSession = c42041JuR.A0G;
                    if (c81463qK.A0B(fbUserSession, c42041JuR.A0e)) {
                        TextStylesLayout textStylesLayout3 = c42041JuR.A0p;
                        textStylesLayout3.A08 = true;
                        textStylesLayout3.A01.setVisibility(0);
                        TextStylesLayout textStylesLayout4 = c42041JuR.A0p;
                        textStylesLayout4.A02.setVisibility(0);
                        JTQ jtq = (JTQ) textStylesLayout4.A0D.get();
                        C40855JVh c40855JVh = new C40855JVh(textStylesLayout4);
                        C24750yX.A0G(fbUserSession, 0);
                        if (jtq.A00.isEmpty()) {
                            InterfaceC880948m interfaceC880948m = jtq.A01;
                            if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                                jtq.A01 = AbstractC42681u7.A02(null, null, new C22378Ake(c40855JVh, fbUserSession, jtq, (InterfaceC09350Kg) null, 29), AbstractC93754aD.A10(), 3);
                            }
                        } else {
                            c40855JVh.A00(jtq.A00);
                        }
                    }
                    c42041JuR.A0p.A03 = new C40619JLn(c42041JuR);
                }
                if (c42041JuR.A0o.A0S()) {
                    c42041JuR.A0r = (TextLayer) c42041JuR.A0n.A00();
                } else {
                    A0F(c42041JuR, new TextLayer());
                }
            } else {
                EnumC39851Ivw enumC39851Ivw3 = EnumC39851Ivw.A06;
                EnumC39851Ivw enumC39851Ivw4 = EnumC39851Ivw.A09;
                EnumC39851Ivw enumC39851Ivw5 = EnumC39851Ivw.A08;
                EnumC39851Ivw enumC39851Ivw6 = EnumC39851Ivw.A07;
                boolean zA0I = AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{enumC39851Ivw3, enumC39851Ivw4, enumC39851Ivw5, enumC39851Ivw6, EnumC39851Ivw.A03});
                EnumC39851Ivw enumC39851Ivw7 = c42041JuR.A0s;
                if (zA0I) {
                    if (enumC39851Ivw7 == enumC39851Ivw3 || enumC39851Ivw7 == enumC39851Ivw4 || enumC39851Ivw7 == enumC39851Ivw5 || enumC39851Ivw7 == enumC39851Ivw6) {
                        if (A0M(c42041JuR)) {
                            A0A(c42041JuR.A0E, c42041JuR);
                            if (c42041JuR.A0o.A0R()) {
                                c42041JuR.A0o.A0K();
                            }
                            C41707JmA c41707JmA = c42041JuR.A0U;
                            if (c41707JmA != null) {
                                EnumC39851Ivw enumC39851Ivw8 = c42041JuR.A0s;
                                Integer num2 = enumC39851Ivw8 == enumC39851Ivw4 ? C0RG.A0C : enumC39851Ivw8 == enumC39851Ivw5 ? C0RG.A0N : C0RG.A00;
                                C24750yX.A0G(num2, 0);
                                if (num2 != C0RG.A00) {
                                    ViewPager viewPager = c41707JmA.A08;
                                    switch (num2.intValue()) {
                                        case 0:
                                            i = -1;
                                            break;
                                        case 1:
                                            i = 0;
                                            break;
                                        case 2:
                                            i = 1;
                                            break;
                                        default:
                                            i = 2;
                                            break;
                                    }
                                    viewPager.A0M(i);
                                }
                                SlidingViewGroup slidingViewGroup = c41707JmA.A0D;
                                slidingViewGroup.setVisibility(0);
                                C41707JmA.A00(c41707JmA);
                                C40622JLq c40622JLq = c41707JmA.A0I;
                                if (c40622JLq != null) {
                                    JVU jvu3 = c40622JLq.A00.A0S;
                                    if (jvu3 != null) {
                                        C42349K4c c42349K4c2 = jvu3.A00;
                                        CallerContext callerContext2 = C42349K4c.A1j;
                                        num = c42349K4c2.A1L.A0Q.A0S;
                                    } else {
                                        num = null;
                                    }
                                    try {
                                        if (num == C0RG.A0N) {
                                            try {
                                                ViewGroup viewGroup = c41707JmA.A05;
                                                viewGroup.setDrawingCacheEnabled(true);
                                                viewGroup.buildDrawingCache();
                                                Bitmap drawingCache = viewGroup.getDrawingCache();
                                                if (drawingCache != null) {
                                                    C2D2.A04(c41707JmA.A0B);
                                                    C2D2.A04(c41707JmA.A0A);
                                                    C4KU c4ku = (C4KU) C273418w.A0D(c41707JmA.A0G);
                                                    int width = (viewGroup.getWidth() - c41707JmA.A02) / 2;
                                                    int height = viewGroup.getHeight();
                                                    int i2 = c41707JmA.A00;
                                                    C2D2 c2d2A05 = c4ku.A05(drawingCache, width, height - i2, c41707JmA.A02, i2);
                                                    c41707JmA.A0B = c2d2A05;
                                                    Bitmap bitmapA0D2 = AbstractC22353AkE.A0D(c2d2A05);
                                                    if (bitmapA0D2 != null) {
                                                        C40622JLq c40622JLq2 = c41707JmA.A0I;
                                                        if (c40622JLq2 == null || (jvu = c40622JLq2.A00.A0S) == null) {
                                                            montageBackgroundColorA1X = c41707JmA.A0N;
                                                            C4KU c4ku2 = (C4KU) C273418w.A0D(c41707JmA.A0G);
                                                            int width2 = bitmapA0D2.getWidth();
                                                            int height2 = bitmapA0D2.getHeight();
                                                            bitmapA0D2.getConfig();
                                                            c2d2A03 = c4ku2.A03(width2, height2);
                                                            canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
                                                            if (montageBackgroundColorA1X != null && (iArr = montageBackgroundColorA1X.A01) != null && iArr.length >= 2) {
                                                                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bitmapA0D2.getWidth(), bitmapA0D2.getHeight(), iArr, (float[]) null, Shader.TileMode.CLAMP);
                                                                Paint paintA0U = AbstractC36435HSq.A0U();
                                                                paintA0U.setShader(linearGradient);
                                                                canvasA0D.drawRect(0.0f, 0.0f, bitmapA0D2.getWidth(), bitmapA0D2.getHeight(), paintA0U);
                                                            }
                                                            canvasA0D.drawBitmap(bitmapA0D2, 0.0f, 0.0f, (Paint) null);
                                                            bitmapA0D = AbstractC22353AkE.A0D(c2d2A03);
                                                            if (bitmapA0D == null) {
                                                                c2d2Cix = c41707JmA.A0E.Cix(bitmapA0D, (C4KU) C273418w.A0D(c41707JmA.A0G));
                                                            }
                                                            c41707JmA.A0A = c2d2Cix;
                                                            C2D2.A04(c2d2A03);
                                                            Resources resources = c41707JmA.A04.getResources();
                                                            C2D2 c2d2 = c41707JmA.A0A;
                                                            C112675Pv c112675Pv = new C112675Pv(resources, c2d2 != null ? AbstractC22353AkE.A0D(c2d2) : null, null, false);
                                                            c112675Pv.D3o(C41707JmA.A0S);
                                                            c41707JmA.A06.setBackground(c112675Pv);
                                                        } else {
                                                            C42349K4c c42349K4c3 = jvu.A00;
                                                            CallerContext callerContext3 = C42349K4c.A1j;
                                                            InterfaceC44639Kzy interfaceC44639KzyA03 = c42349K4c3.A1G.A03();
                                                            if ((interfaceC44639KzyA03 instanceof C37790HxW) && ((C37790HxW) interfaceC44639KzyA03).A1X() != null) {
                                                                C40622JLq c40622JLq3 = c41707JmA.A0I;
                                                                if (c40622JLq3 != null) {
                                                                    JVU jvu4 = c40622JLq3.A00.A0S;
                                                                    if (jvu4 != null) {
                                                                        InterfaceC44639Kzy interfaceC44639KzyA032 = jvu4.A00.A1G.A03();
                                                                        montageBackgroundColorA1X = interfaceC44639KzyA032 instanceof C37790HxW ? ((C37790HxW) interfaceC44639KzyA032).A1X() : null;
                                                                    }
                                                                } else {
                                                                    montageBackgroundColorA1X = null;
                                                                }
                                                            }
                                                            C4KU c4ku22 = (C4KU) C273418w.A0D(c41707JmA.A0G);
                                                            int width22 = bitmapA0D2.getWidth();
                                                            int height22 = bitmapA0D2.getHeight();
                                                            bitmapA0D2.getConfig();
                                                            c2d2A03 = c4ku22.A03(width22, height22);
                                                            canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
                                                            if (montageBackgroundColorA1X != null) {
                                                                LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, bitmapA0D2.getWidth(), bitmapA0D2.getHeight(), iArr, (float[]) null, Shader.TileMode.CLAMP);
                                                                Paint paintA0U2 = AbstractC36435HSq.A0U();
                                                                paintA0U2.setShader(linearGradient2);
                                                                canvasA0D.drawRect(0.0f, 0.0f, bitmapA0D2.getWidth(), bitmapA0D2.getHeight(), paintA0U2);
                                                            }
                                                            canvasA0D.drawBitmap(bitmapA0D2, 0.0f, 0.0f, (Paint) null);
                                                            bitmapA0D = AbstractC22353AkE.A0D(c2d2A03);
                                                            if (bitmapA0D == null) {
                                                            }
                                                            c41707JmA.A0A = c2d2Cix;
                                                            C2D2.A04(c2d2A03);
                                                            Resources resources2 = c41707JmA.A04.getResources();
                                                            C2D2 c2d22 = c41707JmA.A0A;
                                                            C112675Pv c112675Pv2 = new C112675Pv(resources2, c2d22 != null ? AbstractC22353AkE.A0D(c2d22) : null, null, false);
                                                            c112675Pv2.D3o(C41707JmA.A0S);
                                                            c41707JmA.A06.setBackground(c112675Pv2);
                                                        }
                                                    } else {
                                                        c2d2A03 = null;
                                                    }
                                                    c2d2Cix = null;
                                                    c41707JmA.A0A = c2d2Cix;
                                                    C2D2.A04(c2d2A03);
                                                    Resources resources22 = c41707JmA.A04.getResources();
                                                    C2D2 c2d222 = c41707JmA.A0A;
                                                    C112675Pv c112675Pv22 = new C112675Pv(resources22, c2d222 != null ? AbstractC22353AkE.A0D(c2d222) : null, null, false);
                                                    c112675Pv22.D3o(C41707JmA.A0S);
                                                    c41707JmA.A06.setBackground(c112675Pv22);
                                                }
                                            } catch (OutOfMemoryError e) {
                                                C18960nH.A06(C41707JmA.class, "OOM: Unable to set blurred background of the bottom sheet art picker.", e);
                                            }
                                        } else {
                                            C64X c64x = new C64X(c41707JmA.A03);
                                            c64x.D3o(C41707JmA.A0S);
                                            c41707JmA.A06.setBackground(c64x);
                                        }
                                    } finally {
                                        c41707JmA.A05.setDrawingCacheEnabled(false);
                                    }
                                }
                                slidingViewGroup.post(c41707JmA.A0P);
                            }
                        } else if (A0N(c42041JuR)) {
                            A0B(c42041JuR.A0a, c42041JuR);
                            A0D(c42041JuR);
                        }
                    }
                } else if (enumC39851Ivw7 == EnumC39851Ivw.A0C && c42041JuR.A0t != EnumC39851Ivw.A0D) {
                    CanvasEditorView canvasEditorView = c42041JuR.A0a;
                    if (c42041JuR.A0m == null) {
                        c42041JuR.A0m = new C39192IiH(canvasEditorView.getContext());
                        DoodleControlsLayout doodleControlsLayout = (DoodleControlsLayout) c42041JuR.A0w.A01();
                        C39192IiH c39192IiH = c42041JuR.A0m;
                        FbUserSession fbUserSession2 = c42041JuR.A0G;
                        Preconditions.checkState(AnonymousClass001.A1T(c39192IiH.A02));
                        Preconditions.checkNotNull(doodleControlsLayout);
                        c39192IiH.A02 = doodleControlsLayout;
                        doodleControlsLayout.A08 = new JQG(fbUserSession2, c39192IiH);
                        C39192IiH c39192IiH2 = c42041JuR.A0m;
                        c39192IiH2.A00 = new JVL(c42041JuR);
                        canvasEditorView.addView(c39192IiH2, Math.min(canvasEditorView.indexOfChild(c42041JuR.A0F), canvasEditorView.getChildCount()));
                    }
                    C39192IiH c39192IiH3 = c42041JuR.A0m;
                    FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(c39192IiH3);
                    C39192IiH.A01(fbUserSessionA0I, c39192IiH3);
                    C37229Hkt c37229Hkt = c39192IiH3.A01;
                    Preconditions.checkNotNull(c37229Hkt);
                    c37229Hkt.setEnabled(true);
                    DoodleControlsLayout doodleControlsLayout2 = c39192IiH3.A02;
                    if (doodleControlsLayout2 != null) {
                        Integer num3 = doodleControlsLayout2.A0B;
                        Integer num4 = C0RG.A00;
                        if (num3 == num4) {
                            doodleControlsLayout2.A03.A0J();
                        } else {
                            doodleControlsLayout2.A0W(num4);
                        }
                        C39192IiH.A00(fbUserSessionA0I, new C42576KCw(-1, C0CS.A00(doodleControlsLayout2.getContext(), ((Number) AbstractC93744aC.A0h(DoodleControlsLayout.A0I, 1)) == null ? 0.0f : r2.floatValue())), c39192IiH3);
                        c39192IiH3.A02.A0V();
                        boolean zA0W = c39192IiH3.A0W();
                        C38783IZd c38783IZd = c39192IiH3.A02.A07;
                        if (zA0W) {
                            c38783IZd.A01();
                        } else {
                            c38783IZd.A00();
                        }
                    }
                    if (c39192IiH3.A0W() && (jvl = c39192IiH3.A00) != null) {
                        jvl.A00();
                    }
                } else if (enumC39851Ivw7 == EnumC39851Ivw.A0T) {
                    c42041JuR.A08(-1, -1);
                    C41801Jno c41801Jno = c42041JuR.A0R;
                    if (c41801Jno != null) {
                        c41801Jno.A07(c42041JuR.A0G);
                        c42041JuR.A0b();
                    }
                } else if (enumC39851Ivw7 == EnumC39851Ivw.A0K) {
                    A0C(c42041JuR);
                    MentionSuggestionView mentionSuggestionView = c42041JuR.A0d;
                    if (mentionSuggestionView != null) {
                        C30415EMd c30415EMd = mentionSuggestionView.A06;
                        if (c30415EMd != null) {
                            c30415EMd.A0E("".length() == 0 ? "*" : "");
                        }
                    }
                } else if (enumC39851Ivw7 == EnumC39851Ivw.A0A) {
                    CanvasEditorView canvasEditorView2 = c42041JuR.A0a;
                    if (c42041JuR.A0l == null && (context = canvasEditorView2.getContext()) != null && (c43961wV = c42041JuR.A0v) != null) {
                        FbUserSession fbUserSession3 = c42041JuR.A0G;
                        C39191IiG c39191IiG = new C39191IiG(context);
                        c39191IiG.A02 = new EnumMap(EnumC39885IwU.class);
                        c39191IiG.A0U();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c42041JuR.A0l = c39191IiG;
                        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout = (ColorAdjustmentControlsLayout) c43961wV.A01();
                        C39191IiG c39191IiG2 = c42041JuR.A0l;
                        Preconditions.checkState(AnonymousClass001.A1T(c39191IiG2.A01));
                        Preconditions.checkNotNull(colorAdjustmentControlsLayout);
                        c39191IiG2.A01 = colorAdjustmentControlsLayout;
                        colorAdjustmentControlsLayout.A03 = new JWC(fbUserSession3, c39191IiG2);
                        C39191IiG c39191IiG3 = c42041JuR.A0l;
                        c39191IiG3.A00 = new C40620JLo(c42041JuR);
                        canvasEditorView2.addView(c39191IiG3);
                    }
                    C39191IiG c39191IiG4 = c42041JuR.A0l;
                    if (c39191IiG4 != null && c39191IiG4.A01 != null) {
                        c39191IiG4.A0V(EnumC39885IwU.BRIGHTNESS);
                        C39191IiG.A00(c39191IiG4);
                        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout2 = c39191IiG4.A01;
                        ColorAdjustmentSliderView colorAdjustmentSliderView = colorAdjustmentControlsLayout2.A04;
                        if (colorAdjustmentSliderView != null) {
                            colorAdjustmentSliderView.setVisibility(0);
                        }
                        View view = colorAdjustmentControlsLayout2.A00;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        c39191IiG4.A01.A06.setVisibility(0);
                        c39191IiG4.A01.A08 = true;
                    }
                }
            }
            if (c42041JuR.A0s == EnumC39851Ivw.A0I && c42041JuR.A0z()) {
                C18N.A0I(c42041JuR.A0L).DBR(AnonymousClass001.A0Y(c42041JuR), "EditingMode shouldn't be changed to IDLE until the BottomSheetArtPicker is dismissed, prefer setToIdleEditingMode()");
            }
            A0I(c42041JuR, c42041JuR.A0t);
            JYV jyv = c42041JuR.A0T;
            if (jyv != null) {
                jyv.A01(enumC39851Ivw);
            }
        }
    }

    public static void A0H(C42041JuR c42041JuR, EnumC39851Ivw enumC39851Ivw) {
        if (enumC39851Ivw == EnumC39851Ivw.A0I && c42041JuR.A0z()) {
            c42041JuR.A0U.A01();
        } else {
            A0G(c42041JuR, enumC39851Ivw);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:480:0x037e, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0279 A[PHI: r5
      0x0279: PHI (r5v2 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:411:0x0265, B:413:0x0277, B:409:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0I(C42041JuR c42041JuR, EnumC39851Ivw enumC39851Ivw) {
        TextStylesLayout textStylesLayout;
        boolean z;
        boolean z2;
        boolean z3;
        JYV jyv;
        C53779Qay c53779Qay;
        C43961wV c43961wV;
        EnumC39851Ivw enumC39851Ivw2;
        int i;
        CircularArtPickerView circularArtPickerView;
        JXB jxbA00;
        boolean z4;
        C37523HsI c37523HsI;
        JYI jyi;
        int iA00;
        JVU jvu;
        C39191IiG c39191IiG;
        ColorAdjustmentControlsLayout colorAdjustmentControlsLayout;
        C41801Jno c41801Jno;
        MentionSuggestionView mentionSuggestionView;
        C40619JLn c40619JLn;
        TextLayer textLayerA04;
        TextLayer textLayerA042;
        EnumC39851Ivw enumC39851Ivw3 = c42041JuR.A0s;
        boolean z5 = true;
        if (enumC39851Ivw3 == EnumC39851Ivw.A0Q) {
            TextStylesLayout textStylesLayout2 = c42041JuR.A0p;
            if (textStylesLayout2 != null) {
                C42349K4c c42349K4c = c42041JuR.A0S.A00;
                CallerContext callerContext = C42349K4c.A1j;
                J60 j60 = c42349K4c.A1H;
                if (j60 != null) {
                    textStylesLayout2.A0H(j60);
                }
                TextStylesLayout textStylesLayout3 = c42041JuR.A0p;
                JVU jvu2 = c42041JuR.A0S;
                if (jvu2 == null || jvu2.A00() != C6HZ.A06) {
                    boolean z6 = c42041JuR.A0b.A0B(c42041JuR.A0G, c42041JuR.A0e);
                    boolean z7 = !z6;
                    textStylesLayout3.setVisibility(0);
                    if (z7) {
                        textStylesLayout3.A0G();
                    }
                    if (textStylesLayout3.A01 != null && (c40619JLn = textStylesLayout3.A03) != null && (textLayerA04 = A04(c40619JLn.A00)) != null) {
                        if (textLayerA04.A04()) {
                            textStylesLayout3.A01.setProgress(50);
                            float f = textLayerA04.A00;
                            float f2 = textLayerA04.A02;
                            C40619JLn c40619JLn2 = textStylesLayout3.A03;
                            if (c40619JLn2 != null && (textLayerA042 = A04(c40619JLn2.A00)) != null) {
                                textLayerA042.A0B(f, f2, 30.0f);
                            }
                        } else {
                            textStylesLayout3.A01.setProgress((int) (((((textLayerA04.A01 - 12.0f) / (48.0f - 12.0f)) * (1.0f - 0.0f)) + 0.0f) * 100.0f));
                        }
                    }
                }
            }
        } else if (enumC39851Ivw3 != EnumC39851Ivw.A0G && (textStylesLayout = c42041JuR.A0p) != null) {
            textStylesLayout.A0F();
            textStylesLayout.setVisibility(8);
            c42041JuR.A0o.A0L();
        }
        if (enumC39851Ivw == EnumC39851Ivw.A0M) {
            c42041JuR.A0o.A0K();
        }
        if (enumC39851Ivw == EnumC39851Ivw.A02) {
            C42348K4b c42348K4b = c42041JuR.A0o;
            if (c42348K4b.A0O()) {
                ((C38787IZp) c42348K4b.A0d.get(0)).A0Q(false);
            }
        }
        if (enumC39851Ivw == EnumC39851Ivw.A0L) {
            C42348K4b c42348K4b2 = c42041JuR.A0o;
            if (c42348K4b2.A0Q()) {
                ((C38786IZo) c42348K4b2.A0d.get(0)).A0Q(false, false);
            }
        }
        EnumC39851Ivw enumC39851Ivw4 = EnumC39851Ivw.A0K;
        if (enumC39851Ivw == enumC39851Ivw4) {
            C42348K4b c42348K4b3 = c42041JuR.A0o;
            if (c42348K4b3.A0P()) {
                C38788IZq.A00((C38788IZq) C18N.A0p(c42348K4b3.A0d), C0RG.A01);
            }
        }
        if (enumC39851Ivw == EnumC39851Ivw.A0G && c42041JuR.A0r != null) {
            c42041JuR.A0o.A0L();
            String string = c42041JuR.A0r.A0A.toString();
            C42349K4c c42349K4c2 = c42041JuR.A0T.A00;
            CallerContext callerContext2 = C42349K4c.A1j;
            IYw iYw = (IYw) C41910JrZ.A00(c42349K4c2);
            C24750yX.A0G(string, 0);
            J3K j3k = iYw.A02;
            if (j3k == null) {
                throw AnonymousClass001.A0O();
            }
            C41793Jng c41793Jng = j3k.A00;
            C273418w.A0E(c41793Jng.A0K).execute(new RunnableC43018KUs(c41793Jng, string));
            c42041JuR.A0n.A06(c42041JuR.A0r);
            c42041JuR.A0r = null;
        }
        if (c42041JuR.A0s != enumC39851Ivw4 && (mentionSuggestionView = c42041JuR.A0d) != null) {
            C24750yX.A0G(c42041JuR.A0G, 0);
            if (mentionSuggestionView.getVisibility() != 8) {
                C30415EMd c30415EMd = mentionSuggestionView.A06;
                if (c30415EMd != null) {
                    c30415EMd.A0E("");
                }
                mentionSuggestionView.setVisibility(8);
            }
        }
        C39192IiH c39192IiH = c42041JuR.A0m;
        if (c39192IiH != null) {
            z = c39192IiH.isEnabled();
        }
        if (z && !AbstractC061004r.A0I(c42041JuR.A0s, new EnumC39851Ivw[]{EnumC39851Ivw.A0C, EnumC39851Ivw.A0D})) {
            c42041JuR.A0m.A0V();
        }
        C41801Jno c41801Jno2 = c42041JuR.A0R;
        if (c41801Jno2 != null && c41801Jno2.A0J && !AbstractC061004r.A0I(c42041JuR.A0s, new EnumC39851Ivw[]{EnumC39851Ivw.A0T}) && (c41801Jno = c42041JuR.A0R) != null) {
            if (c41801Jno.A08.A03) {
                c41801Jno.A08 = c41801Jno.A02();
            }
            C41801Jno c41801Jno3 = c42041JuR.A0R;
            c41801Jno3.A0J = false;
            c41801Jno3.A0G.A01().setVisibility(4);
        }
        if (c42041JuR.A0s != EnumC39851Ivw.A0A && (c39191IiG = c42041JuR.A0l) != null && (colorAdjustmentControlsLayout = c39191IiG.A01) != null) {
            C38783IZd c38783IZd = colorAdjustmentControlsLayout.A01;
            if (c38783IZd != null) {
                c38783IZd.A00();
            }
            ColorAdjustmentControlsLayout colorAdjustmentControlsLayout2 = c39191IiG.A01;
            colorAdjustmentControlsLayout2.A06.setVisibility(8);
            colorAdjustmentControlsLayout2.A07.setVisibility(8);
            ColorAdjustmentControlsLayout colorAdjustmentControlsLayout3 = c39191IiG.A01;
            ColorAdjustmentSliderView colorAdjustmentSliderView = colorAdjustmentControlsLayout3.A04;
            if (colorAdjustmentSliderView != null) {
                colorAdjustmentSliderView.setVisibility(8);
            }
            View view = colorAdjustmentControlsLayout3.A00;
            if (view != null) {
                view.setVisibility(8);
            }
            c39191IiG.A01.A08 = false;
        }
        JVU jvu3 = c42041JuR.A0S;
        if (jvu3 != null) {
            C6HZ c6hzA00 = jvu3.A00();
            C6HZ c6hz = C6HZ.A02;
            if (c6hzA00 == c6hz) {
                C42349K4c c42349K4c3 = c42041JuR.A0S.A00;
                CallerContext callerContext3 = C42349K4c.A1j;
                if (!KDC.A00(c42349K4c3)) {
                    if (c42041JuR.A0V != null && (jvu = c42041JuR.A0S) != null) {
                        if (jvu.A00() == c6hz && c42041JuR.A0S.A00.A1L.A06.A05 != EnumC131556Ha.A06 && AbstractC061004r.A0I(c42041JuR.A0s, new EnumC39851Ivw[]{EnumC39851Ivw.A03, EnumC39851Ivw.A0I})) {
                            CircularArtPickerView circularArtPickerView2 = c42041JuR.A0V;
                            circularArtPickerView2.setVisibility(0);
                            if (circularArtPickerView2.A0H != null) {
                                circularArtPickerView2.A0i.setVisibility(0);
                            }
                        } else {
                            CircularArtPickerView circularArtPickerView3 = c42041JuR.A0V;
                            i = 8;
                            circularArtPickerView3.setVisibility(i);
                        }
                    }
                } else if (AbstractC41100Jc9.A00(c42041JuR.A0s)) {
                    EnumC39851Ivw enumC39851Ivw5 = c42041JuR.A0s;
                    if (enumC39851Ivw5 == EnumC39851Ivw.A05) {
                        jxbA00 = c42041JuR.A0W;
                        if (jxbA00 == null) {
                            jxbA00 = C41094Jc3.A00(c42041JuR.A0a, c42041JuR.A0G, new JYU(c42041JuR));
                            c42041JuR.A0W = jxbA00;
                        }
                        z4 = true;
                    } else if (enumC39851Ivw5 == EnumC39851Ivw.A0N) {
                        jxbA00 = c42041JuR.A0X;
                        if (jxbA00 == null) {
                            jxbA00 = C41094Jc3.A00(c42041JuR.A0a, c42041JuR.A0G, new JYU(c42041JuR));
                            c42041JuR.A0X = jxbA00;
                        }
                        z4 = false;
                    } else {
                        C18960nH.A0E("MediaEditingController", "Invalid circular picker editing mode");
                    }
                    CircularArtPickerView circularArtPickerView4 = jxbA00.A05;
                    if (circularArtPickerView4 == null) {
                        jxbA00.A07 = z4;
                        ViewGroup viewGroup = jxbA00.A01;
                        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e065c, viewGroup, false);
                        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView");
                        CircularArtPickerView circularArtPickerView5 = (CircularArtPickerView) viewInflate;
                        jxbA00.A05 = circularArtPickerView5;
                        viewGroup.addView(circularArtPickerView5);
                        CircularArtPickerView circularArtPickerView6 = jxbA00.A05;
                        if (circularArtPickerView6 != null) {
                            circularArtPickerView6.setVisibility(8);
                            JYU jyu = jxbA00.A04;
                            circularArtPickerView6.A0D = jyu;
                            circularArtPickerView6.A0C = jyu;
                        }
                        if (jxbA00.A05 != null) {
                            JXB.A00(jxbA00);
                        }
                        CircularArtPickerView circularArtPickerView7 = jxbA00.A05;
                        if (circularArtPickerView7 != null) {
                            ViewGroup viewGroup2 = jxbA00.A01;
                            View viewInflate2 = ECH.A06(viewGroup2).inflate(R.layout._name_removed__res_0x7f0e0009, viewGroup2, false);
                            jxbA00.A00 = viewInflate2;
                            if (viewInflate2 != null) {
                                viewGroup2.addView(viewInflate2);
                                C42561KCh c42561KCh = new C42561KCh();
                                c42561KCh.A00 = viewInflate2;
                                circularArtPickerView7.A0X(jxbA00.A02, c42561KCh);
                            }
                        }
                        CircularArtPickerView circularArtPickerView8 = jxbA00.A05;
                        if (circularArtPickerView8 != null) {
                            circularArtPickerView8.setVisibility(0);
                            circularArtPickerView8.setTranslationX(0.0f);
                            circularArtPickerView8.A0V();
                        }
                    } else {
                        if (!jxbA00.A06 && (c37523HsI = circularArtPickerView4.A0F) != null && c37523HsI.getItemCount() != 0 && circularArtPickerView4.A0J != null && (jyi = circularArtPickerView4.A0H) != null) {
                            boolean z8 = jyi.A07;
                            C37523HsI c37523HsI2 = circularArtPickerView4.A0F;
                            if (z8) {
                                iA00 = 0;
                                while (true) {
                                    ArtPickerSection artPickerSection = c37523HsI2.A0A;
                                    if (artPickerSection != null && iA00 < artPickerSection.A01.size()) {
                                        if (!(c37523HsI2.A0A.A01.get(iA00) instanceof PlaceholderItem)) {
                                            break;
                                        } else {
                                            iA00++;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                iA00 = C37523HsI.A00(c37523HsI2);
                            }
                            if (iA00 < circularArtPickerView4.A0F.getItemCount()) {
                                circularArtPickerView4.A0J.A07(iA00, false);
                            }
                        }
                        circularArtPickerView4.setVisibility(0);
                        if (circularArtPickerView4.A0H != null) {
                            if (circularArtPickerView4.A0J != null) {
                                BetterRecyclerView betterRecyclerView = circularArtPickerView4.A0i;
                                betterRecyclerView.removeCallbacks(null);
                                betterRecyclerView.setVisibility(8);
                                C42022Jty c42022Jty = circularArtPickerView4.A0J;
                                c42022Jty.A06.postDelayed(new RunnableC42942KRu(c42022Jty), 100L);
                            } else {
                                circularArtPickerView4.A0i.setVisibility(0);
                            }
                        }
                        JXB.A00(jxbA00);
                    }
                    jxbA00.A06 = true;
                } else {
                    JXB jxb = c42041JuR.A0X;
                    if (jxb != null && (circularArtPickerView = jxb.A05) != null) {
                        circularArtPickerView.setVisibility(4);
                    }
                    JXB jxb2 = c42041JuR.A0W;
                    if (jxb2 != null && (circularArtPickerView3 = jxb2.A05) != null) {
                        i = 4;
                        circularArtPickerView3.setVisibility(i);
                    }
                }
            }
        }
        if (c42041JuR.A0z() && (enumC39851Ivw2 = c42041JuR.A0s) != EnumC39851Ivw.A06 && enumC39851Ivw2 != EnumC39851Ivw.A08 && enumC39851Ivw2 != EnumC39851Ivw.A09) {
            c42041JuR.A0U.A01();
        }
        if (enumC39851Ivw == EnumC39851Ivw.A0N && c42041JuR.A0s == EnumC39851Ivw.A0I && (jyv = c42041JuR.A0T) != null) {
            C42349K4c c42349K4c4 = jyv.A00;
            CallerContext callerContext4 = C42349K4c.A1j;
            if (!c42349K4c4.A1L.A0K.Ba8() && (c53779Qay = c42349K4c4.A1I) != null && (c43961wV = c53779Qay.A0F) != null) {
                c43961wV.A03();
            }
        }
        boolean zA1W = C18O.A1W(c42041JuR.A0s, EnumC39851Ivw.A0S);
        boolean zA03 = C6HW.A03(c42041JuR.A0e);
        if (zA03) {
            z2 = true;
            if (!C18N.A1X(C81463qK.A00(c42041JuR.A0b), 36315198323762753L)) {
                z2 = false;
                if (!zA03) {
                    z3 = C18N.A1X(C81463qK.A00(c42041JuR.A0b), 36315198323828290L);
                }
            }
        }
        if (!zA1W || (!z2 && !z3)) {
            z5 = false;
        }
        C42348K4b c42348K4b4 = c42041JuR.A0o;
        ImmutableList immutableList = c42348K4b4.A0W.A01;
        if (immutableList != null && !immutableList.isEmpty() && ((Layer) c42348K4b4.A0W.A01.get(0)).A0G) {
            c42041JuR.A0D.setVisibility(zA1W ? 0 : 8);
        }
        GuidelinesOverlayView guidelinesOverlayView = c42041JuR.A0c;
        guidelinesOverlayView.A01 = z3;
        guidelinesOverlayView.setVisibility(z5 ? 0 : 8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean A0J(C42041JuR c42041JuR) {
        switch (c42041JuR.A0s.ordinal()) {
            case 2:
            case 3:
                if (c42041JuR.A0o.A0S()) {
                    c42041JuR.A0o.A0L();
                    return true;
                }
                return false;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 16:
            case 17:
                c42041JuR.A0h();
                return true;
            case 8:
            case 13:
            case 14:
            case 15:
            case 24:
            default:
                return false;
            case 18:
            case 20:
                return true;
            case 19:
                if (c42041JuR.A14()) {
                    return false;
                }
                c42041JuR.A0h();
                return true;
            case 21:
                if (c42041JuR.A0o.A0R()) {
                    c42041JuR.A0o.A0K();
                    return true;
                }
                return false;
            case 22:
                if (c42041JuR.A0o.A0O()) {
                    C42348K4b c42348K4b = c42041JuR.A0o;
                    if (c42348K4b.A0O()) {
                        ((C38787IZp) C42348K4b.A08(c42348K4b, 0)).A0Q(false);
                        return true;
                    }
                    return true;
                }
                return false;
            case 23:
                if (c42041JuR.A0o.A0Q()) {
                    C42348K4b c42348K4b2 = c42041JuR.A0o;
                    if (c42348K4b2.A0Q()) {
                        ((C38786IZo) C42348K4b.A08(c42348K4b2, 0)).A0Q(false, false);
                        return true;
                    }
                    return true;
                }
                return false;
            case 25:
                if (c42041JuR.A0o.A0P()) {
                    C42348K4b c42348K4b3 = c42041JuR.A0o;
                    if (c42348K4b3.A0P()) {
                        C38788IZq.A00((C38788IZq) C42348K4b.A08(c42348K4b3, 0), C0RG.A01);
                    }
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0K(C42041JuR c42041JuR) {
        if (c42041JuR.A0S != null) {
            FbUserSession fbUserSession = c42041JuR.A0G;
            J7G j7g = (J7G) C1C7.A04(fbUserSession, 101167);
            C6HV c6hv = c42041JuR.A0e;
            if (!j7g.A00(fbUserSession, c6hv)) {
                C81463qK c81463qK = c42041JuR.A0b;
                if (c81463qK.A0C(c6hv) && C18N.A1X(C81463qK.A00(c81463qK), 2342157112320729195L)) {
                    C42349K4c c42349K4c = c42041JuR.A0S.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    if (!c42349K4c.A1D.A1S().contains(EnumC84593wU.A0F) && !c42041JuR.A0S.A00.A1D.A1S().contains(EnumC84593wU.A0G)) {
                        JVU jvu = c42041JuR.A0S;
                        if (jvu != null) {
                            C42349K4c c42349K4c2 = jvu.A00;
                            if (c42349K4c2.A1L.A0Q.A0S != C0RG.A0C || !c42349K4c2.A1D.A1S().contains(EnumC84593wU.A0W)) {
                                if (c6hv != C6HV.A0C && c42041JuR.A0S.A00.A1L.A0Q.A0S != C0RG.A00) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0L(C42041JuR c42041JuR) {
        C39191IiG c39191IiG;
        C39192IiH c39192IiH = c42041JuR.A0m;
        if ((c39192IiH == null || !c39192IiH.A0W()) && A00(c42041JuR) <= 0 && (((c39191IiG = c42041JuR.A0l) == null || !c39191IiG.A0W()) && !c42041JuR.A11())) {
            JVU jvu = c42041JuR.A0S;
            if (jvu != null) {
                C42349K4c c42349K4c = jvu.A00;
                CallerContext callerContext = C42349K4c.A1j;
                if (!c42349K4c.A1L.A0Q.A0X) {
                    if (A02(c42041JuR) == null) {
                        if (!C18N.A1V(C1DO.A0A, AbstractC93734aB.A0o(c42041JuR.A0G, 0), 72341328168950556L) || !c42041JuR.A12()) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean A0M(C42041JuR c42041JuR) {
        if (c42041JuR.A0S == null) {
            return false;
        }
        FbUserSession fbUserSession = c42041JuR.A0G;
        if (((J7G) C1C7.A04(fbUserSession, 101167)).A00(fbUserSession, c42041JuR.A0e) || !A0K(c42041JuR)) {
            return false;
        }
        C42349K4c c42349K4c = c42041JuR.A0S.A00;
        CallerContext callerContext = C42349K4c.A1j;
        return !(KDC.A00(c42349K4c) ^ true) || c42041JuR.A0S.A00() == C6HZ.A06 || c42041JuR.A0S.A00() == C6HZ.A03;
    }

    public static boolean A0N(C42041JuR c42041JuR) {
        c42041JuR.A0K.get();
        JVU jvu = c42041JuR.A0S;
        if (jvu != null) {
            C42349K4c c42349K4c = jvu.A00;
            CallerContext callerContext = C42349K4c.A1j;
            int iB5O = c42349K4c.A1L.A0S.A06.B5O();
            if (iB5O != 1 && iB5O != 2 && (!KDC.A00(jvu.A00)) && c42041JuR.A0S.A00() == C6HZ.A02) {
                return true;
            }
        }
        return false;
    }

    public C2D2 A0O(int i, int i2, int i3) {
        C41879Jqz c41879Jqz = this.A0k;
        CanvasEditorView canvasEditorView = this.A0a;
        ViewGroup viewGroup = this.A0F;
        C37229Hkt c37229HktA01 = A01();
        J6J j6j = new J6J();
        j6j.A06 = C18N.A0g();
        j6j.A04 = null;
        j6j.A03 = null;
        j6j.A02 = i;
        j6j.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        j6j.A05 = this.A0h;
        j6j.A01 = i3;
        return c41879Jqz.A02(canvasEditorView, c37229HktA01, viewGroup, new JUD(j6j));
    }

    public C2D2 A0P(View view) {
        C41879Jqz c41879Jqz = this.A0k;
        CanvasEditorView canvasEditorView = this.A0a;
        ViewGroup viewGroup = this.A0F;
        C37229Hkt c37229HktA01 = A01();
        J6J j6jA03 = A03(view, this);
        j6jA03.A07 = true;
        return c41879Jqz.A02(canvasEditorView, c37229HktA01, viewGroup, new JUD(j6jA03));
    }

    public C2D2 A0Q(View view) {
        C4GG it = this.A0n.A03(PhotoLayer.class).iterator();
        while (it.hasNext()) {
            PhotoLayer photoLayer = (PhotoLayer) AbstractC36435HSq.A0w(it);
            if (photoLayer.A08 == null) {
                photoLayer.A03(false);
            } else {
                photoLayer.A0A = false;
                ((C38795IaA) this.A0o.A0I(photoLayer)).A0K();
            }
        }
        return this.A0k.A02(this.A0a, A01(), this.A0F, new JUD(A03(view, this)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 A0R(C2D2 c2d2, Boolean bool) {
        View viewBNo;
        if (bool.booleanValue()) {
            CanvasEditorView canvasEditorView = this.A0a;
            viewBNo = canvasEditorView.A0V() != null ? canvasEditorView.A0V().BNo() : this.A0a;
        }
        C41879Jqz c41879Jqz = this.A0k;
        ViewGroup viewGroup = this.A0F;
        C37229Hkt c37229HktA01 = A01();
        J6J j6j = new J6J();
        j6j.A06 = false;
        Preconditions.checkNotNull(c2d2);
        j6j.A04 = c2d2.A07();
        j6j.A03 = null;
        j6j.A02 = 0;
        j6j.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        j6j.A05 = this.A0h;
        j6j.A06 = bool;
        return c41879Jqz.A02(viewBNo, c37229HktA01, viewGroup, new JUD(j6j));
    }

    public CompositionInfo A0S() {
        C39191IiG c39191IiG = this.A0l;
        if (c39191IiG == null) {
            return null;
        }
        Integer num = C0RG.A0u;
        Integer num2 = C0RG.A0N;
        String strA00 = JEL.A00(C0RG.A0Y);
        EnumMap enumMap = c39191IiG.A02;
        Object obj = enumMap.get(EnumC39885IwU.BRIGHTNESS);
        if (obj == null) {
            obj = 0;
        }
        int iA01 = AnonymousClass001.A01(obj);
        Object obj2 = enumMap.get(EnumC39885IwU.CONTRAST);
        if (obj2 == null) {
            obj2 = 0;
        }
        int iA012 = AnonymousClass001.A01(obj2);
        Object obj3 = enumMap.get(EnumC39885IwU.SATURATION);
        if (obj3 == null) {
            obj3 = 0;
        }
        int iA013 = AnonymousClass001.A01(obj3);
        Object obj4 = enumMap.get(EnumC39885IwU.TEMPERATURE);
        if (obj4 == null) {
            obj4 = 0;
        }
        return new CompositionInfo(num, num2, strA00, null, null, null, null, null, null, null, -1, iA01, iA012, iA013, AnonymousClass001.A01(obj4), 0, -1, -1, -2, 0, -1);
    }

    public MusicData A0T() {
        if (A02(this) != null) {
            return A02(this).A04;
        }
        return null;
    }

    public ImmutableList A0U() {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < A00(this); i++) {
            Layer layerA01 = this.A0n.A01(i);
            if (layerA01 instanceof ImageLayer) {
                ImageLayer imageLayer = (ImageLayer) layerA01;
                if (imageLayer.A01) {
                    builder.add((Object) imageLayer);
                }
            }
        }
        return builder.build();
    }

    public ImmutableList A0V() {
        C38792Ia7 c38792Ia7;
        MediaOverlayLayer mediaOverlayLayer;
        String str;
        C40224J5n c40224J5n;
        MontageFeedbackOverlay montageFeedbackOverlay;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int iA00 = A00(this);
        for (int i = 0; i < iA00; i++) {
            Layer layerA01 = this.A0n.A01(i);
            if (layerA01 instanceof InteractiveStickerLayer) {
                InteractiveStickerLayer interactiveStickerLayer = (InteractiveStickerLayer) layerA01;
                if (interactiveStickerLayer instanceof InteractivePollStickerLayer) {
                    montageFeedbackOverlay = new MontageFeedbackOverlay(((InteractivePollStickerLayer) interactiveStickerLayer).A00);
                } else if (interactiveStickerLayer instanceof InteractiveMusicStickerLayer) {
                    InteractiveMusicStickerLayer interactiveMusicStickerLayer = (InteractiveMusicStickerLayer) interactiveStickerLayer;
                    if (interactiveMusicStickerLayer.A0B() != null) {
                        montageFeedbackOverlay = new MontageFeedbackOverlay(interactiveMusicStickerLayer.A0B());
                    }
                } else if (interactiveStickerLayer instanceof InteractiveMentionStickerLayer) {
                    MontageTagSticker montageTagSticker = ((InteractiveMentionStickerLayer) interactiveStickerLayer).A00;
                    if (montageTagSticker != null) {
                        montageFeedbackOverlay = new MontageFeedbackOverlay(montageTagSticker);
                    }
                } else {
                    MontageAddYoursSticker montageAddYoursSticker = ((InteractiveAddYoursStickerLayer) interactiveStickerLayer).A00;
                    if (montageAddYoursSticker != null) {
                        montageFeedbackOverlay = new MontageFeedbackOverlay(montageAddYoursSticker);
                    }
                }
                builderA0x.add((Object) montageFeedbackOverlay);
            } else if (layerA01 instanceof TextLayer) {
                C42348K4b c42348K4b = this.A0o;
                if (c42348K4b.A0I(layerA01) != null && (c40224J5n = ((C38806IaL) c42348K4b.A0I(layerA01)).A08) != null) {
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    LayerEditText layerEditText = c40224J5n.A01;
                    Editable text = layerEditText.getText();
                    C42161Jyg[] c42161JygArr = (C42161Jyg[]) text.getSpans(0, text.length(), C42161Jyg.class);
                    View viewA0F = AbstractC36439HSu.A0F(layerEditText);
                    if (viewA0F != null) {
                        for (C42161Jyg c42161Jyg : c42161JygArr) {
                            Rect rect = c42161Jyg.A01;
                            C40661JNd c40661JNd = c40224J5n.A03;
                            RectF rectFA00 = c40661JNd.A00.A09.A00();
                            float fA04 = (AbstractC36435HSq.A04(viewA0F) - rectFA00.width()) / 2.0f;
                            float fA01 = AbstractC36440HSv.A01(rectFA00, viewA0F);
                            C40661JNd c40661JNd2 = c40224J5n.A03;
                            float fA09 = c40661JNd2.A00.A09();
                            C38806IaL c38806IaL = c40661JNd2.A00;
                            float fA0A = c38806IaL.A0A();
                            float fA08 = c38806IaL.A08();
                            LayerEditText layerEditText2 = c40224J5n.A01;
                            float x = layerEditText2.getX() + (AbstractC36435HSq.A04(layerEditText2) / 2.0f);
                            float y = layerEditText2.getY() + AbstractC36436HSr.A02(layerEditText2);
                            float fA042 = (x - ((AbstractC36435HSq.A04(layerEditText2) * fA09) / 2.0f)) + (layerEditText2.getPaddingLeft() * fA09) + (rect.left * fA09);
                            float fA05 = (y - ((AbstractC36435HSq.A05(layerEditText2) * fA0A) / 2.0f)) + (layerEditText2.getPaddingTop() * fA0A) + (rect.top * fA0A);
                            PointF pointFA00 = JER.A00(JER.A00(AbstractC36435HSq.A0X(fA042, fA05), AbstractC36435HSq.A0X(x, y), fA08), AbstractC36435HSq.A0X(((AbstractC36435HSq.A03(rect) * fA09) / 2.0f) + fA042, ((rect.height() * fA0A) / 2.0f) + fA05), -fA08);
                            float fWidth = (pointFA00.x - fA04) / rectFA00.width();
                            float fHeight = (pointFA00.y - fA01) / rectFA00.height();
                            float fA03 = AbstractC36435HSq.A03(rect);
                            C38806IaL c38806IaL2 = c40661JNd.A00;
                            float fA092 = (fA03 * c38806IaL2.A09()) / rectFA00.width();
                            float fHeight2 = (rect.height() * c38806IaL2.A0A()) / rectFA00.height();
                            MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder montageStickerOverlayBoundsBuilder = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder();
                            montageStickerOverlayBoundsBuilder.A00 = fWidth;
                            montageStickerOverlayBoundsBuilder.A01 = fHeight;
                            montageStickerOverlayBoundsBuilder.A04 = fA092;
                            montageStickerOverlayBoundsBuilder.A02 = fHeight2;
                            montageStickerOverlayBoundsBuilder.A03 = c38806IaL2.A08();
                            MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = montageStickerOverlayBoundsBuilder.A00();
                            GAt gAt = new GAt();
                            gAt.A00(montageStickerOverlayBoundsA00);
                            String str2 = c42161Jyg.A03.A17;
                            gAt.A02 = str2;
                            C2N6.A07(str2, "tagId");
                            gAt.A03 = "PEOPLE";
                            builderA0x2.add((Object) new MontageFeedbackOverlay(new MontageTagSticker(gAt)));
                        }
                    }
                    ImmutableList immutableListBuild = builderA0x2.build();
                    if (immutableListBuild != null) {
                        builderA0x.addAll(immutableListBuild);
                    }
                }
            }
        }
        if (C6HW.A07(this.A0e) && (c38792Ia7 = this.A0o.A0U) != null && (str = (mediaOverlayLayer = c38792Ia7.A01).A01) != null) {
            GL9 gl9 = new GL9();
            gl9.A06 = str;
            gl9.A02(FKS.A03);
            RectF rectFA002 = c38792Ia7.A02.A00();
            float fWidth2 = rectFA002.width();
            float fHeight3 = rectFA002.height();
            View view = c38792Ia7.A05;
            float fA02 = AbstractC36440HSv.A02(view, c38792Ia7);
            float fA032 = AbstractC36440HSv.A03(view, c38792Ia7);
            gl9.A02 = new MontageStickerOverlayBounds((((fWidth2 - fA02) / 2.0f) + c38792Ia7.A0B()) / fWidth2, (((fHeight3 - fA032) / 2.0f) + c38792Ia7.A0C()) / fHeight3, fA02 / fWidth2, fA032 / fHeight3, c38792Ia7.A08());
            gl9.A03 = mediaOverlayLayer.A00;
            builderA0x.add((Object) new MontageFeedbackOverlay(new MontageReshareContentSticker(gl9)));
        }
        return builderA0x.build();
    }

    public Integer A0W() {
        return (this.A0V == null || !A0N(this)) ? A0K(this) ? C0RG.A0C : C0RG.A0u : C0RG.A00;
    }

    public void A0X() {
        this.A0n.A04();
        C39192IiH c39192IiH = this.A0m;
        if (c39192IiH != null) {
            c39192IiH.A0U();
        }
        C39191IiG c39191IiG = this.A0l;
        if (c39191IiG != null) {
            c39191IiG.A0U();
        }
        if (A05(this) != null) {
            A05(this).A06.A09(1.0f);
        }
    }

    public void A0Y() {
        C40994JaO c40994JaO = this.A0n;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c40994JaO.A06.iterator();
        while (it.hasNext()) {
            Layer layerA0w = AbstractC36435HSq.A0w(it);
            if (!(layerA0w instanceof InteractiveStickerLayer) && layerA0w.A06 != null) {
                arrayListA0t.add(layerA0w);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            c40994JaO.A06(AbstractC36435HSq.A0w(it2));
        }
    }

    public void A0Z() {
        CircularArtPickerView circularArtPickerView = this.A0V;
        if (circularArtPickerView != null) {
            circularArtPickerView.setVisibility(8);
        }
    }

    public void A0a() {
        if (A0z()) {
            AbstractC1072652a.A01(this.A0a);
            C41707JmA c41707JmA = this.A0U;
            if (c41707JmA != null) {
                c41707JmA.A01();
            }
        }
    }

    public void A0b() {
        JAX jax;
        MusicData musicData;
        if (A02(this) == null || (musicData = (jax = this.A0Q.A00).A03) == null) {
            return;
        }
        jax.A05 = Integer.valueOf(NotesMusicGrootComponent$Companion.A00(jax.A04, String.valueOf(musicData.A01)));
        J56 j56 = jax.A02;
        if (j56 != null) {
            Timer timer = j56.A03;
            if (timer != null) {
                timer.cancel();
            }
            j56.A03 = null;
        }
    }

    public void A0c() {
        CanvasEditorView canvasEditorView = this.A0a;
        if ((canvasEditorView.A0I ? canvasEditorView.A05 : canvasEditorView.A04) == null || canvasEditorView.A0W() == null) {
            return;
        }
        AbstractC36439HSu.A1A(canvasEditorView);
        canvasEditorView.A0W().DDD();
    }

    public void A0d() {
        if (A02(this) != null) {
            J24 j24 = this.A0Q;
            A02(this);
            j24.A00.A01();
        }
        this.A0f.A01.A00.D60(null);
        JYV jyv = this.A0T;
        if (jyv != null) {
            jyv.A02(null, 0L, 0L);
            this.A0T.A01(this.A0s);
        }
        this.A0o.A0J();
    }

    public void A0e() {
        C41801Jno c41801Jno = this.A0R;
        if (c41801Jno != null) {
            c41801Jno.A0J = false;
            c41801Jno.A0G.A01().setVisibility(4);
            this.A0R.A06(this.A0G);
            this.A0R = null;
        }
    }

    public void A0f() {
        MusicStickerPickerUiState musicStickerPickerUiStateA02 = A02(this);
        if (musicStickerPickerUiStateA02 != null) {
            J24 j24 = this.A0Q;
            FbUserSession fbUserSession = this.A0G;
            Context context = this.A0A;
            MusicData musicData = musicStickerPickerUiStateA02.A04;
            long j = musicStickerPickerUiStateA02.A01;
            long j2 = musicStickerPickerUiStateA02.A00;
            boolean z = !A13();
            AbstractC93764aE.A13(fbUserSession, context, musicData);
            j24.A00.A02(fbUserSession, musicData, j, j2, z);
        }
    }

    public void A0g() {
        CanvasEditorView canvasEditorView = this.A0a;
        if ((canvasEditorView.A0I ? canvasEditorView.A05 : canvasEditorView.A04) != null) {
            C41801Jno c41801Jno = this.A0R;
            int i = c41801Jno != null ? c41801Jno.A00 : 0;
            if (canvasEditorView.A0W() != null) {
                canvasEditorView.A0W().Bcv(i);
            }
        }
    }

    public void A0h() {
        if (!A0z()) {
            A0H(this, EnumC39851Ivw.A0I);
            return;
        }
        AbstractC1072652a.A01(this.A0a);
        C41707JmA c41707JmA = this.A0U;
        if (c41707JmA != null) {
            c41707JmA.A01();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0i() {
        int i;
        CanvasEditorView canvasEditorView = this.A0a;
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(canvasEditorView.A0Q)).A04(AbstractC93734aB.A0B(canvasEditorView));
        c23061AwOA04.A0M(2132025358);
        C40649JMr c40649JMr = canvasEditorView.A07;
        if (c40649JMr != null) {
            C42349K4c c42349K4c = c40649JMr.A00;
            Integer num = c42349K4c.A1L.A0Q.A0S;
            C6HZ c6hzA04 = c42349K4c.A1G.A04();
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                i = 2132025354;
                if (c6hzA04 == C6HZ.A02) {
                    i = 2132025353;
                }
            } else if (iIntValue == 2) {
                i = 2132025356;
                if (c6hzA04 == C6HZ.A02) {
                    i = 2132025355;
                }
            } else {
                i = 2132025352;
            }
        }
        c23061AwOA04.A05(i);
        c23061AwOA04.A0B(DialogInterfaceOnClickListenerC42090JvJ.A00, 2132025357);
        c23061AwOA04.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(canvasEditorView, 16), 2132025351);
        c23061AwOA04.A0L();
        c23061AwOA04.A03();
    }

    public void A0j() {
        EnumC39851Ivw enumC39851Ivw = this.A0s;
        EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A06;
        if (enumC39851Ivw == enumC39851Ivw2 || enumC39851Ivw == EnumC39851Ivw.A09 || enumC39851Ivw == EnumC39851Ivw.A08) {
            A0H(this, EnumC39851Ivw.A0I);
        } else {
            A0G(this, enumC39851Ivw2);
        }
    }

    public void A0k() {
        EnumC39851Ivw enumC39851Ivw = this.A0s;
        EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0O;
        if (enumC39851Ivw == enumC39851Ivw2) {
            A0H(this, EnumC39851Ivw.A0I);
        } else {
            A0G(this, enumC39851Ivw2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0l(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        EnumC39851Ivw enumC39851Ivw = this.A0t;
        EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0Q;
        if (enumC39851Ivw != enumC39851Ivw2) {
            z = this.A0s == enumC39851Ivw2;
        }
        EnumC39851Ivw enumC39851Ivw3 = EnumC39851Ivw.A0M;
        if (enumC39851Ivw != enumC39851Ivw3) {
            z2 = this.A0s == enumC39851Ivw3;
        }
        EnumC39851Ivw enumC39851Ivw4 = EnumC39851Ivw.A0K;
        if (enumC39851Ivw != enumC39851Ivw4) {
            z3 = this.A0s == enumC39851Ivw4;
        }
        boolean z4 = !(z || z2 || z3);
        if (i == this.A0o.A0H() && i2 == this.A0o.A0G()) {
            this.A0o.A0M(i, i2);
            return;
        }
        C42348K4b c42348K4b = this.A0o;
        c42348K4b.A0W.A03.A02(c42348K4b.A0Z);
        this.A0o.A0M(i, i2);
        C42348K4b c42348K4b2 = this.A0o;
        if (z4) {
            c42348K4b2.A0N(this.A0G);
        } else {
            c42348K4b2.A0W.A03.A01(c42348K4b2.A0Z);
        }
    }

    public void A0m(Uri uri, EFY efy, int i, boolean z) throws FileNotFoundException {
        if (uri != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.A0a.getContext().getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null || !assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor().valid()) {
                    return;
                }
                A09(uri, this, efy, i, z);
                A0G(this, EnumC39851Ivw.A0T);
            } catch (FileNotFoundException unused) {
            }
        }
    }

    public void A0n(EnumC39923Ix6 enumC39923Ix6) {
        this.A13 = enumC39923Ix6;
        CircularArtPickerView circularArtPickerView = this.A0V;
        if (circularArtPickerView != null) {
            int iA0K = AbstractC36437HSs.A0K(enumC39923Ix6);
            circularArtPickerView.A0h.A07(iA0K - (circularArtPickerView.A0d != null ? AbstractC36437HSs.A0K(r0) : 0));
            C37523HsI c37523HsI = circularArtPickerView.A0F;
            if (c37523HsI != null) {
                c37523HsI.A07 = enumC39923Ix6;
            }
            C41865Jql c41865Jql = circularArtPickerView.A0E;
            if (c41865Jql != null) {
                int iA0K2 = AbstractC36437HSs.A0K(enumC39923Ix6);
                c41865Jql.A0K.A07(iA0K2 - (c41865Jql.A0C != null ? AbstractC36437HSs.A0K(r0) : 0));
                c41865Jql.A0H.A01 = enumC39923Ix6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0o(J60 j60) {
        IZJ izj;
        TextStylesLayout textStylesLayout = this.A0p;
        if (textStylesLayout != null) {
            textStylesLayout.A0H(j60);
            TextStylesLayout textStylesLayout2 = this.A0p;
            textStylesLayout2.A04 = this.A0S.A00() == C6HZ.A06 ? (C40784JSd) j60.A05.get(0) : null;
            TextStylesLayout.A02(textStylesLayout2);
        }
        if (this.A0T != null && this.A0S.A00() == C6HZ.A06) {
            C42349K4c c42349K4c = this.A0T.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1H = j60;
            InterfaceC44639Kzy interfaceC44639KzyA03 = c42349K4c.A1G.A03();
            if (interfaceC44639KzyA03 instanceof C37790HxW) {
                C42016Jtr c42016Jtr = c42349K4c.A18;
                IZU izu = c42016Jtr.A06;
                if (izu != null && (izj = izu.A09) != null) {
                    MontageBackgroundColor montageBackgroundColor = ((C41685Jlm) izj.A03.get()).A01;
                    IZJ.A01(izj, montageBackgroundColor);
                    InterfaceC44639Kzy interfaceC44639KzyA032 = izj.A06.A00.A09.A00.A1G.A03();
                    if (interfaceC44639KzyA032 instanceof C37790HxW) {
                        ((C37790HxW) interfaceC44639KzyA032).A1Y(montageBackgroundColor);
                    }
                }
                CanvasOverlayWritingPrompt canvasOverlayWritingPrompt = c42016Jtr.A08;
                if (canvasOverlayWritingPrompt != null) {
                    FbUserSession fbUserSession = c42016Jtr.A00;
                    FontAsset fontAsset = j60.A04;
                    if (canvasOverlayWritingPrompt.A03 != null && fontAsset != null) {
                        ListenableFuture listenableFutureA00 = ((C122315pN) canvasOverlayWritingPrompt.A00.get()).A00(fbUserSession, fontAsset);
                        canvasOverlayWritingPrompt.A04 = listenableFutureA00;
                        C1E6.A0C(canvasOverlayWritingPrompt.A01, KJX.A01(canvasOverlayWritingPrompt, 9), listenableFutureA00);
                    }
                }
                C37790HxW c37790HxW = (C37790HxW) interfaceC44639KzyA03;
                c37790HxW.A1Y(((C41685Jlm) C273418w.A0D(c37790HxW.A06)).A01);
            }
        }
        A0E(this, (C40784JSd) j60.A05.get(0), j60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0p(ArtItem artItem, CompositionInfo compositionInfo, String str, boolean z) {
        ArtItem artItem2;
        AbstractC42001JtZ abstractC42001JtZA06;
        boolean z2;
        Layer interactivePollStickerLayer;
        Layer layer;
        C41718JmO c41718JmO;
        Integer num;
        Layer layer2;
        ArtItem artItem3;
        Layer layer3;
        CompositionInfo compositionInfo2 = compositionInfo;
        Sticker sticker = artItem.A05;
        if (sticker == null) {
            if (artItem.A06 != null) {
                JYV jyv = this.A0T;
                if (jyv != null) {
                    C42349K4c c42349K4c = jyv.A00;
                    boolean zA00 = KDC.A00(c42349K4c);
                    CallerContext callerContext = C42349K4c.A1j;
                    C42349K4c.A0M(c42349K4c, zA00, KDC.A00(c42349K4c) && c42349K4c.A11.A0s == EnumC39851Ivw.A05);
                    c42349K4c.A11.A0Y();
                }
                C41718JmO c41718JmO2 = this.A0i;
                c41718JmO2.A01();
                C4GG it = artItem.A06.iterator();
                while (it.hasNext()) {
                    ArtAsset artAsset = (ArtAsset) it.next();
                    c41718JmO2.A01++;
                    Layer layerA03 = this.A0j.A03(artAsset, artItem, C0RG.A00);
                    layerA03.A0I = false;
                    boolean z3 = layerA03 instanceof TextLayer;
                    if (z3) {
                        TextLayer textLayer = (TextLayer) layerA03;
                        int length = textLayer.A0A.length();
                        int i = textLayer.A04;
                        Integer num2 = compositionInfo2.A0B;
                        Integer num3 = compositionInfo2.A0C;
                        int i2 = compositionInfo2.A00;
                        String str2 = compositionInfo2.A0L;
                        String str3 = compositionInfo2.A0J;
                        String str4 = compositionInfo2.A0D;
                        String str5 = compositionInfo2.A0G;
                        String str6 = compositionInfo2.A0K;
                        String str7 = compositionInfo2.A0H;
                        int i3 = compositionInfo2.A08;
                        int i4 = compositionInfo2.A01;
                        int i5 = compositionInfo2.A02;
                        int i6 = compositionInfo2.A03;
                        int i7 = compositionInfo2.A04;
                        Preconditions.checkArgument(AnonymousClass001.A1N(i));
                        Preconditions.checkArgument(C18O.A1S(length));
                        compositionInfo2 = new CompositionInfo(num2, num3, str4, null, null, str5, str7, str3, str6, str2, i2, i4, i5, i6, i7, 0, -1, -1, i3, i, length);
                    }
                    layerA03.A07 = compositionInfo2;
                    InterfaceC44303KuO interfaceC44303KuO = this.A0q;
                    C24750yX.A0G(interfaceC44303KuO, 0);
                    layerA03.A0K.A01(interfaceC44303KuO);
                    this.A0n.A05(layerA03);
                    if (this.A0r != null && z3 && ((TextLayer) layerA03).A0A.toString().trim().equals(this.A0r.A0A.toString().trim())) {
                        this.A0n.A06(this.A0r);
                        this.A0r = null;
                    }
                }
                c41718JmO2.A02();
                A0H(this, z ? EnumC39851Ivw.A03 : EnumC39851Ivw.A0I);
                return;
            }
            if (artItem.A03 != null) {
                for (int i8 = 0; i8 < A00(this); i8++) {
                    Layer layerA01 = this.A0n.A01(i8);
                    if ((layerA01 instanceof SmartStickerLayer) && (artItem3 = layerA01.A06) != null) {
                        EnumC39878IwN enumC39878IwN = artItem3.A03;
                        EnumC39878IwN enumC39878IwN2 = artItem.A03;
                        if (enumC39878IwN == enumC39878IwN2) {
                            if (enumC39878IwN2 == EnumC39878IwN.LOCATION) {
                                LocationSmartStickerLayer locationSmartStickerLayer = (LocationSmartStickerLayer) layerA01;
                                locationSmartStickerLayer.A01 = str;
                                layer3 = locationSmartStickerLayer;
                            } else {
                                layer3 = layerA01;
                            }
                            C41734Jmf.A00(layer3, EnumC39740Iu9.INFO_UPDATE);
                            C42348K4b c42348K4b = this.A0o;
                            AbstractC42001JtZ abstractC42001JtZA062 = C42348K4b.A06(c42348K4b, layerA01);
                            if (abstractC42001JtZA062 != null) {
                                c42348K4b.A0C.bringChildToFront(abstractC42001JtZA062.A05);
                                return;
                            }
                            return;
                        }
                    }
                }
                Layer layerA02 = this.A0j.A02(artItem, AbstractC36435HSq.A0J(this.A0B, C01882._name_removed__res_0x7f190014));
                if (layerA02 == null) {
                    return;
                }
                boolean z4 = layerA02 instanceof LocationSmartStickerLayer;
                layer2 = layerA02;
                if (z4) {
                    LocationSmartStickerLayer locationSmartStickerLayer2 = (LocationSmartStickerLayer) layerA02;
                    locationSmartStickerLayer2.A01 = str;
                    C41734Jmf.A00(locationSmartStickerLayer2, EnumC39740Iu9.INFO_UPDATE);
                    layer2 = layerA02;
                }
            } else {
                C40763JRi c40763JRi = artItem.A02;
                if (c40763JRi != null) {
                    ImmutableList immutableList = c40763JRi.A01;
                    if (immutableList != null && immutableList.size() == 1 && ((FZN) immutableList.get(0)).A03) {
                        FZN fzn = (FZN) immutableList.get(0);
                        C5VS c5vsA00 = C5VS.A00();
                        Uri uri = fzn.A02;
                        c5vsA00.A03(uri);
                        c5vsA00.A07(C5VO.A03);
                        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                        float f = fzn.A01;
                        CanvasEditorView canvasEditorView = this.A0a;
                        float fA03 = AbstractC36436HSr.A03(canvasEditorView, f);
                        float f2 = fzn.A00;
                        float fA04 = AbstractC36436HSr.A04(canvasEditorView, f2);
                        EnumC39770Iud enumC39770Iud = EnumC39770Iud.CENTER;
                        FKQ fkq = FKQ.CENTER;
                        FKR fkr = FKR.CENTER;
                        Layer imageLayer = new ImageLayer(artItem, new C40823JTz(enumC39770Iud, fkq, fkr, fA03, fA04, 0.0f, 0.0f), new C40823JTz(enumC39770Iud, fkq, fkr, AbstractC36436HSr.A03(canvasEditorView, f), AbstractC36436HSr.A04(canvasEditorView, f2), 0.0f, 0.0f), mediaResourceA0p.A0G.toString(), null, 0.0f, 1.0f, false, true, false);
                        Integer num4 = C0RG.A0u;
                        String string = uri.toString();
                        JVU jvu = this.A0S;
                        if (jvu == null) {
                            num = C0RG.A0N;
                        } else {
                            C42349K4c c42349K4c2 = jvu.A00;
                            CallerContext callerContext2 = C42349K4c.A1j;
                            num = KDC.A00(c42349K4c2) ? C0RG.A01 : C0RG.A00;
                        }
                        imageLayer.A07 = new CompositionInfo(num4, num, string, null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
                        imageLayer.A0J = true;
                        layer = imageLayer;
                    } else {
                        MontageStickerLayer montageStickerLayer = new MontageStickerLayer();
                        montageStickerLayer.A00 = 0;
                        montageStickerLayer.A01 = c40763JRi;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        montageStickerLayer.A07 = compositionInfo2;
                        layer = montageStickerLayer;
                    }
                    InterfaceC44303KuO interfaceC44303KuO2 = this.A0q;
                    C24750yX.A0G(interfaceC44303KuO2, 0);
                    layer.A0K.A01(interfaceC44303KuO2);
                    c41718JmO = this.A0i;
                    c41718JmO.A01();
                    c41718JmO.A01++;
                    this.A0n.A05(layer);
                } else {
                    EnumC39884IwT enumC39884IwT = artItem.A01;
                    if (enumC39884IwT == null) {
                        return;
                    }
                    if (enumC39884IwT == EnumC39884IwT.POLL || enumC39884IwT == EnumC39884IwT.ADD_YOURS || enumC39884IwT == EnumC39884IwT.MUSIC) {
                        for (int i9 = 0; i9 < A00(this); i9++) {
                            Layer layerA012 = this.A0n.A01(i9);
                            if ((layerA012 instanceof InteractiveStickerLayer) && (artItem2 = layerA012.A06) != null && artItem2.A01 == artItem.A01) {
                                C42348K4b c42348K4b2 = this.A0o;
                                AbstractC42001JtZ abstractC42001JtZA063 = C42348K4b.A06(c42348K4b2, layerA012);
                                if (abstractC42001JtZA063 != null) {
                                    c42348K4b2.A0C.bringChildToFront(abstractC42001JtZA063.A05);
                                }
                                C42348K4b c42348K4b3 = this.A0o;
                                C40994JaO c40994JaO = c42348K4b3.A0W;
                                c40994JaO.A07(c40994JaO.A02(layerA012));
                                if (!layerA012.A0H || (abstractC42001JtZA06 = C42348K4b.A06(c42348K4b3, layerA012)) == null) {
                                    return;
                                }
                                abstractC42001JtZA06.A0E();
                                return;
                            }
                        }
                    }
                    C4c c4c = this.A0f.A01;
                    EnumC39884IwT enumC39884IwT2 = artItem.A01;
                    if (enumC39884IwT2 == null) {
                        return;
                    }
                    int iOrdinal = enumC39884IwT2.ordinal();
                    if (iOrdinal != 0) {
                        z2 = true;
                        if (iOrdinal == 1) {
                            EnumC39770Iud enumC39770Iud2 = EnumC39770Iud.CENTER;
                            FKQ fkq2 = FKQ.CENTER;
                            FKR fkr2 = FKR.CENTER;
                            interactivePollStickerLayer = new InteractiveMentionStickerLayer(artItem, new C40823JTz(enumC39770Iud2, fkq2, fkr2, 1.0f, 1.0f, 0.0f, 0.0f), new C40823JTz(enumC39770Iud2, fkq2, fkr2, 1.0f, 1.0f, 0.0f, 0.0f), null, 0.0f, 1.0f);
                        } else if (iOrdinal == 3) {
                            EnumC39770Iud enumC39770Iud3 = EnumC39770Iud.CENTER;
                            FKQ fkq3 = FKQ.CENTER;
                            FKR fkr3 = FKR.CENTER;
                            InteractiveAddYoursStickerLayer interactiveAddYoursStickerLayer = new InteractiveAddYoursStickerLayer(artItem, new C40823JTz(enumC39770Iud3, fkq3, fkr3, 1.0f, 1.0f, 0.0f, 0.0f), new C40823JTz(enumC39770Iud3, fkq3, fkr3, 1.0f, 1.0f, 0.0f, 0.0f), null, 0.0f, 1.0f);
                            interactiveAddYoursStickerLayer.A03(true);
                            MontageFeedbackOverlay montageFeedbackOverlay = artItem.A04;
                            layer2 = interactiveAddYoursStickerLayer;
                            if (montageFeedbackOverlay != null) {
                                interactiveAddYoursStickerLayer.A0H = false;
                                interactiveAddYoursStickerLayer.A0G = false;
                                interactiveAddYoursStickerLayer.A00 = montageFeedbackOverlay.A00;
                                layer2 = interactiveAddYoursStickerLayer;
                            }
                        } else {
                            if (iOrdinal != 2) {
                                return;
                            }
                            EnumC39770Iud enumC39770Iud4 = EnumC39770Iud.CENTER;
                            FKQ fkq4 = FKQ.CENTER;
                            FKR fkr4 = FKR.CENTER;
                            InteractiveMusicStickerLayer interactiveMusicStickerLayer = new InteractiveMusicStickerLayer(artItem, new C40823JTz(enumC39770Iud4, fkq4, fkr4, 1.0f, 1.0f, 0.0f, 0.0f), new C40823JTz(enumC39770Iud4, fkq4, fkr4, 1.0f, 1.0f, 0.0f, 0.0f), null, 0.0f, 1.0f);
                            interactiveMusicStickerLayer.A03(true);
                            interactiveMusicStickerLayer.A00 = c4c;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            layer2 = interactiveMusicStickerLayer;
                        }
                    } else {
                        EnumC39770Iud enumC39770Iud5 = EnumC39770Iud.CENTER;
                        FKQ fkq5 = FKQ.CENTER;
                        FKR fkr5 = FKR.CENTER;
                        z2 = true;
                        interactivePollStickerLayer = new InteractivePollStickerLayer(artItem, new C40823JTz(enumC39770Iud5, fkq5, fkr5, 1.0f, 1.0f, 0.0f, 0.0f), new C40823JTz(enumC39770Iud5, fkq5, fkr5, 1.0f, 1.0f, 0.0f, 0.0f), "poll", 0.0f, 1.0f);
                    }
                    interactivePollStickerLayer.A03(z2);
                    layer2 = interactivePollStickerLayer;
                }
            }
            layer2.A07 = compositionInfo2;
            this.A0n.A05(layer2);
            return;
        }
        c41718JmO = this.A0i;
        c41718JmO.A01();
        c41718JmO.A01++;
        StickerLayer stickerLayer = new StickerLayer();
        stickerLayer.A00 = sticker;
        stickerLayer.A07 = compositionInfo2;
        InterfaceC44303KuO interfaceC44303KuO3 = this.A0q;
        C24750yX.A0G(interfaceC44303KuO3, 0);
        stickerLayer.A0K.A01(interfaceC44303KuO3);
        this.A0n.A05(stickerLayer);
        A0H(this, !z ? EnumC39851Ivw.A0I : EnumC39851Ivw.A03);
        c41718JmO.A02();
    }

    public void A0q(MontageBackgroundColor montageBackgroundColor) {
        CanvasEditorView canvasEditorView = this.A0a;
        C24750yX.A0I(canvasEditorView, montageBackgroundColor);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, montageBackgroundColor.A01);
        gradientDrawable.setShape(0);
        canvasEditorView.setBackground(gradientDrawable);
        A0r(montageBackgroundColor);
    }

    public void A0r(MontageBackgroundColor montageBackgroundColor) {
        int[] iArr = montageBackgroundColor.A01;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                montageBackgroundColor = null;
                break;
            } else if (iArr[i] != 0) {
                break;
            } else {
                i++;
            }
        }
        this.A0h = montageBackgroundColor;
    }

    public void A0s(MusicData musicData, long j, long j2) {
        CL0 cl0;
        MontageStickerOverlayBounds montageStickerOverlayBounds;
        boolean z;
        C4c c4c = this.A0f.A01;
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) c4c.A01.getValue();
        if (musicStickerPickerUiState == null) {
            cl0 = CL0.A04;
            C24750yX.A0G(musicData, 2);
            montageStickerOverlayBounds = null;
            z = false;
        } else {
            cl0 = musicStickerPickerUiState.A03;
            montageStickerOverlayBounds = musicStickerPickerUiState.A02;
            z = musicStickerPickerUiState.A05;
        }
        c4c.A00.D60(new MusicStickerPickerUiState(montageStickerOverlayBounds, cl0, musicData, j, j2, z));
        J24 j24 = this.A0Q;
        FbUserSession fbUserSession = this.A0G;
        Context context = this.A0A;
        boolean z2 = !A13();
        AbstractC93764aE.A13(fbUserSession, context, musicData);
        j24.A00.A02(fbUserSession, musicData, j, j2, z2);
        JYV jyv = this.A0T;
        if (jyv != null) {
            jyv.A02(musicData, j, j2);
            this.A0T.A01(this.A0s);
        }
    }

    public void A0t(MediaResource mediaResource, EFY efy, int i, boolean z) throws FileNotFoundException {
        Uri uri = mediaResource.A0G;
        if (uri != null) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.A0a.getContext().getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null || !assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor().valid()) {
                    return;
                }
                A09(uri, this, efy, i, z);
                int i2 = mediaResource.A02;
                int i3 = mediaResource.A01;
                A08(i2, i3);
                C41801Jno c41801Jno = this.A0R;
                if (c41801Jno != null) {
                    c41801Jno.A07(this.A0G);
                    this.A0R.A04(i2, i3);
                    C41801Jno c41801Jno2 = this.A0R;
                    c41801Jno2.A0J = false;
                    c41801Jno2.A0G.A01().setVisibility(4);
                }
            } catch (FileNotFoundException unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00a4 A[Catch: Exception -> 0x00d9, all -> 0x00db, TryCatch #0 {Exception -> 0x00d9, blocks: (B:93:0x005f, B:95:0x0065, B:97:0x0069, B:98:0x0073, B:100:0x0079, B:102:0x0081, B:103:0x0085, B:104:0x008d, B:106:0x0093, B:108:0x00a0, B:110:0x00ae, B:112:0x00b4, B:113:0x00d5, B:109:0x00a4), top: B:132:0x005f, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v39, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0u(ImmutableList immutableList, boolean z) {
        ListenableFuture listenableFutureA02;
        if (this.A10 && !z) {
            return;
        }
        Context context = this.A0a.getContext();
        FbUserSession fbUserSession = this.A0G;
        HighlightsMomentData highlightsMomentData = this.A0O;
        JKQ jkq = (JKQ) C1Y5.A00("com_facebook_messaging_media_editing_plugins_interfaces_defaultlayers_MediaEditingDefaultLayersPreprocessorInterfaceSpec", "All", new Object[]{context, fbUserSession, immutableList, highlightsMomentData != null ? highlightsMomentData.A0F : null});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Executor executorA17 = ECH.A17();
        JUM jum = jkq.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = jum.A05;
        c1ye.A05("messaging.media.editing.defaultlayers.MediaEditingDefaultLayersPreprocessorInterfaceSpec", "preprocessAsync");
        try {
            int i = jum.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(JUM.A00(jum) ? 1 : 0);
                jum.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (JUM.A00(jum)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.highlightstab.xsharelibraries.creation.mediaediting.defaultlayers.preprocessor.HTMomentsMediaEditingDefaultLayersPreprocessorImplementation", "preprocessAsync");
                try {
                    try {
                        HTMomentsMediaEditingDefaultLayersPreprocessorImplementation hTMomentsMediaEditingDefaultLayersPreprocessorImplementation = jum.A04;
                        AnonymousClass636 anonymousClass636 = hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A02;
                        if (anonymousClass636 == null || anonymousClass636 == AnonymousClass636.A09) {
                            ListenableFuture listenableFutureA09 = C1E6.A09(C0Es.A00);
                            C24750yX.A0C(listenableFutureA09);
                            listenableFutureA02 = listenableFutureA09;
                            arrayListA0u.add(listenableFutureA02);
                        } else {
                            List list = hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A03;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : list) {
                                if (obj instanceof TextLayer) {
                                    arrayListA0t.add(obj);
                                }
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj2 : arrayListA0t) {
                                if (((TextLayer) obj2).A04()) {
                                    arrayListA0t2.add(obj2);
                                }
                            }
                            if (!arrayListA0t2.isEmpty()) {
                                listenableFutureA02 = C5L7.A02(AbstractC22356AkH.A11(new C22378Ake(arrayListA0t2, AbstractC29061Hl.A02(hTMomentsMediaEditingDefaultLayersPreprocessorImplementation.A01, 82701), hTMomentsMediaEditingDefaultLayersPreprocessorImplementation, (InterfaceC09350Kg) null, 15), AbstractC43061un.A01(AbstractC43031uk.A05(true))));
                            }
                            arrayListA0u.add(listenableFutureA02);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = jum.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(JUM.A00(jum) ? 1 : 0);
                    jum.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
                    c1ye.A00();
                    C1E6.A0E(new KJI(immutableList, this, 5), C1E6.A01(arrayListA0u), executorA17);
                    return;
                }
                arrayListA0u.add(null);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    @NeverInline
    public void A0v(boolean z) {
        MusicStickerPickerUiState musicStickerPickerUiStateA02 = A02(this);
        if (musicStickerPickerUiStateA02 != null) {
            J24 j24 = this.A0Q;
            FbUserSession fbUserSession = this.A0G;
            Context context = this.A0A;
            MusicData musicData = musicStickerPickerUiStateA02.A04;
            long j = musicStickerPickerUiStateA02.A01;
            long j2 = musicStickerPickerUiStateA02.A00;
            AbstractC93764aE.A13(fbUserSession, context, musicData);
            j24.A00.A02(fbUserSession, musicData, j, j2, z);
        }
    }

    public void A0w(final boolean z) {
        if (C2IO.A03()) {
            C4GG it = A0U().iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0w(it).A03(z);
            }
            return;
        }
        final SettableFuture settableFutureA0f = C18N.A0f();
        ECH.A17().execute(new Runnable() { // from class: X.KWU
            public static final String __redex_internal_original_name = "MediaEditingController$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C42041JuR c42041JuR = this.A00;
                boolean z2 = z;
                SettableFuture settableFuture = settableFutureA0f;
                C4GG it2 = c42041JuR.A0U().iterator();
                while (it2.hasNext()) {
                    AbstractC36435HSq.A0w(it2).A03(z2);
                }
                settableFuture.set(null);
            }
        });
        try {
            settableFutureA0f.get();
        } catch (InterruptedException e) {
            throw AnonymousClass001.A0U(e);
        } catch (ExecutionException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }

    public void A0x(boolean z) {
        C4A5 c4a5A03;
        long j;
        C42348K4b c42348K4b = this.A0o;
        C40911JXo c40911JXo = c42348K4b.A0Q;
        if (c40911JXo != null) {
            c42348K4b.A0a = A05(c40911JXo.A01);
        }
        C42348K4b c42348K4b2 = this.A0o;
        C40911JXo c40911JXo2 = c42348K4b2.A0Q;
        if (c40911JXo2 != null) {
            C42041JuR c42041JuR = c40911JXo2.A01;
            Integer numA06 = A06(c42041JuR);
            Integer num = C0RG.A0C;
            C41630Jkl c41630Jkl = null;
            CanvasEditorView canvasEditorView = c42041JuR.A0a;
            Object objA0W = numA06 == num ? canvasEditorView.A0W() : canvasEditorView.A0V();
            if (objA0W instanceof InterfaceC44439Kwh) {
                InterfaceC44439Kwh interfaceC44439Kwh = (InterfaceC44439Kwh) objA0W;
                int width = canvasEditorView.getWidth();
                if (width != 0) {
                    FbUserSession fbUserSession = c42041JuR.A0G;
                    Integer numA062 = A06(c42041JuR);
                    C6HV c6hv = c42041JuR.A0e;
                    C24750yX.A0G(fbUserSession, 0);
                    if (C6HW.A03(c6hv) && numA062 != null) {
                        int iIntValue = numA062.intValue();
                        if (iIntValue == 1) {
                            c4a5A03 = C1CO.A03();
                            j = 72341671765024219L;
                        } else if (iIntValue == 2) {
                            c4a5A03 = C1CO.A03();
                            j = 72341328168950556L;
                        }
                        if (C18N.A1X(c4a5A03, j) && (c41630Jkl = c42041JuR.A0P) == null) {
                            C40782JSb c40782JSbAlD = interfaceC44439Kwh.AlD();
                            c41630Jkl = new C41630Jkl();
                            c41630Jkl.A02 = width;
                            c41630Jkl.A05 = interfaceC44439Kwh;
                            c41630Jkl.A03 = c40782JSbAlD;
                            c41630Jkl.A07 = true;
                            C113475Ty c113475Ty = new C113475Ty((C113465Tw) C271918d.A00(49282).get());
                            c113475Ty.A09(C865641e.A02(1.0d, 0.0d));
                            c113475Ty.A05 = true;
                            c113475Ty.A02();
                            c113475Ty.A0A(new C39047IfJ(c41630Jkl));
                            c41630Jkl.A06 = c113475Ty;
                            MessengerIgluFilter messengerIgluFilter = MessengerIgluFilter.A0A;
                            MessengerIgluFilter messengerIgluFilterA00 = messengerIgluFilter.A00();
                            C24750yX.A0G(messengerIgluFilterA00, 2);
                            C38288IEy c38288IEy = new C38288IEy();
                            c38288IEy.A01 = messengerIgluFilter;
                            c38288IEy.A02 = messengerIgluFilterA00;
                            c38288IEy.A03 = messengerIgluFilter;
                            c38288IEy.A00 = 0.0f;
                            c41630Jkl.A04 = c38288IEy;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c42041JuR.A0P = c41630Jkl;
                        }
                    }
                }
            }
            c42348K4b2.A0S = c41630Jkl;
        }
        C42348K4b c42348K4b3 = this.A0o;
        c42348K4b3.A0o = z;
        if (!z) {
            c42348K4b3.A0g = true;
        }
        this.A0a.setEnabled(z);
    }

    public boolean A0y() {
        int iA00 = A00(this);
        for (int i = 0; i < iA00; i++) {
            Layer layerA01 = this.A0n.A01(i);
            if ((layerA01 instanceof InteractiveStickerLayer) || (((layerA01 instanceof TextLayer) && this.A0o.A0T((TextLayer) layerA01)) || (layerA01 instanceof MediaOverlayLayer))) {
                return true;
            }
        }
        return false;
    }

    public boolean A0z() {
        C41707JmA c41707JmA = this.A0U;
        return c41707JmA != null && c41707JmA.A0D.getVisibility() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A10() {
        C39192IiH c39192IiH;
        C39191IiG c39191IiG;
        if (A00(this) <= 0 && (((c39192IiH = this.A0m) == null || !c39192IiH.A0W()) && !A14() && (((c39191IiG = this.A0l) == null || !c39191IiG.A0W()) && !A11() && A02(this) == null))) {
            JVU jvu = this.A0S;
            if (jvu != null) {
                C42349K4c c42349K4c = jvu.A00;
                CallerContext callerContext = C42349K4c.A1j;
                if (!c42349K4c.A1L.A0Q.A0X) {
                    if (!C18N.A1V(C1DO.A0A, AbstractC93734aB.A0o(this.A0G, 0), 72341328168950556L) || !A12()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean A11() {
        return A05(this) != null && A05(this).A06.A07();
    }

    public boolean A12() {
        C41630Jkl c41630Jkl = this.A0P;
        return (c41630Jkl == null || c41630Jkl.A04.A01 == MessengerIgluFilter.A0A) ? false : true;
    }

    public boolean A13() {
        JVU jvu = this.A0S;
        if (jvu == null) {
            return false;
        }
        C42349K4c c42349K4c = jvu.A00;
        CallerContext callerContext = C42349K4c.A1j;
        return c42349K4c.A1L.A0Q.A0S == C0RG.A0C;
    }

    public boolean A14() {
        C41801Jno c41801Jno = this.A0R;
        return c41801Jno != null && c41801Jno.A02().A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x008b, code lost:
    
        if ((!p000X.KDC.A00(r1)) == false) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A15() {
        JVU jvu;
        View view;
        int iA04;
        C37523HsI c37523HsI;
        if (!A0N(this) || !C6HZ.A02.equals(this.A0S.A00())) {
            if (A0J(this)) {
                return true;
            }
            if (!A0L(this) && !A14()) {
                if (C18N.A1X(C1CO.A08(), 36318986484333331L) && (jvu = this.A0S) != null) {
                    C42349K4c c42349K4c = jvu.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                }
                JVU jvu2 = this.A0S;
                if (jvu2 != null) {
                    C42349K4c c42349K4c2 = jvu2.A00;
                    CallerContext callerContext2 = C42349K4c.A1j;
                    KDC.A00(c42349K4c2);
                }
            }
            A0i();
            return true;
        }
        A0B(this.A0a, this);
        CircularArtPickerView circularArtPickerView = this.A0V;
        JYI jyi = circularArtPickerView.A0H;
        if (jyi == null || !jyi.A04) {
            BetterRecyclerView betterRecyclerView = circularArtPickerView.A0i;
            int iA0g = betterRecyclerView.A0g();
            if (iA0g != 1) {
                if ((betterRecyclerView.A00 != 0 || iA0g == 0) && ((view = circularArtPickerView.A02) == null || (iA04 = RecyclerView.A04(view)) == -1 || (c37523HsI = circularArtPickerView.A0F) == null || c37523HsI.getItemViewType(iA04) == 0)) {
                    InterfaceC44600KzK interfaceC44600KzK = circularArtPickerView.A0K;
                    if (interfaceC44600KzK != null && interfaceC44600KzK.BaU()) {
                        interfaceC44600KzK.Buc();
                        return true;
                    }
                } else {
                    circularArtPickerView.A0U();
                }
            }
            return true;
        }
        return false;
    }
}

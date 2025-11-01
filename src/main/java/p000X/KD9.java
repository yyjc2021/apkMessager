package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.ref.SoftReference;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KD9 implements InterfaceC44621Kzf, CallerContextable {
    public static final CallerContext A0b = CallerContext.A06(KD9.class);
    public static final Integer A0c = C0RG.A0N;
    public static final String __redex_internal_original_name = "MontageMultimediaController";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public Uri A06;
    public LifecycleOwner A07;
    public FbUserSession A08;
    public C4AG A09;
    public C2CD A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C22891AtO A0I;
    public C40903JXg A0J;
    public JVW A0K;
    public CanvasEditorView A0L;
    public InterfaceC36407HRh A0M;
    public EnumC131556Ha A0N;
    public MontageBackgroundColor A0O;
    public C5VV A0P;
    public VideoPlayerParams A0Q;
    public ListenableFuture A0R;
    public Integer A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public List A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public int[] A0a;

    private final J6F A00(ImageView.ScaleType scaleType, FbUserSession fbUserSession, Integer num, int[] iArr, boolean z) {
        boolean zA0U = C24750yX.A0U(fbUserSession, num);
        C40903JXg c40903JXg = this.A0J;
        C6HV c6hvA01 = c40903JXg.A01();
        C22891AtO c22891AtO = this.A0I;
        C273418w.A0G(this.A0E);
        boolean zA04 = C81463qK.A04(fbUserSession, c40903JXg.A01(), num);
        J6F j6f = new J6F();
        j6f.A00 = zA0U ? 1 : 0;
        j6f.A04 = c6hvA01;
        j6f.A05 = z;
        j6f.A03 = c22891AtO;
        j6f.A07 = iArr;
        j6f.A01 = scaleType;
        j6f.A06 = zA04;
        j6f.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j6f;
    }

    public static final void A01(Bitmap bitmap, ImageView.ScaleType scaleType, FbUserSession fbUserSession, KD9 kd9, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i) {
        Bitmap bitmapCopy;
        if (bitmap != null) {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                throw AnonymousClass001.A0O();
            }
            bitmapCopy = bitmap.copy(config, bitmap.isMutable());
        } else {
            bitmapCopy = null;
        }
        kd9.A00 = i;
        kd9.A0P = c5vv;
        kd9.A0N = enumC131556Ha;
        kd9.A08(C0RG.A01);
        CanvasEditorView canvasEditorView = kd9.A0L;
        J6F j6fA00 = kd9.A00(scaleType, fbUserSession, kd9.A0S, null, kd9.A0A());
        CanvasEditorView.A06(canvasEditorView, j6fA00.A06);
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
        if (interfaceC44619KzdA0V != null && bitmapCopy != null) {
            CanvasEditorView.A04(canvasEditorView);
            interfaceC44619KzdA0V.DA7(bitmapCopy, j6fA00);
            CanvasEditorView.A05(canvasEditorView, AbstractC36437HSs.A04(j6fA00.A05 ? 1 : 0));
        }
        A06(kd9);
    }

    private final void A02(Uri uri, FbUserSession fbUserSession) {
        BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A0B);
        CallerContext callerContext = A0b;
        C24750yX.A0D(callerContext);
        SettableFuture settableFutureA07 = bitmapUtil.A07(uri, callerContext, ECH.A18(this.A0C));
        C273418w.A0J(this.A0H, new KJI(this, fbUserSession, 10), settableFutureA07);
    }

    public static final void A03(ImageView.ScaleType scaleType, FbUserSession fbUserSession, C2D2 c2d2, KD9 kd9, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i) {
        kd9.A00 = i;
        kd9.A0P = c5vv;
        kd9.A0N = enumC131556Ha;
        kd9.A08(C0RG.A01);
        CanvasEditorView canvasEditorView = kd9.A0L;
        J6F j6fA00 = kd9.A00(scaleType, fbUserSession, kd9.A0S, null, kd9.A0A());
        CanvasEditorView.A06(canvasEditorView, j6fA00.A06);
        InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
        if (interfaceC44619KzdA0V != null) {
            CanvasEditorView.A04(canvasEditorView);
            interfaceC44619KzdA0V.DA9(c2d2, j6fA00);
            CanvasEditorView.A05(canvasEditorView, AbstractC36437HSs.A04(j6fA00.A05 ? 1 : 0));
        }
        A06(kd9);
    }

    private final void A04(FbUserSession fbUserSession, C2D2 c2d2) {
        if (this.A0S != C0RG.A01) {
            C273418w.A0G(this.A0E);
            if (!C81463qK.A01(fbUserSession)) {
                A06(this);
                return;
            }
        }
        if (c2d2 != null) {
            c2d2.A09();
            C2D2 c2d2A07 = c2d2.A07();
            ListenableFuture listenableFutureSubmit = ECH.A0p(this.A0C).submit(new CallableC36777Hd7(5, c2d2A07.A09(), c2d2A07, this));
            this.A0R = listenableFutureSubmit;
            C273418w.A0J(this.A0H, new KJI(this, c2d2A07, 9), listenableFutureSubmit);
        }
    }

    public static final void A05(FbUserSession fbUserSession, C2D2 c2d2, C40821JTx c40821JTx, KD9 kd9) {
        int[] iArr;
        if (kd9.A09()) {
            MontageBackgroundColor montageBackgroundColor = null;
            if (c40821JTx == null || (iArr = c40821JTx.A06) == null) {
                kd9.A04(fbUserSession, c2d2);
                return;
            }
            kd9.A0a = iArr;
            A07(kd9, iArr);
            int[] iArr2 = kd9.A0a;
            if (iArr2 != null) {
                montageBackgroundColor = new MontageBackgroundColor();
                montageBackgroundColor.A01 = iArr2;
            }
            kd9.A0O = montageBackgroundColor;
        }
    }

    public static final void A06(KD9 kd9) {
        kd9.A0L.A0L.setBackground(AbstractC22352AkD.A06(kd9.A0J.A01() == C6HV.A0B ? 0 : -16777216));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(KD9 kd9, int[] iArr) {
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView;
        if (kd9.A0S == C0RG.A01) {
            CanvasEditorView canvasEditorView = kd9.A0L;
            if (!(canvasEditorView.A0V() instanceof MultimediaEditorVirtualVideoPlayerPhotoViewer)) {
                if (kd9.A0S == C0RG.A0C) {
                    CanvasEditorView canvasEditorView2 = kd9.A0L;
                    if (canvasEditorView2.A0W() instanceof VVPMultimediaEditorVideoPlayer) {
                        A06(kd9);
                        InterfaceC44616Kza interfaceC44616KzaA0W = canvasEditorView2.A0W();
                        C24750yX.A0K(interfaceC44616KzaA0W, "null cannot be cast to non-null type com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer");
                        multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(((VVPMultimediaEditorVideoPlayer) interfaceC44616KzaA0W).A04);
                    }
                }
                kd9.A0L.A0L.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr));
                return;
            }
            A06(kd9);
            InterfaceC44619Kzd interfaceC44619KzdA0V = canvasEditorView.A0V();
            C24750yX.A0K(interfaceC44619KzdA0V, "null cannot be cast to non-null type com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer");
            MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer = (MultimediaEditorVirtualVideoPlayerPhotoViewer) interfaceC44619KzdA0V;
            multimediaEditorVirtualVideoPlayerPhotoViewer.A05 = iArr;
            multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03);
        }
        multimediaEditorVirtualVideoPlayerView.A0a(iArr);
    }

    private void A08(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0S = num;
        this.A0L.setClickable(BRE());
    }

    private final boolean A09() {
        C40903JXg c40903JXg = this.A0J;
        C6HV c6hvA01 = c40903JXg.A01();
        if (!C6HW.A07(c6hvA01) && C6HV.A0h != c6hvA01 && C6HV.A0S != c6hvA01 && C6HV.A0u != c6hvA01 && C6HV.A0K != c6hvA01 && C6HV.A0x != c6hvA01 && C6HV.A05 != c6hvA01) {
            if (!C6HW.A03(c6hvA01)) {
                return false;
            }
            if (c40903JXg.A00() != C6HZ.A04 && c40903JXg.A00() != C6HZ.A02) {
                return false;
            }
        }
        return true;
    }

    private final boolean A0A() {
        C24750yX.A0C(this.A0L.A0L.getBackground());
        return A09();
    }

    public EnumC131556Ha A0B() {
        String path;
        Uri uri = this.A06;
        return (uri == null || (path = uri.getPath()) == null || !AbstractC18130li.A0V(path, AbstractC93724aA.A00(1561), false)) ? this.A0N : EnumC131556Ha.A0A;
    }

    public void A0C() {
        AFO();
        A08(A0c);
        this.A01 = 0;
        this.A06 = null;
        C4AG c4ag = this.A09;
        if (c4ag != null) {
            c4ag.AGF();
        }
        this.A09 = null;
        this.A0Q = null;
        this.A04 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A0L.A0L.setBackground(AbstractC22352AkD.A06(0));
        this.A0N = EnumC131556Ha.A08;
        this.A0I = null;
        CanvasEditorView canvasEditorView = this.A0L;
        canvasEditorView.A0X();
        JVW jvw = this.A0K;
        int width = canvasEditorView.getWidth();
        int height = canvasEditorView.getHeight();
        C42349K4c c42349K4c = jvw.A00;
        CallerContext callerContext = C42349K4c.A1j;
        c42349K4c.A11.A0l(width, height);
        this.A0T = null;
    }

    @Override // p000X.InterfaceC44621Kzf
    public void AFO() {
        this.A0L.A0X();
    }

    @Override // p000X.InterfaceC44621Kzf
    public MontageBackgroundColor Aaq() {
        return this.A0O;
    }

    @Override // p000X.InterfaceC44621Kzf
    public C5VV AyL() {
        return this.A0P;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int Ayf() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Integer B15() {
        return this.A0S;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Uri B5V() {
        return this.A06;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNH() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNe() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Uri BNj() {
        VideoDataSource videoDataSource;
        VideoPlayerParams videoPlayerParams = this.A0Q;
        if (videoPlayerParams == null || (videoDataSource = videoPlayerParams.A0a) == null) {
            return null;
        }
        return videoDataSource.A07;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNn() {
        return this.A04;
    }

    @Override // p000X.InterfaceC44621Kzf
    public CanvasEditorView BNr() {
        return this.A0L;
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean BRE() {
        Integer num = C0RG.A01;
        Integer num2 = this.A0S;
        return num == num2 || C0RG.A0C == num2 || C0RG.A00 == num2;
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean BYn() {
        return this.A0S == C0RG.A0C && this.A0Q != null;
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean Bca() {
        return this.A0Y;
    }

    @Override // p000X.InterfaceC44621Kzf
    public void Cs6() {
        C4AG c4agA06;
        IE6 ie6 = new IE6(this, 1);
        C2CD c2cd = this.A0A;
        if (c2cd != null) {
            BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A0B);
            CallerContext callerContext = A0b;
            C24750yX.A0D(callerContext);
            c4agA06 = bitmapUtil.A06(callerContext, ie6, c2cd);
        } else {
            c4agA06 = null;
        }
        this.A09 = c4agA06;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0021 A[PHI: r14
      0x0021: PHI (r14v3 android.widget.ImageView$ScaleType) = (r14v0 android.widget.ImageView$ScaleType), (r14v4 android.widget.ImageView$ScaleType) binds: [B:65:0x001f, B:63:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ab A[PHI: r14
      0x00ab: PHI (r14v1 android.widget.ImageView$ScaleType) = (r14v0 android.widget.ImageView$ScaleType), (r14v3 android.widget.ImageView$ScaleType) binds: [B:65:0x001f, B:89:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC44621Kzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D2k(Uri uri, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, String str, int i) {
        ImageView.ScaleType scaleType;
        FbUserSession fbUserSession;
        int iA05;
        int iA07;
        Bitmap bitmap;
        this.A06 = uri;
        this.A0N = enumC131556Ha;
        this.A0I = null;
        this.A0U = str;
        if (c40821JTx == null || (scaleType = c40821JTx.A03) == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
            if (c40821JTx != null) {
                SoftReference softReference = c40821JTx.A05;
                if (softReference == null || (bitmap = (Bitmap) softReference.get()) == null || bitmap.isRecycled()) {
                    Uri uri2 = c40821JTx.A02;
                    if (uri2 != null) {
                        fbUserSession = this.A08;
                        Integer num = C0RG.A01;
                        AbstractC93754aD.A1K(fbUserSession, num);
                        A08(num);
                        A06(this);
                        this.A0L.A0a(uri2, A00(scaleType, fbUserSession, num, null, A0A()));
                    } else {
                        fbUserSession = this.A08;
                        A01(null, scaleType, fbUserSession, this, enumC131556Ha, c5vv, i);
                    }
                } else {
                    fbUserSession = this.A08;
                    Bitmap bitmap2 = (Bitmap) softReference.get();
                    if (bitmap2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C2D2 c2d2A03 = ((BitmapUtil) C273418w.A0D(this.A0B)).A03(bitmap2);
                    A01(c2d2A03 != null ? AbstractC22353AkE.A0D(c2d2A03) : null, scaleType, fbUserSession, this, enumC131556Ha, c5vv, i);
                    if (c2d2A03 != null) {
                        c2d2A03.close();
                    }
                    C4KU c4ku = (C4KU) C273418w.A0D(this.A0F);
                    Bitmap bitmap3 = (Bitmap) softReference.get();
                    C24750yX.A0K(bitmap3, "null cannot be cast to non-null type android.graphics.Bitmap");
                    C2D2 c2d2A01 = C4KU.A01(bitmap3, c4ku);
                    try {
                        A05(fbUserSession, c2d2A01, c40821JTx, this);
                    } finally {
                        C2D2.A04(c2d2A01);
                    }
                }
            }
        }
        C273418w.A0G(this.A0E);
        C6HV c6hvA01 = this.A0J.A01();
        Integer num2 = C0RG.A01;
        if (C81463qK.A04(fbUserSession, c6hvA01, num2)) {
            if (uri == null) {
                C18960nH.A0E(__redex_internal_original_name, "Uri is null");
            }
            D2o(uri, c40821JTx, enumC131556Ha, c5vv, num2, null, null, i);
        }
        if (i == 1 || i == 2) {
            return;
        }
        C2F8 c2f8A01 = C2F8.A01(uri);
        int iA0I = AbstractC36435HSq.A0I(this.A0L.getResources());
        HTD htd = (HTD) C273418w.A0D(this.A0G);
        if (iA0I == 1) {
            iA05 = htd.A07();
            iA07 = ((HTD) C273418w.A0D(this.A0G)).A05();
        } else {
            iA05 = htd.A05();
            iA07 = ((HTD) C273418w.A0D(this.A0G)).A07();
        }
        c2f8A01.A06 = C8AF.A01(iA05, iA07);
        C2CD c2cdA04 = c2f8A01.A04();
        this.A0A = c2cdA04;
        IEA iea = new IEA(scaleType, fbUserSession, c40821JTx, this);
        this.A0T = c40821JTx != null ? c40821JTx.A04 : null;
        BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A0B);
        CallerContext callerContext = A0b;
        C24750yX.A0D(callerContext);
        this.A09 = bitmapUtil.A06(callerContext, iea, c2cdA04);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC44621Kzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D2m(C2D2 c2d2, C22891AtO c22891AtO, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2) {
        FbUserSession fbUserSession;
        ImageView.ScaleType scaleType;
        C24750yX.A0G(enumC131556Ha, 3);
        this.A0I = c22891AtO;
        if (this.A0Z) {
            fbUserSession = this.A08;
            scaleType = ImageView.ScaleType.FIT_CENTER;
        } else {
            if (i2 != 0) {
                C2D2 c2d2A05 = null;
                try {
                    c2d2A05 = ((BitmapUtil) C273418w.A0D(this.A0B)).A05(c2d2, i2);
                    fbUserSession = this.A08;
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_CENTER;
                    BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A0B);
                    C24750yX.A0K(c2d2A05, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<android.graphics.Bitmap>");
                    Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A05);
                    C0M4 c0m4 = bitmapUtil.A02.A00;
                    C2D2 c2d2A00 = (bitmapA0C.getWidth() > ((C113595Um) c0m4.get()).A07() || bitmapA0C.getHeight() > ((C113595Um) c0m4.get()).A05()) ? BitmapUtil.A00(bitmapA0C, bitmapUtil) : c2d2A05.A07();
                    try {
                        A01((Bitmap) c2d2A00, scaleType2, fbUserSession, this, enumC131556Ha, c5vv, i);
                        c2d2A05.close();
                        if (A09()) {
                            return;
                        }
                        A04(fbUserSession, c2d2);
                        return;
                    } finally {
                        C2D2.A04(c2d2A00);
                    }
                } catch (Throwable th) {
                    C2D2.A04(c2d2A05);
                    throw th;
                }
            }
            fbUserSession = this.A08;
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        A03(scaleType, fbUserSession, c2d2, this, enumC131556Ha, c5vv, i);
        if (A09()) {
        }
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2o(Uri uri, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, Integer num, String str, String str2, int i) {
        ImageView.ScaleType scaleType;
        C24750yX.A0G(num, 6);
        this.A06 = uri;
        if (c40821JTx == null || (scaleType = c40821JTx.A03) == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.A00 = i;
        this.A0V = str;
        this.A0U = str2;
        this.A0P = c5vv;
        this.A0N = enumC131556Ha;
        this.A0I = null;
        A08(num);
        A06(this);
        CanvasEditorView canvasEditorView = this.A0L;
        FbUserSession fbUserSession = this.A08;
        canvasEditorView.A0a(uri, A00(scaleType, fbUserSession, num, c40821JTx != null ? c40821JTx.A06 : null, A0A()));
        this.A0T = c40821JTx != null ? c40821JTx.A04 : null;
        A05(fbUserSession, null, c40821JTx, this);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2p(Uri uri, C22891AtO c22891AtO, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2) {
        C24750yX.A0G(enumC131556Ha, 3);
        this.A00 = i;
        this.A0P = c5vv;
        this.A0N = enumC131556Ha;
        this.A0I = c22891AtO;
        this.A01 = i2;
        this.A06 = uri;
        C273418w.A0G(this.A0E);
        FbUserSession fbUserSession = this.A08;
        if (C81463qK.A04(fbUserSession, this.A0J.A01(), C0RG.A01)) {
            D2k(uri, null, enumC131556Ha, c5vv, null, i);
            A02(uri, fbUserSession);
        }
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D67(Uri uri, C22891AtO c22891AtO, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2, int i3, int i4) throws IllegalArgumentException {
        Integer numA03;
        int iIntValue;
        String path;
        C0NH c0nhA06;
        String str;
        C24750yX.A0G(uri, 0);
        C24750yX.A0G(enumC131556Ha, 6);
        if (uri.getPath() == null) {
            c0nhA06 = C273418w.A06(this.A0D);
            str = "Attempted to load a video with null path";
        } else {
            if (C0CP.A04(uri) || ((path = uri.getPath()) != null && AnonymousClass001.A0G(path).exists())) {
                this.A04 = i;
                this.A02 = i2;
                this.A03 = i3;
                this.A00 = i4;
                this.A0P = c5vv;
                this.A0N = enumC131556Ha;
                this.A0I = c22891AtO;
                A08(C0RG.A0C);
                VideoDataSource videoDataSource = new VideoDataSource(new RectF(VideoDataSource.A0D), null, uri, C4DM.A03, EnumC90224Ix.A03, null);
                C6J1 c6j1 = new C6J1();
                c6j1.A0Z = videoDataSource;
                AbstractC36439HSu.A1T(c6j1, uri);
                int i5 = 1;
                c6j1.A27 = true;
                C273418w.A0G(this.A0E);
                FbUserSession fbUserSession = this.A08;
                C40903JXg c40903JXg = this.A0J;
                boolean zA05 = C81463qK.A05(fbUserSession, c40903JXg.A01(), this.A0S);
                if (i4 == 3 || i4 == 5) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        if (C0CP.A04(uri)) {
                            mediaMetadataRetriever.setDataSource(uri.toString());
                        } else {
                            mediaMetadataRetriever.setDataSource(uri.getPath());
                        }
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                        if (strExtractMetadata == null || (numA03 = C1TD.A03(strExtractMetadata)) == null || (iIntValue = numA03.intValue()) == 0 || (iIntValue != 90 && (iIntValue == 180 || iIntValue != 270))) {
                            i5 = 0;
                        }
                        this.A03 = i5;
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                        if (strExtractMetadata2 != null) {
                            c6j1.A0N = Integer.parseInt(strExtractMetadata2);
                        }
                    } catch (IllegalArgumentException unused) {
                        C273418w.A06(this.A0D).DBI(__redex_internal_original_name, "attempted to set data source to an invalid uri");
                        return;
                    }
                }
                VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                this.A0Q = videoPlayerParams;
                CanvasEditorView canvasEditorView = this.A0L;
                canvasEditorView.A0F = videoPlayerParams;
                canvasEditorView.A0I = zA05;
                CanvasEditorView.A03(AbstractC36439HSu.A0H(canvasEditorView), canvasEditorView);
                if (C6HW.A03(c40903JXg.A01())) {
                    C273418w.A0G(this.A0E);
                    if (C81463qK.A01(fbUserSession) && c40821JTx != null) {
                        SoftReference softReference = c40821JTx.A05;
                        Bitmap bitmap = softReference != null ? (Bitmap) softReference.get() : null;
                        Uri uri2 = c40821JTx.A02;
                        if (c40821JTx.A06 != null) {
                            A05(fbUserSession, null, c40821JTx, this);
                        } else if (bitmap != null && !bitmap.isRecycled()) {
                            A05(fbUserSession, C4KU.A01(bitmap, (C4KU) C273418w.A0D(this.A0F)), null, this);
                        } else if (uri2 != null) {
                            A02(uri2, fbUserSession);
                        }
                    }
                }
                DCP(fbUserSession);
                return;
            }
            c0nhA06 = C273418w.A06(this.A0D);
            str = "Attempted to load a video with non-existent path";
        }
        c0nhA06.DBI(__redex_internal_original_name, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x001d  */
    @Override // p000X.InterfaceC44621Kzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DCP(FbUserSession fbUserSession) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        if (!BYn()) {
            throw C18N.A0k();
        }
        if (this.A0Q != null) {
            int i = this.A00;
            CanvasEditorView canvasEditorView = this.A0L;
            if (i == 1) {
                z = this.A0P == C5VV.A05;
            }
            canvasEditorView.A0b(fbUserSession, this.A0I, this.A0O, z, this.A0Y);
            if (C6HW.A03(this.A0J.A01())) {
                C273418w.A0G(this.A0E);
                if (C81463qK.A01(fbUserSession)) {
                    return;
                }
            }
            this.A0L.A0L.setBackground(AbstractC22352AkD.A06(-16777216));
        }
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean isVisible() {
        return this.A0L.getVisibility() == 0;
    }
}

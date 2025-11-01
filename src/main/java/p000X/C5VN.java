package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.Dimension;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.ExifOrientation;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.concurrent.ExecutionException;

/* renamed from: X.5VN */
/* loaded from: classes4.dex */
public final class C5VN implements CallerContextable {
    public static final String __redex_internal_original_name = "MediaResourceHelper";
    public Context A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final Object A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;

    public C5VN() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A03 = new C27801Bb(contextA00, 131205);
        this.A09 = new C271818c(114781);
        this.A05 = new C271818c(114959);
        this.A08 = new C271818c(131280);
        this.A02 = new C271818c(131281);
        this.A04 = new C271818c(100921);
        this.A07 = new C271818c(16424);
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A06 = new Object();
    }

    private void A00(C5VS c5vs) {
        if (c5vs.A07 == 0) {
            c5vs.A07 = ((L9O) this.A02.get()).A01(c5vs.A0G);
        }
    }

    private void A01(C5VS c5vs) {
        String fileExtensionFromUrl;
        String str;
        if (c5vs.A0x == null) {
            Uri uri = c5vs.A0G;
            String type = AnonymousClass001.A1Q(uri, "content") ? ((ContentResolver) this.A03.get()).getType(uri) : (!AnonymousClass001.A1Q(uri, "file") || (fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString())) == null) ? null : ((GCP) this.A04.get()).A01(fileExtensionFromUrl);
            c5vs.A0x = type;
            if (type == null) {
                switch (c5vs.A0R.ordinal()) {
                    case 0:
                    case 5:
                    case 11:
                        str = "image/jpg";
                        break;
                    case 1:
                    case 7:
                    case 12:
                        str = "video/mp4";
                        break;
                    case 2:
                    case 6:
                        str = "audio/mp4";
                        break;
                    case 3:
                    case 4:
                    case 8:
                    case 9:
                    case 10:
                    default:
                        return;
                }
                c5vs.A0x = str;
            }
        }
    }

    public static boolean A02(MediaResource mediaResource) {
        AnimatedMediaPreprocessData animatedMediaPreprocessData = mediaResource.A0N;
        return animatedMediaPreprocessData != null && C0DB.A00(animatedMediaPreprocessData.A03);
    }

    public static boolean A03(MediaResource mediaResource) {
        return (mediaResource.A0N != null && A02(mediaResource)) || A07(mediaResource);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0052 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(MediaResource mediaResource) {
        long j;
        int iOrdinal = mediaResource.A0R.ordinal();
        if (iOrdinal == 10 || iOrdinal == 13 || iOrdinal == 0) {
            if (mediaResource.A04 != 0 && mediaResource.A00 != 0 && mediaResource.A0H != ExifOrientation.A0A && mediaResource.A0y != null) {
                j = mediaResource.A07;
                if (j == 0) {
                    return true;
                }
            }
            return false;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                j = mediaResource.A08;
                if (j == 0) {
                    return false;
                }
            }
            return true;
        }
        if (mediaResource.A04 != 0 && mediaResource.A00 != 0 && mediaResource.A08 != 0 && mediaResource.A0y != null && mediaResource.A07 != 0 && mediaResource.A0F != null) {
            return true;
        }
    }

    public static boolean A05(MediaResource mediaResource) {
        AnimatedMediaPreprocessData animatedMediaPreprocessData;
        return A02(mediaResource) && (animatedMediaPreprocessData = mediaResource.A0N) != null && animatedMediaPreprocessData.A08;
    }

    public static boolean A06(MediaResource mediaResource) {
        return A08(mediaResource) || A02(mediaResource) || mediaResource.A0E != null || mediaResource.A18;
    }

    public static boolean A07(MediaResource mediaResource) {
        int i = mediaResource.A02;
        if (i != -1 && i != 0) {
            return true;
        }
        int i2 = mediaResource.A01;
        return (i2 == -2 || ((long) i2) == mediaResource.A08) ? false : true;
    }

    public static boolean A08(MediaResource mediaResource) {
        return A07(mediaResource) || (MediaResource.A1G.equals(mediaResource.A0C) ^ true);
    }

    public MediaResource A09(FbUserSession fbUserSession, MediaResource mediaResource) throws IOException {
        Comparator comparator = MediaResource.A1H;
        C5VS c5vs = new C5VS();
        c5vs.A08(mediaResource);
        A0C(fbUserSession, c5vs);
        return new MediaResource(c5vs);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0032 A[Catch: IOException -> 0x00d9, all -> 0x00e7, PHI: r4
      0x0032: PHI (r4v6 java.lang.String) = (r4v1 java.lang.String), (r4v2 java.lang.String), (r4v0 java.lang.String) binds: [B:65:0x00ca, B:61:0x00b6, B:51:0x0030] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {IOException -> 0x00d9, blocks: (B:44:0x0007, B:46:0x000f, B:48:0x0025, B:50:0x0029, B:52:0x0032, B:53:0x003e, B:56:0x0047, B:57:0x00a2, B:59:0x00a8, B:62:0x00b8, B:64:0x00be, B:66:0x00cc), top: B:76:0x0007, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #1 {, blocks: (B:43:0x0001, B:44:0x0007, B:46:0x000f, B:48:0x0025, B:50:0x0029, B:52:0x0032, B:53:0x003e, B:56:0x0047, B:57:0x00a2, B:59:0x00a8, B:62:0x00b8, B:64:0x00be, B:66:0x00cc, B:70:0x00e1, B:69:0x00da), top: B:78:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized MediaResource A0A(FbUserSession fbUserSession, MediaResource mediaResource) {
        C5VS c5vsA01;
        Uri uri;
        String fileExtensionFromUrl;
        Comparator comparator = MediaResource.A1H;
        c5vsA01 = C5VS.A01(mediaResource);
        try {
            uri = mediaResource.A0G;
        } catch (IOException e) {
            C18960nH.A05(C5VN.class, "Failed to create cache file!", e);
        }
        if (uri.getPath() != null) {
            File fileA0G = AnonymousClass001.A0G(uri.getPath());
            if (!((L9S) this.A08.get()).A0C(fbUserSession, fileA0G)) {
                String type = mediaResource.A0y;
                if (type == null || !AnonymousClass001.A1Q(uri, "android.resource")) {
                    if (C0CP.A02(uri)) {
                        type = ((ContentResolver) this.A03.get()).getType(uri);
                        if (type != null) {
                        }
                        fileExtensionFromUrl = null;
                    } else if (C0CP.A03(uri)) {
                        type = ((ContentResolver) this.A03.get()).getType(uri);
                        fileExtensionFromUrl = type == null ? MimeTypeMap.getFileExtensionFromUrl(uri.toString()) : ((GCP) this.A04.get()).A00(type);
                    } else {
                        fileExtensionFromUrl = null;
                    }
                    if (Platform.stringIsNullOrEmpty(fileExtensionFromUrl)) {
                        fileExtensionFromUrl = "jpg";
                    }
                    String path = uri.getPath();
                    Preconditions.checkNotNull(path);
                    String strValueOf = String.valueOf(mediaResource.A07);
                    String strValueOf2 = String.valueOf(mediaResource.A05);
                    L78 l78A00 = C1J8.A00.A00();
                    l78A00.A01(path, Charset.defaultCharset());
                    l78A00.A01(strValueOf, Charset.defaultCharset());
                    l78A00.A01(strValueOf2, Charset.defaultCharset());
                    File fileA02 = ((N22) C1C7.A04(fbUserSession, 114893)).A02("", AbstractC10760Rg.A0Z(".", fileExtensionFromUrl), l78A00.A03().toString());
                    AbstractC12610aP.A01(fileA0G, fileA02);
                    c5vsA01.A03(Uri.fromFile(fileA02));
                    new MediaResource(c5vsA01);
                }
            }
        }
        return AbstractC93734aB.A0p(c5vsA01);
    }

    public String A0B(Uri uri) {
        String type = ((ContentResolver) this.A03.get()).getType(uri);
        if (type != null) {
            return type;
        }
        return ((GCP) this.A04.get()).A01(MimeTypeMap.getFileExtensionFromUrl(uri.toString()));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:130|(1:132)|133|(1:145)(4:139|(0)|143|144)|215|146|216|147|(4:149|(1:151)|152|(1:163)(1:156))|157|(1:159)|160|(1:162)|164|165|(1:167)|168|(1:172)|173|(1:175)|143|144) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(FbUserSession fbUserSession, C5VS c5vs) throws IOException {
        boolean z;
        L9Q l9qA02;
        Class<C5VN> cls;
        ((C1CI) this.A07.get()).A00();
        switch (c5vs.A0R.ordinal()) {
            case 0:
            case 5:
            case 11:
                if (c5vs.A0x == null) {
                    A01(c5vs);
                }
                try {
                    if (c5vs.A04 != 0 && c5vs.A00 != 0 && c5vs.A0H != ExifOrientation.A0A) {
                        z = false;
                        if (c5vs.A0p == null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343050449462733L)) {
                        }
                        A00(c5vs);
                        return;
                    }
                    z = true;
                    File file = l9qA02.A00;
                    ExifInterface exifInterface = new ExifInterface(file.getPath());
                    if (z) {
                        ExifOrientation exifOrientationA00 = AbstractC18060lY.A00(exifInterface.getAttributeInt(AbstractC36434HSp.A00(2), 0));
                        Dimension dimensionA03 = C54035Qmg.A03(file.getPath());
                        int i = dimensionA03.A01;
                        int i2 = dimensionA03.A00;
                        if (exifOrientationA00 == ExifOrientation.A0A) {
                            exifOrientationA00 = ExifOrientation.A04;
                        }
                        c5vs.A04(exifOrientationA00);
                        if (exifOrientationA00 == ExifOrientation.A04 || exifOrientationA00 == ExifOrientation.A05) {
                            c5vs.A04 = i;
                            c5vs.A00 = i2;
                        } else {
                            c5vs.A04 = i2;
                            c5vs.A00 = i;
                        }
                    }
                    String attribute = exifInterface.getAttribute("Model");
                    if (attribute != null) {
                        c5vs.A0p = attribute;
                    }
                    Integer numA00 = AbstractC50895OgZ.A00(C1CO.A03(), attribute);
                    if (numA00 == null) {
                        numA00 = 0;
                    }
                    String attribute2 = exifInterface.getAttribute("UserComment");
                    String str = attribute2 != null ? attribute2 : "";
                    if (!str.isEmpty() || numA00.intValue() > 0) {
                        c5vs.A0c = new WearablesAttributionMessageMetadata(numA00.intValue(), str, false);
                    }
                    if (l9qA02.A01) {
                        l9qA02.A00();
                    }
                    A00(c5vs);
                    return;
                } catch (Throwable th) {
                    l9qA02.A00();
                    throw th;
                }
                l9qA02 = ((L9O) this.A02.get()).A02(c5vs.A0G, C0RG.A00);
                break;
            case 1:
            case 7:
            case 10:
            case 12:
            case 13:
                try {
                    A01(c5vs);
                    A0E(c5vs, true, false);
                    A00(c5vs);
                    A0D(fbUserSession, c5vs);
                    return;
                } catch (CP3 unused) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("video_transcode_exception_from_camera", 817891108);
                    interfaceC09250JqACl.CxF(new Throwable("Tried to add metadata for video/sticker/photo but failed to get thumbnail"));
                    interfaceC09250JqACl.report();
                    return;
                }
            case 2:
            case 6:
                if (c5vs.A0x == null) {
                    A01(c5vs);
                }
                A00(c5vs);
                if (c5vs.A08 == 0) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        Uri uri = c5vs.A0G;
                        if ("file".equalsIgnoreCase(uri.getScheme())) {
                            Preconditions.checkArgument(AnonymousClass001.A1S(uri.getPath()));
                            mediaMetadataRetriever.setDataSource(uri.getPath());
                        } else if ("https".equalsIgnoreCase(uri.getScheme()) || "http".equalsIgnoreCase(uri.getScheme())) {
                            mediaMetadataRetriever.setDataSource(uri.toString(), AnonymousClass001.A0w());
                        }
                        Preconditions.checkNotNull(mediaMetadataRetriever.extractMetadata(9));
                        c5vs.A08 = Integer.parseInt(r0);
                        try {
                            mediaMetadataRetriever.release();
                            return;
                        } catch (Exception e) {
                            e = e;
                            cls = C5VN.class;
                            AbstractC19000nL.A01(cls, "Failed to release MediaMetadataRetriever", e);
                            return;
                        }
                    } catch (Exception unused2) {
                        cls = C5VN.class;
                        try {
                            mediaMetadataRetriever.release();
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            AbstractC19000nL.A01(cls, "Failed to release MediaMetadataRetriever", e);
                            return;
                        }
                    } catch (Throwable th2) {
                        try {
                            mediaMetadataRetriever.release();
                            throw th2;
                        } catch (Exception e3) {
                            AbstractC19000nL.A01(C5VN.class, "Failed to release MediaMetadataRetriever", e3);
                            throw th2;
                        }
                    }
                }
                return;
            case 3:
            case 8:
            case 9:
            default:
                return;
            case 4:
                A01(c5vs);
                A00(c5vs);
                if (TextUtils.isEmpty(c5vs.A0r)) {
                    c5vs.A0r = AbstractC155987Tk.A00(this.A01, c5vs.A0G);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0102 A[Catch: IOException | IllegalArgumentException -> 0x01f3, IOException | IllegalArgumentException -> 0x01f3, TryCatch #1 {IOException | IllegalArgumentException -> 0x01f3, blocks: (B:97:0x0007, B:99:0x0010, B:106:0x005b, B:108:0x0061, B:110:0x0070, B:111:0x0076, B:113:0x007b, B:115:0x007f, B:116:0x00ae, B:118:0x00b6, B:118:0x00b6, B:120:0x00d2, B:120:0x00d2, B:121:0x00e8, B:121:0x00e8, B:126:0x00fe, B:126:0x00fe, B:128:0x0102, B:128:0x0102, B:131:0x010c, B:131:0x010c, B:133:0x0112, B:133:0x0112, B:135:0x0116, B:135:0x0116, B:137:0x011a, B:137:0x011a, B:139:0x011e, B:139:0x011e, B:144:0x0127, B:144:0x0127, B:145:0x012a, B:145:0x012a, B:146:0x012c, B:146:0x012c, B:150:0x013c, B:150:0x013c, B:156:0x0152, B:156:0x0152, B:157:0x015a, B:157:0x015a, B:161:0x01a5, B:161:0x01a5, B:170:0x01ef, B:170:0x01ef, B:171:0x01f2, B:171:0x01f2, B:155:0x0149, B:155:0x0149, B:149:0x0139, B:149:0x0139, B:162:0x01a8, B:162:0x01a8, B:164:0x01ce, B:164:0x01ce, B:167:0x01d9, B:167:0x01d9, B:122:0x00f4, B:122:0x00f4, B:124:0x00f8, B:124:0x00f8, B:168:0x01dd, B:168:0x01dd, B:100:0x002a, B:102:0x002e, B:103:0x004c), top: B:178:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0D(FbUserSession fbUserSession, C5VS c5vs) throws IOException, CP3 {
        Bitmap bitmapA02;
        Rect rectA0G;
        FileOutputStream fileOutputStream;
        boolean z;
        int width;
        int height;
        if (c5vs.A0F != null) {
            return;
        }
        try {
            Uri uri = c5vs.A0G;
            if (c5vs.A1F) {
                C41881Jr1 c41881Jr1 = (C41881Jr1) this.A05.get();
                C24750yX.A0G(uri, 1);
                C273418w.A07(c41881Jr1.A00).A00();
                bitmapA02 = C41881Jr1.A00(uri, c41881Jr1, 0);
            } else if (c5vs.A02 > 0) {
                C41881Jr1 c41881Jr12 = (C41881Jr1) this.A05.get();
                int i = c5vs.A02 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                C24750yX.A0G(uri, 0);
                C273418w.A07(c41881Jr12.A00).A00();
                bitmapA02 = C41881Jr1.A00(uri, c41881Jr12, i);
            } else {
                bitmapA02 = ((C41881Jr1) this.A05.get()).A02(uri);
            }
            if (bitmapA02 == null) {
                C18960nH.A0E("MediaResourceHelper_VideoThumbnailFailed", "Could not fetch thumbnail for video");
                CP3 cp3 = new CP3("Could not fetch thumbnail for Video");
                cp3.errorCode = 2;
                throw cp3;
            }
            if (!bitmapA02.isMutable() && C18N.A1X(C1CO.A03(), 72341328169343778L)) {
                bitmapA02 = bitmapA02.copy(Bitmap.Config.ARGB_8888, true);
            }
            RectF rectF = c5vs.A0C;
            try {
                if (rectF == null || rectF == MediaResource.A1G) {
                    if (c5vs.A17) {
                        rectA0G = AbstractC93754aD.A0G(bitmapA02, 0);
                    }
                    if (c5vs.A0E != null) {
                        ExifOrientation exifOrientation = c5vs.A0H;
                        int i2 = c5vs.A04;
                        int i3 = c5vs.A00;
                        if (i2 > 0 && i3 > 0) {
                            C5VV c5vv = c5vs.A0O;
                            if (c5vv == C5VV.A03) {
                                exifOrientation = i3 > i2 ? ExifOrientation.A07 : ExifOrientation.A04;
                            } else if (c5vv == C5VV.A04) {
                                if (exifOrientation != ExifOrientation.A04 && exifOrientation != ExifOrientation.A05) {
                                    if (exifOrientation == ExifOrientation.A06) {
                                        if (i3 < i2) {
                                        }
                                    }
                                }
                            }
                        }
                        Canvas canvas = new Canvas(bitmapA02);
                        Uri uri2 = c5vs.A0E;
                        if (c5vs.A0W == null) {
                            z = false;
                        } else {
                            exifOrientation = ExifOrientation.A04;
                            z = true;
                        }
                        boolean z2 = c5vs.A17;
                        int iA00 = C0RE.A00(exifOrientation);
                        if (iA00 == 0 || iA00 == 180) {
                            width = canvas.getWidth();
                            height = canvas.getHeight();
                        } else {
                            width = canvas.getHeight();
                            height = canvas.getWidth();
                        }
                        Rect rect = new Rect(0, 0, width, height);
                        C2DT c2dt = (C2DT) C272118f.A01(32785);
                        C2F8 c2f8A01 = C2F8.A01(uri2);
                        c2f8A01.A06 = new C78303kQ(rect.width(), rect.height());
                        C4AG c4agA09 = c2dt.A09(c2f8A01.A04(), CallerContext.A06(C5VN.class));
                        SettableFuture settableFutureA0f = C18N.A0f();
                        c4agA09.DDv(new IEB(canvas, rect, exifOrientation, this, settableFutureA0f, z, z2), C1E5.A01);
                        try {
                            try {
                                settableFutureA0f.get();
                            } catch (InterruptedException | ExecutionException e) {
                                AbstractC19000nL.A01(C5VN.class, "Failed to draw overlay thumbnail bitmap", e);
                            }
                            c4agA09.AGF();
                        } catch (Throwable th) {
                            c4agA09.AGF();
                            throw th;
                        }
                    }
                    File fileA01 = ((N22) C1C7.A04(fbUserSession, 114893)).A01("thumbnail", ".jpg");
                    Preconditions.checkNotNull(fileA01);
                    fileOutputStream = new FileOutputStream(fileA01);
                    bitmapA02.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    c5vs.A0F = Uri.fromFile(fileA01);
                    return;
                }
                rectA0G = new Rect((int) (rectF.left * bitmapA02.getWidth()), (int) (c5vs.A0C.top * bitmapA02.getHeight()), (int) (c5vs.A0C.right * bitmapA02.getWidth()), (int) (c5vs.A0C.bottom * bitmapA02.getHeight()));
                bitmapA02.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                c5vs.A0F = Uri.fromFile(fileA01);
                return;
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
            Preconditions.checkArgument(AnonymousClass001.A1S(bitmapA02.getConfig()));
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rectA0G.width(), rectA0G.height(), bitmapA02.getConfig());
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            if (c5vs.A17) {
                Matrix matrix = new Matrix();
                matrix.preScale(-1.0f, 1.0f, rectA0G.width() / 2, 0.0f);
                canvas2.setMatrix(matrix);
            }
            canvas2.drawBitmap(bitmapA02, -rectA0G.left, -rectA0G.top, (Paint) null);
            bitmapA02 = bitmapCreateBitmap;
            if (c5vs.A0E != null) {
            }
            File fileA012 = ((N22) C1C7.A04(fbUserSession, 114893)).A01("thumbnail", ".jpg");
            Preconditions.checkNotNull(fileA012);
            fileOutputStream = new FileOutputStream(fileA012);
        } catch (IOException | IllegalArgumentException e2) {
            C18960nH.A0H("MediaResourceHelper_VideoThumbnailException", "Couldn't add video thumbnail", e2);
            CP3 cp32 = new CP3("Could not extract video meta data");
            cp32.errorCode = 3;
            throw cp32;
        }
    }

    public void A0E(C5VS c5vs, boolean z, boolean z2) throws CP3 {
        int i;
        if (c5vs.A04 == 0 || c5vs.A00 == 0 || c5vs.A08 == 0 || z) {
            try {
                EFY efyAT6 = ((InterfaceC55713RnE) this.A09.get()).AT6(c5vs.A0G);
                int i2 = efyAT6.A0B;
                ImmutableBiMap immutableBiMap = C0RE.A00;
                ExifOrientation exifOrientation = ExifOrientation.A04;
                ExifOrientation exifOrientationA02 = C0RE.A02(exifOrientation, i2);
                c5vs.A04(exifOrientationA02);
                int i3 = efyAT6.A0C;
                if (i3 > 0 && (i = efyAT6.A0A) > 0) {
                    if (c5vs.A0R != C5VO.A03 || c5vs.A04 <= 0 || c5vs.A00 <= 0) {
                        if (!z2 || exifOrientationA02 == exifOrientation || exifOrientationA02 == ExifOrientation.A05) {
                            c5vs.A04 = i3;
                            c5vs.A00 = i;
                        } else {
                            c5vs.A04 = i;
                            c5vs.A00 = i3;
                        }
                    }
                    c5vs.A03 = efyAT6.A09;
                }
                long j = efyAT6.A0D;
                if (j >= 0 || !C18N.A1X(C1CO.A03(), 72341328168688409L)) {
                    c5vs.A08 = j;
                } else {
                    c5vs.A08 = 0L;
                }
                String str = efyAT6.A02;
                if (str != null) {
                    c5vs.A0p = str;
                }
                Integer numA00 = AbstractC50895OgZ.A00(C1CO.A03(), str);
                if (numA00 == null) {
                    numA00 = 0;
                }
                String str2 = efyAT6.A06;
                if (str2 == null) {
                    str2 = "";
                }
                if (!str2.isEmpty() || numA00.intValue() > 0) {
                    c5vs.A0c = new WearablesAttributionMessageMetadata(numA00.intValue(), str2, false);
                }
            } catch (Exception unused) {
                CP3 cp3 = new CP3("Failed to extract video");
                cp3.errorCode = 4;
                throw cp3;
            }
        }
    }
}

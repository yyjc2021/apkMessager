package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaIdKey;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.ipc.media.data.OriginalMediaData;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiS */
/* loaded from: classes10.dex */
public final class C53910QiS {
    public static final String[] A04 = {"mediaprovider_uri"};
    public final Context A00 = FbInjector.A00();
    public final C273418w A01 = C273318u.A00(148455);
    public final C273418w A02 = C273518x.A00(98594);
    public final C273418w A03 = C273318u.A00(148454);

    public static final boolean A00(Uri uri) {
        return C0CP.A03(uri) || C0CP.A02(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x02ac A[Catch: all -> 0x0322, TRY_ENTER, TryCatch #2 {all -> 0x0322, blocks: (B:252:0x01c0, B:254:0x01ca, B:256:0x01db, B:258:0x0219, B:260:0x0221, B:261:0x0223, B:263:0x022b, B:264:0x022d, B:266:0x0233, B:269:0x023d, B:271:0x0243, B:273:0x025f, B:275:0x0276, B:276:0x0282, B:277:0x0284, B:267:0x0238, B:279:0x028c, B:281:0x0297, B:282:0x02a0, B:287:0x02ac, B:289:0x02b5, B:290:0x02b9, B:292:0x02c1, B:293:0x02c5, B:295:0x02ce, B:296:0x02d2, B:298:0x02e6, B:301:0x02f3, B:300:0x02ec, B:302:0x02f6, B:283:0x02a4, B:303:0x02fd, B:311:0x031d, B:312:0x0321, B:243:0x0187, B:245:0x018d, B:247:0x01a5), top: B:336:0x0187, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x030e  */
    @Deprecated(message = "")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MediaItem A01(Uri uri, OriginalMediaData originalMediaData, Integer num, Integer num2, String str, String str2, String str3, boolean z) {
        int i;
        Context context;
        Cursor cursorA01;
        String string;
        Cursor cursorA08;
        C0M4 c0m4;
        String str4;
        int columnIndex;
        String str5;
        C24750yX.A0H(num, 1, num2);
        if (uri == null) {
            return null;
        }
        if (C0CP.A03(uri)) {
            i = 65552;
            context = this.A00;
            C24750yX.A0B(context);
            AbstractC93754aD.A13(context);
            String path = uri.getPath();
            if (path == null) {
                throw AnonymousClass001.A0O();
            }
            MimeType mimeTypeA00 = AbstractC47167MdX.A00(C53W.A00(path));
            if (C24750yX.areEqual(MimeType.A02, mimeTypeA00)) {
                C54074Qnm c54074Qnm = (C54074Qnm) C273418w.A0D(this.A01);
                Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                C24750yX.A0D(uri2);
                cursorA08 = c54074Qnm.A07(uri2, "_data = ?", new String[]{path});
                if (cursorA08 == null || !cursorA08.moveToFirst() || ((columnIndex = cursorA08.getColumnIndex("mime_type")) >= 0 && (str5 = AbstractC47167MdX.A00(cursorA08.getString(columnIndex)).rawType) != null && C24750yX.A0W("video/", 1, str5))) {
                    C54074Qnm c54074Qnm2 = (C54074Qnm) C273418w.A0D(this.A01);
                    Uri uri3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    C24750yX.A0D(uri3);
                    cursorA08 = c54074Qnm2.A08(uri3, "_data = ?", new String[]{path});
                }
            } else if (AbstractC18140lj.A0d(mimeTypeA00.rawType, "image/", false)) {
                C54074Qnm c54074Qnm3 = (C54074Qnm) C273418w.A0D(this.A01);
                Uri uri4 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                C24750yX.A0D(uri4);
                cursorA08 = c54074Qnm3.A07(uri4, "_data = ?", new String[]{path});
            } else if (!AbstractC18140lj.A0d(mimeTypeA00.rawType, "video/", false)) {
                cursorA08 = null;
            }
        } else {
            if (!C0CP.A02(uri) && !C0CP.A04(uri)) {
                C18960nH.A0E("MediaItemFactory", StringFormatUtil.formatStrLocaleSafe("Unsupported URI scheme of %s. Supported schemes are 'file', 'content', 'http' and 'https'", uri.getScheme()));
                return null;
            }
            Uri uri5 = uri;
            i = 65552;
            context = this.A00;
            C24750yX.A0B(context);
            AbstractC93754aD.A13(context);
            Uri uriA04 = null;
            if ("downloads".equals(uri.getAuthority())) {
                try {
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, A04, null, 757374955);
                } catch (Exception unused) {
                    C18960nH.A0E("MediaItemFactory", AnonymousClass001.A0Z(uri, "Could not retrieve the media content uri from ", AnonymousClass001.A0k()));
                }
                if (cursorA01 != null) {
                    try {
                        if (cursorA01.moveToFirst() && (string = cursorA01.getString(0)) != null) {
                            uriA04 = C0C4.A04(string);
                        }
                        cursorA01.close();
                        if (uriA04 != null) {
                            uri5 = uriA04;
                        }
                    } finally {
                    }
                }
            }
            try {
                c0m4 = this.A01.A00;
                cursorA08 = ((C54074Qnm) c0m4.get()).A07(uri5, null, null);
            } catch (SQLiteException unused2) {
            }
            if (cursorA08 == null || !cursorA08.moveToFirst()) {
                cursorA08 = ((C54074Qnm) C273418w.A0D(this.A01)).A08(uri5, null, null);
            } else {
                int columnIndex2 = cursorA08.getColumnIndex("mime_type");
                if (columnIndex2 >= 0 && (str4 = AbstractC47167MdX.A00(cursorA08.getString(columnIndex2)).rawType) != null && C24750yX.A0W("video/", 1, str4)) {
                    cursorA08 = ((C54074Qnm) c0m4.get()).A08(uri5, null, null);
                }
            }
        }
        if (cursorA08 != null) {
            try {
                if (cursorA08.moveToFirst()) {
                    boolean zEquals = "com.android.providers.media.documents".equals(uri.getAuthority());
                    C52536Pp3 c52536Pp3 = new C52536Pp3();
                    c52536Pp3.A00 = cursorA08;
                    c52536Pp3.A02 = zEquals;
                    c52536Pp3.A01 = uri;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MediaItem mediaItemA0D = ((C54074Qnm) C273418w.A0D(this.A01)).A0D(c52536Pp3, str2, str3, true, true);
                    if (cursorA08.isClosed()) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    cursorA08.close();
                    return mediaItemA0D;
                }
            } catch (Throwable th) {
                if (cursorA08 == null) {
                    throw th;
                }
                if (cursorA08.isClosed()) {
                    throw AnonymousClass001.A0P("Check failed.");
                }
                cursorA08.close();
                throw th;
            }
        }
        long jA00 = AbstractC53198Q6p.A00(num);
        String path2 = uri.getPath();
        if (path2 == null) {
            throw AnonymousClass001.A0O();
        }
        MimeType mimeTypeA002 = AbstractC47167MdX.A00(C53W.A00(path2));
        MediaItem mediaItemA0S = null;
        if (!C24750yX.areEqual(MimeType.A02, mimeTypeA002)) {
            long jA0N = AbstractC50864Ofz.A0N(path2);
            QlH qlH = new QlH();
            qlH.A06(new MediaIdKey(path2, jA00).toString());
            qlH.A0C = jA00;
            qlH.A04(uri);
            qlH.A0S = str;
            qlH.A0L = str2;
            qlH.A0K = str3;
            qlH.A0F = mimeTypeA002;
            qlH.A0B = jA0N;
            qlH.A0G = originalMediaData;
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, i));
            int i2 = 0;
            if (AbstractC18140lj.A0d(mimeTypeA002.rawType, "image/", false)) {
                qlH.A0E = C24750yX.areEqual(MimeType.A03, mimeTypeA002) ? PeB.A04 : PeB.A03;
                int iA00 = C54035Qmg.A00(path2);
                if (iA00 > 0) {
                    qlH.A07 = iA00;
                }
                Pair pairA02 = C2CG.A02(uri);
                if (pairA02 != null && AbstractC50864Ofz.A07(pairA02) > 0 && AbstractC50864Ofz.A06(pairA02) > 0) {
                    Integer num3 = (Integer) pairA02.first;
                    Integer num4 = (Integer) pairA02.second;
                    int iA0D = AbstractC50863Ofy.A0D(num3);
                    qlH.A08 = iA0D;
                    int iA0D2 = AbstractC50863Ofy.A0D(num4);
                    qlH.A05 = iA0D2;
                    qlH.A02 = AbstractC53800QbW.A00(iA0D, iA0D2, iA00);
                    if (z) {
                        C273418w.A0G(this.A02);
                        C1BN.A09();
                        qlH.A0I = C18N.A1X(C1CO.A08(), 36310568348549596L) ? ((C53888Qi3) C273418w.A0D(this.A03)).A02(path2) : null;
                    }
                }
                mediaItemA0S = AbstractC50866Og1.A0S(qlH);
            } else if (AbstractC18140lj.A0d(mimeTypeA002.rawType, "video/", false)) {
                qlH.A0E = PeB.A04;
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(path2);
                    } catch (Exception unused3) {
                        mediaMetadataRetriever = null;
                        long j = 0;
                        if (mediaMetadataRetriever != null) {
                        }
                        qlH.A0D = j;
                        mediaItemA0S = AbstractC50866Og1.A0S(qlH);
                        if (cursorA08 != null) {
                        }
                        return mediaItemA0S;
                    }
                } catch (RuntimeException unused4) {
                    mediaMetadataRetriever.release();
                    mediaMetadataRetriever = null;
                    long j2 = 0;
                    if (mediaMetadataRetriever != null) {
                    }
                    qlH.A0D = j2;
                    mediaItemA0S = AbstractC50866Og1.A0S(qlH);
                    if (cursorA08 != null) {
                    }
                    return mediaItemA0S;
                }
                long j22 = 0;
                if (mediaMetadataRetriever != null) {
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    int i3 = 0;
                    if (strExtractMetadata != null) {
                        try {
                            i3 = Integer.parseInt(strExtractMetadata);
                        } catch (NumberFormatException unused5) {
                        }
                    }
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    if (strExtractMetadata2 != null) {
                        try {
                            i2 = Integer.parseInt(strExtractMetadata2);
                        } catch (NumberFormatException unused6) {
                        }
                    }
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    int i4 = 0;
                    if (strExtractMetadata3 != null) {
                        try {
                            i4 = Integer.parseInt(strExtractMetadata3);
                        } catch (NumberFormatException unused7) {
                        }
                    }
                    qlH.A08 = i3;
                    qlH.A05 = i2;
                    qlH.A07 = i4;
                    qlH.A02 = AbstractC53800QbW.A00(i3, i2, i4);
                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(9);
                    if (strExtractMetadata4 != null) {
                        try {
                            j22 = Long.parseLong(strExtractMetadata4);
                        } catch (NumberFormatException e) {
                            C18960nH.A0H("MediaItemFactory", "Caught exception reading video duration", e);
                        }
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused8) {
                    }
                }
                qlH.A0D = j22;
                mediaItemA0S = AbstractC50866Og1.A0S(qlH);
            } else {
                C18960nH.A0E("MediaItemFactory", StringFormatUtil.formatStrLocaleSafe("Could not create fallback MediaItem for URI %s", uri.toString()));
            }
        }
        if (cursorA08 != null) {
            if (cursorA08.isClosed()) {
                throw AnonymousClass001.A0P("Check failed.");
            }
            cursorA08.close();
        }
        return mediaItemA0S;
    }

    @Deprecated(message = "")
    public final MediaItem A02(Uri uri, Integer num, Integer num2) {
        C18P.A1I(num, num2);
        return A01(uri, null, num, num2, null, null, null, true);
    }
}

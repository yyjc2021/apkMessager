package p000X;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.Dimension;
import com.facebook.inject.FbInjector;
import com.facebook.ipc.media.MediaItem;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.ipc.media.data.MediaIdKey;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.location.platform.api.Location;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.spherical.photo.metadata.SphericalPhotoData;
import com.facebook.videocodec.base.SphericalMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qnm */
/* loaded from: classes10.dex */
public final class C54074Qnm {
    public static final String[] A06;
    public static final String[] A07;
    public final C273418w A05 = C273518x.A00(114781);
    public final C273418w A01 = C273518x.A00(99493);
    public final C273418w A03 = C273518x.A00(98594);
    public final C273418w A04 = C273318u.A00(148454);
    public final C273418w A02 = AbstractC93734aB.A0b();
    public final Context A00 = FbInjector.A00();

    static {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new String[]{"_id", "_data", "mime_type", "_display_name", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "datetaken", Location.LATITUDE, "longitude", "orientation", "_size", "date_added", "description"});
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            builder.add((Object) "is_favorite");
            builder.add((Object) "generation_modified");
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0F(immutableListBuild);
        A06 = C18N.A1b(immutableListBuild, 0);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        builder2.add((Object[]) new String[]{"_id", "_data", "mime_type", "_display_name", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "datetaken", Location.LATITUDE, "longitude", TraceFieldType.Duration, "_size", "date_added", "description"});
        if (i >= 29) {
            builder2.add((Object) "orientation");
            if (i >= 30) {
                builder2.add((Object) "is_favorite");
                builder2.add((Object) "generation_modified");
            }
        }
        ImmutableList immutableListBuild2 = builder2.build();
        C24750yX.A0F(immutableListBuild2);
        A07 = C18N.A1b(immutableListBuild2, 0);
    }

    public static final Dimension A00(Cursor cursor, C54074Qnm c54074Qnm) {
        try {
            int i = cursor.getInt(4);
            int i2 = cursor.getInt(5);
            if (i != 0 && i2 != 0) {
                return new Dimension(i, i2);
            }
        } catch (Throwable th) {
            InterfaceC09250Jq interfaceC09250JqA04 = ((C51155Ol7) C273418w.A0D(c54074Qnm.A01)).A04("get_dimension_from_media_store", "MediaItemCursorUtil", null, null);
            if (interfaceC09250JqA04 != null) {
                interfaceC09250JqA04.CxF(th);
                interfaceC09250JqA04.report();
                return null;
            }
        }
        return null;
    }

    public static final QlH A01(Cursor cursor, Uri uri, PeB peB, MimeType mimeType, C54074Qnm c54074Qnm, String str, String str2, String str3, long j, boolean z) {
        SphericalPhotoData sphericalPhotoDataA02;
        double d = cursor.getDouble(7);
        double d2 = cursor.getDouble(8);
        if ((d < -90.0d || d > 90.0d) && !Double.isNaN(d)) {
            d = Double.NaN;
        }
        if ((d2 < -180.0d || d2 > 180.0d) && !Double.isNaN(d2)) {
            d2 = Double.NaN;
        }
        QlH qlH = new QlH();
        qlH.A06(new MediaIdKey(str, j).toString());
        qlH.A0E = peB;
        qlH.A04(uri);
        qlH.A0F = mimeType;
        SphericalMetadata sphericalMetadata = null;
        if (z) {
            C273418w.A0G(c54074Qnm.A03);
            C1BN.A09();
            sphericalPhotoDataA02 = C18N.A1X(C1CO.A08(), 36310568348549596L) ? ((C53888Qi3) C273418w.A0D(c54074Qnm.A04)).A02(str) : null;
        } else {
            sphericalPhotoDataA02 = null;
        }
        qlH.A0I = sphericalPhotoDataA02;
        if (z) {
            try {
                sphericalMetadata = ((InterfaceC55713RnE) C273418w.A0D(c54074Qnm.A05)).AT6(uri).A0F;
            } catch (IOException e) {
                C18960nH.A0I("MediaItemCursorUtil", "Fail to read metadata from local video.", e);
                sphericalMetadata = null;
            }
        }
        qlH.A0J = sphericalMetadata;
        qlH.A0S = "CAMERA_ROLL";
        qlH.A02(d);
        qlH.A03(d2);
        qlH.A0L = str2;
        qlH.A0K = str3;
        return qlH;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:70|72|(1:74)(15:87|(1:89)|77|(1:79)|80|(6:82|(3:84|(5:86|137|134|90|93)|107)|108|(2:110|(1:114))|115|(1:117))(2:101|(1:104))|118|(1:120)|121|135|122|125|(1:129)|130|131)|75|(2:77|(0))(0)|80|(0)(0)|118|(0)|121|135|122|125|(2:127|129)|130|131|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x00e8, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x00e9, code lost:
    
        A04((p000X.C51155Ol7) p000X.C273418w.A0D(r14.A01), "get_size_from_media_store", r2);
        r0 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MediaData A02(Cursor cursor, Uri uri, QlH qlH, PeB peB, C54074Qnm c54074Qnm, String str, long j) throws IOException {
        InterfaceC90164Io interfaceC90164IoA0L;
        long j2;
        String string;
        long jLastModified;
        InterfaceC09250Jq interfaceC09250JqA01;
        PeB peB2 = PeB.A04;
        if (peB != peB2) {
            if (peB == PeB.A03) {
                interfaceC90164IoA0L = AbstractC93744aC.A0L(c54074Qnm.A02);
                j2 = 36317225548001452L;
            }
            boolean z = A06(peB, c54074Qnm);
            if (peB != peB2) {
                long j3 = cursor.getLong(9);
                if (j3 == 0) {
                    int iA07 = 0;
                    if (uri.getPath() != null) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            try {
                                try {
                                    try {
                                        mediaMetadataRetriever.setDataSource(uri.getPath());
                                        iA07 = AbstractC50867Og2.A07(mediaMetadataRetriever, 9);
                                    } catch (RuntimeException unused) {
                                        mediaMetadataRetriever.release();
                                    }
                                } catch (Exception e) {
                                    A04((C51155Ol7) C273418w.A0D(c54074Qnm.A01), "get_video_metadata", e);
                                }
                                mediaMetadataRetriever.release();
                            } catch (Exception e2) {
                                A04((C51155Ol7) C273418w.A0D(c54074Qnm.A01), "release_metadata_retriever", e2);
                            }
                        } catch (Throwable th) {
                            try {
                                mediaMetadataRetriever.release();
                                throw th;
                            } catch (Exception e3) {
                                A04((C51155Ol7) C273418w.A0D(c54074Qnm.A01), "release_metadata_retriever", e3);
                                throw th;
                            }
                        }
                    }
                    j3 = iA07;
                }
                if (j3 == 0) {
                    File fileA0G = AnonymousClass001.A0G(uri.toString());
                    if (fileA0G.exists() && (interfaceC09250JqA01 = ((C51155Ol7) C273418w.A0D(c54074Qnm.A01)).A01("zero_video_duration", "MediaItemCursorUtil")) != null) {
                        interfaceC09250JqA01.A8c(TraceFieldType.Uri, fileA0G.getPath());
                        interfaceC09250JqA01.report();
                    }
                }
                qlH.A0D = j3;
                if (z) {
                    qlH.A0U = cursor.getString(12);
                }
            } else if (peB == PeB.A03 && z) {
                qlH.A0P = cursor.getString(12);
            }
            string = cursor.getString(3);
            if (string != null) {
                qlH.A0N = string;
            }
            long j4 = cursor.getLong(10);
            qlH.A0B = j4;
            jLastModified = cursor.getLong(6);
            if (jLastModified == 0 && C18N.A1X(AbstractC93744aC.A0L(c54074Qnm.A02), 36322989396807334L)) {
                jLastModified = AnonymousClass001.A0G(str).lastModified();
            }
            qlH.A0A = jLastModified;
            qlH.A09 = cursor.getLong(11);
            qlH.A0C = j;
            return new MediaData(qlH);
        }
        interfaceC90164IoA0L = AbstractC93744aC.A0L(c54074Qnm.A02);
        j2 = 36317225547804842L;
        if (!C18N.A1X(interfaceC90164IoA0L, j2)) {
            if (A06(peB, c54074Qnm)) {
            }
        }
        if (peB != peB2) {
        }
        string = cursor.getString(3);
        if (string != null) {
        }
        long j42 = cursor.getLong(10);
        qlH.A0B = j42;
        jLastModified = cursor.getLong(6);
        if (jLastModified == 0) {
            jLastModified = AnonymousClass001.A0G(str).lastModified();
        }
        qlH.A0A = jLastModified;
        qlH.A09 = cursor.getLong(11);
        qlH.A0C = j;
        return new MediaData(qlH);
    }

    public static final String A03(C54074Qnm c54074Qnm, C52536Pp3 c52536Pp3) throws Throwable {
        List listA0t;
        if (!c52536Pp3.A02 || !C18N.A1X(AbstractC93744aC.A0L(c54074Qnm.A02), 36317225548198061L)) {
            return c52536Pp3.A00.getString(1);
        }
        Uri uri = c52536Pp3.A01;
        Context context = c54074Qnm.A00;
        Uri uri2 = null;
        if (uri == null || context == null) {
            return null;
        }
        String documentId = DocumentsContract.getDocumentId(uri);
        if (documentId == null) {
            throw AnonymousClass001.A0O();
        }
        List listA04 = AbstractC22352AkD.A0y(":").A04(documentId, 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
            while (listIteratorA0z.hasPrevious()) {
                if (C18P.A09(listIteratorA0z) != 0) {
                    listA0t = C18P.A0t(listA04, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        String str = strArrA1b[0];
        if ("image".equals(str)) {
            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if ("video".equals(str)) {
            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        }
        String[] strArr = {strArrA1b[1]};
        Cursor cursor = null;
        if (uri2 != null) {
            try {
                Cursor cursorA01 = C09J.A01(context.getContentResolver(), uri2, "_id=?", null, new String[]{"_data"}, strArr, 1177538577);
                if (cursorA01 != null) {
                    try {
                        if (cursorA01.moveToFirst()) {
                            String string = cursorA01.getString(cursorA01.getColumnIndexOrThrow("_data"));
                            cursorA01.close();
                            return string;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorA01;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorA01 != null) {
                    cursorA01.close();
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return null;
    }

    public static void A04(C51155Ol7 c51155Ol7, String str, Throwable th) {
        InterfaceC09250Jq interfaceC09250JqA01 = c51155Ol7.A01(str, "MediaItemCursorUtil");
        if (interfaceC09250JqA01 != null) {
            interfaceC09250JqA01.CxF(th);
            interfaceC09250JqA01.report();
        }
    }

    public static final void A05(String str) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "fb_wearable_attribution_metrics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "attribution_metadata");
            c62112rgA0A.A5q(EnumC52253Piy.UNCLASSIFIED, "surface");
            c62112rgA0A.A7f("wearable_media_id", "");
            c62112rgA0A.A7f("surface_content_id", "");
            c62112rgA0A.A7f("surface_content_author_id", "");
            c62112rgA0A.A7f(ECE.A00(689), str);
            c62112rgA0A.Beo();
        }
    }

    public static final boolean A06(PeB peB, C54074Qnm c54074Qnm) {
        InterfaceC90164Io interfaceC90164Io;
        long j;
        C0M4 c0m4 = c54074Qnm.A02.A00;
        if (!C18N.A1X((InterfaceC90164Io) c0m4.get(), 36320167600341035L)) {
            return false;
        }
        if (peB == PeB.A04) {
            interfaceC90164Io = (InterfaceC90164Io) c0m4.get();
            j = 36320167600472109L;
        } else {
            if (peB != PeB.A03) {
                return false;
            }
            interfaceC90164Io = (InterfaceC90164Io) c0m4.get();
            j = 36320167600537646L;
        }
        return C18N.A1X(interfaceC90164Io, j);
    }

    public final Cursor A07(Uri uri, String str, String[] strArr) {
        try {
            return C09J.A01(this.A00.getContentResolver(), uri, str, "", A06, strArr, -665075498);
        } catch (RuntimeException e) {
            A04((C51155Ol7) C273418w.A0D(this.A01), "create_image_cursor", e);
            return null;
        }
    }

    public final Cursor A08(Uri uri, String str, String[] strArr) {
        try {
            return C09J.A01(this.A00.getContentResolver(), uri, str, "", A07, strArr, 1394799416);
        } catch (RuntimeException e) {
            A04((C51155Ol7) C273418w.A0D(this.A01), "create_video_cursor", e);
            return null;
        }
    }

    public final MediaItem A09(Cursor cursor, boolean z, boolean z2) {
        C24750yX.A0G(cursor, 0);
        C52536Pp3 c52536Pp3 = new C52536Pp3();
        c52536Pp3.A00 = cursor;
        c52536Pp3.A02 = false;
        c52536Pp3.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A0D(c52536Pp3, null, null, z, z2);
    }

    public final MediaItem A0A(FbUserSession fbUserSession, MediaItem mediaItem) {
        InputStream inputStreamOpenInputStream;
        C24750yX.A0G(fbUserSession, 0);
        try {
            MediaData mediaData = mediaItem.A00;
            C24750yX.A0G(mediaData, 0);
            QlH qlH = new QlH(mediaData);
            Uri uriA03 = mediaData.A03();
            C272118f.A01(147598);
            try {
                Context context = this.A00;
                C24750yX.A0B(context);
                if (AbstractC165627oS.A0N().A0A()) {
                    C18960nH.A0F("MediaMetadataUtils", "Trying to read image metadata on UI thread");
                }
                try {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriA03);
                } catch (Throwable th) {
                    C18960nH.A0H("MediaMetadataUtils", "exception occurred when reading image exif interface", th);
                }
            } catch (IOException e) {
                C18960nH.A0Q("MediaItemCursorUtil", e, AbstractC10760Rg.A1C("Failed to extract image ExifInterface by MediaMetadataUtilsProvider: ", e));
            }
            if (inputStreamOpenInputStream == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Fail to open ");
                sbA0k.append(uriA03);
                throw AnonymousClass001.A0H(AnonymousClass001.A0e(" input stream", sbA0k));
            }
            try {
                C54098Qox c54098Qox = new C54098Qox(inputStreamOpenInputStream);
                inputStreamOpenInputStream.close();
                String strA0W = c54098Qox.A0W("Model");
                if (strA0W == null) {
                    strA0W = mediaData.photoMakerNote;
                }
                qlH.A0P = strA0W;
                C4A5 c4a5A03 = C1CO.A03();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                if (mobileConfigUnsafeContext.Ac4(72343269493057308L)) {
                    String strA0W2 = c54098Qox.A0W("UserComment");
                    if (strA0W2 == null) {
                        strA0W2 = mediaData.deviceSerialNumber;
                    }
                    qlH.A0M = strA0W2;
                }
                if (mobileConfigUnsafeContext.Ac4(72343269493319456L)) {
                    String strA0W3 = c54098Qox.A0W("Model");
                    if (strA0W3 == null && (strA0W3 = mediaData.photoMakerNote) == null) {
                        strA0W3 = "";
                    }
                    String strA0W4 = c54098Qox.A0W("UserComment");
                    if (strA0W4 == null && (strA0W4 = mediaData.deviceSerialNumber) == null) {
                        strA0W4 = "";
                    }
                    List listA1H = AbstractC16250gj.A1H(strA0W3, strA0W4);
                    if (AbstractC50895OgZ.A01(c4a5A03, listA1H) || AbstractC50895OgZ.A05(listA1H, C24750yX.A07("ray-ban stories")) || AbstractC50895OgZ.A02(c4a5A03, listA1H) || AbstractC50895OgZ.A04(c4a5A03, listA1H)) {
                        String strA0W5 = c54098Qox.A0W("Model");
                        if (strA0W5 == null) {
                            strA0W5 = "";
                        }
                        String strA0k = AbstractC10760Rg.A0k("\"exif_tag_model\":\"", strA0W5, "\",");
                        String str = mediaData.photoMakerNote;
                        if (str == null) {
                            str = "";
                        }
                        String strA0k2 = AbstractC10760Rg.A0k("\"media_data_photo_maker_note\":\"", str, "\",");
                        String strA0W6 = c54098Qox.A0W("UserComment");
                        if (strA0W6 == null) {
                            strA0W6 = "";
                        }
                        String strA0k3 = AbstractC10760Rg.A0k("\"exif_tag_user_comment\":\"", strA0W6, "\",");
                        String str2 = mediaData.deviceSerialNumber;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String strA0k4 = AbstractC10760Rg.A0k("\"media_data_device_serial_number\":\"", str2, "\",");
                        String strA0W7 = c54098Qox.A0W("ImageUniqueID");
                        if (strA0W7 == null) {
                            strA0W7 = "";
                        }
                        String strA0k5 = AbstractC10760Rg.A0k("\"exif_tag_image_unique_id\":\"", strA0W7, "\",");
                        String strA0W8 = c54098Qox.A0W("ImageDescription");
                        A05(AbstractC10760Rg.A16("{", strA0k, strA0k2, strA0k3, strA0k4, strA0k5, AbstractC10760Rg.A0a("\"media_data_tag_image_description\":\"", strA0W8 != null ? strA0W8 : "", '\"'), "}"));
                    }
                }
                return AbstractC50866Og1.A0S(qlH);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C0GM.A00(inputStreamOpenInputStream, th2);
                    throw th3;
                }
            }
        } catch (C55163Rbb unused) {
            return null;
        }
    }

    public final MediaItem A0B(FbUserSession fbUserSession, MediaItem mediaItem, boolean z) {
        int i;
        C24750yX.A0G(fbUserSession, 0);
        try {
            MediaData mediaData = mediaItem.A00;
            C24750yX.A0G(mediaData, 0);
            QlH qlH = new QlH(mediaData);
            if (z) {
                int i2 = mediaData.width;
                if (i2 <= 0 || (i = mediaData.height) <= 0) {
                    String strA05 = mediaItem.A00.A05();
                    if (strA05 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    QlW.A04(null, qlH, strA05);
                } else {
                    QlW.A03(new Dimension(i2, i), qlH, mediaData.orientation);
                }
            }
            C4A5 c4a5A03 = C1CO.A03();
            Uri uriA03 = mediaData.A03();
            C272118f.A01(147598);
            try {
                if (AbstractC165627oS.A0N().A0A()) {
                    C18960nH.A0F("MediaMetadataUtils", "Trying to read image metadata on UI thread");
                }
                try {
                    C53733QZw c53733QZwAT2 = new C54555RAq(AbstractC53315QBw.A00, false).AT2(uriA03);
                    if (c53733QZwAT2 != null) {
                        String str = c53733QZwAT2.A0C;
                        String str2 = str;
                        if (str == null) {
                            str = mediaData.videoDescription;
                        }
                        qlH.A0U = str;
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                        if (mobileConfigUnsafeContext.Ac4(72343269493057308L)) {
                            String str3 = c53733QZwAT2.A0G;
                            if (str3 == null) {
                                str3 = mediaData.deviceSerialNumber;
                            }
                            qlH.A0M = str3;
                        }
                        if (mobileConfigUnsafeContext.Ac4(72343269493319456L)) {
                            String str4 = str2;
                            if (str2 == null && (str4 = mediaData.videoDescription) == null) {
                                str4 = "";
                            }
                            String str5 = c53733QZwAT2.A0G;
                            if (str5 == null && (str5 = mediaData.deviceSerialNumber) == null) {
                                str5 = "";
                            }
                            List listA1H = AbstractC16250gj.A1H(str4, str5);
                            if (AbstractC50895OgZ.A01(c4a5A03, listA1H) || AbstractC50895OgZ.A05(listA1H, C24750yX.A07("ray-ban stories")) || AbstractC50895OgZ.A02(c4a5A03, listA1H) || AbstractC50895OgZ.A04(c4a5A03, listA1H)) {
                                if (str2 == null) {
                                    str2 = "";
                                }
                                String strA0k = AbstractC10760Rg.A0k("\"metadata_comment\":\"", str2, "\",");
                                String str6 = mediaData.videoDescription;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String strA0k2 = AbstractC10760Rg.A0k("\"media_data_video_description\":\"", str6, "\",");
                                String str7 = c53733QZwAT2.A0D;
                                A05(AbstractC10760Rg.A12("{", strA0k, strA0k2, AbstractC10760Rg.A0a("\"metadata_composer\":\"", str7 != null ? str7 : "", '\"'), "}"));
                            }
                        }
                    }
                } catch (IOException e) {
                    C18960nH.A0H("MediaMetadataUtils", "exception occurred when reading video metadata", e);
                }
            } catch (IOException e2) {
                C18960nH.A0Q("MediaItemCursorUtil", e2, AbstractC10760Rg.A1C("Failed to extract video MediaMetadata by MediaMetadataUtilsProvider: ", e2));
            }
            return AbstractC50866Og1.A0S(qlH);
        } catch (C55163Rbb unused) {
            return null;
        }
    }

    public final MediaItem A0C(MediaItem mediaItem) {
        ((C1CI) C272118f.A01(16424)).A00();
        try {
            MediaData mediaData = mediaItem.A00;
            C24750yX.A0G(mediaData, 0);
            QlH qlH = new QlH(mediaData);
            Uri uriA03 = mediaData.A03();
            C272118f.A01(147598);
            try {
                Context context = this.A00;
                C24750yX.A0B(context);
                ((C1CI) C272118f.A01(16424)).A00();
                C54554RAp c54554RAp = new C54554RAp();
                c54554RAp.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    C53733QZw c53733QZwAT2 = c54554RAp.AT2(uriA03);
                    String str = c53733QZwAT2.A0C;
                    if (str == null) {
                        str = mediaData.videoDescription;
                    }
                    qlH.A0U = str;
                    String str2 = c53733QZwAT2.A0G;
                    if (str2 == null) {
                        str2 = mediaData.deviceSerialNumber;
                    }
                    qlH.A0M = str2;
                } catch (IOException e) {
                    C18960nH.A0H("MediaMetadataUtils", "Media3Muxer description extraction had an issue", e);
                }
            } catch (IOException e2) {
                C18960nH.A0Q("MediaItemCursorUtil", e2, AbstractC10760Rg.A1C("Failed to extract video Media3Metadata by MediaMetadataUtilsProvider: ", e2));
            }
            return AbstractC50866Og1.A0S(qlH);
        } catch (C55163Rbb e3) {
            C18960nH.A0Q("MediaItemCursorUtil", e3, AbstractC10760Rg.A1C("Failed to recreateVideoItemWithMedia3MuxerVideoMetadata: ", e3));
            return mediaItem;
        }
    }

    public final MediaItem A0D(C52536Pp3 c52536Pp3, String str, String str2, boolean z, boolean z2) {
        Context context = this.A00;
        C24750yX.A0B(context);
        AbstractC93754aD.A13(context);
        Cursor cursor = c52536Pp3.A00;
        int columnIndex = cursor.getColumnIndex("mime_type");
        if (columnIndex >= 0) {
            MimeType mimeTypeA00 = AbstractC47167MdX.A00(cursor.getString(columnIndex));
            String str3 = mimeTypeA00.rawType;
            if (str3 == null || !C24750yX.A0W("video/", 1, str3)) {
                MimeType mimeType = MimeType.A00;
                if (mimeTypeA00.equals(mimeType)) {
                    Cursor cursor2 = c52536Pp3.A00;
                    QlH qlH = new QlH();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(cursor2.getLong(0));
                    sbA0k.append('|');
                    qlH.A06(AnonymousClass001.A0e(cursor2.getString(0), sbA0k));
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    qlH.A04(uri);
                    qlH.A0E = PeB.A02;
                    qlH.A0F = mimeType;
                    qlH.A0C = cursor2.getLong(0);
                    qlH.A05 = cursor2.getInt(0);
                    return AbstractC50866Og1.A0S(qlH);
                }
                try {
                    long j = c52536Pp3.A00.getLong(0);
                    PeB peB = C24750yX.areEqual(MimeType.A03, mimeTypeA00) ? PeB.A04 : PeB.A03;
                    Cursor cursor3 = c52536Pp3.A00;
                    String strA03 = A03(this, c52536Pp3);
                    if (strA03 == null || strA03.length() == 0) {
                        throw new C55180Rbt();
                    }
                    Uri uriA0S = AbstractC50864Ofz.A0S(strA03);
                    int i = cursor3.getInt(9);
                    Dimension dimensionA00 = A00(cursor3, this);
                    if (dimensionA00 == null) {
                        dimensionA00 = C54035Qmg.A03(strA03);
                    }
                    C24750yX.A0F(uriA0S);
                    QlH qlHA01 = A01(cursor3, uriA0S, peB, mimeTypeA00, this, strA03, str, str2, j, z);
                    QlW.A02(cursor3, qlHA01, 13);
                    QlW.A01(cursor3, qlHA01, 14);
                    QlW.A03(dimensionA00, qlHA01, i);
                    PeB peB2 = PeB.A04;
                    if (A06(peB2, this)) {
                        qlHA01.A0P = cursor3.getString(12);
                    }
                    MediaData mediaDataA02 = A02(cursor3, uriA0S, qlHA01, peB, this, strA03, j);
                    return mediaDataA02.type == peB2 ? new MediaItem(mediaDataA02) : new MediaItem(mediaDataA02);
                } catch (C55180Rbt e) {
                    InterfaceC09250Jq interfaceC09250JqA04 = ((C51155Ol7) C273418w.A0D(this.A01)).A04("create_as_photo_item", "MediaItemCursorUtil", null, null);
                    if (interfaceC09250JqA04 == null) {
                        return null;
                    }
                    interfaceC09250JqA04.CxF(e);
                    interfaceC09250JqA04.report();
                    return null;
                } catch (Throwable th) {
                    InterfaceC09250Jq interfaceC09250JqA03 = ((C51155Ol7) C273418w.A0D(this.A01)).A03("create_as_photo_item", "MediaItemCursorUtil", null, null);
                    if (interfaceC09250JqA03 == null) {
                        return null;
                    }
                    interfaceC09250JqA03.CxF(th);
                    interfaceC09250JqA03.report();
                    return null;
                }
            }
            try {
                long j2 = c52536Pp3.A00.getLong(0);
                String strA032 = A03(this, c52536Pp3);
                Cursor cursor4 = c52536Pp3.A00;
                if (strA032 == null || strA032.length() == 0) {
                    throw new C55180Rbt();
                }
                Uri uriA0S2 = AbstractC50864Ofz.A0S(strA032);
                PeB peB3 = PeB.A04;
                C24750yX.A0F(uriA0S2);
                QlH qlHA012 = A01(cursor4, uriA0S2, peB3, mimeTypeA00, this, strA032, str, str2, j2, z);
                if (z2) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        QlW.A00(cursor4, qlHA012);
                    } else {
                        QlW.A04(A00(cursor4, this), qlHA012, strA032);
                    }
                }
                if (A06(peB3, this)) {
                    qlHA012.A0U = cursor4.getString(12);
                }
                QlW.A02(cursor4, qlHA012, 14);
                QlW.A01(cursor4, qlHA012, 15);
                return new MediaItem(A02(cursor4, uriA0S2, qlHA012, peB3, this, strA032, j2));
            } catch (C55163Rbb | C55180Rbt e2) {
                C18960nH.A0H("MediaItemCursorUtil", "createAsVideoItem", e2);
            } catch (Throwable th2) {
                InterfaceC09250Jq interfaceC09250JqA032 = ((C51155Ol7) C273418w.A0D(this.A01)).A03("create_as_video_item", "MediaItemCursorUtil", null, null);
                if (interfaceC09250JqA032 != null) {
                    interfaceC09250JqA032.CxF(th2);
                    interfaceC09250JqA032.report();
                }
            }
        }
        return null;
    }
}

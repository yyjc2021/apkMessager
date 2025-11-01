package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KaQ */
/* loaded from: classes8.dex */
public final class RunnableC43182KaQ implements Runnable {
    public static final String __redex_internal_original_name = "LocalMediaShareMiddlewareProviderKt$processOriginalUris$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C207739tU A01;
    public final /* synthetic */ C36556HYj A02;
    public final /* synthetic */ AnonymousClass473 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ Map A08;
    public final /* synthetic */ Map A09;
    public final /* synthetic */ AtomicInteger A0A;
    public final /* synthetic */ Function1 A0B;

    public RunnableC43182KaQ(Context context, C207739tU c207739tU, C36556HYj c36556HYj, AnonymousClass473 anonymousClass473, String str, String str2, String str3, List list, Map map, Map map2, AtomicInteger atomicInteger, Function1 function1) {
        this.A03 = anonymousClass473;
        this.A07 = list;
        this.A04 = str;
        this.A06 = str2;
        this.A00 = context;
        this.A0A = atomicInteger;
        this.A05 = str3;
        this.A09 = map;
        this.A02 = c36556HYj;
        this.A08 = map2;
        this.A01 = c207739tU;
        this.A0B = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.facebook.messaging.media.photoquality.PhotoQuality, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.facebook.messaging.media.photoquality.PhotoQuality] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? photoQuality;
        String path;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        int iAxI = (int) mobileConfigUnsafeContext.AxI(36606629034401766L);
        int i = 320;
        if (iAxI != 0) {
            i = 720;
            if (iAxI != 1) {
                if (iAxI == 2) {
                    i = AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                } else if (iAxI == 3) {
                    i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                } else if (iAxI == 4) {
                    i = 4096;
                } else if (iAxI == 5) {
                    i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                }
            }
        }
        int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36606629034532840L);
        if (iAxI2 > 0) {
            PhotoQuality photoQuality2 = new PhotoQuality();
            photoQuality.A01 = i;
            photoQuality.A00 = iAxI2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            photoQuality = photoQuality2;
        } else {
            photoQuality = new PhotoQuality(i);
        }
        List<Uri> list = this.A07;
        Context context = this.A00;
        AtomicInteger atomicInteger = this.A0A;
        String str = this.A05;
        Map map = this.A09;
        C36556HYj c36556HYj = this.A02;
        Map map2 = this.A08;
        String str2 = this.A04;
        C207739tU c207739tU = this.A01;
        String str3 = this.A06;
        Function1 function1 = this.A0B;
        int i2 = 0;
        for (Uri uri : list) {
            ContentResolver contentResolver = context.getContentResolver();
            C24750yX.A0C(contentResolver);
            String type = contentResolver.getType(uri);
            if (type == null) {
                type = "image";
            }
            Integer num = AbstractC18130li.A0V(type, "image", false) ? C0RG.A00 : C0RG.A01;
            C23943BRu c23943BRu = new C23943BRu(atomicInteger.getAndIncrement(), str);
            if (num == C0RG.A01) {
                map.put(c23943BRu, uri);
                ((Handler) c36556HYj.A0E.getValue()).post(new RunnableC43074KWw(c23943BRu, c36556HYj, AbstractC41111JcK.A00(num)));
            } else {
                InterfaceC55900Rs2 interfaceC55900Rs2 = (InterfaceC55900Rs2) AbstractC272018e.A07(context, 148266);
                int i3 = photoQuality.A01;
                int i4 = photoQuality.A00;
                if (C24750yX.areEqual(uri.getScheme(), "content")) {
                    Cursor cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, new String[]{"_data"}, null, -606391200);
                    if (cursorA01 != null) {
                        try {
                            if (cursorA01.moveToFirst()) {
                                path = cursorA01.getString(cursorA01.getColumnIndexOrThrow("_data"));
                                cursorA01.close();
                                if (path == null) {
                                    C78333kU.A00.A05(AbstractC22351AkC.A00(333), "filePath is null", null);
                                } else {
                                    Bitmap bitmapCtq = interfaceC55900Rs2.Ctq(path, i3, i3);
                                    C24750yX.A0C(bitmapCtq);
                                    map2.put(c23943BRu, bitmapCtq);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    bitmapCtq.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    Integer numValueOf = Integer.valueOf(bitmapCtq.getByteCount());
                                    int iA00 = AbstractC41111JcK.A00(num);
                                    C0K4 c0k4 = c36556HYj.A0E;
                                    ((Handler) c0k4.getValue()).post(new RunnableC43074KWw(c23943BRu, c36556HYj, iA00));
                                    C24750yX.A0F(byteArray);
                                    C24750yX.A0G(byteArray, 0);
                                    ArrayList arrayList = c36556HYj.A09;
                                    C24750yX.A0G(arrayList, 2);
                                    ((Handler) c0k4.getValue()).post(new KY2(c23943BRu, c36556HYj, arrayList, byteArray));
                                    String strA01 = AbstractC41111JcK.A01(num);
                                    int i5 = c23943BRu.A00;
                                    String strA0e = AbstractC10760Rg.A0e(strA01, "_compressed", '_', i5);
                                    int length = byteArray.length;
                                    ECG.A1T(strA0e, linkedHashMapA10, length);
                                    AbstractC36436HSr.A1U(numValueOf, AbstractC10760Rg.A0e(strA01, "_uncompressed", '_', i5), linkedHashMapA10);
                                    ECG.A1T(AbstractC10760Rg.A0e(strA01, "_compression_quality", '_', i5), linkedHashMapA10, photoQuality.A00);
                                    i2 += length;
                                    long jAxI = mobileConfigUnsafeContext.AxI(36606629034729449L);
                                    QuickPerformanceLogger quickPerformanceLogger = c207739tU.A01;
                                    quickPerformanceLogger.markerStart(592451285, i5);
                                    quickPerformanceLogger.markerAnnotate(592451285, i5, AbstractC165597oP.A00(586), String.valueOf(i5));
                                    quickPerformanceLogger.markerAnnotate(592451285, i5, "local_call_id", str2);
                                    quickPerformanceLogger.markerAnnotate(592451285, i5, AnonymousClass000.A00(326), str3);
                                    quickPerformanceLogger.markerAnnotate(592451285, i5, AnonymousClass000.A00(77), String.valueOf(length));
                                    ScheduledFuture<?> scheduledFutureSchedule = AbstractC93754aD.A0z(c207739tU.A00).schedule(new KZU(C1BN.A03(), c207739tU, str2, str3, i5, jAxI), jAxI, TimeUnit.SECONDS);
                                    C24750yX.A0C(scheduledFutureSchedule);
                                    JJ3.A00.put(Integer.valueOf(i5), scheduledFutureSchedule);
                                    J2K j2k = new J2K();
                                    j2k.A00 = uri;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    function1.invoke(j2k);
                                }
                            } else {
                                cursorA01.close();
                                path = uri.getPath();
                                if (path == null) {
                                }
                            }
                        } finally {
                        }
                    } else {
                        path = uri.getPath();
                        if (path == null) {
                        }
                    }
                }
            }
        }
        linkedHashMapA10.put("num_media_shared", String.valueOf(list.size()));
        ECG.A1T(AbstractC93724aA.A00(209), linkedHashMapA10, i2);
        ECG.A1T("photo_quality_level", linkedHashMapA10, iAxI);
        linkedHashMapA10.put(AbstractC93724aA.A00(393), String.valueOf(photoQuality.A01));
        AbstractC78323kT.A00(EnumC78313kS.A11, null, str2, str3, linkedHashMapA10);
    }
}

package p000X;

import android.content.Context;
import com.facebook.profilo.mmapbuf.reader.MmapBufferHeaderReader;
import java.io.File;
import java.util.HashMap;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.020 */
/* loaded from: classes.dex */
public final class AnonymousClass020 {
    public static TreeSet A00;
    public static volatile boolean A01;

    public static void A01() {
        A01 = true;
    }

    public static HashMap A00(Context context, String str, String str2, String... strArr) {
        boolean zAdd;
        File[] fileArrA02;
        long traceId;
        long longContext;
        if (A01) {
            if (C01l.A06() && C055401p.A0C != null) {
                File[] fileArrA022 = new C055301o(C01l.A00().A03.A04).A02(str);
                HashMap mapA0w = AnonymousClass001.A0w();
                if (fileArrA022 == null) {
                    return mapA0w;
                }
                for (File file : fileArrA022) {
                    HashMap mapA00 = C0z0.A00(file, str2, strArr, true);
                    if (mapA00 != null) {
                        mapA0w.putAll(mapA00);
                    }
                }
                return mapA0w;
            }
            if (context != null) {
                synchronized (AnonymousClass020.class) {
                    TreeSet treeSet = A00;
                    if (treeSet == null) {
                        treeSet = new TreeSet();
                        A00 = treeSet;
                    }
                    C24720yU c24720yU = new C24720yU();
                    c24720yU.A00 = str;
                    c24720yU.A01 = str2;
                    c24720yU.A02 = strArr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    zAdd = treeSet.add(c24720yU);
                }
                if (zAdd) {
                    File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0F(context.getFilesDir(), "profilo"), "mmap_buffer");
                    if (!fileA0F.exists()) {
                        fileA0F = null;
                    }
                    if (fileA0F != null && (fileArrA02 = new C055301o(fileA0F).A02(str)) != null) {
                        MmapBufferHeaderReader mmapBufferHeaderReader = new MmapBufferHeaderReader();
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        for (File file2 : fileArrA02) {
                            synchronized (C055301o.A01) {
                                traceId = mmapBufferHeaderReader.readTraceId(file2.getAbsolutePath());
                                longContext = mmapBufferHeaderReader.readLongContext(file2.getAbsolutePath());
                            }
                            if (traceId != 0) {
                                mapA0w2.put(Long.valueOf(longContext), C06N.A02(traceId));
                            }
                        }
                        return mapA0w2;
                    }
                }
            }
        }
        return AnonymousClass001.A0w();
    }
}

package p000X;

import android.text.TextUtils;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19550oF {
    public static String A00(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0F(file, "report_source"), "report_source_ref.txt");
        if (!fileA0F.exists()) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F);
        while (true) {
            try {
                String line = bufferedReaderA0E.readLine();
                if (line == null) {
                    String string = sbA0k.toString();
                    bufferedReaderA0E.close();
                    return string;
                }
                sbA0k.append(line);
                sbA0k.append('\n');
            } catch (Throwable th) {
                try {
                    bufferedReaderA0E.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
    }

    @NeverInline
    public static String A02(Map map) {
        String strA0c = AnonymousClass001.A0c("fb.test_name", map);
        String strA0c2 = AnonymousClass001.A0c("fb.test_execution_uuid", map);
        if (TextUtils.isEmpty(strA0c) && TextUtils.isEmpty(strA0c2)) {
            return null;
        }
        return AbstractC10760Rg.A12("{\"test_name\":\"", strA0c, "\",\"test_execution_uuid\":\"", strA0c2, "\"}");
    }

    @NeverInline
    public static String A01(String str) {
        String strA02 = AbstractC12590aM.A02(str);
        return TextUtils.isEmpty(strA02) ? System.getProperty(str) : strA02;
    }

    public static HashMap A03() {
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA01 = A01("ig.ig_server_rev_hash");
        if (!TextUtils.isEmpty(strA01)) {
            mapA0w.put("ig.ig_server_rev_hash", strA01);
        }
        String strA012 = A01("fb.report_source");
        if (!TextUtils.isEmpty(strA012)) {
            mapA0w.put("fb.report_source", strA012);
            String strA013 = A01("fb.testing.build_target");
            if (!TextUtils.isEmpty(strA013)) {
                mapA0w.put("fb.testing.build_target", strA013);
            }
            String strA014 = A01("fb.test_name");
            if (!TextUtils.isEmpty(strA014)) {
                mapA0w.put("fb.test_name", strA014);
            }
            String strA015 = A01("fb.test_execution_uuid");
            if (!TextUtils.isEmpty(strA015)) {
                mapA0w.put("fb.test_execution_uuid", strA015);
            }
        }
        return mapA0w;
    }
}

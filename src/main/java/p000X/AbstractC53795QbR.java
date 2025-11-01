package p000X;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.QbR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53795QbR {
    public static ArrayList A00(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String methodName = stackTraceElement.getMethodName();
            String className = stackTraceElement.getClassName();
            if (!methodName.contains("getThreadStackTrace") && ((!className.contains("java.lang.Thread") || !methodName.contains("getStackTrace")) && !className.contains("com.facebook.common.fury") && !className.contains("com.facebook.fury"))) {
                arrayListA0t.add(stackTraceElement);
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Context context, String str, JSONObject jSONObject) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA0F;
        File filesDir = context.getFilesDir();
        try {
        } catch (IOException e) {
            C18960nH.A0Q("StacktraceFlowCollectorUtil", e, "Error while trying to control file location and content.");
        }
        if (!TextUtils.isEmpty(str)) {
            fileA0F = AnonymousClass001.A0F(filesDir, str);
            File parentFile = fileA0F.getParentFile();
            AnonymousClass066.A00(parentFile);
            if (!parentFile.getCanonicalPath().equals(filesDir.getCanonicalPath())) {
                fileA0F = AnonymousClass001.A0F(filesDir, "fury_stacktrace_flow_collector_output.json");
            }
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(fileA0F.getName(), 0);
            try {
                fileOutputStreamOpenFileOutput.write(jSONObject.toString().getBytes());
                fileA0F.getCanonicalPath();
                fileOutputStreamOpenFileOutput.close();
            } finally {
            }
        } catch (IOException e2) {
            C18960nH.A0H("StacktraceFlowCollectorUtil", "Failed writing json to FileOutputStream", e2);
        }
    }

    public static void A02(List list, JSONObject jSONObject) throws JSONException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sbA0k.append(it.next());
        }
        jSONObject.put("stacktrace", sbA0k.toString());
    }
}

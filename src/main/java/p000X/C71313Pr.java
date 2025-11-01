package p000X;

import android.os.Build;
import android.os.Debug;
import com.facebook.errorreporting.field.ReportFieldString;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.3Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71313Pr implements InterfaceC13230bV {
    public static Method A00;
    public static final C71313Pr A01 = new C71313Pr();

    public static C71313Pr A00() {
        return A01;
    }

    public static void A01(Debug.MemoryInfo memoryInfo, String str, Method method, JSONObject jSONObject, int i) {
        try {
            Object objInvoke = method.invoke(memoryInfo, Integer.valueOf(i));
            if (objInvoke == null) {
                return;
            }
            jSONObject.put(str, String.valueOf(((Integer) objInvoke).intValue()));
        } catch (Throwable unused) {
        }
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0O;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        ReportFieldString reportFieldString = AbstractC19630oQ.A7d;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Iterator itA12 = AnonymousClass001.A12(memoryInfo.getMemoryStats());
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
            }
            if (A00 == null) {
                Method declaredMethod = Debug.MemoryInfo.class.getDeclaredMethod("getOtherPrivate", Integer.TYPE);
                A00 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Method method = A00;
            if (method != null) {
                A01(memoryInfo, "summary.other-so", method, jSONObjectA15, 6);
                A01(memoryInfo, "summary.other-jar", A00, jSONObjectA15, 7);
                A01(memoryInfo, "summary.other-apk", A00, jSONObjectA15, 8);
                A01(memoryInfo, "summary.other-ttf", A00, jSONObjectA15, 9);
                A01(memoryInfo, "summary.other-dex", A00, jSONObjectA15, 10);
                A01(memoryInfo, "summary.other-oat", A00, jSONObjectA15, 11);
                if (Build.VERSION.SDK_INT >= 30) {
                    A01(memoryInfo, "summary.other-zyogte-code-cache", A00, jSONObjectA15, 23);
                    A01(memoryInfo, "summary.other-app-code-cache", A00, jSONObjectA15, 24);
                }
            }
        } catch (Throwable unused) {
        }
        c19700oY.A0A(reportFieldString, jSONObjectA15.toString());
    }
}

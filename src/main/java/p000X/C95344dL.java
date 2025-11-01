package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.4dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95344dL extends AbstractC23570vN {
    public final Context A00;
    public final Handler A01;
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:7:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95344dL(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A00 = ((C0K2) c0ly).A01;
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (!"samsung".equalsIgnoreCase(Build.MANUFACTURER) || c0lyA0T == null) {
            z = false;
        } else {
            AbstractC93764aE.A0g();
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36316787461271146L)) {
            }
        }
        this.A02 = z;
        this.A01 = c0ly.Aav();
    }

    public static void A00(C058002x c058002x, C95344dL c95344dL, String str) {
        try {
            Class clsA01 = c058002x.A01(str);
            if (clsA01 != null) {
                Context context = c95344dL.A00;
                Object systemService = context.getSystemService((Class<Object>) clsA01);
                if (systemService == null) {
                    Method methodA04 = c058002x.A04(clsA01, "getInstance", Context.class);
                    if (methodA04 == null) {
                        return;
                    }
                    methodA04.setAccessible(true);
                    systemService = methodA04.invoke(null, context);
                    if (systemService == null) {
                        return;
                    }
                }
                Field fieldA03 = c058002x.A03(systemService.getClass(), "mContext");
                if (fieldA03 != null) {
                    fieldA03.setAccessible(true);
                    fieldA03.set(systemService, context);
                }
            }
        } catch (Throwable th) {
            c95344dL.A08(th);
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "SamsungContextLeakFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A02) {
            this.A01.postDelayed(new Runnable() { // from class: X.5Uh
                public static final String __redex_internal_original_name = "SamsungContextLeakFixer$1";

                @Override // java.lang.Runnable
                public void run() {
                    C95344dL c95344dL = this.A00;
                    C058002x c058002xA00 = C058002x.A00();
                    C95344dL.A00(c058002xA00, c95344dL, "com.samsung.android.content.clipboard.SemClipboardManager");
                    C95344dL.A00(c058002xA00, c95344dL, "android.sec.clipboard.ClipboardUIManager");
                    C95344dL.A00(c058002xA00, c95344dL, "com.samsung.android.emergencymode.SemEmergencyManager");
                }
            }, 180000L);
        }
    }
}

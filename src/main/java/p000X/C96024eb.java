package p000X;

import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Locale;

/* renamed from: X.4eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96024eb extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "OppoLooperSupervisorFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (Build.VERSION.SDK_INT <= 30) {
            if (!AbstractC93744aC.A0y("oppo").contains(Build.BRAND.toLowerCase(Locale.US)) || AbstractC93734aB.A0T(this) == null) {
                return;
            }
            AbstractC93764aE.A0g();
            if (C18N.A1X(C1CO.A08(), 36316787469004462L)) {
                ApiExemption.removeRestriction_DO_NOT_USE();
                try {
                    Field fieldA0r = AnonymousClass001.A0r(Class.forName("android.os.OppoDebug"), "LOOPER_DELAY");
                    if (!Modifier.isFinal(fieldA0r.getModifiers())) {
                        fieldA0r.set(null, Integer.MAX_VALUE);
                        return;
                    }
                    Field fieldA0r2 = AnonymousClass001.A0r(Field.class, "accessFlags");
                    int modifiers = fieldA0r.getModifiers();
                    fieldA0r2.setInt(fieldA0r, modifiers & (-17));
                    fieldA0r.set(null, Integer.MAX_VALUE);
                    fieldA0r2.setInt(fieldA0r, modifiers | 16);
                } catch (Throwable th) {
                    A08(th);
                }
            }
        }
    }
}

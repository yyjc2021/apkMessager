package p000X;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8IV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8IV {
    public final C8IW A00;
    public final C8IU A01;
    public final ClassLoader A02;

    public C8IV(C8IU c8iu, ClassLoader classLoader) {
        this.A02 = classLoader;
        this.A01 = c8iu;
        this.A00 = new C8IW(classLoader);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(String str, Function0 function0) {
        StringBuilder sb;
        String str2;
        try {
            boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            sb = AnonymousClass001.A0k();
            str2 = "ClassNotFound: ";
            sb.append(str2);
            if (str == null) {
                str = "";
            }
            sb.append(str);
            Log.e("ReflectionGuard", sb.toString());
            return false;
        } catch (NoSuchMethodException unused2) {
            sb = new StringBuilder();
            str2 = "NoSuchMethod: ";
            sb.append(str2);
            if (str == null) {
            }
            sb.append(str);
            Log.e("ReflectionGuard", sb.toString());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WindowLayoutComponent A01() {
        boolean z;
        C8IW c8iw = this.A00;
        try {
            new C186568qF(c8iw, 0).invoke();
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (A00("WindowExtensionsProvider#getWindowExtensions is not valid", new C186568qF(c8iw, 1)) && A00("WindowExtensions#getWindowLayoutComponent is not valid", new C186568qF(this, 6))) {
            z = true;
            if (!A00("FoldingFeature class is not valid", new C186568qF(this, 3))) {
            }
        } else {
            z = false;
        }
        boolean zA00 = false;
        if (z) {
            int iA00 = C8IX.A00();
            if (iA00 == 1) {
                zA00 = A00(AbstractC10760Rg.A0k("WindowLayoutComponent#addWindowLayoutInfoListener(", Activity.class.getName(), ", java.util.function.Consumer) is not valid"), new C186568qF(this, 4));
            } else if (2 <= iA00) {
                if (A00(AbstractC10760Rg.A0k("WindowLayoutComponent#addWindowLayoutInfoListener(", Activity.class.getName(), ", java.util.function.Consumer) is not valid"), new C186568qF(this, 4))) {
                    zA00 = true;
                    if (!A00(AbstractC10760Rg.A0k("WindowLayoutComponent#addWindowLayoutInfoListener(", Context.class.getName(), ", androidx.window.extensions.core.util.function.Consumer) is not valid"), new C186568qF(this, 5))) {
                        zA00 = false;
                    }
                }
            }
        }
        if (zA00) {
            try {
                return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
            } catch (UnsupportedOperationException unused2) {
            }
        }
        return null;
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import androidx.fragment.app.Fragment;

/* renamed from: X.10E, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C10E {
    public abstract boolean A0A(Activity activity, Intent intent, int i);

    public abstract boolean A0B(Context context, Intent intent);

    public abstract boolean A0D(Intent intent, Fragment fragment, int i);

    public static boolean A06(Context context) {
        if (context instanceof Activity) {
            return true;
        }
        if (context instanceof ContextWrapper) {
            return A06(((ContextWrapper) context).getBaseContext());
        }
        return false;
    }

    public static boolean A07(Context context, Intent intent) {
        if ((intent.getFlags() & 268435456) != 0 || (context instanceof Activity) || A06(context)) {
            return false;
        }
        intent.addFlags(268435456);
        return true;
    }

    public AbstractC10740Re A08(C0NP c0np, InterfaceC09510Lb interfaceC09510Lb, AbstractC10790Rk abstractC10790Rk) {
        throw AnonymousClass001.A0p();
    }

    public AbstractC10740Re A09(C0NP c0np, C0NW c0nw, AbstractC10790Rk abstractC10790Rk) {
        throw AnonymousClass001.A0p();
    }

    public boolean A0C(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        throw AnonymousClass001.A0p();
    }
}

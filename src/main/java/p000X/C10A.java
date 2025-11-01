package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import androidx.fragment.app.Fragment;

/* renamed from: X.10A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C10A extends C10E {
    public C10E A00;

    @Override // p000X.C10E
    public boolean A0C(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        A00("Intent", intent);
        A00("ServiceConnection", serviceConnection);
        A00("Context", context);
        this.A00.A0C(context, intent, serviceConnection, 1);
        throw null;
    }

    public static final void A00(String str, Object obj) {
        if (obj == null) {
            throw AbstractC10760Rg.A04(str, " cannot be null");
        }
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        A00("Intent", intent);
        A00("Activity", activity);
        return this.A00.A0A(activity, intent, i);
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        A00("Intent", intent);
        A00("Context", context);
        C10E.A07(context, intent);
        return this.A00.A0B(context, intent);
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        A00("Intent", intent);
        A00("Fragment", fragment);
        return this.A00.A0D(intent, fragment, i);
    }
}

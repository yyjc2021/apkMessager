package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* renamed from: X.1EU */
/* loaded from: classes2.dex */
public final class C1EU {
    public final Context A00;
    public final C1Ae A01;

    public C1EU(C1Ae c1Ae) {
        this.A01 = c1Ae;
        Context parent = (Context) AbstractC272018e.A08(null, c1Ae.A00.A00, 66026);
        C24750yX.A0G(parent, 0);
        if (parent instanceof Activity) {
            Activity activity = (Activity) parent;
            if (activity.getParent() != null) {
                parent = activity.getParent();
            }
        }
        C24750yX.A0C(parent);
        this.A00 = parent;
    }

    public boolean A00(Intent intent, ServiceConnection serviceConnection) {
        C24750yX.A0G(serviceConnection, 1);
        Context context = this.A00;
        ComponentName component = intent.getComponent();
        if (component == null) {
            throw AnonymousClass001.A0O();
        }
        C02M.A07("BindService(%s)", component.getClassName(), -784651853);
        try {
            boolean zBindService = context.bindService(intent, serviceConnection, 513);
            C02M.A00(-770760072);
            return zBindService;
        } catch (Throwable th) {
            C02M.A00(1024218048);
            throw th;
        }
    }
}

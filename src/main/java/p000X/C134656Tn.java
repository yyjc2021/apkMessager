package p000X;

import android.app.Activity;
import android.content.Context;

/* renamed from: X.6Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134656Tn implements InterfaceC164467mE {
    public final Context A00;
    public final Activity A01;

    public C134656Tn(Context context) {
        this.A00 = context;
        this.A01 = (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    @Override // p000X.InterfaceC164467mE
    public Activity AXY() {
        Activity activity = this.A01;
        if (activity != null) {
            return activity;
        }
        throw AnonymousClass001.A0P("Check isHostedInActivity before querying the Activity.");
    }

    @Override // p000X.InterfaceC164467mE
    public boolean BY8() {
        return this.A01 != null;
    }

    @Override // p000X.InterfaceC164467mE
    public boolean BY9() {
        return AbstractC31971Xk.A00(this.A00);
    }

    @Override // p000X.InterfaceC164467mE
    public Context getContext() {
        return this.A00;
    }
}

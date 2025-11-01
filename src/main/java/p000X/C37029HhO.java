package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

/* renamed from: X.HhO */
/* loaded from: classes8.dex */
public final class C37029HhO extends BroadcastReceiver {

    /* renamed from: $t */
    public final int f2197$t;
    public final Object A00;

    public C37029HhO(Object obj, int i) {
        this.f2197$t = i;
        this.A00 = obj;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        if (this.f2197$t != 0) {
            C0DX.A01(-167145331);
            throw AnonymousClass001.A0R("oculusAccountAuthProvider$delegate");
        }
        int iA01 = C0DX.A01(-112949807);
        AbstractC40908JXl abstractC40908JXl = (AbstractC40908JXl) this.A00;
        HZ0.A0C(abstractC40908JXl instanceof C37357Hof ? ((C37357Hof) abstractC40908JXl).A01 : ((C37356Hoe) abstractC40908JXl).A01, true, true);
        C0DX.A0D(1798173151, iA01, intent);
    }
}

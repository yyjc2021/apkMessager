package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import java.util.ArrayList;

/* renamed from: X.0Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10000Nu implements InterfaceC09600Lq {
    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        C24750yX.A0G(intent, 1);
        Uri data = intent.getData();
        if (data != null) {
            C0Nt.A03.remove(data.getSchemeSpecificPart());
        }
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        arrayListA0t.add(intentFilter);
        return arrayListA0t;
    }
}

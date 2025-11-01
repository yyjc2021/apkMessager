package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import java.util.ArrayList;

/* renamed from: X.KGk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42666KGk implements InterfaceC09600Lq {
    public final /* synthetic */ C34198GCb A00;

    public C42666KGk(C34198GCb c34198GCb) {
        this.A00 = c34198GCb;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_FULLY_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction(C18M.A00(929));
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        arrayListA0t.add(intentFilter);
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        String schemeSpecificPart;
        C24750yX.A0G(intent, 1);
        Uri data = intent.getData();
        if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null || !schemeSpecificPart.equals("com.facebook.orca")) {
            return;
        }
        this.A00.A02 = null;
    }
}

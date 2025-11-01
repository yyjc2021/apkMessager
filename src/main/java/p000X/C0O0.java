package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;

/* renamed from: X.0O0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0O0 implements InterfaceC09600Lq {
    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IntentFilter("android.intent.action.BOOT_COMPLETED"));
        arrayList.add(new IntentFilter("com.facebook.android.intent.action.BOOT_COMPLETED"));
        arrayList.add(new IntentFilter("com.instagram.android.intent.action.BOOT_COMPLETED"));
        return arrayList;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        C20850qf.A00(context).A02("last_boot_completed_s", Long.toString(AnonymousClass001.A06()));
    }
}

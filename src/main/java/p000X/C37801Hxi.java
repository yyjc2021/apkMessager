package p000X;

import android.content.Intent;

/* renamed from: X.Hxi */
/* loaded from: classes8.dex */
public final class C37801Hxi extends NH4 implements InterfaceC50584Ob0 {
    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public boolean onHandleNewIntentInBackground(String str, Intent intent) {
        boolean zA0Q = C24750yX.A0Q(0, str, intent);
        if (!"ACTION_SAVE_LINK".equals(str)) {
            return false;
        }
        N7R.A00(new KUA(intent, this));
        return zA0Q;
    }
}

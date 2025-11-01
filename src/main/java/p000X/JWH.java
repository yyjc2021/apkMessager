package p000X;

import android.app.Activity;

/* loaded from: classes8.dex */
public final class JWH {
    public final /* synthetic */ C51q A00;
    public final /* synthetic */ String[] A01;

    public JWH(C51q c51q, String[] strArr) {
        this.A00 = c51q;
        this.A01 = strArr;
    }

    public void A00() {
        C51q c51q = this.A00;
        String[] strArr = this.A01;
        C36559HYm c36559HYm = (C36559HYm) c51q.A06.get();
        Activity activity = c51q.A00;
        for (String str : strArr) {
            c36559HYm.A00(activity, "SECONDARY", "RATIONALE", str);
        }
        c51q.A02.onPermissionsNotGranted(((L77) c51q.A07.get()).A0A(activity, strArr), C51q.A03(c51q, strArr));
    }
}

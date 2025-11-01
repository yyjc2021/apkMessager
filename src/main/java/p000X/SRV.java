package p000X;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRV extends AbstractC58556TRv {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public final void A03(SRV srv) {
        if (!TextUtils.isEmpty(this.A00)) {
            srv.A00 = this.A00;
        }
        if (!TextUtils.isEmpty(this.A01)) {
            srv.A01 = this.A01;
        }
        if (!TextUtils.isEmpty(this.A02)) {
            srv.A02 = this.A02;
        }
        if (TextUtils.isEmpty(this.A03)) {
            return;
        }
        srv.A03 = this.A03;
    }

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("appName", this.A00);
        mapA0w.put("appVersion", this.A01);
        mapA0w.put("appId", this.A02);
        return AbstractC58556TRv.A01("appInstallerId", this.A03, mapA0w);
    }
}

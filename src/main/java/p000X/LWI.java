package p000X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class LWI extends LWM {
    public final /* synthetic */ int A00;
    public final /* synthetic */ NvW A01;
    public final /* synthetic */ SettableFuture A02;

    public LWI(NvW nvW, SettableFuture settableFuture, int i) {
        this.A01 = nvW;
        this.A00 = i;
        this.A02 = settableFuture;
    }

    @Override // p000X.C46G
    public void Bo2(Activity activity, Intent intent, int i, int i2) throws Resources.NotFoundException {
        if (i == this.A00) {
            if (i != 2021 || i2 != 700) {
                this.A02.set(NDT.A01(AnonymousClass001.A1P(i2, -1)));
                return;
            }
            SettableFuture settableFuture = this.A02;
            C0M4 c0m4 = this.A01.A00;
            settableFuture.setException(new OKQ(ECK.A0C(c0m4), ECK.A0C(c0m4).getString(2132034611), ECK.A0C(c0m4).getString(2132025808)));
        }
    }
}

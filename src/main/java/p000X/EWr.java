package p000X;

import android.content.Intent;
import android.net.Uri;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EWr extends AbstractC68673Co {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ C83483uB A02;
    public final /* synthetic */ SettableFuture A03;
    public final /* synthetic */ Integer A04;

    @NeverInline
    public EWr(Intent intent, Uri uri, C83483uB c83483uB, SettableFuture settableFuture, Integer num) {
        this.A02 = c83483uB;
        this.A00 = intent;
        this.A04 = num;
        this.A01 = uri;
        this.A03 = settableFuture;
    }

    @Override // p000X.AbstractC68673Co
    public Executor A00() {
        return C4aJ.A00;
    }

    @Override // p000X.AbstractC68673Co
    public void A01() throws Exception {
        C83483uB c83483uB = this.A02;
        C1E6.A0D(new H8D(this, 4), C83483uB.A09(this.A00, this.A01, c83483uB, this.A04));
    }
}

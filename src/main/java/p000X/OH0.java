package p000X;

import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzs;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final /* synthetic */ class OH0 implements Callable {
    public /* synthetic */ int A00;
    public /* synthetic */ Bundle A01;
    public /* synthetic */ C48736NPk A02;
    public /* synthetic */ C48154Muo A03;
    public /* synthetic */ String A04;
    public /* synthetic */ String A05;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C48736NPk c48736NPk = this.A02;
        int i = this.A00;
        String str = this.A04;
        String str2 = this.A05;
        Bundle bundle = this.A01;
        zzs zzsVar = c48736NPk.A0M;
        C48736NPk.A03(c48736NPk);
        return zzsVar.DOO(bundle, str, str2, i);
    }
}

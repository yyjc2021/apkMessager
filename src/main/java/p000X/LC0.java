package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.connectivity.plugins.threadview.banner.ThreadViewConnectionStatusBanner;

/* loaded from: classes9.dex */
public final class LC0 implements C4J9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ThreadViewConnectionStatusBanner A01;
    public final /* synthetic */ LC1 A02;

    public LC0(Context context, ThreadViewConnectionStatusBanner threadViewConnectionStatusBanner, LC1 lc1) {
        this.A01 = threadViewConnectionStatusBanner;
        this.A00 = context;
        this.A02 = lc1;
    }

    @Override // p000X.C4J9
    public void C8M(C23N c23n, C23M c23m, String str) {
        this.A02.A00();
    }

    @Override // p000X.C4J9
    public void CUN(C23N c23n, C23M c23m, Integer num, String str) {
        int i;
        int i2;
        C6YE c6ye;
        C24750yX.A0G(num, 1);
        ThreadViewConnectionStatusBanner threadViewConnectionStatusBanner = this.A01;
        Context context = this.A00;
        switch (num.intValue()) {
            case 1:
                i = 2132029133;
                String string = context.getString(i);
                C2N6.A07(string, "statusText");
                c6ye = new C6YE(null, AbstractC47503MjC.A00, null, string);
                break;
            case 2:
                i2 = 2132020711;
                String string2 = context.getString(i2);
                C2N6.A07(string2, "statusText");
                c6ye = new C6YE(null, null, null, string2);
                break;
            case 3:
                i2 = 2132035391;
                String string22 = context.getString(i2);
                C2N6.A07(string22, "statusText");
                c6ye = new C6YE(null, null, null, string22);
                break;
            case 4:
                i2 = 2132020716;
                String string222 = context.getString(i2);
                C2N6.A07(string222, "statusText");
                c6ye = new C6YE(null, null, null, string222);
                break;
            case 5:
                i = 2132018531;
                String string3 = context.getString(i);
                C2N6.A07(string3, "statusText");
                c6ye = new C6YE(null, AbstractC47503MjC.A00, null, string3);
                break;
            default:
                View.OnClickListener onClickListener = threadViewConnectionStatusBanner.A00;
                String string4 = context.getString(2132020712);
                C2N6.A07(string4, "statusText");
                c6ye = new C6YE(onClickListener, null, context.getString(2132020713), string4);
                break;
        }
        this.A02.A01(c6ye);
        ((C123635rw) C273418w.A0D(threadViewConnectionStatusBanner.A03)).A01(C0RG.A00, num);
    }
}

package p000X;

import android.os.Handler;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class OFI implements Runnable {
    public static final String __redex_internal_original_name = "MsgCdsScreenQueryNavigator$openCdsFullScreen$1";
    public final /* synthetic */ C09Z A00;
    public final /* synthetic */ FragmentActivity A01;
    public final /* synthetic */ C48951Ndv A02;
    public final /* synthetic */ C49946O5f A03;
    public final /* synthetic */ LG4 A04;

    public OFI(C09Z c09z, FragmentActivity fragmentActivity, C48951Ndv c48951Ndv, C49946O5f c49946O5f, LG4 lg4) {
        this.A01 = fragmentActivity;
        this.A00 = c09z;
        this.A02 = c48951Ndv;
        this.A04 = lg4;
        this.A03 = c49946O5f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity fragmentActivity = this.A01;
        C09Z c09z = this.A00;
        C48951Ndv c48951Ndv = this.A02;
        String str = c48951Ndv.A07;
        LG4 lg4 = this.A04;
        Integer num = lg4.A0K;
        LE7 le7 = new LE7(null, lg4.A0J, num != null ? num.intValue() : 32);
        C49946O5f c49946O5f = this.A03;
        HYD hyd = c49946O5f.A04;
        C24750yX.A0I(fragmentActivity, c09z);
        RunnableC50183OFr runnableC50183OFr = new RunnableC50183OFr(c09z, fragmentActivity, c48951Ndv, hyd, c49946O5f, le7, str);
        Handler handlerA09 = AnonymousClass001.A09();
        handlerA09.post(new RunnableC93134Xz(handlerA09, c09z, runnableC50183OFr));
    }
}

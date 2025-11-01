package p000X;

import android.os.Handler;

/* renamed from: X.AFp */
/* loaded from: classes5.dex */
public final class C21286AFp implements C4BK {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C177668Wg A02;
    public final /* synthetic */ Runnable A03;
    public final /* synthetic */ String A04;

    public C21286AFp(Handler handler, C2JG c2jg, C177668Wg c177668Wg, Runnable runnable, String str) {
        this.A01 = c2jg;
        this.A02 = c177668Wg;
        this.A00 = handler;
        this.A03 = runnable;
        this.A04 = str;
    }

    @Override // p000X.C4BK
    public /* bridge */ /* synthetic */ void ADH(Object[] objArr) {
        C2JG c2jg = this.A01;
        c2jg.A05(new C22373AkZ(this.A04, 18));
        C1925195w c1925195w = (C1925195w) c2jg.A00();
        Handler handler = this.A00;
        Runnable runnable = this.A03;
        EnumC177648We enumC177648We = c1925195w.A01;
        if (enumC177648We == EnumC177648We.A04 || enumC177648We == EnumC177648We.A03 || c1925195w.A00 >= 5) {
            return;
        }
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 4000L);
    }
}

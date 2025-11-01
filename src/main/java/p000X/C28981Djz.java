package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.TimerTask;

/* renamed from: X.Djz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28981Djz extends TimerTask {
    public static final String __redex_internal_original_name = "EarlyAccessCountdownXmaComponent$render$1$invoke$lambda$1$$inlined$timerTask$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C479229a A01;
    public final /* synthetic */ C1075453g A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C9NT A04;

    @NeverInline
    public C28981Djz(C273418w c273418w, C479229a c479229a, C1075453g c1075453g, C2JG c2jg, C9NT c9nt) {
        this.A04 = c9nt;
        this.A01 = c479229a;
        this.A03 = c2jg;
        this.A00 = c273418w;
        this.A02 = c1075453g;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C9NT c9nt = this.A04;
        String strA05 = C9NT.A05((InterfaceC17960lN) C273418w.A0D(this.A00), this.A01, c9nt);
        this.A03.A03(strA05);
        if (strA05 == null) {
            AbstractC22358AkJ.A0H().post(new RunnableC28673Dew(this.A02));
        }
    }
}

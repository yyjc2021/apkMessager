package p000X;

import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186708qU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f454$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186708qU(C1075453g c1075453g, C2JG c2jg, int i, long j) {
        super(0);
        this.f454$t = i;
        this.A02 = c2jg;
        this.A00 = j;
        this.A01 = c1075453g;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 c22443Alj;
        int i = this.f454$t;
        Object obj = this.A02;
        if (i != 0) {
            final C2JG c2jg = (C2JG) obj;
            if (!((Boolean) c2jg.A00()).booleanValue()) {
                long j = this.A00;
                if (j > 0) {
                    C1075453g c1075453g = (C1075453g) this.A01;
                    Timer timer = new Timer();
                    timer.schedule(new TimerTask() { // from class: X.81R
                        public static final String __redex_internal_original_name = "SendStateTextContainerComponent$render$1$invoke$lambda$1$$inlined$timerTask$1";

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            c2jg.A03(true);
                        }
                    }, j);
                    c1075453g.A01(timer);
                }
            }
            c22443Alj = new C187728sQ(this.A01, 10);
        } else {
            C2JG c2jg2 = (C2JG) obj;
            if (!((Boolean) c2jg2.A00()).booleanValue()) {
                long j2 = this.A00;
                if (j2 > 0) {
                    C1075453g c1075453g2 = (C1075453g) this.A01;
                    Timer timer2 = new Timer();
                    timer2.schedule(new C21684AWi(c2jg2), j2);
                    c1075453g2.A01(timer2);
                } else {
                    c2jg2.A01();
                }
            }
            c22443Alj = new C22443Alj(this.A01, 20);
        }
        return new C2JO(c22443Alj);
    }
}

package p000X;

/* loaded from: classes11.dex */
public final class Tt3 implements Runnable {
    public static final String __redex_internal_original_name = "IntervalBasedEventThrottler$1";
    public final /* synthetic */ C58784Tcc A00;

    public Tt3(C58784Tcc c58784Tcc) {
        this.A00 = c58784Tcc;
    }

    @Override // java.lang.Runnable
    public void run() {
        C58784Tcc c58784Tcc;
        synchronized (C58784Tcc.A08) {
            c58784Tcc = this.A00;
            double d = c58784Tcc.A01 / 1000.0f;
            for (C57157ShA c57157ShA : c58784Tcc.A05) {
                String str = c57157ShA.A03;
                String strA0k = AbstractC10760Rg.A0k(str, " ", "Event Throttled");
                int i = c57157ShA.A00;
                C18960nH.A0P(strA0k, "PIGEON EVENT IS THROTTLED (DROPPED):  %s. There were %d calls to log this event in %f seconds (%.2f times a second) of which %d calls were throttled. Events logged more than %d times a second are dropped.  Avoid logging event in a tight loop, consolidate calls into a single event or update the sample rate to something reasonable for all users.", str, Integer.valueOf(i), Double.valueOf(d), Double.valueOf(i / d), Integer.valueOf(c57157ShA.A01), Integer.valueOf(c58784Tcc.A00));
                c58784Tcc.A06.add(str);
            }
            c58784Tcc.A04.clear();
            c58784Tcc.A05.clear();
        }
        c58784Tcc.A02.postDelayed(c58784Tcc.A03, c58784Tcc.A01);
    }
}

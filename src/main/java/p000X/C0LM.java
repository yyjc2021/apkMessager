package p000X;

import android.os.Handler;
import android.os.SystemClock;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0LM */
/* loaded from: classes.dex */
public abstract class C0LM {
    public static boolean A00;

    public abstract AbstractC12780am A02();

    public abstract AbstractC12820aq A03();

    public abstract AbstractC12840as A04();

    public abstract AbstractC12840as A05();

    public abstract AbstractC12800ao A06();

    public abstract C21070r1 A07();

    public abstract InterfaceC24090wu A08();

    public abstract void A09(List list);

    public abstract void A0A(List list);

    public final void A01() {
        C0LM c0lm;
        AbstractC060404k.A04 = SystemClock.uptimeMillis();
        if (A00) {
            C12870av c12870av = new C12870av();
            c12870av.A00 = this;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0lm = c12870av;
        } else {
            c0lm = this;
        }
        AbstractC12780am abstractC12780amA02 = c0lm.A02();
        if (abstractC12780amA02.A01() || !(abstractC12780amA02.A02() || abstractC12780amA02.A05() || abstractC12780amA02.A04() || abstractC12780amA02.A06() || abstractC12780amA02.A03())) {
            AbstractC060404k.A07 = true;
            return;
        }
        AbstractC060404k.A08 = abstractC12780amA02.A04();
        C0PW c0pw = C0PW.A02;
        if (c0pw == null) {
            c0pw = new C0PW();
            C0PW.A02 = c0pw;
        }
        Handler handler = c0pw.A00;
        RunnableC12880aw runnableC12880aw = new RunnableC12880aw();
        runnableC12880aw.A00 = c0lm;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        handler.post(runnableC12880aw);
    }
}

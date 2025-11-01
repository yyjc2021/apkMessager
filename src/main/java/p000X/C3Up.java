package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3Up, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Up implements OVT {
    public boolean A00;
    public final C3I0 A01;
    public final /* synthetic */ C60742pC A02;

    public C3Up(C3I0 c3i0, C60742pC c60742pC) {
        this.A02 = c60742pC;
        this.A01 = c3i0;
    }

    @Override // p000X.OVT
    public void BwU(AnonymousClass416 anonymousClass416) {
        C60932pX c60932pX;
        C3JS c3js;
        String message;
        C24750yX.A0G(anonymousClass416, 0);
        C60742pC c60742pC = this.A02;
        synchronized (c60742pC) {
            if (!this.A00) {
                this.A00 = true;
                if (!anonymousClass416.A0F()) {
                    Exception excA04 = anonymousClass416.A04();
                    int i = excA04 instanceof M81 ? ((C682739i) excA04).mStatus.A00 : 0;
                    AbstractC677835r abstractC677835r = c60742pC.A0D;
                    if (abstractC677835r != null) {
                        Exception excA042 = anonymousClass416.A04();
                        if (excA042 == null || (message = excA042.getMessage()) == null) {
                            message = "gms task exception";
                        }
                        abstractC677835r.A0M(this.A01.A02, message, 2, i);
                    }
                    c60932pX = this.A01.A01;
                    c3js = new C3JS(anonymousClass416.A04(), i == 0 ? null : Integer.valueOf(i), 2);
                } else {
                    if (anonymousClass416.A05() == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C3I0 c3i0 = this.A01;
                        C3L3 c3l3 = c3i0.A02;
                        Set set = c3l3.A02;
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayListA0t.add(Boolean.valueOf(C02A.A03.A00().A08(AnonymousClass001.A0h(it))));
                        }
                        Exception excA043 = anonymousClass416.A04();
                        if (excA043 == null) {
                            excA043 = AnonymousClass001.A0T("No download exception found");
                        }
                        C18960nH.A0M("GooglePlayDownloader", "Play Core returned an successful task but null result found. modules:%s usecase:%s modulelocalstate:%s", excA043, set.toString(), c3l3.A01.toString(), arrayListA0t.toString());
                        Exception excA044 = anonymousClass416.A04();
                        int i2 = excA044 instanceof M81 ? ((C682739i) excA044).mStatus.A00 : 0;
                        AbstractC677835r abstractC677835r2 = c60742pC.A0D;
                        if (abstractC677835r2 != null) {
                            abstractC677835r2.A0M(c3l3, "Play Core returned an successful task but null result found.", 2, i2);
                        }
                        c3i0.A01.A01(AnonymousClass001.A0T("Play Core returned an successful task but null result found."));
                        return;
                    }
                    AbstractC677835r abstractC677835r3 = c60742pC.A0D;
                    if (abstractC677835r3 != null) {
                        int i3 = this.A01.A02.A00;
                        Object objA05 = anonymousClass416.A05();
                        C24750yX.A0C(objA05);
                        abstractC677835r3.A0D(i3, AnonymousClass001.A01(objA05));
                    }
                    Number number = (Number) anonymousClass416.A05();
                    if (number == null || number.intValue() != 0) {
                        synchronized (c60742pC) {
                            c60742pC.A0I.put(anonymousClass416.A05(), this.A01);
                            c60742pC.A02 = true;
                        }
                    } else {
                        if (abstractC677835r3 != null) {
                            abstractC677835r3.A0M(this.A01.A02, "", 1, 0);
                        }
                        c60932pX = this.A01.A01;
                        c3js = new C3JS(null, null, 1);
                    }
                }
                C60932pX.A00(c60932pX, c3js);
            }
        }
    }
}

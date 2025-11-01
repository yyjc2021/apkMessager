package p000X;

import java.util.Iterator;

/* renamed from: X.Oyj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51715Oyj extends C45I {
    public final /* synthetic */ C54036Qmh A00;

    public AbstractC51715Oyj(C54036Qmh c54036Qmh) {
        this.A00 = c54036Qmh;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object obj2;
        C58462jc c58462jc;
        int i;
        C54036Qmh c54036Qmh;
        String string;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
            C54036Qmh c54036Qmh2 = this.A00;
            Boolean boolA0b = c54036Qmh2.A0R;
            if (boolA0b == null) {
                C1BN.A0A();
                boolA0b = C18P.A0b(C1CO.A08(), 36311298493254644L);
                c54036Qmh2.A0R = boolA0b;
            }
            C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
            if (boolA0b.booleanValue()) {
                c54036Qmh2.A05();
                return;
            }
            return;
        }
        if (this instanceof C51733Ozb) {
            C51733Ozb c51733Ozb = (C51733Ozb) this;
            HT4 ht4 = (HT4) obj2;
            i = 0;
            C24750yX.A0G(ht4, 0);
            HT4 ht42 = (HT4) ht4.A0T(C30684EaJ.class, -780782247);
            if (ht42 != null && (c58462jc = (C58462jc) ht42.A0W(C58462jc.class, 168260890, 82650203, -1348367403)) != null) {
                c54036Qmh = c51733Ozb.A01;
            }
            C54036Qmh c54036Qmh3 = this.A00;
            c54036Qmh3.A0T = "success";
            C54036Qmh.A04(c54036Qmh3);
        }
        c58462jc = (C58462jc) obj2;
        i = 0;
        C24750yX.A0G(c58462jc, 0);
        c54036Qmh = ((C51732Oza) this).A01;
        String str = c54036Qmh.A0a;
        if (str != null && str.length() != 0) {
            C6J2 c6j2 = (C6J2) c58462jc.A0h(C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -351684304);
            c54036Qmh.A0Z = c6j2;
            boolean zA1X = AbstractC93744aC.A1X(c6j2, C6J2.VOD_READY);
            int iMax = Math.max(c58462jc.getIntValue(-584636064), c58462jc.getIntValue(119446027));
            N2B n2b = (N2B) C273418w.A0D(c54036Qmh.A0G);
            Integer num = C0RG.A01;
            String strValueOf = String.valueOf(c6j2);
            Integer numValueOf = Integer.valueOf(iMax);
            if (c6j2 == null || (string = c6j2.toString()) == null) {
                string = "not available";
            }
            n2b.A01(num, str, "fetched update live streaming %s, viewers %d, broadcast status: %s", strValueOf, numValueOf, string);
            if (!zA1X) {
                c54036Qmh.A05();
            }
            if (!C273418w.A07(c54036Qmh.A05).A0A()) {
                C273418w.A06(c54036Qmh.A0B).DBI(C54036Qmh.A0c, "LiveStatusPoller has tried to update the UI from a non-UI thread.");
            } else if (c54036Qmh.A00 != iMax) {
                c54036Qmh.A00 = iMax;
                c54036Qmh.A01 = Math.max(iMax, c54036Qmh.A01);
                QF9 qf9 = c54036Qmh.A0H;
                if (qf9 != null) {
                    C78343kV.A03.A05("Rooms2LiveStatusController", "onViewerCountChanged", new Object[i]);
                    Iterator it = qf9.A00.A03.iterator();
                    while (it.hasNext()) {
                        ((Fe8) ((C69553Gh) it.next()).A00.A0F.get()).A00(iMax);
                    }
                }
            }
        }
        C54036Qmh c54036Qmh32 = this.A00;
        c54036Qmh32.A0T = "success";
        C54036Qmh.A04(c54036Qmh32);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C54036Qmh c54036Qmh = this.A00;
        C18960nH.A0K("LiveStatusPoller", "video broadcast poll failed for video %s", th, c54036Qmh.A0a);
        String str = c54036Qmh.A0a;
        if (str != null) {
            ((N2B) C273418w.A0D(c54036Qmh.A0G)).A01(C0RG.A0C, str, "Live status polling failed", new Object[0]);
        }
        c54036Qmh.A0T = "error";
        C54036Qmh.A04(c54036Qmh);
    }
}

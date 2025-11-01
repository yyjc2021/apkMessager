package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchRankScoreEnd;
import java.util.List;

/* renamed from: X.4NI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4NI implements C4LW {

    /* renamed from: $t */
    public final int f362$t;
    public final Object A00;

    public C4NI(Object obj, int i) {
        this.f362$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4A0J;
        switch (this.f362$t) {
            case 1:
                List list = (List) obj;
                C57072h1 c57072h1 = (C57072h1) this.A00;
                if (list == null) {
                    list = C17700kr.A00;
                }
                C24750yX.A0G(list, 0);
                c57072h1.A02 = list;
                ((AbstractC63092tJ) C273418w.A0D(c57072h1.A06)).A0I(AbstractC10760Rg.A0V("inbox_tray/fetch_rs/end/", c57072h1.A02.size()));
                C1ON.A00().Cjl(new PrefetchRankScoreEnd());
                return;
            case 2:
            default:
                return;
            case 3:
                HT4 ht4 = (HT4) obj;
                C41791sH c41791sH = (C41791sH) this.A00;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C4Q0.class, 1970489247, -1637011950)) == null) {
                    return;
                }
                C3iD c3iD = (C3iD) c41791sH.A05.get();
                InterfaceC93684a5 interfaceC93684a5 = (InterfaceC93684a5) ht4A0J.A0M(-1571203111, C4Q4.class, 2077359996);
                synchronized (c3iD) {
                    c3iD.A00 = interfaceC93684a5;
                }
                return;
        }
    }
}

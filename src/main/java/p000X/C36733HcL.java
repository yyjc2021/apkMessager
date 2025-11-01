package p000X;

import java.lang.ref.Reference;
import java.util.Map;

/* renamed from: X.HcL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36733HcL implements InterfaceC44378Kvg {

    /* renamed from: $t */
    public final int f2169$t;
    public final Object A00;

    public C36733HcL(Object obj, int i) {
        this.f2169$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44378Kvg
    public /* bridge */ /* synthetic */ void CV0(Object obj) {
        switch (this.f2169$t) {
            case 0:
                HYT hyt = (HYT) obj;
                C24750yX.A0G(hyt, 0);
                C36738HcQ c36738HcQ = (C36738HcQ) this.A00;
                synchronized (c36738HcQ.A0A) {
                    c36738HcQ.A00 = hyt;
                    c36738HcQ.A07.A01(new C36547HYa(hyt));
                }
                return;
            case 1:
                Map map = ((HYR) obj).A00;
                C24750yX.A0G(map, 0);
                ((InterfaceC44378Kvg) this.A00).CV0(new HYS(map));
                return;
            default:
                HYT hyt2 = ((C36547HYa) obj).A00;
                C24750yX.A0G(hyt2, 0);
                HYP hyp = (HYP) ((Reference) this.A00).get();
                if (hyp != null) {
                    HYP.A04(new RunnableC36810Hde(hyp, new C36547HYa(hyt2), "acq"));
                    return;
                }
                return;
        }
    }
}

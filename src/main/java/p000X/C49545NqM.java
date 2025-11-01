package p000X;

/* renamed from: X.NqM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49545NqM implements OWR {
    public final /* synthetic */ C45197LWs A00;

    public C49545NqM(C45197LWs c45197LWs) {
        this.A00 = c45197LWs;
    }

    @Override // p000X.OWR
    public void C3G(MM9 mm9) {
        C45197LWs c45197LWs = this.A00;
        synchronized (c45197LWs) {
            if (c45197LWs.A09) {
                NPn.A02(c45197LWs);
                c45197LWs.A04(mm9);
            }
        }
    }

    @Override // p000X.OWR
    public void CDB(C48673NGf c48673NGf) {
        C45197LWs c45197LWs = this.A00;
        synchronized (c45197LWs) {
            if (c45197LWs.A09) {
                c45197LWs.A04 = c48673NGf;
                if ((c48673NGf.A03() == null ? Long.MIN_VALUE : c45197LWs.A00.now() - c48673NGf.A03().longValue()) <= c45197LWs.A02.A01 && c48673NGf.A02() != null && c48673NGf.A02().floatValue() <= c45197LWs.A02.A00) {
                    NPn.A02(c45197LWs);
                    c45197LWs.A03(c48673NGf);
                }
            }
        }
    }
}

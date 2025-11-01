package p000X;

/* renamed from: X.Snp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57459Snp {
    /* JADX WARN: Multi-variable type inference failed */
    public static U6S A00(U81 u81, TSF tsf) {
        tsf.A05.A00++;
        SAw sAw = new SAw(tsf.A02, tsf.A03, tsf.A04, ((AbstractC58358TBk) u81).A01);
        if (sAw.A00 != 0) {
            throw AnonymousClass001.A0p();
        }
        if (sAw.A03 == null && sAw.A01 == null) {
            return u81.BlO(sAw);
        }
        throw AnonymousClass001.A0p();
    }
}

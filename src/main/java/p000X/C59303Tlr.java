package p000X;

/* renamed from: X.Tlr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59303Tlr implements U8X {
    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        String str;
        TLR tlr = ((C58412TDu) obj).A02;
        if (tlr == null || (str = tlr.A0J) == null) {
            return null;
        }
        return AbstractC50863Ofy.A12(tlr.A08.A00).get(str);
    }
}

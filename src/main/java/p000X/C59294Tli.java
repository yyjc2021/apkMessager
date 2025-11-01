package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tli, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59294Tli implements U8X {
    public U8X A00;
    public String A01;

    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        boolean z;
        C58412TDu c58412TDu = (C58412TDu) obj;
        TLR tlr = c58412TDu.A02;
        Object obj2 = null;
        if (tlr == null) {
            return null;
        }
        if (AbstractC50863Ofy.A12(tlr.A0A.A00).get(this.A01) == null) {
            z = false;
        } else {
            obj2 = this.A00.get(c58412TDu);
            z = true;
        }
        Sfi sfi = new Sfi();
        sfi.A00 = obj2;
        sfi.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfi;
    }
}

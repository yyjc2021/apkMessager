package p000X;

/* renamed from: X.Tg9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58981Tg9 implements HPU {
    public final /* synthetic */ C56481S9t A00;

    public C58981Tg9(C56481S9t c56481S9t) {
        this.A00 = c56481S9t;
    }

    @Override // p000X.HPU
    public void CBZ() {
        C56481S9t c56481S9t = this.A00;
        int i = C56481S9t.A0I;
        HPU hpu = c56481S9t.A01;
        if (hpu == null) {
            C24750yX.A0O("threadChangeListener");
            throw C0RU.createAndThrow();
        }
        hpu.CBZ();
    }

    @Override // p000X.HPU
    public void CZq() {
        C56481S9t c56481S9t = this.A00;
        int i = C56481S9t.A0I;
        HPU hpu = c56481S9t.A01;
        if (hpu == null) {
            C24750yX.A0O("threadChangeListener");
            throw C0RU.createAndThrow();
        }
        hpu.CZq();
    }
}

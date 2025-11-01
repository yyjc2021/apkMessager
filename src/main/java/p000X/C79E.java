package p000X;

/* renamed from: X.79E, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79E implements InterfaceC44831L7o {
    public boolean A00;
    public final InterfaceC165557oC A01;
    public final String A02;

    public C79E(InterfaceC165557oC interfaceC165557oC, String str) {
        this.A01 = interfaceC165557oC;
        this.A02 = str;
    }

    public final void A02() {
        if (this.A00) {
            AbstractC103134ru.A01("statement is closed");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC44831L7o
    public /* synthetic */ boolean Ac8() {
        return getLong(0) != 0;
    }
}

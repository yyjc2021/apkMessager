package p000X;

/* renamed from: X.0Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07470Ba extends AbstractC11820Vw {
    public long A00 = -1;
    public InterfaceC09350Kg A01;

    @Override // p000X.AbstractC11820Vw
    public /* bridge */ /* synthetic */ boolean A00(Object obj) {
        C07370Ao c07370Ao = (C07370Ao) obj;
        if (this.A00 >= 0) {
            return false;
        }
        long j = c07370Ao.A03;
        if (j < c07370Ao.A02) {
            c07370Ao.A02 = j;
        }
        this.A00 = j;
        return true;
    }

    @Override // p000X.AbstractC11820Vw
    public /* bridge */ /* synthetic */ InterfaceC09350Kg[] A01(Object obj) {
        long j = this.A00;
        this.A00 = -1L;
        this.A01 = null;
        return ((C07370Ao) obj).A0F(j);
    }
}

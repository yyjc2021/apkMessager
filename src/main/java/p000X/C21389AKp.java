package p000X;

import android.content.Context;

/* renamed from: X.AKp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21389AKp implements InterfaceC22220Ahx {
    public static final C208459vN A01 = new C208459vN();
    public final Context A00;

    public C21389AKp(Context context) {
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29X Azk(InterfaceC164647mX interfaceC164647mX, boolean z) {
        C29Y c29y = C29X.A02;
        return C61682qx.A00(null, C0RG.A0I, 0, C18O.A05(EnumC45451zD.A07));
    }

    @Override // p000X.InterfaceC22220Ahx
    public String Azl(InterfaceC21908AcS interfaceC21908AcS) {
        C6CQ c6cq = (C6CQ) AbstractC165627oS.A11(interfaceC21908AcS).A01.A01.A00(C6CQ.A03);
        if (c6cq != null) {
            return A01.A00(this.A00, c6cq);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29V Azm() {
        return C29V.A0B;
    }

    @Override // p000X.InterfaceC22220Ahx
    public C29T Azn() {
        return C29T.A04;
    }

    @Override // p000X.InterfaceC22220Ahx
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        Long l;
        C131006Ej c131006Ej = ((C131016Ek) interfaceC21908AcS).A01;
        C6CQ c6cq = (C6CQ) c131006Ej.A01.A00(C6CQ.A03);
        if (c6cq == null || (l = c6cq.A01) == null) {
            return false;
        }
        return c131006Ej.A00.A00(140) && l.longValue() != 0;
    }
}

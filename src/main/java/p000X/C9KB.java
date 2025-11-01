package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9KB */
/* loaded from: classes5.dex */
public final class C9KB extends C1H4 {
    public MigColorScheme A00;
    public AnonymousClass834 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21740AZb.A00);
        AnonymousClass834 anonymousClass834 = this.A01;
        BTL btl = (BTL) c2jgA00.A00();
        if (btl.A01) {
            return null;
        }
        C24750yX.A0G(anonymousClass834, 0);
        long j = anonymousClass834.A00;
        Object obj = anonymousClass834.A06;
        InterfaceC22008Ae5 interfaceC22008Ae5 = anonymousClass834.A04;
        EnumC34131dQ enumC34131dQ = anonymousClass834.A01;
        U9Q u9q = anonymousClass834.A03;
        C6GG c6gg = anonymousClass834.A02;
        Boolean bool = (Boolean) btl.A02;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : anonymousClass834.A07;
        CharSequence charSequence = btl.A00;
        if (charSequence == null) {
            charSequence = anonymousClass834.A05;
        }
        AnonymousClass834 anonymousClass8342 = new AnonymousClass834(enumC34131dQ, c6gg, u9q, interfaceC22008Ae5, charSequence, Long.valueOf(j), obj, zBooleanValue);
        C22765ArH c22765ArHA05 = C22766ArI.A05(c479229a.A06);
        c22765ArHA05.A0p(136.0f);
        c22765ArHA05.A2T(anonymousClass8342.A05);
        c22765ArHA05.A2M(anonymousClass8342.A07);
        c22765ArHA05.A2R(this.A00);
        c22765ArHA05.A2Q(new A8A(6, c2jgA00, c479229a, anonymousClass8342, this));
        return c22765ArHA05.A2N();
    }
}

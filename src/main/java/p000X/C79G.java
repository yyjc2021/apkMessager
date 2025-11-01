package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.79G, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C79G implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f389$t;
    public final Object A00;
    public final String A01;

    public C79G(String str, Object obj, int i) {
        this.f389$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0051: INVOKE (r3 I:X.L7o) INTERFACE call: X.L7o.close():void A[MD:():void (m)], block:B:13:0x0051 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oClose;
        int i = this.f389$t;
        Object obj2 = this.A00;
        try {
            if (i == 0) {
                C101854pJ c101854pJ = (C101854pJ) obj2;
                String str = this.A01;
                InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("UPDATE workspec SET output=? WHERE id=?");
                C101854pJ c101854pJ2 = C101854pJ.A01;
                interfaceC44831L7oCiQ.ABk(1, AbstractC101874pL.A01(c101854pJ));
                interfaceC44831L7oCiQ.ABy(2, str);
                interfaceC44831L7oCiQ.DD4();
                interfaceC44831L7oCiQ.close();
                return null;
            }
            EnumC101844pI enumC101844pI = (EnumC101844pI) obj2;
            String str2 = this.A01;
            InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
            InterfaceC44831L7o interfaceC44831L7oCiQ2 = interfaceC50857OfT.CiQ("UPDATE workspec SET state=? WHERE id=?");
            interfaceC44831L7oCiQ2.ABr(1, AbstractC103324sN.A00(enumC101844pI));
            interfaceC44831L7oCiQ2.ABy(2, str2);
            interfaceC44831L7oCiQ2.DD4();
            Integer numValueOf = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT));
            interfaceC44831L7oCiQ2.close();
            return numValueOf;
        } catch (Throwable th) {
            interfaceC44831L7oClose.close();
            throw th;
        }
    }
}

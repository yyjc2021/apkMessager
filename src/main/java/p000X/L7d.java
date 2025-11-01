package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class L7d implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2641$t;
    public final int A00;
    public final String A01;

    @NeverInline
    public L7d(int i, String str, int i2) {
        this.f2641$t = i2;
        this.A00 = i;
        this.A01 = str;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x007e: INVOKE (r4 I:X.L7o) INTERFACE call: X.L7o.close():void A[MD:():void (m)], block:B:19:0x007e */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oClose;
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        try {
            switch (this.f2641$t) {
                case 0:
                    String str = this.A01;
                    int i = this.A00;
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                    interfaceC44831L7oCiQ2.ABy(1, str);
                    interfaceC44831L7oCiQ2.ABr(2, i);
                    C103684t2 c103684t2 = interfaceC44831L7oCiQ2.DD4() ? new C103684t2(interfaceC44831L7oCiQ2.BIV(AbstractC103214s8.A00(interfaceC44831L7oCiQ2, "work_spec_id")), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ2, AbstractC103214s8.A00(interfaceC44831L7oCiQ2, "generation")), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ2, AbstractC103214s8.A00(interfaceC44831L7oCiQ2, "system_id"))) : null;
                    interfaceC44831L7oCiQ2.close();
                    return c103684t2;
                case 1:
                    int i2 = this.A00;
                    String str2 = this.A01;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("UPDATE workspec SET stop_reason=? WHERE id=?");
                    interfaceC44831L7oCiQ.ABr(1, i2);
                    interfaceC44831L7oCiQ.ABy(2, str2);
                    break;
                default:
                    String str3 = this.A01;
                    int i3 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                    interfaceC44831L7oCiQ.ABy(1, str3);
                    interfaceC44831L7oCiQ.ABr(2, i3);
                    break;
            }
            interfaceC44831L7oCiQ.DD4();
            interfaceC44831L7oCiQ.close();
            return null;
        } catch (Throwable th) {
            interfaceC44831L7oClose.close();
            throw th;
        }
    }
}

package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class L7W implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2636$t;

    public L7W(int i) {
        this.f2636$t = i;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00c0: INVOKE (r4 I:X.L7o) INTERFACE call: X.L7o.close():void A[MD:():void (m)], block:B:47:0x00c0 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oClose;
        boolean zValueOf;
        try {
            switch (this.f2636$t) {
                case 0:
                    InterfaceC44831L7o interfaceC44831L7o = (InterfaceC44831L7o) obj;
                    C24750yX.A0G(interfaceC44831L7o, 0);
                    return Boolean.valueOf(interfaceC44831L7o.DD4());
                case 1:
                    InterfaceC44831L7o interfaceC44831L7o2 = (InterfaceC44831L7o) obj;
                    C24750yX.A0G(interfaceC44831L7o2, 0);
                    C0GJ c0gj = new C0GJ();
                    while (interfaceC44831L7o2.DD4()) {
                        c0gj.add(Integer.valueOf((int) interfaceC44831L7o2.getLong(0)));
                    }
                    return C0MC.A04(c0gj);
                case 2:
                    InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT DISTINCT work_spec_id FROM SystemIdInfo");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        arrayList.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return arrayList;
                case 3:
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM WorkProgress");
                    interfaceC44831L7oCiQ2.DD4();
                    interfaceC44831L7oCiQ2.close();
                    return null;
                case 4:
                    InterfaceC44831L7o interfaceC44831L7oCiQ3 = ((InterfaceC50857OfT) obj).CiQ("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                    Integer numValueOf = Integer.valueOf(interfaceC44831L7oCiQ3.DD4() ? InterfaceC44831L7o.A00(interfaceC44831L7oCiQ3, 0) : 0);
                    interfaceC44831L7oCiQ3.close();
                    return numValueOf;
                case 5:
                    InterfaceC44831L7o interfaceC44831L7oCiQ4 = ((InterfaceC50857OfT) obj).CiQ("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
                    if (interfaceC44831L7oCiQ4.DD4()) {
                        zValueOf = Boolean.valueOf(((int) interfaceC44831L7oCiQ4.getLong(0)) != 0);
                    } else {
                        zValueOf = false;
                    }
                    interfaceC44831L7oCiQ4.close();
                    return zValueOf;
                case 6:
                    InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    InterfaceC44831L7o interfaceC44831L7oCiQ5 = interfaceC50857OfT.CiQ("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)");
                    interfaceC44831L7oCiQ5.DD4();
                    Integer numValueOf2 = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT));
                    interfaceC44831L7oCiQ5.close();
                    return numValueOf2;
                default:
                    return null;
            }
        } catch (Throwable th) {
            interfaceC44831L7oClose.close();
            throw th;
        }
    }
}

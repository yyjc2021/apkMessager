package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class L7X implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2637$t;
    public final String A00;

    public L7X(String str, int i) {
        this.f2637$t = i;
        this.A00 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x013e: INVOKE (r3 I:X.L7o) INTERFACE call: X.L7o.close():void A[MD:():void (m)], block:B:125:0x013e */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r4v10, types: [X.4pI] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oClose;
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        Object objA0t;
        String str;
        int i = this.f2637$t;
        String str2 = this.A00;
        InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
        try {
            switch (i) {
                case 0:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objA0t.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 1:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    boolean z = false;
                    if (interfaceC44831L7oCiQ.DD4()) {
                        z = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 0) != 0;
                    }
                    objA0t = Boolean.valueOf(z);
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 2:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT long_value FROM Preference where `key`=?");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = 0;
                    objA0t = 0;
                    if (interfaceC44831L7oCiQ.DD4() && !interfaceC44831L7oCiQ.isNull(0)) {
                        objA0t = Long.valueOf(interfaceC44831L7oCiQ.getLong(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 3:
                    str = "DELETE FROM SystemIdInfo where work_spec_id=?";
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ2.ABy(1, str2);
                    interfaceC44831L7oCiQ2.DD4();
                    interfaceC44831L7oCiQ2.close();
                    return null;
                case 4:
                    str = "DELETE from WorkProgress where work_spec_id=?";
                    InterfaceC44831L7o interfaceC44831L7oCiQ22 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ22.ABy(1, str2);
                    interfaceC44831L7oCiQ22.DD4();
                    interfaceC44831L7oCiQ22.close();
                    return null;
                case 5:
                    str = "DELETE FROM workspec WHERE id=?";
                    InterfaceC44831L7o interfaceC44831L7oCiQ222 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ222.ABy(1, str2);
                    interfaceC44831L7oCiQ222.DD4();
                    interfaceC44831L7oCiQ222.close();
                    return null;
                case 6:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        String strBIV = interfaceC44831L7oCiQ.BIV(0);
                        EnumC101844pI enumC101844pIA02 = AbstractC103324sN.A02((int) interfaceC44831L7oCiQ.getLong(1));
                        C24750yX.A0G(strBIV, 1);
                        C24750yX.A0G(enumC101844pIA02, 2);
                        C103334sO c103334sO = new C103334sO();
                        c103334sO.A01 = strBIV;
                        c103334sO.A00 = enumC101844pIA02;
                        objA0t.add(c103334sO);
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 7:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objA0t.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 8:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        byte[] blob = interfaceC44831L7oCiQ.getBlob(0);
                        C101854pJ c101854pJ = C101854pJ.A01;
                        objA0t.add(AbstractC101874pL.A00(blob));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 9:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    interfaceC44831L7oCiQ.DD4();
                    objA0t = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT));
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                case 10:
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("SELECT state FROM workspec WHERE id=?");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    objA0t = 0;
                    objA0t = 0;
                    objA0t = 0;
                    if (interfaceC44831L7oCiQ.DD4() && !interfaceC44831L7oCiQ.isNull(0)) {
                        int i2 = (int) interfaceC44831L7oCiQ.getLong(0);
                        if (Integer.valueOf(i2) != null) {
                            objA0t = AbstractC103324sN.A02(i2);
                        }
                    }
                    interfaceC44831L7oCiQ.close();
                    return objA0t;
                default:
                    str = "DELETE FROM worktag WHERE work_spec_id=?";
                    InterfaceC44831L7o interfaceC44831L7oCiQ2222 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ2222.ABy(1, str2);
                    interfaceC44831L7oCiQ2222.DD4();
                    interfaceC44831L7oCiQ2222.close();
                    return null;
            }
        } catch (Throwable th) {
            interfaceC44831L7oClose.close();
            throw th;
        }
    }
}

package p000X;

import android.content.res.Resources;
import redex.C$StoreFenceHelper;

/* renamed from: X.9w1 */
/* loaded from: classes5.dex */
public final class C208789w1 {
    public final C273418w A00 = AbstractC165607oQ.A0N();

    /* JADX WARN: Removed duplicated region for block: B:59:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C197499Rx A00(InterfaceC22305AjS interfaceC22305AjS, boolean z) throws Resources.NotFoundException {
        C138736ef c138736efAyI;
        C58462jc c58462jcA0x;
        String strA0t;
        EnumC34131dQ enumC34131dQ;
        Integer numA02;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        String string = null;
        if (c118275hOAzx == null || (c138736efAyI = interfaceC22305AjS.AyI()) == null || (c58462jcA0x = c118275hOAzx.A0x()) == null || (strA0t = c58462jcA0x.A0t(-1342911918)) == null) {
            return null;
        }
        EnumC179158bX enumC179158bX = AbstractC203389kh.A00(EnumC179148bW.A06, strA0t).category;
        Integer numA00 = AbstractC203399ki.A00(c138736efAyI);
        C0M4 c0m4 = this.A00.A00;
        String strA0k = AbstractC93744aC.A0k((Resources) c0m4.get(), enumC179158bX.xappInformTreatmentCategory.A00(numA00.intValue() != 0 ? C0RG.A01 : C0RG.A00));
        if (!z && (numA02 = enumC179158bX.xappInformTreatmentCategory.A02()) != null) {
            string = ((Resources) c0m4.get()).getString(numA02.intValue());
        }
        EnumC78663l7 enumC78663l7A01 = enumC179158bX.xappInformTreatmentCategory.A01();
        if (enumC78663l7A01 == null) {
            enumC34131dQ = null;
        } else {
            int iOrdinal = enumC78663l7A01.ordinal();
            if (iOrdinal == 27) {
                enumC34131dQ = EnumC34131dQ.A31;
            } else if (iOrdinal == 42) {
                enumC34131dQ = EnumC34131dQ.A4U;
            }
        }
        C197499Rx c197499Rx = new C197499Rx();
        ((C200279dr) c197499Rx).A00 = enumC34131dQ;
        ((C200279dr) c197499Rx).A02 = strA0k;
        ((C200279dr) c197499Rx).A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197499Rx.A00 = enumC34131dQ;
        c197499Rx.A02 = strA0k;
        c197499Rx.A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197499Rx;
    }
}

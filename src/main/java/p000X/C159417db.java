package p000X;

import org.json.JSONObject;

/* renamed from: X.7db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159417db implements HOV {
    public long A00;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    @Override // p000X.HOV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        C112415Ol c112415Ol;
        InterfaceC165077nI interfaceC165077nI;
        C7FP c7fpAYP;
        boolean z;
        C112255Nq c112255Nq = (C112255Nq) obj;
        C24750yX.A0G(c112255Nq, 0);
        C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
        if (c5o7 != null && (c112415Ol = c5o7.A06) != null && (interfaceC165077nI = c112415Ol.A04) != null && C18N.A04((ECS) c5o7.A04) >= 0) {
            for (int count = interfaceC165077nI.getCount() - 1; -1 < count; count--) {
                InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(count);
                if (interfaceC113135SiB8u == null || interfaceC113135SiB8u.AYP() == null) {
                    for (int count2 = interfaceC165077nI.getCount() - 1; -1 < count2; count2--) {
                        InterfaceC113135Si interfaceC113135SiB8u2 = interfaceC165077nI.B8u(count2);
                        if (interfaceC113135SiB8u2 != null) {
                            c7fpAYP = interfaceC113135SiB8u2.AYP();
                            String strA0A = c7fpAYP != null ? c7fpAYP.A0A("bot_invocation_message_otid") : null;
                            String strB31 = interfaceC165077nI.B31(count);
                            if (c7fpAYP == null && C24750yX.areEqual(strA0A, strB31)) {
                                boolean zA1T = AbstractC93754aD.A1T(interfaceC165077nI.Azp(count2), 1);
                                String strAcG = interfaceC165077nI.AcG(count2);
                                String strB312 = interfaceC165077nI.B31(count);
                                long j = this.A00;
                                JSONObject jSONObject = c7fpAYP.A00;
                                Integer numA0X = AbstractC93744aC.A0X("bot_action_int", jSONObject);
                                Integer numA0X2 = AbstractC93744aC.A0X("sentiment_int", jSONObject);
                                Integer numA0X3 = AbstractC93744aC.A0X("sentiment_intensity_int", jSONObject);
                                if (strAcG == null || AbstractC18130li.A0Q(strAcG)) {
                                    z = false;
                                } else {
                                    z = true;
                                    if (zA1T) {
                                    }
                                }
                                return new P17(null, numA0X, numA0X2, numA0X3, strB312, j, zA1T, z, false);
                            }
                        } else {
                            c7fpAYP = null;
                        }
                        String strB313 = interfaceC165077nI.B31(count);
                        if (c7fpAYP == null) {
                        }
                    }
                }
            }
        }
        return new P17(null, null, null, null, null, this.A00, false, false, false);
    }
}

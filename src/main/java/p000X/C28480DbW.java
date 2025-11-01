package p000X;

import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28480DbW implements C68G {
    public static final C28480DbW A00 = new C28480DbW();
    public static final InterfaceC21907AcR A01 = C28483DbZ.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C7FP c7fpAYP;
        AbstractC187648sH abstractC187648sHA02;
        String strOptString;
        String strOptString2;
        C24750yX.A0G(interfaceC165077nI, 1);
        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
        if (interfaceC113135SiB8u == null || (c7fpAYP = interfaceC113135SiB8u.AYP()) == null || (abstractC187648sHA02 = c7fpAYP.A02(B6Z.class, "client_instruction")) == null) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        EnumC25980CMa enumC25980CMa = (EnumC25980CMa) AbstractC93764aE.A0U(EnumC25980CMa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "client_instruction_type", jSONObject);
        if (enumC25980CMa == null || jSONObject.isNull("original_prompt") || (strOptString = jSONObject.optString("original_prompt")) == null || jSONObject.isNull("original_message_otid") || (strOptString2 = jSONObject.optString("original_message_otid")) == null) {
            return null;
        }
        BWN bwn = new BWN();
        bwn.A00 = enumC25980CMa;
        bwn.A02 = strOptString;
        bwn.A01 = strOptString2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bwn;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

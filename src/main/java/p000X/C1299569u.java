package p000X;

import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import java.util.Collections;
import java.util.List;

/* renamed from: X.69u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1299569u implements C68G {
    public static final C1299569u A00 = new C1299569u();
    public static final InterfaceC21907AcR A01 = C5WY.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C6HI c6hiAYS;
        C24750yX.A0G(interfaceC165077nI, 1);
        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
        if (interfaceC113135SiB8u == null || (c6hiAYS = interfaceC113135SiB8u.AYS()) == null) {
            return null;
        }
        List listSingletonList = Collections.singletonList(Boolean.valueOf(c6hiAYS.A0C("is_ai_generated")));
        C24750yX.A0C(listSingletonList);
        List listSingletonList2 = Collections.singletonList(String.valueOf(c6hiAYS.A00.optLong("gen_ai_integrity_ent_id")));
        C24750yX.A0C(listSingletonList2);
        Enum enumA09 = c6hiAYS.A09("ai_product", C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        String string = enumA09 != null ? enumA09.toString() : null;
        if (string == null) {
            string = "";
        }
        List listSingletonList3 = Collections.singletonList(string);
        C24750yX.A0C(listSingletonList3);
        String strA0A = c6hiAYS.A0A("original_prompt_text");
        if (strA0A == null) {
            strA0A = "";
        }
        List listSingletonList4 = Collections.singletonList(strA0A);
        C24750yX.A0C(listSingletonList4);
        String strA0A2 = c6hiAYS.A0A("imagine_intent_feature");
        List listSingletonList5 = Collections.singletonList(strA0A2 != null ? strA0A2 : "");
        C24750yX.A0C(listSingletonList5);
        return new AIGeneratedMetadata(listSingletonList, listSingletonList2, listSingletonList3, listSingletonList4, listSingletonList5);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

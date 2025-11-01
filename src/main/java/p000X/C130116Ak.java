package p000X;

import org.json.JSONObject;

/* renamed from: X.6Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130116Ak implements C68G {
    public static final C130116Ak A00 = new C130116Ak();
    public static final InterfaceC21907AcR A01 = C130126Al.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        boolean z;
        Integer num;
        String strOptString;
        AbstractC187648sH abstractC187648sHA02;
        JSONObject jSONObject = null;
        C24750yX.A0G(interfaceC163177k1, 5);
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 5) {
            return null;
        }
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C153437Fi.class, "transcription_metadata")) == null) {
            z = false;
        } else {
            jSONObject = abstractC187648sHA02.A00;
            z = true;
        }
        C271918d c271918d = new C271918d(69095);
        if (!z) {
            if (((C139236fY) c271918d.get()).A00()) {
                num = C0RG.A00;
                strOptString = "";
            }
            return null;
        }
        int iOrdinal = ((EnumC198419Yw) AbstractC93754aD.A0j(EnumC198419Yw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject)).ordinal();
        if (iOrdinal == 2) {
            num = C0RG.A01;
        } else if (iOrdinal == 3) {
            num = C0RG.A0N;
        } else {
            if (iOrdinal != 5) {
                if (iOrdinal == 4) {
                    num = C0RG.A0C;
                }
                return null;
            }
            num = C0RG.A0Y;
        }
        if (jSONObject.isNull("text") || (strOptString = jSONObject.optString("text")) == null) {
            strOptString = "";
        }
        return new C9IS(strOptString, num, 2);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

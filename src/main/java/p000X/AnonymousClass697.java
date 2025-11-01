package p000X;

import org.json.JSONObject;

/* renamed from: X.697, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass697 implements C68G {
    public static final AnonymousClass697 A00 = new AnonymousClass697();
    public static final InterfaceC21907AcR A01 = C113925Wb.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        String strOptString;
        C24750yX.A0G(interfaceC163177k1, 5);
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C6HH.class, "media_accessibility_metadata")) == null) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        if (jSONObject.isNull("alt_text") || (strOptString = jSONObject.optString("alt_text")) == null) {
            return null;
        }
        return new C186288pk(strOptString, 1);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

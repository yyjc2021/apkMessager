package p000X;

import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28481DbX implements C68G {
    public static final C28481DbX A00 = new C28481DbX();
    public static final InterfaceC21907AcR A01 = BWO.A02;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        C24750yX.A0G(interfaceC163177k1, 5);
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C23379B6a.class, "content_branding_metadata")) == null) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        EnumC25985CMf enumC25985CMf = (EnumC25985CMf) AbstractC93764aE.A0U(EnumC25985CMf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "content_branding_option", jSONObject);
        Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("is_content_branding_enabled", jSONObject.optInt("is_content_branding_enabled") == 1));
        BWO bwo = new BWO();
        bwo.A00 = enumC25985CMf;
        bwo.A01 = boolValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bwo;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

package p000X;

import org.json.JSONObject;

/* renamed from: X.6Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130056Ae implements C68G {
    public static final C130056Ae A00 = new C130056Ae();
    public static final InterfaceC21907AcR A01 = C130066Af.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        C24750yX.A0G(interfaceC165077nI, 1);
        Object objB8u = interfaceC165077nI.B8u(i);
        if (objB8u == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8u).A02(C6HK.class, "marketplace_smart_replies_metadata")) == null) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        return new C9IT((EnumC198369Yr) AbstractC93764aE.A0U(EnumC198369Yr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, AbstractC165597oP.A00(42), jSONObject), AbstractC93764aE.A0c("bot_response_id", jSONObject), AbstractC93734aB.A19("listing_id", jSONObject), AbstractC93734aB.A19("seller_id", jSONObject));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

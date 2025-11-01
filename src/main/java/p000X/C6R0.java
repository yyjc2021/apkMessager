package p000X;

import org.json.JSONObject;

/* renamed from: X.6R0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6R0 implements C68G {
    public static final C6R0 A00 = new C6R0();
    public static final InterfaceC21907AcR A01 = C68Q.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        C24750yX.A0G(interfaceC163177k1, 5);
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(C63C.class, "memories")) == null) {
            return null;
        }
        JSONObject jSONObject = new C153377Fc(abstractC187648sHA02.A00).A00;
        long jOptLong = jSONObject.optLong("original_message_creation_ts");
        long jOptLong2 = jSONObject.optLong(AbstractC22351AkC.A00(164));
        String strA0U = ((C78543ks) C272118f.A01(32777)).A0U(C0RG.A06, jOptLong);
        C24750yX.A0C(strA0U);
        return new C1725884f(strA0U, jOptLong2);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

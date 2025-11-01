package p000X;

import org.json.JSONObject;

/* renamed from: X.68P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68P implements C68G {
    public static final C68P A00 = new C68P();
    public static final InterfaceC21907AcR A01 = C68Q.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        InterfaceC114275Yq interfaceC114275YqBPU;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        Object objA0H;
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (interfaceC114275YqBPU = c6dj.BPU()) == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (objA0H = c139066fHA0E.A0H()) == null) {
            return null;
        }
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) objA0H;
        if (abstractC187648sH.A0B("__typename").hashCode() != 1792518694) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sH.A00;
        long jOptLong = jSONObject.optLong("original_message_creation_ts");
        long jOptLong2 = jSONObject.optLong("server_id");
        String strA0U = ((C78543ks) C272118f.A01(32777)).A0U(C0RG.A06, jOptLong * 1000);
        C24750yX.A0C(strA0U);
        return new C1725884f(strA0U, jOptLong2);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

package p000X;

import org.json.JSONObject;

/* renamed from: X.6AU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AU implements C68G {
    public static final C6AU A00 = new C6AU();
    public static final InterfaceC21907AcR A01 = C6AV.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Object objBPU;
        AbstractC187648sH abstractC187648sHA02;
        if (c6dj == 0 || ((ECS) c6dj).mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (objBPU = c6dj.BPU()) == null || (abstractC187648sHA02 = ((AbstractC187648sH) objBPU).A02(C139206fV.class, "layout_config")) == null) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sHA02.A00;
        return new C139936gj(jSONObject.optInt("collapsible_id"), jSONObject.optBoolean("centered", AbstractC93754aD.A1T(jSONObject.optInt("centered"), 1)), jSONObject.optBoolean("uses_max_available_width", AbstractC93754aD.A1T(jSONObject.optInt("uses_max_available_width"), 1)));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

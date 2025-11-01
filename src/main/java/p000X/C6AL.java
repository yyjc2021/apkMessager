package p000X;

import org.json.JSONObject;

/* renamed from: X.6AL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AL implements InterfaceC163187k2 {
    public static final C6AL A00 = new C6AL();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163187k2
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
        C24750yX.A0G(interfaceC165277nf, 0);
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
        if (abstractC187648sH.A0B("__typename").hashCode() != 21929070) {
            return null;
        }
        JSONObject jSONObject = abstractC187648sH.A00;
        return new C6EJ(AbstractC93734aB.A19("payload", jSONObject), AbstractC93734aB.A19("type", jSONObject), jSONObject.optInt("version_number"), AbstractC93764aE.A0c("bloks_versioning_id", jSONObject));
    }
}

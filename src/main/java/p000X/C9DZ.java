package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.9DZ */
/* loaded from: classes5.dex */
public final class C9DZ extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9DZ(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    public C9DC A0D() {
        AbstractC187648sH abstractC187648sHA02 = A02(C9DS.class, "unified_response");
        if (abstractC187648sHA02 != null) {
            return new C9DC(abstractC187648sHA02.A00);
        }
        return null;
    }

    @NeverInline
    public C9DQ A0E() {
        AbstractC187648sH abstractC187648sHA02 = A02(C9DR.class, "search_metadata");
        if (abstractC187648sHA02 != null) {
            return new C9DQ(abstractC187648sHA02.A00);
        }
        return null;
    }
}

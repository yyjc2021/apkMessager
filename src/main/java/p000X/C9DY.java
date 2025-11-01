package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.9DY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9DY extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C9DY(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @NeverInline
    public C9DX A0D() {
        AbstractC187648sH abstractC187648sHA02 = A02(C9DX.class, "view_model");
        Preconditions.checkNotNull(abstractC187648sHA02);
        C24750yX.A0C(abstractC187648sHA02);
        return (C9DX) abstractC187648sHA02;
    }
}

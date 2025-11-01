package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.8yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190878yk extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C190878yk(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @NeverInline
    public EnumC170697y2 A0D() {
        return (EnumC170697y2) A08("message_type", EnumC170697y2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
    }

    @NeverInline
    public C9DK A0E() {
        AbstractC187648sH abstractC187648sHA02 = A02(C9DG.class, "prompt_info");
        if (abstractC187648sHA02 != null) {
            return new C9DK(abstractC187648sHA02.A00);
        }
        return null;
    }
}

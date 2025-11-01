package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.9DX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9DX extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9DX(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @NeverInline
    public C9DW A0D() {
        if (A0B("__typename").hashCode() != -479256166) {
            return null;
        }
        return new C9DW(this.A00);
    }
}

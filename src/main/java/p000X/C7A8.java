package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.7A8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7A8 extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7A8(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    public C7AW A0D() {
        if (A0B("__typename").hashCode() != -913926842) {
            return null;
        }
        return new C7AW(this.A00);
    }

    @NeverInline
    public C7AE A0E() {
        if (A0B("__typename").hashCode() != -898487548) {
            return null;
        }
        return new C7AE(this.A00);
    }
}

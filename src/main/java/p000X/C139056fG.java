package p000X;

import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.6fG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139056fG extends AbstractC187648sH implements InterfaceC39441nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C139056fG(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @NeverInline
    public C7GM A0D() {
        if (A0B("__typename").hashCode() != -910647325) {
            return null;
        }
        return new C7GM(this.A00);
    }

    @NeverInline
    public C139066fH A0E() {
        if (A0B("__typename").hashCode() != -592283506) {
            return null;
        }
        return new C139066fH(this.A00);
    }
}

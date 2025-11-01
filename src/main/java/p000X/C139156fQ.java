package p000X;

import org.json.JSONObject;

/* renamed from: X.6fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139156fQ extends AbstractC187648sH implements InterfaceC165277nf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C139156fQ(JSONObject jSONObject) {
        super(jSONObject);
        C24750yX.A0G(jSONObject, 1);
    }

    @Override // p000X.InterfaceC165277nf
    public C9DZ AAJ() {
        if (A0B("__typename").hashCode() != 1638883414) {
            return null;
        }
        return new C9DZ(this.A00);
    }

    @Override // p000X.InterfaceC165277nf
    public C7A3 AAK() {
        if (A0B("__typename").hashCode() != -1409607813) {
            return null;
        }
        return new C7A3(this.A00);
    }
}

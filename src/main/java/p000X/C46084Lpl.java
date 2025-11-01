package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Lpl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46084Lpl extends C0JW {
    public MH0 A00;
    public C46090Lpv A01;
    public String A02;
    public String A03;

    public final String A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("uid", this.A03);
        jSONObjectA15.put("at", this.A00.typeName);
        jSONObjectA15.put("credentialId", this.A02);
        jSONObjectA15.put("prfInput", AbstractC44812L6r.A16(this.A01.A00.A00));
        return C24750yX.A03(jSONObjectA15);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46084Lpl) {
                C46084Lpl c46084Lpl = (C46084Lpl) obj;
                if (!C24750yX.areEqual(this.A03, c46084Lpl.A03) || this.A00 != c46084Lpl.A00 || !C24750yX.areEqual(this.A02, c46084Lpl.A02) || !C24750yX.areEqual(this.A01, c46084Lpl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A03))));
    }
}

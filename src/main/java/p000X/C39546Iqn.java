package p000X;

import org.json.JSONObject;

/* renamed from: X.Iqn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39546Iqn extends J14 {
    public JSONObject A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39546Iqn) && C24750yX.areEqual(this.A00, ((C39546Iqn) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProcessPlatformEvent(jsonObject=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

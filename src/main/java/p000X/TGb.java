package p000X;

import java.util.Map;

/* loaded from: classes11.dex */
public final class TGb {
    public final C59557TsM A00;
    public final Map A01;

    public TGb(C59557TsM c59557TsM, Map map) {
        this.A00 = c59557TsM;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TGb) {
                TGb tGb = (TGb) obj;
                if (!C24750yX.areEqual(this.A00, tGb.A00) || !C24750yX.areEqual(this.A01, tGb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnnotatedStringWithContent(text=");
        sbA0k.append((Object) this.A00);
        sbA0k.append(", inlineContent=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

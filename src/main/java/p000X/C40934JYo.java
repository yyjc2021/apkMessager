package p000X;

import java.util.List;

/* renamed from: X.JYo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40934JYo {
    public final String A00;
    public final List A01;

    public C40934JYo(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40934JYo) {
                C40934JYo c40934JYo = (C40934JYo) obj;
                if (!C24750yX.areEqual(this.A00, c40934JYo.A00) || !C24750yX.areEqual(this.A01, c40934JYo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18P.A05(this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiPlannerInstruction(title=");
        sbA0k.append(this.A00);
        sbA0k.append(", sources=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

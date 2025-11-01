package p000X;

import java.util.List;

/* renamed from: X.JYr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40937JYr {
    public final String A00;
    public final List A01;

    public C40937JYr(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40937JYr) {
                C40937JYr c40937JYr = (C40937JYr) obj;
                if (!C24750yX.areEqual(this.A00, c40937JYr.A00) || !C24750yX.areEqual(this.A01, c40937JYr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichTextParams(text=");
        sbA0k.append(this.A00);
        sbA0k.append(", richTextEntities=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

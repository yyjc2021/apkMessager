package p000X;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* renamed from: X.0no */
/* loaded from: classes.dex */
public final class C19280no {
    public final String A00;
    public final List A01;
    public final Set A02;
    public final C0K4 A03;
    public final boolean A04;

    public C19280no(String str, List list, Set set, boolean z) {
        C24750yX.A0G(list, 1);
        this.A01 = list;
        this.A00 = str;
        this.A02 = set;
        this.A04 = z;
        this.A03 = AnonymousClass016.A00(C0RG.A0C, new C19320ns(this));
    }

    public static void A00(C19280no c19280no, AbstractCollection abstractCollection, List list) {
        abstractCollection.add(new C19280no(c19280no.A00, list, c19280no.A02, c19280no.A04));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19280no)) {
            return false;
        }
        C19280no c19280no = (C19280no) obj;
        return C24750yX.areEqual(c19280no.A00, this.A00) && C24750yX.areEqual(c19280no.A02, this.A02) && C24750yX.areEqual(c19280no.A01, this.A01) && c19280no.A04 == this.A04;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A02, this.A01, Boolean.valueOf(this.A04)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExpectedAppIdentity(certificateHashes=");
        sbA0k.append(this.A03.getValue());
        sbA0k.append(", packageName='");
        sbA0k.append(this.A00);
        sbA0k.append("', domains=");
        sbA0k.append(this.A02);
        sbA0k.append(", allowExtraTrailingSigningCerts=");
        sbA0k.append(this.A04);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}

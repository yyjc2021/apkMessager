package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.71g */
/* loaded from: classes4.dex */
public final class C1510871g {
    public C1510771f A00;
    public CharSequence A01;
    public Set A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public C1510871g(AnonymousClass705 anonymousClass705) {
        this.A02 = new HashSet();
        this.A03 = anonymousClass705.A03;
        this.A01 = anonymousClass705.A01;
        this.A04 = anonymousClass705.A04;
        this.A05 = anonymousClass705.A05;
        this.A00 = anonymousClass705.A00;
        this.A02 = new HashSet(anonymousClass705.A02);
    }

    public void A00(CharSequence charSequence) {
        this.A01 = charSequence;
        if (charSequence == null) {
            C2N6.A07(charSequence, "initialText");
            throw C0RU.createAndThrow();
        }
        if (this.A02.contains("initialText")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A02);
        this.A02 = hashSet;
        hashSet.add("initialText");
    }

    public C1510871g() {
        this.A02 = new HashSet();
        this.A04 = true;
    }
}

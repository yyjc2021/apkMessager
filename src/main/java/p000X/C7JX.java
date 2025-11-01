package p000X;

/* renamed from: X.7JX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JX extends C0JW implements InterfaceC1519178w {
    public C6FS A00;
    public String A01;

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A00.requiredCapability;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JX) {
                C7JX c7jx = (C7JX) obj;
                if (!C24750yX.areEqual(this.A01, c7jx.A01) || this.A00 != c7jx.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExternalLinkCallToAction(link=");
        sbA0k.append(this.A01);
        sbA0k.append(", action=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

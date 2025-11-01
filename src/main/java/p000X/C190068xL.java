package p000X;

/* renamed from: X.8xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190068xL extends AbstractC189798wn {
    public final AbstractC189798wn A00;
    public final AbstractC189798wn A01;

    public C190068xL(AbstractC189798wn abstractC189798wn, AbstractC189798wn abstractC189798wn2) {
        this.A00 = abstractC189798wn;
        this.A01 = abstractC189798wn2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C190068xL) {
                C190068xL c190068xL = (C190068xL) obj;
                if (!C24750yX.areEqual(this.A00, c190068xL.A00) || !C24750yX.areEqual(this.A01, c190068xL.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}

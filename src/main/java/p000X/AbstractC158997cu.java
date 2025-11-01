package p000X;

/* renamed from: X.7cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158997cu implements InterfaceC165347no {
    public InterfaceC165347no A00;

    @Override // p000X.InterfaceC162277iT
    public final boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!(interfaceC162277iT instanceof AbstractC158997cu)) {
            return false;
        }
        AbstractC158997cu abstractC158997cu = (AbstractC158997cu) interfaceC162277iT;
        if (!this.A00.Bam(abstractC158997cu.A00)) {
            return false;
        }
        C5C9 c5c9 = (C5C9) this;
        if (!(abstractC158997cu instanceof C5C9)) {
            return false;
        }
        C5C9 c5c92 = (C5C9) abstractC158997cu;
        return C24750yX.areEqual(c5c9.A04, c5c92.A04) && C24750yX.areEqual(c5c9.A05, c5c92.A05) && c5c9.A03 == c5c92.A03 && c5c9.A00 == c5c92.A00 && c5c9.A01 == c5c92.A01 && c5c9.A02 == c5c92.A02;
    }
}

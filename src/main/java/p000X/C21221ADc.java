package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.ADc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21221ADc implements InterfaceC21880Abz {
    public ImmutableList A00;
    public boolean A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21221ADc) {
                C21221ADc c21221ADc = (C21221ADc) obj;
                if (this.A01 != c21221ADc.A01 || this.A02 != c21221ADc.A02 || !C24750yX.areEqual(this.A00, c21221ADc.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A05(this.A01), this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DominantSpeakerParticipantsViewState{isCameraOn=");
        sbA0k.append(this.A01);
        sbA0k.append(", isVisible=");
        sbA0k.append(this.A02);
        sbA0k.append(", remoteParticipantIds=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}

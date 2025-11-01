package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.DPz */
/* loaded from: classes6.dex */
public final class C28201DPz implements InterfaceC21880Abz {
    public ImmutableList A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C28201DPz) && C24750yX.areEqual(this.A00, ((C28201DPz) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ViewJoinRequestsDrawerViewState{pendingParticipants=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}

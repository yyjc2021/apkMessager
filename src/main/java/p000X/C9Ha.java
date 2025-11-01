package p000X;

/* renamed from: X.9Ha, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Ha extends C0JW {
    public final String A00;

    public C9Ha(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C9Ha) && C24750yX.areEqual(this.A00, ((C9Ha) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("PeerStartedScreenSharingAction(peerId=", this.A00);
    }
}

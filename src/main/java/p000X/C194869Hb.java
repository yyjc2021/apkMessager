package p000X;

/* renamed from: X.9Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194869Hb extends C0JW {
    public final String A00;

    public C194869Hb(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C194869Hb) && C24750yX.areEqual(this.A00, ((C194869Hb) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("PeerStoppedScreenSharingAction(peerId=", this.A00);
    }
}

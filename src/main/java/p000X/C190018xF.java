package p000X;

/* renamed from: X.8xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190018xF implements InterfaceC21880Abz {
    public final int A00;

    public C190018xF(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C190018xF) && this.A00 == ((C190018xF) obj).A00);
    }

    public int hashCode() {
        return ((((this.A00 + 31) * 31) + 1237) * 31) + 1237;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LeaveCallScreenButtonViewState{leaveDestination=");
        sbA0k.append(this.A00);
        sbA0k.append(", useDownChevronForChat=");
        sbA0k.append(false);
        sbA0k.append(", useLeftArrowForInbox=");
        return AbstractC165647oU.A0c(sbA0k, false);
    }
}

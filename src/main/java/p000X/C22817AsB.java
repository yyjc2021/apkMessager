package p000X;

/* renamed from: X.AsB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22817AsB implements InterfaceC21880Abz {
    public final int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C22817AsB(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A00 = i;
        this.A01 = z;
        this.A02 = z2;
        this.A03 = z3;
        this.A04 = z4;
        this.A05 = z5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22817AsB) {
                C22817AsB c22817AsB = (C22817AsB) obj;
                if (this.A00 != c22817AsB.A00 || this.A01 != c22817AsB.A01 || this.A02 != c22817AsB.A02 || this.A03 != c22817AsB.A03 || this.A04 != c22817AsB.A04 || this.A05 != c22817AsB.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(this.A00 + 31, this.A01), this.A02), this.A03), this.A04), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScreenSharingDrawerPluginViewState{bottomPaddingPx=");
        sbA0k.append(this.A00);
        sbA0k.append(", isAudioSharingEnabled=");
        sbA0k.append(this.A01);
        sbA0k.append(", isContentTopAligned=");
        sbA0k.append(this.A02);
        sbA0k.append(", isInFullDrawer=");
        sbA0k.append(this.A03);
        sbA0k.append(", isLocalMediaShareEnabled=");
        sbA0k.append(this.A04);
        sbA0k.append(", isSharing=");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}

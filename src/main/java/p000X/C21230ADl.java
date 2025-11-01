package p000X;

import android.graphics.Rect;

/* renamed from: X.ADl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21230ADl implements InterfaceC21880Abz {
    public final int A00;
    public final Rect A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C21230ADl(C207999u3 c207999u3) {
        this.A02 = c207999u3.A02;
        this.A03 = c207999u3.A03;
        this.A04 = c207999u3.A04;
        this.A00 = c207999u3.A00;
        this.A05 = c207999u3.A05;
        this.A01 = c207999u3.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21230ADl) {
                C21230ADl c21230ADl = (C21230ADl) obj;
                if (!C24750yX.areEqual(this.A02, c21230ADl.A02) || this.A03 != c21230ADl.A03 || this.A04 != c21230ADl.A04 || this.A00 != c21230ADl.A00 || this.A05 != c21230ADl.A05 || !C24750yX.areEqual(this.A01, c21230ADl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A03), this.A04) * 31) + this.A00, this.A05));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SelfVideoParticipantViewState{debugText=");
        sbA0k.append(this.A02);
        sbA0k.append(", isAnyEffectApplied=");
        sbA0k.append(this.A03);
        sbA0k.append(", isShowLoading=");
        sbA0k.append(this.A04);
        sbA0k.append(", muteIconLocation=");
        sbA0k.append(this.A00);
        sbA0k.append(", showEffectEntrypoint=");
        sbA0k.append(this.A05);
        sbA0k.append(", windowInsetsPadding=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }
}

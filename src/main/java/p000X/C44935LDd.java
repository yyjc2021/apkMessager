package p000X;

/* renamed from: X.LDd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44935LDd {
    public final EnumC36980HgU A00;

    public C44935LDd(EnumC36980HgU enumC36980HgU) {
        this.A00 = enumC36980HgU;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C44935LDd) && this.A00 == ((C44935LDd) obj).A00);
    }

    public int hashCode() {
        EnumC36980HgU enumC36980HgU = this.A00;
        if (enumC36980HgU == null) {
            return 0;
        }
        return enumC36980HgU.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransitionUpdate(animationType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

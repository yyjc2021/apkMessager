package p000X;

/* renamed from: X.JYl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40931JYl {
    public final EnumC40032Iyw A00;
    public final EnumC40033Iyx A01;

    public C40931JYl(EnumC40032Iyw enumC40032Iyw, EnumC40033Iyx enumC40033Iyx) {
        this.A00 = enumC40032Iyw;
        this.A01 = enumC40033Iyx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40931JYl) {
                C40931JYl c40931JYl = (C40931JYl) obj;
                if (this.A00 != c40931JYl.A00 || this.A01 != c40931JYl.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiModeIconData(iconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", iconColor=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

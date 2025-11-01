package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154407Jd extends C0JW implements InterfaceC161597hN {
    public final EnumC134246Ry A00;
    public final Integer A01;

    @NeverInline
    public C154407Jd(EnumC134246Ry enumC134246Ry, Integer num) {
        C24750yX.A0G(enumC134246Ry, 1);
        this.A00 = enumC134246Ry;
        this.A01 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C154407Jd) {
                C154407Jd c154407Jd = (C154407Jd) obj;
                if (this.A00 != c154407Jd.A00 || !C24750yX.areEqual(this.A01, c154407Jd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadActionMention(mentionType=");
        sbA0k.append(this.A00);
        sbA0k.append(", mentionId=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JZe */
/* loaded from: classes8.dex */
public final class C40949JZe {
    public String A05 = null;
    public boolean A06 = true;
    public EnumC40033Iyx A01 = null;
    public EnumC40033Iyx A02 = null;
    public EnumC40028Iys A03 = null;
    public Float A04 = null;
    public C29X A00 = null;

    public C40949JZe() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40949JZe) {
                C40949JZe c40949JZe = (C40949JZe) obj;
                if (!C24750yX.areEqual(this.A05, c40949JZe.A05) || this.A06 != c40949JZe.A06 || this.A01 != c40949JZe.A01 || this.A02 != c40949JZe.A02 || this.A03 != c40949JZe.A03 || !C24750yX.areEqual(this.A04, c40949JZe.A04) || !C24750yX.areEqual(this.A00, c40949JZe.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AbstractC56782gY.A01(C18P.A05(this.A05) * 31, this.A06) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAISourceUIConfig(customText=");
        sbA0k.append(this.A05);
        sbA0k.append(", showBubble=");
        sbA0k.append(this.A06);
        sbA0k.append(", backgroundColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", textColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", textType=");
        sbA0k.append(this.A03);
        sbA0k.append(", iconSize=");
        sbA0k.append(this.A04);
        sbA0k.append(", style=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

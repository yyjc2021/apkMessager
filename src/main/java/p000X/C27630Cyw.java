package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Cyw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27630Cyw {
    public D5V A00;
    public D5R A01;

    public C27630Cyw() {
        D5R d5r = new D5R("", null);
        D5V d5v = new D5V(null, C25873CHt.A00, null, C17700kr.A00);
        this.A01 = d5r;
        this.A00 = d5v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27630Cyw) {
                C27630Cyw c27630Cyw = (C27630Cyw) obj;
                if (!C24750yX.areEqual(this.A01, c27630Cyw.A01) || !C24750yX.areEqual(this.A00, c27630Cyw.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiCustomizationData(instructionData=");
        sbA0k.append(this.A01);
        sbA0k.append(", modesData=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

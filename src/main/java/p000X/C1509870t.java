package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.70t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509870t implements InterfaceC21900AcK {
    public final Sticker A00;
    public final String A01;
    public final String A02;

    public C1509870t(Sticker sticker, String str, String str2) {
        this.A01 = str;
        this.A00 = sticker;
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509870t) {
                C1509870t c1509870t = (C1509870t) obj;
                if (!C24750yX.areEqual(this.A01, c1509870t.A01) || !C24750yX.areEqual(this.A00, c1509870t.A00) || !C24750yX.areEqual(this.A02, c1509870t.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A04(this.A01, 31)));
    }
}

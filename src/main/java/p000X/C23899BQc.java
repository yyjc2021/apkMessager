package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;

/* renamed from: X.BQc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23899BQc extends C0JW {
    public int A00;
    public int A01;
    public EnumC34131dQ A02;
    public EnumC34131dQ A03;
    public U9Q A04;
    public C27140CpW A05;
    public Emoji A06;
    public CharSequence A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23899BQc) {
                C23899BQc c23899BQc = (C23899BQc) obj;
                if (this.A02 != c23899BQc.A02 || !C24750yX.areEqual(this.A06, c23899BQc.A06) || !C24750yX.areEqual(this.A08, c23899BQc.A08) || !C24750yX.areEqual(this.A09, c23899BQc.A09) || !C24750yX.areEqual(this.A07, c23899BQc.A07) || !C24750yX.areEqual(this.A0B, c23899BQc.A0B) || this.A01 != c23899BQc.A01 || this.A00 != c23899BQc.A00 || this.A03 != c23899BQc.A03 || !C24750yX.areEqual(this.A0A, c23899BQc.A0A) || !C24750yX.areEqual(this.A05, c23899BQc.A05) || !C24750yX.areEqual(this.A04, c23899BQc.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A0A, AnonymousClass002.A03(this.A03, (((AnonymousClass002.A03(this.A0B, (AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A08, (C18N.A06(this.A02) + AnonymousClass001.A00(this.A06)) * 31)) + AbstractC93734aB.A02(this.A07)) * 31) + this.A01) * 31) + this.A00) * 31))));
    }
}

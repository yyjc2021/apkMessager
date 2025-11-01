package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.Erd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31738Erd extends C0JW {
    public View.OnClickListener A00;
    public S2B A01;
    public CharSequence A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31738Erd) {
                C31738Erd c31738Erd = (C31738Erd) obj;
                if (this.A08 != c31738Erd.A08 || !C24750yX.areEqual(this.A06, c31738Erd.A06) || !C24750yX.areEqual(this.A02, c31738Erd.A02) || !C24750yX.areEqual(this.A07, c31738Erd.A07) || !C24750yX.areEqual(this.A01, c31738Erd.A01) || !C24750yX.areEqual(this.A05, c31738Erd.A05) || !C24750yX.areEqual(this.A03, c31738Erd.A03) || !C24750yX.areEqual(this.A04, c31738Erd.A04) || !C24750yX.areEqual(this.A00, c31738Erd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A06, AbstractC93734aB.A06(this.A08)))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RestrictedListViewModel(isLoading=");
        sbA0k.append(this.A08);
        sbA0k.append(", title=");
        sbA0k.append(this.A06);
        sbA0k.append(", subtitle=");
        sbA0k.append((Object) this.A02);
        sbA0k.append(", users=");
        sbA0k.append(this.A07);
        sbA0k.append(", addUserClickListener=");
        sbA0k.append(this.A01);
        sbA0k.append(", emptyStateHeader=");
        sbA0k.append(this.A05);
        sbA0k.append(", emptyStateBody=");
        sbA0k.append(this.A03);
        sbA0k.append(", emptyStateButtonLabel=");
        sbA0k.append(this.A04);
        sbA0k.append(", emptyStateOnClickListener=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

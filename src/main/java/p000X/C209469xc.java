package p000X;

import android.net.Uri;
import android.view.View;

/* renamed from: X.9xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209469xc {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final View.OnClickListener A03;
    public final EnumC34141dR A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C209469xc(Uri uri, View.OnClickListener onClickListener, EnumC34141dR enumC34141dR, int i, int i2, boolean z, boolean z2, boolean z3) {
        C2N6.A07(onClickListener, "clickListener");
        this.A03 = onClickListener;
        this.A00 = i;
        this.A02 = uri;
        this.A05 = z;
        this.A06 = z2;
        C2N6.A07(enumC34141dR, "migButtonIconName");
        this.A04 = enumC34141dR;
        this.A07 = z3;
        this.A01 = i2;
        if (i2 == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (this.A00 == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (enumC34141dR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (enumC34141dR == EnumC34141dR.A1v) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209469xc) {
                C209469xc c209469xc = (C209469xc) obj;
                if (!C24750yX.areEqual(this.A03, c209469xc.A03) || this.A00 != c209469xc.A00 || !C24750yX.areEqual(this.A02, c209469xc.A02) || this.A05 != c209469xc.A05 || this.A06 != c209469xc.A06 || this.A04 != c209469xc.A04 || this.A07 != c209469xc.A07 || this.A01 != c209469xc.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A04(this.A02, (C2N6.A03(this.A03) * 31) + this.A00), this.A05), this.A06) * 31) + AbstractC165647oU.A08(this.A04), this.A07) * 31) + this.A01;
    }
}

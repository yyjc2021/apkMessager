package p000X;

import android.net.Uri;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IF8 extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Uri A03;
    public final InterfaceC44327Kum A04;
    public final EnumC25903CJb A05;
    public final C38284IEt A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final Function1 A0B;
    public final Function1 A0C;
    public final boolean A0D;
    public final boolean A0E;

    public IF8(Uri uri, InterfaceC44327Kum interfaceC44327Kum, EnumC25903CJb enumC25903CJb, C38284IEt c38284IEt, String str, String str2, String str3, String str4, Function1 function1, Function1 function12, int i, int i2, int i3, boolean z, boolean z2) {
        C24750yX.A0G(str, 2);
        this.A06 = c38284IEt;
        this.A08 = str;
        this.A09 = str2;
        this.A0A = str3;
        this.A07 = str4;
        this.A0E = z;
        this.A0D = z2;
        this.A05 = enumC25903CJb;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
        this.A04 = interfaceC44327Kum;
        this.A0C = function1;
        this.A03 = uri;
        this.A0B = function12;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF8) {
                IF8 if8 = (IF8) obj;
                if (!C24750yX.areEqual(this.A06, if8.A06) || !C24750yX.areEqual(this.A08, if8.A08) || !C24750yX.areEqual(this.A09, if8.A09) || !C24750yX.areEqual(this.A0A, if8.A0A) || !C24750yX.areEqual(this.A07, if8.A07) || this.A0E != if8.A0E || this.A0D != if8.A0D || this.A05 != if8.A05 || this.A02 != if8.A02 || this.A01 != if8.A01 || this.A00 != if8.A00 || !C24750yX.areEqual(this.A04, if8.A04) || !C24750yX.areEqual(this.A0C, if8.A0C) || !C24750yX.areEqual(this.A03, if8.A03) || !C24750yX.areEqual(this.A0B, if8.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AnonymousClass002.A03(this.A05, AbstractC56782gY.A01(AbstractC56782gY.A01((((((AnonymousClass001.A04(this.A08, AnonymousClass001.A00(this.A06) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A07)) * 31, this.A0E), this.A0D)) + this.A02) * 31) + this.A01) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A0B);
    }
}

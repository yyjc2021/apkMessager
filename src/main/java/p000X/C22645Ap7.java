package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.Ap7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22645Ap7 extends C0JW {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Uri A03;
    public final C22571Anq A04;
    public final EnumC118355hZ A05;
    public final EnumC118355hZ A06;
    public final Integer A07;
    public final Integer A08;
    public final Integer A09;
    public final Integer A0A;
    public final Long A0B;
    public final Long A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final List A0J;
    public final List A0K;

    public C22645Ap7(Uri uri, Uri uri2, C22571Anq c22571Anq, EnumC118355hZ enumC118355hZ, EnumC118355hZ enumC118355hZ2, Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2, String str, String str2, String str3, String str4, String str5, List list, List list2, int i, int i2) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str4, 17);
        C24750yX.A0G(str5, 20);
        this.A0I = str;
        this.A0H = str2;
        this.A01 = i;
        this.A00 = i2;
        this.A0D = str3;
        this.A0J = list;
        this.A0C = l;
        this.A04 = c22571Anq;
        this.A02 = uri;
        this.A05 = enumC118355hZ;
        this.A08 = num;
        this.A07 = num2;
        this.A03 = uri2;
        this.A06 = enumC118355hZ2;
        this.A0A = num3;
        this.A09 = num4;
        this.A0F = str4;
        this.A0K = list2;
        this.A0B = l2;
        this.A0E = str5;
        this.A0G = AbstractC12100Xa.A0b("-", "", "", AbstractC16250gj.A1H(str, str2, AbstractC12100Xa.A0b("", "", "", list2, null, -1), str4), null, -1);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22645Ap7) {
                C22645Ap7 c22645Ap7 = (C22645Ap7) obj;
                if (!C24750yX.areEqual(this.A0I, c22645Ap7.A0I) || !C24750yX.areEqual(this.A0H, c22645Ap7.A0H) || this.A01 != c22645Ap7.A01 || this.A00 != c22645Ap7.A00 || !C24750yX.areEqual(this.A0D, c22645Ap7.A0D) || !C24750yX.areEqual(this.A0J, c22645Ap7.A0J) || !C24750yX.areEqual(this.A0C, c22645Ap7.A0C) || !C24750yX.areEqual(this.A04, c22645Ap7.A04) || !C24750yX.areEqual(this.A02, c22645Ap7.A02) || this.A05 != c22645Ap7.A05 || !C24750yX.areEqual(this.A08, c22645Ap7.A08) || !C24750yX.areEqual(this.A07, c22645Ap7.A07) || !C24750yX.areEqual(this.A03, c22645Ap7.A03) || this.A06 != c22645Ap7.A06 || !C24750yX.areEqual(this.A0A, c22645Ap7.A0A) || !C24750yX.areEqual(this.A09, c22645Ap7.A09) || !C24750yX.areEqual(this.A0F, c22645Ap7.A0F) || !C24750yX.areEqual(this.A0K, c22645Ap7.A0K) || !C24750yX.areEqual(this.A0B, c22645Ap7.A0B) || !C24750yX.areEqual(this.A0E, c22645Ap7.A0E)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A0E, (AnonymousClass002.A03(this.A0K, AnonymousClass001.A04(this.A0F, (((AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A03, (((AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, (AnonymousClass002.A03(this.A0J, (((((AnonymousClass001.A04(this.A0H, AbstractC93734aB.A03(this.A0I)) + this.A01) * 31) + this.A00) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A0C)) * 31))) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A07)) * 31)) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A09)) * 31)) + AbstractC93734aB.A02(this.A0B)) * 31);
    }
}

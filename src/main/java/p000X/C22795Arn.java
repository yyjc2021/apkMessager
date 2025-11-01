package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Arn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22795Arn extends C0JW {
    public Integer A00;
    public final int A01;
    public final int A02;
    public final EnumC34131dQ A03;
    public final C27377Ctq A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Function1 A0A;
    public final Function1 A0B;

    public C22795Arn(EnumC34131dQ enumC34131dQ, C27377Ctq c27377Ctq, Integer num, String str, String str2, String str3, String str4, String str5, Function1 function1, Function1 function12, int i, int i2) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 4);
        this.A06 = str;
        this.A09 = str2;
        this.A03 = enumC34131dQ;
        this.A05 = str3;
        this.A07 = str4;
        this.A08 = str5;
        this.A02 = i;
        this.A01 = i2;
        this.A0A = function1;
        this.A0B = function12;
        this.A00 = num;
        this.A04 = c27377Ctq;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22795Arn) {
                C22795Arn c22795Arn = (C22795Arn) obj;
                if (!C24750yX.areEqual(this.A06, c22795Arn.A06) || !C24750yX.areEqual(this.A09, c22795Arn.A09) || this.A03 != c22795Arn.A03 || !C24750yX.areEqual(this.A05, c22795Arn.A05) || !C24750yX.areEqual(this.A07, c22795Arn.A07) || !C24750yX.areEqual(this.A08, c22795Arn.A08) || this.A02 != c22795Arn.A02 || this.A01 != c22795Arn.A01 || !C24750yX.areEqual(this.A0A, c22795Arn.A0A) || !C24750yX.areEqual(this.A0B, c22795Arn.A0B) || !C24750yX.areEqual(this.A00, c22795Arn.A00) || !C24750yX.areEqual(this.A04, c22795Arn.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A0A, (((((((AnonymousClass001.A04(this.A05, (AnonymousClass001.A04(this.A09, AbstractC93734aB.A03(this.A06)) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A08)) * 31) + this.A02) * 31) + this.A01) * 31)) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A04);
    }
}

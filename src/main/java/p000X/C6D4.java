package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;

/* renamed from: X.6D4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6D4 extends C0JW {
    public final int A00;
    public final int A01;
    public final ThreadMetadata A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final Integer A09;
    public final Long A0A;
    public final Long A0B;
    public final Long A0C;
    public final Long A0D;
    public final Long A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    /* JADX WARN: Multi-variable type inference failed */
    public C6D4(InterfaceC162797jO interfaceC162797jO) {
        ECS ecs = (ECS) interfaceC162797jO;
        boolean z = ecs.mResultSet.getBoolean(0, 84);
        int integer = ecs.mResultSet.getInteger(0, 1);
        String string = ecs.mResultSet.getString(0, 3);
        String string2 = ecs.mResultSet.getString(0, 32);
        String string3 = ecs.mResultSet.getString(0, 34);
        String string4 = ecs.mResultSet.getString(0, 8);
        String string5 = ecs.mResultSet.getString(0, 46);
        String string6 = ecs.mResultSet.getString(0, 49);
        int integer2 = ecs.mResultSet.getInteger(0, 105);
        boolean z2 = ecs.mResultSet.getBoolean(0, 111);
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 5);
        boolean z3 = ecs.mResultSet.getBoolean(0, 107);
        String string7 = ecs.mResultSet.getString(0, 6);
        String string8 = ecs.mResultSet.getString(0, 65);
        Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 101);
        ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
        String string9 = ecs.mResultSet.getString(0, 9);
        Long nullableLong3 = ecs.mResultSet.getNullableLong(0, 10);
        Long lValueOf = Long.valueOf(ecs.mResultSet.getLong(0, 7));
        Long nullableLong4 = ecs.mResultSet.getNullableLong(0, 66);
        String string10 = ecs.mResultSet.getString(0, 132);
        String string11 = ecs.mResultSet.getString(0, 133);
        String string12 = ecs.mResultSet.getString(0, 134);
        String string13 = ecs.mResultSet.getString(0, 135);
        String string14 = ecs.mResultSet.getString(0, 136);
        Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 137);
        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 138);
        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 139);
        Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(0, 140);
        Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(0, 141);
        Integer nullableInteger6 = ecs.mResultSet.getNullableInteger(0, 72);
        Integer nullableInteger7 = ecs.mResultSet.getNullableInteger(0, 71);
        this.A0U = z;
        this.A01 = integer;
        this.A0S = string;
        this.A0P = string2;
        this.A0N = string3;
        this.A0Q = string4;
        this.A0G = string5;
        this.A0H = string6;
        this.A00 = integer2;
        this.A0T = z2;
        this.A0D = nullableLong;
        this.A0V = z3;
        this.A0F = string7;
        this.A0O = string8;
        this.A0B = nullableLong2;
        this.A02 = threadMetadataB03;
        this.A0R = string9;
        this.A0E = nullableLong3;
        this.A0C = lValueOf;
        this.A0A = nullableLong4;
        this.A0I = string10;
        this.A0J = string11;
        this.A0K = string12;
        this.A0L = string13;
        this.A0M = string14;
        this.A05 = nullableInteger;
        this.A06 = nullableInteger2;
        this.A07 = nullableInteger3;
        this.A08 = nullableInteger4;
        this.A09 = nullableInteger5;
        this.A04 = nullableInteger6;
        this.A03 = nullableInteger7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6D4) {
                C6D4 c6d4 = (C6D4) obj;
                if (this.A0U != c6d4.A0U || this.A01 != c6d4.A01 || !C24750yX.areEqual(this.A0S, c6d4.A0S) || !C24750yX.areEqual(this.A0P, c6d4.A0P) || !C24750yX.areEqual(this.A0N, c6d4.A0N) || !C24750yX.areEqual(this.A0Q, c6d4.A0Q) || !C24750yX.areEqual(this.A0G, c6d4.A0G) || !C24750yX.areEqual(this.A0H, c6d4.A0H) || this.A00 != c6d4.A00 || this.A0T != c6d4.A0T || !C24750yX.areEqual(this.A0D, c6d4.A0D) || this.A0V != c6d4.A0V || !C24750yX.areEqual(this.A0F, c6d4.A0F) || !C24750yX.areEqual(this.A0O, c6d4.A0O) || !C24750yX.areEqual(this.A0B, c6d4.A0B) || !C24750yX.areEqual(this.A02, c6d4.A02) || !C24750yX.areEqual(this.A0R, c6d4.A0R) || !C24750yX.areEqual(this.A0E, c6d4.A0E) || !C24750yX.areEqual(this.A0C, c6d4.A0C) || !C24750yX.areEqual(this.A0A, c6d4.A0A) || !C24750yX.areEqual(this.A0I, c6d4.A0I) || !C24750yX.areEqual(this.A0J, c6d4.A0J) || !C24750yX.areEqual(this.A0K, c6d4.A0K) || !C24750yX.areEqual(this.A0L, c6d4.A0L) || !C24750yX.areEqual(this.A0M, c6d4.A0M) || !C24750yX.areEqual(this.A05, c6d4.A05) || !C24750yX.areEqual(this.A06, c6d4.A06) || !C24750yX.areEqual(this.A07, c6d4.A07) || !C24750yX.areEqual(this.A08, c6d4.A08) || !C24750yX.areEqual(this.A09, c6d4.A09) || !C24750yX.areEqual(this.A04, c6d4.A04) || !C24750yX.areEqual(this.A03, c6d4.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((AbstractC56782gY.A01((AbstractC56782gY.A01((((((((((((((((AbstractC93734aB.A06(this.A0U) + this.A01) * 31) + C18P.A05(this.A0S)) * 31) + C18P.A05(this.A0P)) * 31) + C18P.A05(this.A0N)) * 31) + C18P.A05(this.A0Q)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0H)) * 31) + this.A00) * 31, this.A0T) + AnonymousClass001.A00(this.A0D)) * 31, this.A0V) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0O)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0R)) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0M)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A03);
    }
}

package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4JV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4JV implements C4ZF {
    public C49T A00;

    @Override // p000X.C4ZF
    public C4KG B2S(int i) {
        C49T c49t = this.A00;
        Integer nullableInteger = c49t.mResultSet.getNullableInteger(i, 24);
        Long nullableLong = c49t.mResultSet.getNullableLong(i, 23);
        String string = c49t.mResultSet.getString(i, 25);
        String string2 = c49t.mResultSet.getString(i, 27);
        String string3 = c49t.mResultSet.getString(i, 51);
        Integer nullableInteger2 = c49t.mResultSet.getNullableInteger(i, 52);
        Integer nullableInteger3 = c49t.mResultSet.getNullableInteger(i, 53);
        String string4 = c49t.mResultSet.getString(i, 57);
        String string5 = c49t.mResultSet.getString(i, 58);
        String string6 = c49t.mResultSet.getString(i, 59);
        Boolean nullableBoolean = c49t.mResultSet.getNullableBoolean(i, 60);
        String string7 = c49t.mResultSet.getString(i, 61);
        Long nullableLong2 = c49t.mResultSet.getNullableLong(i, 62);
        String string8 = c49t.mResultSet.getString(i, 63);
        Long nullableLong3 = c49t.mResultSet.getNullableLong(i, 64);
        String string9 = c49t.mResultSet.getString(i, 65);
        Long nullableLong4 = c49t.mResultSet.getNullableLong(i, 66);
        Boolean nullableBoolean2 = c49t.mResultSet.getNullableBoolean(i, 67);
        Long nullableLong5 = c49t.mResultSet.getNullableLong(i, 56);
        Integer nullableInteger4 = c49t.mResultSet.getNullableInteger(i, 68);
        C4QI c4qi = new C4QI();
        c4qi.A04 = nullableInteger;
        c4qi.A06 = nullableLong;
        c4qi.A0C = string;
        c4qi.A0D = string2;
        c4qi.A0B = string3;
        c4qi.A02 = nullableInteger2;
        c4qi.A03 = nullableInteger3;
        c4qi.A0E = string4;
        c4qi.A0F = string5;
        c4qi.A0J = string6;
        c4qi.A00 = nullableBoolean;
        c4qi.A0G = string7;
        c4qi.A08 = nullableLong2;
        c4qi.A0I = string8;
        c4qi.A09 = nullableLong3;
        c4qi.A0H = string9;
        c4qi.A07 = nullableLong4;
        c4qi.A01 = nullableBoolean2;
        c4qi.A0A = nullableLong5;
        c4qi.A05 = nullableInteger4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long j = c49t.mResultSet.getLong(i, 2);
        Long nullableLong6 = c49t.mResultSet.getNullableLong(i, 8);
        Long nullableLong7 = c49t.mResultSet.getNullableLong(i, 9);
        Long nullableLong8 = c49t.mResultSet.getNullableLong(i, 10);
        boolean z = c49t.mResultSet.getBoolean(i, 28);
        boolean z2 = c49t.mResultSet.getBoolean(i, 22);
        String string10 = c49t.mResultSet.getString(i, 5);
        String string11 = c49t.mResultSet.getString(i, 15);
        C24750yX.A0C(string11);
        long integer = c49t.mResultSet.getInteger(i, 11);
        long integer2 = c49t.mResultSet.getInteger(i, 13);
        boolean z3 = c49t.mResultSet.getBoolean(i, 16);
        String string12 = c49t.mResultSet.getString(i, 19);
        String string13 = c49t.mResultSet.getString(i, 17);
        boolean z4 = c49t.mResultSet.getBoolean(i, 49);
        Long nullableLong9 = c49t.mResultSet.getNullableLong(i, 54);
        C4KG c4kg = new C4KG();
        c4kg.A00 = j;
        c4kg.A07 = nullableLong6;
        c4kg.A04 = nullableLong9;
        c4kg.A05 = nullableLong7;
        c4kg.A0B = string12;
        c4kg.A06 = nullableLong8;
        c4kg.A0A = string11;
        c4kg.A02 = integer;
        c4kg.A01 = integer2;
        c4kg.A08 = string10;
        c4kg.A0G = z3;
        c4kg.A0D = z;
        c4kg.A0E = z2;
        c4kg.A0F = z4;
        c4kg.A09 = string13;
        c4kg.A0C = false;
        c4kg.A03 = c4qi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4kg;
    }

    @Override // p000X.C4ZF
    public int getCount() {
        return this.A00.mResultSet.getCount();
    }
}

package p000X;

import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Map;

/* renamed from: X.1G3 */
/* loaded from: classes2.dex */
public abstract class C1G3 {
    /* JADX WARN: Removed duplicated region for block: B:171:0x017a A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:132:0x009c, B:134:0x00aa, B:136:0x00c1, B:137:0x00c7, B:139:0x00d4, B:141:0x00dc, B:144:0x00e9, B:149:0x00fe, B:146:0x00f1, B:147:0x00f5, B:148:0x00f8, B:150:0x00ff, B:152:0x0110, B:169:0x0174, B:171:0x017a, B:172:0x017d, B:174:0x0187, B:176:0x0196, B:178:0x019c, B:180:0x01a7, B:182:0x01ad, B:184:0x01db, B:153:0x0113, B:155:0x0124, B:156:0x0127, B:158:0x0138, B:159:0x013b, B:161:0x014a, B:162:0x014d, B:164:0x015c, B:165:0x015f, B:167:0x016f, B:179:0x01a2), top: B:190:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0187 A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:132:0x009c, B:134:0x00aa, B:136:0x00c1, B:137:0x00c7, B:139:0x00d4, B:141:0x00dc, B:144:0x00e9, B:149:0x00fe, B:146:0x00f1, B:147:0x00f5, B:148:0x00f8, B:150:0x00ff, B:152:0x0110, B:169:0x0174, B:171:0x017a, B:172:0x017d, B:174:0x0187, B:176:0x0196, B:178:0x019c, B:180:0x01a7, B:182:0x01ad, B:184:0x01db, B:153:0x0113, B:155:0x0124, B:156:0x0127, B:158:0x0138, B:159:0x013b, B:161:0x014a, B:162:0x014d, B:164:0x015c, B:165:0x015f, B:167:0x016f, B:179:0x01a2), top: B:190:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01a2 A[Catch: Exception -> 0x01e0, TryCatch #0 {Exception -> 0x01e0, blocks: (B:132:0x009c, B:134:0x00aa, B:136:0x00c1, B:137:0x00c7, B:139:0x00d4, B:141:0x00dc, B:144:0x00e9, B:149:0x00fe, B:146:0x00f1, B:147:0x00f5, B:148:0x00f8, B:150:0x00ff, B:152:0x0110, B:169:0x0174, B:171:0x017a, B:172:0x017d, B:174:0x0187, B:176:0x0196, B:178:0x019c, B:180:0x01a7, B:182:0x01ad, B:184:0x01db, B:153:0x0113, B:155:0x0124, B:156:0x0127, B:158:0x0138, B:159:0x013b, B:161:0x014a, B:162:0x014d, B:164:0x015c, B:165:0x015f, B:167:0x016f, B:179:0x01a2), top: B:190:0x009c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A01(final EnumC94264b6 enumC94264b6, final int i, final int i2, int i3) {
        Optional optionalA00;
        boolean z;
        AnonymousClass380 anonymousClass380;
        int i4;
        Optional optionalFromNullable;
        short s;
        short s2;
        C94274b7 c94274b7A02;
        String strA01;
        if (this instanceof C35T) {
            C35T c35t = (C35T) this;
            ImmutableList immutableList = c35t.A00;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    strA01 = ((C1G3) it.next()).A01(enumC94264b6, i, i2, i3);
                    if (strA01 != null) {
                    }
                }
            }
            return c35t.A01.A01(enumC94264b6, i, i2, i3);
        }
        if (!(this instanceof C1GR)) {
            C35U c35u = (C35U) this;
            C24750yX.A0G(enumC94264b6, 2);
            String str = c35u.A02;
            if (!C24750yX.areEqual(str, c35u.A03.get())) {
                return null;
            }
            try {
                C68593Bo c68593Bo = c35u.A01;
                Map map = c68593Bo.A02;
                Integer numValueOf = Integer.valueOf(i);
                if (map.containsKey(numValueOf)) {
                    C679737y c679737y = c68593Bo.A01;
                    Object obj = map.get(numValueOf);
                    C24750yX.A0F(obj);
                    int iA01 = AnonymousClass001.A01(obj);
                    ByteBuffer byteBuffer = null;
                    int iA012 = 0;
                    int iA08 = c679737y.A08(8);
                    if (iA08 != 0) {
                        iA012 = C18P.A01(c679737y, iA08, iA01);
                        byteBuffer = c679737y.A01;
                    }
                    ByteBuffer byteBuffer2 = null;
                    int i5 = 0;
                    int iA09 = C18N.A09(byteBuffer, iA012);
                    if (6 >= byteBuffer.getShort(iA09) || (s2 = byteBuffer.getShort(iA09 + 6)) == 0) {
                        z = false;
                    } else {
                        int i6 = s2 + iA012;
                        i5 = i6 + byteBuffer.getInt(i6);
                        byteBuffer2 = byteBuffer;
                        z = true;
                    }
                    if (!z) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    switch (enumC94264b6.ordinal()) {
                        case 0:
                            anonymousClass380 = new AnonymousClass380();
                            int iA092 = C18N.A09(byteBuffer2, i5);
                            if (4 < byteBuffer2.getShort(iA092)) {
                                i4 = iA092 + 4;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                    C18Q.A0U(anonymousClass380, byteBuffer2, s, i5);
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                    Object obj2 = optionalFromNullable.get();
                                    C24750yX.A0C(obj2);
                                    AnonymousClass380 anonymousClass3802 = (AnonymousClass380) obj2;
                                    optionalA00 = C35U.A00(anonymousClass3802, i2);
                                    if (i2 != 0 && !optionalA00.isPresent()) {
                                        optionalA00 = C35U.A00(anonymousClass3802, 0);
                                        break;
                                    }
                                } else {
                                    optionalA00 = Absent.INSTANCE;
                                    C24750yX.A0C(optionalA00);
                                    break;
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        case 1:
                            anonymousClass380 = new AnonymousClass380();
                            int iA093 = C18N.A09(byteBuffer2, i5);
                            if (6 < byteBuffer2.getShort(iA093)) {
                                i4 = iA093 + 6;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        case 2:
                            anonymousClass380 = new AnonymousClass380();
                            int iA094 = C18N.A09(byteBuffer2, i5);
                            if (8 < byteBuffer2.getShort(iA094)) {
                                i4 = iA094 + 8;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        case 3:
                            anonymousClass380 = new AnonymousClass380();
                            int iA095 = C18N.A09(byteBuffer2, i5);
                            if (10 < byteBuffer2.getShort(iA095)) {
                                i4 = iA095 + 10;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        case 4:
                            anonymousClass380 = new AnonymousClass380();
                            int iA096 = C18N.A09(byteBuffer2, i5);
                            if (12 < byteBuffer2.getShort(iA096)) {
                                i4 = iA096 + 12;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        case 5:
                            anonymousClass380 = new AnonymousClass380();
                            int iA097 = C18N.A09(byteBuffer2, i5);
                            if (14 < byteBuffer2.getShort(iA097)) {
                                i4 = iA097 + 14;
                                s = byteBuffer2.getShort(i4);
                                if (s == 0) {
                                }
                                optionalFromNullable = Optional.fromNullable(anonymousClass380);
                                if (!optionalFromNullable.isPresent()) {
                                }
                            }
                            anonymousClass380 = null;
                            optionalFromNullable = Optional.fromNullable(anonymousClass380);
                            if (!optionalFromNullable.isPresent()) {
                            }
                            break;
                        default:
                            throw AnonymousClass001.A0T("Unexpected PluralCategory");
                    }
                }
                if (!optionalA00.isPresent()) {
                    return null;
                }
                final C3IU c3iu = c35u.A00;
                Object obj3 = optionalA00.get();
                C24750yX.A0C(obj3);
                final AnonymousClass381 anonymousClass381 = (AnonymousClass381) obj3;
                C24750yX.A0G(anonymousClass381, 3);
                ((C28371Dz) C273418w.A0D(c3iu.A02)).execute(new Runnable() { // from class: X.3aC
                    public static final String __redex_internal_original_name = "QTExposureLogger$logPluralExposure$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C3IU c3iu2 = c3iu;
                        int i7 = i;
                        int i8 = i2;
                        C3IU.A00(c3iu2, anonymousClass381, Optional.m407of(enumC94264b6), i7, i8, c3iu2.A00.now());
                    }
                });
                Object obj4 = optionalA00.get();
                C24750yX.A0F(obj4);
                AnonymousClass381 anonymousClass3812 = (AnonymousClass381) obj4;
                int iA05 = anonymousClass3812.A05();
                if (iA05 != 0) {
                    return C18O.A0i(anonymousClass3812, iA05);
                }
                return null;
            } catch (Exception e) {
                C18960nH.A0L(C35U.A04, "Failed to get QT plural resource. resource_id : %d, gender : %s, category : %s userId : %s", e, Integer.valueOf(i), C1CW.A01(i2), enumC94264b6, str);
                return null;
            }
        }
        C1GR c1gr = (C1GR) this;
        if (c1gr.A07) {
            C1GR.A00(c1gr, i2);
            Map map2 = c1gr.A05;
            Integer numValueOf2 = Integer.valueOf(i);
            c94274b7A02 = (C94274b7) map2.get(numValueOf2);
            if (c94274b7A02 == null) {
                c94274b7A02 = c1gr.A01.A02(i, i2);
                if (c94274b7A02 == null) {
                    return null;
                }
                map2.put(numValueOf2, c94274b7A02);
            }
        } else {
            c94274b7A02 = c1gr.A01.A02(i, i2);
            if (c94274b7A02 == null) {
                return null;
            }
        }
        c1gr.A02.Bf8(i, i2, i3, c1gr.A03);
        Map map3 = c94274b7A02.A00;
        strA01 = (String) map3.get(Integer.valueOf(enumC94264b6.ordinal()));
        if (strA01 == null) {
            return (String) map3.get(5);
        }
        return strA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0027 A[PHI: r3
      0x0027: PHI (r3v3 java.lang.String[]) = (r3v2 java.lang.String[]), (r3v6 java.lang.String[]), (r3v7 java.lang.String[]) binds: [B:47:0x0035, B:40:0x001a, B:43:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] A02(int i, int i2) {
        String[] strArrA04;
        if (!(this instanceof C1GR)) {
            if (this instanceof C35U) {
                return null;
            }
            C35T c35t = (C35T) this;
            ImmutableList immutableList = c35t.A00;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    String[] strArrA02 = ((C1G3) it.next()).A02(i, i2);
                    if (strArrA02 != null) {
                        return strArrA02;
                    }
                }
            }
            return c35t.A01.A02(i, i2);
        }
        C1GR c1gr = (C1GR) this;
        if (c1gr.A07) {
            C1GR.A00(c1gr, i2);
            Map map = c1gr.A04;
            Integer numValueOf = Integer.valueOf(i);
            strArrA04 = (String[]) map.get(numValueOf);
            if (strArrA04 != null) {
                c1gr.A02.BfA(i, i2, c1gr.A03);
            } else {
                strArrA04 = c1gr.A01.A04(i, i2);
                if (strArrA04 != null) {
                    map.put(numValueOf, strArrA04);
                    c1gr.A02.BfA(i, i2, c1gr.A03);
                }
            }
        } else {
            strArrA04 = c1gr.A01.A04(i, i2);
            if (strArrA04 != null) {
            }
        }
        return strArrA04;
    }

    public String A03(final int i, final int i2) {
        Optional optionalA00;
        short s;
        if (this instanceof C35T) {
            C35T c35t = (C35T) this;
            ImmutableList immutableList = c35t.A00;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    String strA03 = ((C1G3) it.next()).A03(i, i2);
                    if (strA03 != null) {
                        return strA03;
                    }
                }
            }
            return c35t.A01.A03(i, i2);
        }
        C35U c35u = (C35U) this;
        String str = c35u.A02;
        if (!C24750yX.areEqual(str, c35u.A03.get())) {
            return null;
        }
        try {
            C68593Bo c68593Bo = c35u.A01;
            Map map = c68593Bo.A04;
            Integer numValueOf = Integer.valueOf(i);
            if (map.containsKey(numValueOf)) {
                C679737y c679737y = c68593Bo.A01;
                Object obj = map.get(numValueOf);
                C24750yX.A0F(obj);
                int iA01 = AnonymousClass001.A01(obj);
                ByteBuffer byteBuffer = null;
                int iA012 = 0;
                int iA08 = c679737y.A08(6);
                if (iA08 != 0) {
                    iA012 = C18P.A01(c679737y, iA08, iA01);
                    byteBuffer = c679737y.A01;
                }
                AnonymousClass380 anonymousClass380 = new AnonymousClass380();
                int iA09 = C18N.A09(byteBuffer, iA012);
                if (6 >= byteBuffer.getShort(iA09) || (s = byteBuffer.getShort(iA09 + 6)) == 0) {
                    anonymousClass380 = null;
                } else {
                    C18Q.A0U(anonymousClass380, byteBuffer, s, iA012);
                }
                C24750yX.A0F(anonymousClass380);
                optionalA00 = C35U.A00(anonymousClass380, i2);
                if (i2 != 0 && !optionalA00.isPresent()) {
                    optionalA00 = C35U.A00(anonymousClass380, 0);
                }
            } else {
                optionalA00 = Absent.INSTANCE;
                C24750yX.A0F(optionalA00);
            }
            if (!optionalA00.isPresent()) {
                return null;
            }
            final C3IU c3iu = c35u.A00;
            Object obj2 = optionalA00.get();
            C24750yX.A0C(obj2);
            final AnonymousClass381 anonymousClass381 = (AnonymousClass381) obj2;
            C24750yX.A0G(anonymousClass381, 2);
            ((C28371Dz) C273418w.A0D(c3iu.A02)).execute(new Runnable() { // from class: X.3Zo
                public static final String __redex_internal_original_name = "QTExposureLogger$logStringExposure$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C3IU c3iu2 = c3iu;
                    int i3 = i;
                    int i4 = i2;
                    Absent absent = Absent.INSTANCE;
                    C24750yX.A0C(absent);
                    C3IU.A00(c3iu2, anonymousClass381, absent, i3, i4, c3iu2.A00.now());
                }
            });
            Object obj3 = optionalA00.get();
            C24750yX.A0F(obj3);
            AnonymousClass381 anonymousClass3812 = (AnonymousClass381) obj3;
            int iA05 = anonymousClass3812.A05();
            if (iA05 != 0) {
                return C18O.A0i(anonymousClass3812, iA05);
            }
            return null;
        } catch (Exception e) {
            C18960nH.A0L(C35U.A04, "Failed to get QT string resource. resource_id : %d, gender : %s, userId : %s", e, Integer.valueOf(i), C1CW.A01(i2), str);
            return null;
        }
    }
}

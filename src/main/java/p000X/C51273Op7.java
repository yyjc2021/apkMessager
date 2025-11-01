package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.StringReader;
import java.util.ArrayList;

/* renamed from: X.Op7 */
/* loaded from: classes10.dex */
public final class C51273Op7 {
    public static final C51273Op7 A00 = new C51273Op7();
    public static final Object A01 = AnonymousClass001.A0S();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0111 A[Catch: all -> 0x019d, TryCatch #1 {all -> 0x019d, blocks: (B:142:0x0092, B:144:0x009f, B:145:0x00a2, B:147:0x00ae, B:149:0x00b6, B:153:0x00c1, B:156:0x00cf, B:166:0x00e9, B:190:0x0174, B:194:0x0184, B:193:0x017d, B:199:0x0192, B:189:0x016c, B:167:0x00ed, B:168:0x00f6, B:185:0x0157, B:169:0x00ff, B:170:0x0108, B:171:0x010e, B:172:0x0111, B:181:0x0147, B:183:0x014d, B:174:0x0117, B:176:0x0123, B:177:0x012c, B:179:0x0138, B:180:0x0141, B:186:0x015b, B:188:0x0163), top: B:207:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x014d A[Catch: all -> 0x019d, TryCatch #1 {all -> 0x019d, blocks: (B:142:0x0092, B:144:0x009f, B:145:0x00a2, B:147:0x00ae, B:149:0x00b6, B:153:0x00c1, B:156:0x00cf, B:166:0x00e9, B:190:0x0174, B:194:0x0184, B:193:0x017d, B:199:0x0192, B:189:0x016c, B:167:0x00ed, B:168:0x00f6, B:185:0x0157, B:169:0x00ff, B:170:0x0108, B:171:0x010e, B:172:0x0111, B:181:0x0147, B:183:0x014d, B:174:0x0117, B:176:0x0123, B:177:0x012c, B:179:0x0138, B:180:0x0141, B:186:0x015b, B:188:0x0163), top: B:207:0x0092 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A00(C51272Op6 c51272Op6) {
        Object objValueOf;
        String strA00;
        Number numberA0c;
        int iIntValue = c51272Op6.A0B().intValue();
        if (iIntValue != 0) {
            if (iIntValue == 2) {
                return c51272Op6.A0C();
            }
            if (iIntValue != 3) {
                if (iIntValue == 4) {
                    return Boolean.valueOf(c51272Op6.A0D());
                }
                if (iIntValue != 5) {
                    return null;
                }
                c51272Op6.A0B();
                Integer num = c51272Op6.A07;
                if (num != C0RG.A0j) {
                    throw C18O.A0W("Expected null but was ", QAR.A00(num));
                }
                c51272Op6.A03++;
                C51272Op6.A04(c51272Op6);
                return null;
            }
            c51272Op6.A0B();
            Integer num2 = c51272Op6.A07;
            if (num2 != C0RG.A0C && num2 != C0RG.A0N) {
                throw C18O.A0W("Expected a number but was ", QAR.A00(num2));
            }
            try {
                numberA0c = Double.valueOf(Double.parseDouble(c51272Op6.A08));
            } catch (NumberFormatException unused) {
                numberA0c = C18O.A0c(c51272Op6.A08);
            }
            if (numberA0c.intValue() == numberA0c.doubleValue()) {
                numberA0c = Integer.valueOf(numberA0c.intValue());
            }
            c51272Op6.A03++;
            C51272Op6.A04(c51272Op6);
            return numberA0c;
        }
        C51272Op6.A05(c51272Op6, C0RG.A00);
        try {
            String strA0C = c51272Op6.A0C();
            int i = c51272Op6.A03;
            ArrayList arrayList = new ArrayList();
            if (strA0C == null) {
                C24750yX.A0F(strA0C);
            }
            C24750yX.A0G(strA0C, 0);
            boolean z = false;
            if (!strA0C.startsWith("#") && !strA0C.equals(StrictModeDI.empty) && !AbstractC18130li.A0V(strA0C, ".", false)) {
                z = true;
            }
            Object objValueOf2 = z ? Integer.valueOf(Integer.parseInt(strA0C, 36)) : strA0C;
            if (!z) {
                String str = (String) objValueOf2;
                switch (str.hashCode()) {
                    case -951380791:
                        if (!str.equals("bk.action.i64.Const")) {
                            objValueOf = A01;
                            break;
                        } else {
                            objValueOf = Long.valueOf(c51272Op6.A0A());
                            break;
                        }
                    case 176015302:
                        strA00 = AbstractC56223RyW.A00(106);
                        if (!str.equals(strA00)) {
                            objValueOf = AbstractC36807Hdb.A00(c51272Op6.A08());
                            if (objValueOf == null) {
                                C24750yX.A0F(objValueOf);
                                break;
                            }
                        }
                        break;
                    case 297297810:
                        if (str.equals(AbstractC56223RyW.A00(103))) {
                            objValueOf = Boolean.valueOf(c51272Op6.A0D());
                            break;
                        }
                        break;
                    case 635115434:
                        if (str.equals(AbstractC56223RyW.A00(MinidumpReader.MODULE_FULL_SIZE))) {
                            objValueOf = Integer.valueOf(c51272Op6.A09());
                            break;
                        }
                        break;
                    case 1762511527:
                        strA00 = "bk.action.f32.Const";
                        if (!str.equals(strA00)) {
                        }
                        break;
                }
            } else {
                int iIntValue2 = ((Integer) objValueOf2).intValue();
                if (iIntValue2 == 17809) {
                    objValueOf = Boolean.valueOf(c51272Op6.A0D());
                } else if (iIntValue2 == 18327 || iIntValue2 == 18338) {
                    objValueOf = AbstractC36807Hdb.A00(c51272Op6.A08());
                    C24750yX.A0F(objValueOf);
                } else {
                    objValueOf = iIntValue2 != 19222 ? iIntValue2 != 19237 ? A01 : Long.valueOf(c51272Op6.A0A()) : Integer.valueOf(c51272Op6.A09());
                }
            }
            if (C24750yX.areEqual(objValueOf, A01)) {
                while (true) {
                    c51272Op6.A0B();
                    if (c51272Op6.A07 != C0RG.A01) {
                        arrayList.add(A00(c51272Op6));
                    } else {
                        objValueOf = new S1S(strA0C, arrayList, i);
                    }
                }
            }
            return objValueOf;
        } finally {
            C51272Op6.A05(c51272Op6, C0RG.A01);
        }
    }

    public static final Object A01(String str) {
        C24750yX.A0G(str, 0);
        try {
            return A00.A00(new C51272Op6(new StringReader(str)));
        } catch (Exception e) {
            throw new C55171Rbk(e);
        }
    }
}

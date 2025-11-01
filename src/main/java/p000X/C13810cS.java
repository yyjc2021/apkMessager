package p000X;

import android.os.Handler;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0cS */
/* loaded from: classes.dex */
public final class C13810cS {
    public static void A01(C13320be c13320be, C20830qb c20830qb, byte[] bArr, int i) {
        short s = 0;
        Arrays.fill(bArr, i, bArr.length, (byte) 0);
        List<C13280ba> list = c13320be.A0A;
        if (list != null) {
            long jA01 = c13320be.A01();
            for (C13280ba c13280ba : list) {
                long j = ((C13160bO) c13320be).A02;
                long j2 = c13280ba.A02;
                if (j2 - j < jA01) {
                    int i2 = i + 2 + (s * 133);
                    A00((int) r0, i2, bArr);
                    A00(c13280ba.A01 - j2, i2 + 4, bArr);
                    bArr[i2 + 8] = AbstractC13120bK.A00(c13280ba.A06 ? C0RG.A0C : C0RG.A01);
                    String str = c13280ba.A04;
                    if (str == null) {
                        str = "";
                    }
                    C20700qN.A06(bArr, c20830qb.A02(str), i2 + 9);
                    StackTraceElement[] stackTraceElementArr = c13280ba.A07;
                    if (stackTraceElementArr != null) {
                        int length = stackTraceElementArr.length;
                        byte b = length < 24 ? (byte) length : (byte) 24;
                        bArr[i2 + 11] = b;
                        for (byte b2 = 0; b2 < b; b2 = (byte) (b2 + 1)) {
                            C20700qN.A06(bArr, c20830qb.A02(c13280ba.A07[b2].toString()), i2 + 12 + (b2 * 2));
                        }
                    }
                    AbstractC13570c4 abstractC13570c4 = c13280ba.A03;
                    if (abstractC13570c4 != null) {
                        int i3 = i2 + 12 + 48;
                        try {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            abstractC13570c4.A00(jSONObjectA15);
                            String[] strArr = InterfaceC13180bQ.A01;
                            int i4 = 0;
                            int i5 = 0;
                            do {
                                String str2 = strArr[i4];
                                if (!jSONObjectA15.optString(str2).equals("")) {
                                    C20700qN.A06(bArr, c20830qb.A02(jSONObjectA15.getString(str2)), i3 + i5);
                                }
                                i5 += 2;
                                i4++;
                            } while (i4 < 4);
                            String[] strArr2 = InterfaceC13180bQ.A00;
                            int i6 = 0;
                            do {
                                String str3 = strArr2[i6];
                                if (jSONObjectA15.optLong(str3) != 0) {
                                    C20700qN.A04(jSONObjectA15.getLong(str3), bArr, i3 + i5);
                                }
                                i5 += 8;
                                i6++;
                            } while (i6 < 4);
                            JSONArray jSONArrayOptJSONArray = jSONObjectA15.optJSONArray("render_thread_native_stack_trace");
                            if (jSONArrayOptJSONArray != null) {
                                byte length2 = jSONArrayOptJSONArray.length() < 16 ? (byte) jSONArrayOptJSONArray.length() : (byte) 16;
                                bArr[i3 + 40] = length2;
                                for (byte b3 = 0; b3 < length2; b3 = (byte) (b3 + 1)) {
                                    C20700qN.A06(bArr, c20830qb.A02(jSONArrayOptJSONArray.get(b3).toString()), i3 + 41 + (b3 * 2));
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    s = (short) (s + 1);
                    if (s >= 5) {
                        break;
                    }
                }
            }
            C20700qN.A06(bArr, s, i);
        }
    }

    public Integer A03(C13320be c13320be, C20830qb c20830qb, byte[] bArr, long j) {
        Handler handler;
        A00(((C13160bO) c13320be).A02 - j, 0, bArr);
        if (((C13160bO) c13320be).A0A) {
            C20700qN.A06(bArr, c20830qb.A02(c13320be.A07 == C0RG.A01 ? "nativePollOnce:bg" : "nativePollOnce"), 4);
            Arrays.fill(bArr, 6, 16, (byte) 0);
        } else {
            Class cls = ((C13160bO) c13320be).A09;
            String name = cls != null ? cls.getName() : null;
            Class cls2 = ((C13160bO) c13320be).A07;
            String name2 = cls2 != null ? cls2.getName() : null;
            Class cls3 = ((C13160bO) c13320be).A08;
            String name3 = cls3 != null ? cls3.getName() : null;
            short[] sArr = c13320be.A0E;
            String[] strArr = {name, name2, name3};
            synchronized (c20830qb) {
                boolean z = false;
                for (int i = 0; i < sArr.length; i++) {
                    String str = strArr[i];
                    sArr[i] = 0;
                    if (str != null) {
                        Properties properties = c20830qb.A02;
                        String property = properties.getProperty(str);
                        if (property == null) {
                            short s = (short) (c20830qb.A03 + 1);
                            c20830qb.A03 = s;
                            sArr[i] = s;
                            properties.setProperty(str, Short.toString(s));
                            z = true;
                        } else {
                            sArr[i] = Short.parseShort(property);
                        }
                    }
                }
                if (z && (handler = c20830qb.A00) != null) {
                    handler.post(new RunnableC20820qa(c20830qb));
                }
            }
            C20700qN.A06(bArr, sArr[0], 4);
            C20700qN.A06(bArr, sArr[1], 6);
            C20700qN.A03(((C13160bO) c13320be).A00, bArr, 8);
            C20700qN.A06(bArr, sArr[2], 12);
            long j2 = ((C13160bO) c13320be).A06;
            long j3 = j2 > 0 ? ((C13160bO) c13320be).A02 - j2 : -1L;
            if (j3 > 0) {
                C20700qN.A06(bArr, (short) j3, 14);
            } else {
                bArr[14] = 0;
                bArr[15] = 0;
            }
        }
        C20700qN.A04(((C13160bO) c13320be).A03, bArr, 16);
        bArr[24] = AbstractC13120bK.A00(c13320be.A07);
        return AnonymousClass001.A1N((((C13160bO) c13320be).A05 > (-1L) ? 1 : (((C13160bO) c13320be).A05 == (-1L) ? 0 : -1))) ? A02(c13320be, c20830qb, bArr, 25) ? C0RG.A0j : C0RG.A01 : C0RG.A0C;
    }

    public static void A00(long j, int i, byte[] bArr) {
        if (j > 2147483647L) {
            j = 2147483647L;
        }
        C20700qN.A03((int) j, bArr, i);
    }

    public static boolean A02(C13320be c13320be, C20830qb c20830qb, byte[] bArr, int i) {
        A00(c13320be.A01(), i, bArr);
        A00(c13320be.A00(), i + 4, bArr);
        bArr[i + 8] = AbstractC13120bK.A00(c13320be.A06);
        List list = c13320be.A0A;
        if (list == null || list.isEmpty()) {
            return false;
        }
        A01(c13320be, c20830qb, bArr, i + 9);
        return true;
    }
}

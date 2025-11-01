package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1B4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1B4 implements InterfaceC09560Li {
    public static final Map A0A = new HashMap();
    public static volatile boolean A0B;
    public File A02;
    public final AnonymousClass033 A03 = new AnonymousClass033();
    public final AnonymousClass033 A04 = new AnonymousClass033();
    public final AnonymousClass033 A05 = new AnonymousClass033();
    public final AnonymousClass033 A06 = new AnonymousClass033();
    public final Set A08 = new HashSet();
    public final Map A09 = new HashMap();
    public final Map A07 = new HashMap();
    public boolean A01 = false;
    public boolean A00 = false;

    public C1B4(File file) {
        this.A02 = file;
    }

    public static long A00(long j) {
        return AbstractC32601aJ.A01((int) ((j >>> 48) & 63), 0, (int) (j & QplEventsProvider.ACTION_ID_MASK), (int) ((j >>> 54) & 63), false, false);
    }

    public static C1B4 A01(File file) {
        Map map = A0A;
        if (!map.containsKey(file)) {
            synchronized (map) {
                if (!map.containsKey(file)) {
                    map.put(file, new C1B4(file));
                }
            }
        }
        C1B4 c1b4 = (C1B4) map.get(file);
        if (c1b4 != null) {
            return c1b4;
        }
        AnonymousClass066.A00(c1b4);
        throw C0RU.createAndThrow();
    }

    private void A02(long j) {
        this.A09.get(Integer.valueOf((int) ((j >>> 54) & 63)));
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f0 A[Catch: all -> 0x02be, NullPointerException | NumberFormatException | JSONException -> 0x02e5, TryCatch #6 {NullPointerException | NumberFormatException | JSONException -> 0x02e5, all -> 0x02be, blocks: (B:13:0x0061, B:15:0x0072, B:17:0x0078, B:20:0x0086, B:22:0x008e, B:23:0x009e, B:25:0x00a4, B:27:0x00ae, B:29:0x00bc, B:31:0x00cb, B:32:0x00d7, B:34:0x00dd, B:38:0x00eb, B:39:0x00f7, B:41:0x0109, B:43:0x010f, B:45:0x011d, B:49:0x0135, B:53:0x0141, B:54:0x0145, B:56:0x014b, B:58:0x015f, B:60:0x016b, B:62:0x0171, B:76:0x01ea, B:78:0x01f0, B:79:0x01f9, B:81:0x01ff, B:82:0x0216, B:84:0x021c, B:88:0x0229, B:94:0x023b, B:96:0x0246, B:97:0x0258, B:107:0x0296, B:108:0x02a8, B:104:0x0264, B:105:0x0272, B:106:0x0281, B:90:0x022d, B:92:0x0233, B:109:0x02ab, B:111:0x02b5, B:64:0x0198, B:66:0x019e, B:67:0x01a2, B:69:0x01a8, B:71:0x01b8, B:73:0x01c4, B:75:0x01ca, B:110:0x02af, B:48:0x012b, B:63:0x0192), top: B:164:0x0061 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A03() {
        String strTrim;
        List<C78023jr> listEmptyList;
        long jA00;
        Object objValueOf;
        AnonymousClass033 anonymousClass033;
        C3LT c3lt;
        AnonymousClass033 anonymousClass0332 = this.A03;
        anonymousClass0332.A08();
        AnonymousClass033 anonymousClass0333 = this.A04;
        anonymousClass0333.A08();
        AnonymousClass033 anonymousClass0334 = this.A05;
        anonymousClass0334.A08();
        AnonymousClass033 anonymousClass0335 = this.A06;
        anonymousClass0335.A08();
        Set set = this.A08;
        set.clear();
        File file = this.A02;
        if (file.exists()) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
                try {
                    char[] cArr = new char[1024];
                    while (true) {
                        int i = bufferedReader.read(cArr);
                        if (i == -1) {
                            break;
                        } else {
                            sbA0k.append(cArr, 0, i);
                        }
                    }
                    bufferedReader.close();
                    boolean z = true;
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(sbA0k.toString());
                        JSONArray jSONArrayNames = jSONObjectA18.names();
                        AnonymousClass066.A00(jSONArrayNames);
                        if (jSONArrayNames.length() != 0 && (jSONArrayNames.length() != 1 || !"_qe_overrides_".equals(jSONArrayNames.getString(0)))) {
                            Map map = this.A07;
                            if (!map.isEmpty()) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    if (entryA13.getValue() != null && (c3lt = (C3LT) ((InterfaceC12750aj) entryA13.getValue()).get()) != null) {
                                        mapA0w.put(entryA13.getKey(), c3lt);
                                        Object key = entryA13.getKey();
                                        if (c3lt.A01 == null) {
                                            c3lt.A01 = AnonymousClass001.A0w();
                                            for (C78023jr c78023jr : c3lt.A03) {
                                                int i2 = c78023jr.A03;
                                                if (i2 > 0 && i2 < 1048576) {
                                                    C18N.A1N(Integer.valueOf(i2), c3lt.A01, c78023jr.A02);
                                                }
                                            }
                                        }
                                        mapA0w2.put(key, c3lt.A01);
                                        mapA0w3.put(entryA13.getKey(), c3lt.A02());
                                    }
                                }
                                for (int i3 = 0; i3 < jSONArrayNames.length(); i3++) {
                                    String[] strArrSplit = jSONArrayNames.getString(i3).split(":", -1);
                                    if (strArrSplit.length > 1) {
                                        int i4 = strArrSplit[0].trim().isEmpty() ? 0 : Integer.parseInt(strArrSplit[0].trim());
                                        strTrim = strArrSplit[1].trim();
                                        if (i4 > 0 && i4 < 1048576) {
                                            Iterator itA10 = AnonymousClass001.A10(mapA0w2);
                                            while (true) {
                                                if (!itA10.hasNext()) {
                                                    break;
                                                }
                                                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                                                Map map2 = (Map) entryA132.getValue();
                                                Integer numValueOf = Integer.valueOf(i4);
                                                if (map2.containsKey(numValueOf)) {
                                                    Integer num = (Integer) entryA132.getKey();
                                                    if (num.intValue() == 0 || !mapA0w.containsKey(num)) {
                                                        break;
                                                    }
                                                    Map map3 = (Map) mapA0w2.get(num);
                                                    AnonymousClass066.A00(map3);
                                                    Integer num2 = (Integer) map3.get(numValueOf);
                                                    AnonymousClass066.A00(num2);
                                                    listEmptyList = ((C3LT) mapA0w.get(num)).A01(num2.intValue());
                                                }
                                            }
                                        }
                                        if (listEmptyList.isEmpty()) {
                                            JSONArray jSONArray = jSONObjectA18.getJSONArray(jSONArrayNames.getString(i3));
                                            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                                                String[] strArrSplit2 = jSONArray.getString(i5).split(": ", 3);
                                                int i6 = Integer.parseInt(strArrSplit2[0]);
                                                String str = strArrSplit2[1];
                                                for (C78023jr c78023jr2 : listEmptyList) {
                                                    if ((i6 != -1 && i6 < 16384 && c78023jr2.A04 == i6) || (C3KI.A01(str) && c78023jr2.A01.equals(str))) {
                                                        String str2 = strArrSplit2[2];
                                                        if (str2.equals("__NULL_VALUE__")) {
                                                            set.add(Long.valueOf(A00(c78023jr2.A00())));
                                                        } else {
                                                            int i7 = c78023jr2.A06;
                                                            if (i7 == 1) {
                                                                jA00 = A00(c78023jr2.A00());
                                                                objValueOf = Boolean.valueOf(str2.equals("true"));
                                                                anonymousClass033 = anonymousClass0332;
                                                            } else if (i7 == 2) {
                                                                jA00 = A00(c78023jr2.A00());
                                                                objValueOf = C18O.A0c(str2);
                                                                anonymousClass033 = anonymousClass0334;
                                                            } else if (i7 == 3) {
                                                                anonymousClass0335.A0D(A00(c78023jr2.A00()), str2);
                                                            } else if (i7 == 4) {
                                                                jA00 = A00(c78023jr2.A00());
                                                                objValueOf = Double.valueOf(Double.parseDouble(str2));
                                                                anonymousClass033 = anonymousClass0333;
                                                            }
                                                            anonymousClass033.A0D(jA00, objValueOf);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        strTrim = strArrSplit[0].trim();
                                    }
                                    if (C3KI.A00(strTrim)) {
                                        Iterator itA102 = AnonymousClass001.A10(mapA0w3);
                                        while (true) {
                                            if (!itA102.hasNext()) {
                                                break;
                                            }
                                            Map.Entry entryA133 = AnonymousClass001.A13(itA102);
                                            if (((Map) entryA133.getValue()).containsKey(strTrim)) {
                                                Integer num3 = (Integer) entryA133.getKey();
                                                if (num3.intValue() == 0 || !mapA0w.containsKey(num3)) {
                                                    break;
                                                }
                                                Map map4 = (Map) mapA0w3.get(num3);
                                                AnonymousClass066.A00(map4);
                                                Integer num4 = (Integer) map4.get(strTrim);
                                                AnonymousClass066.A00(num4);
                                                listEmptyList = ((C3LT) mapA0w.get(num3)).A01(num4.intValue());
                                            }
                                        }
                                        listEmptyList = Collections.emptyList();
                                    } else {
                                        listEmptyList = Collections.emptyList();
                                    }
                                    if (listEmptyList.isEmpty()) {
                                    }
                                }
                            }
                        }
                    } catch (NullPointerException | NumberFormatException | JSONException unused) {
                        if (!this.A01) {
                        }
                    } catch (Throwable th) {
                        if (this.A01) {
                            throw th;
                        }
                        if (anonymousClass0332.A01() <= 0 && anonymousClass0334.A01() <= 0 && anonymousClass0333.A01() <= 0 && anonymousClass0335.A01() <= 0 && set.isEmpty()) {
                            z = false;
                        }
                        this.A01 = z;
                        throw th;
                    }
                    if (!this.A01) {
                        if (anonymousClass0332.A01() <= 0 && anonymousClass0334.A01() <= 0 && anonymousClass0333.A01() <= 0 && anonymousClass0335.A01() <= 0 && set.isEmpty()) {
                            z = false;
                        }
                        this.A01 = z;
                    }
                    this.A00 = true;
                    if (!A0B) {
                        A0B = true;
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                        throw th2;
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
                anonymousClass0332.A08();
                anonymousClass0333.A08();
                anonymousClass0334.A08();
                anonymousClass0335.A08();
                set.clear();
            }
        } else {
            this.A00 = false;
        }
    }

    @NeverInline
    public synchronized void A04(InterfaceC12750aj interfaceC12750aj, long[][] jArr, int i) {
        Map map = this.A09;
        Integer numValueOf = Integer.valueOf(i);
        map.put(numValueOf, jArr);
        this.A07.put(numValueOf, interfaceC12750aj);
        A03();
    }

    @Override // p000X.InterfaceC09560Li
    public boolean boolOverrideForParam(long j, boolean z) {
        if (!this.A01) {
            return z;
        }
        synchronized (this) {
            A02(j);
            Boolean bool = (Boolean) this.A03.A06(A00(j));
            if (bool != null) {
                z = bool.booleanValue();
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC09560Li
    public double doubleOverrideForParam(long j, double d) {
        if (!this.A01) {
            return d;
        }
        synchronized (this) {
            A02(j);
            Double d2 = (Double) this.A04.A06(A00(j));
            if (d2 != null) {
                d = d2.doubleValue();
            }
        }
        return d;
    }

    @Override // p000X.InterfaceC09560Li
    public String experimentOverrideForUniverse(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public String groupOverrideForUniverse(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasBoolOverrideForParam(long j) {
        boolean z;
        if (!this.A01) {
            return false;
        }
        synchronized (this) {
            A02(j);
            long jA00 = A00(j);
            z = this.A03.A06(jA00) != null || this.A08.contains(Long.valueOf(jA00));
        }
        return z;
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasDoubleOverrideForParam(long j) {
        boolean z;
        if (!this.A01) {
            return false;
        }
        synchronized (this) {
            A02(j);
            long jA00 = A00(j);
            z = this.A04.A06(jA00) != null || this.A08.contains(Long.valueOf(jA00));
        }
        return z;
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasIntOverrideForParam(long j) {
        boolean z;
        if (!this.A01) {
            return false;
        }
        synchronized (this) {
            A02(j);
            long jA00 = A00(j);
            z = this.A05.A06(jA00) != null || this.A08.contains(Long.valueOf(jA00));
        }
        return z;
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasOverrideForUniverse(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasOverridesFile() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09560Li
    public boolean hasStringOverrideForParam(long j) {
        boolean z;
        if (!this.A01) {
            return false;
        }
        synchronized (this) {
            A02(j);
            long jA00 = A00(j);
            z = this.A06.A06(jA00) != null || this.A08.contains(Long.valueOf(jA00));
        }
        return z;
    }

    @Override // p000X.InterfaceC09560Li
    public long intOverrideForParam(long j, long j2) {
        if (!this.A01) {
            return j2;
        }
        synchronized (this) {
            A02(j);
            Long l = (Long) this.A05.A06(A00(j));
            if (l != null) {
                j2 = l.longValue();
            }
        }
        return j2;
    }

    @Override // p000X.InterfaceC09560Li
    public void removeAllOverrides() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void removeOverrideForParam(long j) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void removeOverridesForQEUniverse(String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public String stringOverrideForParam(long j, String str) {
        if (!this.A01) {
            return str;
        }
        synchronized (this) {
            A02(j);
            String str2 = (String) this.A06.A06(A00(j));
            if (str2 != null) {
                str = str2;
            }
        }
        return str;
    }

    @Override // p000X.InterfaceC09560Li
    public void updateOverrideForParam(long j, double d) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void updateOverrideForQE(String str, String str2, String str3) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void updateOverrideForParam(long j, long j2) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void updateOverrideForParam(long j, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC09560Li
    public void updateOverrideForParam(long j, boolean z) {
        throw AnonymousClass001.A0p();
    }
}

package p000X;

import com.facebook.errorreporting.field.ReportFieldBase;
import com.facebook.errorreporting.lacrima.common.mappedfile.mlocked.MLockedFile;
import java.io.File;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21670s2 {
    public static final Map A01 = AnonymousClass001.A0w();
    public static final List A00 = AnonymousClass001.A0t();

    public static synchronized AbstractC20710qO A00(File file) {
        AbstractC20710qO c20810qZ;
        C20670qJ c20670qJ;
        Map map = A01;
        if (map.get(file.getName()) != null) {
            return (AbstractC20710qO) map.get(file.getName());
        }
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        File fileA0F = AnonymousClass001.A0F(file, "mapped_map.txt");
        try {
            c20670qJ = new MLockedFile(fileA0F, 4096);
            c20670qJ.mlockBuffer();
        } catch (IOException e) {
            AbstractC23000uN.A02("lacrima", "Failed to initialize mlocked file, using fallback", e).C3q("InitMLockedFile", e, null);
            fileA0F.delete();
            try {
                c20670qJ = new C20670qJ(fileA0F, 4096);
            } catch (IOException e2) {
                AbstractC23000uN.A02("lacrima", "Failed to initialize mapped file", e2).C3q("InitSimpleMappedFile", e2, null);
                c20810qZ = new C20810qZ();
                C18960nH.A0O("lacrima", "Cannot create mapped file: %s", fileA0F.getName());
                AbstractC23000uN.A00().C3q("CreateGlobalProperties ", null, null);
            }
        }
        final C01M c01m = new C01M(c20670qJ);
        c20810qZ = new AbstractC20710qO(c01m) { // from class: X.01O
            public final C01M A00;
            public final Map A02 = new ConcurrentHashMap();
            public final Map A01 = new ConcurrentHashMap();

            @Override // p000X.AbstractC20710qO
            public HashMap A00() {
                HashMap map2;
                HashMap map3 = new HashMap();
                map3.putAll(this.A02);
                C01M c01m2 = this.A00;
                synchronized (c01m2.A02) {
                    Properties properties = new Properties();
                    try {
                        MappedByteBuffer mappedByteBuffer = c01m2.A01.A00;
                        mappedByteBuffer.position(0);
                        C060904p c060904p = new C060904p();
                        c060904p.A00 = mappedByteBuffer;
                        properties.load(c060904p);
                    } catch (IOException e3) {
                        AbstractC23000uN.A00().C3q("MappedMapParseAll", e3, null);
                        C18960nH.A0R("lacrima", e3, "Cannot parse mmapped values");
                    }
                    HashMap map4 = new HashMap();
                    for (C01Y c01y : C01Y.values()) {
                        map4.put(c01y.mShortKey, c01y.name());
                    }
                    map2 = new HashMap();
                    for (Map.Entry entry : properties.entrySet()) {
                        String strA0Z = AbstractC10760Rg.A0Z("", (String) map4.get(entry.getKey()));
                        StringBuilder sb = new StringBuilder();
                        sb.append("");
                        sb.append(entry.getValue());
                        map2.put(strA0Z, sb.toString());
                    }
                }
                map3.putAll(map2);
                return map3;
            }

            @Override // p000X.AbstractC20710qO
            public void A01(ReportFieldBase reportFieldBase, EnumC20320pd enumC20320pd) {
                String strA0k = AbstractC10760Rg.A0k(enumC20320pd.prefix, "cadm_", reportFieldBase.name);
                C01M c01m2 = this.A00;
                if (!c01m2.A01(strA0k)) {
                    this.A02.remove(strA0k);
                    this.A01.remove(strA0k);
                    return;
                }
                C01Y c01yValueOf = C01Y.valueOf(strA0k);
                synchronized (c01m2.A02) {
                    Integer num = (Integer) c01m2.A04.get(c01yValueOf.mShortKey);
                    if (num != null) {
                        MappedByteBuffer mappedByteBuffer = c01m2.A01.A00;
                        mappedByteBuffer.position(num.intValue());
                        mappedByteBuffer.put("#\n".getBytes(C01M.A06));
                    }
                }
            }

            @Override // p000X.AbstractC20710qO
            public void A02(ReportFieldBase reportFieldBase, EnumC20320pd enumC20320pd, String str) {
                String str2;
                String str3;
                Object[] objArr;
                String strA0k = AbstractC10760Rg.A0k(enumC20320pd.prefix, "cadm_", reportFieldBase.name);
                C01M c01m2 = this.A00;
                if (!c01m2.A01(strA0k)) {
                    this.A02.put(strA0k, str);
                    return;
                }
                C01Y c01yValueOf = C01Y.valueOf(strA0k);
                synchronized (c01m2.A02) {
                    try {
                        MappedByteBuffer mappedByteBuffer = c01m2.A01.A00;
                        int i = c01yValueOf.mMaxLength;
                        Map map2 = c01m2.A04;
                        if (map2.get(c01yValueOf.mShortKey) != null) {
                            Integer num = (Integer) map2.get(c01yValueOf.mShortKey);
                            if (num != null) {
                                int iIntValue = num.intValue();
                                num = (Integer) c01m2.A03.get(c01yValueOf.mShortKey);
                                if (num != null) {
                                    int iIntValue2 = num.intValue();
                                    if (str.length() > iIntValue2) {
                                        str = str.substring(0, iIntValue2);
                                    }
                                    if (c01yValueOf.mShortKey.length() + str.length() + 4 > 4096 - iIntValue) {
                                        str2 = "lacrima";
                                        str3 = "Cannot save mmapped value: %s";
                                        objArr = new Object[]{c01yValueOf};
                                        C18960nH.A0O(str2, str3, objArr);
                                    } else {
                                        C01M.A00(c01yValueOf, str, mappedByteBuffer, iIntValue);
                                    }
                                }
                            }
                            C0OO.A00(num);
                            throw C0RU.createAndThrow();
                        }
                        String str4 = c01yValueOf.mShortKey;
                        int length = str4.length();
                        int length2 = str.length();
                        int i2 = length + length2 + 4;
                        int i3 = c01m2.A00;
                        if (i2 > 4096 - i3) {
                            str2 = "lacrima";
                            str3 = "Cannot save mmapped value: %s";
                            objArr = new Object[]{c01yValueOf};
                            C18960nH.A0O(str2, str3, objArr);
                        } else {
                            map2.put(str4, Integer.valueOf(i3));
                            c01m2.A03.put(c01yValueOf.mShortKey, Integer.valueOf(i));
                            if (length2 > i) {
                                str = str.substring(0, i);
                            }
                            C01M.A00(c01yValueOf, str, mappedByteBuffer, c01m2.A00);
                            c01m2.A00 = mappedByteBuffer.position();
                            mappedByteBuffer.put("#".getBytes(C01M.A06));
                        }
                    } catch (BufferOverflowException e3) {
                        AbstractC23000uN.A00().C3q("MappedMapPut", e3, null);
                        C18960nH.A0L("lacrima", "Cannot save mmapped value: %s", e3, c01yValueOf);
                    }
                }
            }

            {
                this.A00 = c01m;
            }
        };
        map.put(file.getName(), c20810qZ);
        return c20810qZ;
    }
}

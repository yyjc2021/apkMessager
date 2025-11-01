package p000X;

import android.content.res.AssetManager;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.1Zl */
/* loaded from: classes2.dex */
public final class C32341Zl {
    public Map A05;
    public Map A06;
    public Map A07;
    public Map A08;
    public C32361Zo A03 = new C32361Zo();
    public int[] A0D = null;
    public boolean A0A = false;
    public boolean A0C = false;
    public C32381Zq A02 = new C32381Zq();
    public Map A09 = new HashMap();
    public int A00 = 0;
    public C32361Zo A04 = null;
    public C78023jr A01 = null;
    public boolean A0B = false;

    public static C78023jr A00(C32341Zl c32341Zl, int i) {
        return (C78023jr) c32341Zl.A03.A02.get(i);
    }

    public static String A01(AssetManager assetManager, int i) {
        String strA01;
        InputStream inputStreamOpen;
        try {
            C0zv c0zv = AbstractC25100zr.A00;
            c0zv.markerStart(13636983, i);
            c0zv.markerAnnotate(13636983, i, "unitType", i);
            String strA012 = !"".isEmpty() ? C1ZM.A01() : "";
            try {
                inputStreamOpen = assetManager.open(C1ZM.A02(i), 3);
            } catch (IOException e) {
                C18960nH.A0H("ParamsMapParser", "could not find V4 param map file ", e);
                c0zv.markerAnnotate(13636983, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                InputStream inputStreamOpen2 = assetManager.open(AbstractC10760Rg.A0k("params_map", 4 == i ? "_kMobileConfigAdminId" : "", ".txt"), 3);
                try {
                    strA01 = C3KH.A01(C1ZM.A03(inputStreamOpen2));
                    if (strA012 != null && !strA012.isEmpty()) {
                        strA01 = A02(strA01, C3KH.A01(strA012));
                    }
                    if (inputStreamOpen2 != null) {
                        inputStreamOpen2.close();
                    }
                } finally {
                }
            }
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpen);
                try {
                    C32381Zq c32381ZqA00 = C1ZM.A00(readableByteChannelNewChannel);
                    c0zv.markerAnnotate(13636983, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 4);
                    strA01 = c32381ZqA00.A05 > 0 ? (strA012 == null || strA012.isEmpty()) ? c32381ZqA00.A07 : A02(c32381ZqA00.A07, C3KH.A01(strA012)) : "";
                    if (readableByteChannelNewChannel != null) {
                        readableByteChannelNewChannel.close();
                    }
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    c0zv.markerEnd(13636983, i, (short) 2);
                    return strA01;
                } finally {
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            AbstractC25100zr.A00.markerEnd(13636983, i, (short) 2);
            throw th3;
        }
    }

    public static String A02(String str, String str2) {
        String strSubstring;
        int length;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf != -1) {
            strSubstring = str.substring(iIndexOf + 1);
            str = str.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        if (!strSubstring.isEmpty() && (length = (str2 = new BigInteger(strSubstring, 16).xor(new BigInteger(str2, 16)).toString(16)).length()) < 32) {
            int i = 32 - length;
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < i; i2++) {
                stringBuffer.append(ConstantsKt.CAMERA_ID_FRONT);
            }
            stringBuffer.append(str2);
            str2 = stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(str);
        stringBuffer2.append(":");
        stringBuffer2.append(str2);
        return stringBuffer2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C32341Zl c32341Zl) {
        String str;
        String strA0c;
        if (c32341Zl.A04 != null) {
            C32361Zo c32361Zo = c32341Zl.A03;
            c32361Zo.getClass();
            if (!c32361Zo.A00.isEmpty() && c32341Zl.A07 != null && c32341Zl.A06 != null) {
                C32361Zo c32361Zo2 = c32341Zl.A03;
                c32361Zo2.A00 = A02(c32361Zo2.A00, c32341Zl.A04.A00);
                c32341Zl.A04.A03.putAll(c32341Zl.A03.A03);
                C32361Zo c32361Zo3 = c32341Zl.A03;
                C32361Zo c32361Zo4 = c32341Zl.A04;
                c32361Zo3.A03 = c32361Zo4.A03;
                c32361Zo4.A02 = AnonymousClass001.A0u(c32341Zl.A02.A05);
                int i = 0;
                int i2 = 0;
                while (i < c32341Zl.A02.A01) {
                    if (c32341Zl.A07.containsKey(Integer.valueOf(i))) {
                        List list = (List) c32341Zl.A07.get(Integer.valueOf(i));
                        int i3 = 0;
                        while (true) {
                            if ((i2 >= c32341Zl.A03.A02.size() || A00(c32341Zl, i2).A02 != i) && i3 >= list.size()) {
                                break;
                            }
                            int i4 = (i2 >= c32341Zl.A03.A02.size() || A00(c32341Zl, i2).A02 != i) ? Integer.MAX_VALUE : A00(c32341Zl, i2).A04;
                            if (i3 >= list.size() || i4 <= (AnonymousClass001.A01(list.get(i3)) & 4095)) {
                                c32341Zl.A04.A02.add(c32341Zl.A03.A02.get(i2));
                                i2++;
                            } else {
                                c32341Zl.A04.A02.add(c32341Zl.A06.get(list.get(i3)));
                                i3++;
                            }
                        }
                    } else {
                        while (i2 < c32341Zl.A03.A02.size() && A00(c32341Zl, i2).A02 == i) {
                            c32341Zl.A04.A02.add(c32341Zl.A03.A02.get(i2));
                            i2++;
                        }
                    }
                    i++;
                }
                c32341Zl.A03.A02 = c32341Zl.A04.A02;
                return;
            }
            str = "Failed to load base params_map v4 while adding added_params_map";
        } else if (c32341Zl.A0D != null) {
            c32341Zl.A03.A00 = c32341Zl.A02.A07;
            int i5 = -1;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr = c32341Zl.A0D;
                if (i6 >= iArr.length) {
                    return;
                }
                int i9 = iArr[i6 + 1];
                int i10 = i9 >>> 12;
                int i11 = i9 & 4095;
                int i12 = (iArr[i6] >> 9) & StringTreeSet.OFFSET_BASE_ENCODING;
                int i13 = (i12 & 2) >> 1;
                if (i10 != i7) {
                    i5++;
                    i8 = c32341Zl.A00;
                    if (i8 == 0 || i8 == 1) {
                        i7 = i10;
                        i8 = 2;
                        if (i13 > 0) {
                            i8 = 1;
                        }
                    } else {
                        i7 = i10;
                        if (i8 == 2) {
                        }
                    }
                }
                int i14 = iArr[i6];
                int i15 = ((-65536) & i14) >> 16;
                int i16 = (i14 & 14336) >> 11;
                int i17 = i12 & 32;
                if (i17 == 0 || c32341Zl.A0A) {
                    Map map = c32341Zl.A09;
                    Integer numValueOf = Integer.valueOf(i10);
                    String strA0c2 = "";
                    if (map.containsKey(numValueOf)) {
                        Map mapA12 = C18N.A12(numValueOf, c32341Zl.A09);
                        mapA12.getClass();
                        strA0c = AnonymousClass001.A0c(-2, mapA12);
                        strA0c.getClass();
                    } else {
                        strA0c = "";
                    }
                    if (c32341Zl.A09.containsKey(numValueOf)) {
                        Map mapA122 = C18N.A12(numValueOf, c32341Zl.A09);
                        mapA122.getClass();
                        Integer numValueOf2 = Integer.valueOf(i11);
                        if (mapA122.containsKey(numValueOf2)) {
                            strA0c2 = AnonymousClass001.A0c(numValueOf2, C18N.A12(numValueOf, c32341Zl.A09));
                            strA0c2.getClass();
                        }
                    }
                    c32341Zl.A03.A02.add(new C78023jr(strA0c, strA0c2, i11, i5, i11, i15, i16, i8, i10, AnonymousClass001.A1P(i12 % 2, 1), AnonymousClass001.A1P(i12 >> 6, 1), C18O.A1T(i17)));
                }
                i6 += 2;
            }
        } else {
            str = "Failed to load base params_map v4";
        }
        C18960nH.A0E("ParamsMapParser", str);
    }

    public static void A04(C32341Zl c32341Zl, InputStream inputStream, InputStream inputStream2, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        HashMap map;
        c32341Zl.A00 = i;
        try {
            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
            try {
                C32381Zq c32381ZqA00 = C1ZM.A00(readableByteChannelNewChannel);
                c32341Zl.A02 = c32381ZqA00;
                int i2 = c32381ZqA00.A05;
                if (i2 > 0) {
                    c32341Zl.A0D = C1ZM.A05(readableByteChannelNewChannel, i2 * 2);
                    if (inputStream2 != null) {
                        try {
                            JSONArray jSONArray = new JSONArray(C1ZM.A03(inputStream2));
                            map = AnonymousClass001.A0w();
                            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                String string = jSONArray.getString(i3);
                                if (string != null) {
                                    String[] strArrSplit = string.split(":");
                                    Integer numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[0]));
                                    String str = strArrSplit[1];
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    mapA0w.put(-2, str);
                                    for (int i4 = 2; i4 < strArrSplit.length; i4 += 2) {
                                        int i5 = Integer.parseInt(strArrSplit[i4]);
                                        mapA0w.put(Integer.valueOf(i5), strArrSplit[i4 + 1]);
                                    }
                                    map.put(numValueOf, mapA0w);
                                }
                            }
                        } catch (JSONException e) {
                            C18960nH.A0H("ParamsMapParser", e.toString(), e);
                            map = AnonymousClass001.A0w();
                        }
                    } else {
                        map = new HashMap();
                    }
                    c32341Zl.A09 = map;
                }
                if (readableByteChannelNewChannel != null) {
                    readableByteChannelNewChannel.close();
                }
            } finally {
            }
        } catch (IOException e2) {
            C18960nH.A0H("ParamsMapParser", "Failed to load params map due to exception", e2);
        }
        if (c32341Zl.A0B) {
            return;
        }
        A03(c32341Zl);
    }

    public void A05(AssetManager assetManager, int i) {
        InputStream inputStreamOpen;
        InputStream inputStreamOpen2;
        this.A0A = true;
        String strA02 = C1ZM.A02(i);
        String strA0k = i <= 2 ? "params_names_v4_u0.txt" : AbstractC10760Rg.A0k("params_names_v4_u", String.valueOf(i), ".txt");
        try {
            C0zv c0zv = AbstractC25100zr.A00;
            c0zv.markerStart(13644483, i);
            c0zv.markerAnnotate(13644483, i, "unitType", i);
            try {
                inputStreamOpen2 = assetManager.open(strA02, 3);
            } catch (FileNotFoundException unused) {
                C18960nH.A0F("ParamsMapParser", "V4 Params Map not found, trying V2");
                c0zv.markerAnnotate(13644483, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                inputStreamOpen = assetManager.open(AbstractC10760Rg.A0k("params_map", 4 != i ? "" : "_kMobileConfigAdminId", ".txt"), 3);
                try {
                    this.A03.A02 = Collections.unmodifiableList(C3KH.A00(C1ZM.A03(inputStreamOpen), "", i, true).A02);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } finally {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
                        }
                    }
                }
            }
            try {
                inputStreamOpen = assetManager.open(strA0k, 3);
                try {
                    c0zv.markerAnnotate(13644483, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 4);
                    A04(this, inputStreamOpen2, inputStreamOpen, i);
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    if (inputStreamOpen2 != null) {
                        inputStreamOpen2.close();
                    }
                    c0zv.markerEnd(13644483, i, (short) 2);
                } finally {
                }
            } catch (Throwable th2) {
                if (inputStreamOpen2 != null) {
                    try {
                        inputStreamOpen2.close();
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            AbstractC25100zr.A00.markerEnd(13644483, i, (short) 2);
            throw th4;
        }
    }

    public void A06(byte[] bArr, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (bArr == null || bArr.length < 2) {
            return;
        }
        String str = new String(bArr, 0, 2);
        this.A0A = true;
        if (str.equals("v2")) {
            C32361Zo c32361ZoA00 = C3KH.A00(new String(bArr), "", i, this.A0A);
            this.A03 = c32361ZoA00;
            C32381Zq c32381Zq = new C32381Zq();
            this.A02 = c32381Zq;
            c32381Zq.A07 = c32361ZoA00.A00;
            return;
        }
        if (!str.equals("v4")) {
            C18960nH.A0E("ParamsMapParser", "unrecognizable params map byte array");
            return;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                A04(this, byteArrayInputStream, null, i);
                byteArrayInputStream.close();
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0H("ParamsMapParser", "Failed to load two input streams when parsing params map to map", e);
        }
    }
}

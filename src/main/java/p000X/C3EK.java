package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.3EK */
/* loaded from: classes2.dex */
public abstract class C3EK {
    /* JADX WARN: Removed duplicated region for block: B:351:0x01e8 A[Catch: IOException -> 0x0351, all -> 0x0371, TryCatch #8 {IOException -> 0x0351, blocks: (B:298:0x0095, B:300:0x0099, B:301:0x009f, B:302:0x00cb, B:304:0x00d5, B:306:0x00f5, B:307:0x00fc, B:308:0x00ff, B:310:0x011c, B:312:0x0125, B:313:0x013c, B:315:0x0142, B:317:0x0151, B:319:0x0165, B:321:0x016c, B:323:0x0174, B:326:0x017d, B:328:0x0185, B:330:0x018b, B:332:0x0193, B:333:0x0199, B:338:0x01a2, B:340:0x01ae, B:341:0x01c5, B:415:0x0342, B:416:0x0350, B:342:0x01d3, B:344:0x01db, B:349:0x01e4, B:351:0x01e8, B:352:0x01fd, B:353:0x0202, B:355:0x0205, B:360:0x020e, B:364:0x021e, B:366:0x022a, B:367:0x022c, B:369:0x0238, B:371:0x025d, B:373:0x0269, B:374:0x0274, B:376:0x0288, B:378:0x0290, B:385:0x02a8, B:389:0x02cb, B:391:0x02d2, B:398:0x02de, B:402:0x02ec, B:404:0x02f0, B:406:0x0309, B:408:0x030f, B:410:0x0314, B:411:0x0316, B:388:0x02c3, B:386:0x02b1, B:387:0x02ba, B:363:0x021a, B:412:0x0325, B:413:0x032c, B:414:0x0337), top: B:486:0x0095, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x021a A[Catch: IOException -> 0x0351, all -> 0x0371, TryCatch #8 {IOException -> 0x0351, blocks: (B:298:0x0095, B:300:0x0099, B:301:0x009f, B:302:0x00cb, B:304:0x00d5, B:306:0x00f5, B:307:0x00fc, B:308:0x00ff, B:310:0x011c, B:312:0x0125, B:313:0x013c, B:315:0x0142, B:317:0x0151, B:319:0x0165, B:321:0x016c, B:323:0x0174, B:326:0x017d, B:328:0x0185, B:330:0x018b, B:332:0x0193, B:333:0x0199, B:338:0x01a2, B:340:0x01ae, B:341:0x01c5, B:415:0x0342, B:416:0x0350, B:342:0x01d3, B:344:0x01db, B:349:0x01e4, B:351:0x01e8, B:352:0x01fd, B:353:0x0202, B:355:0x0205, B:360:0x020e, B:364:0x021e, B:366:0x022a, B:367:0x022c, B:369:0x0238, B:371:0x025d, B:373:0x0269, B:374:0x0274, B:376:0x0288, B:378:0x0290, B:385:0x02a8, B:389:0x02cb, B:391:0x02d2, B:398:0x02de, B:402:0x02ec, B:404:0x02f0, B:406:0x0309, B:408:0x030f, B:410:0x0314, B:411:0x0316, B:388:0x02c3, B:386:0x02b1, B:387:0x02ba, B:363:0x021a, B:412:0x0325, B:413:0x032c, B:414:0x0337), top: B:486:0x0095, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x022a A[Catch: IOException -> 0x0351, all -> 0x0371, TryCatch #8 {IOException -> 0x0351, blocks: (B:298:0x0095, B:300:0x0099, B:301:0x009f, B:302:0x00cb, B:304:0x00d5, B:306:0x00f5, B:307:0x00fc, B:308:0x00ff, B:310:0x011c, B:312:0x0125, B:313:0x013c, B:315:0x0142, B:317:0x0151, B:319:0x0165, B:321:0x016c, B:323:0x0174, B:326:0x017d, B:328:0x0185, B:330:0x018b, B:332:0x0193, B:333:0x0199, B:338:0x01a2, B:340:0x01ae, B:341:0x01c5, B:415:0x0342, B:416:0x0350, B:342:0x01d3, B:344:0x01db, B:349:0x01e4, B:351:0x01e8, B:352:0x01fd, B:353:0x0202, B:355:0x0205, B:360:0x020e, B:364:0x021e, B:366:0x022a, B:367:0x022c, B:369:0x0238, B:371:0x025d, B:373:0x0269, B:374:0x0274, B:376:0x0288, B:378:0x0290, B:385:0x02a8, B:389:0x02cb, B:391:0x02d2, B:398:0x02de, B:402:0x02ec, B:404:0x02f0, B:406:0x0309, B:408:0x030f, B:410:0x0314, B:411:0x0316, B:388:0x02c3, B:386:0x02b1, B:387:0x02ba, B:363:0x021a, B:412:0x0325, B:413:0x032c, B:414:0x0337), top: B:486:0x0095, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x025d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0238 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3LT A00(int i, boolean z) {
        String str;
        InputStream inputStreamOpen;
        InputStream inputStreamOpen2;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        String line;
        Map map;
        Integer numValueOf;
        C78023jr c78023jr;
        int i2;
        int i3;
        List list;
        Context contextA00 = FbInjector.A00();
        AbstractC272018e.A05(111);
        if (!z || "".length() != 0) {
            try {
                C32341Zl c32341Zl = new C32341Zl();
                if (z) {
                    c32341Zl.A0C = true;
                }
                AssetManager assets = contextA00.getAssets();
                c32341Zl.A0A = true;
                if (!"".isEmpty()) {
                    try {
                        C0zv c0zv = AbstractC25100zr.A00;
                        c0zv.markerStart(13647238, i);
                        c0zv.markerAnnotate(13647238, i, "unitType", i);
                        String strA02 = C1ZM.A02(i);
                        String strA0k = i <= 2 ? "params_names_v4_u0.txt" : AbstractC10760Rg.A0k("params_names_v4_u", String.valueOf(i), ".txt");
                        try {
                            inputStreamOpen = assets.open(strA02, 3);
                            try {
                                inputStreamOpen2 = assets.open(strA0k, 3);
                                try {
                                    fileInputStream = new FileInputStream("");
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
                        } catch (IOException e) {
                            C18960nH.A0I("ParamsMapParser", "Fail to load V4 paramsMap", e);
                            switch (i) {
                                case 4:
                                    str = "_kMobileConfigAdminId";
                                    break;
                                default:
                                    str = "";
                                    break;
                            }
                            InputStream inputStreamOpen3 = assets.open(AbstractC10760Rg.A0k("params_map", str, ".txt"), 3);
                            try {
                                c0zv.markerAnnotate(13647238, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                                c32341Zl.A03.A02 = Collections.unmodifiableList(C3KH.A00(C1ZM.A03(inputStreamOpen3), C1ZM.A01(), i, true).A02);
                                if (inputStreamOpen3 != null) {
                                    inputStreamOpen3.close();
                                }
                            } finally {
                            }
                        }
                        try {
                            c0zv.markerAnnotate(13647238, i, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 4);
                            C32341Zl.A04(c32341Zl, inputStreamOpen, inputStreamOpen2, i);
                            int[] iArr = c32341Zl.A0D;
                            if (iArr != null) {
                                C32381Zq c32381Zq = c32341Zl.A02;
                                C32361Zo c32361Zo = c32341Zl.A03;
                                if (iArr.length == c32381Zq.A05 * 2) {
                                    try {
                                        if (c32341Zl.A0C) {
                                            c32361Zo.A01 = AnonymousClass001.A0t();
                                        }
                                        c32341Zl.A05 = new HashMap(c32361Zo.A02.size());
                                        c32341Zl.A08 = new HashMap(c32341Zl.A02.A01);
                                        c32341Zl.A04 = new C32361Zo();
                                        c32341Zl.A06 = AnonymousClass001.A0w();
                                        c32341Zl.A07 = AnonymousClass001.A0w();
                                        for (int i4 = 0; i4 < c32341Zl.A03.A02.size(); i4++) {
                                            C78023jr c78023jrA00 = C32341Zl.A00(c32341Zl, i4);
                                            Map map2 = c32341Zl.A05;
                                            int i5 = c78023jrA00.A03;
                                            C18N.A1N(Integer.valueOf((i5 << 12) | c78023jrA00.A04), map2, i4);
                                            Map map3 = c32341Zl.A08;
                                            Integer numValueOf2 = Integer.valueOf(i5);
                                            if (!map3.containsKey(numValueOf2)) {
                                                C18N.A1N(numValueOf2, c32341Zl.A08, c78023jrA00.A02);
                                            }
                                        }
                                        bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                                        line = bufferedReader.readLine();
                                        line.getClass();
                                    } catch (IOException e2) {
                                        C18960nH.A0H("ParamsMapParser", "Failed to parse added params map due to exception", e2);
                                    }
                                    if (!line.startsWith("v2,")) {
                                        throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("parsing v2 added params map but encountered none v2 prefix - %s", line));
                                    }
                                    String[] strArrSplit = line.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                    if (strArrSplit.length < 2) {
                                        throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("failed to parse first line for added params map - %s", line));
                                    }
                                    c32341Zl.A04.A00 = strArrSplit[1];
                                    int i6 = c32341Zl.A02.A01;
                                    String strSubstring = "";
                                    int i7 = 0;
                                    int i8 = -1;
                                    int i9 = 0;
                                    int iIntValue = -1;
                                    while (bufferedReader.ready()) {
                                        String line2 = bufferedReader.readLine();
                                        line2.getClass();
                                        if (line2.startsWith("END")) {
                                            break;
                                        }
                                        String[] strArrSplit2 = line2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                                        String str2 = strArrSplit2[0];
                                        if (str2.startsWith("*")) {
                                            strSubstring = str2.substring(1);
                                            int length = strArrSplit2.length;
                                            if (length > 1) {
                                                String str3 = strArrSplit2[1];
                                                i8 = !str3.isEmpty() ? Integer.parseInt(str3, 16) : 0;
                                                if (length > 2) {
                                                    String str4 = strArrSplit2[2];
                                                    if (!str4.isEmpty()) {
                                                        i9 = Integer.parseInt(str4, 16);
                                                        if (length > 3) {
                                                            String str5 = strArrSplit2[3];
                                                            if (!str5.isEmpty()) {
                                                                i7 = Integer.parseInt(str5, 10);
                                                            }
                                                        }
                                                        int i10 = c32341Zl.A00;
                                                        if (i7 <= 2) {
                                                            if (i10 <= 2) {
                                                                map = c32341Zl.A08;
                                                                numValueOf = Integer.valueOf(i9);
                                                                if (map.containsKey(numValueOf)) {
                                                                    c32341Zl.A02.A01++;
                                                                    C18N.A1N(numValueOf, c32341Zl.A08, i6);
                                                                    iIntValue = i6;
                                                                    i6++;
                                                                } else {
                                                                    iIntValue = ((Integer) c32341Zl.A08.get(numValueOf)).intValue();
                                                                }
                                                            }
                                                        } else if (i7 == i10) {
                                                            map = c32341Zl.A08;
                                                            numValueOf = Integer.valueOf(i9);
                                                            if (map.containsKey(numValueOf)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            throw AnonymousClass001.A0T(String.format("failed to get config key of line %s", line2));
                                        }
                                        if (str2.startsWith("?")) {
                                            int i11 = c32341Zl.A00;
                                            if (i7 <= 2) {
                                                if (i11 <= 2) {
                                                    c78023jr = c32341Zl.A01;
                                                    if (c78023jr != null) {
                                                        c32341Zl.A04.A03.put(AbstractC10760Rg.A0k(c78023jr.A00, ":", c78023jr.A01), line2.substring(1));
                                                    }
                                                    c32341Zl.A01 = null;
                                                }
                                            } else if (i7 == i11) {
                                                c78023jr = c32341Zl.A01;
                                                if (c78023jr != null) {
                                                }
                                                c32341Zl.A01 = null;
                                            }
                                        } else {
                                            int length2 = strArrSplit2.length;
                                            if (length2 <= 1) {
                                                throw AbstractC10760Rg.A06("Found incognible line : ", line2);
                                            }
                                            int i12 = c32341Zl.A00;
                                            if (i7 <= 2) {
                                                if (i12 <= 2) {
                                                    String str6 = strArrSplit2[1];
                                                    i8 += !str6.equals("") ? 1 : Integer.parseInt(str6, 16);
                                                    i2 = (i9 << 12) | i8;
                                                    String str7 = !C3KI.A01(str2) ? strArrSplit2[0] : "";
                                                    if (c32341Zl.A05.containsKey(Integer.valueOf(i2))) {
                                                        if (!c32341Zl.A07.containsKey(Integer.valueOf(iIntValue))) {
                                                            C18N.A1M(AnonymousClass001.A0t(), c32341Zl.A07, iIntValue);
                                                        }
                                                        List list2 = (List) c32341Zl.A07.get(Integer.valueOf(iIntValue));
                                                        list2.getClass();
                                                        C18N.A1S(list2, i2);
                                                        if (length2 > 2) {
                                                            String str8 = strArrSplit2[2];
                                                            int i13 = !str8.isEmpty() ? Integer.parseInt(str8, 16) : 4;
                                                            int i14 = (i13 & 28) >> 2;
                                                            boolean zA1N = AnonymousClass001.A1N(i13 & 64);
                                                            if (i14 == 1) {
                                                                C32381Zq c32381Zq2 = c32341Zl.A02;
                                                                i3 = c32381Zq2.A00;
                                                                c32381Zq2.A00 = i3 + 1;
                                                            } else if (i14 == 2) {
                                                                C32381Zq c32381Zq3 = c32341Zl.A02;
                                                                i3 = c32381Zq3.A03;
                                                                c32381Zq3.A03 = i3 + 1;
                                                            } else if (i14 != 4) {
                                                                C32381Zq c32381Zq4 = c32341Zl.A02;
                                                                i3 = c32381Zq4.A06;
                                                                c32381Zq4.A06 = i3 + 1;
                                                            } else {
                                                                C32381Zq c32381Zq5 = c32341Zl.A02;
                                                                i3 = c32381Zq5.A02;
                                                                c32381Zq5.A02 = i3 + 1;
                                                            }
                                                            boolean zA1P = AnonymousClass001.A1P((i13 / 2) % 2, 1);
                                                            int i15 = c32341Zl.A00;
                                                            if (i15 == 0 || i15 == 1 || i15 == 2) {
                                                                i15 = 2;
                                                                if (zA1P) {
                                                                    i15 = 1;
                                                                }
                                                            }
                                                            boolean zA1P2 = AnonymousClass001.A1P(i13 % 2, 1);
                                                            boolean z2 = false;
                                                            if ((i13 & 32) != 0) {
                                                                z2 = true;
                                                                if (c32341Zl.A0A) {
                                                                }
                                                            }
                                                            C78023jr c78023jr2 = new C78023jr(strSubstring, str7, i8, iIntValue, i8, i3, i14, i15, i9, zA1P2, zA1N, z2);
                                                            if (c32341Zl.A0C && (list = c32341Zl.A03.A01) != null) {
                                                                list.add(c78023jr2);
                                                            }
                                                            if (z2) {
                                                                c32341Zl.A01 = c78023jr2;
                                                            }
                                                            C18N.A1M(c78023jr2, c32341Zl.A06, i2);
                                                            c32341Zl.A02.A05++;
                                                        }
                                                    } else {
                                                        int iIntValue2 = ((Integer) c32341Zl.A05.get(Integer.valueOf(i2))).intValue();
                                                        C32341Zl.A00(c32341Zl, iIntValue2).A00 = strSubstring;
                                                        C32341Zl.A00(c32341Zl, iIntValue2).A01 = str7;
                                                    }
                                                }
                                            } else if (i7 == i12) {
                                                String str62 = strArrSplit2[1];
                                                i8 += !str62.equals("") ? 1 : Integer.parseInt(str62, 16);
                                                i2 = (i9 << 12) | i8;
                                                if (!C3KI.A01(str2)) {
                                                }
                                                if (c32341Zl.A05.containsKey(Integer.valueOf(i2))) {
                                                }
                                            }
                                        }
                                    }
                                    C32341Zl.A03(c32341Zl);
                                    fileInputStream.close();
                                    if (inputStreamOpen2 != null) {
                                        inputStreamOpen2.close();
                                    }
                                    if (inputStreamOpen != null) {
                                        inputStreamOpen.close();
                                    }
                                    c0zv.markerEnd(13647238, i, (short) 2);
                                }
                            }
                            throw AnonymousClass001.A0T("parsing v2 added params map but base is not ready");
                        } finally {
                        }
                    } catch (Throwable th3) {
                        AbstractC25100zr.A00.markerEnd(13647238, i, (short) 2);
                        throw th3;
                    }
                }
                c32341Zl.A05(assets, i);
                if (!z) {
                    return new C3LT(c32341Zl.A03.A02);
                }
                List list3 = c32341Zl.A03.A01;
                return list3 == null ? new C3LT(AnonymousClass001.A0t()) : new C3LT(list3);
            } catch (IOException unused) {
                if (!z) {
                    return new C3LT(Collections.unmodifiableList(C3KH.A00(C157507a9.A00(), "", i, false).A02));
                }
            }
        }
        return new C3LT(AnonymousClass001.A0t());
    }
}

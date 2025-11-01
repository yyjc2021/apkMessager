package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* renamed from: X.3KH */
/* loaded from: classes2.dex */
public abstract class C3KH {
    /* JADX WARN: Code restructure failed: missing block: B:406:0x02da, code lost:
    
        r17.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x02dd, code lost:
    
        if (r0 != false) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x02e5, code lost:
    
        throw p000X.AnonymousClass001.A0T("Invalid paramsMapContent: no END marker found");
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x02fe, code lost:
    
        throw p000X.AbstractC10760Rg.A06("could not find configName in configs ", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0309, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x030e, code lost:
    
        throw p000X.AnonymousClass001.A0U(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:?, code lost:
    
        throw p000X.AbstractC10760Rg.A06("could not find key in configs ", r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x019e A[Catch: all -> 0x02ff, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01b4 A[Catch: all -> 0x02ff, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x01be A[Catch: all -> 0x02ff, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x01f8 A[Catch: all -> 0x02ff, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0216 A[Catch: all -> 0x02ff, TRY_ENTER, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0251 A[Catch: all -> 0x02ff, PHI: r42
      0x0251: PHI (r42v2 boolean) = (r42v1 boolean), (r42v3 boolean) binds: [B:378:0x024b, B:380:0x024f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x02c9 A[Catch: all -> 0x02ff, TryCatch #2 {all -> 0x02ff, blocks: (B:257:0x0082, B:261:0x008c, B:264:0x0096, B:266:0x00a8, B:268:0x00b0, B:270:0x00bb, B:272:0x00c3, B:274:0x00cb, B:278:0x00d6, B:280:0x00de, B:283:0x00e9, B:285:0x00f1, B:295:0x0106, B:297:0x0110, B:299:0x0118, B:301:0x011e, B:411:0x02ea, B:414:0x02fe, B:302:0x0128, B:304:0x012e, B:306:0x0136, B:308:0x013c, B:413:0x02f8, B:309:0x0146, B:312:0x014b, B:401:0x02d0, B:313:0x0164, B:323:0x0179, B:325:0x0190, B:333:0x019e, B:336:0x01a8, B:338:0x01b4, B:339:0x01ba, B:341:0x01be, B:343:0x01cc, B:346:0x01db, B:348:0x01e1, B:356:0x01f2, B:344:0x01d3, B:359:0x01f8, B:361:0x0200, B:366:0x0216, B:370:0x022b, B:376:0x0241, B:381:0x0251, B:386:0x026b, B:387:0x026f, B:390:0x027c, B:367:0x021d, B:369:0x0225, B:412:0x02f1, B:391:0x0280, B:394:0x0295, B:396:0x0298, B:398:0x02a0, B:399:0x02a6, B:400:0x02c9), top: B:435:0x0082, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C32361Zo A00(String str, String str2, int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        LinkedList linkedListA11 = C18N.A11();
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        HashMap mapA0w4 = AnonymousClass001.A0w();
        int[] iArr = new int[6];
        int[] iArr2 = new int[6];
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(str);
        if (str2.isEmpty()) {
            z2 = false;
        } else {
            arrayListA0t.add(str2);
            z2 = true;
        }
        Iterator it = arrayListA0t.iterator();
        String strSubstring = "";
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        loop0: while (it.hasNext()) {
            String str3 = (String) it.next();
            if (str3.isEmpty()) {
                C18960nH.A0E("ParamsMapParserOld", "paramsMap content is empty");
            } else {
                if (!str3.startsWith("v2,")) {
                    throw AnonymousClass001.A0T(String.format("current ParamsMap parsing only supports version 2 but found %s", str3.substring(0, Math.min(str3.length(), 15))));
                }
                int i8 = 0;
                do {
                    int i9 = iArr[i8];
                    int i10 = iArr2[i8];
                    if (i9 < i10) {
                        iArr[i8] = i10;
                    }
                    i8++;
                } while (i8 < 6);
                BufferedReader bufferedReader = new BufferedReader(new StringReader(str3));
                C78023jr c78023jr = null;
                int i11 = 0;
                boolean z4 = true;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            z3 = false;
                            break;
                        }
                        if (!z4) {
                            if (line.startsWith("END")) {
                                z3 = true;
                                break;
                            }
                            String[] strArrSplit = line.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1);
                            String str4 = strArrSplit[0];
                            if (str4.startsWith("+") || str4.startsWith("-")) {
                                strSubstring = str4.substring(1);
                                i5++;
                                int i12 = strArrSplit[0].charAt(0) == '+' ? 1 : 2;
                                if (strArrSplit.length > 1) {
                                    String str5 = strArrSplit[1];
                                    if (str5.isEmpty()) {
                                        i2 = iArr[1];
                                        iArr[1] = i2 + 1;
                                    } else {
                                        i2 = Integer.parseInt(str5, 16);
                                    }
                                    linkedListA11.add(new C78023jr(AbstractC10760Rg.A0Z("gk_", strSubstring), "", 1, i5, 1, i2, 1, i12, 0, false, false, false));
                                }
                            } else if (str4.startsWith("*")) {
                                strSubstring = str4.substring(1);
                                int length = strArrSplit.length;
                                if (length > 1) {
                                    String str6 = strArrSplit[1];
                                    i6 = !str6.isEmpty() ? Integer.parseInt(str6, 16) : 0;
                                    if (length > 2) {
                                        String str7 = strArrSplit[2];
                                        i7 = !str7.isEmpty() ? Integer.parseInt(str7, 16) : 0;
                                        if (length > 3) {
                                            String str8 = strArrSplit[3];
                                            if (str8.isEmpty()) {
                                                i11 = 0;
                                            } else {
                                                i11 = Integer.parseInt(str8, 10);
                                                if (i11 != 0) {
                                                    if (i11 <= 2) {
                                                        if (i > 2) {
                                                            continue;
                                                        }
                                                    } else if (i11 != i) {
                                                        continue;
                                                    }
                                                }
                                            }
                                            if (z2) {
                                                String string = Integer.toString(i7);
                                                if (mapA0w.containsKey(string)) {
                                                    List list = (List) mapA0w2.get(string);
                                                    if (list == null || list.isEmpty()) {
                                                        break loop0;
                                                    }
                                                    i5 = ((C78023jr) list.get(0)).A02;
                                                } else if (mapA0w2.containsKey(strSubstring)) {
                                                    List list2 = (List) mapA0w2.get(strSubstring);
                                                    if (list2 == null || list2.isEmpty()) {
                                                        break loop0;
                                                    }
                                                    i5 = ((C78023jr) list2.get(0)).A02;
                                                } else {
                                                    i4++;
                                                    if (i7 == 0) {
                                                        string = strSubstring;
                                                    }
                                                    mapA0w.put(string, AnonymousClass001.A0x());
                                                    mapA0w2.put(string, AnonymousClass001.A0t());
                                                    mapA0w3.put(Integer.valueOf(i4), string);
                                                }
                                            } else {
                                                i4++;
                                            }
                                            i5 = i4;
                                        }
                                    }
                                }
                            } else if (!str4.startsWith("?")) {
                                int length2 = strArrSplit.length;
                                if (length2 <= 1) {
                                    throw AbstractC10760Rg.A06("Found incognible line : ", line);
                                }
                                if (i11 == 0) {
                                    if (str4.equals("")) {
                                        str4 = "_";
                                    }
                                    String str9 = strArrSplit[1];
                                    i6 += str9.equals("") ? 1 : Integer.parseInt(str9, 16);
                                    if (!z2) {
                                        String string2 = Integer.toString(i7);
                                        String string3 = Integer.toString(i6);
                                        Set set = mapA0w.containsKey(string2) ? (Set) mapA0w.get(string2) : (Set) mapA0w.get(strSubstring);
                                        if (set == null || (!set.contains(string3) && !set.contains(str4))) {
                                            if (i6 == -1 || i6 >= 16384) {
                                                string3 = str4;
                                            }
                                            if (set != null) {
                                                set.add(string3);
                                            }
                                            if (length2 <= 2) {
                                                String str10 = strArrSplit[2];
                                                int i13 = !str10.isEmpty() ? Integer.parseInt(str10, 16) : 4;
                                                int i14 = (i13 & 28) >> 2;
                                                boolean zA1N = AnonymousClass001.A1N(i13 & 64);
                                                if (length2 > 3) {
                                                    String str11 = strArrSplit[3];
                                                    if (str11.isEmpty()) {
                                                        i3 = iArr[i14];
                                                        iArr[i14] = i3 + 1;
                                                    } else {
                                                        i3 = Integer.parseInt(str11, 16);
                                                    }
                                                    iArr2[i14] = iArr2[i14] + 1;
                                                    int i15 = 2;
                                                    boolean zA1P = AnonymousClass001.A1P((i13 / 2) % 2, 1);
                                                    if (i != 2) {
                                                        i15 = i;
                                                    } else if (zA1P) {
                                                        i15 = 1;
                                                    }
                                                    boolean zA1P2 = AnonymousClass001.A1P(i13 % 2, 1);
                                                    boolean z5 = false;
                                                    if ((i13 & 32) != 0) {
                                                        z5 = true;
                                                        if (z) {
                                                            C78023jr c78023jr2 = new C78023jr(strSubstring, str4, i6, i5, i6, i3, i14, i15, i7, zA1P2, zA1N, z5);
                                                            if (z2) {
                                                                ((List) mapA0w2.get(i7 != 0 ? Integer.toString(i7) : strSubstring)).add(c78023jr2);
                                                                if (z5) {
                                                                    c78023jr = c78023jr2;
                                                                }
                                                            } else {
                                                                linkedListA11.add(c78023jr2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (length2 <= 2) {
                                    }
                                } else if (i11 <= 2) {
                                    if (i <= 2) {
                                        if (str4.equals("")) {
                                        }
                                        String str92 = strArrSplit[1];
                                        i6 += str92.equals("") ? 1 : Integer.parseInt(str92, 16);
                                        if (!z2) {
                                        }
                                    }
                                } else if (i11 == i) {
                                }
                            } else if (i11 == 0) {
                                if (c78023jr != null) {
                                    mapA0w4.put(AbstractC10760Rg.A0k(c78023jr.A00, ":", c78023jr.A01), line.substring(1));
                                }
                                c78023jr = null;
                            } else if (i11 <= 2) {
                                if (i <= 2) {
                                }
                            } else if (i11 == i) {
                                if (c78023jr != null) {
                                }
                                c78023jr = null;
                            }
                        }
                        z4 = false;
                    } finally {
                    }
                }
            }
        }
        if (z2) {
            Iterator itA10 = AnonymousClass001.A10(mapA0w3);
            while (itA10.hasNext()) {
                linkedListA11.addAll((Collection) mapA0w2.get(C18P.A0g(itA10)));
            }
        }
        C32361Zo c32361Zo = new C32361Zo();
        c32361Zo.A00 = "";
        c32361Zo.A02 = linkedListA11;
        c32361Zo.A01 = null;
        c32361Zo.A03 = mapA0w4;
        return c32361Zo;
    }

    public static String A01(String str) {
        if (str == null || !str.startsWith("v2,")) {
            return "";
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\r' || cCharAt == '\n') {
                if (i <= 0) {
                    return "";
                }
                String[] strArrSplit = str.substring(0, i).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                return strArrSplit.length >= 2 ? strArrSplit[1] : "";
            }
        }
        return "";
    }
}

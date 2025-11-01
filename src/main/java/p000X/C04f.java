package p000X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.04f */
/* loaded from: classes.dex */
public final class C04f {
    public static volatile C04f A06;
    public File A00;
    public InterfaceC12750aj A01;
    public C060204i[] A02;
    public boolean A03;
    public final Lock A05 = new ReentrantLock(true);
    public final Map A04 = new LinkedHashMap();

    /* JADX WARN: Code restructure failed: missing block: B:226:0x006b, code lost:
    
        r1 = p000X.AbstractC10760Rg.A0Z("qpl_resilience_storage", r5);
        r27 = new java.util.ArrayList();
        r3 = new java.io.File(r46, r1);
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0080, code lost:
    
        if (r3.exists() == false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0082, code lost:
    
        r14.A0C = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0084, code lost:
    
        r26 = new java.io.RandomAccessFile(r3, "r");
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x008d, code lost:
    
        r5 = r26.readInt();
        r1 = new int[r5];
        r1 = new int[r5];
        r1 = new long[r5];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x009e, code lost:
    
        if (r3 >= r5) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x00a0, code lost:
    
        r1[r3] = r26.readLong();
        r1[r3] = r26.readInt();
        r1[r3] = r26.readInt();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00b5, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x00b6, code lost:
    
        if (r4 >= r5) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x00b8, code lost:
    
        r8 = r1[r4];
        r9 = r1[r4];
        r1 = r1[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x00c0, code lost:
    
        if ((r4 + 1) >= r5) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x00c2, code lost:
    
        r37 = r1[r4 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x00c6, code lost:
    
        r3 = new p000X.C063605u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x00cc, code lost:
    
        r37 = r26.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x00d1, code lost:
    
        if (r8 != 0) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x00d4, code lost:
    
        if (r9 != 2) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x00d9, code lost:
    
        if (r9 != 3) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x00db, code lost:
    
        r7 = p000X.C10D.A06(r3, r26, r1, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x00e8, code lost:
    
        if (r9 != 4) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x00ea, code lost:
    
        r7 = p000X.C05T.A0C.A00(r3, r26, r1, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x00f8, code lost:
    
        if (r8 != 1) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x00fa, code lost:
    
        if (r9 != 1) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x00fc, code lost:
    
        r3.A00 = 1;
        r22 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0103, code lost:
    
        r26.seek(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x010d, code lost:
    
        if (r26.readInt() == 2) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x010f, code lost:
    
        r7 = new p000X.C064105z[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0119, code lost:
    
        if (r26.getFilePointer() >= r37) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x011b, code lost:
    
        r21 = r26.readInt();
        r1 = (p000X.C05M) p000X.C05I.A04.get(new p000X.C05R(r21, r26.readInt()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0132, code lost:
    
        if (r1 != null) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0134, code lost:
    
        r7 = (p000X.C064105z[]) r22.toArray(new p000X.C064105z[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0140, code lost:
    
        r9 = (p000X.C05P) r1.A04.getValue();
        r8 = r26.readInt();
        r20 = r26.readInt();
        p000X.C24750yX.A0G(r9, 0);
        r7 = r9.A00;
        r1 = r9.A02 * r7;
        r13 = r26.getChannel().map(java.nio.channels.FileChannel.MapMode.READ_ONLY, r26.getFilePointer(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x016b, code lost:
    
        if (r13 != null) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x016d, code lost:
    
        p000X.C24750yX.A08();
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0172, code lost:
    
        r1 = 0;
        r17 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0178, code lost:
    
        r13.position(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0184, code lost:
    
        if ((r13.position() + r7) > r13.limit()) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0186, code lost:
    
        r12 = r13.position();
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x018e, code lost:
    
        if (r13.get() == 1) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0190, code lost:
    
        r1 = (r13.position() + r7) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0197, code lost:
    
        r11 = new p000X.C064105z(r9.A01, r13.getInt(), -1);
        r11.A02("qpl_cr_schema_version", r9.A03);
        r1 = r9.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x01ac, code lost:
    
        if (r1 != null) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x01ae, code lost:
    
        r1 = p000X.C08540Fu.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x01b0, code lost:
    
        r16 = r1.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x01bc, code lost:
    
        if (r16.hasNext() == false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x01be, code lost:
    
        r1 = (java.util.Map.Entry) r16.next();
        r10 = (java.lang.String) r1.getKey();
        r2 = (p000X.C0KS) r1.getValue();
        r13.position(r2.A00 + r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x01da, code lost:
    
        if (r13.get() != 1) goto L415;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x01dc, code lost:
    
        r1 = r2.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x01e4, code lost:
    
        if (p000X.C24750yX.areEqual(r1, java.lang.String.class) == false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x01e6, code lost:
    
        r1 = new byte[((p000X.C05J) r2).A00];
        r13.get(r1);
        r11.A04(r10, p000X.AbstractC18130li.A0A(new java.lang.String(r1, p000X.AnonymousClass062.A05)).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0208, code lost:
    
        if (p000X.C24750yX.areEqual(r1, java.lang.Integer.class) == false) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x020a, code lost:
    
        r11.A02(r10, r13.getInt());
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0218, code lost:
    
        if (p000X.C24750yX.areEqual(r1, java.lang.Long.class) == false) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x021a, code lost:
    
        r11.A03(r10, r13.getLong());
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0222, code lost:
    
        r13.position(r12 + r7);
        r17.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x022d, code lost:
    
        r22.addAll(r17);
        r2 = new p000X.AnonymousClass060();
        r2.A00 = -1;
        r2.A01 = r21;
        r2.A02 = r8;
        r2.A04 = r20;
        r2.A03 = r17.size();
        r2.A00 = r8 - r17.size();
        r3.A0B.add(r2);
        r26.seek(r26.getFilePointer() + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0265, code lost:
    
        r26.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0269, code lost:
    
        r1 = p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x026e, code lost:
    
        r1 = p000X.AnonymousClass001.A0P(p000X.AnonymousClass001.A0Z(r1, "Unsupported annotation type ", p000X.AnonymousClass001.A0k()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x027c, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x027d, code lost:
    
        r26.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0280, code lost:
    
        r3.A0C = true;
        r7 = (p000X.C064105z[]) r22.toArray(new p000X.C064105z[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x028d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x028e, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x028f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0290, code lost:
    
        p000X.C0GM.A00(r26, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0295, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0296, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0297, code lost:
    
        p000X.C063605u.A00(r3, r1);
        r7 = new p000X.C064105z[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x029d, code lost:
    
        r7 = p000X.C0E9.A05(r3, r26, r1, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x02b7, code lost:
    
        r2 = (p000X.C064105z[]) r27.toArray(new p000X.C064105z[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x02c1, code lost:
    
        r26.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x02c5, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x02c6, code lost:
    
        r26.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x02ca, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x02cb, code lost:
    
        java.lang.Throwable.class.getDeclaredMethod("addSuppressed", java.lang.Throwable.class).invoke(r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x02ce, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x02cf, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x02d0, code lost:
    
        p000X.C063605u.A00(r14, r1);
        r27.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x02d9, code lost:
    
        if (r2 == null) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x02dc, code lost:
    
        if (r2.length <= 0) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x02de, code lost:
    
        r29.addAll(java.util.Arrays.asList(r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C064105z[] A01(C063605u c063605u, File file) {
        C063605u c063605u2;
        ArrayList arrayList;
        boolean z;
        C063605u c063605u3;
        RandomAccessFile randomAccessFile;
        C064105z[] c064105zArrA05;
        ArrayList arrayList2;
        C064105z[] c064105zArrA00;
        Object[] array;
        C063605u c063605u4;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        while (true) {
            c063605u2 = new C063605u();
            arrayList = new ArrayList();
            int i2 = 0;
            z = false;
            while (true) {
                String strValueOf = String.valueOf(i);
                String strA0h = strValueOf;
                if (strValueOf.isEmpty()) {
                    strA0h = String.valueOf(i2);
                } else if (i2 != 0) {
                    strA0h = AbstractC10760Rg.A0h(strValueOf, "_", i2);
                }
                File file2 = new File(AbstractC10760Rg.A0x(file.getAbsolutePath(), "/", "qpl_v2_", strA0h));
                if (file2.exists()) {
                    c063605u2.A0C = true;
                    c063605u3 = new C063605u();
                    randomAccessFile = new RandomAccessFile(file2.getAbsolutePath(), "r");
                    c064105zArrA05 = C0E9.A05(c063605u3, randomAccessFile, 0L, randomAccessFile.length());
                } else {
                    File file3 = new File(AbstractC10760Rg.A0x(file.getAbsolutePath(), "/", "qpl_v3_", strA0h));
                    if (file3.exists()) {
                        c063605u2.A0C = true;
                        c063605u3 = new C063605u();
                        randomAccessFile = new RandomAccessFile(file3.getAbsolutePath(), "r");
                        try {
                            c064105zArrA05 = C10D.A06(c063605u3, randomAccessFile, 0L, randomAccessFile.length());
                        } catch (Throwable th) {
                            try {
                                randomAccessFile.close();
                                throw th;
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                throw th;
                            }
                        }
                    } else {
                        C24750yX.A0G(strA0h, 1);
                        File file4 = new File(AbstractC10760Rg.A0k(file.getAbsolutePath(), "/qpl_v4_", strA0h));
                        if (!file4.exists()) {
                            break;
                        }
                        c063605u2.A0C = true;
                        c063605u3 = new C063605u();
                        String absolutePath = file4.getAbsolutePath();
                        C24750yX.A0G(absolutePath, 0);
                        try {
                            randomAccessFile = new RandomAccessFile(absolutePath, "r");
                            try {
                                c064105zArrA05 = C05T.A0C.A00(c063605u3, randomAccessFile, 0L, randomAccessFile.length());
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    C0GM.A00(randomAccessFile, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            C063605u.A00(c063605u3, th5);
                            c064105zArrA05 = new C064105z[0];
                        }
                    }
                }
                randomAccessFile.close();
                arrayList.addAll(Arrays.asList(c064105zArrA05));
                c063605u2.A02(c063605u3);
                i2++;
                z = true;
            }
            arrayList3.add(array);
            c063605u.A02(c063605u2);
            i++;
        }
        arrayList2.addAll(Arrays.asList(c064105zArrA00));
        c063605u2.A02(c063605u4);
        int i3 = i3 + 1;
        if (!z) {
            break;
        }
        array = arrayList.toArray(new C064105z[0]);
        if (array == null) {
            break;
        }
        arrayList3.add(array);
        c063605u.A02(c063605u2);
        i++;
        Iterator it = arrayList3.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((C064105z[]) it.next()).length;
        }
        C064105z[] c064105zArr = new C064105z[length];
        Iterator it2 = arrayList3.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            C064105z[] c064105zArr2 = (C064105z[]) it2.next();
            int length2 = c064105zArr2.length;
            int i5 = 0;
            while (i5 < length2) {
                c064105zArr[i4] = c064105zArr2[i5];
                i5++;
                i4++;
            }
        }
        return c064105zArr;
    }

    public static C04f A00() {
        if (A06 == null) {
            synchronized (C04f.class) {
                if (A06 == null) {
                    A06 = new C04f();
                }
            }
        }
        return A06;
    }

    public void A02(C060204i... c060204iArr) {
        List list;
        List list2;
        Lock lock = this.A05;
        lock.lock();
        try {
            Map map = this.A04;
            if (map.isEmpty()) {
                this.A02 = c060204iArr;
            } else if (!this.A03) {
                C0N2 c0n2 = (C0N2) map.values().iterator().next();
                for (C060204i c060204i : c060204iArr) {
                    File file = c060204i.A00;
                    Integer num = c060204i.A01;
                    boolean z = c060204i.A04;
                    String str = c060204i.A02;
                    String str2 = c060204i.A03;
                    if (!new File(file, "qpl_processed").exists()) {
                        c0n2.markerStart(27794854);
                        C063605u c063605u = new C063605u();
                        c063605u.A0C = true;
                        for (C064105z c064105z : A01(c063605u, file)) {
                            int iIntValue = num.intValue();
                            int i = iIntValue != 0 ? 1 : -1;
                            int i2 = c064105z.A07;
                            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                            c0n2.Bis(i2, 0, 0L, timeUnit, i);
                            c0n2.Bii(i2, 0, "qpl_cr_foreground_status", z ? "foreground" : "background");
                            if (str2 != null) {
                                c0n2.Bii(i2, 0, "qpl_cr_session_id", str2);
                            }
                            if (str != null) {
                                c0n2.Bii(i2, 0, "exit_type", str);
                            }
                            List list3 = c064105z.A04;
                            if (list3 != null && Collections.unmodifiableList(list3) != null && (list2 = c064105z.A05) != null && Collections.unmodifiableList(list2) != null) {
                                List list4 = c064105z.A04;
                                Iterator it = (list4 != null ? Collections.unmodifiableList(list4) : null).iterator();
                                List list5 = c064105z.A05;
                                Iterator it2 = (list5 != null ? Collections.unmodifiableList(list5) : null).iterator();
                                while (it.hasNext() && it2.hasNext()) {
                                    c0n2.Bii(i2, 0, (String) it.next(), (String) it2.next());
                                }
                            }
                            List list6 = c064105z.A00;
                            if (list6 != null && Collections.unmodifiableList(list6) != null && (list = c064105z.A01) != null && Collections.unmodifiableList(list) != null) {
                                List list7 = c064105z.A00;
                                Iterator it3 = (list7 != null ? Collections.unmodifiableList(list7) : null).iterator();
                                List list8 = c064105z.A01;
                                Iterator it4 = (list8 != null ? Collections.unmodifiableList(list8) : null).iterator();
                                while (it3.hasNext() && it4.hasNext()) {
                                    c0n2.Bih(i2, 0, (String) it3.next(), ((Integer) it4.next()).intValue());
                                }
                            }
                            List list9 = c064105z.A03;
                            if (list9 != null && c064105z.A02 != null) {
                                Iterator it5 = list9.iterator();
                                Iterator it6 = c064105z.A02.iterator();
                                while (it5.hasNext() && it6.hasNext()) {
                                    c0n2.Biq(i2, 0, (String) it5.next(), ((Long) it6.next()).longValue());
                                }
                            }
                            c0n2.Bil(i2, 0, iIntValue != 0 ? (short) 722 : (short) 2001, 0L, timeUnit);
                        }
                        int i3 = c063605u.A02 + c063605u.A03;
                        c0n2.markerAnnotate(27794854, "storage_version", c063605u.A08);
                        c0n2.markerAnnotate(27794854, "records_count", c063605u.A05);
                        c0n2.markerAnnotate(27794854, "markers_count", c063605u.A04);
                        c0n2.markerAnnotate(27794854, "active_markers_count", c063605u.A03);
                        c0n2.markerAnnotate(27794854, "unique_markers_count", c063605u.A06);
                        int i4 = c063605u.A02;
                        if (i4 >= 0) {
                            c0n2.markerAnnotate(27794854, "lost_active_markers_count", i4);
                            c0n2.markerAnnotate(27794854, "events_loss_ratio", i3 == 0 ? 0.0d : c063605u.A02 / i3);
                        }
                        int i5 = c063605u.A09;
                        if (i5 > 0) {
                            c0n2.markerAnnotate(27794854, "time_window_sec", i5);
                        }
                        String str3 = c063605u.A0A;
                        if (str3 != null) {
                            c0n2.markerAnnotate(27794854, "error", str3);
                        }
                        int i6 = c063605u.A07;
                        if (i6 > 0) {
                            double d = i6;
                            c0n2.markerAnnotate(27794854, "annotations_loss_ratio", (d - c063605u.A01) / d);
                        }
                        int i7 = 0;
                        while (true) {
                            int[] iArr = c063605u.A0F;
                            if (i7 >= 3) {
                                break;
                            }
                            int i8 = iArr[i7];
                            int i9 = c063605u.A0G[i7];
                            if (i8 != 0) {
                                c0n2.markerStart(27802751);
                                c0n2.markerAnnotate(27802751, "storage_version", c063605u.A08);
                                c0n2.markerAnnotate(27802751, "markerId", i8);
                                c0n2.markerAnnotate(27802751, "count", i9);
                                c0n2.markerEnd(27802751, (short) 2);
                            }
                            i7++;
                        }
                        Iterator it7 = c063605u.A0B.iterator();
                        while (it7.hasNext()) {
                            AnonymousClass060 anonymousClass060 = (AnonymousClass060) it7.next();
                            int i10 = anonymousClass060.A01;
                            if (i10 != 0) {
                                c0n2.markerStart(27799771);
                                c0n2.markerAnnotate(27799771, "markerId", i10);
                                c0n2.markerAnnotate(27799771, "storage_version", c063605u.A00);
                                c0n2.markerAnnotate(27799771, "markers_count", anonymousClass060.A03);
                                c0n2.markerAnnotate(27799771, "active_markers_count", anonymousClass060.A02);
                                c0n2.markerAnnotate(27799771, "lost_active_markers_count", anonymousClass060.A00);
                                c0n2.markerAnnotate(27799771, "max_concurrent_markers_count", anonymousClass060.A04);
                                c0n2.markerEnd(27799771, (short) 2);
                            }
                        }
                        c0n2.markerEnd(27794854, (short) 2);
                        try {
                            new File(file, "qpl_processed").createNewFile();
                        } catch (IOException unused) {
                        }
                    }
                }
                this.A03 = true;
            }
        } finally {
            lock.unlock();
        }
    }
}

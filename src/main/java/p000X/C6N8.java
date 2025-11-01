package p000X;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6N8 */
/* loaded from: classes4.dex */
public abstract class C6N8 {
    public static C155857Sj A00(AbstractC54000QlN abstractC54000QlN, List list, int i, int i2) {
        int i3;
        if (abstractC54000QlN == null || list == null) {
            return null;
        }
        C132756Mc c132756Mc = abstractC54000QlN.A03;
        C132756Mc[] c132756McArr = new C132756Mc[list.size()];
        Iterator it = list.iterator();
        C132756Mc c132756Mc2 = null;
        C132756Mc c132756Mc3 = null;
        C132756Mc c132756Mc4 = null;
        C132756Mc c132756Mc5 = null;
        C132756Mc c132756Mc6 = null;
        int i4 = 0;
        while (it.hasNext()) {
            C132756Mc c132756Mc7 = ((AbstractC54000QlN) it.next()).A03;
            int i5 = i4 + 1;
            c132756McArr[i4] = c132756Mc7;
            if (c132756Mc2 == null || c132756Mc2.A05 < c132756Mc7.A05) {
                c132756Mc2 = c132756Mc7;
            }
            if (c132756Mc3 == null || c132756Mc3.A05 > c132756Mc7.A05) {
                c132756Mc3 = c132756Mc7;
            }
            int i6 = c132756Mc7.A05;
            int i7 = c132756Mc.A05;
            if (i6 > i7 && (c132756Mc4 == null || c132756Mc4.A05 > i6)) {
                c132756Mc4 = c132756Mc7;
            }
            if (i6 < i7 && (c132756Mc5 == null || c132756Mc5.A05 < i6)) {
                c132756Mc5 = c132756Mc7;
            }
            if (i2 > 0 && (i3 = c132756Mc7.A0Q) < i2 && (c132756Mc6 == null || i3 > c132756Mc6.A0Q)) {
                c132756Mc6 = c132756Mc7;
            }
            i4 = i5;
        }
        if (c132756Mc4 == null) {
            c132756Mc4 = null;
        }
        if (c132756Mc5 == null) {
            c132756Mc5 = null;
        }
        if (c132756Mc6 == null) {
            c132756Mc6 = null;
        }
        list.size();
        C24750yX.A0G(c132756Mc, 1);
        C18O.A1P(c132756Mc2, 5, c132756Mc3);
        C155857Sj c155857Sj = new C155857Sj();
        c155857Sj.A01 = c132756Mc;
        c155857Sj.A07 = abstractC54000QlN;
        c155857Sj.A02 = c132756Mc4;
        c155857Sj.A05 = c132756Mc5;
        c155857Sj.A03 = c132756Mc2;
        c155857Sj.A04 = c132756Mc6;
        c155857Sj.A06 = c132756Mc3;
        c155857Sj.A00 = i;
        c155857Sj.A08 = c132756McArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c155857Sj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x00da A[Catch: Pjn -> 0x01f5, TryCatch #0 {Pjn -> 0x01f5, blocks: (B:203:0x0063, B:205:0x0072, B:206:0x0078, B:208:0x008c, B:220:0x00cc, B:223:0x00da, B:248:0x0142, B:250:0x0149, B:252:0x014d, B:254:0x0151, B:263:0x0162, B:267:0x016e, B:268:0x0172, B:270:0x0183, B:266:0x0169, B:274:0x018d, B:229:0x00f4, B:233:0x0110, B:247:0x0130, B:231:0x0105, B:232:0x010c, B:278:0x0198, B:280:0x019f, B:282:0x01b4, B:284:0x01b8, B:288:0x01c0, B:287:0x01bd, B:289:0x01c3, B:291:0x01c9, B:292:0x01df, B:294:0x01e8, B:210:0x0094, B:212:0x009c, B:215:0x00a7, B:217:0x00ad, B:218:0x00b4), top: B:325:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0198 A[Catch: Pjn -> 0x01f5, TryCatch #0 {Pjn -> 0x01f5, blocks: (B:203:0x0063, B:205:0x0072, B:206:0x0078, B:208:0x008c, B:220:0x00cc, B:223:0x00da, B:248:0x0142, B:250:0x0149, B:252:0x014d, B:254:0x0151, B:263:0x0162, B:267:0x016e, B:268:0x0172, B:270:0x0183, B:266:0x0169, B:274:0x018d, B:229:0x00f4, B:233:0x0110, B:247:0x0130, B:231:0x0105, B:232:0x010c, B:278:0x0198, B:280:0x019f, B:282:0x01b4, B:284:0x01b8, B:288:0x01c0, B:287:0x01bd, B:289:0x01c3, B:291:0x01c9, B:292:0x01df, B:294:0x01e8, B:210:0x0094, B:212:0x009c, B:215:0x00a7, B:217:0x00ad, B:218:0x00b4), top: B:325:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01c9 A[Catch: Pjn -> 0x01f5, TryCatch #0 {Pjn -> 0x01f5, blocks: (B:203:0x0063, B:205:0x0072, B:206:0x0078, B:208:0x008c, B:220:0x00cc, B:223:0x00da, B:248:0x0142, B:250:0x0149, B:252:0x014d, B:254:0x0151, B:263:0x0162, B:267:0x016e, B:268:0x0172, B:270:0x0183, B:266:0x0169, B:274:0x018d, B:229:0x00f4, B:233:0x0110, B:247:0x0130, B:231:0x0105, B:232:0x010c, B:278:0x0198, B:280:0x019f, B:282:0x01b4, B:284:0x01b8, B:288:0x01c0, B:287:0x01bd, B:289:0x01c3, B:291:0x01c9, B:292:0x01df, B:294:0x01e8, B:210:0x0094, B:212:0x009c, B:215:0x00a7, B:217:0x00ad, B:218:0x00b4), top: B:325:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x01e8 A[Catch: Pjn -> 0x01f5, TRY_LEAVE, TryCatch #0 {Pjn -> 0x01f5, blocks: (B:203:0x0063, B:205:0x0072, B:206:0x0078, B:208:0x008c, B:220:0x00cc, B:223:0x00da, B:248:0x0142, B:250:0x0149, B:252:0x014d, B:254:0x0151, B:263:0x0162, B:267:0x016e, B:268:0x0172, B:270:0x0183, B:266:0x0169, B:274:0x018d, B:229:0x00f4, B:233:0x0110, B:247:0x0130, B:231:0x0105, B:232:0x010c, B:278:0x0198, B:280:0x019f, B:282:0x01b4, B:284:0x01b8, B:288:0x01c0, B:287:0x01bd, B:289:0x01c3, B:291:0x01c9, B:292:0x01df, B:294:0x01e8, B:210:0x0094, B:212:0x009c, B:215:0x00a7, B:217:0x00ad, B:218:0x00b4), top: B:325:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0232 A[LOOP:6: B:310:0x0232->B:348:?, LOOP_START, PHI: r10
      0x0232: PHI (r10v1 int) = (r10v0 int), (r10v2 int) binds: [B:309:0x0230, B:348:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [X.7jZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7QL A01(Context context, C6KA c6ka, InterfaceC162847jU interfaceC162847jU, InterfaceC162897jZ interfaceC162897jZ, C6NL c6nl, boolean z, boolean z2, boolean z3, boolean z4) {
        int[] iArr;
        int[] iArr2;
        int length;
        Display defaultDisplay;
        Point point;
        ArrayList arrayListA0t;
        int size;
        ArrayList arrayListA0t2;
        int i;
        int i2;
        int size2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (c6nl == null || c6nl.A0P.size() < 1) {
            return null;
        }
        int i9 = 0;
        QOF qofA00 = C6NL.A00(c6nl, 0);
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (QXX qxx : qofA00.A03) {
            int i10 = qxx.A05;
            if (i10 == 1) {
                Iterator it = qxx.A0D.iterator();
                while (it.hasNext()) {
                    AbstractC93734aB.A1a(arrayListA0t4, it);
                }
            } else if (i10 == 2) {
                Iterator it2 = qxx.A0D.iterator();
                while (it2.hasNext()) {
                    AbstractC93734aB.A1a(arrayListA0t3, it2);
                }
            }
        }
        if (!arrayListA0t3.isEmpty() && !z && context != 0) {
            try {
                context = interfaceC162897jZ;
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                    point = new Point(-1, -1);
                } else {
                    point = new Point();
                    Display.Mode mode = defaultDisplay.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                }
                arrayListA0t = AnonymousClass001.A0t();
                size = arrayListA0t3.size();
                arrayListA0t2 = AnonymousClass001.A0t();
            } catch (C52280Pjn e) {
                context.logWarning(String.format("manifestId=%s, exception=%s", c6nl.A0J, e.toString()));
                iArr = null;
                iArr2 = null;
            }
            if ((AbstractC116625dy.A02(EnumC116615dx.A1b) && AbstractC116625dy.A02(EnumC116615dx.A1f)) || AbstractC116625dy.A02(EnumC116615dx.A1c)) {
                boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A1U);
                i = Integer.MAX_VALUE;
                while (i2 < size) {
                }
                if (i != Integer.MAX_VALUE) {
                }
                if (arrayListA0t.isEmpty()) {
                }
                size2 = arrayListA0t.size();
                iArr = new int[size2];
                while (i3 < size2) {
                }
                iArr2 = iArr;
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                if (z3) {
                }
                length = iArr2.length;
                if (length > 0) {
                }
                arrayListA0t3 = arrayListA0t5;
            } else {
                boolean z5 = AbstractC116625dy.A02(EnumC116615dx.A1g);
                boolean zA022 = AbstractC116625dy.A02(EnumC116615dx.A1U);
                i = Integer.MAX_VALUE;
                for (i2 = 0; i2 < size; i2++) {
                    C132756Mc c132756Mc = ((AbstractC54000QlN) arrayListA0t3.get(i2)).A03;
                    if (!"video/av01".equals(c132756Mc.A0b) || !z4) {
                        int iA00 = z5 ? C6KG.A00(context, c132756Mc, c6ka, interfaceC162847jU, false, z2) : zA022 ? AbstractC51447OtU.A00(context, c132756Mc, c6ka) : C6NR.A01(c132756Mc, c6ka, false);
                        if ((iA00 & 7) != 4) {
                            String str = "";
                            if (iA00 == 0) {
                                str = "FORMAT_UNSUPPORTED_TYPE";
                            } else if (iA00 == 1) {
                                str = "FORMAT_UNSUPPORTED_SUBTYPE";
                            } else if (iA00 == 2) {
                                str = "FORMAT_UNSUPPORTED_DRM";
                            } else if (iA00 == 3) {
                                str = "FORMAT_EXCEEDS_CAPABILITIES";
                            }
                            arrayListA0t2.add(String.format("rendererSupportsFormatResult=%s, Format=%s", str, c132756Mc.toString()));
                        }
                    }
                    AnonymousClass001.A1J(arrayListA0t, i2);
                    int i11 = c132756Mc.A0Q;
                    if (i11 > 0 && (i6 = c132756Mc.A0D) > 0 && (i7 = point.x) > 0 && (i8 = point.y) > 0) {
                        int i12 = i8;
                        if ((i11 > i6) == (i7 > i8)) {
                            i12 = i7;
                            i7 = i8;
                        }
                        if (i11 * i7 >= i6 * i12) {
                            i7 = ((r2 + i11) - 1) / i11;
                        } else {
                            i12 = ((r3 + i6) - 1) / i6;
                        }
                        Point point2 = new Point(i12, i7);
                        int i13 = i11 * i6;
                        if (i11 < ((int) (point2.x * 0.98f)) || i6 < ((int) (point2.y * 0.98f)) || i13 >= i) {
                            i13 = i;
                        }
                        i = i13;
                    }
                }
                if (i != Integer.MAX_VALUE) {
                    for (int size3 = arrayListA0t.size() - 1; size3 >= 0; size3--) {
                        C132756Mc c132756Mc2 = ((AbstractC54000QlN) arrayListA0t3.get(AnonymousClass001.A01(arrayListA0t.get(size3)))).A03;
                        int i14 = c132756Mc2.A0Q;
                        if (i14 == -1 || (i4 = c132756Mc2.A0D) == -1 || (i5 = i14 * i4) == -1 || i5 > i) {
                            arrayListA0t.remove(size3);
                        }
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    context.logWarning(String.format("manifestId=%s, errors=%s", c6nl.A0J, arrayListA0t2.toString()));
                }
                size2 = arrayListA0t.size();
                iArr = new int[size2];
                for (i3 = 0; i3 < size2; i3++) {
                    iArr[i3] = AnonymousClass001.A01(arrayListA0t.get(i3));
                }
                iArr2 = iArr;
                ArrayList arrayListA0t52 = AnonymousClass001.A0t();
                if (z3) {
                    if (iArr != null) {
                    }
                    arrayListA0t3 = arrayListA0t52;
                } else if (iArr == null || iArr.length == 0) {
                    iArr2 = new int[arrayListA0t3.size()];
                    for (int i15 = 0; i15 < arrayListA0t3.size(); i15++) {
                        iArr2[i15] = i15;
                    }
                }
                length = iArr2.length;
                if (length > 0) {
                    do {
                        arrayListA0t52.add(arrayListA0t3.get(iArr2[i9]));
                        i9++;
                    } while (i9 < length);
                }
                arrayListA0t3 = arrayListA0t52;
            }
        }
        if (arrayListA0t3.isEmpty()) {
            arrayListA0t3 = null;
        }
        if (arrayListA0t4.isEmpty()) {
            arrayListA0t4 = null;
        }
        if (arrayListA0t3 == null && arrayListA0t4 == null) {
            return null;
        }
        C7QL c7ql = new C7QL();
        c7ql.A01 = arrayListA0t3;
        c7ql.A00 = arrayListA0t4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7ql;
    }

    public static C6NL A02(Uri uri, C55504RjV c55504RjV, String str) throws C155187Mq, IOException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
            try {
                try {
                    C6NL c6nlCgQ = c55504RjV.CgQ(uri, byteArrayInputStream);
                    try {
                        byteArrayInputStream.close();
                        return c6nlCgQ;
                    } catch (IOException e) {
                        AbstractC93734aB.A1X("Failed to close manifest input stream", "DashManifestHelper2", e, new Object[0]);
                        return c6nlCgQ;
                    }
                } catch (C152217Ae | RuntimeException e2) {
                    e = e2;
                    AbstractC93734aB.A1X("Failed to parse manifest: %s", "DashManifestHelper2", e, new Object[]{uri});
                    String strA0u = uri == null ? "URL: Unknown" : AbstractC93744aC.A0u("URL: ", uri);
                    if (!(e instanceof C152217Ae)) {
                        e = new C152217Ae(null, e, 4, true);
                    }
                    throw new C155187Mq(strA0u, e);
                } catch (IOException e3) {
                    AbstractC93734aB.A1X("I/O Error when parsing manifest: %s", "DashManifestHelper2", e3, new Object[]{uri});
                    throw e3;
                }
            } finally {
            }
        } catch (C155187Mq e4) {
            throw e4;
        } catch (IOException unused) {
            return null;
        }
    }

    public static ArrayList A03(C6NL c6nl) {
        QOF qofA00;
        List<QXX> list;
        if (c6nl == null || c6nl.A0P.size() < 1 || (qofA00 = C6NL.A00(c6nl, 0)) == null || (list = qofA00.A03) == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (QXX qxx : list) {
            if (qxx.A05 == 3) {
                arrayListA0t.add(qxx);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            List list2 = ((QXX) it.next()).A0D;
            if (list2 != null && !list2.isEmpty()) {
                arrayListA0t2.add(list2.get(0));
            }
        }
        return arrayListA0t2;
    }

    public static long[] A04(C6NL c6nl) {
        long[] jArr = {-1, -1, -1};
        if (c6nl != null) {
            try {
                int size = c6nl.A0P.size();
                if (size != 0) {
                    QOF qofA00 = C6NL.A00(c6nl, 0);
                    QOF qofA002 = C6NL.A00(c6nl, size - 1);
                    int iA00 = qofA00.A00(2);
                    int iA002 = qofA002.A00(2);
                    if (iA00 >= 0 && iA002 >= 0) {
                        List list = qofA00.A03;
                        if (!((QXX) list.get(iA00)).A0D.isEmpty()) {
                            List list2 = qofA002.A03;
                            if (!((QXX) list2.get(iA002)).A0D.isEmpty()) {
                                AbstractC54000QlN abstractC54000QlN = (AbstractC54000QlN) ((QXX) list.get(iA00)).A0D.get(0);
                                AbstractC54000QlN abstractC54000QlN2 = (AbstractC54000QlN) ((QXX) list2.get(iA002)).A0D.get(0);
                                if ((abstractC54000QlN instanceof PM9) && (abstractC54000QlN2 instanceof PM9)) {
                                    PM9 pm9 = (PM9) abstractC54000QlN;
                                    PM9 pm92 = (PM9) abstractC54000QlN2;
                                    long j = pm9.A00.A05;
                                    long jBCc = (pm92.BCc(c6nl.A02(size - 1)) + j) - 1;
                                    return new long[]{pm9.BJk(j) / 1000, (pm92.BJk(jBCc) + pm92.Akt(jBCc, -9223372036854775807L)) / 1000, (jBCc - j) + 1};
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Log.e("DashManifestHelper2", "Could not get segment range from manifest", e);
                return jArr;
            }
        }
        return jArr;
    }
}

package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.QoB */
/* loaded from: classes10.dex */
public abstract class AbstractC54082QoB {
    /* JADX WARN: Removed duplicated region for block: B:54:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(C53733QZw c53733QZw, InterfaceC56077RvR interfaceC56077RvR, C53778Qax c53778Qax, boolean z) {
        boolean z2;
        ArrayList arrayListA0v = AnonymousClass001.A0v(c53778Qax.A06);
        ArrayList arrayListA0v2 = AnonymousClass001.A0v(c53778Qax.A05);
        if (!arrayListA0v.isEmpty()) {
            z2 = arrayListA0v2.isEmpty();
        }
        AbstractC54086QoK.A09(z2, "only timeline speed or pts mutator may be populated.");
        Iterator itA00 = C53778Qax.A00(c53778Qax);
        long jA01 = 0;
        while (itA00.hasNext()) {
            jA01 += A01(c53733QZw, interfaceC56077RvR, AbstractC50863Ofy.A0W(itA00), z);
        }
        Iterator it = arrayListA0v.iterator();
        long j = 0;
        long jAbs = 0;
        while (it.hasNext()) {
            C52850PuV c52850PuV = (C52850PuV) it.next();
            C51764P1g c51764P1g = c52850PuV.A01;
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            long jA02 = c51764P1g.A02(timeUnit);
            long jA012 = c51764P1g.A01(timeUnit);
            float f = c52850PuV.A00;
            if (jA02 < 0) {
                jA02 = 0;
            }
            if (jA012 <= 0) {
                jA012 = jA01;
            }
            long j2 = jA012 - jA02;
            j += j2;
            jAbs += (long) (j2 / Math.abs(f));
        }
        if (arrayListA0v.isEmpty()) {
            Iterator it2 = arrayListA0v2.iterator();
            j = 0;
            jAbs = 0;
            while (it2.hasNext()) {
                InterfaceC55941Rss interfaceC55941Rss = (InterfaceC55941Rss) it2.next();
                C51764P1g c51764P1gBEy = interfaceC55941Rss.BEy();
                TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
                long jA022 = c51764P1gBEy.A02(timeUnit2);
                long jA013 = c51764P1gBEy.A01(timeUnit2);
                long j3 = (jA022 < 0 || jA013 < 0) ? -1L : jA013 - jA022;
                C51764P1g c51764P1gBHy = interfaceC55941Rss.BHy();
                long jA023 = c51764P1gBHy.A02(timeUnit2);
                long jA014 = c51764P1gBHy.A01(timeUnit2);
                long j4 = (jA023 < 0 || jA014 < 0) ? -1L : jA014 - jA023;
                AbstractC54086QoK.A09(C18O.A1S((j3 > 0L ? 1 : (j3 == 0L ? 0 : -1))), "invalid source time range for pts mutator. start and end time must be explicitly set for retargeting.");
                AbstractC54086QoK.A09(C18O.A1S((j4 > 0L ? 1 : (j4 == 0L ? 0 : -1))), "invalid target time range for pts mutator. . start and end time must be explicitly set for retargeting.");
                j += j3;
                jAbs += j4;
            }
        }
        return (jA01 - j) + jAbs;
    }

    public static final long A01(C53733QZw c53733QZw, InterfaceC56077RvR interfaceC56077RvR, C52891PvD c52891PvD, boolean z) throws IOException {
        PeT peT;
        File file;
        if (!c52891PvD.A02() && (peT = c52891PvD.A04.A00) != PeT.A02 && peT != PeT.A04) {
            if (c52891PvD.A03(z)) {
                long j = c52891PvD.A02;
                if (j > 0 || (file = c52891PvD.A04.A01) == null) {
                    return j;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        C54016Qlv c54016Qlv = new C54016Qlv();
                        c54016Qlv.A01 = fileInputStream;
                        c54016Qlv.A02 = null;
                        c54016Qlv.A06 = new byte[256];
                        c54016Qlv.A03 = AnonymousClass001.A0t();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54016Qlv.A04();
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        if (!c54016Qlv.A04) {
                            throw AnonymousClass001.A0P("getFrameCount called before extract");
                        }
                        List list = c54016Qlv.A03;
                        int size = list.size();
                        int i = 0;
                        int i2 = 0;
                        while (i < size) {
                            if (!c54016Qlv.A04) {
                                throw AnonymousClass001.A0P("getFrameDurationMs called before extract");
                            }
                            i2 += i >= list.size() ? 1 : ((int[]) list.get(i))[1];
                            i++;
                        }
                        return timeUnit.toMicros(i2);
                    } finally {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else if (!c52891PvD.A04(z)) {
                C52857Pud c52857Pud = c52891PvD.A04;
                File file2 = c52857Pud.A01;
                URL url = c52857Pud.A02;
                C51764P1g c51764P1g = c52891PvD.A03;
                TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
                long jA02 = c51764P1g.A02(timeUnit2);
                long jA01 = c51764P1g.A01(timeUnit2);
                if (jA02 < 0) {
                    jA02 = 0;
                }
                if (jA01 <= 0) {
                    if (c53733QZw == null) {
                        if (url != null) {
                            try {
                                if (interfaceC56077RvR == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c53733QZw = interfaceC56077RvR.AT3(url);
                                if (c53733QZw == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                            } catch (IllegalArgumentException unused2) {
                                throw AnonymousClass001.A0L(C18N.A0x(Locale.US, "mediaMetadataExtractor.extractMediaMetadata IllegalArgumentException. url: %s", AbstractC44811L6q.A1a(url.toString(), 1)));
                            }
                        } else {
                            try {
                                if (file2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (interfaceC56077RvR == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c53733QZw = InterfaceC56077RvR.A00(interfaceC56077RvR, file2);
                            } catch (IllegalArgumentException unused3) {
                                if (file2 == null) {
                                    throw AnonymousClass001.A0L("mediaMetadataExtractor.extractMediaMetadata IllegalArgumentException. exists: sourceFile is NULL");
                                }
                                Locale locale = Locale.US;
                                Boolean boolValueOf = Boolean.valueOf(file2.exists());
                                Boolean boolValueOf2 = Boolean.valueOf(file2.canRead());
                                String path = file2.getPath();
                                if (path == null) {
                                    path = "";
                                }
                                String canonicalPath = file2.getCanonicalPath();
                                throw AnonymousClass001.A0L(C18N.A0x(locale, "mediaMetadataExtractor.extractMediaMetadata IllegalArgumentException. exists: %b, canRead: %b, path: %s, canonicalPath: %s", Arrays.copyOf(new Object[]{boolValueOf, boolValueOf2, path, canonicalPath != null ? canonicalPath : ""}, 4)));
                            }
                        }
                    }
                    jA01 = TimeUnit.MILLISECONDS.toMicros(c53733QZw.A07);
                }
                return jA01 - jA02;
            }
        }
        return c52891PvD.A02;
    }

    public static final long A02(InterfaceC56077RvR interfaceC56077RvR, PfR pfR, C54044Qmv c54044Qmv) throws IOException {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        int size = mapA0E != null ? mapA0E.size() : 0;
        long jMax = -1;
        for (int i = 0; i < size; i++) {
            if (c54044Qmv.A07(pfR, i) == null) {
                throw C18O.A0P("No track available for track type ", pfR.name());
            }
            try {
                jMax = (long) Math.max(jMax, r4.A00 + A00(null, interfaceC56077RvR, r4, false));
            } catch (IOException | IllegalArgumentException e) {
                throw e;
            }
        }
        return jMax;
    }

    public static final long A03(InterfaceC56077RvR interfaceC56077RvR, PfR pfR, C54044Qmv c54044Qmv, boolean z) throws IOException {
        C24750yX.A0G(c54044Qmv, 0);
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        int size = mapA0E != null ? mapA0E.size() : 0;
        long jMax = -1;
        for (int i = 0; i < size; i++) {
            if (c54044Qmv.A07(pfR, i) == null) {
                throw C18O.A0P("No track available for track type ", pfR.name());
            }
            try {
                jMax = (long) Math.max(jMax, r2.A00 + A00(null, interfaceC56077RvR, r2, z));
            } catch (IOException | IllegalArgumentException e) {
                throw e;
            }
        }
        return jMax;
    }

    public static final long A04(PfR pfR, C54044Qmv c54044Qmv, HashMap map) throws IOException {
        C53733QZw c53733QZw;
        long jA00;
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        int size = mapA0E != null ? mapA0E.size() : 0;
        long jMax = -1;
        for (int i = 0; i < size; i++) {
            C53778Qax c53778QaxA07 = c54044Qmv.A07(pfR, i);
            if (c53778QaxA07 == null) {
                throw C18O.A0P("No track available for track type ", pfR.name());
            }
            if (map != null) {
                try {
                    List list = (List) AbstractC50863Ofy.A0o(map, i);
                    if (list == null || (c53733QZw = (C53733QZw) AbstractC12100Xa.A0V(list)) == null) {
                        throw AbstractC50864Ofz.A0m("No media metadata found for trackIndex:", i);
                    }
                    jA00 = A00(c53733QZw, null, c53778QaxA07, true);
                } catch (IOException | IllegalArgumentException e) {
                    throw e;
                }
            } else {
                jA00 = A00(null, null, c53778QaxA07, true);
            }
            jMax = (long) Math.max(jMax, c53778QaxA07.A00 + jA00);
        }
        return jMax;
    }

    public static final ArrayList A05(PfR pfR, C54044Qmv c54044Qmv) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null) {
            int size = mapA0E.size();
            for (int i = 0; i < size; i++) {
                List listA0F = c54044Qmv.A0F(pfR, i);
                if (listA0F != null) {
                    arrayListA0t.addAll(listA0F);
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            File file = AbstractC50863Ofy.A0W(it).A04.A01;
            if (file != null) {
                arrayListA0t2.add(file.getCanonicalPath());
            }
        }
        return arrayListA0t2;
    }

    public static final ArrayList A06(PfR pfR, C54044Qmv c54044Qmv) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(mapA0E.values());
        C0VB.A02(arrayListA0v, new RX9((Function2) C55368Rgh.A00, 5));
        return arrayListA0v;
    }

    public static final boolean A07(C53733QZw c53733QZw) {
        AbstractMap abstractMapA10;
        C24750yX.A0G(c53733QZw, 0);
        HashMap map = c53733QZw.A0K;
        if (map != null && (abstractMapA10 = AbstractC50863Ofy.A10(PfR.A02, map)) != null) {
            Iterator itA11 = AnonymousClass001.A11(abstractMapA10);
            while (itA11.hasNext()) {
                Iterator itA10 = AbstractC22353AkE.A10(C18N.A0o(itA11));
                while (itA10.hasNext()) {
                    if (((C53733QZw) itA10.next()).A0M) {
                        return true;
                    }
                }
            }
        }
        return c53733QZw.A0M;
    }

    public static final boolean A08(C53733QZw c53733QZw, C54044Qmv c54044Qmv, int[] iArr) {
        AbstractMap abstractMapA10;
        if (c53733QZw != null) {
            if (iArr == null || iArr.length == 0) {
                iArr = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArr[0] = 7;
                iArr[1] = 6;
            }
            for (int i : iArr) {
                if (c54044Qmv != null) {
                    HashMap map = c53733QZw.A0K;
                    if (map != null && (abstractMapA10 = AbstractC50863Ofy.A10(PfR.A05, map)) != null) {
                        Iterator itA11 = AnonymousClass001.A11(abstractMapA10);
                        while (itA11.hasNext()) {
                            Iterator itA10 = AbstractC22353AkE.A10(C18N.A0o(itA11));
                            while (itA10.hasNext()) {
                                if (((C53733QZw) itA10.next()).A02 != i) {
                                    break;
                                }
                            }
                        }
                        return true;
                    }
                } else {
                    if (c53733QZw.A02 == i) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A09(InterfaceC56077RvR interfaceC56077RvR, PfR pfR, C54044Qmv c54044Qmv) {
        Iterator itA0z = C18N.A0z(A06(pfR, c54044Qmv));
        long jA00 = -1;
        while (itA0z.hasNext()) {
            C53778Qax c53778Qax = (C53778Qax) C18N.A0o(itA0z);
            if (jA00 != -1) {
                long j = c53778Qax.A00;
                if (jA00 < j) {
                    return true;
                }
                jA00 = j + A00(null, interfaceC56077RvR, c53778Qax, false);
            } else {
                if (c53778Qax.A00 > 0) {
                    return true;
                }
                jA00 = A00(null, interfaceC56077RvR, c53778Qax, false);
            }
        }
        return false;
    }

    public static final boolean A0A(PfR pfR, C54044Qmv c54044Qmv) {
        if (c54044Qmv != null) {
            Iterator itA10 = AnonymousClass001.A10(c54044Qmv.A0C(pfR));
            while (itA10.hasNext()) {
                Iterator itA102 = AbstractC22353AkE.A10(C18P.A0g(itA10));
                while (itA102.hasNext()) {
                    if (C53906QiN.A00(itA102).A05()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean A0B(C54044Qmv c54044Qmv) {
        PfR pfR = PfR.A02;
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        return !c54044Qmv.A0C(pfR).isEmpty() || (mapA0E != null && mapA0E.size() > 1);
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Handler;
import android.os.LocaleList;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72493Uu implements InterfaceC76513fS {
    public static final long A0F = TimeUnit.SECONDS.toMillis(1);
    public Context A00;
    public Handler A01;
    public C68513Ak A02;
    public InterfaceC76063eR A03;
    public C3JD A04;
    public C3JD A05;
    public C70303Ki A06;
    public InterfaceC75463d6 A07;
    public C60672p3 A08;
    public File A09;
    public Set A0A;
    public Set A0B;
    public Executor A0C;
    public AtomicBoolean A0D;
    public AtomicReference A0E;

    private final AnonymousClass416 A00(int i) {
        C37H c37hA01;
        synchronized (this) {
            C3LD c3ld = (C3LD) this.A0E.get();
            if (c3ld == null) {
                c37hA01 = null;
            } else {
                C37H c37h = (C37H) c3ld;
                int i2 = c37h.A00;
                long j = c37h.A03;
                long j2 = c37h.A04;
                ArrayList arrayListA02 = c3ld.A02();
                List list = c37h.A07;
                c37hA01 = C3LD.A01(arrayListA02, list != null ? AnonymousClass001.A0v(list) : AnonymousClass001.A0t(), i2, 6, i, j, j2);
            }
            AtomicReference atomicReference = this.A0E;
            while (!C1GT.A00(atomicReference, c3ld, c37hA01) && atomicReference.get() == c3ld) {
            }
        }
        M81 m81 = new M81(i);
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0C(m81);
        return anonymousClass416;
    }

    private final C3CY A01() throws XmlPullParserException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        try {
            Context context = this.A00;
            C3CY c3cyA02 = this.A08.A02(((PackageItemInfo) context.getPackageManager().getPackageInfo(context.getPackageName(), 128).applicationInfo).metaData);
            if (c3cyA02 != null) {
                return c3cyA02;
            }
            throw AnonymousClass001.A0P("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalStateException("App is not found in PackageManager", e);
        }
    }

    public static final void A02(C72493Uu c72493Uu, Integer num, Long l, Long l2, List list, List list2, int i, int i2) {
        List listA0v = list2;
        List listA02 = list;
        synchronized (c72493Uu) {
            C3LD c3ld = (C3LD) c72493Uu.A0E.get();
            C3LD c3ldA01 = c3ld == null ? C3LD.A01(AnonymousClass001.A0t(), AnonymousClass001.A0t(), 0, 0, 0, 0L, 0L) : c3ld;
            int iIntValue = num == null ? ((C37H) c3ldA01).A00 : num.intValue();
            long jLongValue = l == null ? ((C37H) c3ldA01).A03 : l.longValue();
            long jLongValue2 = l2 == null ? ((C37H) c3ldA01).A04 : l2.longValue();
            if (list == null) {
                listA02 = c3ldA01.A02();
            }
            if (list2 == null) {
                List list3 = ((C37H) c3ldA01).A07;
                listA0v = list3 != null ? AnonymousClass001.A0v(list3) : AnonymousClass001.A0t();
            }
            C37H c37hA01 = C3LD.A01(listA02, listA0v, iIntValue, i, i2, jLongValue, jLongValue2);
            AtomicReference atomicReference = c72493Uu.A0E;
            while (!C1GT.A00(atomicReference, c3ld, c37hA01)) {
                if (atomicReference.get() != c3ld) {
                    return;
                }
            }
            Handler handler = c72493Uu.A01;
            C3W0 c3w0 = new C3W0();
            c3w0.A01 = c72493Uu;
            c3w0.A00 = c37hA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handler.post(c3w0);
        }
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 AE9(int i) {
        int i2;
        try {
            synchronized (this) {
                C3LD c3ld = (C3LD) this.A0E.get();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c3ld != null) {
                    try {
                        C37H c37h = (C37H) c3ld;
                        if (i == c37h.A00 && ((i2 = c37h.A01) == 1 || i2 == 2 || i2 == 8 || i2 == 9 || i2 == 7)) {
                            int i3 = c37h.A02;
                            long j = c37h.A03;
                            long j2 = c37h.A04;
                            ArrayList arrayListA02 = c3ld.A02();
                            List list = c37h.A07;
                            C37H c37hA01 = C3LD.A01(arrayListA02, list != null ? AnonymousClass001.A0v(list) : AnonymousClass001.A0t(), i, 7, i3, j, j2);
                            AtomicReference atomicReference = this.A0E;
                            while (true) {
                                if (C1GT.A00(atomicReference, c3ld, c37hA01)) {
                                    Handler handler = this.A01;
                                    C3W0 c3w0 = new C3W0();
                                    c3w0.A01 = this;
                                    c3w0.A00 = c37hA01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    handler.post(c3w0);
                                    break;
                                }
                                if (atomicReference.get() != c3ld) {
                                    break;
                                }
                            }
                            AnonymousClass416 anonymousClass416 = new AnonymousClass416();
                            anonymousClass416.A0D(null);
                            return anonymousClass416;
                        }
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new OKP("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", e2);
                    }
                }
                throw new M81(-3);
            }
        } catch (OKP e3) {
            Exception excA01 = e3.A01();
            AnonymousClass416 anonymousClass4162 = new AnonymousClass416();
            anonymousClass4162.A0C(excA01);
            return anonymousClass4162;
        }
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 ANR(List list) {
        M81 m81 = new M81(-5);
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0C(m81);
        return anonymousClass416;
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 ANS(List list) {
        M81 m81 = new M81(-5);
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0C(m81);
        return anonymousClass416;
    }

    @Override // p000X.InterfaceC76513fS
    public final Set Atn() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(this.A08.A03());
        hashSetA0x.addAll(this.A0A);
        return hashSetA0x;
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 BDP() {
        Object obj = this.A0E.get();
        List listSingletonList = obj != null ? Collections.singletonList(obj) : Collections.emptyList();
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0D(listSingletonList);
        return anonymousClass416;
    }

    @Override // p000X.InterfaceC76513fS
    public final void CmQ(InterfaceC76733fw interfaceC76733fw) {
        C3JD c3jd = this.A05;
        synchronized (c3jd) {
            c3jd.A00.add(interfaceC76733fw);
        }
    }

    @Override // p000X.InterfaceC76513fS
    public final boolean DBx(Activity activity, C3LD c3ld) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230 A[PHI: r0
      0x0230: PHI (r0v36 java.lang.Number) = (r0v31 java.lang.Number), (r0v43 java.lang.Number) binds: [B:85:0x021e, B:83:0x0210] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC76513fS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnonymousClass416 DCG(C68643Cd c68643Cd) {
        int i;
        int iIntValue;
        try {
            synchronized (this) {
                C3LD c3ld = (C3LD) this.A0E.get();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c3ld != null) {
                    try {
                        C37H c37h = (C37H) c3ld;
                        int i2 = c37h.A01;
                        if (i2 != 0 && i2 != 5 && i2 != 6 && i2 != 7) {
                            throw new M81(-1);
                        }
                        i = c37h.A00 + 1;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new OKP("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", e2);
                    }
                } else {
                    i = 1;
                }
                C37H c37hA01 = C3LD.A01(c68643Cd.A00, AnonymousClass001.A0t(), i, 1, 0, 0L, 0L);
                AtomicReference atomicReference = this.A0E;
                while (!C1GT.A00(atomicReference, c3ld, c37hA01)) {
                    if (atomicReference.get() != c3ld) {
                        return A00(-100);
                    }
                }
                int i3 = c37hA01.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                List<Locale> list = c68643Cd.A01;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA0t.add(((Locale) it.next()).getLanguage());
                }
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                File[] fileArrListFiles = this.A09.listFiles(C72603Vg.A00);
                if (fileArrListFiles != null) {
                    long length = 0;
                    for (File file : fileArrListFiles) {
                        String strA00 = C3Em.A00(file);
                        String str = strA00.split("\\.config\\.", 2)[0];
                        hashSetA0x.add(strA00);
                        if (c68643Cd.A00.contains(str)) {
                            String str2 = strA00.split("\\.config\\.", 2)[0];
                            LocaleList locales = this.A02.A00.getResources().getConfiguration().getLocales();
                            ArrayList arrayListA0u = AnonymousClass001.A0u(locales.size());
                            for (int i4 = 0; i4 < locales.size(); i4++) {
                                Locale locale = locales.get(i4);
                                arrayListA0u.add(String.valueOf(locale.getLanguage()).concat(locale.getCountry().isEmpty() ? "" : "_".concat(String.valueOf(locale.getCountry()))));
                            }
                            HashSet hashSetA0y = C18N.A0y(arrayListA0u);
                            HashMap mapA00 = A01().A00(Arrays.asList(str2));
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            Iterator itA11 = AnonymousClass001.A11(mapA00);
                            while (itA11.hasNext()) {
                                hashSetA0x2.addAll((Collection) itA11.next());
                            }
                            HashSet hashSetA0x3 = AnonymousClass001.A0x();
                            Iterator it2 = hashSetA0y.iterator();
                            while (it2.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it2);
                                if (strA0h.contains("_")) {
                                    strA0h = strA0h.split("_", -1)[0];
                                }
                                hashSetA0x3.add(strA0h);
                            }
                            hashSetA0x3.addAll(this.A0B);
                            hashSetA0x3.addAll(arrayListA0t);
                            HashSet hashSetA0x4 = AnonymousClass001.A0x();
                            Iterator itA10 = AnonymousClass001.A10(mapA00);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                if (hashSetA0x3.contains(entryA13.getKey())) {
                                    hashSetA0x4.addAll((Collection) entryA13.getValue());
                                }
                            }
                            if (!hashSetA0x2.contains(strA00) || hashSetA0x4.contains(strA00)) {
                                length += file.length();
                                arrayListA0t2.add(file);
                                break;
                            }
                            ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0A);
                            arrayListA0v.addAll(Arrays.asList("", "base"));
                            HashMap mapA002 = A01().A00(arrayListA0v);
                            for (Locale locale2 : list) {
                                if (mapA002.containsKey(locale2.getLanguage()) && ((Set) mapA002.get(locale2.getLanguage())).contains(strA00)) {
                                    length += file.length();
                                    arrayListA0t2.add(file);
                                    break;
                                    break;
                                }
                            }
                        }
                    }
                    hashSetA0x.toString();
                    List list2 = c68643Cd.A00;
                    String.valueOf(list2);
                    if (list2.size() == 1) {
                        Number numberA0m = C18N.A0m(list2.get(0), ((C37J) ((AbstractC69313Fg) this.A03.DNX())).A01);
                        if (numberA0m == null) {
                            numberA0m = ((C37J) ((AbstractC69313Fg) this.A03.DNX())).A00;
                            if (numberA0m != null) {
                                iIntValue = numberA0m.intValue();
                            } else {
                                if (hashSetA0x.containsAll(C18N.A0y(list2))) {
                                    Long lValueOf = Long.valueOf(length);
                                    Integer numValueOf = Integer.valueOf(i3);
                                    A02(this, numValueOf, 0L, lValueOf, list2, arrayListA0t, 1, 0);
                                    Executor executor = this.A0C;
                                    C3W1 c3w1 = new C3W1();
                                    c3w1.A00 = this;
                                    c3w1.A01 = arrayListA0t2;
                                    c3w1.A02 = arrayListA0t;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    executor.execute(c3w1);
                                    AnonymousClass416 anonymousClass416 = new AnonymousClass416();
                                    anonymousClass416.A0D(numValueOf);
                                    return anonymousClass416;
                                }
                                iIntValue = -2;
                            }
                        }
                    }
                } else {
                    Log.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
                    iIntValue = -5;
                }
                return A00(iIntValue);
            }
        } catch (OKP e3) {
            return A00(((C682739i) e3.A01()).mStatus.A00);
        }
    }
}

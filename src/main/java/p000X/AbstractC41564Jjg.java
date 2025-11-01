package p000X;

import android.util.SparseArray;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;

/* renamed from: X.Jjg */
/* loaded from: classes8.dex */
public abstract class AbstractC41564Jjg {
    public static final SparseArray A00;
    public static final int[] A05;
    public static final AccelerateInterpolator A02 = new AccelerateInterpolator();
    public static final AccelerateDecelerateInterpolator A01 = new AccelerateDecelerateInterpolator();
    public static final DecelerateInterpolator A03 = new DecelerateInterpolator();
    public static final LinearInterpolator A04 = new LinearInterpolator();

    static {
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        AnonymousClass488 anonymousClass488 = C2IU.A07;
        AnonymousClass488 anonymousClass4882 = C2IU.A08;
        AnonymousClass488 anonymousClass4883 = C2IU.A06;
        AnonymousClass488 anonymousClass4884 = C2IU.A01;
        sparseArrayA0f.put(61, new AnonymousClass488[]{anonymousClass488, anonymousClass4882, anonymousClass4883, anonymousClass4884});
        sparseArrayA0f.put(62, new AnonymousClass488[]{anonymousClass4884});
        sparseArrayA0f.put(63, new AnonymousClass488[]{anonymousClass488, anonymousClass4882});
        sparseArrayA0f.put(65, new AnonymousClass488[]{anonymousClass4883});
        sparseArrayA0f.put(66, new AnonymousClass488[]{anonymousClass488});
        sparseArrayA0f.put(67, new AnonymousClass488[]{anonymousClass4882});
        sparseArrayA0f.put(69, new AnonymousClass488[]{C2IU.A00});
        A00 = sparseArrayA0f;
        A05 = new int[]{61, 62, 63, 65, 66, 67, 69};
    }

    /* JADX WARN: Code restructure failed: missing block: B:405:0x0288, code lost:
    
        if (r1 == 11) goto L406;
     */
    /* JADX WARN: Removed duplicated region for block: B:380:0x023f A[PHI: r2 r4
      0x023f: PHI (r2v18 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x023f: PHI (r4v13 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0242 A[PHI: r2 r4
      0x0242: PHI (r2v16 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0242: PHI (r4v11 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0245 A[PHI: r2 r4
      0x0245: PHI (r2v15 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0245: PHI (r4v10 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0248 A[PHI: r2 r4
      0x0248: PHI (r2v14 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0248: PHI (r4v9 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x024b A[PHI: r2 r4
      0x024b: PHI (r2v13 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r4v8 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x024e A[PHI: r2 r4
      0x024e: PHI (r2v12 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r4v7 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0251 A[PHI: r2 r4
      0x0251: PHI (r2v11 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0251: PHI (r4v6 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0254 A[PHI: r2 r4
      0x0254: PHI (r2v10 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0254: PHI (r4v5 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0257 A[PHI: r2 r4
      0x0257: PHI (r2v9 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r4v4 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x025a A[PHI: r2 r4
      0x025a: PHI (r2v8 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x025a: PHI (r4v3 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x025d A[PHI: r2 r4
      0x025d: PHI (r2v7 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r4v2 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0260 A[PHI: r2 r4
      0x0260: PHI (r2v6 X.2Rw) = (r2v5 X.2Rw), (r2v23 X.2Rw) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]
      0x0260: PHI (r4v1 int) = (r4v0 int), (r4v18 int) binds: [B:378:0x023b, B:342:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x028c A[PHI: r1 r2 r4
      0x028c: PHI (r1v27 android.view.animation.Interpolator) = 
      (r1v12 android.view.animation.Interpolator)
      (r1v13 android.view.animation.Interpolator)
      (r1v14 android.view.animation.Interpolator)
      (r1v15 android.view.animation.Interpolator)
      (r1v16 android.view.animation.Interpolator)
      (r1v32 android.view.animation.Interpolator)
     binds: [B:392:0x0262, B:399:0x027c, B:411:0x0297, B:410:0x0294, B:406:0x028a, B:267:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x028c: PHI (r2v26 X.2Rw) = (r2v17 X.2Rw), (r2v19 X.2Rw), (r2v20 X.2Rw), (r2v21 X.2Rw), (r2v22 X.2Rw), (r2v28 X.2Rw) binds: [B:392:0x0262, B:399:0x027c, B:411:0x0297, B:410:0x0294, B:406:0x028a, B:267:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x028c: PHI (r4v22 int) = (r4v12 int), (r4v14 int), (r4v15 int), (r4v16 int), (r4v17 int), (r4v23 int) binds: [B:392:0x0262, B:399:0x027c, B:411:0x0297, B:410:0x0294, B:406:0x028a, B:267:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC51872Rq A00(L02 l02, C118825ig c118825ig, String str, boolean z) {
        C51932Rw c51932RwA02;
        int i;
        float fAp7;
        Integer num;
        EnumC39907Iwq enumC39907Iwq;
        Interpolator interpolator;
        int length;
        int length2;
        int length3;
        AnonymousClass488 anonymousClass488;
        EnumC39907Iwq enumC39907Iwq2;
        Interpolator interpolator2;
        int length4;
        C2S0 c2s0;
        EnumC39907Iwq enumC39907Iwq3;
        if (l02 == null) {
            return null;
        }
        int i2 = 0;
        switch (l02.BGX()) {
            case 50142:
                List listAeZ = l02.AeZ(32);
                AbstractC51872Rq[] abstractC51872RqArr = new AbstractC51872Rq[listAeZ.size()];
                while (i2 < listAeZ.size()) {
                    abstractC51872RqArr[i2] = A00(AbstractC36435HSq.A15(listAeZ, i2), c118825ig, str, z);
                    i2++;
                }
                return new C123295rH(abstractC51872RqArr);
            case 50143:
                List listAeZ2 = l02.AeZ(32);
                AbstractC51872Rq[] abstractC51872RqArr2 = new AbstractC51872Rq[listAeZ2.size()];
                while (i2 < listAeZ2.size()) {
                    abstractC51872RqArr2[i2] = A00(AbstractC36435HSq.A15(listAeZ2, i2), c118825ig, str, z);
                    i2++;
                }
                return new C56568SHz(abstractC51872RqArr2);
            case 50449:
                AbstractC36939Hfp.A00(c118825ig);
                c51932RwA02 = AbstractC51872Rq.A02(str);
                i = l02.getInt(38, MapboxConstants.ANIMATION_DURATION);
                char cCharAt = 0;
                try {
                    cCharAt = l02.BGC(35, "x").charAt(0);
                } catch (Exception unused) {
                }
                AnonymousClass488 anonymousClass4882 = cCharAt == 'x' ? C2IU.A07 : C2IU.A08;
                if (l02.getBoolean(41, false)) {
                    fAp7 = l02.Ap7(36, 0.0f) * (-100.0f);
                    num = cCharAt == 'x' ? C0RG.A0C : C0RG.A0N;
                } else {
                    fAp7 = -L02.A00(l02, 0.0f, 36);
                    num = C0RG.A01;
                }
                C125505vU c125505vU = new C125505vU(num, fAp7);
                c51932RwA02.A03(anonymousClass4882);
                if (z) {
                    c51932RwA02.A04(c125505vU);
                } else {
                    c51932RwA02.A05(c125505vU);
                }
                String string = l02.getString(43);
                if (string == null) {
                    try {
                        int length5 = l02.BGC(42, "ease-in").length();
                        if (length5 != 6) {
                            if (length5 != 7) {
                                if (length5 != 8) {
                                    break;
                                }
                                interpolator = A03;
                                c2s0 = new C2S0(interpolator, i);
                                c51932RwA02.A02 = c2s0;
                                return c51932RwA02;
                            }
                            interpolator = A02;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        }
                        interpolator = A04;
                        c2s0 = new C2S0(interpolator, i);
                        c51932RwA02.A02 = c2s0;
                        return c51932RwA02;
                    } catch (Exception unused2) {
                        break;
                    }
                } else {
                    switch (string.hashCode()) {
                        case -1094383845:
                            enumC39907Iwq = EnumC39907Iwq.A0A;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case -373408312:
                            enumC39907Iwq = EnumC39907Iwq.A06;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 46187548:
                            enumC39907Iwq = EnumC39907Iwq.A0D;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 433845240:
                            enumC39907Iwq = EnumC39907Iwq.A0B;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 679495104:
                            enumC39907Iwq = EnumC39907Iwq.A09;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 700483124:
                            enumC39907Iwq = EnumC39907Iwq.A03;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 992427359:
                            enumC39907Iwq = EnumC39907Iwq.A02;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1017723090:
                            enumC39907Iwq = EnumC39907Iwq.A04;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1309250283:
                            enumC39907Iwq = EnumC39907Iwq.A07;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1484650785:
                            enumC39907Iwq = EnumC39907Iwq.A05;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1941152375:
                            enumC39907Iwq = EnumC39907Iwq.A0C;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1961581651:
                            enumC39907Iwq = EnumC39907Iwq.A08;
                            interpolator = enumC39907Iwq.value;
                            c2s0 = new C2S0(interpolator, i);
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        default:
                            throw AnonymousClass001.A0L("Unsupported FDS timing function");
                    }
                }
            case 50555:
                AbstractC36939Hfp.A00(c118825ig);
                c51932RwA02 = AbstractC51872Rq.A02(str);
                float fAp72 = l02.Ap7(35, 1.0f);
                i = l02.getInt(36, MapboxConstants.ANIMATION_DURATION);
                AbstractC22352AkD.A1L(c51932RwA02);
                float f = 1.0f - fAp72;
                if (z) {
                    c51932RwA02.A01(f);
                } else {
                    c51932RwA02.A02(f);
                }
                String string2 = l02.getString(41);
                if (string2 != null) {
                    switch (string2.hashCode()) {
                        case -1094383845:
                            break;
                        case -373408312:
                            break;
                        case 46187548:
                            break;
                        case 433845240:
                            break;
                        case 679495104:
                            break;
                        case 700483124:
                            break;
                        case 992427359:
                            break;
                        case 1017723090:
                            break;
                        case 1309250283:
                            break;
                        case 1484650785:
                            break;
                        case 1941152375:
                            break;
                        case 1961581651:
                            break;
                        default:
                            throw AnonymousClass001.A0L("Unsupported FDS timing function");
                    }
                    interpolator = enumC39907Iwq.value;
                    c2s0 = new C2S0(interpolator, i);
                    c51932RwA02.A02 = c2s0;
                    return c51932RwA02;
                }
                try {
                    length = l02.BGC(40, "ease-in").length();
                } catch (Exception unused3) {
                }
                if (length != 6) {
                    if (length != 7) {
                        if (length != 8) {
                            if (length == 11) {
                                interpolator = A01;
                                c2s0 = new C2S0(interpolator, i);
                                c51932RwA02.A02 = c2s0;
                                return c51932RwA02;
                            }
                            throw AnonymousClass001.A0L("Unsupported timing function");
                        }
                        interpolator = A03;
                        c2s0 = new C2S0(interpolator, i);
                        c51932RwA02.A02 = c2s0;
                        return c51932RwA02;
                    }
                    interpolator = A02;
                    c2s0 = new C2S0(interpolator, i);
                    c51932RwA02.A02 = c2s0;
                    return c51932RwA02;
                }
                interpolator = A04;
                c2s0 = new C2S0(interpolator, i);
                c51932RwA02.A02 = c2s0;
                return c51932RwA02;
            case 50556:
                C51932Rw c51932RwA022 = AbstractC51872Rq.A02(str);
                float fAp73 = l02.Ap7(36, 1.0f);
                int i3 = l02.getInt(38, MapboxConstants.ANIMATION_DURATION);
                try {
                    length2 = l02.BGC(35, Property.ICON_TEXT_FIT_BOTH).length();
                } catch (Exception unused4) {
                    length2 = 0;
                }
                try {
                    length3 = l02.BGC(43, "center").length();
                } catch (Exception unused5) {
                    length3 = 0;
                }
                if (length2 == 4) {
                    anonymousClass488 = C2IU.A03;
                } else if (length2 == 5) {
                    anonymousClass488 = length3 == 5 ? C2IU.A06 : C2IU.A04;
                } else {
                    if (length2 != 6) {
                        throw AnonymousClass001.A0L("Unsupported scaling function");
                    }
                    anonymousClass488 = length3 == 5 ? C2IU.A01 : C2IU.A05;
                }
                c51932RwA022.A03(anonymousClass488);
                float f2 = 1.0f - fAp73;
                if (z) {
                    c51932RwA022.A01(f2);
                } else {
                    c51932RwA022.A02(f2);
                }
                String string3 = l02.getString(44);
                if (string3 != null) {
                    switch (string3.hashCode()) {
                        case -1094383845:
                            enumC39907Iwq2 = EnumC39907Iwq.A0A;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case -373408312:
                            enumC39907Iwq2 = EnumC39907Iwq.A06;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 46187548:
                            enumC39907Iwq2 = EnumC39907Iwq.A0D;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 433845240:
                            enumC39907Iwq2 = EnumC39907Iwq.A0B;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 679495104:
                            enumC39907Iwq2 = EnumC39907Iwq.A09;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 700483124:
                            enumC39907Iwq2 = EnumC39907Iwq.A03;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 992427359:
                            enumC39907Iwq2 = EnumC39907Iwq.A02;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 1017723090:
                            enumC39907Iwq2 = EnumC39907Iwq.A04;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 1309250283:
                            enumC39907Iwq2 = EnumC39907Iwq.A07;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 1484650785:
                            enumC39907Iwq2 = EnumC39907Iwq.A05;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 1941152375:
                            enumC39907Iwq2 = EnumC39907Iwq.A0C;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        case 1961581651:
                            enumC39907Iwq2 = EnumC39907Iwq.A08;
                            interpolator2 = enumC39907Iwq2.value;
                            break;
                        default:
                            throw AnonymousClass001.A0L("Unsupported FDS timing function");
                    }
                } else {
                    try {
                        length4 = l02.BGC(41, "ease-in").length();
                    } catch (Exception unused6) {
                    }
                    if (length4 == 6) {
                        interpolator2 = A04;
                    } else if (length4 == 7) {
                        interpolator2 = A02;
                    } else {
                        if (length4 != 8) {
                            if (length4 == 11) {
                                interpolator2 = A01;
                            }
                            throw AnonymousClass001.A0L("Unsupported timing function");
                        }
                        interpolator2 = A03;
                    }
                }
                AbstractC36436HSr.A1E(interpolator2, c51932RwA022, i3);
                return c51932RwA022;
            case 50657:
                return new C179638cR(A00(l02.B0l(32), c118825ig, str, z), l02.getInt(36, 0));
            case 51088:
                AbstractC36939Hfp.A00(c118825ig);
                c51932RwA02 = AbstractC51872Rq.A02(str);
                float fAp74 = l02.Ap7(35, 0.0f);
                i = l02.getInt(38, MapboxConstants.ANIMATION_DURATION);
                try {
                    if (l02.BGC(36, "clockwise").length() == 9) {
                        fAp74 = -fAp74;
                    }
                } catch (Exception unused7) {
                }
                float f3 = (float) ((fAp74 * 180.0f) / 3.141592653589793d);
                c51932RwA02.A03(C2IU.A02);
                if (z) {
                    c51932RwA02.A01(f3);
                } else {
                    c51932RwA02.A02(f3);
                }
                String strA07 = L02.A07(l02);
                if (strA07 != null) {
                    switch (strA07.hashCode()) {
                        case -1094383845:
                            enumC39907Iwq3 = EnumC39907Iwq.A0A;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                                c2s0 = new C2S0(interpolator, i);
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case -373408312:
                            enumC39907Iwq3 = EnumC39907Iwq.A06;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 46187548:
                            enumC39907Iwq3 = EnumC39907Iwq.A0D;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 433845240:
                            enumC39907Iwq3 = EnumC39907Iwq.A0B;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 679495104:
                            enumC39907Iwq3 = EnumC39907Iwq.A09;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 700483124:
                            enumC39907Iwq3 = EnumC39907Iwq.A03;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 992427359:
                            enumC39907Iwq3 = EnumC39907Iwq.A02;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1017723090:
                            enumC39907Iwq3 = EnumC39907Iwq.A04;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1309250283:
                            enumC39907Iwq3 = EnumC39907Iwq.A07;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1484650785:
                            enumC39907Iwq3 = EnumC39907Iwq.A05;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1941152375:
                            enumC39907Iwq3 = EnumC39907Iwq.A0C;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        case 1961581651:
                            enumC39907Iwq3 = EnumC39907Iwq.A08;
                            interpolator = enumC39907Iwq3.value;
                            if (interpolator == null) {
                            }
                            c51932RwA02.A02 = c2s0;
                            return c51932RwA02;
                        default:
                            throw AnonymousClass001.A0L("Unsupported FDS timing function");
                    }
                }
                c2s0 = new C2S0(i);
                c51932RwA02.A02 = c2s0;
                return c51932RwA02;
            default:
                AbstractC41934Js0.A02(c118825ig, "Unsupported animation style");
                return null;
        }
        throw AnonymousClass001.A0L("Unsupported timing function");
    }
}

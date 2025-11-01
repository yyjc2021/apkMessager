package p000X;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.util.Util;
import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6LD */
/* loaded from: classes4.dex */
public class C6LD extends Ok2 {
    public static final AbstractC40221pF A07 = new ComparatorOrdering(new C50877OgE(0));
    public static final AbstractC40221pF A08 = new ComparatorOrdering(new C50877OgE(1));
    public C132346Kn A00;
    public C6LA A01;
    public QS2 A02;
    public final Context A03;
    public final InterfaceC55609RlW A04;
    public final Object A05;
    public final boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6LD(Context context, S0Q s0q, InterfaceC55609RlW interfaceC55609RlW) {
        boolean z;
        this.A05 = new Object();
        this.A03 = context != null ? context.getApplicationContext() : null;
        this.A04 = interfaceC55609RlW;
        this.A01 = (C6LA) s0q;
        this.A00 = C132346Kn.A02;
        if (context != null) {
            z = Util.A0T(context);
        }
        this.A06 = z;
        if (!z && context != null && Util.A00 >= 32) {
            this.A02 = QS2.A00(context);
        }
        if (this.A01.A0A && context == null) {
            AbstractC116545dq.A04("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int A00(C132756Mc c132756Mc, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(c132756Mc.A0a)) {
            return 4;
        }
        String strA01 = A01(str);
        String strA012 = A01(c132756Mc.A0a);
        if (strA012 == null || strA01 == null) {
            if (z && strA012 == null) {
                return 1;
            }
        } else {
            if (strA012.startsWith(strA01) || strA01.startsWith(strA012)) {
                return 3;
            }
            if (strA012.split("-", 2)[0].equals(strA01.split("-", 2)[0])) {
                return 2;
            }
        }
        return 0;
    }

    public static String A01(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static void A02(C6LA c6la, C6LD c6ld) {
        boolean zEquals;
        synchronized (c6ld.A05) {
            zEquals = c6ld.A01.equals(c6la);
            c6ld.A01 = c6la;
        }
        if (zEquals) {
            return;
        }
        if (c6la.A0A && c6ld.A03 == null) {
            AbstractC116545dq.A04("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        InterfaceC161797hh interfaceC161797hh = ((C7B9) c6ld).A00;
        if (interfaceC161797hh != null) {
            interfaceC161797hh.Cb5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C6LD c6ld) {
        boolean z;
        InterfaceC161797hh interfaceC161797hh;
        QS2 qs2;
        synchronized (c6ld.A05) {
            if (!c6ld.A01.A0A || c6ld.A06 || Util.A00 < 32 || (qs2 = c6ld.A02) == null) {
                z = false;
            } else {
                boolean zA05 = qs2.A05();
                z = true;
                if (!zA05) {
                }
            }
        }
        if (!z || (interfaceC161797hh = ((C7B9) c6ld).A00) == null) {
            return;
        }
        interfaceC161797hh.Cb5();
    }

    @Override // p000X.C7B9
    public void A05() {
        QS2 qs2;
        synchronized (this.A05) {
            if (Util.A00 >= 32 && (qs2 = this.A02) != null) {
                qs2.A01();
            }
        }
        super.A05();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair A06(C6LA c6la, C133446Ov c133446Ov, String str, int[] iArr, int[][][] iArr2) {
        AbstractCollection arrayList;
        int i;
        C50877OgE c50877OgE = new C50877OgE(2);
        ArrayList arrayList2 = new ArrayList();
        int i2 = c133446Ov.A00;
        for (int i3 = 0; i3 < i2; i3++) {
            if (2 == c133446Ov.A03[i3]) {
                C6M2 c6m2 = c133446Ov.A04[i3];
                for (int i4 = 0; i4 < c6m2.A01; i4++) {
                    C6M3 c6m3 = (C6M3) c6m2.A02.get(i4);
                    int[] iArr3 = iArr2[i3][i4];
                    int i5 = iArr[i3];
                    int i6 = ((S0Q) c6la).A0F;
                    int i7 = ((S0Q) c6la).A0E;
                    boolean z = c6la.A0U;
                    int i8 = Integer.MAX_VALUE;
                    if (i6 != Integer.MAX_VALUE && i7 != Integer.MAX_VALUE) {
                        for (int i9 = 0; i9 < c6m3.A01; i9++) {
                            C132756Mc c132756Mc = c6m3.A04[i9];
                            if (c132756Mc.A0Q > 0 && c132756Mc.A0D > 0) {
                                int i10 = c132756Mc.A0Q;
                                int i11 = c132756Mc.A0D;
                                int i12 = i6;
                                int i13 = i7;
                                if (z) {
                                    if ((i10 > i11) == (i6 > i7)) {
                                        i13 = i6;
                                        i12 = i7;
                                    }
                                    if (i10 * i12 >= i11 * i13) {
                                        i12 = ((r2 + i10) - 1) / i10;
                                    } else {
                                        i13 = ((r3 + i11) - 1) / i11;
                                    }
                                    Point point = new Point(i13, i12);
                                    int i14 = i10 * i11;
                                    if (i10 >= ((int) (point.x * 0.98f)) && c132756Mc.A0D >= ((int) (point.y * 0.98f)) && i14 < i8) {
                                        i8 = i14;
                                    }
                                }
                            }
                        }
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    for (int i15 = 0; i15 < c6m3.A01; i15++) {
                        C132756Mc c132756Mc2 = c6m3.A04[i15];
                        int i16 = c132756Mc2.A0Q;
                        int i17 = -1;
                        if (i16 != -1 && (i = c132756Mc2.A0D) != -1) {
                            i17 = i16 * i;
                        }
                        builder.add((Object) new C133476Oy(c6m3, c6la, str, i3, i15, iArr3[i15], i5, i8 == Integer.MAX_VALUE || (i17 != -1 && i17 <= i8)));
                    }
                    ImmutableList immutableListBuild = builder.build();
                    boolean[] zArr = new boolean[c6m3.A01];
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    for (int i18 = 0; i18 < c6m3.A01; i18++) {
                        C7B0 c7b0 = (C7B0) immutableListBuild.get(i18);
                        int iA01 = c7b0.A01();
                        if (!zArr[i18] && iA01 != 0) {
                            if (iA01 == 1) {
                                arrayList = ImmutableList.m411of((Object) c7b0);
                                arrayList3.add(c7b0);
                            } else {
                                arrayList = new ArrayList();
                                arrayList.add(c7b0);
                                for (int i19 = i18 + 1; i19 < c6m3.A01; i19++) {
                                    C7B0 c7b02 = (C7B0) immutableListBuild.get(i19);
                                    if (c7b02.A01() == 2 && c7b0.A02(c7b02)) {
                                        arrayList.add(c7b02);
                                        zArr[i19] = true;
                                    }
                                }
                            }
                            arrayList4.add(arrayList);
                        }
                    }
                    if (this.A01.A0C && !arrayList3.isEmpty() && arrayList3.size() == c6m3.A01) {
                        arrayList4.clear();
                        arrayList4.add(arrayList3);
                    }
                    arrayList2.addAll(arrayList4);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList2, c50877OgE);
        int[] iArr4 = new int[list.size()];
        for (int i20 = 0; i20 < list.size(); i20++) {
            iArr4[i20] = ((C7B0) list.get(i20)).A01;
        }
        C7B0 c7b03 = (C7B0) list.get(0);
        return Pair.create(new C133456Ow(c7b03.A03, iArr4), Integer.valueOf(c7b03.A00));
    }

    public C6LA A07() {
        C6LA c6la;
        synchronized (this.A05) {
            c6la = this.A01;
        }
        return c6la;
    }

    public void A08(C6LC c6lc) {
        A02(new C6LA(c6lc), this);
    }

    @Deprecated
    public C6LD() {
        this(null, C6LA.A0H, new R05());
    }
}

package p000X;

import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class Ok2 extends C7B9 {
    public C133446Ov A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C7B9
    public final C132666Lt A04(Timeline timeline, C132726Lz c132726Lz, C6M2 c6m2, InterfaceC55898Rs0[] interfaceC55898Rs0Arr) {
        C6LA c6la;
        Pair pairCreate;
        String str;
        int i;
        boolean z;
        boolean z2;
        int i2;
        AbstractCollection arrayList;
        int iA00;
        AbstractCollection arrayList2;
        QS2 qs2;
        int[] iArr;
        int length = interfaceC55898Rs0Arr.length;
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        C6M3[][] c6m3Arr = new C6M3[i3][];
        int[][][] iArr3 = new int[i3][][];
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = c6m2.A01;
            c6m3Arr[i5] = new C6M3[i6];
            iArr3[i5] = new int[i6][];
        }
        int[] iArr4 = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr4[i7] = interfaceC55898Rs0Arr[i7].DEI();
        }
        for (int i8 = 0; i8 < c6m2.A01; i8++) {
            C6M3 c6m3 = (C6M3) c6m2.A02.get(i8);
            boolean z3 = c6m3.A02 == 5;
            int i9 = length;
            int i10 = 0;
            boolean z4 = true;
            for (int i11 = 0; i11 < length; i11++) {
                InterfaceC55898Rs0 interfaceC55898Rs0 = interfaceC55898Rs0Arr[i11];
                int iMax = 0;
                for (int i12 = 0; i12 < c6m3.A01; i12++) {
                    iMax = Math.max(iMax, interfaceC55898Rs0.DED(c6m3.A04[i12]) & 7);
                }
                boolean z5 = iArr2[i11] == 0;
                if (iMax > i10 || (iMax == i10 && z3 && !z4 && z5)) {
                    i9 = i11;
                    z4 = z5;
                    i10 = iMax;
                }
            }
            if (i9 == length) {
                iArr = new int[c6m3.A01];
            } else {
                InterfaceC55898Rs0 interfaceC55898Rs02 = interfaceC55898Rs0Arr[i9];
                int i13 = c6m3.A01;
                iArr = new int[i13];
                for (int i14 = 0; i14 < i13; i14++) {
                    iArr[i14] = interfaceC55898Rs02.DED(c6m3.A04[i14]);
                }
            }
            int i15 = iArr2[i9];
            c6m3Arr[i9][i15] = c6m3;
            iArr3[i9][i15] = iArr;
            iArr2[i9] = i15 + 1;
        }
        C6M2[] c6m2Arr = new C6M2[length];
        String[] strArr = new String[length];
        int[] iArr5 = new int[length];
        while (true) {
            if (i4 < length) {
                int i16 = iArr2[i4];
                C6M3[] c6m3Arr2 = c6m3Arr[i4];
                if (i16 > c6m3Arr2.length) {
                    break;
                }
                c6m2Arr[i4] = new C6M2((C6M3[]) Arrays.copyOf(c6m3Arr2, i16));
                Object[] objArr = iArr3[i4];
                if (i16 > objArr.length) {
                    break;
                }
                iArr3[i4] = Arrays.copyOf(objArr, i16);
                strArr[i4] = interfaceC55898Rs0Arr[i4].getName();
                iArr5[i4] = interfaceC55898Rs0Arr[i4].BKj();
                i4++;
            } else {
                int i17 = iArr2[length];
                C6M3[] c6m3Arr3 = c6m3Arr[length];
                if (i17 <= c6m3Arr3.length) {
                    C133446Ov c133446Ov = new C133446Ov(new C6M2((C6M3[]) Arrays.copyOf(c6m3Arr3, i17)), iArr5, iArr4, c6m2Arr, strArr, iArr3);
                    C6LD c6ld = (C6LD) this;
                    synchronized (c6ld.A05) {
                        c6la = c6ld.A01;
                        if (c6la.A0A && Util.A00 >= 32 && (qs2 = c6ld.A02) != null) {
                            Looper looperMyLooper = Looper.myLooper();
                            AbstractC116205dI.A02(looperMyLooper);
                            qs2.A02(looperMyLooper, c6ld);
                        }
                    }
                    int i18 = c133446Ov.A00;
                    C133456Ow[] c133456OwArr = new C133456Ow[i18];
                    boolean z6 = false;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= i18) {
                            break;
                        }
                        if (2 == c133446Ov.A03[i19] && c133446Ov.A04[i19].A01 > 0) {
                            z6 = true;
                            break;
                        }
                        i19++;
                    }
                    C50913Ogt c50913Ogt = new C50913Ogt(2);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (int i20 = 0; i20 < i18; i20++) {
                        if (1 == c133446Ov.A03[i20]) {
                            C6M2 c6m22 = c133446Ov.A04[i20];
                            for (int i21 = 0; i21 < c6m22.A01; i21++) {
                                C6M3 c6m32 = (C6M3) c6m22.A02.get(i21);
                                Object[] objArr2 = iArr3[i20][i21];
                                EEX eex = new EEX(c6ld, 0);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                for (int i22 = 0; i22 < c6m32.A01; i22++) {
                                    builder.add((Object) new C133466Ox(c6m32, c6la, eex, i20, i22, objArr2[i22], z6));
                                }
                                ImmutableList immutableListBuild = builder.build();
                                boolean[] zArr = new boolean[c6m32.A01];
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = new ArrayList();
                                for (int i23 = 0; i23 < c6m32.A01; i23++) {
                                    C7B0 c7b0 = (C7B0) immutableListBuild.get(i23);
                                    int iA01 = c7b0.A01();
                                    if (!zArr[i23] && iA01 != 0) {
                                        if (iA01 == 1) {
                                            arrayList2 = ImmutableList.m411of((Object) c7b0);
                                            arrayList3.add(c7b0);
                                        } else {
                                            arrayList2 = new ArrayList();
                                            arrayList2.add(c7b0);
                                            for (int i24 = i23 + 1; i24 < c6m32.A01; i24++) {
                                                C7B0 c7b02 = (C7B0) immutableListBuild.get(i24);
                                                if (c7b02.A01() == 2 && c7b0.A02(c7b02)) {
                                                    arrayList2.add(c7b02);
                                                    zArr[i24] = true;
                                                }
                                            }
                                        }
                                        arrayList4.add(arrayList2);
                                    }
                                }
                                if (c6ld.A01.A0C && !arrayList3.isEmpty() && arrayList3.size() == c6m32.A01) {
                                    arrayList4.clear();
                                    arrayList4.add(arrayList3);
                                }
                                arrayListA0t.addAll(arrayList4);
                            }
                        }
                    }
                    if (arrayListA0t.isEmpty()) {
                        pairCreate = null;
                    } else {
                        List list = (List) Collections.max(arrayListA0t, c50913Ogt);
                        int[] iArr6 = new int[list.size()];
                        for (int i25 = 0; i25 < list.size(); i25++) {
                            iArr6[i25] = ((C7B0) list.get(i25)).A01;
                        }
                        C7B0 c7b03 = (C7B0) C18N.A0p(list);
                        pairCreate = Pair.create(new C133456Ow(c7b03.A03, iArr6), Integer.valueOf(c7b03.A00));
                        if (pairCreate != null) {
                            c133456OwArr[AbstractC50864Ofz.A06(pairCreate)] = pairCreate.first;
                        }
                    }
                    if (pairCreate == null) {
                        str = null;
                    } else {
                        C133456Ow c133456Ow = (C133456Ow) pairCreate.first;
                        str = c133456Ow.A00.A04[c133456Ow.A01[0]].A0a;
                    }
                    Pair pairA06 = c6ld.A06(c6la, c133446Ov, str, iArr4, iArr3);
                    if (pairA06 != null) {
                        c133456OwArr[AbstractC50864Ofz.A06(pairA06)] = pairA06.first;
                    }
                    C50913Ogt c50913Ogt2 = new C50913Ogt(3);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (int i26 = 0; i26 < i18; i26++) {
                        if (3 == c133446Ov.A03[i26]) {
                            C6M2 c6m23 = c133446Ov.A04[i26];
                            for (int i27 = 0; i27 < c6m23.A01; i27++) {
                                C6M3 c6m33 = (C6M3) c6m23.A02.get(i27);
                                Object[] objArr3 = iArr3[i26][i27];
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                int iA0C = 0;
                                while (iA0C < c6m33.A01) {
                                    byte b = objArr3[iA0C];
                                    C51463Otk c51463Otk = new C51463Otk(c6m33, i26, iA0C);
                                    int i28 = 0;
                                    int i29 = b & 7;
                                    c51463Otk.A08 = i29 == 4;
                                    C132756Mc c132756Mc = ((C7B0) c51463Otk).A02;
                                    int i30 = c132756Mc.A0M & (((S0Q) c6la).A00 ^ (-1));
                                    c51463Otk.A06 = AnonymousClass001.A1N(i30 & 1);
                                    c51463Otk.A07 = AnonymousClass001.A1N(i30 & 2);
                                    ImmutableList immutableList = c6la.A0J;
                                    List listA01 = immutableList.isEmpty() ? AbstractC51146Okw.A01("") : immutableList;
                                    int i31 = 0;
                                    while (true) {
                                        if (i31 >= listA01.size()) {
                                            i31 = Integer.MAX_VALUE;
                                            iA00 = 0;
                                            break;
                                        }
                                        iA00 = C6LD.A00(c132756Mc, C18N.A0w(listA01, i31), c6la.A0S);
                                        if (iA00 > 0) {
                                            break;
                                        }
                                        i31++;
                                    }
                                    c51463Otk.A00 = i31;
                                    c51463Otk.A01 = iA00;
                                    int i32 = c132756Mc.A0J;
                                    int i33 = ((S0Q) c6la).A0C;
                                    int iBitCount = (i32 == 0 || i32 != i33) ? Integer.bitCount(i33 & i32) : Integer.MAX_VALUE;
                                    c51463Otk.A02 = iBitCount;
                                    c51463Otk.A05 = AnonymousClass001.A1N(i32 & 1088);
                                    int iA002 = C6LD.A00(c132756Mc, str, AnonymousClass001.A1T(C6LD.A01(str)));
                                    c51463Otk.A03 = iA002;
                                    boolean z7 = iA00 > 0 || (immutableList.isEmpty() && iBitCount > 0) || c51463Otk.A06 || (c51463Otk.A07 && iA002 > 0);
                                    boolean z8 = c6la.A0D;
                                    if ((i29 == 4 || (z8 && i29 == 3)) && z7) {
                                        i28 = 1;
                                    }
                                    c51463Otk.A04 = i28;
                                    iA0C = AbstractC50863Ofy.A0C(builder2, c51463Otk, iA0C);
                                }
                                ImmutableList immutableListBuild2 = builder2.build();
                                boolean[] zArr2 = new boolean[c6m33.A01];
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                for (int i34 = 0; i34 < c6m33.A01; i34++) {
                                    C7B0 c7b04 = (C7B0) immutableListBuild2.get(i34);
                                    int iA012 = c7b04.A01();
                                    if (!zArr2[i34] && iA012 != 0) {
                                        if (iA012 == 1) {
                                            arrayList = ImmutableList.m411of((Object) c7b04);
                                            arrayListA0t3.add(c7b04);
                                        } else {
                                            arrayList = new ArrayList();
                                            arrayList.add(c7b04);
                                            for (int i35 = i34 + 1; i35 < c6m33.A01; i35++) {
                                                C7B0 c7b05 = (C7B0) immutableListBuild2.get(i35);
                                                if (c7b05.A01() == 2 && c7b04.A02(c7b05)) {
                                                    arrayList.add(c7b05);
                                                    zArr2[i35] = true;
                                                }
                                            }
                                        }
                                        arrayListA0t4.add(arrayList);
                                    }
                                }
                                if (c6ld.A01.A0C && !arrayListA0t3.isEmpty() && arrayListA0t3.size() == c6m33.A01) {
                                    arrayListA0t4.clear();
                                    arrayListA0t4.add(arrayListA0t3);
                                }
                                arrayListA0t2.addAll(arrayListA0t4);
                            }
                        }
                    }
                    if (!arrayListA0t2.isEmpty()) {
                        List list2 = (List) Collections.max(arrayListA0t2, c50913Ogt2);
                        int[] iArr7 = new int[list2.size()];
                        for (int i36 = 0; i36 < list2.size(); i36++) {
                            iArr7[i36] = ((C7B0) list2.get(i36)).A01;
                        }
                        C7B0 c7b06 = (C7B0) list2.get(0);
                        Pair pairCreate2 = Pair.create(new C133456Ow(c7b06.A03, iArr7), Integer.valueOf(c7b06.A00));
                        if (pairCreate2 != null) {
                            c133456OwArr[AbstractC50864Ofz.A06(pairCreate2)] = pairCreate2.first;
                        }
                    }
                    for (int i37 = 0; i37 < i18; i37++) {
                        int i38 = c133446Ov.A03[i37];
                        if (i38 != 2 && i38 != 1 && i38 != 3) {
                            C6M2 c6m24 = c133446Ov.A04[i37];
                            Object[] objArr4 = iArr3[i37];
                            C6M3 c6m34 = null;
                            int i39 = 0;
                            for (int i40 = 0; i40 < c6m24.A01; i40++) {
                                C6M3 c6m35 = (C6M3) c6m24.A02.get(i40);
                                Object[] objArr5 = objArr4[i40];
                                for (int i41 = 0; i41 < c6m35.A01; i41++) {
                                    byte b2 = objArr5[i41];
                                    boolean z9 = c6la.A0D;
                                    int i42 = b2 & 7;
                                    if (i42 == 4 || (z9 && i42 == 3)) {
                                        c6m34 = c6m35;
                                        i39 = i41;
                                    }
                                }
                            }
                            c133456OwArr[i37] = c6m34 != null ? new C133456Ow(c6m34, i39) : null;
                        }
                    }
                    HashMap mapA0w = AnonymousClass001.A0w();
                    for (int i43 = 0; i43 < i18; i43++) {
                        C6M2 c6m25 = c133446Ov.A04[i43];
                        for (int i44 = 0; i44 < c6m25.A01; i44++) {
                            c6la.A0M.get(c6m25.A02.get(i44));
                        }
                    }
                    C6M2 c6m26 = c133446Ov.A01;
                    int i45 = 0;
                    while (true) {
                        i = c6m26.A01;
                        if (i45 >= i) {
                            break;
                        }
                        c6la.A0M.get(c6m26.A02.get(i45));
                        i45++;
                    }
                    for (int i46 = 0; i46 < i18; i46++) {
                        mapA0w.get(Integer.valueOf(c133446Ov.A03[i46]));
                    }
                    for (int i47 = 0; i47 < i18; i47++) {
                        C6M2 c6m27 = c133446Ov.A04[i47];
                        SparseArray sparseArray = c6la.A00;
                        Map map = (Map) sparseArray.get(i47);
                        if (map != null && map.containsKey(c6m27)) {
                            Map map2 = (Map) sparseArray.get(i47);
                            if (map2 != null) {
                                map2.get(c6m27);
                            }
                            c133456OwArr[i47] = 0;
                        }
                    }
                    for (int i48 = 0; i48 < i18; i48++) {
                        int i49 = c133446Ov.A03[i48];
                        if (c6la.A01.get(i48) || c6la.A0N.contains(Integer.valueOf(i49))) {
                            c133456OwArr[i48] = 0;
                        }
                    }
                    InterfaceC55609RlW interfaceC55609RlW = c6ld.A04;
                    C5Jz c5Jz = ((C7B9) c6ld).A01;
                    if (c5Jz != null) {
                        InterfaceC132646Lr[] interfaceC132646LrArrAM3 = interfaceC55609RlW.AM3(timeline, c132726Lz, c5Jz, c133456OwArr);
                        C132636Lq[] c132636LqArr = new C132636Lq[i18];
                        for (int i50 = 0; i50 < i18; i50++) {
                            int[] iArr8 = c133446Ov.A03;
                            c132636LqArr[i50] = (c6la.A01.get(i50) || c6la.A0N.contains(Integer.valueOf(iArr8[i50])) || (iArr8[i50] != -2 && interfaceC132646LrArrAM3[i50] == null)) ? null : C132636Lq.A01;
                        }
                        if (c6la.A0F) {
                            int i51 = -1;
                            int i52 = -1;
                            for (int i53 = 0; i53 < i18; i53++) {
                                int i54 = c133446Ov.A03[i53];
                                InterfaceC132646Lr interfaceC132646Lr = interfaceC132646LrArrAM3[i53];
                                if ((i54 == 1 || i54 == 2) && interfaceC132646Lr != null) {
                                    Object[] objArr6 = iArr3[i53];
                                    int iIndexOf = c133446Ov.A04[i53].A02.indexOf(interfaceC132646Lr.BKd());
                                    if (iIndexOf < 0) {
                                        iIndexOf = -1;
                                    }
                                    while (true) {
                                        if (i2 < interfaceC132646Lr.length()) {
                                            i2 = (objArr6[iIndexOf][interfaceC132646Lr.Asu(i2)] & 32) == 32 ? i2 + 1 : 0;
                                        } else if (i54 != 1) {
                                            if (i51 != -1) {
                                                z2 = false;
                                                break;
                                            }
                                            i51 = i53;
                                        } else {
                                            if (i52 != -1) {
                                                z2 = false;
                                                break;
                                            }
                                            i52 = i53;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                            if (i52 != -1 && i51 != -1 && (z2 & true)) {
                                C132636Lq c132636Lq = new C132636Lq(true);
                                c132636LqArr[i52] = c132636Lq;
                                c132636LqArr[i51] = c132636Lq;
                            }
                        }
                        Pair pairCreate3 = Pair.create(c132636LqArr, interfaceC132646LrArrAM3);
                        InterfaceC55949Rt4[] interfaceC55949Rt4Arr = (InterfaceC55949Rt4[]) pairCreate3.second;
                        int length2 = interfaceC55949Rt4Arr.length;
                        List[] listArr = new List[length2];
                        for (int i55 = 0; i55 < length2; i55++) {
                            InterfaceC55949Rt4 interfaceC55949Rt4 = interfaceC55949Rt4Arr[i55];
                            listArr[i55] = interfaceC55949Rt4 != null ? ImmutableList.m411of((Object) interfaceC55949Rt4) : C17700kr.A00;
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        for (int i56 = 0; i56 < i18; i56++) {
                            C6M2[] c6m2Arr2 = c133446Ov.A04;
                            C6M2 c6m28 = c6m2Arr2[i56];
                            List list3 = listArr[i56];
                            for (int i57 = 0; i57 < c6m28.A01; i57++) {
                                C6M3 c6m36 = (C6M3) c6m28.A02.get(i57);
                                int i58 = ((C6M3) c6m2Arr2[i56].A02.get(i57)).A01;
                                int[] iArr9 = new int[i58];
                                int i59 = 0;
                                for (int i60 = 0; i60 < i58; i60++) {
                                    if ((c133446Ov.A06[i56][i57][i60] & 7) == 4) {
                                        iArr9[i59] = i60;
                                        i59++;
                                    }
                                }
                                int[] iArrCopyOf = Arrays.copyOf(iArr9, i59);
                                int i61 = 0;
                                String str2 = null;
                                boolean z10 = false;
                                int i62 = 0;
                                int iMin = 16;
                                while (i61 < iArrCopyOf.length) {
                                    String str3 = ((C6M3) c6m2Arr2[i56].A02.get(i57)).A04[iArrCopyOf[i61]].A0b;
                                    int i63 = i62 + 1;
                                    if (i62 == 0) {
                                        str2 = str3;
                                    } else {
                                        z10 |= !AbstractC57752iI.A00(str2, str3);
                                    }
                                    iMin = Math.min(iMin, c133446Ov.A06[i56][i57][i61] & 24);
                                    i61++;
                                    i62 = i63;
                                }
                                if (z10) {
                                    iMin = Math.min(iMin, c133446Ov.A02[i56]);
                                }
                                boolean z11 = iMin != 0;
                                int i64 = c6m36.A01;
                                int[] iArr10 = new int[i64];
                                boolean[] zArr3 = new boolean[i64];
                                for (int i65 = 0; i65 < i64; i65++) {
                                    iArr10[i65] = c133446Ov.A06[i56][i57][i65] & 7;
                                    int i66 = 0;
                                    while (true) {
                                        if (i66 >= list3.size()) {
                                            z = false;
                                            break;
                                        }
                                        InterfaceC55949Rt4 interfaceC55949Rt42 = (InterfaceC55949Rt4) list3.get(i66);
                                        if (interfaceC55949Rt42.BKd().equals(c6m36) && interfaceC55949Rt42.BT7(i65) != -1) {
                                            z = true;
                                            break;
                                        }
                                        i66++;
                                    }
                                    zArr3[i65] = z;
                                }
                                builderA0x.add((Object) new C6P0(c6m36, iArr10, zArr3, z11));
                            }
                        }
                        for (int i67 = 0; i67 < i; i67++) {
                            C6M3 c6m37 = (C6M3) c6m26.A02.get(i67);
                            int i68 = c6m37.A01;
                            int[] iArr11 = new int[i68];
                            Arrays.fill(iArr11, 0);
                            builderA0x.add((Object) new C6P0(c6m37, iArr11, new boolean[i68], false));
                        }
                        C132656Ls c132656Ls = C132656Ls.A01;
                        return new C132666Lt(new C132656Ls(builderA0x.build()), c133446Ov, (C132636Lq[]) pairCreate3.first, (InterfaceC132646Lr[]) pairCreate3.second);
                    }
                    AbstractC116205dI.A02(c5Jz);
                }
            }
        }
        AbstractC116205dI.A05(false);
        throw C0RU.createAndThrow();
    }
}

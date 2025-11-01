package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43711w2 implements InterfaceC880848l {
    public final C47j A02;
    public InterfaceC09790Ms A01 = new C0KE(30);
    public final ArrayList A04 = new ArrayList();
    public final ArrayList A05 = new ArrayList();
    public int A00 = 0;
    public final C43721w3 A03 = new C43721w3(this);

    public C43711w2(C47j c47j) {
        this.A02 = c47j;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList = this.A05;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C51622Qh c51622Qh = (C51622Qh) arrayList.get(size);
            int i9 = c51622Qh.A00;
            int i10 = c51622Qh.A02;
            if (i9 == 8) {
                if (i10 < c51622Qh.A01) {
                    i4 = c51622Qh.A02;
                    i5 = c51622Qh.A01;
                } else {
                    i4 = c51622Qh.A01;
                    i5 = c51622Qh.A02;
                }
                if (i < i4 || i > i5) {
                    if (i < c51622Qh.A02) {
                        if (i2 == 1) {
                            c51622Qh.A02++;
                            i6 = c51622Qh.A01 + 1;
                        } else if (i2 == 2) {
                            c51622Qh.A02--;
                            i6 = c51622Qh.A01 - 1;
                        }
                        c51622Qh.A01 = i6;
                    }
                } else if (i4 == c51622Qh.A02) {
                    if (i2 == 1) {
                        i8 = c51622Qh.A01 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = c51622Qh.A01 - 1;
                        }
                        i++;
                    }
                    c51622Qh.A01 = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = c51622Qh.A02 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = c51622Qh.A02 - 1;
                        }
                        i--;
                    }
                    c51622Qh.A02 = i7;
                    i--;
                }
            } else if (i10 > i) {
                if (i2 == 1) {
                    i3 = c51622Qh.A02 + 1;
                } else if (i2 == 2) {
                    i3 = c51622Qh.A02 - 1;
                }
                c51622Qh.A02 = i3;
            } else if (c51622Qh.A00 == 1) {
                i -= c51622Qh.A01;
            } else if (c51622Qh.A00 == 2) {
                i += c51622Qh.A01;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C51622Qh c51622Qh2 = (C51622Qh) arrayList.get(size2);
            int i11 = c51622Qh2.A00;
            int i12 = c51622Qh2.A01;
            if (i11 == 8) {
                if (i12 == c51622Qh2.A02 || c51622Qh2.A01 < 0) {
                    arrayList.remove(size2);
                    Cli(c51622Qh2);
                }
            } else if (i12 <= 0) {
            }
        }
        return i;
    }

    public static int A01(C43711w2 c43711w2, int i, int i2) {
        ArrayList arrayList = c43711w2.A05;
        int size = arrayList.size();
        while (i2 < size) {
            C51622Qh c51622Qh = (C51622Qh) arrayList.get(i2);
            int i3 = c51622Qh.A00;
            int i4 = c51622Qh.A02;
            if (i3 == 8) {
                if (i4 == i) {
                    i = c51622Qh.A01;
                } else {
                    if (c51622Qh.A02 < i) {
                        i--;
                    }
                    if (c51622Qh.A01 <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (c51622Qh.A00 == 2) {
                if (i < c51622Qh.A02 + c51622Qh.A01) {
                    return -1;
                }
                i -= c51622Qh.A01;
            } else if (c51622Qh.A00 == 1) {
                i += c51622Qh.A01;
            }
            i2++;
        }
        return i;
    }

    private void A02(C51622Qh c51622Qh) {
        int i;
        int i2 = c51622Qh.A00;
        if (i2 == 1 || i2 == 8) {
            throw AnonymousClass001.A0L("should not dispatch add or move for pre layout");
        }
        int iA00 = A00(c51622Qh.A02, i2);
        int i3 = c51622Qh.A02;
        int i4 = c51622Qh.A00;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw AnonymousClass002.A05(c51622Qh, "op should be remove or update.", AnonymousClass001.A0k());
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < c51622Qh.A01; i6++) {
            int iA002 = A00(c51622Qh.A02 + (i * i6), i4);
            i4 = c51622Qh.A00;
            if (i4 == 2 ? iA002 != iA00 : !(i4 == 4 && iA002 == iA00 + 1)) {
                C51622Qh c51622QhBn2 = Bn2(c51622Qh.A03, i4, iA00, i5);
                A04(c51622QhBn2, i3);
                Cli(c51622QhBn2);
                i4 = c51622Qh.A00;
                if (i4 == 4) {
                    i3 += i5;
                }
                iA00 = iA002;
                i5 = 1;
            } else {
                i5++;
            }
        }
        Object obj = c51622Qh.A03;
        Cli(c51622Qh);
        if (i5 > 0) {
            C51622Qh c51622QhBn22 = Bn2(obj, c51622Qh.A00, iA00, i5);
            A04(c51622QhBn22, i3);
            Cli(c51622QhBn22);
        }
    }

    private void A03(C51622Qh c51622Qh) {
        this.A05.add(c51622Qh);
        int i = c51622Qh.A00;
        if (i == 1) {
            this.A02.Bn5(c51622Qh.A02, c51622Qh.A01);
            return;
        }
        if (i != 2) {
            if (i == 4) {
                this.A02.BiV(c51622Qh.A02, c51622Qh.A01, c51622Qh.A03);
                return;
            } else {
                if (i != 8) {
                    throw AnonymousClass002.A05(c51622Qh, "Unknown update op type for ", AnonymousClass001.A0k());
                }
                this.A02.Bn6(c51622Qh.A02, c51622Qh.A01);
                return;
            }
        }
        C47j c47j = this.A02;
        int i2 = c51622Qh.A02;
        int i3 = c51622Qh.A01;
        RecyclerView recyclerView = ((C43701w1) c47j).A00;
        recyclerView.A16(i2, i3, false);
        recyclerView.A0a = true;
    }

    private void A04(C51622Qh c51622Qh, int i) {
        C47j c47j = this.A02;
        C43701w1 c43701w1 = (C43701w1) c47j;
        C43701w1.A00(c51622Qh, c43701w1);
        int i2 = c51622Qh.A00;
        if (i2 != 2) {
            if (i2 != 4) {
                throw AnonymousClass001.A0L("only remove and update ops can be dispatched in first pass");
            }
            c47j.BiV(i, c51622Qh.A01, c51622Qh.A03);
        } else {
            int i3 = c51622Qh.A01;
            RecyclerView recyclerView = c43701w1.A00;
            recyclerView.A16(i, i3, true);
            recyclerView.A0a = true;
            recyclerView.mState.A00 += i3;
        }
    }

    public static void A05(C43711w2 c43711w2, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c43711w2.Cli((C51622Qh) list.get(i));
        }
        list.clear();
    }

    private boolean A06(int i) {
        ArrayList arrayList = this.A05;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C51622Qh c51622Qh = (C51622Qh) arrayList.get(i2);
            if (c51622Qh.A00 != 8) {
                if (c51622Qh.A00 == 1) {
                    int i3 = c51622Qh.A02;
                    int i4 = i3 + c51622Qh.A01;
                    while (i3 < i4) {
                        if (A01(this, i3, i2 + 1) == i) {
                            return true;
                        }
                        i3++;
                    }
                } else {
                    continue;
                }
            } else {
                if (A01(this, c51622Qh.A01, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void A07() {
        ArrayList arrayList = this.A05;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C43701w1.A00((C51622Qh) arrayList.get(i), (C43701w1) this.A02);
        }
        A05(this, arrayList);
        this.A00 = 0;
    }

    public void A08() {
        A07();
        ArrayList arrayList = this.A04;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C51622Qh c51622Qh = (C51622Qh) arrayList.get(i);
            int i2 = c51622Qh.A00;
            if (i2 == 1) {
                C47j c47j = this.A02;
                C43701w1.A00(c51622Qh, (C43701w1) c47j);
                c47j.Bn5(c51622Qh.A02, c51622Qh.A01);
            } else if (i2 == 2) {
                C43701w1 c43701w1 = (C43701w1) this.A02;
                C43701w1.A00(c51622Qh, c43701w1);
                int i3 = c51622Qh.A02;
                int i4 = c51622Qh.A01;
                RecyclerView recyclerView = c43701w1.A00;
                recyclerView.A16(i3, i4, true);
                recyclerView.A0a = true;
                recyclerView.mState.A00 += i4;
            } else if (i2 == 4) {
                C47j c47j2 = this.A02;
                C43701w1.A00(c51622Qh, (C43701w1) c47j2);
                c47j2.BiV(c51622Qh.A02, c51622Qh.A01, c51622Qh.A03);
            } else if (i2 == 8) {
                C47j c47j3 = this.A02;
                C43701w1.A00(c51622Qh, (C43701w1) c47j3);
                c47j3.Bn6(c51622Qh.A02, c51622Qh.A01);
            }
        }
        A05(this, arrayList);
        this.A00 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0273 A[PHI: r7
      0x0273: PHI (r7v5 X.2Qh) = (r7v4 X.2Qh), (r7v7 X.2Qh), (r7v4 X.2Qh) binds: [B:110:0x01a9, B:160:0x026c, B:116:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0004 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc A[PHI: r12
      0x00fc: PHI (r12v7 boolean) = (r12v5 boolean), (r12v9 boolean) binds: [B:59:0x00f8, B:39:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0129 A[PHI: r1
      0x0129: PHI (r1v23 int) = (r1v16 int), (r1v26 int) binds: [B:90:0x0163, B:74:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09() {
        char c;
        boolean z;
        C51622Qh c51622QhBn2;
        C51622Qh c51622QhBn22;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        C43721w3 c43721w3 = this.A03;
        ArrayList arrayList = this.A04;
        loop0: while (true) {
            boolean z3 = false;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((C51622Qh) arrayList.get(size)).A00 != 8) {
                    z3 = true;
                } else if (z3) {
                    int i5 = size + 1;
                    C51622Qh c51622Qh = (C51622Qh) arrayList.get(size);
                    C51622Qh c51622Qh2 = (C51622Qh) arrayList.get(i5);
                    int i6 = c51622Qh2.A00;
                    if (i6 == 1) {
                        int i7 = c51622Qh.A01;
                        int i8 = c51622Qh2.A02;
                        int i9 = i7 < i8 ? -1 : 0;
                        int i10 = c51622Qh.A02;
                        if (i10 < i8) {
                            i9++;
                        }
                        if (i8 <= i10) {
                            c51622Qh.A02 = i10 + c51622Qh2.A01;
                        }
                        int i11 = c51622Qh2.A02;
                        if (i11 <= i7) {
                            c51622Qh.A01 = i7 + c51622Qh2.A01;
                        }
                        c51622Qh2.A02 = i11 + i9;
                        arrayList.set(size, c51622Qh2);
                        arrayList.set(i5, c51622Qh);
                    } else if (i6 == 2) {
                        int i12 = c51622Qh.A02;
                        int i13 = c51622Qh.A01;
                        boolean z4 = false;
                        int i14 = c51622Qh2.A02;
                        if (i12 < i13) {
                            if (i14 == i12) {
                                z2 = false;
                                if (c51622Qh2.A01 == i13 - i12) {
                                    z4 = true;
                                }
                                if (i13 >= i14) {
                                    i14--;
                                    c51622Qh2.A02 = i14;
                                } else {
                                    int i15 = c51622Qh2.A01;
                                    if (i13 < i14 + i15) {
                                        c51622Qh2.A01 = i15 - 1;
                                        c51622Qh.A00 = 2;
                                        c51622Qh.A01 = 1;
                                        if (c51622Qh2.A01 == 0) {
                                            arrayList.remove(i5);
                                            c43721w3.A00.Cli(c51622Qh2);
                                        }
                                    }
                                }
                                i3 = c51622Qh.A02;
                                c51622QhBn2 = null;
                                if (i3 > i14) {
                                    c51622Qh2.A02 = i14 + 1;
                                } else {
                                    int i16 = i14 + c51622Qh2.A01;
                                    if (i3 < i16) {
                                        c51622QhBn2 = c43721w3.A00.Bn2(null, 2, i3 + 1, i16 - i3);
                                        c51622Qh2.A01 = c51622Qh.A02 - c51622Qh2.A02;
                                    }
                                }
                                if (!z4) {
                                    arrayList.set(size, c51622Qh2);
                                    arrayList.remove(i5);
                                    c43721w3.A00.Cli(c51622Qh);
                                } else if (z2) {
                                    if (c51622QhBn2 != null) {
                                        int i17 = c51622Qh.A02;
                                        if (i17 > c51622QhBn2.A02) {
                                            c51622Qh.A02 = i17 - c51622QhBn2.A01;
                                        }
                                        int i18 = c51622Qh.A01;
                                        if (i18 > c51622QhBn2.A02) {
                                            c51622Qh.A01 = i18 - c51622QhBn2.A01;
                                        }
                                    }
                                    int i19 = c51622Qh.A02;
                                    if (i19 > c51622Qh2.A02) {
                                        c51622Qh.A02 = i19 - c51622Qh2.A01;
                                    }
                                    i4 = c51622Qh.A01;
                                    if (i4 > c51622Qh2.A02) {
                                        c51622Qh.A01 = i4 - c51622Qh2.A01;
                                    }
                                    arrayList.set(size, c51622Qh2);
                                    if (c51622Qh.A02 == c51622Qh.A01) {
                                        arrayList.set(i5, c51622Qh);
                                    } else {
                                        arrayList.remove(i5);
                                    }
                                    if (c51622QhBn2 == null) {
                                    }
                                } else {
                                    if (c51622QhBn2 != null) {
                                        int i20 = c51622Qh.A02;
                                        if (i20 >= c51622QhBn2.A02) {
                                            c51622Qh.A02 = i20 - c51622QhBn2.A01;
                                        }
                                        int i21 = c51622Qh.A01;
                                        if (i21 >= c51622QhBn2.A02) {
                                            c51622Qh.A01 = i21 - c51622QhBn2.A01;
                                        }
                                    }
                                    int i22 = c51622Qh.A02;
                                    if (i22 >= c51622Qh2.A02) {
                                        c51622Qh.A02 = i22 - c51622Qh2.A01;
                                    }
                                    i4 = c51622Qh.A01;
                                    if (i4 >= c51622Qh2.A02) {
                                    }
                                    arrayList.set(size, c51622Qh2);
                                    if (c51622Qh.A02 == c51622Qh.A01) {
                                    }
                                    if (c51622QhBn2 == null) {
                                    }
                                }
                            }
                            z2 = false;
                            if (i13 >= i14) {
                            }
                            i3 = c51622Qh.A02;
                            c51622QhBn2 = null;
                            if (i3 > i14) {
                            }
                            if (!z4) {
                            }
                        } else {
                            if (i14 == i13 + 1) {
                                z2 = true;
                                if (c51622Qh2.A01 != i12 - i13) {
                                }
                                if (i13 >= i14) {
                                }
                                i3 = c51622Qh.A02;
                                c51622QhBn2 = null;
                                if (i3 > i14) {
                                }
                                if (!z4) {
                                }
                            }
                            z2 = true;
                            if (i13 >= i14) {
                            }
                            i3 = c51622Qh.A02;
                            c51622QhBn2 = null;
                            if (i3 > i14) {
                            }
                            if (!z4) {
                            }
                        }
                    } else if (i6 == 4) {
                        int i23 = c51622Qh.A01;
                        int i24 = c51622Qh2.A02;
                        c51622QhBn2 = null;
                        if (i23 < i24) {
                            c51622Qh2.A02 = i24 - 1;
                        } else {
                            int i25 = c51622Qh2.A01;
                            if (i23 < i24 + i25) {
                                c51622Qh2.A01 = i25 - 1;
                                c51622QhBn22 = c43721w3.A00.Bn2(c51622Qh2.A03, 4, c51622Qh.A02, 1);
                            }
                            i = c51622Qh.A02;
                            i2 = c51622Qh2.A02;
                            if (i > i2) {
                                c51622Qh2.A02 = i2 + 1;
                            } else {
                                int i26 = i2 + c51622Qh2.A01;
                                if (i < i26) {
                                    int i27 = i26 - i;
                                    c51622QhBn2 = c43721w3.A00.Bn2(c51622Qh2.A03, 4, i + 1, i27);
                                    c51622Qh2.A01 -= i27;
                                }
                            }
                            arrayList.set(i5, c51622Qh);
                            if (c51622Qh2.A01 <= 0) {
                                arrayList.set(size, c51622Qh2);
                            } else {
                                arrayList.remove(size);
                                c43721w3.A00.Cli(c51622Qh2);
                            }
                            if (c51622QhBn22 != null) {
                                arrayList.add(size, c51622QhBn22);
                            }
                            if (c51622QhBn2 == null) {
                                arrayList.add(size, c51622QhBn2);
                            }
                        }
                        c51622QhBn22 = null;
                        i = c51622Qh.A02;
                        i2 = c51622Qh2.A02;
                        if (i > i2) {
                        }
                        arrayList.set(i5, c51622Qh);
                        if (c51622Qh2.A01 <= 0) {
                        }
                        if (c51622QhBn22 != null) {
                        }
                        if (c51622QhBn2 == null) {
                        }
                    }
                }
            }
            break loop0;
        }
        int size2 = arrayList.size();
        for (int i28 = 0; i28 < size2; i28++) {
            C51622Qh c51622QhBn23 = (C51622Qh) arrayList.get(i28);
            int i29 = c51622QhBn23.A00;
            if (i29 == 1) {
                A03(c51622QhBn23);
            } else {
                if (i29 == 2) {
                    int i30 = c51622QhBn23.A02;
                    int i31 = i30 + c51622QhBn23.A01;
                    int i32 = i30;
                    c = '\uffff';
                    int i33 = 0;
                    while (i32 < i31) {
                        RecyclerView recyclerView = ((C43701w1) this.A02).A00;
                        C44C c44cA0m = recyclerView.A0m(i32, true);
                        if (c44cA0m != null) {
                            if (recyclerView.A0E.A04.contains(c44cA0m.A0I)) {
                                if (A06(i32)) {
                                    if (c == 0) {
                                        A02(Bn2(null, 2, i30, i33));
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c = 1;
                                } else {
                                    if (c == 1) {
                                        A03(Bn2(null, 2, i30, i33));
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c = 0;
                                }
                            }
                        }
                        if (z) {
                            i32 -= i33;
                            i31 -= i33;
                            i33 = 1;
                        } else {
                            i33++;
                        }
                        i32++;
                    }
                    if (i33 != c51622QhBn23.A01) {
                        Cli(c51622QhBn23);
                        c51622QhBn23 = Bn2(null, 2, i30, i33);
                    }
                } else if (i29 == 4) {
                    int i34 = c51622QhBn23.A02;
                    int i35 = i34 + c51622QhBn23.A01;
                    c = '\uffff';
                    int i36 = 0;
                    for (int i37 = i34; i37 < i35; i37++) {
                        RecyclerView recyclerView2 = ((C43701w1) this.A02).A00;
                        C44C c44cA0m2 = recyclerView2.A0m(i37, true);
                        if (c44cA0m2 != null) {
                            if (recyclerView2.A0E.A04.contains(c44cA0m2.A0I)) {
                                if (A06(i37)) {
                                    if (c == 0) {
                                        A02(Bn2(c51622QhBn23.A03, 4, i34, i36));
                                        i34 = i37;
                                        i36 = 0;
                                    }
                                    c = 1;
                                } else {
                                    if (c == 1) {
                                        A03(Bn2(c51622QhBn23.A03, 4, i34, i36));
                                        i34 = i37;
                                        i36 = 0;
                                    }
                                    c = 0;
                                }
                            }
                        }
                        i36++;
                    }
                    if (i36 != c51622QhBn23.A01) {
                        Object obj = c51622QhBn23.A03;
                        Cli(c51622QhBn23);
                        c51622QhBn23 = Bn2(obj, 4, i34, i36);
                    }
                } else if (i29 != 8) {
                }
                if (c == 0) {
                    A02(c51622QhBn23);
                }
            }
        }
        arrayList.clear();
    }

    @Override // p000X.InterfaceC880848l
    public C51622Qh Bn2(Object obj, int i, int i2, int i3) {
        C51622Qh c51622Qh = (C51622Qh) this.A01.A3k();
        if (c51622Qh == null) {
            c51622Qh = new C51622Qh();
        }
        c51622Qh.A00 = i;
        c51622Qh.A02 = i2;
        c51622Qh.A01 = i3;
        c51622Qh.A03 = obj;
        return c51622Qh;
    }

    @Override // p000X.InterfaceC880848l
    public void Cli(C51622Qh c51622Qh) {
        c51622Qh.A03 = null;
        this.A01.Cmm(c51622Qh);
    }
}

package p000X;

import com.facebook.litho.ComponentTree;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62362s6 implements C44Y {

    /* renamed from: $t */
    public final int f156$t;
    public final Object A00;

    public C62362s6(Object obj, int i) {
        this.f156$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        if (r7 >= r25) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0122, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0113 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // p000X.C44Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DKS(int i, int i2, int i3, int i4, int i5) {
        int i6;
        if (this.f156$t == 0) {
            ((C44481xR) this.A00).A0O(i, i2, i3, i4, i5);
            return;
        }
        C44291x3 c44291x3 = (C44291x3) this.A00;
        c44291x3.A01 = i;
        c44291x3.A02 = i2;
        c44291x3.A0Z.A02 = false;
        C44291x3.A0K(c44291x3);
        int i7 = c44291x3.A04;
        if (i7 == -1) {
            return;
        }
        int iMax = Math.max(i7, i2 - i);
        int i8 = (int) (iMax * c44291x3.A0L);
        int iMax2 = Math.max(0, i - i8);
        List list = c44291x3.A0g;
        int iMin = Math.min(iMax + i + i8, AnonymousClass001.A05(list));
        if (iMax2 > iMin) {
            return;
        }
        loop0: while (true) {
            C51612Qg c51612Qg = (C51612Qg) list.get(iMax2);
            synchronized (c51612Qg) {
                ComponentTree componentTree = c51612Qg.A01;
                if (componentTree != null) {
                    synchronized (componentTree) {
                        C2HB c2hb = componentTree.A05;
                        if (c2hb != null) {
                            C20B c20b = componentTree.A0X;
                            C24750yX.A0G(c20b, 5);
                            C64652wN c64652wN = c2hb.A09.A0A;
                            if (c64652wN != null) {
                                C0K4 c0k4 = c64652wN.A00;
                                if (!((Map) c0k4.getValue()).isEmpty()) {
                                    Iterator it = ((Map) c0k4.getValue()).keySet().iterator();
                                    while (it.hasNext()) {
                                        Object obj = ((Map) c0k4.getValue()).get(it.next());
                                        if (obj == null) {
                                            break loop0;
                                        }
                                        C64642wM c64642wM = (C64642wM) obj;
                                        List list2 = c64642wM.A03;
                                        int size = list2.size();
                                        for (int i9 = 0; i9 < size; i9++) {
                                            AnonymousClass260 anonymousClass260 = (AnonymousClass260) list2.get(i9);
                                            C41681s6 c41681s6 = anonymousClass260.A05;
                                            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) anonymousClass260.A04;
                                            String strA0O = c41681s6.A0O();
                                            String str = c64642wM.A02;
                                            boolean zA00 = c20b.A00(str, strA0O);
                                            if (!c20b.A00(str, strA0O)) {
                                                int i10 = i2;
                                                C3RD c3rd = (C3RD) c64642wM.A01;
                                                boolean z = i2 > c3rd.A00;
                                                c3rd.A00 = i2;
                                                boolean z2 = i == i2;
                                                int i11 = c3rd.A01;
                                                if (i11 <= 0) {
                                                    if (iMax2 >= i) {
                                                        if (iMax2 <= i10) {
                                                        }
                                                        c20b.A00.put(AbstractC10760Rg.A0b(str, strA0O, '-'), Integer.valueOf(i6));
                                                    }
                                                    if (!zA00) {
                                                    }
                                                } else if (!z) {
                                                    int i12 = i - i11;
                                                    if (z2) {
                                                        if (iMax2 >= i12 && iMax2 <= i) {
                                                            abstractC63432tz.A0X(c41681s6, str);
                                                            i6 = 1;
                                                            c20b.A00.put(AbstractC10760Rg.A0b(str, strA0O, '-'), Integer.valueOf(i6));
                                                        }
                                                    } else if (iMax2 >= i12) {
                                                        if (iMax2 <= i10) {
                                                        }
                                                        c20b.A00.put(AbstractC10760Rg.A0b(str, strA0O, '-'), Integer.valueOf(i6));
                                                    }
                                                    if (!zA00) {
                                                    }
                                                } else if (!z2) {
                                                    if (iMax2 >= i) {
                                                        i10 = i2 + i11;
                                                        if (iMax2 <= i10) {
                                                            try {
                                                                abstractC63432tz.A0X(c41681s6, str);
                                                            } catch (Exception e) {
                                                                C82753sd.A03(c41681s6, e);
                                                            }
                                                            i6 = 1;
                                                        }
                                                        c20b.A00.put(AbstractC10760Rg.A0b(str, strA0O, '-'), Integer.valueOf(i6));
                                                    }
                                                    if (!zA00 && (iMax2 < i || iMax2 > i2)) {
                                                        i6 = 2;
                                                        c20b.A00.put(AbstractC10760Rg.A0b(str, strA0O, '-'), Integer.valueOf(i6));
                                                    }
                                                }
                                            } else if (!zA00) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (iMax2 == iMin) {
                return;
            } else {
                iMax2++;
            }
        }
    }
}

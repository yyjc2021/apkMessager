package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1vq */
/* loaded from: classes2.dex */
public final class C43591vq {
    public int A00;
    public int A01;
    public C45241yk A02;
    public ArrayList A03;
    public final ArrayList A04;
    public final ArrayList A05;
    public final List A06;
    public final /* synthetic */ RecyclerView A07;

    public C43591vq(RecyclerView recyclerView) {
        this.A07 = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.A04 = arrayList;
        this.A03 = null;
        this.A05 = new ArrayList();
        this.A06 = Collections.unmodifiableList(arrayList);
        this.A00 = 2;
        this.A01 = 2;
    }

    public static View A00(C43591vq c43591vq, int i) {
        return c43591vq.A07(i, Long.MAX_VALUE).A0I;
    }

    public static void A01(C43591vq c43591vq) {
        RecyclerView recyclerView;
        C4K7 c4k7;
        C45241yk c45241yk = c43591vq.A02;
        if (c45241yk == null || (c4k7 = (recyclerView = c43591vq.A07).A0H) == null || !recyclerView.A0Z) {
            return;
        }
        c45241yk.A02.add(c4k7);
    }

    public static void A02(C43591vq c43591vq) {
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                A03(c43591vq, size);
            }
        }
        arrayList.clear();
        Interpolator interpolator = RecyclerView.A1G;
        C43641vv c43641vv = c43591vq.A07.A0F;
        int[] iArr = c43641vv.A03;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        c43641vv.A00 = 0;
    }

    @NeverInline
    public static void A03(C43591vq c43591vq, int i) {
        Interpolator interpolator = RecyclerView.A1G;
        ArrayList arrayList = c43591vq.A05;
        c43591vq.A0D((C44C) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public static boolean A04(C43591vq c43591vq, C44C c44c, int i, int i2, long j) {
        c44c.A08 = null;
        RecyclerView recyclerView = c43591vq.A07;
        c44c.A0C = recyclerView;
        int i3 = c44c.A01;
        Interpolator interpolator = RecyclerView.A1G;
        long jNanoTime = System.nanoTime();
        boolean z = false;
        if (j != Long.MAX_VALUE) {
            long j2 = C45241yk.A00(c43591vq.A02, i3).A00;
            if (j2 != 0 && jNanoTime + j2 >= j) {
                return false;
            }
        }
        if ((c44c.A00 & 256) != 0) {
            View view = c44c.A0I;
            recyclerView.attachViewToParent(view, recyclerView.getChildCount(), view.getLayoutParams());
            z = true;
        }
        C4K7 c4k7 = recyclerView.A0H;
        boolean z2 = false;
        if (c44c.A08 == null) {
            z2 = true;
            c44c.A04 = i;
            if (c4k7.A00) {
                c44c.A07 = c4k7.getItemId(i);
            }
            c44c.A00 = (c44c.A00 & (-520)) | 1;
            if (AbstractC11350Tz.A00()) {
                C0T6.A01(String.format("RV onBindViewHolder type=0x%X", AnonymousClass001.A1Z(c44c.A01)), -1163040479);
            }
        }
        c44c.A08 = c4k7;
        c4k7.A0I(c44c, c44c.A04(), i);
        if (z2) {
            List list = c44c.A0E;
            if (list != null) {
                list.clear();
            }
            c44c.A00 &= -1025;
            ViewGroup.LayoutParams layoutParams = c44c.A0I.getLayoutParams();
            if (layoutParams instanceof C46R) {
                ((C46R) layoutParams).A01 = true;
            }
            C0T6.A00(1575935739);
        }
        if (z) {
            recyclerView.detachViewFromParent(c44c.A0I);
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        C51812Rh c51812RhA00 = C45241yk.A00(c43591vq.A02, c44c.A01);
        long j3 = c51812RhA00.A00;
        if (j3 != 0) {
            jNanoTime2 = ((j3 / 4) * 3) + (jNanoTime2 / 4);
        }
        c51812RhA00.A00 = jNanoTime2;
        AccessibilityManager accessibilityManager = recyclerView.A0z;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            View view2 = c44c.A0I;
            if (view2.getImportantForAccessibility() == 0) {
                view2.setImportantForAccessibility(1);
            }
            C43751w7 c43751w7 = recyclerView.A0P;
            if (c43751w7 != null) {
                C0U5 c0u5A0b = c43751w7.A0b();
                if (c0u5A0b instanceof C43761w8) {
                    C43761w8 c43761w8 = (C43761w8) c0u5A0b;
                    C0U5 c0u5A01 = C0AH.A01(view2);
                    if (c0u5A01 != null && c0u5A01 != c43761w8) {
                        c43761w8.A00.put(view2, c0u5A01);
                    }
                }
                C0AH.A0B(view2, c0u5A0b);
            }
        }
        if (recyclerView.mState.A08) {
            c44c.A05 = i2;
        }
        return true;
    }

    public int A05(int i) {
        if (i >= 0) {
            RecyclerView recyclerView = this.A07;
            C43651vw c43651vw = recyclerView.mState;
            if (i < c43651vw.A00()) {
                return !c43651vw.A08 ? i : C43711w2.A01(recyclerView.A0D, i, 0);
            }
        }
        RecyclerView recyclerView2 = this.A07;
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("invalid position ", ". State item count is ", recyclerView2.A0o(), i, recyclerView2.mState.A00()));
    }

    public C45241yk A06() {
        if (this.A02 == null) {
            this.A02 = new C45241yk();
            A01(this);
        }
        return this.A02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x0133, code lost:
    
        r7.A00 = r1 | r7.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0142, code lost:
    
        if (r5.mState.A08 == false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0238, code lost:
    
        if (r7.A07 != r9.getItemId(r7.A04)) goto L374;
     */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0317 A[EDGE_INSN: B:549:0x0317->B:480:0x0317 BREAK  A[LOOP:5: B:470:0x02ef->B:552:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C44C A07(int i, long j) {
        boolean z;
        C44C c44cA08;
        int i2;
        int iA01;
        C44C c44c;
        View view;
        ViewGroup.LayoutParams layoutParams;
        C46R c46r;
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        ArrayList arrayList;
        int size;
        int iA012;
        if (i >= 0) {
            RecyclerView recyclerView = this.A07;
            C43651vw c43651vw = recyclerView.mState;
            if (i < c43651vw.A00()) {
                if (!c43651vw.A08 || (arrayList = this.A03) == null || (size = arrayList.size()) == 0) {
                    z = false;
                    ArrayList arrayList2 = this.A04;
                    int size2 = arrayList2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        c44cA08 = (C44C) arrayList2.get(i3);
                        if ((c44cA08.A00 & 32) == 0) {
                            int i4 = c44cA08.A05;
                            if (i4 == -1) {
                                i4 = c44cA08.A04;
                            }
                            if (i4 == i && (c44cA08.A00 & 4) == 0 && (recyclerView.mState.A08 || !c44cA08.A08())) {
                                i2 = 32;
                                break;
                            }
                        }
                    }
                    C1w5 c1w5 = recyclerView.A0E;
                    List list = c1w5.A04;
                    int size3 = list.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size3) {
                            break;
                        }
                        View view2 = (View) list.get(i5);
                        C44C c44cA082 = RecyclerView.A08(view2);
                        int i6 = c44cA082.A05;
                        if (i6 == -1) {
                            i6 = c44cA082.A04;
                        }
                        if (i6 != i || (c44cA082.A00 & 4) != 0 || c44cA082.A08()) {
                            i5++;
                        } else if (view2 != null) {
                            c44cA08 = RecyclerView.A08(view2);
                            int iIndexOfChild = ((C43731w4) c1w5.A03).A00.indexOfChild(view2);
                            if (iIndexOfChild < 0) {
                                throw AnonymousClass002.A05(view2, "view is not a child, cannot hide ", AnonymousClass001.A0k());
                            }
                            C43741w6 c43741w6 = c1w5.A02;
                            if (!c43741w6.A06(iIndexOfChild)) {
                                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(view2, "trying to unhide a view that was not hidden", AnonymousClass001.A0k()));
                            }
                            c43741w6.A03(iIndexOfChild);
                            C1w5.A02(view2, c1w5);
                            int iA05 = c1w5.A05(view2);
                            if (iA05 == -1) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("layout index should not be -1 after unhiding a view:");
                                sbA0k.append(c44cA08);
                                throw AnonymousClass001.A0Q(recyclerView.A0o(), sbA0k);
                            }
                            c1w5.A08(iA05);
                            A0A(view2);
                            i2 = 8224;
                        }
                    }
                    ArrayList arrayList3 = this.A05;
                    int size4 = arrayList3.size();
                    for (int i7 = 0; i7 < size4; i7++) {
                        c44cA08 = (C44C) arrayList3.get(i7);
                        if ((c44cA08.A00 & 4) == 0) {
                            int i8 = c44cA08.A05;
                            if (i8 == -1) {
                                i8 = c44cA08.A04;
                            }
                            if (i8 == i) {
                                View view3 = c44cA08.A0I;
                                if (view3.getParent() == null || view3.getParent() == c44cA08.A0C) {
                                    arrayList3.remove(i7);
                                    if (!c44cA08.A08()) {
                                        int i9 = c44cA08.A04;
                                        if (i9 < 0 || i9 >= recyclerView.A0H.getItemCount()) {
                                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                            sbA0k2.append("Inconsistency detected. Invalid view holder adapter position");
                                            sbA0k2.append(c44cA08);
                                            throw new IndexOutOfBoundsException(AnonymousClass001.A0e(recyclerView.A0o(), sbA0k2));
                                        }
                                        if (recyclerView.mState.A08 || recyclerView.A0H.getItemViewType(c44cA08.A04) == c44cA08.A01) {
                                            C4K7 c4k7 = recyclerView.A0H;
                                            if (c4k7.A00) {
                                            }
                                            z = true;
                                        }
                                        int i10 = c44cA08.A00 | 4;
                                        c44cA08.A00 = i10;
                                        if (c44cA08.A09 != null) {
                                            recyclerView.removeDetachedView(c44cA08.A0I, false);
                                            c44cA08.A09.A0C(c44cA08);
                                        } else if ((i10 & 32) != 0) {
                                            c44cA08.A00 = i10 & (-33);
                                        }
                                        A0B(c44cA08);
                                        iA01 = C43711w2.A01(recyclerView.A0D, i, 0);
                                        if (iA01 >= 0 || iA01 >= recyclerView.A0H.getItemCount()) {
                                            throw new IndexOutOfBoundsException(AbstractC10760Rg.A10("Inconsistency detected. Invalid item position ", "(offset:", ").state:", recyclerView.A0o(), i, iA01, recyclerView.mState.A00()));
                                        }
                                        int itemViewType = recyclerView.A0H.getItemViewType(iA01);
                                        C4K7 c4k72 = recyclerView.A0H;
                                        if (c4k72.A00) {
                                            long itemId = c4k72.getItemId(iA01);
                                            int size5 = arrayList2.size();
                                            while (true) {
                                                size5--;
                                                if (size5 >= 0) {
                                                    c44cA08 = (C44C) arrayList2.get(size5);
                                                    if (c44cA08.A07 == itemId && (c44cA08.A00 & 32) == 0) {
                                                        if (itemViewType == c44cA08.A01) {
                                                            int i11 = c44cA08.A00 | 32;
                                                            c44cA08.A00 = i11;
                                                            if (c44cA08.A08() && !recyclerView.mState.A08) {
                                                                c44cA08.A00 = (i11 & (-15)) | 2;
                                                            }
                                                        } else {
                                                            arrayList2.remove(size5);
                                                            View view4 = c44cA08.A0I;
                                                            recyclerView.removeDetachedView(view4, false);
                                                            C44C c44cA083 = RecyclerView.A08(view4);
                                                            c44cA083.A09 = null;
                                                            c44cA083.A0G = false;
                                                            c44cA083.A00 &= -33;
                                                            A0B(c44cA083);
                                                        }
                                                    }
                                                } else {
                                                    ArrayList arrayList4 = this.A05;
                                                    int size6 = arrayList4.size();
                                                    while (true) {
                                                        size6--;
                                                        if (size6 < 0) {
                                                            break;
                                                        }
                                                        c44cA08 = (C44C) arrayList4.get(size6);
                                                        if (c44cA08.A07 == itemId) {
                                                            View view5 = c44cA08.A0I;
                                                            if (view5.getParent() == null || view5.getParent() == c44cA08.A0C) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    if (itemViewType == c44cA08.A01) {
                                                        arrayList4.remove(size6);
                                                    } else {
                                                        A03(this, size6);
                                                    }
                                                }
                                            }
                                            c44cA08.A04 = iA01;
                                            z = true;
                                        }
                                        C51812Rh c51812Rh = (C51812Rh) A06().A01.get(itemViewType);
                                        if (c51812Rh != null) {
                                            ArrayList arrayList5 = c51812Rh.A02;
                                            if (!arrayList5.isEmpty()) {
                                                int size7 = arrayList5.size();
                                                do {
                                                    size7--;
                                                    if (size7 < 0) {
                                                        break;
                                                    }
                                                    c44c = (C44C) arrayList5.get(size7);
                                                    view = c44c.A0I;
                                                    if (view.getParent() == null) {
                                                        break;
                                                    }
                                                } while (view.getParent() != c44c.A0C);
                                                c44cA08 = (C44C) arrayList5.remove(size7);
                                                if (c44cA08 != null) {
                                                    c44cA08.A05();
                                                } else {
                                                    long jNanoTime = System.nanoTime();
                                                    if (j != Long.MAX_VALUE) {
                                                        long j2 = C45241yk.A00(this.A02, itemViewType).A01;
                                                        if (j2 != 0 && jNanoTime + j2 >= j) {
                                                            return null;
                                                        }
                                                    }
                                                    C4K7 c4k73 = recyclerView.A0H;
                                                    try {
                                                        if (AbstractC11350Tz.A00()) {
                                                            C0T6.A01(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(itemViewType)), 586393132);
                                                        }
                                                        c44cA08 = c4k73.Byn(recyclerView, itemViewType);
                                                        View view6 = c44cA08.A0I;
                                                        if (view6.getParent() != null) {
                                                            throw AnonymousClass001.A0P("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                                                        }
                                                        c44cA08.A01 = itemViewType;
                                                        C0T6.A00(-735632181);
                                                        RecyclerView recyclerViewA09 = RecyclerView.A09(view6);
                                                        if (recyclerViewA09 != null) {
                                                            c44cA08.A0D = new WeakReference(recyclerViewA09);
                                                        }
                                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                                        C51812Rh c51812RhA00 = C45241yk.A00(this.A02, itemViewType);
                                                        long j3 = c51812RhA00.A01;
                                                        if (j3 != 0) {
                                                            jNanoTime2 = ((j3 / 4) * 3) + (jNanoTime2 / 4);
                                                        }
                                                        c51812RhA00.A01 = jNanoTime2;
                                                    } catch (Throwable th) {
                                                        C0T6.A00(-200194565);
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    iA01 = C43711w2.A01(recyclerView.A0D, i, 0);
                    if (iA01 >= 0) {
                    }
                    throw new IndexOutOfBoundsException(AbstractC10760Rg.A10("Inconsistency detected. Invalid item position ", "(offset:", ").state:", recyclerView.A0o(), i, iA01, recyclerView.mState.A00()));
                }
                int i12 = 0;
                while (true) {
                    if (i12 < size) {
                        c44cA08 = (C44C) arrayList.get(i12);
                        if ((c44cA08.A00 & 32) == 0) {
                            int i13 = c44cA08.A05;
                            if (i13 == -1) {
                                i13 = c44cA08.A04;
                            }
                            if (i13 == i) {
                                break;
                            }
                        }
                        i12++;
                    } else {
                        C4K7 c4k74 = recyclerView.A0H;
                        if (c4k74.A00 && (iA012 = C43711w2.A01(recyclerView.A0D, i, 0)) > 0 && iA012 < c4k74.getItemCount()) {
                            long itemId2 = recyclerView.A0H.getItemId(iA012);
                            for (int i14 = 0; i14 < size; i14++) {
                                c44cA08 = (C44C) this.A03.get(i14);
                                if ((c44cA08.A00 & 32) != 0 || c44cA08.A07 != itemId2) {
                                }
                            }
                        }
                    }
                }
                c44cA08.A00 |= 32;
                z = true;
                if (z) {
                    C43651vw c43651vw2 = recyclerView.mState;
                    if (!c43651vw2.A08) {
                        int i15 = c44cA08.A00;
                        if ((8192 & i15) != 0) {
                            c44cA08.A00 = i15 & (-8193);
                            if (c43651vw2.A0B) {
                                C4FK.A04(c44cA08);
                                c44cA08.A04();
                                C110505Gb c110505Gb = new C110505Gb();
                                c110505Gb.A00(c44cA08);
                                recyclerView.A1C(c110505Gb, c44cA08);
                            }
                        }
                    }
                }
                if (!recyclerView.mState.A08 || (c44cA08.A00 & 1) == 0) {
                    int i16 = c44cA08.A00;
                    boolean zA04 = ((i16 & 1) != 0 && (i16 & 2) == 0 && (i16 & 4) == 0) ? false : A04(this, c44cA08, C43711w2.A01(recyclerView.A0D, i, 0), i, j);
                    View view7 = c44cA08.A0I;
                    layoutParams = view7.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
                    } else {
                        if (recyclerView.checkLayoutParams(layoutParams)) {
                            c46r = (C46R) layoutParams;
                            c46r.A00 = c44cA08;
                            c46r.A02 = z && zA04;
                            return c44cA08;
                        }
                        layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                    }
                    c46r = (C46R) layoutParamsGenerateLayoutParams;
                    view7.setLayoutParams(c46r);
                    c46r.A00 = c44cA08;
                    c46r.A02 = z && zA04;
                    return c44cA08;
                }
                c44cA08.A05 = i;
                View view72 = c44cA08.A0I;
                layoutParams = view72.getLayoutParams();
                if (layoutParams != null) {
                }
                c46r = (C46R) layoutParamsGenerateLayoutParams;
                view72.setLayoutParams(c46r);
                c46r.A00 = c44cA08;
                c46r.A02 = z && zA04;
                return c44cA08;
            }
        }
        RecyclerView recyclerView2 = this.A07;
        throw new IndexOutOfBoundsException(AbstractC10760Rg.A10("Invalid item position ", "(", "). Item count:", recyclerView2.A0o(), i, i, recyclerView2.mState.A00()));
    }

    public void A08() {
        AbstractC882949k abstractC882949k = this.A07.A0K;
        this.A01 = this.A00 + (abstractC882949k != null ? abstractC882949k.A02 : 0);
        ArrayList arrayList = this.A05;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0 || arrayList.size() <= this.A01) {
                return;
            } else {
                A03(this, size);
            }
        }
    }

    public void A09(View view) {
        C44C c44cA08 = RecyclerView.A08(view);
        if ((c44cA08.A00 & 256) != 0) {
            this.A07.removeDetachedView(view, false);
        }
        C43591vq c43591vq = c44cA08.A09;
        if (c43591vq != null) {
            c43591vq.A0C(c44cA08);
        } else {
            int i = c44cA08.A00;
            if ((i & 32) != 0) {
                c44cA08.A00 = i & (-33);
            }
        }
        A0B(c44cA08);
        RecyclerView recyclerView = this.A07;
        if (recyclerView.A0J != null) {
            if ((c44cA08.A00 & 16) != 0 || c44cA08.A0I.hasTransientState()) {
                recyclerView.A0J.A0A(c44cA08);
            }
        }
    }

    public void A0A(View view) {
        ArrayList arrayListA0t;
        C4FK c4fk;
        C44C c44cA08 = RecyclerView.A08(view);
        int i = c44cA08.A00;
        if ((i & 12) != 0 || (i & 2) == 0 || (c4fk = this.A07.A0J) == null || c4fk.A0H(c44cA08, c44cA08.A04())) {
            if ((c44cA08.A00 & 4) != 0 && !c44cA08.A08()) {
                RecyclerView recyclerView = this.A07;
                if (!recyclerView.A0H.A00) {
                    throw AbstractC10760Rg.A04("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.", recyclerView.A0o());
                }
            }
            c44cA08.A09 = this;
            c44cA08.A0G = false;
            arrayListA0t = this.A04;
        } else {
            arrayListA0t = this.A03;
            if (arrayListA0t == null) {
                arrayListA0t = AnonymousClass001.A0t();
                this.A03 = arrayListA0t;
            }
            c44cA08.A09 = this;
            c44cA08.A0G = true;
        }
        arrayListA0t.add(c44cA08);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00ae A[EDGE_INSN: B:157:0x00ae->B:136:0x00ae BREAK  A[LOOP:1: B:126:0x008c->B:159:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(C44C c44c) {
        boolean z;
        int i;
        boolean z2 = true;
        if (!(c44c.A09 != null)) {
            View view = c44c.A0I;
            if (view.getParent() == null) {
                int i2 = c44c.A00;
                if ((i2 & 256) != 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                    sbA0k.append(c44c);
                    throw AnonymousClass001.A0M(this.A07.A0o(), sbA0k);
                }
                if (c44c.A09()) {
                    throw AbstractC10760Rg.A04("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.", this.A07.A0o());
                }
                if ((i2 & 16) == 0) {
                    z = view.hasTransientState();
                }
                RecyclerView recyclerView = this.A07;
                C4K7 c4k7 = recyclerView.A0H;
                if (!(c4k7 != null && z && c4k7.A0G(c44c)) && ((c44c.A00 & 16) != 0 || view.hasTransientState())) {
                    z2 = false;
                } else {
                    int i3 = this.A01;
                    if (i3 <= 0 || (526 & c44c.A00) != 0) {
                        A0D(c44c, true);
                    } else {
                        ArrayList arrayList = this.A05;
                        int size = arrayList.size();
                        if (size >= i3) {
                            A03(this, 0);
                            size--;
                        }
                        if (size > 0) {
                            C43641vv c43641vv = recyclerView.A0F;
                            int i4 = c44c.A04;
                            int[] iArr = c43641vv.A03;
                            if (iArr != null) {
                                int i5 = c43641vv.A00 * 2;
                                for (int i6 = 0; i6 < i5; i6 += 2) {
                                    if (iArr[i6] == i4) {
                                        break;
                                    }
                                }
                                loop1: while (true) {
                                    size--;
                                    if (size >= 0) {
                                        break;
                                    }
                                    int i7 = ((C44C) arrayList.get(size)).A04;
                                    int[] iArr2 = c43641vv.A03;
                                    if (iArr2 == null) {
                                        break;
                                    }
                                    int i8 = c43641vv.A00 * 2;
                                    while (i < i8) {
                                        i = iArr2[i] != i7 ? i + 2 : 0;
                                    }
                                    break loop1;
                                }
                                size++;
                            } else {
                                loop1: while (true) {
                                    size--;
                                    if (size >= 0) {
                                    }
                                }
                                size++;
                            }
                        }
                        arrayList.add(size, c44c);
                        z = true;
                        z2 = false;
                    }
                }
                recyclerView.A13.A05(c44c);
                if (z || z2 || !z) {
                    return;
                }
                C5GW.A01(view);
                c44c.A08 = null;
                c44c.A0C = null;
                return;
            }
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Scrapped or attached views may not be recycled. isScrap:");
        sbA0k2.append(AnonymousClass001.A1S(c44c.A09));
        sbA0k2.append(" isAttached:");
        sbA0k2.append(c44c.A0I.getParent() != null);
        throw AnonymousClass001.A0M(this.A07.A0o(), sbA0k2);
    }

    public void A0C(C44C c44c) {
        (c44c.A0G ? this.A03 : this.A04).remove(c44c);
        c44c.A09 = null;
        c44c.A0G = false;
        c44c.A00 &= -33;
    }

    public void A0D(C44C c44c, boolean z) {
        Interpolator interpolator = RecyclerView.A1G;
        if (c44c.A0D != null) {
            RecyclerView.A0Q(c44c);
        }
        View view = c44c.A0I;
        RecyclerView recyclerView = this.A07;
        C43751w7 c43751w7 = recyclerView.A0P;
        if (c43751w7 != null) {
            C0U5 c0u5A0b = c43751w7.A0b();
            C0AH.A0B(view, c0u5A0b instanceof C43761w8 ? (C0U5) ((C43761w8) c0u5A0b).A00.remove(view) : null);
        }
        if (z) {
            List list = recyclerView.A18;
            if (0 < list.size()) {
                list.get(0);
                throw AnonymousClass001.A0R("onViewRecycled");
            }
            C4K7 c4k7 = recyclerView.A0H;
            if (c4k7 != null) {
                c4k7.A0F(c44c);
            }
            if (recyclerView.mState != null) {
                recyclerView.A13.A05(c44c);
            }
        }
        c44c.A08 = null;
        c44c.A0C = null;
        C45241yk c45241ykA06 = A06();
        int i = c44c.A01;
        ArrayList arrayList = C45241yk.A00(c45241ykA06, i).A02;
        c45241ykA06.A01.get(i);
        if (5 <= arrayList.size()) {
            C5GW.A01(view);
        } else {
            c44c.A05();
            arrayList.add(c44c);
        }
    }
}

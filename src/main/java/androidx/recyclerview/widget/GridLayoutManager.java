package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import p000X.AbstractC10760Rg;
import p000X.AbstractC882949k;
import p000X.AnonymousClass001;
import p000X.C0QJ;
import p000X.C11760Vo;
import p000X.C121085nB;
import p000X.C18O;
import p000X.C1w9;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C44201wu;
import p000X.C44211wv;
import p000X.C44441xN;
import p000X.C44C;
import p000X.C46R;
import p000X.C4K7;
import p000X.C4NQ;
import p000X.C64K;

/* loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public static final Set A0B = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    public int A00;
    public int A01;
    public int A02;
    public C4NQ A03;
    public boolean A04;
    public int[] A05;
    public View[] A06;
    public int A07;
    public final Rect A08;
    public final SparseIntArray A09;
    public final SparseIntArray A0A;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A04 = false;
        this.A02 = -1;
        this.A0A = new SparseIntArray();
        this.A09 = new SparseIntArray();
        this.A03 = new C121085nB();
        this.A08 = new Rect();
        this.A07 = -1;
        this.A01 = -1;
        this.A00 = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1w9.A00, i, i2);
        typedArrayObtainStyledAttributes.getInt(0, 1);
        int i3 = typedArrayObtainStyledAttributes.getInt(10, 1);
        typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        A25(i3);
    }

    private int A00(int i) {
        int i2 = ((LinearLayoutManager) this).A01;
        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
        return i2 == 0 ? A0E(this, recyclerView.A10, recyclerView.mState, i) : A0F(this, recyclerView.A10, recyclerView.mState, i);
    }

    private int A05(int i) {
        int i2 = ((LinearLayoutManager) this).A01;
        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
        return i2 == 1 ? A0E(this, recyclerView.A10, recyclerView.mState, i) : A0F(this, recyclerView.A10, recyclerView.mState, i);
    }

    public static int A0E(GridLayoutManager gridLayoutManager, C43591vq c43591vq, C43651vw c43651vw, int i) {
        int i2;
        int i3;
        int i4;
        int iA00;
        if (c43651vw.A08) {
            int iA05 = c43591vq.A05(i);
            if (iA05 == -1) {
                Log.w("GridLayoutManager", AbstractC10760Rg.A0V("Cannot find span size for pre layout position. ", i));
                return 0;
            }
            C4NQ c4nq = gridLayoutManager.A03;
            i2 = gridLayoutManager.A02;
            i3 = 0;
            i4 = 0;
            iA00 = c4nq.A00(iA05);
            for (int i5 = 0; i5 < iA05; i5++) {
                int iA002 = c4nq.A00(i5);
                i4 += iA002;
                if (i4 == i2) {
                    i3++;
                    i4 = 0;
                } else if (i4 > i2) {
                    i3++;
                    i4 = iA002;
                }
            }
        } else {
            C4NQ c4nq2 = gridLayoutManager.A03;
            i2 = gridLayoutManager.A02;
            i3 = 0;
            i4 = 0;
            iA00 = c4nq2.A00(i);
            for (int i6 = 0; i6 < i; i6++) {
                int iA003 = c4nq2.A00(i6);
                i4 += iA003;
                if (i4 == i2) {
                    i3++;
                    i4 = 0;
                } else if (i4 > i2) {
                    i3++;
                    i4 = iA003;
                }
            }
        }
        return i4 + iA00 > i2 ? i3 + 1 : i3;
    }

    public static int A0F(GridLayoutManager gridLayoutManager, C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (!c43651vw.A08) {
            return gridLayoutManager.A03.A01(i, gridLayoutManager.A02);
        }
        int i2 = gridLayoutManager.A09.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iA05 = c43591vq.A05(i);
        if (iA05 != -1) {
            return gridLayoutManager.A03.A01(iA05, gridLayoutManager.A02);
        }
        Log.w("GridLayoutManager", AbstractC10760Rg.A0V("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:", i));
        return 0;
    }

    private int A0G(C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (!c43651vw.A08) {
            return this.A03.A00(i);
        }
        int i2 = this.A0A.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iA05 = c43591vq.A05(i);
        if (iA05 != -1) {
            return this.A03.A00(iA05);
        }
        Log.w("GridLayoutManager", AbstractC10760Rg.A0V("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:", i));
        return 1;
    }

    private HashSet A0H(int i, int i2) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
        int iA0G = A0G(recyclerView.A10, recyclerView.mState, i2);
        for (int i3 = i; i3 < i + iA0G; i3++) {
            hashSetA0x.add(Integer.valueOf(i3));
        }
        return hashSetA0x;
    }

    private void A0I() {
        View[] viewArr = this.A06;
        if (viewArr == null || viewArr.length != this.A02) {
            this.A06 = new View[this.A02];
        }
    }

    private void A0J() {
        int iA0X;
        int iA0a;
        if (((LinearLayoutManager) this).A01 == 1) {
            iA0X = ((AbstractC882949k) this).A03 - A0Z();
            iA0a = A0Y();
        } else {
            iA0X = ((AbstractC882949k) this).A00 - A0X();
            iA0a = A0a();
        }
        A0M(iA0X - iA0a);
    }

    private void A0M(int i) {
        int i2;
        int length;
        int[] iArr = this.A05;
        int i3 = this.A02;
        if (iArr == null || (length = iArr.length) != i3 + 1 || iArr[length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.A05 = iArr;
    }

    private void A0N(View view, int i, int i2, boolean z) {
        C46R c46r = (C46R) view.getLayoutParams();
        if (z) {
            if (this.A0D && AbstractC882949k.A0A(view.getMeasuredWidth(), i, ((ViewGroup.LayoutParams) c46r).width) && AbstractC882949k.A0A(view.getMeasuredHeight(), i2, ((ViewGroup.LayoutParams) c46r).height)) {
                return;
            }
        } else if (!A16(view, c46r, i, i2)) {
            return;
        }
        view.measure(i, i2);
    }

    private void A0O(View view, int i, boolean z) {
        int i2;
        int iA02;
        int iA022;
        C64K c64k = (C64K) view.getLayoutParams();
        Rect rect = c64k.A03;
        int i3 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c64k).topMargin + ((ViewGroup.MarginLayoutParams) c64k).bottomMargin;
        int i4 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c64k).leftMargin + ((ViewGroup.MarginLayoutParams) c64k).rightMargin;
        int i5 = c64k.A00;
        int i6 = c64k.A01;
        if (((LinearLayoutManager) this).A01 == 1 && A24()) {
            int[] iArr = this.A05;
            int i7 = this.A02 - i5;
            i2 = iArr[i7] - iArr[i7 - i6];
        } else {
            int[] iArr2 = this.A05;
            i2 = iArr2[i6 + i5] - iArr2[i5];
        }
        if (((LinearLayoutManager) this).A01 == 1) {
            iA022 = AbstractC882949k.A02(i2, i, i4, ((ViewGroup.LayoutParams) c64k).width, false);
            iA02 = AbstractC882949k.A02(((LinearLayoutManager) this).A06.A07(), ((AbstractC882949k) this).A01, i3, ((ViewGroup.LayoutParams) c64k).height, true);
        } else {
            iA02 = AbstractC882949k.A02(i2, i, i3, ((ViewGroup.LayoutParams) c64k).height, false);
            iA022 = AbstractC882949k.A02(((LinearLayoutManager) this).A06.A07(), ((AbstractC882949k) this).A04, i4, ((ViewGroup.LayoutParams) c64k).width, true);
        }
        A0N(view, iA022, iA02, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:525:0x00b4, code lost:
    
        r13.A01 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0129, code lost:
    
        if (r8 != (-1)) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x01f0, code lost:
    
        if (r8 == (-1)) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x0218, code lost:
    
        A1T(r8);
        r13.A07 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x021d, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:563:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0284  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A19(int i, Bundle bundle) {
        C44C c44cA0n;
        int iA00;
        int iA05;
        if (i != ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0a.A03).getId()) {
            if (i == 16908343 && bundle != null) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i2 != -1 && i3 != -1) {
                    int itemCount = ((AbstractC882949k) this).A07.A0H.getItemCount();
                    for (int i4 = 0; i4 < itemCount; i4++) {
                        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
                        int iA0F = A0F(this, recyclerView.A10, recyclerView.mState, i4);
                        RecyclerView recyclerView2 = ((AbstractC882949k) this).A07;
                        int iA0E = A0E(this, recyclerView2.A10, recyclerView2.mState, i4);
                        if (((LinearLayoutManager) this).A01 == 1) {
                            if (iA0F == i3 && iA0E == i2) {
                                if (i4 > -1) {
                                    CuE(i4, 0);
                                    return true;
                                }
                            }
                        } else if (iA0F == i2 && iA0E == i3) {
                            if (i4 > -1) {
                            }
                        }
                    }
                }
                return false;
            }
            return super.A19(i, bundle);
        }
        if (i != -1) {
            int i5 = 0;
            while (true) {
                if (i5 >= A0V()) {
                    break;
                }
                View viewA0g = A0g(i5);
                viewA0g.getClass();
                if (viewA0g.isAccessibilityFocused()) {
                    View viewA0g2 = A0g(i5);
                    if (viewA0g2 != null && bundle != null) {
                        int i6 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                        if (A0B.contains(Integer.valueOf(i6)) && (c44cA0n = ((AbstractC882949k) this).A07.A0n(viewA0g2)) != null) {
                            int iA02 = c44cA0n.A02();
                            int iA052 = A05(iA02);
                            int iA002 = A00(iA02);
                            if (iA052 >= 0 && iA002 >= 0) {
                                if (!C18O.A1Z(A0H(A05(iA02), iA02), this.A01) || !C18O.A1Z(A0H(A00(iA02), iA02), this.A00)) {
                                    this.A01 = iA052;
                                    this.A00 = iA002;
                                }
                                int i7 = this.A01;
                                if (i7 == -1) {
                                    i7 = iA052;
                                }
                                int i8 = this.A00;
                                if (i8 != -1) {
                                    iA002 = i8;
                                }
                                if (i6 != 17) {
                                    if (i6 == 33) {
                                        iA02--;
                                        while (iA02 >= 0) {
                                            int iA053 = A05(iA02);
                                            int iA003 = A00(iA02);
                                            if (iA053 < 0 || iA003 < 0) {
                                                break;
                                            }
                                            if (((LinearLayoutManager) this).A01 != 1) {
                                                if (iA053 < i7 && iA003 == iA002) {
                                                    iA053 = AnonymousClass001.A01(Collections.max(A0H(A05(iA02), iA02)));
                                                    this.A01 = iA053;
                                                    break;
                                                }
                                                iA02--;
                                            } else {
                                                if (iA053 < i7 && C18O.A1Z(A0H(A00(iA02), iA02), iA002)) {
                                                    this.A01 = iA053;
                                                    break;
                                                }
                                                iA02--;
                                            }
                                        }
                                    } else if (i6 == 66) {
                                        while (true) {
                                            iA02++;
                                            if (iA02 >= A0W()) {
                                                break;
                                            }
                                            int iA054 = A05(iA02);
                                            iA00 = A00(iA02);
                                            if (iA054 < 0 || iA00 < 0) {
                                                break;
                                            }
                                            if (((LinearLayoutManager) this).A01 == 1) {
                                                if ((iA054 == i7 && iA00 > iA002) || iA054 > i7) {
                                                    break;
                                                }
                                            } else {
                                                if (iA00 > iA002 && C18O.A1Z(A0H(A05(iA02), iA02), i7)) {
                                                    break;
                                                }
                                            }
                                        }
                                        this.A00 = iA00;
                                    } else if (i6 == 130) {
                                        while (true) {
                                            iA02++;
                                            if (iA02 >= A0W()) {
                                                break;
                                            }
                                            iA05 = A05(iA02);
                                            int iA004 = A00(iA02);
                                            if (iA05 < 0 || iA004 < 0) {
                                                break;
                                            }
                                            if (((LinearLayoutManager) this).A01 == 1) {
                                                if (iA05 > i7 && (iA004 == iA002 || C18O.A1Z(A0H(A00(iA02), iA02), iA002))) {
                                                    break;
                                                }
                                            } else {
                                                if (iA05 > i7 && iA004 == iA002) {
                                                    iA05 = A05(iA02);
                                                    break;
                                                }
                                            }
                                        }
                                        this.A01 = iA05;
                                    }
                                    if (((LinearLayoutManager) this).A01 == 0) {
                                        if (i6 == 17) {
                                            TreeMap treeMap = new TreeMap(Collections.reverseOrder());
                                            int i9 = 0;
                                            loop2: while (true) {
                                                if (i9 < A0W()) {
                                                    Iterator it = A0H(A05(i9), i9).iterator();
                                                    while (it.hasNext()) {
                                                        Number number = (Number) it.next();
                                                        if (number.intValue() < 0) {
                                                            break loop2;
                                                        }
                                                        AnonymousClass001.A1E(number, treeMap, i9);
                                                    }
                                                    i9++;
                                                } else {
                                                    for (Number number2 : treeMap.keySet()) {
                                                        int iIntValue = number2.intValue();
                                                        if (iIntValue < iA052) {
                                                            iA02 = AnonymousClass001.A01(treeMap.get(number2));
                                                            this.A01 = iIntValue;
                                                            this.A00 = A00(iA02);
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (i6 == 66) {
                                            TreeMap treeMap2 = new TreeMap();
                                            int i10 = 0;
                                            loop5: while (true) {
                                                if (i10 < A0W()) {
                                                    Iterator it2 = A0H(A05(i10), i10).iterator();
                                                    while (it2.hasNext()) {
                                                        Number number3 = (Number) it2.next();
                                                        if (number3.intValue() < 0) {
                                                            break loop5;
                                                        }
                                                        if (!treeMap2.containsKey(number3)) {
                                                            AnonymousClass001.A1E(number3, treeMap2, i10);
                                                        }
                                                    }
                                                    i10++;
                                                } else {
                                                    for (Number number4 : treeMap2.keySet()) {
                                                        int iIntValue2 = number4.intValue();
                                                        if (iIntValue2 > iA052) {
                                                            iA02 = AnonymousClass001.A01(treeMap2.get(number4));
                                                            this.A01 = iIntValue2;
                                                            this.A00 = 0;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    iA02--;
                                    while (iA02 >= 0) {
                                        int iA055 = A05(iA02);
                                        int iA005 = A00(iA02);
                                        if (iA055 < 0 || iA005 < 0) {
                                            break;
                                        }
                                        if (((LinearLayoutManager) this).A01 != 1) {
                                            if (C18O.A1Z(A0H(A05(iA02), iA02), i7) && iA005 < iA002) {
                                                this.A00 = iA005;
                                                break;
                                            }
                                            iA02--;
                                        } else {
                                            if ((iA055 == i7 && iA005 < iA002) || iA055 < i7) {
                                                this.A01 = iA055;
                                                this.A00 = iA005;
                                                break;
                                            }
                                            iA02--;
                                        }
                                    }
                                    if (((LinearLayoutManager) this).A01 == 0) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i5++;
                }
            }
            return false;
        }
        return super.A19(i, bundle);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        A0J();
        A0I();
        return super.A1C(c43591vq, c43651vw, i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        A0J();
        A0I();
        return super.A1D(c43591vq, c43651vw, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00c9 A[SYNTHETIC] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A1L(View view, C43591vq c43591vq, C43651vw c43651vw, int i) {
        View viewA0k;
        boolean z;
        RecyclerView recyclerView = ((AbstractC882949k) this).A07;
        View view2 = null;
        if (recyclerView == null || (viewA0k = recyclerView.A0k(view)) == null || ((AbstractC882949k) this).A05.A04.contains(viewA0k)) {
            viewA0k = null;
        }
        View view3 = null;
        if (viewA0k != null) {
            C64K c64k = (C64K) viewA0k.getLayoutParams();
            int i2 = c64k.A00;
            int i3 = i2 + c64k.A01;
            if (super.A1L(view, c43591vq, c43651vw, i) != null) {
                boolean zA1P = AnonymousClass001.A1P(A1u(i), 1);
                boolean z2 = ((LinearLayoutManager) this).A08;
                int iA0V = A0V();
                int i4 = 0;
                int i5 = 1;
                if (zA1P != z2) {
                    i4 = iA0V - 1;
                    iA0V = -1;
                    i5 = -1;
                }
                if (((LinearLayoutManager) this).A01 == 1) {
                    boolean z3 = A24();
                    int iA0E = A0E(this, c43591vq, c43651vw, i4);
                    int i6 = 0;
                    int i7 = -1;
                    int i8 = -1;
                    int i9 = 0;
                    while (i4 != iA0V) {
                        int iA0E2 = A0E(this, c43591vq, c43651vw, i4);
                        View viewA0g = A0g(i4);
                        if (viewA0g == viewA0k) {
                            break;
                        }
                        if (!viewA0g.hasFocusable() || iA0E2 == iA0E) {
                            C64K c64k2 = (C64K) viewA0g.getLayoutParams();
                            int i10 = c64k2.A00;
                            int i11 = i10 + c64k2.A01;
                            if (viewA0g.hasFocusable() && i10 == i2 && i11 == i3) {
                                return viewA0g;
                            }
                            if ((!viewA0g.hasFocusable() || view3 != null) && (viewA0g.hasFocusable() || view2 != null)) {
                                int iMin = Math.min(i11, i3) - Math.max(i10, i2);
                                if (viewA0g.hasFocusable()) {
                                    if (iMin > i6) {
                                        boolean zHasFocusable = viewA0g.hasFocusable();
                                        int i12 = c64k2.A00;
                                        int iMin2 = Math.min(i11, i3);
                                        int iMax = Math.max(i10, i2);
                                        if (zHasFocusable) {
                                            i6 = iMin2 - iMax;
                                            i7 = i12;
                                            view3 = viewA0g;
                                        } else {
                                            i9 = iMin2 - iMax;
                                            i8 = i12;
                                            view2 = viewA0g;
                                        }
                                    } else if (iMin == i6) {
                                        z = true;
                                        if (i10 <= i7) {
                                            z = false;
                                        }
                                        if (z3 != z) {
                                        }
                                    }
                                } else if (view3 == null) {
                                    z = true;
                                    if (!((AbstractC882949k) this).A08.A01(viewA0g) || !((AbstractC882949k) this).A09.A01(viewA0g)) {
                                        if (iMin <= i9) {
                                            if (iMin == i9) {
                                                if (i10 <= i8) {
                                                }
                                                if (z3 != z) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (view3 != null) {
                            break;
                        }
                        i4 += i5;
                    }
                    if (view3 == null) {
                        return view2;
                    }
                }
            }
        }
        return view3;
    }

    @Override // p000X.AbstractC882949k
    public C46R A1O(ViewGroup.LayoutParams layoutParams) {
        C64K c64k = layoutParams instanceof ViewGroup.MarginLayoutParams ? new C64K((ViewGroup.MarginLayoutParams) layoutParams) : new C64K(layoutParams);
        c64k.A00 = -1;
        c64k.A01 = 0;
        return c64k;
    }

    @Override // p000X.AbstractC882949k
    public void A1V(Rect rect, int i, int i2) {
        int iA01;
        int iA012;
        if (this.A05 == null) {
            super.A1V(rect, i, i2);
        }
        int iA0Y = A0Y() + A0Z();
        int iA0a = A0a() + A0X();
        if (((LinearLayoutManager) this).A01 == 1) {
            iA012 = AbstractC882949k.A01(i2, rect.height() + iA0a, ((AbstractC882949k) this).A07.getMinimumHeight());
            int[] iArr = this.A05;
            iA01 = AbstractC882949k.A01(i, iArr[iArr.length - 1] + iA0Y, ((AbstractC882949k) this).A07.getMinimumWidth());
        } else {
            iA01 = AbstractC882949k.A01(i, rect.width() + iA0Y, ((AbstractC882949k) this).A07.getMinimumWidth());
            int[] iArr2 = this.A05;
            iA012 = AbstractC882949k.A01(i2, iArr2[iArr2.length - 1] + iA0a, ((AbstractC882949k) this).A07.getMinimumHeight());
        }
        ((AbstractC882949k) this).A07.setMeasuredDimension(iA01, iA012);
    }

    @Override // p000X.AbstractC882949k
    public void A1X(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C64K)) {
            super.A0t(view, accessibilityNodeInfoCompat);
            return;
        }
        C64K c64k = (C64K) layoutParams;
        int iA0E = A0E(this, c43591vq, c43651vw, c64k.A00());
        int i = ((LinearLayoutManager) this).A01;
        int i2 = c64k.A00;
        int i3 = c64k.A01;
        accessibilityNodeInfoCompat.A0H(i == 0 ? C11760Vo.A00(i2, i3, iA0E, 1, false, false) : C11760Vo.A00(iA0E, 1, i2, i3, false, false));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1Z(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        super.A1Z(accessibilityNodeInfoCompat, c43591vq, c43651vw);
        accessibilityNodeInfoCompat.A0C(GridView.class.getName());
        C4K7 c4k7 = ((AbstractC882949k) this).A07.A0H;
        if (c4k7 == null || c4k7.getItemCount() <= 1) {
            return;
        }
        accessibilityNodeInfoCompat.A0A(C0QJ.A0a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        if (c43651vw.A08) {
            int iA0V = A0V();
            for (int i = 0; i < iA0V; i++) {
                C64K c64k = (C64K) A0g(i).getLayoutParams();
                int iA00 = c64k.A00();
                this.A0A.put(iA00, c64k.A01);
                this.A09.put(iA00, c64k.A00);
            }
        }
        super.A1c(c43591vq, c43651vw);
        this.A0A.clear();
        this.A09.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        View viewA17;
        super.A1e(c43651vw);
        this.A04 = false;
        int i = this.A07;
        if (i == -1 || (viewA17 = A17(i)) == null) {
            return;
        }
        viewA17.sendAccessibilityEvent(67108864);
        this.A07 = -1;
    }

    @Override // p000X.AbstractC882949k
    public void A1g(RecyclerView recyclerView, int i, int i2) {
        this.A03.A01.clear();
        this.A03.A00.clear();
    }

    @Override // p000X.AbstractC882949k
    public void A1h(RecyclerView recyclerView, int i, int i2) {
        this.A03.A01.clear();
        this.A03.A00.clear();
    }

    @Override // p000X.AbstractC882949k
    public void A1i(RecyclerView recyclerView, int i, int i2) {
        this.A03.A01.clear();
        this.A03.A00.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public boolean A1m() {
        return ((LinearLayoutManager) this).A05 == null && !this.A04;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1p(C46R c46r) {
        return c46r instanceof C64K;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A1z(C44201wu c44201wu, C43591vq c43591vq, C43651vw c43651vw, int i) {
        A0J();
        if (c43651vw.A00() > 0 && !c43651vw.A08) {
            boolean zA1P = AnonymousClass001.A1P(i, 1);
            int iA0F = A0F(this, c43591vq, c43651vw, c44201wu.A01);
            if (zA1P) {
                while (iA0F > 0) {
                    int i2 = c44201wu.A01;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    c44201wu.A01 = i3;
                    iA0F = A0F(this, c43591vq, c43651vw, i3);
                }
            } else {
                int iA00 = c43651vw.A00() - 1;
                int i4 = c44201wu.A01;
                while (i4 < iA00) {
                    int iA0F2 = A0F(this, c43591vq, c43651vw, i4 + 1);
                    if (iA0F2 <= iA0F) {
                        break;
                    }
                    i4++;
                    iA0F = iA0F2;
                }
                c44201wu.A01 = i4;
            }
        }
        A0I();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A20(C44211wv c44211wv, C44441xN c44441xN, C43591vq c43591vq, C43651vw c43651vw) {
        int iA0A;
        int iA0a;
        int iA0A2;
        int i;
        int iMakeMeasureSpec;
        int iA02;
        int i2;
        View viewA01;
        int iA022 = ((LinearLayoutManager) this).A06.A02();
        int iA0A3 = 0;
        boolean z = iA022 != 1073741824;
        int i3 = A0V() > 0 ? this.A05[this.A02] : 0;
        if (z) {
            A0J();
        }
        boolean z2 = c44441xN.A03 == 1;
        int iA0F = this.A02;
        if (!z2) {
            iA0F = A0F(this, c43591vq, c43651vw, c44441xN.A01) + A0G(c43591vq, c43651vw, c44441xN.A01);
        }
        int i4 = 0;
        while (i4 < this.A02 && (i2 = c44441xN.A01) >= 0 && i2 < c43651vw.A00() && iA0F > 0) {
            int iA0G = A0G(c43591vq, c43651vw, i2);
            int i5 = this.A02;
            if (iA0G > i5) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A10("Item at position ", " requires ", " spans but GridLayoutManager has only ", " spans.", i2, iA0G, i5));
            }
            iA0F -= iA0G;
            if (iA0F < 0 || (viewA01 = c44441xN.A01(c43591vq)) == null) {
                break;
            }
            this.A06[i4] = viewA01;
            i4++;
        }
        if (i4 == 0) {
            c44211wv.A01 = true;
            return;
        }
        int i6 = 0;
        int i7 = i4 - 1;
        int i8 = -1;
        int i9 = -1;
        if (z2) {
            i8 = i4;
            i9 = 1;
            View view = this.A06[0];
            C64K c64k = (C64K) view.getLayoutParams();
            int iA0G2 = A0G(c43591vq, c43651vw, AbstractC882949k.A04(view));
            c64k.A01 = iA0G2;
            c64k.A00 = 0;
            i6 = 0 + iA0G2;
            i7 = 0 + 1;
        }
        while (i7 != i8) {
            View view2 = this.A06[i7];
            C64K c64k2 = (C64K) view2.getLayoutParams();
            int iA0G3 = A0G(c43591vq, c43651vw, AbstractC882949k.A04(view2));
            c64k2.A01 = iA0G3;
            c64k2.A00 = i6;
            i6 += iA0G3;
            i7 += i9;
        }
        float f = 0.0f;
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            View view3 = this.A06[i11];
            if (c44441xN.A09 == null) {
                if (z2) {
                    A0n(view3);
                } else {
                    A0q(view3, 0);
                }
            } else if (z2) {
                AbstractC882949k.A09(view3, this, -1, true);
            } else {
                AbstractC882949k.A09(view3, this, 0, true);
            }
            A0s(view3, this.A08);
            A0O(view3, iA022, false);
            int iA09 = ((LinearLayoutManager) this).A06.A09(view3);
            if (iA09 > i10) {
                i10 = iA09;
            }
            float fA0A = (((LinearLayoutManager) this).A06.A0A(view3) * 1.0f) / ((C64K) view3.getLayoutParams()).A01;
            if (fA0A > f) {
                f = fA0A;
            }
        }
        if (z) {
            A0M(Math.max(Math.round(f * this.A02), i3));
            i10 = 0;
            for (int i12 = 0; i12 < i4; i12++) {
                View view4 = this.A06[i12];
                A0O(view4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, true);
                int iA092 = ((LinearLayoutManager) this).A06.A09(view4);
                if (iA092 > i10) {
                    i10 = iA092;
                }
            }
        }
        for (int i13 = 0; i13 < i4; i13++) {
            View view5 = this.A06[i13];
            if (((LinearLayoutManager) this).A06.A09(view5) != i10) {
                C64K c64k3 = (C64K) view5.getLayoutParams();
                Rect rect = c64k3.A03;
                int i14 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c64k3).topMargin + ((ViewGroup.MarginLayoutParams) c64k3).bottomMargin;
                int i15 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c64k3).leftMargin + ((ViewGroup.MarginLayoutParams) c64k3).rightMargin;
                int i16 = c64k3.A00;
                int i17 = c64k3.A01;
                if (((LinearLayoutManager) this).A01 == 1 && A24()) {
                    int[] iArr = this.A05;
                    int i18 = this.A02 - i16;
                    i = iArr[i18] - iArr[i18 - i17];
                } else {
                    int[] iArr2 = this.A05;
                    i = iArr2[i17 + i16] - iArr2[i16];
                }
                if (((LinearLayoutManager) this).A01 == 1) {
                    iMakeMeasureSpec = AbstractC882949k.A02(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, i15, ((ViewGroup.LayoutParams) c64k3).width, false);
                    iA02 = View.MeasureSpec.makeMeasureSpec(i10 - i14, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - i15, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                    iA02 = AbstractC882949k.A02(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, i14, ((ViewGroup.LayoutParams) c64k3).height, false);
                }
                A0N(view5, iMakeMeasureSpec, iA02, true);
            }
        }
        c44211wv.A00 = i10;
        int i19 = ((LinearLayoutManager) this).A01;
        int i20 = c44441xN.A05;
        if (i19 == 1) {
            if (i20 == -1) {
                iA0A2 = c44441xN.A07;
                iA0a = iA0A2 - i10;
            } else {
                iA0a = c44441xN.A07;
                iA0A2 = iA0a + i10;
            }
            iA0A = 0;
        } else {
            if (i20 == -1) {
                iA0A = c44441xN.A07;
                iA0A3 = iA0A - i10;
            } else {
                iA0A3 = c44441xN.A07;
                iA0A = iA0A3 + i10;
            }
            iA0a = 0;
            iA0A2 = 0;
        }
        int i21 = 0;
        while (true) {
            View[] viewArr = this.A06;
            if (i21 >= i4) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view6 = viewArr[i21];
            C64K c64k4 = (C64K) view6.getLayoutParams();
            if (((LinearLayoutManager) this).A01 == 1) {
                boolean zA24 = A24();
                int iA0Y = A0Y();
                int[] iArr3 = this.A05;
                if (zA24) {
                    iA0A = iA0Y + iArr3[this.A02 - c64k4.A00];
                    iA0A3 = iA0A - ((LinearLayoutManager) this).A06.A0A(view6);
                } else {
                    int i22 = iA0Y + iArr3[c64k4.A00];
                    iA0A3 = i22;
                    iA0A = ((LinearLayoutManager) this).A06.A0A(view6) + i22;
                }
            } else {
                iA0a = A0a() + this.A05[c64k4.A00];
                iA0A2 = ((LinearLayoutManager) this).A06.A0A(view6) + iA0a;
            }
            AbstractC882949k.A07(view6, iA0A3, iA0a, iA0A, iA0A2);
            if (((C46R) c64k4).A00.A08() || c64k4.A01()) {
                c44211wv.A03 = true;
            }
            c44211wv.A02 |= view6.hasFocusable();
            i21++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A23(boolean z) {
        if (z) {
            throw AnonymousClass001.A0q("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.A23(false);
    }

    public void A25(int i) {
        if (i != this.A02) {
            this.A04 = true;
            if (i < 1) {
                throw AbstractC10760Rg.A03("Span count should be at least 1. Provided ", i);
            }
            this.A02 = i;
            this.A03.A01.clear();
            A0i();
        }
    }

    public GridLayoutManager(Context context, boolean z, int i, int i2) {
        super(context, i2, z);
        this.A04 = false;
        this.A02 = -1;
        this.A0A = new SparseIntArray();
        this.A09 = new SparseIntArray();
        this.A03 = new C121085nB();
        this.A08 = new Rect();
        this.A07 = -1;
        this.A01 = -1;
        this.A00 = -1;
        A25(i);
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.A04 = false;
        this.A02 = -1;
        this.A0A = new SparseIntArray();
        this.A09 = new SparseIntArray();
        this.A03 = new C121085nB();
        this.A08 = new Rect();
        this.A07 = -1;
        this.A01 = -1;
        this.A00 = -1;
        A25(i);
    }
}

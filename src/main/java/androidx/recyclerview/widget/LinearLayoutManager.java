package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44221ww;
import p000X.AbstractC54952cf;
import p000X.AbstractC882949k;
import p000X.C0QJ;
import p000X.C1w9;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C44201wu;
import p000X.C44211wv;
import p000X.C44441xN;
import p000X.C44C;
import p000X.C46R;
import p000X.C4K7;
import p000X.C4O7;
import p000X.C4O8;
import p000X.C61592qo;
import p000X.InterfaceC90654Kx;

/* loaded from: classes3.dex */
public class LinearLayoutManager extends AbstractC882949k implements InterfaceC90654Kx {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C44441xN A04;
    public SavedState A05;
    public AbstractC44221ww A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int[] A0A;
    public final C44201wu A0B;
    public final C44211wv A0C;
    public boolean mLastStackFromEnd;
    public boolean mStackFromEnd;

    /* loaded from: classes2.dex */
    public final class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR = new C61592qo(0);
        public int A00;
        public int A01;
        public boolean A02;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A02 ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private int A05(C44441xN c44441xN, C43591vq c43591vq, C43651vw c43651vw, boolean z) {
        int i;
        int i2 = c44441xN.A00;
        int i3 = c44441xN.A08;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                c44441xN.A08 = i3 + i2;
            }
            A0J(c44441xN, c43591vq);
        }
        int i4 = c44441xN.A00 + c44441xN.A02;
        C44211wv c44211wv = this.A0C;
        while (true) {
            if ((!c44441xN.A0A && i4 <= 0) || (i = c44441xN.A01) < 0 || i >= c43651vw.A00()) {
                break;
            }
            c44211wv.A00 = 0;
            c44211wv.A01 = false;
            c44211wv.A03 = false;
            c44211wv.A02 = false;
            A20(c44211wv, c44441xN, c43591vq, c43651vw);
            if (!c44211wv.A01) {
                int i5 = c44441xN.A07;
                int i6 = c44211wv.A00;
                c44441xN.A07 = i5 + (c44441xN.A05 * i6);
                if (!c44211wv.A03 || c44441xN.A09 != null || !c43651vw.A08) {
                    c44441xN.A00 -= i6;
                    i4 -= i6;
                }
                int i7 = c44441xN.A08;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    c44441xN.A08 = i8;
                    int i9 = c44441xN.A00;
                    if (i9 < 0) {
                        c44441xN.A08 = i8 + i9;
                    }
                    A0J(c44441xN, c43591vq);
                }
                if (z && c44211wv.A02) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - c44441xN.A00;
    }

    public static int A0B(LinearLayoutManager linearLayoutManager, C43651vw c43651vw) {
        if (linearLayoutManager.A0V() == 0) {
            return 0;
        }
        linearLayoutManager.A1x();
        AbstractC44221ww abstractC44221ww = linearLayoutManager.A06;
        boolean z = linearLayoutManager.A09;
        boolean z2 = !z;
        return AbstractC54952cf.A00(linearLayoutManager.A1w(z2), linearLayoutManager.A1v(z2), abstractC44221ww, linearLayoutManager, c43651vw, z);
    }

    public static int A0C(LinearLayoutManager linearLayoutManager, C43651vw c43651vw) {
        if (linearLayoutManager.A0V() == 0) {
            return 0;
        }
        linearLayoutManager.A1x();
        AbstractC44221ww abstractC44221ww = linearLayoutManager.A06;
        boolean z = linearLayoutManager.A09;
        boolean z2 = !z;
        return AbstractC54952cf.A02(linearLayoutManager.A1w(z2), linearLayoutManager.A1v(z2), abstractC44221ww, linearLayoutManager, c43651vw, z, linearLayoutManager.A08);
    }

    public static int A0D(LinearLayoutManager linearLayoutManager, C43651vw c43651vw) {
        if (linearLayoutManager.A0V() == 0) {
            return 0;
        }
        linearLayoutManager.A1x();
        AbstractC44221ww abstractC44221ww = linearLayoutManager.A06;
        boolean z = linearLayoutManager.A09;
        boolean z2 = !z;
        return AbstractC54952cf.A01(linearLayoutManager.A1w(z2), linearLayoutManager.A1v(z2), abstractC44221ww, linearLayoutManager, c43651vw, z);
    }

    private int A0E(C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (A0V() != 0 && i != 0) {
            A1x();
            this.A04.A0B = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            A0L(this, c43651vw, i2, iAbs, true);
            C44441xN c44441xN = this.A04;
            int iA05 = c44441xN.A08 + A05(c44441xN, c43591vq, c43651vw, false);
            if (iA05 >= 0) {
                if (iAbs > iA05) {
                    i = i2 * iA05;
                }
                this.A06.A0E(-i);
                this.A04.A04 = i;
                return i;
            }
        }
        return 0;
    }

    private View A0F(int i, int i2) {
        A1x();
        if (i2 <= i && i2 >= i) {
            return A0g(i);
        }
        int i3 = 4161;
        int i4 = 4097;
        if (this.A06.A0B(A0g(i)) < this.A06.A06()) {
            i3 = 16644;
            i4 = 16388;
        }
        return (this.A01 == 0 ? super.A08 : super.A09).A00(i, i2, i3, i4);
    }

    private View A0G(int i, int i2, boolean z, boolean z2) {
        A1x();
        return (this.A01 == 0 ? super.A08 : super.A09).A00(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    private void A0H(int i, int i2) {
        this.A04.A00 = this.A06.A03() - i2;
        C44441xN c44441xN = this.A04;
        c44441xN.A03 = this.A08 ? -1 : 1;
        c44441xN.A01 = i;
        c44441xN.A05 = 1;
        c44441xN.A07 = i2;
        c44441xN.A08 = Integer.MIN_VALUE;
    }

    private void A0I(int i, int i2) {
        this.A04.A00 = i2 - this.A06.A06();
        C44441xN c44441xN = this.A04;
        c44441xN.A01 = i;
        c44441xN.A03 = this.A08 ? 1 : -1;
        c44441xN.A05 = -1;
        c44441xN.A07 = i2;
        c44441xN.A08 = Integer.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0J(C44441xN c44441xN, C43591vq c43591vq) {
        int i;
        int i2;
        int i3;
        if (!c44441xN.A0B || c44441xN.A0A) {
            return;
        }
        int i4 = c44441xN.A08;
        int i5 = c44441xN.A06;
        if (c44441xN.A05 != -1) {
            if (i4 >= 0) {
                int i6 = i4 - i5;
                int iA0V = A0V();
                i = 0;
                if (!this.A08) {
                    while (i < iA0V) {
                        View viewA0g = A0g(i);
                        if (this.A06.A08(viewA0g) > i6 || this.A06.A0C(viewA0g) > i6) {
                            int i7 = 0;
                            if (0 != i) {
                            }
                        } else {
                            i++;
                        }
                    }
                    return;
                }
                i2 = iA0V - 1;
                i3 = i2;
                while (i2 >= 0) {
                    View viewA0g2 = A0g(i2);
                    if (this.A06.A08(viewA0g2) <= i6 && this.A06.A0C(viewA0g2) <= i6) {
                        i2--;
                    } else if (i3 != i2) {
                    }
                }
                return;
            }
            return;
        }
        int iA0V2 = A0V();
        if (i4 >= 0) {
            int iA01 = (this.A06.A01() - i4) + i5;
            i2 = iA0V2 - 1;
            i3 = i2;
            if (!this.A08) {
                while (i2 >= 0) {
                    View viewA0g3 = A0g(i2);
                    if (this.A06.A0B(viewA0g3) >= iA01 && this.A06.A0D(viewA0g3) >= iA01) {
                        i2--;
                    } else {
                        if (i3 != i2) {
                            return;
                        }
                        if (i2 <= i3) {
                            while (i3 > i2) {
                                A0z(c43591vq, i3);
                                i3--;
                            }
                            return;
                        } else {
                            while (true) {
                                i2--;
                                if (i2 < i3) {
                                    return;
                                } else {
                                    A0z(c43591vq, i2);
                                }
                            }
                        }
                    }
                }
                return;
            }
            i = 0;
            while (i < iA0V2) {
                View viewA0g4 = A0g(i);
                if (this.A06.A0B(viewA0g4) < iA01 || this.A06.A0D(viewA0g4) < iA01) {
                    int i72 = 0;
                    if (0 != i) {
                        return;
                    }
                    if (i <= 0) {
                        do {
                            A0z(c43591vq, i72);
                            i72--;
                        } while (i72 > i);
                        return;
                    } else {
                        while (true) {
                            i--;
                            if (i < 0) {
                                return;
                            } else {
                                A0z(c43591vq, i);
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
        }
    }

    public static void A0K(LinearLayoutManager linearLayoutManager) {
        linearLayoutManager.A08 = (linearLayoutManager.A01 == 1 || !linearLayoutManager.A24()) ? linearLayoutManager.A07 : !linearLayoutManager.A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0L(LinearLayoutManager linearLayoutManager, C43651vw c43651vw, int i, int i2, boolean z) {
        boolean z2;
        int iA06;
        C44441xN c44441xN = linearLayoutManager.A04;
        AbstractC44221ww abstractC44221ww = linearLayoutManager.A06;
        if (abstractC44221ww.A05() == 0) {
            z2 = abstractC44221ww.A01() == 0;
        }
        c44441xN.A0A = z2;
        c44441xN.A05 = i;
        int[] iArr = linearLayoutManager.A0A;
        iArr[0] = 0;
        iArr[1] = 0;
        linearLayoutManager.A21(c43651vw, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z3 = i == 1;
        C44441xN c44441xN2 = linearLayoutManager.A04;
        int i3 = iMax;
        if (z3) {
            i3 = iMax2;
        }
        c44441xN2.A02 = i3;
        if (!z3) {
            iMax = iMax2;
        }
        c44441xN2.A06 = iMax;
        if (z3) {
            c44441xN2.A02 = i3 + linearLayoutManager.A06.A04();
            View viewA0g = linearLayoutManager.A0g(linearLayoutManager.A08 ? 0 : linearLayoutManager.A0V() - 1);
            C44441xN c44441xN3 = linearLayoutManager.A04;
            c44441xN3.A03 = linearLayoutManager.A08 ? -1 : 1;
            int iA04 = AbstractC882949k.A04(viewA0g);
            C44441xN c44441xN4 = linearLayoutManager.A04;
            c44441xN3.A01 = iA04 + c44441xN4.A03;
            c44441xN4.A07 = linearLayoutManager.A06.A08(viewA0g);
            iA06 = linearLayoutManager.A06.A08(viewA0g) - linearLayoutManager.A06.A03();
        } else {
            View viewA0g2 = linearLayoutManager.A0g(linearLayoutManager.A08 ? linearLayoutManager.A0V() - 1 : 0);
            linearLayoutManager.A04.A02 += linearLayoutManager.A06.A06();
            C44441xN c44441xN5 = linearLayoutManager.A04;
            c44441xN5.A03 = linearLayoutManager.A08 ? 1 : -1;
            int iA042 = AbstractC882949k.A04(viewA0g2);
            C44441xN c44441xN6 = linearLayoutManager.A04;
            c44441xN5.A01 = iA042 + c44441xN6.A03;
            c44441xN6.A07 = linearLayoutManager.A06.A0B(viewA0g2);
            iA06 = (-linearLayoutManager.A06.A0B(viewA0g2)) + linearLayoutManager.A06.A06();
        }
        C44441xN c44441xN7 = linearLayoutManager.A04;
        c44441xN7.A00 = i2;
        if (z) {
            c44441xN7.A00 = i2 - iA06;
        }
        c44441xN7.A08 = iA06;
    }

    private View A1v(boolean z) {
        int iA0V;
        int iA0V2;
        if (this.A08) {
            iA0V = 0;
            iA0V2 = A0V();
        } else {
            iA0V = A0V() - 1;
            iA0V2 = -1;
        }
        return A0G(iA0V, iA0V2, z, true);
    }

    private View A1w(boolean z) {
        int iA0V;
        int iA0V2;
        if (this.A08) {
            iA0V = A0V() - 1;
            iA0V2 = -1;
        } else {
            iA0V = 0;
            iA0V2 = A0V();
        }
        return A0G(iA0V, iA0V2, z, true);
    }

    @Override // p000X.AbstractC882949k
    public View A17(int i) {
        int iA0V = A0V();
        if (iA0V == 0) {
            return null;
        }
        int iA04 = i - AbstractC882949k.A04(A0g(0));
        if (iA04 >= 0 && iA04 < iA0V) {
            View viewA0g = A0g(iA04);
            if (AbstractC882949k.A04(viewA0g) == i) {
                return viewA0g;
            }
        }
        return super.A17(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002d  */
    @Override // p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A19(int i, Bundle bundle) {
        int i2;
        int iA1A;
        int iMin;
        if (!super.A19(i, bundle)) {
            if (i == 16908343 && bundle != null) {
                if (this.A01 == 1) {
                    i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                    if (i2 >= 0) {
                        RecyclerView recyclerView = super.A07;
                        iA1A = A1B(recyclerView.A10, recyclerView.mState);
                        iMin = Math.min(i2, iA1A - 1);
                        if (iMin >= 0) {
                            CuE(iMin, 0);
                        }
                    }
                } else {
                    i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                    if (i2 >= 0) {
                        RecyclerView recyclerView2 = super.A07;
                        iA1A = A1A(recyclerView2.A10, recyclerView2.mState);
                        iMin = Math.min(i2, iA1A - 1);
                        if (iMin >= 0) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (this.A01 == 1) {
            return 0;
        }
        return A0E(c43591vq, c43651vw, i);
    }

    @Override // p000X.AbstractC882949k
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        if (this.A01 == 0) {
            return 0;
        }
        return A0E(c43591vq, c43651vw, i);
    }

    @Override // p000X.AbstractC882949k
    public int A1H(C43651vw c43651vw) {
        return A0B(this, c43651vw);
    }

    @Override // p000X.AbstractC882949k
    public int A1I(C43651vw c43651vw) {
        return A0C(this, c43651vw);
    }

    @Override // p000X.AbstractC882949k
    public int A1J(C43651vw c43651vw) {
        return A0D(this, c43651vw);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // p000X.AbstractC882949k
    public android.os.Parcelable A1K() {
        /*
            r4 = this;
            androidx.recyclerview.widget.LinearLayoutManager$SavedState r1 = r4.A05
            androidx.recyclerview.widget.LinearLayoutManager$SavedState r2 = new androidx.recyclerview.widget.LinearLayoutManager$SavedState
            if (r1 == 0) goto L16
            r2.<init>()
            int r0 = r1.A01
            r2.A01 = r0
            int r0 = r1.A00
            r2.A00 = r0
            boolean r0 = r1.A02
            r2.A02 = r0
            return r2
        L16:
            r2.<init>()
            int r0 = r4.A0V()
            if (r0 <= 0) goto L4f
            r4.A1x()
            boolean r1 = r4.mLastStackFromEnd
            boolean r0 = r4.A08
            r1 = r1 ^ r0
            r2.A02 = r1
            if (r1 == 0) goto L51
            if (r0 == 0) goto L48
            r0 = 0
        L2e:
            android.view.View r3 = r4.A0g(r0)
            X.1ww r0 = r4.A06
            int r1 = r0.A03()
            X.1ww r0 = r4.A06
            int r0 = r0.A08(r3)
            int r1 = r1 - r0
            r2.A00 = r1
            int r0 = p000X.AbstractC882949k.A04(r3)
        L45:
            r2.A01 = r0
            return r2
        L48:
            int r0 = r4.A0V()
            int r0 = r0 + (-1)
            goto L2e
        L4f:
            r0 = -1
            goto L45
        L51:
            if (r0 == 0) goto L73
            int r0 = r4.A0V()
            int r0 = r0 + (-1)
        L59:
            android.view.View r1 = r4.A0g(r0)
            int r0 = p000X.AbstractC882949k.A04(r1)
            r2.A01 = r0
            X.1ww r0 = r4.A06
            int r1 = r0.A0B(r1)
            X.1ww r0 = r4.A06
            int r0 = r0.A06()
            int r1 = r1 - r0
            r2.A00 = r1
            return r2
        L73:
            r0 = 0
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.A1K():android.os.Parcelable");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0045 A[PHI: r2
      0x0045: PHI (r2v4 android.view.View) = (r2v1 android.view.View), (r2v5 android.view.View) binds: [B:73:0x006b, B:63:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x006d A[PHI: r2
      0x006d: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v5 android.view.View) binds: [B:73:0x006b, B:63:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A1L(View view, C43591vq c43591vq, C43651vw c43651vw, int i) {
        int iA1u;
        int iA0V;
        int iA0V2;
        View viewA0F;
        int iA0V3;
        int iA0V4;
        int iA0V5;
        A0K(this);
        if (A0V() != 0 && (iA1u = A1u(i)) != Integer.MIN_VALUE) {
            A1x();
            A0L(this, c43651vw, iA1u, (int) (this.A06.A07() * 0.33333334f), false);
            C44441xN c44441xN = this.A04;
            c44441xN.A08 = Integer.MIN_VALUE;
            c44441xN.A0B = false;
            A05(c44441xN, c43591vq, c43651vw, true);
            boolean z = this.A08;
            if (iA1u == -1) {
                if (z) {
                    iA0V4 = A0V() - 1;
                    iA0V5 = -1;
                } else {
                    iA0V4 = 0;
                    iA0V5 = A0V();
                }
                viewA0F = A0F(iA0V4, iA0V5);
                iA0V3 = this.A08 ? A0V() - 1 : 0;
            } else {
                if (z) {
                    iA0V = 0;
                    iA0V2 = A0V();
                } else {
                    iA0V = A0V() - 1;
                    iA0V2 = -1;
                }
                viewA0F = A0F(iA0V, iA0V2);
                if (this.A08) {
                }
            }
            View viewA0g = A0g(iA0V3);
            if (!viewA0g.hasFocusable()) {
                return viewA0F;
            }
            if (viewA0F != null) {
                return viewA0g;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC882949k
    public void A1T(int i) {
        this.A02 = i;
        this.A03 = Integer.MIN_VALUE;
        SavedState savedState = this.A05;
        if (savedState != null) {
            savedState.A01 = -1;
        }
        A0i();
    }

    @Override // p000X.AbstractC882949k
    public void A1W(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.A05 = savedState;
            if (this.A02 != -1) {
                savedState.A01 = -1;
            }
            A0i();
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1Y(AccessibilityEvent accessibilityEvent) {
        super.A1Y(accessibilityEvent);
        if (A0V() > 0) {
            accessibilityEvent.setFromIndex(A1r());
            accessibilityEvent.setToIndex(A1t());
        }
    }

    @Override // p000X.AbstractC882949k
    public void A1Z(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, C43591vq c43591vq, C43651vw c43651vw) {
        super.A1Z(accessibilityNodeInfoCompat, c43591vq, c43651vw);
        C4K7 c4k7 = super.A07.A0H;
        if (c4k7 == null || c4k7.getItemCount() <= 0) {
            return;
        }
        accessibilityNodeInfoCompat.A0A(C0QJ.A0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:697:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0162 A[PHI: r0 r2 r8
      0x0162: PHI (r0v160 int) = (r0v153 int), (r0v167 int) binds: [B:752:0x01e8, B:716:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r2v10 int) = (r2v6 int), (r2v11 int) binds: [B:752:0x01e8, B:716:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r8v10 int) = (r8v6 int), (r8v11 int) binds: [B:752:0x01e8, B:716:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:754:0x01ed A[PHI: r2 r8
      0x01ed: PHI (r2v7 int) = (r2v6 int), (r2v11 int) binds: [B:751:0x01e6, B:716:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x01ed: PHI (r8v7 int) = (r8v6 int), (r8v11 int) binds: [B:751:0x01e6, B:716:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:824:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:880:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x04b9  */
    @Override // p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        int iA0V;
        int i;
        View viewA0g;
        View viewA0g2;
        int iA08;
        int iA06;
        int iA00;
        int i2;
        int iA062;
        int iA07;
        int iA03;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iA063;
        int i9;
        int i10;
        int i11;
        int i12;
        View viewA17;
        int iA0B;
        int iA032;
        int i13;
        SavedState savedState = this.A05;
        int i14 = -1;
        if (!(savedState == null && this.A02 == -1) && c43651vw.A00() == 0) {
            A0x(c43591vq);
            return;
        }
        if (savedState != null && (i13 = savedState.A01) >= 0) {
            this.A02 = i13;
        }
        A1x();
        this.A04.A0B = false;
        A0K(this);
        View viewA0f = A0f();
        C44201wu c44201wu = this.A0B;
        if (!c44201wu.A04 || this.A02 != -1 || this.A05 != null) {
            c44201wu.A00();
            boolean z2 = this.A08;
            c44201wu.A03 = this.mStackFromEnd ^ z2;
            int iA0V2 = 0;
            if (c43651vw.A08 || (i2 = this.A02) == -1) {
                boolean z3 = false;
                if (A0V() == 0) {
                    boolean z4 = c44201wu.A03;
                    AbstractC44221ww abstractC44221ww = c44201wu.A02;
                    c44201wu.A00 = z4 ? abstractC44221ww.A03() : abstractC44221ww.A06();
                    c44201wu.A01 = this.mStackFromEnd ? c43651vw.A00() - 1 : 0;
                    c44201wu.A04 = true;
                } else {
                    View viewA0f2 = A0f();
                    if (viewA0f2 != null) {
                        C46R c46r = (C46R) viewA0f2.getLayoutParams();
                        if (c46r.A00.A08() || (iA00 = c46r.A00()) < 0 || iA00 >= c43651vw.A00()) {
                            boolean z5 = this.mLastStackFromEnd;
                            boolean z6 = this.mStackFromEnd;
                            if (z5 == z6) {
                                boolean z7 = c44201wu.A03;
                                if (this instanceof GridLayoutManager) {
                                    GridLayoutManager gridLayoutManager = (GridLayoutManager) this;
                                    int iA0V3 = gridLayoutManager.A0V();
                                    int i15 = 1;
                                    if (z6) {
                                        iA0V2 = gridLayoutManager.A0V() - 1;
                                        iA0V3 = -1;
                                        i15 = -1;
                                    }
                                    int iA002 = c43651vw.A00();
                                    gridLayoutManager.A1x();
                                    int iA064 = ((LinearLayoutManager) gridLayoutManager).A06.A06();
                                    int iA033 = ((LinearLayoutManager) gridLayoutManager).A06.A03();
                                    View view = null;
                                    View view2 = null;
                                    while (true) {
                                        if (iA0V2 == iA0V3) {
                                            viewA0g = view2;
                                            if (view != null) {
                                                viewA0g = view;
                                            }
                                        } else {
                                            viewA0g = gridLayoutManager.A0g(iA0V2);
                                            int iA04 = AbstractC882949k.A04(viewA0g);
                                            if (iA04 >= 0 && iA04 < iA002 && GridLayoutManager.A0F(gridLayoutManager, c43591vq, c43651vw, iA04) == 0) {
                                                if (!((C46R) viewA0g.getLayoutParams()).A00.A08()) {
                                                    if (((LinearLayoutManager) gridLayoutManager).A06.A0B(viewA0g) < iA033 && ((LinearLayoutManager) gridLayoutManager).A06.A08(viewA0g) >= iA064) {
                                                        break;
                                                    } else if (view == null) {
                                                        view = viewA0g;
                                                    }
                                                } else if (view2 == null) {
                                                    view2 = viewA0g;
                                                }
                                            }
                                            iA0V2 += i15;
                                        }
                                    }
                                } else {
                                    A1x();
                                    int iA0V4 = A0V();
                                    if (z6) {
                                        iA0V = A0V() - 1;
                                        iA0V4 = -1;
                                        i = -1;
                                    } else {
                                        iA0V = 0;
                                        i = 1;
                                    }
                                    int iA003 = c43651vw.A00();
                                    int iA065 = this.A06.A06();
                                    int iA034 = this.A06.A03();
                                    View view3 = null;
                                    View view4 = null;
                                    viewA0g = null;
                                    while (true) {
                                        if (iA0V != iA0V4) {
                                            viewA0g2 = A0g(iA0V);
                                            int iA042 = AbstractC882949k.A04(viewA0g2);
                                            int iA0B2 = this.A06.A0B(viewA0g2);
                                            int iA082 = this.A06.A08(viewA0g2);
                                            if (iA042 >= 0 && iA042 < iA003) {
                                                if (((C46R) viewA0g2.getLayoutParams()).A00.A08()) {
                                                    if (viewA0g == null) {
                                                        viewA0g = viewA0g2;
                                                    }
                                                } else if (iA082 <= iA065) {
                                                    boolean z8 = iA0B2 < iA065;
                                                    if (iA0B2 >= iA034) {
                                                        boolean z9 = iA082 > iA034;
                                                        if (!z8 && !z9) {
                                                            break;
                                                        }
                                                        if (!z7 ? z8 : z9) {
                                                            view4 = viewA0g2;
                                                        } else if (view3 == null) {
                                                            view3 = viewA0g2;
                                                        }
                                                    }
                                                }
                                            }
                                            iA0V += i;
                                        } else if (view3 != null) {
                                            viewA0g2 = view3;
                                        } else if (view4 != null) {
                                            viewA0g2 = view4;
                                        }
                                    }
                                    c44201wu.A01(viewA0g2, AbstractC882949k.A04(viewA0g2));
                                    if (!c43651vw.A08 && A1m()) {
                                        int iA0B3 = this.A06.A0B(viewA0g2);
                                        iA08 = this.A06.A08(viewA0g2);
                                        iA06 = this.A06.A06();
                                        int iA035 = this.A06.A03();
                                        if (iA08 > iA06) {
                                            boolean z10 = iA0B3 < iA06;
                                            if (iA0B3 >= iA035 && iA08 > iA035) {
                                                z3 = true;
                                            }
                                            if (z10 || z3) {
                                                if (c44201wu.A03) {
                                                    iA06 = iA035;
                                                }
                                                c44201wu.A00 = iA06;
                                            }
                                        }
                                    }
                                }
                                viewA0g2 = viewA0g;
                                if (viewA0g != null) {
                                    c44201wu.A01(viewA0g2, AbstractC882949k.A04(viewA0g2));
                                    if (!c43651vw.A08) {
                                        int iA0B32 = this.A06.A0B(viewA0g2);
                                        iA08 = this.A06.A08(viewA0g2);
                                        iA06 = this.A06.A06();
                                        int iA0352 = this.A06.A03();
                                        if (iA08 > iA06) {
                                        }
                                    }
                                }
                            }
                        } else {
                            c44201wu.A02(viewA0f2, AbstractC882949k.A04(viewA0f2));
                        }
                        c44201wu.A04 = true;
                    }
                }
            } else if (i2 < 0 || i2 >= c43651vw.A00()) {
                this.A02 = -1;
                this.A03 = Integer.MIN_VALUE;
                boolean z32 = false;
                if (A0V() == 0) {
                }
            } else {
                c44201wu.A01 = i2;
                SavedState savedState2 = this.A05;
                if (savedState2 == null || savedState2.A01 < 0) {
                    if (this.A03 == Integer.MIN_VALUE) {
                        View viewA172 = A17(i2);
                        if (viewA172 != null) {
                            if (this.A06.A09(viewA172) <= this.A06.A07()) {
                                int iA0B4 = this.A06.A0B(viewA172) - this.A06.A06();
                                AbstractC44221ww abstractC44221ww2 = this.A06;
                                if (iA0B4 < 0) {
                                    c44201wu.A00 = abstractC44221ww2.A06();
                                    c44201wu.A03 = false;
                                } else if (abstractC44221ww2.A03() - this.A06.A08(viewA172) < 0) {
                                    c44201wu.A00 = this.A06.A03();
                                    c44201wu.A03 = true;
                                } else {
                                    boolean z11 = c44201wu.A03;
                                    AbstractC44221ww abstractC44221ww3 = this.A06;
                                    if (z11) {
                                        iA062 = abstractC44221ww3.A08(viewA172);
                                        AbstractC44221ww abstractC44221ww4 = this.A06;
                                        iA07 = Integer.MIN_VALUE == abstractC44221ww4.A00 ? 0 : abstractC44221ww4.A07() - abstractC44221ww4.A00;
                                    } else {
                                        iA06 = abstractC44221ww3.A0B(viewA172);
                                    }
                                }
                                c44201wu.A04 = true;
                            }
                        } else if (A0V() > 0) {
                            c44201wu.A03 = (this.A02 < AbstractC882949k.A04(A0g(0))) == this.A08;
                        }
                        boolean z12 = c44201wu.A03;
                        AbstractC44221ww abstractC44221ww5 = c44201wu.A02;
                        iA06 = z12 ? abstractC44221ww5.A03() : abstractC44221ww5.A06();
                    } else {
                        c44201wu.A03 = z2;
                        AbstractC44221ww abstractC44221ww6 = this.A06;
                        if (z2) {
                            iA03 = abstractC44221ww6.A03();
                            i3 = this.A03;
                            iA06 = iA03 - i3;
                        } else {
                            iA062 = abstractC44221ww6.A06();
                            iA07 = this.A03;
                        }
                    }
                    iA06 = iA062 + iA07;
                } else {
                    boolean z13 = savedState2.A02;
                    c44201wu.A03 = z13;
                    AbstractC44221ww abstractC44221ww7 = this.A06;
                    if (z13) {
                        iA03 = abstractC44221ww7.A03();
                        i3 = this.A05.A00;
                        iA06 = iA03 - i3;
                    } else {
                        iA062 = abstractC44221ww7.A06();
                        iA07 = this.A05.A00;
                        iA06 = iA062 + iA07;
                    }
                }
                c44201wu.A00 = iA06;
                c44201wu.A04 = true;
            }
        } else if (viewA0f != null && (this.A06.A0B(viewA0f) >= this.A06.A03() || this.A06.A08(viewA0f) <= this.A06.A06())) {
            c44201wu.A02(viewA0f, AbstractC882949k.A04(viewA0f));
        }
        C44441xN c44441xN = this.A04;
        c44441xN.A05 = c44441xN.A04 >= 0 ? 1 : -1;
        int[] iArr = this.A0A;
        iArr[0] = 0;
        iArr[1] = 0;
        A21(c43651vw, iArr);
        int iMax = Math.max(0, iArr[0]) + this.A06.A06();
        int iMax2 = Math.max(0, iArr[1]) + this.A06.A04();
        if (c43651vw.A08 && (i12 = this.A02) != -1 && this.A03 != Integer.MIN_VALUE && (viewA17 = A17(i12)) != null) {
            boolean z14 = this.A08;
            AbstractC44221ww abstractC44221ww8 = this.A06;
            if (z14) {
                iA032 = abstractC44221ww8.A03() - this.A06.A08(viewA17);
                iA0B = this.A03;
            } else {
                iA0B = abstractC44221ww8.A0B(viewA17) - this.A06.A06();
                iA032 = this.A03;
            }
            int i16 = iA032 - iA0B;
            if (i16 > 0) {
                iMax += i16;
            } else {
                iMax2 -= i16;
            }
        }
        boolean z15 = c44201wu.A03;
        boolean z16 = this.A08;
        if (!z15 ? !z16 : z16) {
            i14 = 1;
        }
        A1z(c44201wu, c43591vq, c43651vw, i14);
        A0w(c43591vq);
        C44441xN c44441xN2 = this.A04;
        AbstractC44221ww abstractC44221ww9 = this.A06;
        if (abstractC44221ww9.A05() == 0) {
            z = abstractC44221ww9.A01() == 0;
        }
        c44441xN2.A0A = z;
        c44441xN2.A06 = 0;
        if (c44201wu.A03) {
            A0I(c44201wu.A01, c44201wu.A00);
            C44441xN c44441xN3 = this.A04;
            c44441xN3.A02 = iMax;
            A05(c44441xN3, c43591vq, c43651vw, false);
            C44441xN c44441xN4 = this.A04;
            i5 = c44441xN4.A07;
            int i17 = c44441xN4.A01;
            int i18 = c44441xN4.A00;
            if (i18 > 0) {
                iMax2 += i18;
            }
            A0H(c44201wu.A01, c44201wu.A00);
            C44441xN c44441xN5 = this.A04;
            c44441xN5.A02 = iMax2;
            c44441xN5.A01 += c44441xN5.A03;
            A05(c44441xN5, c43591vq, c43651vw, false);
            C44441xN c44441xN6 = this.A04;
            i4 = c44441xN6.A07;
            int i19 = c44441xN6.A00;
            if (i19 > 0) {
                A0I(i17, i5);
                C44441xN c44441xN7 = this.A04;
                c44441xN7.A02 = i19;
                A05(c44441xN7, c43591vq, c43651vw, false);
                i5 = this.A04.A07;
            }
        } else {
            A0H(c44201wu.A01, c44201wu.A00);
            C44441xN c44441xN8 = this.A04;
            c44441xN8.A02 = iMax2;
            A05(c44441xN8, c43591vq, c43651vw, false);
            C44441xN c44441xN9 = this.A04;
            i4 = c44441xN9.A07;
            int i20 = c44441xN9.A01;
            int i21 = c44441xN9.A00;
            if (i21 > 0) {
                iMax += i21;
            }
            A0I(c44201wu.A01, c44201wu.A00);
            C44441xN c44441xN10 = this.A04;
            c44441xN10.A02 = iMax;
            c44441xN10.A01 += c44441xN10.A03;
            A05(c44441xN10, c43591vq, c43651vw, false);
            C44441xN c44441xN11 = this.A04;
            i5 = c44441xN11.A07;
            int i22 = c44441xN11.A00;
            if (i22 > 0) {
                A0H(i20, i4);
                C44441xN c44441xN12 = this.A04;
                c44441xN12.A02 = i22;
                A05(c44441xN12, c43591vq, c43651vw, false);
                i4 = this.A04.A07;
            }
        }
        if (A0V() > 0) {
            boolean z17 = this.A08 ^ this.mStackFromEnd;
            AbstractC44221ww abstractC44221ww10 = this.A06;
            if (z17) {
                int iA036 = abstractC44221ww10.A03() - i4;
                if (iA036 > 0) {
                    i10 = -A0E(c43591vq, c43651vw, -iA036);
                    int iA037 = this.A06.A03() - (i4 + i10);
                    if (iA037 > 0) {
                        this.A06.A0E(iA037);
                        i11 = iA037 + i10;
                    }
                    i7 = i5 + i11;
                    i8 = i4 + i11;
                    iA063 = i7 - this.A06.A06();
                    i9 = iA063 <= 0 ? -A0E(c43591vq, c43651vw, iA063) : 0;
                } else {
                    i10 = 0;
                }
                i11 = i10;
                i7 = i5 + i11;
                i8 = i4 + i11;
                iA063 = i7 - this.A06.A06();
                if (iA063 <= 0) {
                }
            } else {
                int iA066 = i5 - abstractC44221ww10.A06();
                if (iA066 > 0) {
                    i6 = -A0E(c43591vq, c43651vw, iA066);
                    int iA067 = (i5 + i6) - this.A06.A06();
                    if (iA067 > 0) {
                        this.A06.A0E(-iA067);
                        i6 -= iA067;
                    }
                } else {
                    i6 = 0;
                }
                i7 = i5 + i6;
                i8 = i4 + i6;
                int iA038 = this.A06.A03() - i8;
                if (iA038 > 0) {
                    iA063 = -iA038;
                }
            }
            i5 = i7 + i9;
            i4 = i8 + i9;
        }
        if (c43651vw.A0A && A0V() != 0 && !c43651vw.A08 && A1m()) {
            List list = c43591vq.A06;
            int size = list.size();
            int iA043 = AbstractC882949k.A04(A0g(0));
            int i23 = 0;
            int i24 = 0;
            for (int i25 = 0; i25 < size; i25++) {
                C44C c44c = (C44C) list.get(i25);
                if (!c44c.A08()) {
                    int i26 = c44c.A05;
                    if (i26 == -1) {
                        i26 = c44c.A04;
                    }
                    boolean z18 = i26 < iA043;
                    boolean z19 = this.A08;
                    int iA09 = this.A06.A09(c44c.A0I);
                    if (z18 != z19) {
                        i23 += iA09;
                    } else {
                        i24 += iA09;
                    }
                }
            }
            this.A04.A09 = list;
            if (i23 > 0) {
                A0I(AbstractC882949k.A04(A0g(this.A08 ? A0V() - 1 : 0)), i5);
                C44441xN c44441xN13 = this.A04;
                c44441xN13.A02 = i23;
                c44441xN13.A00 = 0;
                C44441xN.A00(null, c44441xN13);
                A05(this.A04, c43591vq, c43651vw, false);
            }
            if (i24 > 0) {
                A0H(AbstractC882949k.A04(A0g(this.A08 ? 0 : A0V() - 1)), i4);
                C44441xN c44441xN14 = this.A04;
                c44441xN14.A02 = i24;
                c44441xN14.A00 = 0;
                C44441xN.A00(null, c44441xN14);
                A05(this.A04, c43591vq, c43651vw, false);
            }
            this.A04.A09 = null;
        }
        if (c43651vw.A08) {
            c44201wu.A00();
        } else {
            AbstractC44221ww abstractC44221ww11 = this.A06;
            abstractC44221ww11.A00 = abstractC44221ww11.A07();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // p000X.AbstractC882949k
    public void A1d(C43591vq c43591vq, RecyclerView recyclerView) {
        A0h();
    }

    @Override // p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        this.A05 = null;
        this.A02 = -1;
        this.A03 = Integer.MIN_VALUE;
        this.A0B.A00();
    }

    @Override // p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C4O8 c4o8 = new C4O8(recyclerView.getContext());
        ((C4O7) c4o8).A00 = i;
        A11(c4o8);
    }

    @Override // p000X.AbstractC882949k
    public void A1j(String str) {
        if (this.A05 == null) {
            super.A1j(str);
        }
    }

    @Override // p000X.AbstractC882949k
    public boolean A1k() {
        return true;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1m() {
        return this.A05 == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1n() {
        return this.A01 == 0;
    }

    @Override // p000X.AbstractC882949k
    public boolean A1o() {
        return this.A01 == 1;
    }

    public int A1q() {
        View viewA0G = A0G(0, A0V(), true, false);
        if (viewA0G == null) {
            return -1;
        }
        return AbstractC882949k.A04(viewA0G);
    }

    public int A1r() {
        View viewA0G = A0G(0, A0V(), false, true);
        if (viewA0G == null) {
            return -1;
        }
        return AbstractC882949k.A04(viewA0G);
    }

    public int A1s() {
        View viewA0G = A0G(A0V() - 1, -1, true, false);
        if (viewA0G != null) {
            return AbstractC882949k.A04(viewA0G);
        }
        return -1;
    }

    public int A1t() {
        View viewA0G = A0G(A0V() - 1, -1, false, true);
        if (viewA0G != null) {
            return AbstractC882949k.A04(viewA0G);
        }
        return -1;
    }

    public int A1u(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i != 66) {
                            if (i != 130 || this.A01 != 1) {
                            }
                        } else if (this.A01 == 0) {
                            return 1;
                        }
                    } else if (this.A01 == 1) {
                        return -1;
                    }
                } else if (this.A01 == 0) {
                }
                return Integer.MIN_VALUE;
            }
            if (this.A01 != 1 && A24()) {
                return -1;
            }
            return 1;
        }
        if (this.A01 != 1 && A24()) {
            return 1;
        }
        return -1;
    }

    public void A1x() {
        if (this.A04 == null) {
            this.A04 = new C44441xN();
        }
    }

    public void A1y(int i) {
        if (i != 0 && i != 1) {
            throw AbstractC10760Rg.A03("invalid orientation:", i);
        }
        A1j(null);
        if (i != this.A01 || this.A06 == null) {
            AbstractC44221ww abstractC44221wwA00 = AbstractC44221ww.A00(this, i);
            this.A06 = abstractC44221wwA00;
            this.A0B.A02 = abstractC44221wwA00;
            this.A01 = i;
            A0i();
        }
    }

    public void A1z(C44201wu c44201wu, C43591vq c43591vq, C43651vw c43651vw, int i) {
    }

    public void A20(C44211wv c44211wv, C44441xN c44441xN, C43591vq c43591vq, C43651vw c43651vw) {
        int iA0a;
        int iA0A;
        int iA0Y;
        int iA0A2;
        View viewA01 = c44441xN.A01(c43591vq);
        if (viewA01 == null) {
            c44211wv.A01 = true;
            return;
        }
        C46R c46r = (C46R) viewA01.getLayoutParams();
        List list = c44441xN.A09;
        boolean z = this.A08;
        int i = c44441xN.A05;
        if (list == null) {
            if (z == (i == -1)) {
                A0n(viewA01);
            } else {
                A0q(viewA01, 0);
            }
        } else {
            if (z == (i == -1)) {
                AbstractC882949k.A09(viewA01, this, -1, true);
            } else {
                AbstractC882949k.A09(viewA01, this, 0, true);
            }
        }
        A0o(viewA01);
        c44211wv.A00 = this.A06.A09(viewA01);
        if (this.A01 == 1) {
            if (A24()) {
                iA0A2 = super.A03 - A0Z();
                iA0Y = iA0A2 - this.A06.A0A(viewA01);
            } else {
                iA0Y = A0Y();
                iA0A2 = this.A06.A0A(viewA01) + iA0Y;
            }
            int i2 = c44441xN.A05;
            int i3 = c44441xN.A07;
            int i4 = c44211wv.A00;
            iA0A = i3 + i4;
            iA0a = i3;
            if (i2 == -1) {
                iA0a = i3 - i4;
                iA0A = i3;
            }
        } else {
            iA0a = A0a();
            iA0A = this.A06.A0A(viewA01) + iA0a;
            int i5 = c44441xN.A05;
            iA0Y = c44441xN.A07;
            int i6 = c44211wv.A00;
            iA0A2 = iA0Y + i6;
            if (i5 == -1) {
                iA0A2 = iA0Y;
                iA0Y -= i6;
            }
        }
        AbstractC882949k.A07(viewA01, iA0Y, iA0a, iA0A2, iA0A);
        if (c46r.A00.A08() || c46r.A01()) {
            c44211wv.A03 = true;
        }
        c44211wv.A02 = viewA01.hasFocusable();
    }

    public void A21(C43651vw c43651vw, int[] iArr) {
        int iA07 = c43651vw.A06 != -1 ? this.A06.A07() : 0;
        int i = 0;
        if (this.A04.A05 != -1) {
            i = iA07;
            iA07 = 0;
        }
        iArr[0] = iA07;
        iArr[1] = i;
    }

    public void A22(boolean z) {
        A1j(null);
        if (z != this.A07) {
            this.A07 = z;
            A0i();
        }
    }

    public void A23(boolean z) {
        A1j(null);
        if (this.mStackFromEnd != z) {
            this.mStackFromEnd = z;
            A0i();
        }
    }

    public boolean A24() {
        return super.A07.getLayoutDirection() == 1;
    }

    @Override // p000X.InterfaceC90654Kx
    public PointF AHO(int i) {
        if (A0V() == 0) {
            return null;
        }
        float f = (i < AbstractC882949k.A04(A0g(0))) != this.A08 ? -1 : 1;
        return this.A01 == 0 ? new PointF(f, 0.0f) : new PointF(0.0f, f);
    }

    public void CuE(int i, int i2) {
        this.A02 = i;
        this.A03 = i2;
        SavedState savedState = this.A05;
        if (savedState != null) {
            savedState.A01 = -1;
        }
        A0i();
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.A01 = 1;
        this.A07 = false;
        this.A08 = false;
        this.mStackFromEnd = false;
        this.A09 = true;
        this.A02 = -1;
        this.A03 = Integer.MIN_VALUE;
        this.A05 = null;
        this.A0B = new C44201wu();
        this.A0C = new C44211wv();
        this.A00 = 2;
        this.A0A = new int[2];
        A1y(i);
        A22(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.A01 = 1;
        this.A07 = false;
        this.A08 = false;
        this.mStackFromEnd = false;
        this.A09 = true;
        this.A02 = -1;
        this.A03 = Integer.MIN_VALUE;
        this.A05 = null;
        this.A0B = new C44201wu();
        this.A0C = new C44211wv();
        this.A00 = 2;
        this.A0A = new int[2];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1w9.A00, i, i2);
        int i3 = typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.getInt(10, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(9, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        A1y(i3);
        A22(z);
        A23(z2);
    }
}

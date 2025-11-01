package p000X;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07510Be {
    public ViewParent A00;
    public ViewParent A01;
    public boolean A02;
    public int[] A03;
    public final View A04;

    public static boolean A02(C07510Be c07510Be, int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        if (c07510Be.A02) {
            ViewParent viewParent = i5 != 0 ? c07510Be.A00 : c07510Be.A01;
            if (viewParent != null) {
                if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                    if (iArr != null) {
                        c07510Be.A04.getLocationInWindow(iArr);
                        i6 = iArr[0];
                        i7 = iArr[1];
                    } else {
                        i6 = 0;
                        i7 = 0;
                    }
                    if (iArr2 == null) {
                        iArr2 = c07510Be.A03;
                        if (iArr2 == null) {
                            iArr2 = new int[2];
                            c07510Be.A03 = iArr2;
                        }
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                    }
                    View view = c07510Be.A04;
                    if (viewParent instanceof C0KX) {
                        ((C0KX) viewParent).CH1(view, iArr2, i, i2, i3, i4, i5);
                    } else {
                        iArr2[0] = iArr2[0] + i3;
                        iArr2[1] = iArr2[1] + i4;
                        if (viewParent instanceof InterfaceC09240Jp) {
                            ((InterfaceC09240Jp) viewParent).CH0(view, i, i2, i3, i4, i5);
                        } else if (i5 == 0) {
                            try {
                                viewParent.onNestedScroll(view, i, i2, i3, i4);
                            } catch (AbstractMethodError e) {
                                A01(" does not implement interface method onNestedScroll", A00(viewParent), e);
                            }
                        }
                    }
                    if (iArr != null) {
                        view.getLocationInWindow(iArr);
                        iArr[0] = iArr[0] - i6;
                        iArr[1] = iArr[1] - i7;
                    }
                    return true;
                }
                if (iArr != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                }
            }
        }
        return false;
    }

    public boolean A08(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        int i5;
        int[] iArr3 = iArr;
        if (this.A02) {
            ViewParent viewParent = i3 != 0 ? this.A00 : this.A01;
            if (viewParent != null) {
                if (i != 0 || i2 != 0) {
                    if (iArr2 != null) {
                        this.A04.getLocationInWindow(iArr2);
                        i4 = iArr2[0];
                        i5 = iArr2[1];
                    } else {
                        i4 = 0;
                        i5 = 0;
                    }
                    if (iArr == null && (iArr3 = this.A03) == null) {
                        iArr3 = new int[2];
                        this.A03 = iArr3;
                    }
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    View view = this.A04;
                    if (viewParent instanceof InterfaceC09240Jp) {
                        ((InterfaceC09240Jp) viewParent).CGz(view, iArr3, i, i2, i3);
                    } else if (i3 == 0) {
                        try {
                            viewParent.onNestedPreScroll(view, i, i2, iArr3);
                        } catch (AbstractMethodError e) {
                            A01(" does not implement interface method onNestedPreScroll", A00(viewParent), e);
                        }
                    }
                    if (iArr2 != null) {
                        view.getLocationInWindow(iArr2);
                        iArr2[0] = iArr2[0] - i4;
                        iArr2[1] = iArr2[1] - i5;
                    }
                    if (iArr3[0] != 0 || iArr3[1] != 0) {
                        return true;
                    }
                } else if (iArr2 != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                }
            }
        }
        return false;
    }

    @NeverInline
    public static StringBuilder A00(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("ViewParent ");
        sb.append(obj);
        return sb;
    }

    public void A03(int i) {
        ViewParent viewParent = i != 0 ? this.A00 : this.A01;
        if (viewParent != null) {
            View view = this.A04;
            if (viewParent instanceof InterfaceC09240Jp) {
                ((InterfaceC09240Jp) viewParent).CX3(view, i);
            } else if (i == 0) {
                try {
                    viewParent.onStopNestedScroll(view);
                } catch (AbstractMethodError e) {
                    A01(" does not implement interface method onStopNestedScroll", A00(viewParent), e);
                }
            }
            if (i != 0) {
                this.A00 = null;
            } else {
                this.A01 = null;
            }
        }
    }

    public void A04(boolean z) {
        if (this.A02) {
            this.A04.stopNestedScroll();
        }
        this.A02 = z;
    }

    public boolean A05(float f, float f2) {
        ViewParent viewParent;
        boolean zOnNestedPreFling = false;
        if (!this.A02 || (viewParent = this.A01) == null) {
            return false;
        }
        try {
            zOnNestedPreFling = viewParent.onNestedPreFling(this.A04, f, f2);
            return zOnNestedPreFling;
        } catch (AbstractMethodError e) {
            A01(" does not implement interface method onNestedPreFling", A00(viewParent), e);
            return zOnNestedPreFling;
        }
    }

    public boolean A06(float f, float f2, boolean z) {
        ViewParent viewParent;
        boolean zOnNestedFling = false;
        if (!this.A02 || (viewParent = this.A01) == null) {
            return false;
        }
        try {
            zOnNestedFling = viewParent.onNestedFling(this.A04, f, f2, z);
            return zOnNestedFling;
        } catch (AbstractMethodError e) {
            A01(" does not implement interface method onNestedFling", A00(viewParent), e);
            return zOnNestedFling;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0051 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A07(int i, int i2) {
        boolean zOnStartNestedScroll;
        if (!((i2 != 0 ? this.A00 : this.A01) != null)) {
            if (!this.A02) {
                return false;
            }
            View view = this.A04;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof InterfaceC09240Jp) {
                    zOnStartNestedScroll = ((InterfaceC09240Jp) parent).CW0(view2, view, i, i2);
                } else {
                    if (i2 == 0) {
                        try {
                            zOnStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                        } catch (AbstractMethodError e) {
                            A01(" does not implement interface method onStartNestedScroll", A00(parent), e);
                        }
                    }
                    if (!(parent instanceof View)) {
                        view2 = parent;
                    }
                }
                if (zOnStartNestedScroll) {
                    if (i2 != 0) {
                        this.A00 = parent;
                    } else {
                        this.A01 = parent;
                    }
                    if (parent instanceof InterfaceC09240Jp) {
                        ((InterfaceC09240Jp) parent).CH2(view2, view, i, i2);
                    } else if (i2 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view2, view, i);
                            return true;
                        } catch (AbstractMethodError e2) {
                            A01(" does not implement interface method onNestedScrollAccepted", A00(parent), e2);
                            return true;
                        }
                    }
                }
                if (!(parent instanceof View)) {
                }
            }
            return false;
        }
        return true;
    }

    public C07510Be(View view) {
        this.A04 = view;
    }

    @NeverInline
    public static void A01(String str, StringBuilder sb, Throwable th) {
        sb.append(str);
        Log.e("ViewParentCompat", sb.toString(), th);
    }
}

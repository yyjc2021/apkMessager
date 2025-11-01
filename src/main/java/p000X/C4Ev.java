package p000X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.widget.text.BetterEditTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Ev */
/* loaded from: classes3.dex */
public abstract class C4Ev extends C0U5 {
    public static final Rect A09 = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final C4IR A0A = new C4IR() { // from class: X.1sq
    };
    public C91144Nh A02;
    public final View A03;
    public final AccessibilityManager A04;
    public final Rect A06 = new Rect();
    public final Rect A05 = new Rect();
    public final Rect A07 = new Rect();
    public final int[] A08 = new int[2];
    public int A00 = Integer.MIN_VALUE;
    public int A01 = Integer.MIN_VALUE;
    public int mHoveredVirtualViewId = Integer.MIN_VALUE;

    public C4Ev(View view) {
        this.A03 = view;
        this.A04 = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static int A08(Rect rect, Rect rect2, int i) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return Math.max(0, i2 - i3);
    }

    public static int A09(Rect rect, Rect rect2, int i) {
        int iHeight;
        int i2;
        int iHeight2;
        if (i == 17) {
            iHeight = rect.top + (rect.height() / 2);
            i2 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
                iHeight = rect.top + (rect.height() / 2);
                i2 = rect2.top;
                iHeight2 = rect2.height();
            }
            iHeight = rect.left + (rect.width() / 2);
            i2 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - (i2 + (iHeight2 / 2)));
    }

    private AccessibilityEvent A0A(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        if (i == -1) {
            this.A03.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA0c = A0c(i);
        accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatA0c.A05());
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompatA0c.A02;
        accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
        A0h(accessibilityEventObtain, i);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
        View view = this.A03;
        accessibilityEventObtain.setSource(view, i);
        accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityNodeInfoCompat A0B(int i) {
        boolean z;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        accessibilityNodeInfoCompat.A0C(C18M.A00(68));
        Rect rect = A09;
        accessibilityNodeInfo.setBoundsInParent(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        View view = this.A03;
        accessibilityNodeInfoCompat.A00 = -1;
        accessibilityNodeInfo.setParent(view);
        A0j(accessibilityNodeInfoCompat, i);
        if (accessibilityNodeInfoCompat.A05() == null && accessibilityNodeInfo.getContentDescription() == null) {
            throw AnonymousClass001.A0T("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.A05;
        accessibilityNodeInfo.getBoundsInParent(rect2);
        if (rect2.equals(rect)) {
            throw AnonymousClass001.A0T("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfo.getActions();
        if ((actions & 64) != 0) {
            throw AnonymousClass001.A0T("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        int i2 = 128;
        if ((actions & 128) != 0) {
            throw AnonymousClass001.A0T("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfo.setPackageName(view.getContext().getPackageName());
        accessibilityNodeInfoCompat.A01 = i;
        accessibilityNodeInfo.setSource(view, i);
        if (this.A00 == i) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            i2 = 64;
        }
        accessibilityNodeInfoCompat.A08(i2);
        if (this.A01 == i) {
            z = true;
            accessibilityNodeInfoCompat.A08(2);
        } else {
            z = false;
            if (accessibilityNodeInfo.isFocusable()) {
                accessibilityNodeInfoCompat.A08(1);
            }
        }
        accessibilityNodeInfo.setFocused(z);
        int[] iArr = this.A08;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.A06;
        accessibilityNodeInfo.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            accessibilityNodeInfo.getBoundsInParent(rect3);
            if (accessibilityNodeInfoCompat.A00 != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                for (int i3 = accessibilityNodeInfoCompat.A00; i3 != -1; i3 = accessibilityNodeInfoCompat2.A00) {
                    accessibilityNodeInfoCompat2.A00 = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoCompat2.A02;
                    accessibilityNodeInfo2.setParent(view, -1);
                    accessibilityNodeInfo2.setBoundsInParent(rect);
                    A0j(accessibilityNodeInfoCompat2, i3);
                    accessibilityNodeInfo2.getBoundsInParent(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.A07;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfo.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                break;
                            }
                            parent = view2.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfo.setVisibleToUser(true);
                            return accessibilityNodeInfoCompat;
                        }
                    }
                }
            }
        }
        return accessibilityNodeInfoCompat;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0185, code lost:
    
        if (r0 < r1) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0187, code lost:
    
        r11 = r2.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x01ab, code lost:
    
        if (r0 >= 0) goto L192;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C(int i, Rect rect) {
        int iLastIndexOf;
        Object obj;
        int iWidth;
        int iA00;
        int iHeight;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A0k(arrayListA0t);
        C0AF c0af = new C0AF();
        for (int i2 = 0; i2 < arrayListA0t.size(); i2++) {
            c0af.A08(AnonymousClass001.A01(arrayListA0t.get(i2)), A0B(AnonymousClass001.A01(arrayListA0t.get(i2))));
        }
        int i3 = this.A01;
        int iA02 = Integer.MIN_VALUE;
        Object objA00 = i3 == Integer.MIN_VALUE ? null : AbstractC07690Bw.A00(c0af, i3);
        if (i == 1 || i == 2) {
            boolean zA1P = AnonymousClass001.A1P(this.A03.getLayoutDirection(), 1);
            C4IR c4ir = A0A;
            int iA002 = c0af.A00();
            ArrayList arrayListA0u = AnonymousClass001.A0u(iA002);
            for (int i4 = 0; i4 < iA002; i4++) {
                arrayListA0u.add(c0af.A05(i4));
            }
            C4Y8 c4y8 = new C4Y8();
            c4y8.A00 = new Rect();
            c4y8.A01 = new Rect();
            c4y8.A03 = zA1P;
            c4y8.A02 = c4ir;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Collections.sort(arrayListA0u, c4y8);
            if (i != 1) {
                int size = arrayListA0u.size();
                iLastIndexOf = (objA00 == null ? -1 : arrayListA0u.lastIndexOf(objA00)) + 1;
            } else {
                int size2 = arrayListA0u.size();
                if (objA00 != null) {
                    size2 = arrayListA0u.indexOf(objA00);
                }
                iLastIndexOf = size2 - 1;
            }
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw AnonymousClass001.A0L("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i5 = this.A01;
            if (i5 != Integer.MIN_VALUE) {
                A0c(i5).A02.getBoundsInParent(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view = this.A03;
                int width = view.getWidth();
                int height = view.getHeight();
                if (i == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i != 17) {
                if (i == 33) {
                    iHeight = rect2.height() + 1;
                } else if (i == 66) {
                    iWidth = -(rect2.width() + 1);
                } else {
                    if (i != 130) {
                        throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect2.height() + 1);
                }
                rect3.offset(0, iHeight);
                iA00 = c0af.A00();
                Rect rect4 = new Rect();
                obj = null;
                for (int i6 = 0; i6 < iA00; i6++) {
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) c0af.A05(i6);
                    if (accessibilityNodeInfoCompat != objA00) {
                        accessibilityNodeInfoCompat.A02.getBoundsInParent(rect4);
                        if (A0E(rect2, rect4, i)) {
                            if (!A0E(rect2, rect3, i) || A0F(rect2, rect4, rect3, i)) {
                                rect3.set(rect4);
                                obj = accessibilityNodeInfoCompat;
                            } else if (!A0F(rect2, rect3, rect4, i)) {
                                int iA08 = A08(rect2, rect4, i);
                                int iA09 = A09(rect2, rect4, i);
                                int i7 = (iA08 * 13 * iA08) + (iA09 * iA09);
                                int iA082 = A08(rect2, rect3, i);
                                int iA092 = A09(rect2, rect3, i);
                                if (i7 < (iA082 * 13 * iA082) + (iA092 * iA092)) {
                                }
                            }
                        }
                    }
                }
            } else {
                iWidth = rect2.width() + 1;
            }
            rect3.offset(iWidth, 0);
            iA00 = c0af.A00();
            Rect rect42 = new Rect();
            obj = null;
            while (i6 < iA00) {
            }
        }
        if (obj != null) {
            iA02 = c0af.A02(c0af.A03(obj));
        }
        return A0H(this, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(Rect rect, Rect rect2, int i) {
        int i2;
        int i3;
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
                if (rect2.bottom >= rect.top) {
                }
            }
            if (rect2.right < rect.left) {
                return false;
            }
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (rect2.bottom >= rect.top) {
                return false;
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return i2 <= i3;
    }

    public static boolean A0E(Rect rect, Rect rect2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i == 17) {
            int i6 = rect.right;
            int i7 = rect2.right;
            if (i6 <= i7 && rect.left < i7) {
                return false;
            }
            i2 = rect.left;
            i3 = rect2.left;
        } else {
            if (i != 33) {
                if (i == 66) {
                    int i8 = rect.left;
                    int i9 = rect2.left;
                    if (i8 >= i9 && rect.right > i9) {
                        return false;
                    }
                    i4 = rect.right;
                    i5 = rect2.right;
                } else {
                    if (i != 130) {
                        throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    int i10 = rect.top;
                    int i11 = rect2.top;
                    if (i10 >= i11 && rect.bottom > i11) {
                        return false;
                    }
                    i4 = rect.bottom;
                    i5 = rect2.bottom;
                }
                return i4 < i5;
            }
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            if (i12 <= i13 && rect.top < i13) {
                return false;
            }
            i2 = rect.top;
            i3 = rect2.top;
        }
        return i2 > i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(Rect rect, Rect rect2, Rect rect3, int i) {
        int i2;
        int i3;
        int iA08;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean zA0D = A0D(rect, rect2, i);
        if (!A0D(rect, rect3, i) && zA0D) {
            boolean z = true;
            if (i == 17) {
                i2 = rect.left;
                i3 = rect3.right;
            } else {
                if (i != 33) {
                    if (i == 66) {
                        i6 = rect.right;
                        i7 = rect3.left;
                    } else {
                        if (i != 130) {
                            throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i6 = rect.bottom;
                        i7 = rect3.top;
                    }
                    if (i6 > i7) {
                        z = false;
                    }
                    if (z && i != 17 && i != 66) {
                        iA08 = A08(rect, rect2, i);
                        if (i != 33) {
                            i4 = rect.top;
                            i5 = rect3.top;
                        } else {
                            if (i != 130) {
                                throw AnonymousClass001.A0L("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i4 = rect3.bottom;
                            i5 = rect.bottom;
                        }
                        if (iA08 >= Math.max(1, i4 - i5)) {
                        }
                    }
                    return true;
                }
                i2 = rect.top;
                i3 = rect3.bottom;
            }
            if (i2 < i3) {
            }
            if (z) {
                iA08 = A08(rect, rect2, i);
                if (i != 33) {
                }
                if (iA08 >= Math.max(1, i4 - i5)) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean A0G(C4Ev c4Ev, int i) {
        if (c4Ev.A01 != i) {
            return false;
        }
        c4Ev.A01 = Integer.MIN_VALUE;
        c4Ev.A0g(i, false);
        c4Ev.A0f(i, 8);
        return true;
    }

    public static final boolean A0H(C4Ev c4Ev, int i) {
        int i2;
        View view = c4Ev.A03;
        if ((view.isFocused() || view.requestFocus()) && (i2 = c4Ev.A01) != i) {
            if (i2 != Integer.MIN_VALUE) {
                A0G(c4Ev, i2);
            }
            if (i != Integer.MIN_VALUE) {
                c4Ev.A01 = i;
                c4Ev.A0g(i, true);
                c4Ev.A0f(i, 8);
                return true;
            }
        }
        return false;
    }

    private void A0i(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    private void updateHoveredVirtualView(int i) {
        int i2 = this.mHoveredVirtualViewId;
        if (i2 != i) {
            this.mHoveredVirtualViewId = i;
            A0f(i, 128);
            A0f(i2, 256);
        }
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Vs, X.4Nh] */
    @Override // p000X.C0U5
    public C11780Vs A0a(View view) {
        C91144Nh c91144Nh = this.A02;
        if (c91144Nh != null) {
            return c91144Nh;
        }
        ?? r0 = new C11780Vs() { // from class: X.4Nh
            @Override // p000X.C11780Vs
            public AccessibilityNodeInfoCompat A00(int i) {
                return new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(this.A00.A0c(i).A02));
            }

            @Override // p000X.C11780Vs
            public AccessibilityNodeInfoCompat A01(int i) {
                C4Ev c4Ev = this.A00;
                int i2 = i == 2 ? c4Ev.A00 : c4Ev.A01;
                if (i2 == Integer.MIN_VALUE) {
                    return null;
                }
                return A00(i2);
            }

            @Override // p000X.C11780Vs
            public boolean A03(int i, int i2, Bundle bundle) {
                int i3;
                int i4;
                C4Ev c4Ev = this.A00;
                if (i == -1) {
                    return c4Ev.A03.performAccessibilityAction(i2, bundle);
                }
                if (i2 == 1) {
                    return C4Ev.A0H(c4Ev, i);
                }
                if (i2 == 2) {
                    return C4Ev.A0G(c4Ev, i);
                }
                if (i2 == 64) {
                    AccessibilityManager accessibilityManager = c4Ev.A04;
                    if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = c4Ev.A00) == i) {
                        return false;
                    }
                    if (i3 != Integer.MIN_VALUE) {
                        c4Ev.A00 = Integer.MIN_VALUE;
                        c4Ev.A03.invalidate();
                        c4Ev.A0f(i3, 65536);
                    }
                    c4Ev.A00 = i;
                    c4Ev.A03.invalidate();
                    i4 = Constants.LOAD_RESULT_PGO;
                } else {
                    if (i2 != 128) {
                        return c4Ev.A0m(i, i2);
                    }
                    if (c4Ev.A00 != i) {
                        return false;
                    }
                    c4Ev.A00 = Integer.MIN_VALUE;
                    c4Ev.A03.invalidate();
                    i4 = 65536;
                }
                c4Ev.A0f(i, i4);
                return true;
            }
        };
        this.A02 = r0;
        return r0;
    }

    public int A0b(float f, float f2) {
        return ((C84703wj) this).A00.A06(f) ? 1 : Integer.MIN_VALUE;
    }

    public AccessibilityNodeInfoCompat A0c(int i) {
        if (i != -1) {
            return A0B(i);
        }
        View view = this.A03;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain(view));
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ArrayList arrayList = new ArrayList();
        A0k(arrayList);
        if (accessibilityNodeInfo.getChildCount() > 0 && arrayList.size() > 0) {
            throw AnonymousClass001.A0T("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            accessibilityNodeInfo.addChild(view, AnonymousClass001.A01(arrayList.get(i2)));
        }
        return accessibilityNodeInfoCompat;
    }

    public final void A0d() {
        View view;
        ViewParent parent;
        if (!this.A04.isEnabled() || (parent = (view = this.A03).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        accessibilityEventObtain.setContentChangeTypes(1);
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }

    public final void A0e(int i) {
        View view;
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.A04.isEnabled() || (parent = (view = this.A03).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventA0A = A0A(i, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        accessibilityEventA0A.setContentChangeTypes(0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventA0A);
    }

    public final void A0f(int i, int i2) {
        View view;
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.A04.isEnabled() || (parent = (view = this.A03).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, A0A(i, i2));
    }

    public void A0g(int i, boolean z) {
    }

    public void A0h(AccessibilityEvent accessibilityEvent, int i) {
        if (this instanceof C84703wj) {
            accessibilityEvent.setContentDescription(i == 1 ? ((C84703wj) this).A00.getResources().getString(2132017790) : null);
        }
    }

    public void A0j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i) {
        BetterEditTextView betterEditTextView = ((C84703wj) this).A00;
        String string = i == 1 ? betterEditTextView.getResources().getString(2132017790) : null;
        accessibilityNodeInfoCompat.A02.setBoundsInParent((i == 1 && betterEditTextView.A08) ? AbstractC49292Ff.A00(betterEditTextView.getContext()) ? new Rect(0, 0, betterEditTextView.getCompoundPaddingLeft(), betterEditTextView.getHeight()) : new Rect(betterEditTextView.getWidth() - betterEditTextView.getCompoundPaddingRight(), 0, betterEditTextView.getWidth(), betterEditTextView.getHeight()) : new Rect(0, 0, 1, 1));
        if (string == null) {
            string = "";
        }
        accessibilityNodeInfoCompat.A0E(string);
        accessibilityNodeInfoCompat.A08(16);
        accessibilityNodeInfoCompat.A0L(true);
        accessibilityNodeInfoCompat.A0C(Button.class.getName());
    }

    public void A0k(List list) {
        if (((C84703wj) this).A00.A08) {
            list.add(1);
        }
    }

    public final void A0l(boolean z, int i, Rect rect) {
        int i2 = this.A01;
        if (i2 != Integer.MIN_VALUE) {
            A0G(this, i2);
        }
        if (z) {
            A0C(i, rect);
        }
    }

    public boolean A0m(int i, int i2) {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0n(KeyEvent keyEvent) {
        int i;
        int i2 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i = 33;
                                } else if (keyCode != 21) {
                                    i = 66;
                                    if (keyCode != 22) {
                                        i = 130;
                                    }
                                } else {
                                    i = 17;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i2 < repeatCount && A0C(i, null)) {
                                    i2++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                int i3 = this.A01;
                                if (i3 != Integer.MIN_VALUE) {
                                    A0m(i3, 16);
                                }
                                return true;
                            }
                            break;
                    }
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return A0C(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return A0C(1, null);
                }
            }
        }
        return false;
    }

    public final boolean A0o(MotionEvent motionEvent) {
        AccessibilityManager accessibilityManager = this.A04;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                int iA0b = A0b(motionEvent.getX(), motionEvent.getY());
                updateHoveredVirtualView(iA0b);
                if (iA0b != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && this.mHoveredVirtualViewId != Integer.MIN_VALUE) {
                updateHoveredVirtualView(Integer.MIN_VALUE);
                return true;
            }
        }
        return false;
    }
}

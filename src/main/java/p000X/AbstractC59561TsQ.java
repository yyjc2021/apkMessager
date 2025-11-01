package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeConverter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowId;
import android.widget.ImageView;
import android.widget.ListView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.TsQ */
/* loaded from: classes11.dex */
public abstract class AbstractC59561TsQ implements Cloneable {
    public static ThreadLocal A0T;
    public static final THt A0U;
    public static final int[] A0V;
    public static final Animator[] A0W = new Animator[0];
    public long A02;
    public long A04;
    public SZ8 A07;
    public S8v A08;
    public SZ9 A0A;
    public ArrayList A0H;
    public ArrayList A0I;
    public UAk[] A0S;
    public String A0E = AnonymousClass001.A0Y(this);
    public long A03 = -1;
    public long A01 = -1;
    public TimeInterpolator A05 = null;
    public ArrayList A0J = AnonymousClass001.A0t();
    public ArrayList A0K = AnonymousClass001.A0t();
    public ArrayList A0P = null;
    public C58392TCt A0D = new C58392TCt();
    public C58392TCt A0C = new C58392TCt();
    public C56460S8l A0B = null;
    public int[] A0N = A0V;
    public boolean A0L = false;
    public ArrayList A0G = AnonymousClass001.A0t();
    public Animator[] A0R = A0W;
    public int A00 = 0;
    public boolean A0Q = false;
    public boolean A0M = false;
    public AbstractC59561TsQ A09 = null;
    public ArrayList A0O = null;
    public ArrayList A0F = AnonymousClass001.A0t();
    public THt A06 = A0U;

    static {
        int[] iArrA1Z = AbstractC56224RyX.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 2;
        iArrA1Z[1] = 1;
        iArrA1Z[2] = 3;
        iArrA1Z[3] = 4;
        A0V = iArrA1Z;
        A0U = new THt();
        A0T = new ThreadLocal();
    }

    public static Path A03(int i, int i2, int i3, int i4) {
        Path path = new Path();
        path.moveTo(i, i2);
        path.lineTo(i3, i4);
        return path;
    }

    public static C06A A04() {
        ThreadLocal threadLocal = A0T;
        C06A c06a = (C06A) threadLocal.get();
        if (c06a != null) {
            return c06a;
        }
        C06A c06a2 = new C06A(0);
        threadLocal.set(c06a2);
        return c06a2;
    }

    public static AbstractC59561TsQ A05(C56460S8l c56460S8l, int i) {
        return (AbstractC59561TsQ) c56460S8l.A02.get(i);
    }

    public static void A06(View view, TN1 tn1, C58392TCt c58392TCt) {
        c58392TCt.A02.put(view, tn1);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = c58392TCt.A00;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            C06A c06a = c58392TCt.A01;
            if (c06a.containsKey(transitionName)) {
                c06a.put(transitionName, null);
            } else {
                c06a.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                AnonymousClass033 anonymousClass033 = c58392TCt.A03;
                if (anonymousClass033.A02(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    anonymousClass033.A0D(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) anonymousClass033.A06(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    anonymousClass033.A0D(itemIdAtPosition, null);
                }
            }
        }
    }

    private void A07(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList arrayList = this.A0P;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                if (view.getParent() instanceof ViewGroup) {
                    TN1 tn1 = new TN1(view);
                    if (z) {
                        A0h(tn1);
                    } else {
                        A0f(tn1);
                    }
                    tn1.A01.add(this);
                    A0g(tn1);
                    A06(view, tn1, z ? this.A0D : this.A0C);
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        A07(viewGroup.getChildAt(i), z);
                    }
                }
            }
        }
    }

    public static void A08(C0SJ c0sj, C0SJ c0sj2, AbstractC59561TsQ abstractC59561TsQ, Object obj, Object obj2) {
        View view = (View) obj;
        if (view == null || !abstractC59561TsQ.A0k(view)) {
            return;
        }
        Object obj3 = c0sj.get(obj2);
        Object obj4 = c0sj2.get(view);
        if (obj3 == null || obj4 == null) {
            return;
        }
        abstractC59561TsQ.A0I.add(obj3);
        abstractC59561TsQ.A0H.add(obj4);
        c0sj.remove(obj2);
        c0sj2.remove(view);
    }

    public static void A09(UBI ubi, AbstractC59561TsQ abstractC59561TsQ, AbstractC59561TsQ abstractC59561TsQ2, boolean z) {
        AbstractC59561TsQ abstractC59561TsQ3 = abstractC59561TsQ.A09;
        if (abstractC59561TsQ3 != null) {
            A09(ubi, abstractC59561TsQ3, abstractC59561TsQ2, z);
        }
        ArrayList arrayList = abstractC59561TsQ.A0O;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        UAk[] uAkArr = abstractC59561TsQ.A0S;
        if (uAkArr == null) {
            uAkArr = new UAk[size];
        }
        abstractC59561TsQ.A0S = null;
        UAk[] uAkArr2 = (UAk[]) arrayList.toArray(uAkArr);
        for (int i = 0; i < size; i++) {
            UAk uAk = uAkArr2[i];
            switch (((C58776TcU) ubi).f3354$t) {
                case 0:
                    uAk.CbX(abstractC59561TsQ2);
                    break;
                case 1:
                    uAk.CbT(abstractC59561TsQ2);
                    break;
                case 2:
                    uAk.CbS(abstractC59561TsQ2);
                    break;
                case 3:
                    uAk.CbV();
                    break;
                case 4:
                    uAk.CbW();
                    break;
            }
            uAkArr2[i] = null;
        }
        abstractC59561TsQ.A0S = uAkArr2;
    }

    private TN1 A0F(View view, boolean z) {
        C56460S8l c56460S8l = this.A0B;
        if (c56460S8l != null) {
            return c56460S8l.A0F(view, z);
        }
        return (TN1) (z ? this.A0D : this.A0C).A02.get(view);
    }

    private void A0K() {
        long jMax;
        if (this instanceof C56460S8l) {
            C56460S8l c56460S8l = (C56460S8l) this;
            ((AbstractC59561TsQ) c56460S8l).A04 = 0L;
            S8s s8s = new S8s(c56460S8l);
            int i = 0;
            while (true) {
                ArrayList arrayList = c56460S8l.A02;
                if (i >= arrayList.size()) {
                    return;
                }
                AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) arrayList.get(i);
                abstractC59561TsQ.A0c(s8s);
                abstractC59561TsQ.A0K();
                long j = abstractC59561TsQ.A04;
                boolean z = c56460S8l.A03;
                long j2 = ((AbstractC59561TsQ) c56460S8l).A04;
                if (z) {
                    jMax = Math.max(j2, j);
                } else {
                    abstractC59561TsQ.A02 = j2;
                    jMax = j2 + j;
                }
                ((AbstractC59561TsQ) c56460S8l).A04 = jMax;
                i++;
            }
        } else {
            C06A c06aA04 = A04();
            this.A04 = 0L;
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.A0F;
                if (i2 >= arrayList2.size()) {
                    arrayList2.clear();
                    return;
                }
                Animator animator = (Animator) arrayList2.get(i2);
                C57177Shz c57177Shz = (C57177Shz) c06aA04.get(animator);
                if (animator != null && c57177Shz != null) {
                    long j3 = this.A01;
                    if (j3 >= 0) {
                        c57177Shz.A00.setDuration(j3);
                    }
                    long j4 = this.A03;
                    if (j4 >= 0) {
                        Animator animator2 = c57177Shz.A00;
                        animator2.setStartDelay(j4 + animator2.getStartDelay());
                    }
                    TimeInterpolator timeInterpolator = this.A05;
                    if (timeInterpolator != null) {
                        c57177Shz.A00.setInterpolator(timeInterpolator);
                    }
                    this.A0G.add(animator);
                    this.A04 = Math.max(this.A04, animator.getTotalDuration());
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0213 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x024f A[PHI: r16
      0x024f: PHI (r16v1 int) = (r16v0 int), (r16v3 int) binds: [B:294:0x024d, B:266:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0Y(ViewGroup viewGroup, C58392TCt c58392TCt, C58392TCt c58392TCt2, ArrayList arrayList, ArrayList arrayList2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Animator animator;
        View view;
        TN1 tn1;
        SZ9 sz9;
        Rect rect;
        int i;
        int i2;
        int i3;
        int iCenterX;
        int iCenterY;
        int i4;
        int i5;
        int i6;
        int iAbs;
        long j;
        long jA0A;
        int[] iArr;
        int[] iArr2;
        Number numberA0m;
        int length;
        int i7;
        if (this instanceof C56460S8l) {
            C56460S8l c56460S8l = (C56460S8l) this;
            long j2 = ((AbstractC59561TsQ) c56460S8l).A03;
            int size = c56460S8l.A02.size();
            for (int i8 = 0; i8 < size; i8++) {
                AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) c56460S8l.A02.get(i8);
                if (j2 > 0 && (c56460S8l.A03 || i8 == 0)) {
                    long j3 = abstractC59561TsQ.A03;
                    if (j3 > 0) {
                        abstractC59561TsQ.A03 = j3 + j2;
                    } else {
                        abstractC59561TsQ.A03 = j2;
                    }
                }
                abstractC59561TsQ.A0Y(viewGroup, c58392TCt, c58392TCt2, arrayList, arrayList2);
            }
            return;
        }
        C06A c06aA04 = A04();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size2 = arrayList.size();
        boolean zA1S = AnonymousClass001.A1S(A0D().A08);
        long jMin = Long.MAX_VALUE;
        for (int i9 = 0; i9 < size2; i9++) {
            TN1 tn12 = (TN1) arrayList.get(i9);
            TN1 tn13 = (TN1) arrayList2.get(i9);
            if (tn12 != null && !tn12.A01.contains(this)) {
                tn12 = null;
            }
            if (tn13 != null && !tn13.A01.contains(this)) {
                tn13 = null;
            }
            if (tn12 == null) {
                if (tn13 != null) {
                    Animator animatorA0A = A0A(viewGroup, tn12, tn13);
                    if (animatorA0A != null) {
                        if (tn13 != null) {
                            view = tn13.A00;
                            String[] strArr = this instanceof S8m ? S8m.A05 : this instanceof S8o ? S8o.A01 : this instanceof S8n ? S8n.A03 : null;
                            animator = animatorA0A;
                            if (strArr != null && (length = strArr.length) > 0) {
                                tn1 = new TN1(view);
                                TN1 tn14 = (TN1) c58392TCt2.A02.get(view);
                                if (tn14 != null) {
                                    int i10 = 0;
                                    do {
                                        Map map = tn1.A02;
                                        String str = strArr[i10];
                                        map.put(str, tn14.A02.get(str));
                                        i10++;
                                    } while (i10 < length);
                                }
                                int size3 = c06aA04.size();
                                while (i7 < size3) {
                                    C57177Shz c57177Shz = (C57177Shz) c06aA04.get(c06aA04.A04(i7));
                                    i7 = (c57177Shz.A04 != null && c57177Shz.A01 == view && c57177Shz.A05.equals(this.A0E) && c57177Shz.A04.equals(tn1)) ? 0 : i7 + 1;
                                }
                            }
                            sz9 = this.A0A;
                            if (sz9 != null) {
                                S8w s8w = (S8w) sz9;
                                if (tn12 == null && tn13 == null) {
                                    jA0A = 0;
                                } else {
                                    SZ8 sz8 = this.A07;
                                    if (sz8 == null) {
                                        rect = null;
                                        if (tn13 == null && (tn12 == null || (numberA0m = C18N.A0m("android:visibilityPropagation:visibility", tn12.A02)) == null || numberA0m.intValue() != 0)) {
                                            tn12 = tn13;
                                            i = 1;
                                        } else {
                                            i = -1;
                                        }
                                        if (tn12 != null || (iArr2 = (int[]) tn12.A02.get("android:visibilityPropagation:center")) == null) {
                                            i2 = -1;
                                            if (tn12 != null) {
                                                i3 = -1;
                                                int[] iArr3 = new int[2];
                                                viewGroup.getLocationOnScreen(iArr3);
                                                int iRound = iArr3[0] + Math.round(viewGroup.getTranslationX());
                                                int iRound2 = iArr3[1] + Math.round(viewGroup.getTranslationY());
                                                int width = iRound + viewGroup.getWidth();
                                                int height = iRound2 + viewGroup.getHeight();
                                                if (rect != null) {
                                                    iCenterX = rect.centerX();
                                                    iCenterY = rect.centerY();
                                                } else {
                                                    iCenterX = (iRound + width) / 2;
                                                    iCenterY = (iRound2 + height) / 2;
                                                }
                                                i4 = s8w.A00;
                                                if (i4 == 8388613) {
                                                    i5 = width - i2;
                                                    if (viewGroup.getLayoutDirection() != 1) {
                                                    }
                                                    i6 = iCenterY - i3;
                                                    iAbs = Math.abs(i6) + i5;
                                                    float f = iAbs;
                                                    int i11 = s8w.A00;
                                                    float width2 = f / ((i11 != 5 || i11 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight());
                                                    j = this.A01;
                                                    if (j < 0) {
                                                        j = 300;
                                                    }
                                                    jA0A = AbstractC36435HSq.A0A((j * i) / 3.0f, width2);
                                                } else if (i4 != 5) {
                                                    if (i4 != 80) {
                                                        iAbs = 0;
                                                        float f2 = iAbs;
                                                        int i112 = s8w.A00;
                                                        if (i112 != 5) {
                                                            float width22 = f2 / ((i112 != 5 || i112 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight());
                                                            j = this.A01;
                                                            if (j < 0) {
                                                            }
                                                            jA0A = AbstractC36435HSq.A0A((j * i) / 3.0f, width22);
                                                        }
                                                    } else {
                                                        i5 = i3 - iRound2;
                                                        i6 = iCenterX - i2;
                                                        iAbs = Math.abs(i6) + i5;
                                                        float f22 = iAbs;
                                                        int i1122 = s8w.A00;
                                                    }
                                                }
                                                i5 = i2 - iRound;
                                                i6 = iCenterY - i3;
                                                iAbs = Math.abs(i6) + i5;
                                                float f222 = iAbs;
                                                int i11222 = s8w.A00;
                                            }
                                        } else {
                                            i2 = iArr2[0];
                                        }
                                        iArr = (int[]) tn12.A02.get("android:visibilityPropagation:center");
                                        if (iArr == null) {
                                            i3 = iArr[1];
                                        }
                                        int[] iArr32 = new int[2];
                                        viewGroup.getLocationOnScreen(iArr32);
                                        int iRound3 = iArr32[0] + Math.round(viewGroup.getTranslationX());
                                        int iRound22 = iArr32[1] + Math.round(viewGroup.getTranslationY());
                                        int width3 = iRound3 + viewGroup.getWidth();
                                        int height2 = iRound22 + viewGroup.getHeight();
                                        if (rect != null) {
                                        }
                                        i4 = s8w.A00;
                                        if (i4 == 8388613) {
                                        }
                                        i5 = i2 - iRound3;
                                        i6 = iCenterY - i3;
                                        iAbs = Math.abs(i6) + i5;
                                        float f2222 = iAbs;
                                        int i112222 = s8w.A00;
                                    } else {
                                        if (sz8 instanceof C56459S8k) {
                                            rect = ((C56459S8k) sz8).A00;
                                            if (rect.isEmpty()) {
                                            }
                                        } else {
                                            rect = ((C56458S8j) sz8).A00;
                                        }
                                        if (tn13 == null) {
                                            i = -1;
                                            if (tn12 != null) {
                                                i2 = -1;
                                                if (tn12 != null) {
                                                    iArr = (int[]) tn12.A02.get("android:visibilityPropagation:center");
                                                    if (iArr == null) {
                                                    }
                                                    int[] iArr322 = new int[2];
                                                    viewGroup.getLocationOnScreen(iArr322);
                                                    int iRound32 = iArr322[0] + Math.round(viewGroup.getTranslationX());
                                                    int iRound222 = iArr322[1] + Math.round(viewGroup.getTranslationY());
                                                    int width32 = iRound32 + viewGroup.getWidth();
                                                    int height22 = iRound222 + viewGroup.getHeight();
                                                    if (rect != null) {
                                                    }
                                                    i4 = s8w.A00;
                                                    if (i4 == 8388613) {
                                                    }
                                                    i5 = i2 - iRound32;
                                                    i6 = iCenterY - i3;
                                                    iAbs = Math.abs(i6) + i5;
                                                    float f22222 = iAbs;
                                                    int i1122222 = s8w.A00;
                                                }
                                            }
                                        }
                                    }
                                }
                                sparseIntArray.put(this.A0F.size(), (int) jA0A);
                                jMin = Math.min(jA0A, jMin);
                            }
                            String str2 = this.A0E;
                            WindowId windowId = viewGroup.getWindowId();
                            C57177Shz c57177Shz2 = new C57177Shz();
                            c57177Shz2.A01 = view;
                            c57177Shz2.A05 = str2;
                            c57177Shz2.A04 = tn1;
                            c57177Shz2.A02 = windowId;
                            c57177Shz2.A03 = this;
                            c57177Shz2.A00 = animatorA0A;
                            Animator animator2 = animatorA0A;
                            if (zA1S) {
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.play(animator);
                                animator2 = animatorSet;
                            }
                            c06aA04.put(animator2, c57177Shz2);
                            this.A0F.add(animator2);
                        } else {
                            animator = animatorA0A;
                            view = tn12.A00;
                        }
                        tn1 = null;
                        sz9 = this.A0A;
                        if (sz9 != null) {
                        }
                        String str22 = this.A0E;
                        WindowId windowId2 = viewGroup.getWindowId();
                        C57177Shz c57177Shz22 = new C57177Shz();
                        c57177Shz22.A01 = view;
                        c57177Shz22.A05 = str22;
                        c57177Shz22.A04 = tn1;
                        c57177Shz22.A02 = windowId2;
                        c57177Shz22.A03 = this;
                        c57177Shz22.A00 = animatorA0A;
                        Animator animator22 = animatorA0A;
                        if (zA1S) {
                        }
                        c06aA04.put(animator22, c57177Shz22);
                        this.A0F.add(animator22);
                    }
                }
            } else if (tn13 == null || A0l(tn12, tn13)) {
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i12 = 0; i12 < sparseIntArray.size(); i12++) {
                Animator animator3 = ((C57177Shz) c06aA04.get(this.A0F.get(sparseIntArray.keyAt(i12)))).A00;
                animator3.setStartDelay((sparseIntArray.valueAt(i12) - jMin) + animator3.getStartDelay());
            }
        }
    }

    private boolean A0l(TN1 tn1, TN1 tn12) {
        String[] strArr;
        if (this instanceof S8o) {
            if (tn1 == null) {
                if (tn12 != null) {
                }
            } else if (tn12 != null && tn12.A02.containsKey("android:visibility:visibility") != tn1.A02.containsKey("android:visibility:visibility")) {
                return false;
            }
            TDV tdvA01 = S8o.A01(tn1, tn12);
            if (tdvA01.A05 && (tdvA01.A01 == 0 || tdvA01.A00 == 0)) {
                return true;
            }
        } else if (tn1 != null && tn12 != null) {
            if (this instanceof S8m) {
                strArr = S8m.A05;
            } else if (this instanceof S8n) {
                strArr = S8n.A03;
            } else {
                Map map = tn1.A02;
                Iterator itA0v = C18O.A0v(map);
                while (itA0v.hasNext()) {
                    Object next = itA0v.next();
                    Object obj = map.get(next);
                    Object obj2 = tn12.A02.get(next);
                    if (obj == null) {
                        if (obj2 != null) {
                            return true;
                        }
                    } else if (obj2 == null || (!obj.equals(obj2))) {
                        return true;
                    }
                }
            }
            for (String str : strArr) {
                Object obj3 = tn1.A02.get(str);
                Object obj4 = tn12.A02.get(str);
                if (obj3 == null) {
                    if (obj4 != null) {
                        return true;
                    }
                } else if (obj4 == null || (!obj3.equals(obj4))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x033a, code lost:
    
        if (r6.A0L != false) goto L249;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x009e  */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.animation.Animator, android.animation.ObjectAnimator] */
    /* JADX WARN: Type inference failed for: r2v29, types: [android.animation.Animator, android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.S2P, android.animation.Animator$AnimatorListener, android.animation.Animator$AnimatorPauseListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator A0A(ViewGroup viewGroup, TN1 tn1, TN1 tn12) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ObjectAnimator objectAnimator;
        boolean z;
        int iIndexOfChild;
        View view;
        S2O s2o;
        Animator animator;
        int i;
        Path pathA03;
        Property property;
        ObjectAnimator objectAnimatorOfObject;
        if (this instanceof S8m) {
            S8m s8m = (S8m) this;
            if (tn1 == null || tn12 == null) {
                return null;
            }
            Map map = tn1.A02;
            Map map2 = tn12.A02;
            Object obj = map.get("android:changeBounds:parent");
            Object obj2 = map2.get("android:changeBounds:parent");
            if (obj == null || obj2 == null) {
                return null;
            }
            View view2 = tn12.A00;
            Rect rect = (Rect) map.get("android:changeBounds:bounds");
            Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
            int i2 = rect.left;
            int i3 = rect2.left;
            int i4 = rect.top;
            int i5 = rect2.top;
            int i6 = rect.right;
            int i7 = rect2.right;
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            int i10 = i6 - i2;
            int i11 = i8 - i4;
            int i12 = i7 - i3;
            int i13 = i9 - i5;
            Object obj3 = map.get("android:changeBounds:clip");
            Object obj4 = map2.get("android:changeBounds:clip");
            if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
                i = 0;
            } else if (i2 == i3) {
                i = i4 != i5 ? 1 : 0;
                if (i6 != i7 || i8 != i9) {
                    i++;
                }
            }
            if (obj3 == null ? obj4 != null : !obj3.equals(obj4)) {
                i++;
            }
            if (i <= 0) {
                return null;
            }
            T9E.A02.A06(view2, i2, i4, i6, i8);
            if (i == 2) {
                if (i10 == i12 && i11 == i13) {
                    pathA03 = A03(i2, i4, i3, i5);
                    property = S8m.A02;
                } else {
                    C57183SiD c57183SiD = new C57183SiD();
                    c57183SiD.A06 = view2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(c57183SiD, (Property<C57183SiD, V>) S8m.A04, (TypeConverter) null, A03(i2, i4, i3, i5));
                    ObjectAnimator objectAnimatorOfObject3 = ObjectAnimator.ofObject(c57183SiD, (Property<C57183SiD, V>) S8m.A01, (TypeConverter) null, A03(i6, i8, i7, i9));
                    ?? animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfObject2, objectAnimatorOfObject3);
                    animatorSet.addListener(new S2J(c57183SiD, s8m));
                    objectAnimatorOfObject = animatorSet;
                    objectAnimator = objectAnimatorOfObject;
                    if (view2.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                        TKX.A01(viewGroup2, true);
                        AbstractC59561TsQ abstractC59561TsQA0D = s8m.A0D();
                        S8q s8q = new S8q();
                        s8q.A01 = false;
                        s8q.A00 = viewGroup2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        abstractC59561TsQA0D.A0c(s8q);
                        objectAnimator = objectAnimatorOfObject;
                    }
                }
            } else if (i2 == i3 && i4 == i5) {
                pathA03 = A03(i6, i8, i7, i9);
                property = S8m.A00;
            } else {
                pathA03 = A03(i2, i4, i3, i5);
                property = S8m.A03;
            }
            objectAnimatorOfObject = ObjectAnimator.ofObject(view2, (Property<View, V>) property, (TypeConverter) null, pathA03);
            objectAnimator = objectAnimatorOfObject;
            if (view2.getParent() instanceof ViewGroup) {
            }
        } else {
            if (!(this instanceof S8o)) {
                return null;
            }
            S8o s8o = (S8o) this;
            TDV tdvA01 = S8o.A01(tn1, tn12);
            if (!tdvA01.A05) {
                return null;
            }
            if (tdvA01.A03 == null && tdvA01.A02 == null) {
                return null;
            }
            if (tdvA01.A04) {
                objectAnimator = null;
                objectAnimator = null;
                if ((s8o.A00 & 1) == 1 && tn12 != null) {
                    if (tn1 == null) {
                        View view3 = (View) tn12.A00.getParent();
                        if (S8o.A01(s8o.A0E(view3, false), s8o.A0F(view3, false)).A05) {
                            return null;
                        }
                    }
                    return s8o.A0m(tn12.A00, viewGroup, tn1, tn12);
                }
            } else {
                int i14 = tdvA01.A00;
                objectAnimator = null;
                ViewGroup viewGroup3 = null;
                objectAnimator = null;
                objectAnimator = null;
                objectAnimator = null;
                objectAnimator = null;
                objectAnimator = null;
                objectAnimator = null;
                if ((s8o.A00 & 2) == 2 && tn1 != null) {
                    View view4 = tn1.A00;
                    View view5 = tn12 != null ? tn12.A00 : null;
                    View view6 = (View) view4.getTag(R.id._name_removed__res_0x7f0b1389);
                    if (view6 != null) {
                        z = true;
                    } else {
                        if (view5 != null) {
                            ViewParent parent = view5.getParent();
                            view = view5;
                            if (parent != null) {
                                if (i14 == 4 || view4 == view5) {
                                    int visibility = view5.getVisibility();
                                    AbstractC57338Slc abstractC57338Slc = T9E.A02;
                                    abstractC57338Slc.A05(view5, 0);
                                    Animator animatorA0n = s8o.A0n(view5, viewGroup, tn1, tn12);
                                    if (animatorA0n == null) {
                                        abstractC57338Slc.A05(view5, visibility);
                                        return animatorA0n;
                                    }
                                    S2O s2o2 = new S2O();
                                    s2o2.A03 = false;
                                    s2o2.A01 = view5;
                                    s2o2.A00 = i14;
                                    s2o2.A02 = (ViewGroup) view5.getParent();
                                    s2o2.A04 = true;
                                    S2O.A00(s2o2, true);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    animatorA0n.addListener(s2o2);
                                    animator = animatorA0n;
                                    s2o = s2o2;
                                    s8o.A0D().A0c(s2o);
                                    return animator;
                                }
                            }
                            z = false;
                            view6 = view;
                            int[] iArr = (int[]) tn1.A02.get("android:visibility:screenLocation");
                            int i15 = iArr[0];
                            int i16 = iArr[1];
                            int[] iArr2 = new int[2];
                            viewGroup.getLocationOnScreen(iArr2);
                            view6.offsetLeftAndRight((i15 - iArr2[0]) - view6.getLeft());
                            view6.offsetTopAndBottom((i16 - iArr2[1]) - view6.getTop());
                            viewGroup.getOverlay().add(view6);
                        }
                        if (view4.getParent() != null) {
                            if (view4.getParent() instanceof View) {
                                View view7 = (View) view4.getParent();
                                if (S8o.A01(s8o.A0F(view7, true), s8o.A0E(view7, true)).A05) {
                                    int id = view7.getId();
                                    if (view7.getParent() == null) {
                                        if (id != -1) {
                                            if (viewGroup.findViewById(id) != null) {
                                            }
                                        }
                                    }
                                } else {
                                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                                    matrixA0T.setTranslate(-view7.getScrollX(), -view7.getScrollY());
                                    AbstractC57338Slc abstractC57338Slc2 = T9E.A02;
                                    abstractC57338Slc2.A02(matrixA0T, view4);
                                    abstractC57338Slc2.A03(matrixA0T, viewGroup);
                                    RectF rectF = new RectF(0.0f, 0.0f, AbstractC36435HSq.A04(view4), AbstractC36435HSq.A05(view4));
                                    matrixA0T.mapRect(rectF);
                                    int iRound = Math.round(rectF.left);
                                    int iRound2 = Math.round(rectF.top);
                                    int iRound3 = Math.round(rectF.right);
                                    int iRound4 = Math.round(rectF.bottom);
                                    ImageView imageView = new ImageView(view4.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    boolean zIsAttachedToWindow = view4.isAttachedToWindow();
                                    boolean zA1N = AnonymousClass001.A1N(viewGroup.isAttachedToWindow() ? 1 : 0);
                                    Bitmap bitmapCreateBitmap = null;
                                    if (zIsAttachedToWindow) {
                                        iIndexOfChild = 0;
                                    } else {
                                        if (zA1N) {
                                            viewGroup3 = (ViewGroup) view4.getParent();
                                            iIndexOfChild = viewGroup3.indexOfChild(view4);
                                            viewGroup.getOverlay().add(view4);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                                        imageView.layout(iRound, iRound2, iRound3, iRound4);
                                        view = imageView;
                                        z = false;
                                        view6 = view;
                                        int[] iArr3 = (int[]) tn1.A02.get("android:visibility:screenLocation");
                                        int i152 = iArr3[0];
                                        int i162 = iArr3[1];
                                        int[] iArr22 = new int[2];
                                        viewGroup.getLocationOnScreen(iArr22);
                                        view6.offsetLeftAndRight((i152 - iArr22[0]) - view6.getLeft());
                                        view6.offsetTopAndBottom((i162 - iArr22[1]) - view6.getTop());
                                        viewGroup.getOverlay().add(view6);
                                    }
                                    int iRound5 = Math.round(rectF.width());
                                    int iRound6 = Math.round(rectF.height());
                                    if (iRound5 > 0 && iRound6 > 0) {
                                        float fMin = Math.min(1.0f, 1048576.0f / (iRound5 * iRound6));
                                        int iA0A = AbstractC36435HSq.A0A(iRound5, fMin);
                                        int iA0A2 = AbstractC36435HSq.A0A(iRound6, fMin);
                                        matrixA0T.postTranslate(-rectF.left, -rectF.top);
                                        matrixA0T.postScale(fMin, fMin);
                                        Picture picture = new Picture();
                                        Canvas canvasBeginRecording = picture.beginRecording(iA0A, iA0A2);
                                        canvasBeginRecording.concat(matrixA0T);
                                        view4.draw(canvasBeginRecording);
                                        picture.endRecording();
                                        bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup3.addView(view4, iIndexOfChild);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                                    imageView.layout(iRound, iRound2, iRound3, iRound4);
                                    view = imageView;
                                    z = false;
                                    view6 = view;
                                    int[] iArr32 = (int[]) tn1.A02.get("android:visibility:screenLocation");
                                    int i1522 = iArr32[0];
                                    int i1622 = iArr32[1];
                                    int[] iArr222 = new int[2];
                                    viewGroup.getLocationOnScreen(iArr222);
                                    view6.offsetLeftAndRight((i1522 - iArr222[0]) - view6.getLeft());
                                    view6.offsetTopAndBottom((i1622 - iArr222[1]) - view6.getTop());
                                    viewGroup.getOverlay().add(view6);
                                }
                            }
                        }
                        z = false;
                        view6 = view4;
                        int[] iArr322 = (int[]) tn1.A02.get("android:visibility:screenLocation");
                        int i15222 = iArr322[0];
                        int i16222 = iArr322[1];
                        int[] iArr2222 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2222);
                        view6.offsetLeftAndRight((i15222 - iArr2222[0]) - view6.getLeft());
                        view6.offsetTopAndBottom((i16222 - iArr2222[1]) - view6.getTop());
                        viewGroup.getOverlay().add(view6);
                    }
                    ?? A0n = s8o.A0n(view6, viewGroup, tn1, tn12);
                    objectAnimator = A0n;
                    if (!z) {
                        if (A0n == 0) {
                            viewGroup.getOverlay().remove(view6);
                            return A0n;
                        }
                        view4.setTag(R.id._name_removed__res_0x7f0b1389, view6);
                        ?? s2p = new S2P(view6, view4, viewGroup, s8o);
                        A0n.addListener(s2p);
                        A0n.addPauseListener(s2p);
                        animator = A0n;
                        s2o = s2p;
                        s8o.A0D().A0c(s2o);
                        return animator;
                    }
                }
            }
        }
        return objectAnimator;
    }

    public S8v A0B() {
        S8v s8v = new S8v(this);
        this.A08 = s8v;
        A0c(s8v);
        return this.A08;
    }

    /* renamed from: A0C */
    public AbstractC59561TsQ clone() {
        try {
            AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) super.clone();
            abstractC59561TsQ.A0F = AnonymousClass001.A0t();
            abstractC59561TsQ.A0D = new C58392TCt();
            abstractC59561TsQ.A0C = new C58392TCt();
            abstractC59561TsQ.A0I = null;
            abstractC59561TsQ.A0H = null;
            abstractC59561TsQ.A08 = null;
            abstractC59561TsQ.A09 = this;
            abstractC59561TsQ.A0O = null;
            return abstractC59561TsQ;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final AbstractC59561TsQ A0D() {
        C56460S8l c56460S8l = this.A0B;
        return c56460S8l != null ? c56460S8l.A0D() : this;
    }

    public TN1 A0E(View view, boolean z) {
        C56460S8l c56460S8l = this.A0B;
        if (c56460S8l != null) {
            return c56460S8l.A0E(view, z);
        }
        ArrayList arrayList = z ? this.A0I : this.A0H;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TN1 tn1 = (TN1) arrayList.get(i);
                if (tn1 == null) {
                    break;
                }
                if (tn1.A00 != view) {
                    i++;
                } else if (i >= 0) {
                    return (TN1) (z ? this.A0H : this.A0I).get(i);
                }
            }
        }
        return null;
    }

    public String A0G(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(AnonymousClass001.A0X(this));
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        long j = this.A01;
        if (j != -1) {
            sb.append("dur(");
            sb.append(j);
            sb.append(") ");
        }
        long j2 = this.A03;
        if (j2 != -1) {
            sb.append("dly(");
            sb.append(j2);
            sb.append(") ");
        }
        TimeInterpolator timeInterpolator = this.A05;
        if (timeInterpolator != null) {
            sb.append("interp(");
            sb.append(timeInterpolator);
            sb.append(") ");
        }
        ArrayList arrayList = this.A0J;
        if (arrayList.size() > 0 || this.A0K.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            ArrayList arrayList2 = this.A0K;
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void A0H() {
        ArrayList arrayList = this.A0G;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.A0R);
        this.A0R = A0W;
        while (true) {
            size--;
            if (size < 0) {
                this.A0R = animatorArr;
                A09(UBI.A00, this, this, false);
                return;
            } else {
                Animator animator = animatorArr[size];
                animatorArr[size] = null;
                animator.cancel();
            }
        }
    }

    public void A0I() {
        int i = this.A00 - 1;
        this.A00 = i;
        if (i != 0) {
            return;
        }
        A09(UBI.A01, this, this, false);
        int i2 = 0;
        while (true) {
            AnonymousClass033 anonymousClass033 = this.A0D.A03;
            if (i2 >= anonymousClass033.A01()) {
                break;
            }
            View view = (View) anonymousClass033.A05(i2);
            if (view != null) {
                view.setHasTransientState(false);
            }
            i2++;
        }
        int i3 = 0;
        while (true) {
            AnonymousClass033 anonymousClass0332 = this.A0C.A03;
            if (i3 >= anonymousClass0332.A01()) {
                this.A0M = true;
                return;
            }
            View view2 = (View) anonymousClass0332.A05(i3);
            if (view2 != null) {
                view2.setHasTransientState(false);
            }
            i3++;
        }
    }

    public void A0J() {
        ArrayList arrayListA0t = this.A0P;
        Integer numValueOf = Integer.valueOf(R.id._name_removed__res_0x7f0b1833);
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
        }
        AbstractC22359AkK.A1T(numValueOf, arrayListA0t);
        this.A0P = arrayListA0t;
    }

    public void A0L() {
        ArrayList arrayList;
        if (!(this instanceof C56460S8l)) {
            A0N();
            C06A c06aA04 = A04();
            Iterator it = this.A0F.iterator();
            while (it.hasNext()) {
                Animator animator = (Animator) it.next();
                if (c06aA04.containsKey(animator)) {
                    A0N();
                    if (animator != null) {
                        animator.addListener(new S2K(c06aA04, this, 0));
                        long j = this.A01;
                        if (j >= 0) {
                            animator.setDuration(j);
                        }
                        long j2 = this.A03;
                        if (j2 >= 0) {
                            animator.setStartDelay(j2 + animator.getStartDelay());
                        }
                        TimeInterpolator timeInterpolator = this.A05;
                        if (timeInterpolator != null) {
                            animator.setInterpolator(timeInterpolator);
                        }
                        animator.addListener(new C36896Hf6(this, 1));
                        C0ID.A00(animator);
                    }
                }
            }
            this.A0F.clear();
            A0I();
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        if (c56460S8l.A02.isEmpty()) {
            c56460S8l.A0N();
            c56460S8l.A0I();
            return;
        }
        C56461S8p c56461S8p = new C56461S8p();
        c56461S8p.A00 = c56460S8l;
        Iterator it2 = c56460S8l.A02.iterator();
        while (it2.hasNext()) {
            ((AbstractC59561TsQ) it2.next()).A0c(c56461S8p);
        }
        c56460S8l.A01 = c56460S8l.A02.size();
        if (c56460S8l.A03) {
            Iterator it3 = c56460S8l.A02.iterator();
            while (it3.hasNext()) {
                ((AbstractC59561TsQ) it3.next()).A0L();
            }
            return;
        }
        int i = 1;
        while (true) {
            arrayList = c56460S8l.A02;
            if (i >= arrayList.size()) {
                break;
            }
            ((AbstractC59561TsQ) arrayList.get(i - 1)).A0c(new S8t(arrayList.get(i), c56460S8l, 1));
            i++;
        }
        AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) arrayList.get(0);
        if (abstractC59561TsQ != null) {
            abstractC59561TsQ.A0L();
        }
    }

    public void A0M() {
        if (!(this instanceof C56460S8l)) {
            this.A0L = true;
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        c56460S8l.A0L = true;
        int size = c56460S8l.A02.size();
        for (int i = 0; i < size; i++) {
            A05(c56460S8l, i).A0M();
        }
    }

    public void A0N() {
        if (this.A00 == 0) {
            A09(UBI.A04, this, this, false);
            this.A0M = false;
        }
        this.A00++;
    }

    public void A0O(int i) {
        AnonymousClass001.A1J(this.A0J, i);
    }

    public void A0P(long j) {
        if (this instanceof C56460S8l) {
            ((C56460S8l) this).A0n(j);
        } else {
            this.A01 = j;
        }
    }

    public void A0Q(long j, long j2) {
        if (!(this instanceof C56460S8l)) {
            long j3 = this.A04;
            boolean zA1S = AbstractC93754aD.A1S((j > j2 ? 1 : (j == j2 ? 0 : -1)));
            if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
                this.A0M = false;
                A09(UBI.A04, this, this, zA1S);
            }
            ArrayList arrayList = this.A0G;
            int size = arrayList.size();
            Animator[] animatorArr = (Animator[]) arrayList.toArray(this.A0R);
            this.A0R = A0W;
            for (int i = 0; i < size; i++) {
                Animator animator = animatorArr[i];
                animatorArr[i] = null;
                ((AnimatorSet) animator).setCurrentPlayTime(Math.min(Math.max(0L, j), animator.getTotalDuration()));
            }
            this.A0R = animatorArr;
            if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
                return;
            }
            if (j > j3) {
                this.A0M = true;
            }
            A09(UBI.A01, this, this, zA1S);
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        long j4 = ((AbstractC59561TsQ) c56460S8l).A04;
        if (c56460S8l.A0B != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j4 && j2 > j4) {
                return;
            }
        }
        int i2 = 0;
        boolean zA1S2 = AbstractC93754aD.A1S((j > j2 ? 1 : (j == j2 ? 0 : -1)));
        if ((j >= 0 && j2 < 0) || (j <= j4 && j2 > j4)) {
            c56460S8l.A0M = false;
            A09(UBI.A04, c56460S8l, c56460S8l, zA1S2);
        }
        if (!c56460S8l.A03) {
            int size2 = 1;
            while (true) {
                ArrayList arrayList2 = c56460S8l.A02;
                if (size2 >= arrayList2.size()) {
                    size2 = arrayList2.size();
                    break;
                } else if (((AbstractC59561TsQ) arrayList2.get(size2)).A02 > j2) {
                    break;
                } else {
                    size2++;
                }
            }
            int i3 = size2 - 1;
            if (j < j2) {
                while (i3 >= 0) {
                    AbstractC59561TsQ abstractC59561TsQA05 = A05(c56460S8l, i3);
                    long j5 = abstractC59561TsQA05.A02;
                    long j6 = j - j5;
                    abstractC59561TsQA05.A0Q(j6, j2 - j5);
                    if (j6 >= 0) {
                        break;
                    } else {
                        i3--;
                    }
                }
            } else {
                while (true) {
                    ArrayList arrayList3 = c56460S8l.A02;
                    if (i3 >= arrayList3.size()) {
                        break;
                    }
                    AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) arrayList3.get(i3);
                    long j7 = abstractC59561TsQ.A02;
                    long j8 = j - j7;
                    if (j8 < 0) {
                        break;
                    }
                    abstractC59561TsQ.A0Q(j8, j2 - j7);
                    i3++;
                }
            }
        } else {
            while (true) {
                ArrayList arrayList4 = c56460S8l.A02;
                if (i2 >= arrayList4.size()) {
                    break;
                }
                ((AbstractC59561TsQ) arrayList4.get(i2)).A0Q(j, j2);
                i2++;
            }
        }
        if (c56460S8l.A0B != null) {
            if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
                return;
            }
            if (j > j4) {
                c56460S8l.A0M = true;
            }
            A09(UBI.A01, c56460S8l, c56460S8l, zA1S2);
        }
    }

    public void A0R(TimeInterpolator timeInterpolator) {
        if (!(this instanceof C56460S8l)) {
            this.A05 = timeInterpolator;
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        c56460S8l.A00 |= 1;
        ArrayList arrayList = c56460S8l.A02;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                A05(c56460S8l, i).A0R(timeInterpolator);
            }
        }
        c56460S8l.A05 = timeInterpolator;
    }

    public void A0S(View view) {
        this.A0K.add(view);
    }

    public void A0T(View view) {
        if (this.A0M) {
            return;
        }
        ArrayList arrayList = this.A0G;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.A0R);
        this.A0R = A0W;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.A0R = animatorArr;
        A09(UBI.A02, this, this, false);
        this.A0Q = true;
    }

    public void A0U(View view) {
        this.A0K.remove(view);
    }

    public void A0V(View view) {
        if (this.A0Q) {
            if (!this.A0M) {
                ArrayList arrayList = this.A0G;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.A0R);
                this.A0R = A0W;
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    Animator animator = animatorArr[size];
                    animatorArr[size] = null;
                    animator.resume();
                }
                this.A0R = animatorArr;
                A09(UBI.A03, this, this, false);
            }
            this.A0Q = false;
        }
    }

    public void A0W(ViewGroup viewGroup) {
        C06A c06aA04 = A04();
        int size = c06aA04.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        C06A c06a = new C06A(c06aA04);
        c06aA04.clear();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C57177Shz c57177Shz = (C57177Shz) c06a.A06(size);
            if (c57177Shz.A01 != null && windowId.equals(c57177Shz.A02)) {
                ((Animator) c06a.A04(size)).end();
            }
        }
    }

    public void A0X(ViewGroup viewGroup) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C57177Shz c57177Shz;
        TN1 tn1;
        this.A0I = AnonymousClass001.A0t();
        this.A0H = AnonymousClass001.A0t();
        C58392TCt c58392TCt = this.A0D;
        C58392TCt c58392TCt2 = this.A0C;
        C06A c06a = new C06A(c58392TCt.A02);
        C06A c06a2 = new C06A(c58392TCt2.A02);
        int i = 0;
        while (true) {
            int[] iArr = this.A0N;
            if (i >= iArr.length) {
                break;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                int size = c06a.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        View view = (View) c06a.A04(size);
                        if (view != null && A0k(view) && (tn1 = (TN1) c06a2.remove(view)) != null && A0k(tn1.A00)) {
                            this.A0I.add(c06a.A05(size));
                            this.A0H.add(tn1);
                        }
                    }
                }
            } else if (i2 == 2) {
                C06A c06a3 = c58392TCt.A01;
                C06A c06a4 = c58392TCt2.A01;
                int size2 = c06a3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    View view2 = (View) c06a3.A06(i3);
                    if (view2 != null && A0k(view2)) {
                        A08(c06a, c06a2, this, c06a4.get(c06a3.A04(i3)), view2);
                    }
                }
            } else if (i2 == 3) {
                SparseArray sparseArray = c58392TCt.A00;
                SparseArray sparseArray2 = c58392TCt2.A00;
                int size3 = sparseArray.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    View view3 = (View) sparseArray.valueAt(i4);
                    if (view3 != null && A0k(view3)) {
                        A08(c06a, c06a2, this, sparseArray2.get(sparseArray.keyAt(i4)), view3);
                    }
                }
            } else if (i2 == 4) {
                AnonymousClass033 anonymousClass033 = c58392TCt.A03;
                AnonymousClass033 anonymousClass0332 = c58392TCt2.A03;
                int iA01 = anonymousClass033.A01();
                for (int i5 = 0; i5 < iA01; i5++) {
                    View view4 = (View) anonymousClass033.A05(i5);
                    if (view4 != null && A0k(view4)) {
                        A08(c06a, c06a2, this, anonymousClass0332.A06(anonymousClass033.A03(i5)), view4);
                    }
                }
            }
            i++;
        }
        for (int i6 = 0; i6 < c06a.size(); i6++) {
            TN1 tn12 = (TN1) c06a.A06(i6);
            if (A0k(tn12.A00)) {
                this.A0I.add(tn12);
                this.A0H.add(null);
            }
        }
        for (int i7 = 0; i7 < c06a2.size(); i7++) {
            TN1 tn13 = (TN1) c06a2.A06(i7);
            if (A0k(tn13.A00)) {
                this.A0H.add(tn13);
                this.A0I.add(null);
            }
        }
        C06A c06aA04 = A04();
        int size4 = c06aA04.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i8 = size4 - 1; i8 >= 0; i8--) {
            Animator animator = (Animator) c06aA04.A04(i8);
            if (animator != null && (c57177Shz = (C57177Shz) c06aA04.get(animator)) != null && c57177Shz.A01 != null && windowId.equals(c57177Shz.A02)) {
                TN1 tn14 = c57177Shz.A04;
                View view5 = c57177Shz.A01;
                TN1 tn1A0F = A0F(view5, true);
                TN1 tn1A0E = A0E(view5, true);
                if ((tn1A0F != null || tn1A0E != null || (tn1A0E = (TN1) this.A0C.A02.get(view5)) != null) && c57177Shz.A03.A0l(tn14, tn1A0E)) {
                    AbstractC59561TsQ abstractC59561TsQ = c57177Shz.A03;
                    if (abstractC59561TsQ.A0D().A08 != null) {
                        animator.cancel();
                        ArrayList arrayList = abstractC59561TsQ.A0G;
                        arrayList.remove(animator);
                        c06aA04.remove(animator);
                        if (arrayList.size() == 0) {
                            A09(UBI.A00, abstractC59561TsQ, abstractC59561TsQ, false);
                            if (!abstractC59561TsQ.A0M) {
                                abstractC59561TsQ.A0M = true;
                                A09(UBI.A01, abstractC59561TsQ, abstractC59561TsQ, false);
                            }
                        }
                    } else if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        c06aA04.remove(animator);
                    }
                }
            }
        }
        A0Y(viewGroup, this.A0D, this.A0C, this.A0I, this.A0H);
        if (this.A08 == null) {
            A0L();
        } else if (Build.VERSION.SDK_INT >= 34) {
            A0K();
            this.A08.A03();
            this.A08.A04();
        }
    }

    public void A0Z(ViewGroup viewGroup, boolean z) {
        C58392TCt c58392TCt;
        if (z) {
            C58392TCt c58392TCt2 = this.A0D;
            c58392TCt2.A02.clear();
            c58392TCt2.A00.clear();
            c58392TCt = this.A0D;
        } else {
            C58392TCt c58392TCt3 = this.A0C;
            c58392TCt3.A02.clear();
            c58392TCt3.A00.clear();
            c58392TCt = this.A0C;
        }
        c58392TCt.A03.A08();
        ArrayList arrayList = this.A0J;
        if (arrayList.size() <= 0 && this.A0K.size() <= 0) {
            A07(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(AnonymousClass001.A01(arrayList.get(i)));
            if (viewFindViewById != null) {
                TN1 tn1 = new TN1(viewFindViewById);
                if (z) {
                    A0h(tn1);
                } else {
                    A0f(tn1);
                }
                tn1.A01.add(this);
                A0g(tn1);
                A06(viewFindViewById, tn1, z ? this.A0D : this.A0C);
            }
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.A0K;
            if (i2 >= arrayList2.size()) {
                return;
            }
            View view = (View) arrayList2.get(i2);
            TN1 tn12 = new TN1(view);
            if (z) {
                A0h(tn12);
            } else {
                A0f(tn12);
            }
            tn12.A01.add(this);
            A0g(tn12);
            A06(view, tn12, z ? this.A0D : this.A0C);
            i2++;
        }
    }

    public void A0a(THt tHt) {
        if (tHt == null) {
            tHt = A0U;
        }
        this.A06 = tHt;
    }

    public void A0b(SZ8 sz8) {
        if (!(this instanceof C56460S8l)) {
            this.A07 = sz8;
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        c56460S8l.A07 = sz8;
        c56460S8l.A00 |= 8;
        int size = c56460S8l.A02.size();
        for (int i = 0; i < size; i++) {
            A05(c56460S8l, i).A0b(sz8);
        }
    }

    public void A0c(UAk uAk) {
        ArrayList arrayListA0t = this.A0O;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A0O = arrayListA0t;
        }
        arrayListA0t.add(uAk);
    }

    public void A0d(UAk uAk) {
        AbstractC59561TsQ abstractC59561TsQ;
        ArrayList arrayList = this.A0O;
        if (arrayList != null) {
            if (!arrayList.remove(uAk) && (abstractC59561TsQ = this.A09) != null) {
                abstractC59561TsQ.A0d(uAk);
            }
            if (this.A0O.size() == 0) {
                this.A0O = null;
            }
        }
    }

    public void A0e(SZ9 sz9) {
        if (!(this instanceof C56460S8l)) {
            this.A0A = sz9;
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        c56460S8l.A0A = sz9;
        c56460S8l.A00 |= 2;
        int size = c56460S8l.A02.size();
        for (int i = 0; i < size; i++) {
            A05(c56460S8l, i).A0e(sz9);
        }
    }

    public void A0f(TN1 tn1) {
        if (this instanceof S8m) {
            S8m.A00(tn1);
            return;
        }
        if (!(this instanceof C56460S8l)) {
            if (this instanceof S8o) {
                S8o.A02(tn1);
                return;
            } else {
                S8n.A00(tn1);
                return;
            }
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        View view = tn1.A00;
        if (c56460S8l.A0k(view)) {
            Iterator it = c56460S8l.A02.iterator();
            while (it.hasNext()) {
                AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) it.next();
                if (abstractC59561TsQ.A0k(view)) {
                    abstractC59561TsQ.A0f(tn1);
                    tn1.A01.add(abstractC59561TsQ);
                }
            }
        }
    }

    public void A0g(TN1 tn1) {
        if (this.A0A != null) {
            Map map = tn1.A02;
            if (map.isEmpty()) {
                return;
            }
            String[] strArr = S8w.A01;
            int i = 0;
            while (map.containsKey(strArr[i])) {
                i++;
                if (i >= 2) {
                    return;
                }
            }
            View view = tn1.A00;
            Object objValueOf = map.get("android:visibility:visibility");
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(view.getVisibility());
            }
            map.put("android:visibilityPropagation:visibility", objValueOf);
            int[] iArr = {iRound, 0};
            view.getLocationOnScreen(iArr);
            int iRound = iArr[0] + Math.round(view.getTranslationX());
            iArr[0] = iRound + (view.getWidth() / 2);
            int iRound2 = iArr[1] + Math.round(view.getTranslationY());
            iArr[1] = iRound2;
            iArr[1] = iRound2 + (view.getHeight() / 2);
            map.put("android:visibilityPropagation:center", iArr);
        }
    }

    public void A0h(TN1 tn1) {
        if (this instanceof S8m) {
            S8m.A00(tn1);
            return;
        }
        if (this instanceof S92) {
            S8o.A02(tn1);
            View view = tn1.A00;
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b1783);
            if (tag == null) {
                tag = Float.valueOf(view.getVisibility() == 0 ? T9E.A02.A00(view) : 0.0f);
            }
            tn1.A02.put("android:fade:transitionAlpha", tag);
            return;
        }
        if (!(this instanceof C56460S8l)) {
            S8n.A00(tn1);
            return;
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        View view2 = tn1.A00;
        if (c56460S8l.A0k(view2)) {
            Iterator it = c56460S8l.A02.iterator();
            while (it.hasNext()) {
                AbstractC59561TsQ abstractC59561TsQ = (AbstractC59561TsQ) it.next();
                if (abstractC59561TsQ.A0k(view2)) {
                    abstractC59561TsQ.A0h(tn1);
                    tn1.A01.add(abstractC59561TsQ);
                }
            }
        }
    }

    public boolean A0i() {
        if (!(this instanceof C56460S8l)) {
            return !this.A0G.isEmpty();
        }
        C56460S8l c56460S8l = (C56460S8l) this;
        int i = 0;
        while (true) {
            ArrayList arrayList = c56460S8l.A02;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((AbstractC59561TsQ) arrayList.get(i)).A0i()) {
                return true;
            }
            i++;
        }
    }

    public boolean A0j() {
        if (this instanceof C56460S8l) {
            ArrayList arrayList = ((C56460S8l) this).A02;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (!((AbstractC59561TsQ) arrayList.get(i)).A0j()) {
                    return false;
                }
            }
        } else if (!(this instanceof S92) && !(this instanceof S8m)) {
            return false;
        }
        return true;
    }

    public boolean A0k(View view) {
        int id = view.getId();
        ArrayList arrayList = this.A0P;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.A0J;
            if ((arrayList2.size() == 0 && this.A0K.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || this.A0K.contains(view)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return A0G("");
    }
}

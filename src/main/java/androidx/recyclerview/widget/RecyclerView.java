package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.common.dextricks.Constants;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36968HgI;
import p000X.AbstractC872343z;
import p000X.AbstractC882949k;
import p000X.AbstractC89334Eq;
import p000X.AbstractC94824cH;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass033;
import p000X.C06D;
import p000X.C07510Be;
import p000X.C07520Bf;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C0JV;
import p000X.C0KK;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C0T6;
import p000X.C10280Oz;
import p000X.C110505Gb;
import p000X.C18M;
import p000X.C18O;
import p000X.C1w5;
import p000X.C1w9;
import p000X.C24750yX;
import p000X.C2Cr;
import p000X.C43561vn;
import p000X.C43581vp;
import p000X.C43591vq;
import p000X.C43601vr;
import p000X.C43621vt;
import p000X.C43641vv;
import p000X.C43651vw;
import p000X.C43661vx;
import p000X.C43681vz;
import p000X.C43691w0;
import p000X.C43701w1;
import p000X.C43711w2;
import p000X.C43731w4;
import p000X.C43751w7;
import p000X.C44C;
import p000X.C45241yk;
import p000X.C46R;
import p000X.C48875NcW;
import p000X.C4CK;
import p000X.C4FK;
import p000X.C4JF;
import p000X.C4K7;
import p000X.C4O7;
import p000X.C4OQ;
import p000X.C4Z5;
import p000X.C51622Qh;
import p000X.C51812Rh;
import p000X.C51862Ro;
import p000X.C5GW;
import p000X.C63812up;
import p000X.InterfaceC09770Mn;
import p000X.InterfaceC88834Ce;
import p000X.InterfaceC89834Gx;
import p000X.InterfaceC89844Gy;
import p000X.InterfaceC90654Kx;
import p000X.InterfaceC93154Yb;
import p000X.J0D;
import p000X.OR9;
import p000X.RunnableC43631vu;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class RecyclerView extends ViewGroup implements C0JV, InterfaceC09770Mn {
    public static final Interpolator A1G;
    public static final C43561vn A1H;
    public static final Class[] A1I;
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public VelocityTracker A07;
    public EdgeEffect A08;
    public EdgeEffect A09;
    public EdgeEffect A0A;
    public EdgeEffect A0B;
    public C07520Bf A0C;
    public C43711w2 A0D;
    public C1w5 A0E;
    public C43641vv A0F;
    public C2Cr A0G;
    public C4K7 A0H;
    public C4JF A0I;
    public C4FK A0J;
    public AbstractC882949k A0K;
    public J0D A0L;
    public InterfaceC88834Ce A0M;
    public AbstractC89334Eq A0N;
    public SavedState A0O;
    public C43751w7 A0P;
    public Runnable A0Q;
    public List A0R;
    public List A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public int A0h;
    public int A0i;
    public int A0j;
    public int A0k;
    public int A0l;
    public int A0m;
    public int A0n;
    public int A0o;
    public C07510Be A0p;
    public InterfaceC89844Gy A0q;
    public InterfaceC93154Yb A0r;
    public boolean A0s;
    public boolean A0t;
    public final float A0u;
    public final int A0v;
    public final Rect A0w;
    public final Rect A0x;
    public final RectF A0y;
    public final AccessibilityManager A0z;
    public final C43591vq A10;
    public final C43581vp A11;
    public final InterfaceC89834Gx A12;
    public final C43601vr A13;
    public final Runnable A14;
    public final ArrayList A15;
    public final ArrayList A16;
    public final List A17;
    public final List A18;
    public final int[] A19;
    public final int[] A1A;
    public final int A1B;
    public final C0KK A1C;
    public final int[] A1D;
    public final int[] A1E;
    public final C43651vw mState;
    public final RunnableC43631vu mViewFlinger;
    public static final int[] A1J = {R.attr.nestedScrollingEnabled};
    public static final float A1F = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* loaded from: classes2.dex */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C63812up(1);
        public Parcelable A00;

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.A00, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        A1I = new Class[]{Context.class, AttributeSet.class, cls, cls};
        A1G = new Interpolator() { // from class: X.1vm
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        A1H = new C43561vn();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private int A02(int i, float f) {
        float fA01;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect3 = this.A09;
        float f2 = 0.0f;
        if (edgeEffect3 == null || AbstractC94824cH.A00(edgeEffect3) == 0.0f) {
            EdgeEffect edgeEffect4 = this.A0A;
            if (edgeEffect4 != null && AbstractC94824cH.A00(edgeEffect4) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    edgeEffect2 = this.A0A;
                    edgeEffect2.onRelease();
                    invalidate();
                } else {
                    fA01 = AbstractC94824cH.A01(this.A0A, width, height);
                    if (AbstractC94824cH.A00(this.A0A) == 0.0f) {
                        edgeEffect = this.A0A;
                        edgeEffect.onRelease();
                    }
                    f2 = fA01;
                    invalidate();
                }
            }
        } else if (canScrollHorizontally(-1)) {
            edgeEffect2 = this.A09;
            edgeEffect2.onRelease();
            invalidate();
        } else {
            fA01 = -AbstractC94824cH.A01(this.A09, -width, 1.0f - height);
            if (AbstractC94824cH.A00(this.A09) == 0.0f) {
                edgeEffect = this.A09;
                edgeEffect.onRelease();
            }
            f2 = fA01;
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    private int A03(int i, float f) {
        float fA01;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect3 = this.A0B;
        float f2 = 0.0f;
        if (edgeEffect3 == null || AbstractC94824cH.A00(edgeEffect3) == 0.0f) {
            EdgeEffect edgeEffect4 = this.A08;
            if (edgeEffect4 != null && AbstractC94824cH.A00(edgeEffect4) != 0.0f) {
                if (canScrollVertically(1)) {
                    edgeEffect2 = this.A08;
                    edgeEffect2.onRelease();
                    invalidate();
                } else {
                    fA01 = AbstractC94824cH.A01(this.A08, height, 1.0f - width);
                    if (AbstractC94824cH.A00(this.A08) == 0.0f) {
                        edgeEffect = this.A08;
                        edgeEffect.onRelease();
                    }
                    f2 = fA01;
                    invalidate();
                }
            }
        } else if (canScrollVertically(-1)) {
            edgeEffect2 = this.A0B;
            edgeEffect2.onRelease();
            invalidate();
        } else {
            fA01 = -AbstractC94824cH.A01(this.A0B, -height, width);
            if (AbstractC94824cH.A00(this.A0B) == 0.0f) {
                edgeEffect = this.A0B;
                edgeEffect.onRelease();
            }
            f2 = fA01;
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public static int A04(View view) {
        C44C c44cA08 = A08(view);
        if (c44cA08 != null) {
            return c44cA08.A02();
        }
        return -1;
    }

    public static int A05(View view) {
        C44C c44cA08 = A08(view);
        if (c44cA08 == null) {
            return -1;
        }
        int i = c44cA08.A05;
        return i == -1 ? c44cA08.A04 : i;
    }

    public static int A06(EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i, int i2) {
        int iRound;
        if (i > 0) {
            if (edgeEffect == null || AbstractC94824cH.A00(edgeEffect) == 0.0f) {
                return i;
            }
            iRound = Math.round(((-i2) / 4.0f) * AbstractC94824cH.A01(edgeEffect, ((-i) * 4.0f) / i2, 0.5f));
            if (iRound != i) {
                edgeEffect.finish();
            }
        } else {
            if (i >= 0 || edgeEffect2 == null || AbstractC94824cH.A00(edgeEffect2) == 0.0f) {
                return i;
            }
            float f = i2;
            iRound = Math.round((f / 4.0f) * AbstractC94824cH.A01(edgeEffect2, (i * 4.0f) / f, 0.5f));
            if (iRound != i) {
                edgeEffect2.finish();
            }
        }
        return i - iRound;
    }

    public static C07510Be A07(RecyclerView recyclerView) {
        C07510Be c07510Be = recyclerView.A0p;
        if (c07510Be != null) {
            return c07510Be;
        }
        C07510Be c07510Be2 = new C07510Be(recyclerView);
        recyclerView.A0p = c07510Be2;
        return c07510Be2;
    }

    public static C44C A08(View view) {
        if (view == null) {
            return null;
        }
        return ((C46R) view.getLayoutParams()).A00;
    }

    public static RecyclerView A09(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewA09 = A09(viewGroup.getChildAt(i));
            if (recyclerViewA09 != null) {
                return recyclerViewA09;
            }
        }
        return null;
    }

    @NeverInline
    private void A0A() {
        VelocityTracker velocityTracker = this.A07;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        A07(this).A03(0);
        A0G();
        A0y(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:752:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:891:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:913:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x0246 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0B() {
        C43651vw c43651vw;
        AbstractC882949k abstractC882949k;
        ArrayList arrayList;
        int[] iArr;
        int i;
        C44C c44cA0l;
        View view;
        int i2;
        View viewFindViewById;
        C44C c44cA08;
        RecyclerView recyclerView;
        boolean zA0C;
        C110505Gb c110505Gb;
        C110505Gb c110505Gb2;
        if (this.A0H == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.A0K == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.mState.A09 = false;
        boolean z = this.A0t && !(this.A0l == getWidth() && this.A0k == getHeight());
        this.A0l = 0;
        this.A0k = 0;
        this.A0t = false;
        if (this.mState.A04 != 1) {
            C43711w2 c43711w2 = this.A0D;
            if ((c43711w2.A05.isEmpty() || c43711w2.A04.isEmpty()) && !z && this.A0K.A03 == getWidth() && this.A0K.A00 == getHeight()) {
                this.A0K.A0k(View.MeasureSpec.makeMeasureSpec(getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            }
            c43651vw = this.mState;
            if ((c43651vw.A04 & 4) == 0) {
                c43651vw.A01(4);
            }
            A0W(this);
            this.A04++;
            c43651vw.A04 = 1;
            if (c43651vw.A0B) {
                C1w5 c1w5 = this.A0E;
                for (int iA03 = c1w5.A03() - 1; iA03 >= 0; iA03--) {
                    C44C c44cA082 = A08(c1w5.A06(iA03));
                    if (!c44cA082.A09()) {
                        long j = this.A0H.A00 ? c44cA082.A07 : c44cA082.A04;
                        C110505Gb c110505Gb3 = new C110505Gb();
                        c110505Gb3.A00(c44cA082);
                        C43601vr c43601vr = this.A13;
                        C44C c44c = (C44C) c43601vr.A00.A06(j);
                        if (c44c == null || c44c.A09()) {
                            c43601vr.A01(c110505Gb3, c44cA082);
                        } else {
                            C0SJ c0sj = c43601vr.A01;
                            C51862Ro c51862Ro = (C51862Ro) c0sj.get(c44c);
                            if (c51862Ro != null) {
                                boolean z2 = (c51862Ro.A00 & 1) != 0;
                                C51862Ro c51862Ro2 = (C51862Ro) c0sj.get(c44cA082);
                                if (c51862Ro2 != null) {
                                    boolean z3 = (c51862Ro2.A00 & 1) != 0;
                                    if (!z2 || c44c != c44cA082) {
                                        C110505Gb c110505GbA00 = C43601vr.A00(c44c, c43601vr, 4);
                                        c43601vr.A01(c110505Gb3, c44cA082);
                                        C110505Gb c110505GbA002 = C43601vr.A00(c44cA082, c43601vr, 8);
                                        if (c110505GbA00 == null) {
                                            int iA032 = c1w5.A03();
                                            for (int i3 = 0; i3 < iA032; i3++) {
                                                C44C c44cA083 = A08(c1w5.A06(i3));
                                                if (c44cA083 != c44cA082) {
                                                    boolean z4 = this.A0H.A00;
                                                    if ((z4 ? c44cA083.A07 : c44cA083.A04) == j) {
                                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                                        if (z4) {
                                                            sbA0k.append("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                                            sbA0k.append(c44cA083);
                                                            sbA0k.append(" \n View Holder 2:");
                                                            sbA0k.append(c44cA082);
                                                            throw AnonymousClass001.A0Q(A0o(), sbA0k);
                                                        }
                                                        sbA0k.append("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                                        sbA0k.append(c44cA083);
                                                        sbA0k.append(" \n View Holder 2:");
                                                        sbA0k.append(c44cA082);
                                                        throw AnonymousClass001.A0Q(A0o(), sbA0k);
                                                    }
                                                }
                                            }
                                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                            sbA0k2.append("Problem while matching changed view holders with the newones. The pre-layout information for the change holder ");
                                            sbA0k2.append(c44c);
                                            sbA0k2.append(" cannot be found but it is necessary for ");
                                            sbA0k2.append(c44cA082);
                                            Log.e("RecyclerView", AnonymousClass001.A0e(A0o(), sbA0k2));
                                        } else {
                                            c44c.A07(false);
                                            if (z2) {
                                                A0R(c44c, this);
                                            }
                                            if (c44c != c44cA082) {
                                                if (z3) {
                                                    A0R(c44cA082, this);
                                                }
                                                c44c.A0A = c44cA082;
                                                A0R(c44c, this);
                                                this.A10.A0C(c44c);
                                                c44cA082.A07(false);
                                                c44cA082.A0B = c44c;
                                            }
                                            if (this.A0J.A0F(c110505GbA00, c110505GbA002, c44c, c44cA082) && !this.A0f && this.A0Z) {
                                                postOnAnimation(this.A0Q);
                                                this.A0f = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C43601vr c43601vr2 = this.A13;
                InterfaceC89834Gx interfaceC89834Gx = this.A12;
                C0SJ c0sj2 = c43601vr2.A01;
                int size = c0sj2.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    C44C c44c2 = (C44C) c0sj2.A04(size);
                    C51862Ro c51862Ro3 = (C51862Ro) c0sj2.A05(size);
                    if ((c51862Ro3.A00 & 3) == 3) {
                        RecyclerView recyclerView2 = ((C43681vz) interfaceC89834Gx).A00;
                        recyclerView2.A0K.A0u(c44c2.A0I, recyclerView2.A10);
                    } else {
                        if ((c51862Ro3.A00 & 1) != 0) {
                            if (c51862Ro3.A02 != null) {
                                c110505Gb = c51862Ro3.A02;
                                c110505Gb2 = c51862Ro3.A01;
                            }
                            RecyclerView recyclerView22 = ((C43681vz) interfaceC89834Gx).A00;
                            recyclerView22.A0K.A0u(c44c2.A0I, recyclerView22.A10);
                        } else if ((c51862Ro3.A00 & 14) == 14) {
                            C110505Gb c110505Gb4 = c51862Ro3.A02;
                            C110505Gb c110505Gb5 = c51862Ro3.A01;
                            recyclerView = ((C43681vz) interfaceC89834Gx).A00;
                            c44c2.A07(false);
                            zA0C = recyclerView.A0J.A0C(c110505Gb4, c110505Gb5, c44c2);
                            if (!zA0C && !recyclerView.A0f && recyclerView.A0Z) {
                                recyclerView.postOnAnimation(recyclerView.A0Q);
                                recyclerView.A0f = true;
                            }
                        } else if ((c51862Ro3.A00 & 12) == 12) {
                            C110505Gb c110505Gb6 = c51862Ro3.A02;
                            C110505Gb c110505Gb7 = c51862Ro3.A01;
                            c44c2.A07(false);
                            recyclerView = ((C43681vz) interfaceC89834Gx).A00;
                            boolean z5 = recyclerView.A0V;
                            C4FK c4fk = recyclerView.A0J;
                            zA0C = z5 ? c4fk.A0F(c110505Gb6, c110505Gb7, c44c2, c44c2) : c4fk.A0E(c110505Gb6, c110505Gb7, c44c2);
                            if (!zA0C) {
                            }
                        } else if ((c51862Ro3.A00 & 4) != 0) {
                            c110505Gb = c51862Ro3.A02;
                            c110505Gb2 = null;
                        } else {
                            if ((c51862Ro3.A00 & 8) == 0) {
                            }
                            C110505Gb c110505Gb42 = c51862Ro3.A02;
                            C110505Gb c110505Gb52 = c51862Ro3.A01;
                            recyclerView = ((C43681vz) interfaceC89834Gx).A00;
                            c44c2.A07(false);
                            zA0C = recyclerView.A0J.A0C(c110505Gb42, c110505Gb52, c44c2);
                            if (!zA0C) {
                            }
                        }
                        recyclerView = ((C43681vz) interfaceC89834Gx).A00;
                        recyclerView.A10.A0C(c44c2);
                        A0R(c44c2, recyclerView);
                        c44c2.A07(false);
                        zA0C = recyclerView.A0J.A0D(c110505Gb, c110505Gb2, c44c2);
                        if (!zA0C) {
                        }
                    }
                    c51862Ro3.A00 = 0;
                    c51862Ro3.A02 = null;
                    c51862Ro3.A01 = null;
                    C51862Ro.A03.Cmm(c51862Ro3);
                }
            }
            AbstractC882949k abstractC882949k2 = this.A0K;
            C43591vq c43591vq = this.A10;
            abstractC882949k2.A0y(c43591vq);
            C43651vw c43651vw2 = this.mState;
            c43651vw2.A05 = c43651vw2.A03;
            this.A0V = false;
            this.A0W = false;
            c43651vw2.A0B = false;
            c43651vw2.A0A = false;
            abstractC882949k = this.A0K;
            abstractC882949k.A0F = false;
            arrayList = c43591vq.A03;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (abstractC882949k.A0E) {
                abstractC882949k.A02 = 0;
                abstractC882949k.A0E = false;
                c43591vq.A08();
            }
            this.A0K.A1e(this.mState);
            A1N(true);
            A0Z(this, false);
            C43601vr c43601vr3 = this.A13;
            c43601vr3.A01.clear();
            c43601vr3.A00.A08();
            iArr = this.A19;
            i = iArr[0];
            int i4 = iArr[1];
            A0a(iArr);
            if (iArr[0] == i || iArr[1] != i4) {
                A12(0, 0);
            }
            if (this.A0g && this.A0H != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                if (isFocused()) {
                    if (this.A0E.A04.contains(getFocusedChild())) {
                        long j2 = this.mState.A07;
                        if (j2 != -1 && this.A0H.A00) {
                            C44C c44c3 = null;
                            C1w5 c1w52 = this.A0E;
                            int iA04 = c1w52.A04();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= iA04) {
                                    c44cA08 = c44c3;
                                    if (c44c3 != null) {
                                        break;
                                    }
                                } else {
                                    c44cA08 = A08(c1w52.A07(i5));
                                    if (c44cA08 != null && !c44cA08.A08() && c44cA08.A07 == j2) {
                                        if (!c1w52.A04.contains(c44cA08.A0I)) {
                                            break;
                                        } else {
                                            c44c3 = c44cA08;
                                        }
                                    }
                                    i5++;
                                }
                            }
                            view = c44cA08.A0I;
                            if (!c1w52.A04.contains(view) && view.hasFocusable()) {
                                i2 = this.mState.A02;
                                if (i2 != -1) {
                                    view = viewFindViewById;
                                }
                                view.requestFocus();
                            }
                        } else if (this.A0E.A03() > 0) {
                            C43651vw c43651vw3 = this.mState;
                            int i6 = c43651vw3.A01;
                            if (i6 == -1) {
                                i6 = 0;
                            }
                            int iA00 = c43651vw3.A00();
                            for (int i7 = i6; i7 < iA00; i7++) {
                                C44C c44cA0l2 = A0l(i7);
                                if (c44cA0l2 == null) {
                                    break;
                                }
                                view = c44cA0l2.A0I;
                                if (view.hasFocusable()) {
                                    break;
                                }
                            }
                            int iMin = Math.min(iA00, i6);
                            do {
                                iMin--;
                                if (iMin < 0 || (c44cA0l = A0l(iMin)) == null) {
                                    break;
                                } else {
                                    view = c44cA0l.A0I;
                                }
                            } while (!view.hasFocusable());
                            i2 = this.mState.A02;
                            if (i2 != -1 && (viewFindViewById = view.findViewById(i2)) != null && viewFindViewById.isFocusable()) {
                                view = viewFindViewById;
                            }
                            view.requestFocus();
                        }
                    }
                }
            }
            C43651vw c43651vw4 = this.mState;
            c43651vw4.A07 = -1L;
            c43651vw4.A01 = -1;
            c43651vw4.A02 = -1;
        }
        A0C();
        this.A0K.A0k(View.MeasureSpec.makeMeasureSpec(getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        A0D();
        c43651vw = this.mState;
        if ((c43651vw.A04 & 4) == 0) {
        }
        A0W(this);
        this.A04++;
        c43651vw.A04 = 1;
        if (c43651vw.A0B) {
        }
        AbstractC882949k abstractC882949k22 = this.A0K;
        C43591vq c43591vq2 = this.A10;
        abstractC882949k22.A0y(c43591vq2);
        C43651vw c43651vw22 = this.mState;
        c43651vw22.A05 = c43651vw22.A03;
        this.A0V = false;
        this.A0W = false;
        c43651vw22.A0B = false;
        c43651vw22.A0A = false;
        abstractC882949k = this.A0K;
        abstractC882949k.A0F = false;
        arrayList = c43591vq2.A03;
        if (arrayList != null) {
        }
        if (abstractC882949k.A0E) {
        }
        this.A0K.A1e(this.mState);
        A1N(true);
        A0Z(this, false);
        C43601vr c43601vr32 = this.A13;
        c43601vr32.A01.clear();
        c43601vr32.A00.A08();
        iArr = this.A19;
        i = iArr[0];
        int i42 = iArr[1];
        A0a(iArr);
        if (iArr[0] == i) {
            A12(0, 0);
        }
        if (this.A0g) {
            if (isFocused()) {
            }
        }
        C43651vw c43651vw42 = this.mState;
        c43651vw42.A07 = -1L;
        c43651vw42.A01 = -1;
        c43651vw42.A02 = -1;
    }

    private void A0C() {
        C43651vw c43651vw;
        int id;
        C51862Ro c51862Ro;
        View focusedChild;
        View viewA0k;
        C44C c44cA0n;
        this.mState.A01(1);
        if (A0g() == 2) {
            OverScroller overScroller = this.mViewFlinger.A01;
            overScroller.getFinalX();
            overScroller.getCurrX();
            overScroller.getFinalY();
            overScroller.getCurrY();
        }
        this.mState.A09 = false;
        A0W(this);
        C43601vr c43601vr = this.A13;
        C0SJ c0sj = c43601vr.A01;
        c0sj.clear();
        AnonymousClass033 anonymousClass033 = c43601vr.A00;
        anonymousClass033.A08();
        this.A04++;
        A0F();
        if (this.A0g && hasFocus() && this.A0H != null && (focusedChild = getFocusedChild()) != null && (viewA0k = A0k(focusedChild)) != null && (c44cA0n = A0n(viewA0k)) != null) {
            c43651vw = this.mState;
            c43651vw.A07 = this.A0H.A00 ? c44cA0n.A07 : -1L;
            c43651vw.A01 = this.A0V ? -1 : c44cA0n.A08() ? c44cA0n.A02 : c44cA0n.A02();
            View focusedChild2 = c44cA0n.A0I;
            loop0: while (true) {
                id = focusedChild2.getId();
                while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                    focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                    if (focusedChild2.getId() != -1) {
                        break;
                    }
                }
            }
        } else {
            c43651vw = this.mState;
            c43651vw.A07 = -1L;
            id = -1;
            c43651vw.A01 = -1;
        }
        c43651vw.A02 = id;
        C43651vw c43651vw2 = this.mState;
        c43651vw2.A0D = c43651vw2.A0B && this.A0b;
        this.A0b = false;
        this.A0a = false;
        c43651vw2.A08 = c43651vw2.A0A;
        c43651vw2.A03 = this.A0H.getItemCount();
        A0a(this.A19);
        if (this.mState.A0B) {
            C1w5 c1w5 = this.A0E;
            int iA03 = c1w5.A03();
            for (int i = 0; i < iA03; i++) {
                C44C c44cA08 = A08(c1w5.A06(i));
                if (!c44cA08.A09() && ((c44cA08.A00 & 4) == 0 || this.A0H.A00)) {
                    C4FK.A04(c44cA08);
                    c44cA08.A04();
                    C110505Gb c110505Gb = new C110505Gb();
                    c110505Gb.A00(c44cA08);
                    c43601vr.A02(c110505Gb, c44cA08);
                    if (this.mState.A0D && (c44cA08.A00 & 2) != 0 && !c44cA08.A08() && !c44cA08.A09() && (c44cA08.A00 & 4) == 0) {
                        anonymousClass033.A0D(this.A0H.A00 ? c44cA08.A07 : c44cA08.A04, c44cA08);
                    }
                }
            }
        }
        if (this.mState.A0A) {
            C1w5 c1w52 = this.A0E;
            int iA04 = c1w52.A04();
            for (int i2 = 0; i2 < iA04; i2++) {
                C44C c44cA082 = A08(c1w52.A07(i2));
                if (!c44cA082.A09() && c44cA082.A02 == -1) {
                    c44cA082.A02 = c44cA082.A04;
                }
            }
            C43651vw c43651vw3 = this.mState;
            boolean z = c43651vw3.A0C;
            c43651vw3.A0C = false;
            this.A0K.A1c(this.A10, c43651vw3);
            this.mState.A0C = z;
            for (int i3 = 0; i3 < c1w52.A03(); i3++) {
                C44C c44cA083 = A08(c1w52.A06(i3));
                if (!c44cA083.A09() && ((c51862Ro = (C51862Ro) c0sj.get(c44cA083)) == null || (c51862Ro.A00 & 4) == 0)) {
                    C4FK.A04(c44cA083);
                    boolean z2 = (8192 & c44cA083.A00) != 0;
                    c44cA083.A04();
                    C110505Gb c110505Gb2 = new C110505Gb();
                    c110505Gb2.A00(c44cA083);
                    if (z2) {
                        A1C(c110505Gb2, c44cA083);
                    } else {
                        C51862Ro c51862Ro2 = (C51862Ro) c0sj.get(c44cA083);
                        if (c51862Ro2 == null) {
                            c51862Ro2 = (C51862Ro) C51862Ro.A03.A3k();
                            if (c51862Ro2 == null) {
                                c51862Ro2 = new C51862Ro();
                            }
                            c0sj.put(c44cA083, c51862Ro2);
                        }
                        c51862Ro2.A00 |= 2;
                        c51862Ro2.A02 = c110505Gb2;
                    }
                }
            }
        }
        C1w5 c1w53 = this.A0E;
        int iA042 = c1w53.A04();
        for (int i4 = 0; i4 < iA042; i4++) {
            C44C c44cA084 = A08(c1w53.A07(i4));
            if (!c44cA084.A09()) {
                c44cA084.A02 = -1;
                c44cA084.A05 = -1;
            }
        }
        C43591vq c43591vq = this.A10;
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            C44C c44c = (C44C) arrayList.get(i5);
            c44c.A02 = -1;
            c44c.A05 = -1;
        }
        ArrayList arrayList2 = c43591vq.A04;
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C44C c44c2 = (C44C) arrayList2.get(i6);
            c44c2.A02 = -1;
            c44c2.A05 = -1;
        }
        ArrayList arrayList3 = c43591vq.A03;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i7 = 0; i7 < size3; i7++) {
                C44C c44c3 = (C44C) arrayList3.get(i7);
                c44c3.A02 = -1;
                c44c3.A05 = -1;
            }
        }
        A1N(true);
        A0Z(this, false);
        this.mState.A04 = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0D() {
        boolean z;
        A0W(this);
        this.A04++;
        C43651vw c43651vw = this.mState;
        if ((c43651vw.A04 & 6) == 0) {
            c43651vw.A01(6);
        }
        this.A0D.A08();
        this.mState.A03 = this.A0H.getItemCount();
        this.mState.A00 = 0;
        SavedState savedState = this.A0O;
        if (savedState != null) {
            Parcelable parcelable = savedState.A00;
            if (parcelable != null) {
                this.A0K.A1W(parcelable);
            }
            this.A0O = null;
        }
        C43651vw c43651vw2 = this.mState;
        c43651vw2.A08 = false;
        this.A0K.A1c(this.A10, c43651vw2);
        C43651vw c43651vw3 = this.mState;
        c43651vw3.A0C = false;
        if (c43651vw3.A0B) {
            z = this.A0J != null;
        }
        c43651vw3.A0B = z;
        c43651vw3.A04 = 4;
        A1N(true);
        A0Z(this, false);
    }

    private void A0E() {
        C1w5 c1w5 = this.A0E;
        int iA04 = c1w5.A04();
        for (int i = 0; i < iA04; i++) {
            ((C46R) c1w5.A07(i).getLayoutParams()).A01 = true;
        }
        ArrayList arrayList = this.A10.A05;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C46R c46r = (C46R) ((C44C) arrayList.get(i2)).A0I.getLayoutParams();
            if (c46r != null) {
                c46r.A01 = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0F() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (this.A0V) {
            C43711w2 c43711w2 = this.A0D;
            C43711w2.A05(c43711w2, c43711w2.A04);
            C43711w2.A05(c43711w2, c43711w2.A05);
            c43711w2.A00 = 0;
            if (this.A0W) {
                this.A0K.A1P();
            }
        }
        if (this.A0J != null) {
            z = this.A0K.A1m();
        }
        C43711w2 c43711w22 = this.A0D;
        if (z) {
            c43711w22.A09();
        } else {
            c43711w22.A08();
        }
        boolean z5 = false;
        if (!this.A0a) {
            z2 = this.A0b;
        }
        C43651vw c43651vw = this.mState;
        if (!this.A0X || this.A0J == null) {
            z3 = false;
        } else {
            if (this.A0V) {
                z4 = this.A0H.A00;
            } else {
                if (!z2) {
                    z4 = this.A0K.A0F;
                }
                z3 = true;
            }
            if (z4) {
                z3 = true;
            }
        }
        c43651vw.A0B = z3;
        if (z3 && z2 && !this.A0V && this.A0J != null && this.A0K.A1m()) {
            z5 = true;
        }
        c43651vw.A0A = z5;
    }

    private void A0G() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.A09;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.A09.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.A0B;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.A0B.isFinished();
        }
        EdgeEffect edgeEffect3 = this.A0A;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.A0A.isFinished();
        }
        EdgeEffect edgeEffect4 = this.A08;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.A08.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    private void A0H(int i) {
        boolean zA1n = this.A0K.A1n();
        boolean zA1o = this.A0K.A1o();
        int i2 = zA1n ? 1 : 0;
        if (zA1o) {
            i2 |= 2;
        }
        A07(this).A07(i2, i);
    }

    private void A0I(Drawable drawable, Drawable drawable2, StateListDrawable stateListDrawable, StateListDrawable stateListDrawable2) throws Resources.NotFoundException {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw AbstractC10760Rg.A04("Trying to set fast scroller without both required drawables.", A0o());
        }
        Resources resources = getContext().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(2132344837);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190092);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190019);
        final C4OQ c4oq = new C4OQ();
        c4oq.A0A = 0;
        c4oq.A09 = 0;
        c4oq.A0Q = false;
        c4oq.A0P = false;
        c4oq.A0C = 0;
        c4oq.A03 = 0;
        c4oq.A0S = new int[2];
        c4oq.A0R = new int[2];
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        c4oq.A0H = valueAnimatorOfFloat;
        c4oq.A02 = 0;
        c4oq.A0O = new Runnable() { // from class: X.4XU
            public static final String __redex_internal_original_name = "FastScroller$1";

            @Override // java.lang.Runnable
            public void run() {
                C4OQ c4oq2 = c4oq;
                int i = c4oq2.A02;
                if (i == 1) {
                    c4oq2.A0H.cancel();
                } else if (i != 2) {
                    return;
                }
                c4oq2.A02 = 3;
                ValueAnimator valueAnimator = c4oq2.A0H;
                valueAnimator.setFloatValues(((Number) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                C0ID.A00(valueAnimator);
            }
        };
        c4oq.A0M = new AbstractC89334Eq() { // from class: X.4OR
            /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
            @Override // p000X.AbstractC89334Eq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A07(RecyclerView recyclerView, int i, int i2) {
                boolean z;
                boolean z2;
                C4OQ c4oq2 = c4oq;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int iComputeVerticalScrollRange = c4oq2.A0N.computeVerticalScrollRange();
                int i3 = c4oq2.A09;
                if (iComputeVerticalScrollRange - i3 > 0) {
                    z = i3 >= c4oq2.A0B;
                }
                c4oq2.A0Q = z;
                int iComputeHorizontalScrollRange = c4oq2.A0N.computeHorizontalScrollRange();
                int i4 = c4oq2.A0A;
                if (iComputeHorizontalScrollRange - i4 > 0) {
                    z2 = i4 >= c4oq2.A0B;
                }
                c4oq2.A0P = z2;
                boolean z3 = c4oq2.A0Q;
                if (!z3 && !z2) {
                    if (c4oq2.A0C != 0) {
                        c4oq2.A07(0);
                        return;
                    }
                    return;
                }
                if (z3) {
                    float f = i3;
                    c4oq2.A0D = (int) ((f * (iComputeVerticalScrollOffset + (f / 2.0f))) / iComputeVerticalScrollRange);
                    c4oq2.A0E = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
                }
                if (z2) {
                    float f2 = i4;
                    c4oq2.A04 = (int) ((f2 * (iComputeHorizontalScrollOffset + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
                    c4oq2.A06 = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
                }
                int i5 = c4oq2.A0C;
                if (i5 == 0 || i5 == 1) {
                    c4oq2.A07(1);
                }
            }
        };
        c4oq.A0L = stateListDrawable;
        c4oq.A0J = drawable;
        c4oq.A0K = stateListDrawable2;
        c4oq.A0I = drawable2;
        c4oq.A0F = Math.max(dimensionPixelSize, stateListDrawable.getIntrinsicWidth());
        c4oq.A0G = Math.max(dimensionPixelSize, drawable.getIntrinsicWidth());
        c4oq.A05 = Math.max(dimensionPixelSize, stateListDrawable2.getIntrinsicWidth());
        c4oq.A07 = Math.max(dimensionPixelSize, drawable2.getIntrinsicWidth());
        c4oq.A0B = dimensionPixelSize2;
        c4oq.A08 = dimensionPixelOffset;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: X.4O9
            public boolean A00 = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.A00 = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.A00) {
                    this.A00 = false;
                    return;
                }
                C4OQ c4oq2 = c4oq;
                if (((Number) c4oq2.A0H.getAnimatedValue()).floatValue() == 0.0f) {
                    c4oq2.A02 = 0;
                    c4oq2.A07(0);
                } else {
                    c4oq2.A02 = 2;
                    c4oq2.A0N.invalidate();
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.4Vc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iFloatValue = (int) (((Number) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C4OQ c4oq2 = c4oq;
                c4oq2.A0L.setAlpha(iFloatValue);
                c4oq2.A0J.setAlpha(iFloatValue);
                c4oq2.A0N.invalidate();
            }
        });
        RecyclerView recyclerView = c4oq.A0N;
        if (recyclerView != this) {
            if (recyclerView != null) {
                recyclerView.A1F(c4oq);
                c4oq.A0N.A1I(c4oq);
                c4oq.A0N.A1K(c4oq.A0M);
                c4oq.A0N.removeCallbacks(c4oq.A0O);
            }
            c4oq.A0N = this;
            A1E(c4oq);
            RecyclerView recyclerView2 = c4oq.A0N;
            recyclerView2.A16.add(c4oq);
            recyclerView2.A1J(c4oq.A0M);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private void A0J(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.A0o) {
            boolean zA1O = AnonymousClass001.A1O(actionIndex);
            this.A0o = motionEvent.getPointerId(zA1O ? 1 : 0);
            int x = (int) (motionEvent.getX(zA1O ? 1 : 0) + 0.5f);
            this.A0m = x;
            this.A0h = x;
            int y = (int) (motionEvent.getY(zA1O ? 1 : 0) + 0.5f);
            this.A0n = y;
            this.A0i = y;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A0K(MotionEvent motionEvent, RecyclerView recyclerView, int i, int i2) {
        float y;
        float x;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (abstractC882949k == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (recyclerView.A0c) {
            return;
        }
        int[] iArr = recyclerView.A1A;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zA1n = abstractC882949k.A1n();
        boolean zA1o = recyclerView.A0K.A1o();
        boolean zA1N = AnonymousClass001.A1N(zA1n ? 1 : 0);
        int i3 = zA1N;
        if (zA1o) {
            i3 = (zA1N ? 1 : 0) | 2;
        }
        if (motionEvent == null) {
            y = recyclerView.getHeight() / 2.0f;
            x = recyclerView.getWidth() / 2.0f;
        } else {
            y = motionEvent.getY();
            x = motionEvent.getX();
        }
        int iA02 = i - recyclerView.A02(i, y);
        int iA03 = i2 - recyclerView.A03(i2, x);
        A07(recyclerView).A07(i3, 1);
        if (A07(recyclerView).A08(iArr, recyclerView.A1E, zA1n ? iA02 : 0, zA1o ? iA03 : 0, 1)) {
            iA02 -= iArr[0];
            iA03 -= iArr[1];
        }
        recyclerView.A0c(motionEvent, zA1n ? iA02 : 0, zA1o ? iA03 : 0, 1);
        C2Cr c2Cr = recyclerView.A0G;
        if (c2Cr != null && (iA02 != 0 || iA03 != 0)) {
            c2Cr.A01(recyclerView, iA02, iA03);
        }
        A07(recyclerView).A03(1);
    }

    public static void A0L(View view, Rect rect) {
        C46R c46r = (C46R) view.getLayoutParams();
        Rect rect2 = c46r.A03;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c46r).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c46r).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c46r).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c46r).bottomMargin);
    }

    private void A0M(View view, View view2) {
        View view3 = view;
        if (view2 != null) {
            view3 = view2;
        }
        Rect rect = this.A0w;
        rect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C46R) {
            C46R c46r = (C46R) layoutParams;
            if (!c46r.A01) {
                Rect rect2 = c46r.A03;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.A0K.A14(rect, view, this, !this.A0X, view2 == null);
    }

    public static void A0Q(C44C c44c) {
        WeakReference weakReference = c44c.A0D;
        if (weakReference != null) {
            Object parent = weakReference.get();
            while (true) {
                for (View view = (View) parent; view != null; view = null) {
                    if (view == c44c.A0I) {
                        return;
                    }
                    parent = view.getParent();
                    if (!(parent instanceof View)) {
                    }
                }
                c44c.A0D = null;
                return;
            }
        }
    }

    public static void A0R(C44C c44c, RecyclerView recyclerView) {
        View view = c44c.A0I;
        boolean z = view.getParent() == recyclerView;
        recyclerView.A10.A0C(recyclerView.A0n(view));
        boolean z2 = (c44c.A00 & 256) != 0;
        C1w5 c1w5 = recyclerView.A0E;
        if (z2) {
            c1w5.A0A(view, view.getLayoutParams(), -1, true);
            return;
        }
        if (!z) {
            c1w5.A09(view, -1, true);
            return;
        }
        int iIndexOfChild = ((C43731w4) c1w5.A03).A00.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw AnonymousClass002.A05(view, C18M.A00(2228), AnonymousClass001.A0k());
        }
        c1w5.A02.A04(iIndexOfChild);
        C1w5.A01(view, c1w5);
    }

    public static void A0S(RecyclerView recyclerView) {
        int measuredHeight;
        if (recyclerView.A08 == null) {
            EdgeEffect edgeEffectA00 = recyclerView.A0I.A00(recyclerView);
            recyclerView.A08 = edgeEffectA00;
            boolean z = recyclerView.A0U;
            int measuredWidth = recyclerView.getMeasuredWidth();
            if (z) {
                measuredWidth = (measuredWidth - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
                measuredHeight = (recyclerView.getMeasuredHeight() - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
            } else {
                measuredHeight = recyclerView.getMeasuredHeight();
            }
            edgeEffectA00.setSize(measuredWidth, measuredHeight);
        }
    }

    public static void A0T(RecyclerView recyclerView) {
        int measuredWidth;
        if (recyclerView.A09 == null) {
            EdgeEffect edgeEffectA00 = recyclerView.A0I.A00(recyclerView);
            recyclerView.A09 = edgeEffectA00;
            boolean z = recyclerView.A0U;
            int measuredHeight = recyclerView.getMeasuredHeight();
            if (z) {
                measuredHeight = (measuredHeight - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
                measuredWidth = (recyclerView.getMeasuredWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
            } else {
                measuredWidth = recyclerView.getMeasuredWidth();
            }
            edgeEffectA00.setSize(measuredHeight, measuredWidth);
        }
    }

    public static void A0U(RecyclerView recyclerView) {
        int measuredWidth;
        if (recyclerView.A0A == null) {
            EdgeEffect edgeEffectA00 = recyclerView.A0I.A00(recyclerView);
            recyclerView.A0A = edgeEffectA00;
            boolean z = recyclerView.A0U;
            int measuredHeight = recyclerView.getMeasuredHeight();
            if (z) {
                measuredHeight = (measuredHeight - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
                measuredWidth = (recyclerView.getMeasuredWidth() - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
            } else {
                measuredWidth = recyclerView.getMeasuredWidth();
            }
            edgeEffectA00.setSize(measuredHeight, measuredWidth);
        }
    }

    public static void A0V(RecyclerView recyclerView) {
        int measuredHeight;
        if (recyclerView.A0B == null) {
            EdgeEffect edgeEffectA00 = recyclerView.A0I.A00(recyclerView);
            recyclerView.A0B = edgeEffectA00;
            boolean z = recyclerView.A0U;
            int measuredWidth = recyclerView.getMeasuredWidth();
            if (z) {
                measuredWidth = (measuredWidth - recyclerView.getPaddingLeft()) - recyclerView.getPaddingRight();
                measuredHeight = (recyclerView.getMeasuredHeight() - recyclerView.getPaddingTop()) - recyclerView.getPaddingBottom();
            } else {
                measuredHeight = recyclerView.getMeasuredHeight();
            }
            edgeEffectA00.setSize(measuredWidth, measuredHeight);
        }
    }

    public static void A0W(RecyclerView recyclerView) {
        int i = recyclerView.A0j + 1;
        recyclerView.A0j = i;
        if (i != 1 || recyclerView.A0c) {
            return;
        }
        recyclerView.A0d = false;
    }

    public static void A0Z(RecyclerView recyclerView, boolean z) {
        int i = recyclerView.A0j;
        if (i < 1) {
            recyclerView.A0j = 1;
            i = 1;
        }
        if (!z && !recyclerView.A0c) {
            recyclerView.A0d = false;
        }
        if (i == 1) {
            if (z && recyclerView.A0d && !recyclerView.A0c && recyclerView.A0K != null && recyclerView.A0H != null) {
                recyclerView.A0B();
            }
            if (!recyclerView.A0c) {
                recyclerView.A0d = false;
            }
        }
        recyclerView.A0j--;
    }

    private void A0a(int[] iArr) {
        int i;
        C1w5 c1w5 = this.A0E;
        int iA03 = c1w5.A03();
        if (iA03 == 0) {
            i = -1;
            iArr[0] = -1;
        } else {
            int i2 = Integer.MAX_VALUE;
            i = Integer.MIN_VALUE;
            for (int i3 = 0; i3 < iA03; i3++) {
                C44C c44cA08 = A08(c1w5.A06(i3));
                if (!c44cA08.A09()) {
                    int i4 = c44cA08.A05;
                    if (i4 == -1) {
                        i4 = c44cA08.A04;
                    }
                    if (i4 < i2) {
                        i2 = i4;
                    }
                    if (i4 > i) {
                        i = i4;
                    }
                }
            }
            iArr[0] = i2;
        }
        iArr[1] = i;
    }

    private boolean A0b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.A16;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            InterfaceC88834Ce interfaceC88834Ce = (InterfaceC88834Ce) arrayList.get(i);
            if (interfaceC88834Ce.C9p(motionEvent, this) && action != 3) {
                this.A0M = interfaceC88834Ce;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0c(MotionEvent motionEvent, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        EdgeEffect edgeEffect;
        float width;
        float height;
        EdgeEffect edgeEffect2;
        float height2;
        float width2;
        A0p();
        if (this.A0H != null) {
            int[] iArr = this.A1A;
            iArr[0] = 0;
            iArr[1] = 0;
            A17(i, iArr, i2);
            i5 = iArr[0];
            i4 = iArr[1];
            i6 = i - i5;
            i7 = i2 - i4;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.A15.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.A1A;
        iArr2[0] = 0;
        iArr2[1] = 0;
        int[] iArr3 = this.A1E;
        C07510Be.A02(A07(this), iArr3, iArr2, i5, i4, i6, i7, i3);
        int i8 = iArr2[0];
        int i9 = i6 - i8;
        int i10 = iArr2[1];
        int i11 = i7 - i10;
        if (i8 == 0) {
            z = i10 != 0;
        }
        int i12 = this.A0m;
        int i13 = iArr3[0];
        this.A0m = i12 - i13;
        int i14 = this.A0n;
        int i15 = iArr3[1];
        this.A0n = i14 - i15;
        int[] iArr4 = this.A1D;
        iArr4[0] = iArr4[0] + i13;
        iArr4[1] = iArr4[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i11;
                if (f < 0.0f) {
                    A0T(this);
                    edgeEffect = this.A09;
                    width = (-f) / getWidth();
                    height = 1.0f - (y / getHeight());
                } else if (f > 0.0f) {
                    A0U(this);
                    edgeEffect = this.A0A;
                    width = f / getWidth();
                    height = y / getHeight();
                } else {
                    z2 = false;
                    if (f2 >= 0.0f) {
                        A0V(this);
                        edgeEffect2 = this.A0B;
                        height2 = (-f2) / getHeight();
                        width2 = x / getWidth();
                    } else if (f2 > 0.0f) {
                        A0S(this);
                        edgeEffect2 = this.A08;
                        height2 = f2 / getHeight();
                        width2 = 1.0f - (x / getWidth());
                    } else {
                        if (z2 || f != 0.0f || f2 != 0.0f) {
                            postInvalidateOnAnimation();
                        }
                        if (Build.VERSION.SDK_INT >= 31 && (motionEvent.getSource() & 4194304) == 4194304) {
                            A0G();
                        }
                    }
                    AbstractC94824cH.A01(edgeEffect2, height2, width2);
                    postInvalidateOnAnimation();
                    if (Build.VERSION.SDK_INT >= 31) {
                        A0G();
                    }
                }
                AbstractC94824cH.A01(edgeEffect, width, height);
                z2 = true;
                if (f2 >= 0.0f) {
                }
                AbstractC94824cH.A01(edgeEffect2, height2, width2);
                postInvalidateOnAnimation();
                if (Build.VERSION.SDK_INT >= 31) {
                }
            }
            A10(i, i2);
        }
        if (i5 != 0 || i4 != 0) {
            A12(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i5 == 0 && i4 == 0) ? false : true;
    }

    private boolean A0d(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fA00 = AbstractC94824cH.A00(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.A0u * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = A1F;
        return ((float) (((double) f) * Math.exp((d / (d - 1.0d)) * dLog))) < fA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:311:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x007b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0f(RecyclerView recyclerView, int i, int i2, int i3, int i4) {
        int iMax;
        int i5;
        float f;
        float f2;
        AbstractC36968HgI abstractC36968HgI;
        RecyclerView recyclerView2;
        AbstractC882949k abstractC882949k;
        int i6;
        C4O7 c4o7A02;
        int iA06;
        AbstractC882949k abstractC882949k2 = recyclerView.A0K;
        if (abstractC882949k2 == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!recyclerView.A0c) {
            boolean zA1n = abstractC882949k2.A1n();
            boolean zA1o = recyclerView.A0K.A1o();
            if (!zA1n || Math.abs(i) < i3) {
                i = 0;
            }
            if (!zA1o || Math.abs(i2) < i3) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            if (i == 0) {
                iMax = 0;
                if (i2 == 0) {
                    i5 = i2;
                    i2 = 0;
                    if (iMax == 0 || i2 != 0) {
                        int i7 = -i4;
                        iMax = Math.max(i7, Math.min(iMax, i4));
                        i2 = Math.max(i7, Math.min(i2, i4));
                        recyclerView.A0H(1);
                        recyclerView.mViewFlinger.A01(iMax, i2);
                    }
                    if (i == 0 || i5 != 0) {
                        f = i;
                        f2 = i5;
                        if (!A07(recyclerView).A05(f, f2)) {
                            if (!zA1n) {
                                boolean z = zA1o;
                                recyclerView.dispatchNestedFling(f, f2, z);
                                J0D j0d = recyclerView.A0L;
                                if (j0d != null && (abstractC882949k = (recyclerView2 = (abstractC36968HgI = (AbstractC36968HgI) j0d).A00).A0K) != null && recyclerView2.A0H != null && ((Math.abs(i5) > (i6 = recyclerView2.A0v) || Math.abs(i) > i6) && (abstractC882949k instanceof InterfaceC90654Kx) && (c4o7A02 = abstractC36968HgI.A02(abstractC882949k)) != null && (iA06 = abstractC36968HgI.A06(abstractC882949k, i, i5)) != -1)) {
                                    c4o7A02.A00 = iA06;
                                    abstractC882949k.A11(c4o7A02);
                                    return true;
                                }
                                if (z) {
                                    recyclerView.A0H(1);
                                    int i8 = -i4;
                                    recyclerView.mViewFlinger.A01(Math.max(i8, Math.min(i, i4)), Math.max(i8, Math.min(i5, i4)));
                                    return true;
                                }
                            }
                        }
                    } else if (iMax != 0 || i2 != 0) {
                        return true;
                    }
                } else {
                    EdgeEffect edgeEffect = recyclerView.A0B;
                    if (edgeEffect == null || AbstractC94824cH.A00(edgeEffect) == 0.0f) {
                        EdgeEffect edgeEffect2 = recyclerView.A08;
                        if (edgeEffect2 != null && AbstractC94824cH.A00(edgeEffect2) != 0.0f) {
                            if (recyclerView.A0d(recyclerView.A08, i2, recyclerView.getHeight())) {
                                recyclerView.A08.onAbsorb(i2);
                                i2 = 0;
                            }
                            i5 = 0;
                            if (iMax == 0) {
                                int i72 = -i4;
                                iMax = Math.max(i72, Math.min(iMax, i4));
                                i2 = Math.max(i72, Math.min(i2, i4));
                                recyclerView.A0H(1);
                                recyclerView.mViewFlinger.A01(iMax, i2);
                                if (i == 0) {
                                    f = i;
                                    f2 = i5;
                                    if (!A07(recyclerView).A05(f, f2)) {
                                    }
                                }
                            }
                        }
                        i5 = i2;
                        i2 = 0;
                        if (iMax == 0) {
                        }
                    } else {
                        int i9 = -i2;
                        if (recyclerView.A0d(recyclerView.A0B, i9, recyclerView.getHeight())) {
                            recyclerView.A0B.onAbsorb(i9);
                            i2 = 0;
                        }
                        i5 = 0;
                        if (iMax == 0) {
                        }
                    }
                }
            } else {
                EdgeEffect edgeEffect3 = recyclerView.A09;
                if (edgeEffect3 == null || AbstractC94824cH.A00(edgeEffect3) == 0.0f) {
                    EdgeEffect edgeEffect4 = recyclerView.A0A;
                    if (edgeEffect4 != null && AbstractC94824cH.A00(edgeEffect4) != 0.0f) {
                        if (recyclerView.A0d(recyclerView.A0A, i, recyclerView.getWidth())) {
                            recyclerView.A0A.onAbsorb(i);
                            i = 0;
                        }
                        iMax = i;
                        i = 0;
                        if (i2 == 0) {
                        }
                    }
                    iMax = 0;
                    if (i2 == 0) {
                    }
                } else {
                    int i10 = -i;
                    if (recyclerView.A0d(recyclerView.A09, i10, recyclerView.getWidth())) {
                        recyclerView.A09.onAbsorb(i10);
                        i = 0;
                    }
                    iMax = i;
                    i = 0;
                    if (i2 == 0) {
                    }
                }
            }
        }
        return false;
    }

    public int A0g() {
        return this.A05;
    }

    public int A0h(C44C c44c) {
        int i = c44c.A00;
        if ((524 & i) == 0 && (i & 1) != 0) {
            C43711w2 c43711w2 = this.A0D;
            int i2 = c44c.A04;
            ArrayList arrayList = c43711w2.A04;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                C51622Qh c51622Qh = (C51622Qh) arrayList.get(i3);
                int i4 = c51622Qh.A00;
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 8) {
                            if (c51622Qh.A02 == i2) {
                                i2 = c51622Qh.A01;
                            } else {
                                if (c51622Qh.A02 < i2) {
                                    i2--;
                                }
                                if (c51622Qh.A01 <= i2) {
                                    i2++;
                                }
                            }
                        }
                    } else if (c51622Qh.A02 > i2) {
                        continue;
                    } else if (c51622Qh.A02 + c51622Qh.A01 <= i2) {
                        i2 -= c51622Qh.A01;
                    }
                } else if (c51622Qh.A02 <= i2) {
                    i2 += c51622Qh.A01;
                }
            }
            return i2;
        }
        return -1;
    }

    public Rect A0i(View view) {
        C46R c46r = (C46R) view.getLayoutParams();
        if (!c46r.A01 || (this.mState.A08 && (c46r.A01() || (c46r.A00.A00 & 4) != 0))) {
            return c46r.A03;
        }
        Rect rect = c46r.A03;
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.A15;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.A0w;
            rect2.set(0, 0, 0, 0);
            ((C4CK) arrayList.get(i)).A06(rect2, view, this.mState, this);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c46r.A01 = false;
        return rect;
    }

    public View A0j(float f, float f2) {
        C1w5 c1w5 = this.A0E;
        int iA03 = c1w5.A03();
        while (true) {
            iA03--;
            if (iA03 < 0) {
                return null;
            }
            View viewA06 = c1w5.A06(iA03);
            float translationX = viewA06.getTranslationX();
            float translationY = viewA06.getTranslationY();
            if (f >= viewA06.getLeft() + translationX && f <= viewA06.getRight() + translationX && f2 >= viewA06.getTop() + translationY && f2 <= viewA06.getBottom() + translationY) {
                return viewA06;
            }
        }
    }

    public View A0k(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent != this) {
            return null;
        }
        return view;
    }

    public C44C A0l(int i) {
        C44C c44c = null;
        if (!this.A0V) {
            C1w5 c1w5 = this.A0E;
            int iA04 = c1w5.A04();
            for (int i2 = 0; i2 < iA04; i2++) {
                C44C c44cA08 = A08(c1w5.A07(i2));
                if (c44cA08 != null && !c44cA08.A08() && A0h(c44cA08) == i) {
                    if (!c1w5.A04.contains(c44cA08.A0I)) {
                        return c44cA08;
                    }
                    c44c = c44cA08;
                }
            }
        }
        return c44c;
    }

    public C44C A0m(int i, boolean z) {
        int i2;
        C1w5 c1w5 = this.A0E;
        int iA04 = c1w5.A04();
        C44C c44c = null;
        for (int i3 = 0; i3 < iA04; i3++) {
            C44C c44cA08 = A08(c1w5.A07(i3));
            if (c44cA08 != null && !c44cA08.A08()) {
                if (z || (i2 = c44cA08.A05) == -1) {
                    i2 = c44cA08.A04;
                }
                if (i2 != i) {
                    continue;
                } else {
                    if (!c1w5.A04.contains(c44cA08.A0I)) {
                        return c44cA08;
                    }
                    c44c = c44cA08;
                }
            }
        }
        return c44c;
    }

    public C44C A0n(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return A08(view);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(56));
        sbA0k.append(view);
        throw AnonymousClass002.A05(this, " is not a direct child of ", sbA0k);
    }

    public String A0o() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(" ");
        sbA0k.append(super.toString());
        sbA0k.append(", adapter:");
        sbA0k.append(this.A0H);
        sbA0k.append(", layout:");
        sbA0k.append(this.A0K);
        sbA0k.append(", context:");
        return AnonymousClass001.A0b(getContext(), sbA0k);
    }

    public void A0p() {
        int i;
        int i2;
        int iA06 = C0DX.A06(-512195364);
        if (!this.A0X || this.A0V) {
            C0T6.A01("RV FullInvalidate", -1877388079);
            A0B();
            C0T6.A00(1184749366);
            i = -1208408121;
        } else {
            C43711w2 c43711w2 = this.A0D;
            ArrayList arrayList = c43711w2.A04;
            if (arrayList.size() > 0) {
                int i3 = c43711w2.A00;
                if ((i3 & 4) == 0 || (i3 & 11) != 0) {
                    if (arrayList.size() > 0) {
                        C0T6.A01("RV FullInvalidate", -1402428469);
                        A0B();
                        i2 = -1985124806;
                    }
                    i = -2039312869;
                } else {
                    C0T6.A01("RV PartialInvalidate", -1573315193);
                    A0W(this);
                    this.A04++;
                    c43711w2.A09();
                    if (!this.A0d) {
                        C1w5 c1w5 = this.A0E;
                        int iA03 = c1w5.A03();
                        int i4 = 0;
                        while (true) {
                            if (i4 < iA03) {
                                C44C c44cA08 = A08(c1w5.A06(i4));
                                if (c44cA08 != null && !c44cA08.A09() && (c44cA08.A00 & 2) != 0) {
                                    A0B();
                                    break;
                                }
                                i4++;
                            } else {
                                c43711w2.A07();
                                break;
                            }
                        }
                    }
                    A0Z(this, true);
                    A1N(true);
                    i2 = 1453829286;
                }
                C0T6.A00(i2);
                i = -2039312869;
            } else {
                i = -835686034;
            }
        }
        C0DX.A0C(i, iA06);
    }

    public void A0q() {
        if (this.A15.size() != 0) {
            AbstractC882949k abstractC882949k = this.A0K;
            if (abstractC882949k != null) {
                abstractC882949k.A1j("Cannot invalidate item decorations during a scroll or layout");
            }
            A0E();
            requestLayout();
        }
    }

    public void A0r() {
    }

    public void A0s() {
        C4FK c4fk = this.A0J;
        if (c4fk != null) {
            c4fk.A07();
        }
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            C43591vq c43591vq = this.A10;
            abstractC882949k.A0x(c43591vq);
            this.A0K.A0y(c43591vq);
        }
        C43591vq c43591vq2 = this.A10;
        c43591vq2.A04.clear();
        C43591vq.A02(c43591vq2);
    }

    public void A0t() {
        C4O7 c4o7;
        A0y(0);
        RunnableC43631vu runnableC43631vu = this.mViewFlinger;
        runnableC43631vu.A06.removeCallbacks(runnableC43631vu);
        runnableC43631vu.A01.abortAnimation();
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || (c4o7 = abstractC882949k.A06) == null) {
            return;
        }
        c4o7.A02();
    }

    public void A0u(int i) {
        if (this.A0K != null) {
            A0y(2);
            this.A0K.A1T(i);
            awakenScrollBars();
        }
    }

    public void A0v(int i) {
        C1w5 c1w5 = this.A0E;
        int iA03 = c1w5.A03();
        for (int i2 = 0; i2 < iA03; i2++) {
            c1w5.A06(i2).offsetTopAndBottom(i);
        }
    }

    public void A0w(int i) {
        if (this.A0c) {
            return;
        }
        A0t();
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC882949k.A1T(i);
            awakenScrollBars();
        }
    }

    public void A0x(int i) {
        C43591vq c43591vq = this.A10;
        c43591vq.A00 = i;
        c43591vq.A08();
    }

    public void A0y(int i) {
        C4O7 c4o7;
        if (i == this.A05) {
            return;
        }
        this.A05 = i;
        if (i != 2) {
            RunnableC43631vu runnableC43631vu = this.mViewFlinger;
            runnableC43631vu.A06.removeCallbacks(runnableC43631vu);
            runnableC43631vu.A01.abortAnimation();
            AbstractC882949k abstractC882949k = this.A0K;
            if (abstractC882949k != null && (c4o7 = abstractC882949k.A06) != null) {
                c4o7.A02();
            }
        }
        AbstractC882949k abstractC882949k2 = this.A0K;
        if (abstractC882949k2 != null) {
            abstractC882949k2.A1S(i);
        }
        AbstractC89334Eq abstractC89334Eq = this.A0N;
        if (abstractC89334Eq != null) {
            abstractC89334Eq.A06(this, i);
        }
        List list = this.A0S;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC89334Eq) this.A0S.get(size)).A06(this, i);
            }
        }
    }

    public void A0z(int i) {
        if (this.A0c) {
            return;
        }
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC882949k.A1f(this.mState, this, i);
        }
    }

    public void A10(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.A09;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.A09.onRelease();
            zIsFinished = this.A09.isFinished();
        }
        EdgeEffect edgeEffect2 = this.A0A;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.A0A.onRelease();
            zIsFinished |= this.A0A.isFinished();
        }
        EdgeEffect edgeEffect3 = this.A0B;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.A0B.onRelease();
            zIsFinished |= this.A0B.isFinished();
        }
        EdgeEffect edgeEffect4 = this.A08;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.A08.onRelease();
            zIsFinished |= this.A08.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    public void A11(int i, int i2) {
        setMeasuredDimension(AbstractC882949k.A01(i, getPaddingLeft() + getPaddingRight(), getMinimumWidth()), AbstractC882949k.A01(i2, getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
    }

    public void A12(int i, int i2) {
        this.A02++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        A0r();
        AbstractC89334Eq abstractC89334Eq = this.A0N;
        if (abstractC89334Eq != null) {
            abstractC89334Eq.A07(this, i, i2);
        }
        List list = this.A0S;
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((AbstractC89334Eq) this.A0S.get(size)).A07(this, i, i2);
                }
            }
        }
        this.A02--;
    }

    public void A13(int i, int i2) {
        A14(i, i2, Integer.MIN_VALUE);
    }

    public void A14(int i, int i2, int i3) {
        A15(i, i2, i3, false);
    }

    public void A15(int i, int i2, int i3, boolean z) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.A0c) {
            return;
        }
        if (!abstractC882949k.A1n()) {
            i = 0;
        }
        if (!this.A0K.A1o()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            A07(this).A07(i4, 1);
        }
        this.mViewFlinger.A02(null, i, i2, i3);
    }

    public void A16(int i, int i2, boolean z) {
        int i3 = i + i2;
        C1w5 c1w5 = this.A0E;
        int iA04 = c1w5.A04();
        for (int i4 = 0; i4 < iA04; i4++) {
            C44C c44cA08 = A08(c1w5.A07(i4));
            if (c44cA08 != null && !c44cA08.A09()) {
                int i5 = c44cA08.A04;
                if (i5 >= i3) {
                    c44cA08.A06(-i2, z);
                } else if (i5 >= i) {
                    c44cA08.A00 |= 8;
                    c44cA08.A06(-i2, z);
                    c44cA08.A04 = i - 1;
                }
                this.mState.A0C = true;
            }
        }
        C43591vq c43591vq = this.A10;
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            C44C c44c = (C44C) arrayList.get(size);
            if (c44c != null) {
                if (c44c.A04 >= i3) {
                    c44c.A06(-i2, z);
                } else if (c44c.A04 >= i) {
                    c44c.A00 |= 8;
                    C43591vq.A03(c43591vq, size);
                }
            }
        }
    }

    public void A17(int i, int[] iArr, int i2) {
        C44C c44c;
        A0W(this);
        this.A04++;
        C0T6.A01("RV Scroll", -1077761071);
        if (A0g() == 2) {
            OverScroller overScroller = this.mViewFlinger.A01;
            overScroller.getFinalX();
            overScroller.getCurrX();
            overScroller.getFinalY();
            overScroller.getCurrY();
        }
        int iA1C = i != 0 ? this.A0K.A1C(this.A10, this.mState, i) : 0;
        int iA1D = i2 != 0 ? this.A0K.A1D(this.A10, this.mState, i2) : 0;
        C0T6.A00(-1112768160);
        C1w5 c1w5 = this.A0E;
        int iA03 = c1w5.A03();
        for (int i3 = 0; i3 < iA03; i3++) {
            View viewA06 = c1w5.A06(i3);
            C44C c44cA0n = A0n(viewA06);
            if (c44cA0n != null && (c44c = c44cA0n.A0B) != null) {
                View view = c44c.A0I;
                int left = viewA06.getLeft();
                int top = viewA06.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        A1N(true);
        A0Z(this, false);
        if (iArr != null) {
            iArr[0] = iA1C;
            iArr[1] = iA1D;
        }
    }

    public void A18(View view) {
        C44C c44cA08 = A08(view);
        C4K7 c4k7 = this.A0H;
        if (c4k7 != null && c44cA08 != null) {
            c4k7.A0H(c44cA08);
        }
        List list = this.A0R;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((C4Z5) this.A0R.get(size)).BuL(view);
            }
        }
    }

    public void A19(C4K7 c4k7) {
        suppressLayout(false);
        C4K7 c4k72 = this.A0H;
        if (c4k72 != null) {
            c4k72.DGo(this.A11);
            this.A0H.C0G(this);
        }
        A0s();
        C43711w2 c43711w2 = this.A0D;
        C43711w2.A05(c43711w2, c43711w2.A04);
        C43711w2.A05(c43711w2, c43711w2.A05);
        c43711w2.A00 = 0;
        C4K7 c4k73 = this.A0H;
        this.A0H = c4k7;
        if (c4k7 != null) {
            c4k7.Cm8(this.A11);
            c4k7.Bpl(this);
        }
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            abstractC882949k.A1a(this.A0H);
        }
        C43591vq c43591vq = this.A10;
        C4K7 c4k74 = this.A0H;
        c43591vq.A04.clear();
        C43591vq.A02(c43591vq);
        C45241yk c45241yk = c43591vq.A02;
        if (c45241yk != null) {
            Set set = c45241yk.A02;
            set.remove(c4k73);
            set.size();
        }
        C45241yk c45241ykA06 = c43591vq.A06();
        if (c4k73 != null) {
            c45241ykA06.A00--;
        }
        if (c45241ykA06.A00 == 0) {
            c45241ykA06.A01();
        }
        if (c4k74 != null) {
            c45241ykA06.A00++;
        }
        C43591vq.A01(c43591vq);
        this.mState.A0C = true;
        A1O(false);
        requestLayout();
    }

    public void A1A(InterfaceC89844Gy interfaceC89844Gy) {
        if (interfaceC89844Gy != this.A0q) {
            this.A0q = interfaceC89844Gy;
            setChildrenDrawingOrderEnabled(true);
        }
    }

    public void A1B(C4JF c4jf) {
        if (c4jf == null) {
            C06D.A02(c4jf);
            throw C0RU.createAndThrow();
        }
        this.A0I = c4jf;
        this.A08 = null;
        this.A0B = null;
        this.A0A = null;
        this.A09 = null;
    }

    public void A1C(C110505Gb c110505Gb, C44C c44c) {
        int i = c44c.A00 & (-8193);
        c44c.A00 = i;
        if (this.mState.A0D && (i & 2) != 0 && !c44c.A08() && !c44c.A09()) {
            this.A13.A00.A0D(this.A0H.A00 ? c44c.A07 : c44c.A04, c44c);
        }
        this.A13.A02(c110505Gb, c44c);
    }

    public void A1D(C4FK c4fk) {
        C4FK c4fk2 = this.A0J;
        if (c4fk2 != null) {
            c4fk2.A07();
            this.A0J.A04 = null;
        }
        this.A0J = c4fk;
        if (c4fk != null) {
            c4fk.A04 = this.A0r;
        }
    }

    public void A1E(C4CK c4ck) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            abstractC882949k.A1j("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.A15;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(c4ck);
        A0E();
        requestLayout();
    }

    public void A1F(C4CK c4ck) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            abstractC882949k.A1j("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.A15;
        arrayList.remove(c4ck);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        A0E();
        requestLayout();
    }

    public void A1G(AbstractC882949k abstractC882949k) {
        C43591vq c43591vq;
        if (abstractC882949k != this.A0K) {
            A0t();
            if (this.A0K != null) {
                C4FK c4fk = this.A0J;
                if (c4fk != null) {
                    c4fk.A07();
                }
                AbstractC882949k abstractC882949k2 = this.A0K;
                c43591vq = this.A10;
                abstractC882949k2.A0x(c43591vq);
                this.A0K.A0y(c43591vq);
                c43591vq.A04.clear();
                C43591vq.A02(c43591vq);
                if (this.A0Z) {
                    AbstractC882949k abstractC882949k3 = this.A0K;
                    abstractC882949k3.A0B = false;
                    abstractC882949k3.A1d(c43591vq, this);
                }
                AbstractC882949k abstractC882949k4 = this.A0K;
                abstractC882949k4.A07 = null;
                abstractC882949k4.A05 = null;
                abstractC882949k4.A03 = 0;
                abstractC882949k4.A00 = 0;
                abstractC882949k4.A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                abstractC882949k4.A01 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                this.A0K = null;
            } else {
                c43591vq = this.A10;
                c43591vq.A04.clear();
                C43591vq.A02(c43591vq);
            }
            C1w5 c1w5 = this.A0E;
            c1w5.A02.A02();
            List list = c1w5.A04;
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                c1w5.A03.CBd((View) list.get(size));
                list.remove(size);
            }
            RecyclerView recyclerView = ((C43731w4) c1w5.A03).A00;
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                recyclerView.A18(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.A0K = abstractC882949k;
            if (abstractC882949k != null) {
                if (abstractC882949k.A07 != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("LayoutManager ");
                    sbA0k.append(abstractC882949k);
                    sbA0k.append(" is already attached to a RecyclerView:");
                    throw AnonymousClass001.A0M(abstractC882949k.A07.A0o(), sbA0k);
                }
                abstractC882949k.A07 = this;
                abstractC882949k.A05 = c1w5;
                abstractC882949k.A03 = getWidth();
                abstractC882949k.A00 = getHeight();
                abstractC882949k.A04 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                abstractC882949k.A01 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                if (this.A0Z) {
                    AbstractC882949k abstractC882949k5 = this.A0K;
                    abstractC882949k5.A0B = true;
                    abstractC882949k5.A18(this);
                }
            }
            c43591vq.A08();
            requestLayout();
        }
    }

    public void A1H(C4Z5 c4z5) {
        List listA0t = this.A0R;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            this.A0R = listA0t;
        }
        listA0t.add(c4z5);
    }

    public void A1I(InterfaceC88834Ce interfaceC88834Ce) {
        this.A16.remove(interfaceC88834Ce);
        if (this.A0M == interfaceC88834Ce) {
            this.A0M = null;
        }
    }

    public void A1J(AbstractC89334Eq abstractC89334Eq) {
        List arrayList = this.A0S;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0S = arrayList;
        }
        arrayList.add(abstractC89334Eq);
    }

    public void A1K(AbstractC89334Eq abstractC89334Eq) {
        List list = this.A0S;
        if (list != null) {
            list.remove(abstractC89334Eq);
        }
    }

    @Deprecated
    public void A1L(AbstractC89334Eq abstractC89334Eq) {
        this.A0N = abstractC89334Eq;
    }

    public void A1M(String str) {
        if (this.A04 > 0) {
            if (str != null) {
                throw AnonymousClass001.A0P(str);
            }
            throw C18O.A0W("Cannot call this method while RecyclerView is computing a layout or scrolling", A0o());
        }
        if (this.A02 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", C18O.A0W("", A0o()));
        }
    }

    public void A1N(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.A04 - 1;
        this.A04 = i2;
        if (i2 >= 1) {
            return;
        }
        this.A04 = 0;
        if (!z) {
            return;
        }
        int i3 = this.A03;
        this.A03 = 0;
        if (i3 != 0 && (accessibilityManager = this.A0z) != null && accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            accessibilityEventObtain.setContentChangeTypes(i3);
            sendAccessibilityEventUnchecked(accessibilityEventObtain);
        }
        List list = this.A17;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                list.clear();
                return;
            }
            C44C c44c = (C44C) list.get(size);
            if (c44c.A0I.getParent() == this && !c44c.A09() && (i = c44c.A03) != -1) {
                c44c.A0I.setImportantForAccessibility(i);
                c44c.A03 = -1;
            }
        }
    }

    public void A1O(boolean z) {
        this.A0W = z | this.A0W;
        this.A0V = true;
        C1w5 c1w5 = this.A0E;
        int iA04 = c1w5.A04();
        for (int i = 0; i < iA04; i++) {
            C44C c44cA08 = A08(c1w5.A07(i));
            if (c44cA08 != null && !c44cA08.A09()) {
                c44cA08.A00 |= 6;
            }
        }
        A0E();
        C43591vq c43591vq = this.A10;
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C44C c44c = (C44C) arrayList.get(i2);
            if (c44c != null) {
                int i3 = c44c.A00 | 6;
                c44c.A00 = i3;
                c44c.A00 = 1024 | i3;
            }
        }
        C4K7 c4k7 = c43591vq.A07.A0H;
        if (c4k7 == null || !c4k7.A00) {
            C43591vq.A02(c43591vq);
        }
    }

    public boolean A1P() {
        return !this.A0X || this.A0V || this.A0D.A04.size() > 0;
    }

    public boolean A1Q(int i, int i2) {
        return A0f(this, i, i2, this.A0v, this.A1B);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        super.addFocusables(arrayList, i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C46R) && this.A0K.A1p((C46R) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1n()) {
            return 0;
        }
        return this.A0K.A1E(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1n()) {
            return 0;
        }
        return this.A0K.A1F(this.mState);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1n()) {
            return 0;
        }
        return this.A0K.A1G(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1o()) {
            return 0;
        }
        return this.A0K.A1H(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1o()) {
            return 0;
        }
        return this.A0K.A1I(this.mState);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null || !abstractC882949k.A1o()) {
            return 0;
        }
        return this.A0K.A1J(this.mState);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode;
        if (!super.dispatchKeyEvent(keyEvent)) {
            AbstractC882949k abstractC882949k = this.A0K;
            int itemCount = 0;
            if (abstractC882949k != null) {
                if (abstractC882949k.A1o()) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyCode == 92 || keyCode == 93) {
                        int measuredHeight = getMeasuredHeight();
                        if (keyCode != 93) {
                            measuredHeight = -measuredHeight;
                        }
                        A14(0, measuredHeight, Integer.MIN_VALUE);
                        return true;
                    }
                } else if (abstractC882949k.A1n()) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyCode == 92 || keyCode == 93) {
                        int measuredWidth = getMeasuredWidth();
                        if (keyCode != 93) {
                            measuredWidth = -measuredWidth;
                        }
                        A14(measuredWidth, 0, Integer.MIN_VALUE);
                    }
                }
                if (keyCode == 122 || keyCode == 123) {
                    boolean zA1l = abstractC882949k.A1l();
                    if (keyCode != 122 ? !zA1l : zA1l) {
                        itemCount = this.A0H.getItemCount();
                    }
                    A0z(itemCount);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return A07(this).A06(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return A07(this).A05(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return A07(this).A08(iArr, iArr2, i, i2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return C07510Be.A02(A07(this), iArr, null, i, i2, i3, i4, 0);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:238:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00af  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean z;
        C4FK c4fk;
        float paddingRight;
        int paddingBottom;
        super.draw(canvas);
        ArrayList arrayList = this.A15;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((C4CK) arrayList.get(i)).A05(canvas, this.mState, this);
        }
        EdgeEffect edgeEffect = this.A09;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.A0U ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.A09;
            if (edgeEffect2 != null) {
                z = edgeEffect2.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        EdgeEffect edgeEffect3 = this.A0B;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.A0U) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.A0B;
            if (edgeEffect4 != null) {
                boolean z3 = edgeEffect4.draw(canvas);
                z |= z3;
                canvas.restoreToCount(iSave2);
            }
        }
        EdgeEffect edgeEffect5 = this.A0A;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.A0U ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.A0A;
            if (edgeEffect6 != null) {
                boolean z4 = edgeEffect6.draw(canvas);
                z |= z4;
                canvas.restoreToCount(iSave3);
            }
        }
        EdgeEffect edgeEffect7 = this.A08;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            boolean z5 = this.A0U;
            int i2 = -getWidth();
            if (z5) {
                paddingRight = i2 + getPaddingRight();
                paddingBottom = (-getHeight()) + getPaddingBottom();
            } else {
                paddingRight = i2;
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.A08;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if (z || ((c4fk = this.A0J) != null && arrayList.size() > 0 && c4fk.A0B())) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:433:0x0125, code lost:
    
        if (r10 > 0) goto L434;
     */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0052 A[PHI: r5
      0x0052: PHI (r5v3 android.view.View) = (r5v1 android.view.View), (r5v4 android.view.View) binds: [B:391:0x008d, B:375:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x012f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0137 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View focusSearch(View view, int i) {
        boolean z;
        View viewFindNextFocus;
        int i2;
        int i3;
        int i4;
        if (this.A0H == null || this.A0K == null || this.A04 > 0) {
            z = false;
        } else {
            z = true;
            if (this.A0c) {
            }
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z || (i != 2 && i != 1)) {
            viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus != null) {
                if (!viewFindNextFocus.hasFocusable()) {
                    if (getFocusedChild() == null) {
                        return super.focusSearch(view, i);
                    }
                    A0M(viewFindNextFocus, null);
                    return view;
                }
                if (viewFindNextFocus != this && viewFindNextFocus != view && A0k(viewFindNextFocus) != null) {
                    if (view != null && A0k(view) != null) {
                        Rect rect = this.A0w;
                        rect.set(0, 0, view.getWidth(), view.getHeight());
                        Rect rect2 = this.A0x;
                        rect2.set(0, 0, viewFindNextFocus.getWidth(), viewFindNextFocus.getHeight());
                        offsetDescendantRectToMyCoords(view, rect);
                        offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
                        char c = '\uffff';
                        int i5 = this.A0K.A07.getLayoutDirection() == 1 ? -1 : 1;
                        int i6 = rect.left;
                        int i7 = rect2.left;
                        if ((i6 < i7 || (i2 = rect.right) <= i7) && (i2 = rect.right) < rect2.right) {
                            i3 = 1;
                        } else {
                            int i8 = rect2.right;
                            if (i2 > i8 || i6 >= i8) {
                                i3 = -1;
                                if (i6 <= i7) {
                                }
                            }
                            i3 = 0;
                        }
                        int i9 = rect.top;
                        int i10 = rect2.top;
                        if ((i9 < i10 || (i4 = rect.bottom) <= i10) && (i4 = rect.bottom) < rect2.bottom) {
                            c = 1;
                        } else {
                            int i11 = rect2.bottom;
                            if ((i4 <= i11 && i9 < i11) || i9 <= i10) {
                                c = 0;
                            }
                        }
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 17) {
                                    if (i != 33) {
                                        if (i != 66) {
                                            if (i != 130) {
                                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Invalid direction: ", A0o(), i));
                                            }
                                        } else if (i3 > 0) {
                                            return viewFindNextFocus;
                                        }
                                    } else if (c < 0) {
                                        return viewFindNextFocus;
                                    }
                                } else if (i3 < 0) {
                                    return viewFindNextFocus;
                                }
                            } else if (c <= 0) {
                                if (c == 0) {
                                    i3 *= i5;
                                    if (i3 > 0) {
                                    }
                                }
                            }
                        } else if (c >= 0) {
                            if (c == 0) {
                                i3 *= i5;
                                if (i3 < 0) {
                                }
                            }
                        }
                    }
                    return viewFindNextFocus;
                }
            } else if (z) {
                A0p();
                if (A0k(view) != null) {
                    A0W(this);
                    viewFindNextFocus = this.A0K.A1L(view, this.A10, this.mState, i);
                    A0Z(this, false);
                    if (viewFindNextFocus != null) {
                    }
                }
                return null;
            }
        } else if (this.A0K.A1o()) {
            if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                A0p();
                if (A0k(view) != null) {
                    A0W(this);
                    this.A0K.A1L(view, this.A10, this.mState, i);
                    A0Z(this, false);
                    viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
                    if (viewFindNextFocus != null) {
                    }
                }
                return null;
            }
            if (this.A0K.A1n()) {
                if (focusFinder.findNextFocus(this, view, AnonymousClass001.A1P(this.A0K.A07.getLayoutDirection(), 1) ^ AnonymousClass001.A1P(i, 2) ? 66 : 17) == null) {
                }
            }
            viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus != null) {
            }
        }
        return super.focusSearch(view, i);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            return abstractC882949k.A1M();
        }
        throw C18O.A0W("RecyclerView has no LayoutManager", A0o());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            return abstractC882949k.A1N(getContext(), attributeSet);
        }
        throw C18O.A0W("RecyclerView has no LayoutManager", A0o());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Override // android.view.View
    public int getBaseline() {
        if (this.A0K != null) {
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        return this.A0q == null ? super.getChildDrawingOrder(i, i2) : (i - 1) - i2;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.A0U;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return A07(this).A01 != null;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.A0Z;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.A0c;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return A07(this).A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0070  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        float refreshRate;
        int iA06 = C0DX.A06(1664135630);
        super.onAttachedToWindow();
        this.A04 = 0;
        this.A0Z = true;
        this.A0X = this.A0X && !isLayoutRequested();
        C43591vq.A01(this.A10);
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            abstractC882949k.A0B = true;
            abstractC882949k.A18(this);
        }
        this.A0f = false;
        ThreadLocal threadLocal = C2Cr.A05;
        C2Cr c2Cr = (C2Cr) threadLocal.get();
        this.A0G = c2Cr;
        if (c2Cr == null) {
            this.A0G = new C2Cr();
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
                C2Cr c2Cr2 = this.A0G;
                c2Cr2.A00 = (long) (1.0E9f / refreshRate);
                threadLocal.set(c2Cr2);
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                }
                C2Cr c2Cr22 = this.A0G;
                c2Cr22.A00 = (long) (1.0E9f / refreshRate);
                threadLocal.set(c2Cr22);
            }
        }
        this.A0G.A02.add(this);
        C0DX.A0C(1527479032, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-345242235);
        super.onDetachedFromWindow();
        C4FK c4fk = this.A0J;
        if (c4fk != null) {
            c4fk.A07();
        }
        A0t();
        this.A0Z = false;
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            C43591vq c43591vq = this.A10;
            abstractC882949k.A0B = false;
            abstractC882949k.A1d(c43591vq, this);
        }
        this.A17.clear();
        removeCallbacks(this.A0Q);
        while (C51862Ro.A03.A3k() != null) {
        }
        C43591vq c43591vq2 = this.A10;
        int i = 0;
        while (true) {
            ArrayList arrayList = c43591vq2.A05;
            if (i >= arrayList.size()) {
                break;
            }
            C5GW.A01(((C44C) arrayList.get(i)).A0I);
            i++;
        }
        C4K7 c4k7 = c43591vq2.A07.A0H;
        C45241yk c45241yk = c43591vq2.A02;
        if (c45241yk != null) {
            Set set = c45241yk.A02;
            set.remove(c4k7);
            if (set.size() == 0) {
                int i2 = 0;
                while (true) {
                    SparseArray sparseArray = c45241yk.A01;
                    if (i2 >= sparseArray.size()) {
                        break;
                    }
                    ArrayList arrayList2 = ((C51812Rh) sparseArray.get(sparseArray.keyAt(i2))).A02;
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        C5GW.A01(((C44C) arrayList2.get(i3)).A0I);
                    }
                    i2++;
                }
            }
        }
        C10280Oz c10280Oz = new C10280Oz(this);
        while (c10280Oz.hasNext()) {
            ArrayList arrayList3 = C5GW.A00((View) c10280Oz.next()).A00;
            C24750yX.A0G(arrayList3, 0);
            for (int size = arrayList3.size() - 1; -1 < size; size--) {
                ((C48875NcW) ((OR9) arrayList3.get(size))).A00.A02();
            }
        }
        C2Cr c2Cr = this.A0G;
        if (c2Cr != null) {
            c2Cr.A02.remove(this);
            this.A0G = null;
        }
        C0DX.A0C(1100369750, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.A15;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C4CK) arrayList.get(i)).A04(canvas, this.mState, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0094 A[PHI: r2
      0x0094: PHI (r2v4 float) = (r2v0 float), (r2v8 float) binds: [B:130:0x0076, B:119:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        float axisValue;
        boolean z;
        if (this.A0K != null && !this.A0c && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.A0K.A1o() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.A0K.A1n()) {
                    axisValue = motionEvent.getAxisValue(10);
                    z = false;
                    i = 0;
                } else {
                    i = 0;
                    axisValue = 0.0f;
                    z = false;
                }
                int i2 = (int) (f * this.A01);
                int i3 = (int) (axisValue * this.A00);
                if (z) {
                    A0K(motionEvent, this, i3, i2);
                } else {
                    OverScroller overScroller = this.mViewFlinger.A01;
                    A15(i3 + (overScroller.getFinalX() - overScroller.getCurrX()), i2 + (overScroller.getFinalY() - overScroller.getCurrY()), Integer.MIN_VALUE, true);
                }
                if (i != 0 && !z) {
                    this.A0C.A03(motionEvent, i);
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    i = 26;
                    axisValue = motionEvent.getAxisValue(26);
                    if (this.A0K.A1o()) {
                        f = -axisValue;
                    } else {
                        if (!this.A0K.A1n()) {
                        }
                        z = this.A0e;
                    }
                    axisValue = 0.0f;
                    z = this.A0e;
                }
                int i22 = (int) (f * this.A01);
                int i32 = (int) (axisValue * this.A00);
                if (z) {
                }
                if (i != 0) {
                    this.A0C.A03(motionEvent, i);
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.A0c) {
            this.A0M = null;
            if (A0b(motionEvent)) {
                A0A();
                return true;
            }
            AbstractC882949k abstractC882949k = this.A0K;
            if (abstractC882949k != null) {
                boolean zA1n = abstractC882949k.A1n();
                boolean zA1o = this.A0K.A1o();
                VelocityTracker velocityTrackerObtain = this.A07;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.A07 = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.A0s) {
                        this.A0s = false;
                    }
                    this.A0o = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.A0m = x;
                    this.A0h = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.A0n = y;
                    this.A0i = y;
                    EdgeEffect edgeEffect = this.A09;
                    if (edgeEffect == null || AbstractC94824cH.A00(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        AbstractC94824cH.A01(this.A09, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.A0A;
                    if (edgeEffect2 != null && AbstractC94824cH.A00(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        AbstractC94824cH.A01(this.A0A, 0.0f, motionEvent.getY() / getHeight());
                        z = true;
                    }
                    EdgeEffect edgeEffect3 = this.A0B;
                    if (edgeEffect3 != null && AbstractC94824cH.A00(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        AbstractC94824cH.A01(this.A0B, 0.0f, motionEvent.getX() / getWidth());
                        z = true;
                    }
                    EdgeEffect edgeEffect4 = this.A08;
                    if (edgeEffect4 == null || AbstractC94824cH.A00(edgeEffect4) == 0.0f || canScrollVertically(1)) {
                        if (z || this.A05 == 2) {
                        }
                        int[] iArr = this.A1D;
                        iArr[1] = 0;
                        iArr[0] = 0;
                        A0H(0);
                    } else {
                        AbstractC94824cH.A01(this.A08, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    A0y(1);
                    A07(this).A03(1);
                    int[] iArr2 = this.A1D;
                    iArr2[1] = 0;
                    iArr2[0] = 0;
                    A0H(0);
                } else if (actionMasked == 1) {
                    this.A07.clear();
                    A07(this).A03(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.A0o);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", AbstractC10760Rg.A0i("Error processing scroll; pointer index for id ", " not found. Did any MotionEvents get skipped?", this.A0o));
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.A05 != 1) {
                        int i = x2 - this.A0h;
                        int i2 = y2 - this.A0i;
                        if (!zA1n || Math.abs(i) <= this.A06) {
                            z2 = false;
                        } else {
                            this.A0m = x2;
                            z2 = true;
                        }
                        if (zA1o && Math.abs(i2) > this.A06) {
                            this.A0n = y2;
                        } else if (z2) {
                        }
                        A0y(1);
                    }
                } else if (actionMasked == 3) {
                    A0A();
                } else if (actionMasked == 5) {
                    this.A0o = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.A0m = x3;
                    this.A0h = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.A0n = y3;
                    this.A0i = y3;
                } else if (actionMasked == 6) {
                    A0J(motionEvent);
                }
                if (this.A05 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C0T6.A01("RV OnLayout", -1536457112);
        A0B();
        C0T6.A00(146841883);
        this.A0X = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null) {
            A11(i, i2);
            return;
        }
        boolean z = false;
        if (!abstractC882949k.A1k()) {
            if (this.A0Y) {
                abstractC882949k.A10(this.A10, this.mState, i, i2);
                return;
            }
            if (this.A0T) {
                A0W(this);
                this.A04++;
                A0F();
                A1N(true);
                C43651vw c43651vw = this.mState;
                if (c43651vw.A0A) {
                    c43651vw.A08 = true;
                } else {
                    this.A0D.A08();
                    this.mState.A08 = false;
                }
                this.A0T = false;
                A0Z(this, false);
            } else if (this.mState.A0A) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            C4K7 c4k7 = this.A0H;
            if (c4k7 != null) {
                this.mState.A03 = c4k7.getItemCount();
            } else {
                this.mState.A03 = 0;
            }
            A0W(this);
            this.A0K.A10(this.A10, this.mState, i, i2);
            A0Z(this, false);
            this.mState.A08 = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.A0K.A10(this.A10, this.mState, i, i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z = true;
        }
        this.A0t = z;
        if (z || this.A0H == null) {
            return;
        }
        if (this.mState.A04 == 1) {
            A0C();
        }
        this.A0K.A0k(i, i2);
        this.mState.A09 = true;
        A0D();
        this.A0K.A0l(i, i2);
        AbstractC882949k abstractC882949k2 = this.A0K;
        if ((abstractC882949k2 instanceof LinearLayoutManager) && abstractC882949k2.A01 != 1073741824 && abstractC882949k2.A04 != 1073741824) {
            int iA0V = abstractC882949k2.A0V();
            int i3 = 0;
            while (true) {
                if (i3 >= iA0V) {
                    break;
                }
                ViewGroup.LayoutParams layoutParams = abstractC882949k2.A0g(i3).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    this.A0K.A0k(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                    this.mState.A09 = true;
                    A0D();
                    this.A0K.A0l(i, i2);
                    break;
                }
                i3++;
            }
        }
        this.A0l = getMeasuredWidth();
        this.A0k = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (this.A04 > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.A0O = savedState;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableA1K;
        Parcelable.Creator creator = SavedState.CREATOR;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.A0O;
        if (savedState2 != null) {
            parcelableA1K = savedState2.A00;
        } else {
            AbstractC882949k abstractC882949k = this.A0K;
            parcelableA1K = abstractC882949k != null ? abstractC882949k.A1K() : null;
        }
        savedState.A00 = parcelableA1K;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(2130805072);
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            this.A08 = null;
            this.A0B = null;
            this.A0A = null;
            this.A09 = null;
        }
        C0DX.A0C(-1566694734, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:405:0x0104 A[PHI: r9
      0x0104: PHI (r9v8 int) = (r9v3 int), (r9v12 int) binds: [B:399:0x00f6, B:404:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0112 A[PHI: r8
      0x0112: PHI (r8v12 int) = (r8v11 int), (r8v15 int) binds: [B:438:0x019d, B:410:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x019d A[PHI: r8
      0x019d: PHI (r8v11 int) = (r8v6 int), (r8v15 int) binds: [B:406:0x0105, B:410:0x0110] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean zA0b;
        int i2;
        int iA05 = C0DX.A05(-1118027992);
        if (!this.A0c && !this.A0s) {
            InterfaceC88834Ce interfaceC88834Ce = this.A0M;
            if (interfaceC88834Ce == null) {
                zA0b = motionEvent.getAction() == 0 ? false : A0b(motionEvent);
            } else {
                interfaceC88834Ce.Cab(motionEvent, this);
                int action = motionEvent.getAction();
                zA0b = true;
                if (action == 3 || action == 1) {
                    this.A0M = null;
                }
            }
            if (zA0b) {
                A0A();
                i2 = 799432304;
            } else {
                AbstractC882949k abstractC882949k = this.A0K;
                if (abstractC882949k == null) {
                    i = -1339912934;
                } else {
                    boolean zA1n = abstractC882949k.A1n();
                    boolean zA1o = this.A0K.A1o();
                    if (this.A07 == null) {
                        this.A07 = VelocityTracker.obtain();
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionMasked == 0) {
                        int[] iArr = this.A1D;
                        iArr[1] = 0;
                        iArr[0] = 0;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    int[] iArr2 = this.A1D;
                    motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                    if (actionMasked == 0) {
                        this.A0o = motionEvent.getPointerId(0);
                        int x = (int) (motionEvent.getX() + 0.5f);
                        this.A0m = x;
                        this.A0h = x;
                        int y = (int) (motionEvent.getY() + 0.5f);
                        this.A0n = y;
                        this.A0i = y;
                        A0H(0);
                    } else if (actionMasked == 1) {
                        this.A07.addMovement(motionEventObtain);
                        this.A07.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, this.A1B);
                        float f = zA1n ? -this.A07.getXVelocity(this.A0o) : 0.0f;
                        float f2 = zA1o ? -this.A07.getYVelocity(this.A0o) : 0.0f;
                        if ((f == 0.0f && f2 == 0.0f) || !A1Q((int) f, (int) f2)) {
                            A0y(0);
                        }
                        VelocityTracker velocityTracker = this.A07;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                        A07(this).A03(0);
                        A0G();
                        motionEventObtain.recycle();
                        i2 = -1566780113;
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.A0o);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", AbstractC10760Rg.A0i("Error processing scroll; pointer index for id ", " not found. Did any MotionEvents get skipped?", this.A0o));
                            i = -1010126193;
                        } else {
                            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax = this.A0m - x2;
                            int iMax2 = this.A0n - y2;
                            if (this.A05 != 1) {
                                if (zA1n) {
                                    int i3 = this.A06;
                                    iMax = iMax > 0 ? Math.max(0, iMax - i3) : Math.min(0, iMax + i3);
                                    boolean z = iMax != 0;
                                    if (zA1o) {
                                        int i4 = this.A06;
                                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i4) : Math.min(0, iMax2 + i4);
                                        if (iMax2 != 0) {
                                            A0y(1);
                                        } else if (z) {
                                        }
                                    }
                                }
                            }
                            if (this.A05 == 1) {
                                int[] iArr3 = this.A1A;
                                iArr3[0] = 0;
                                iArr3[1] = 0;
                                int iA02 = iMax - A02(iMax, motionEvent.getY());
                                int iA03 = iMax2 - A03(iMax2, motionEvent.getX());
                                int i5 = zA1n ? iA02 : 0;
                                int i6 = zA1o ? iA03 : 0;
                                int[] iArr4 = this.A1E;
                                if (A07(this).A08(iArr3, iArr4, i5, i6, 0)) {
                                    iA02 -= iArr3[0];
                                    iA03 -= iArr3[1];
                                    iArr2[0] = iArr2[0] + iArr4[0];
                                    iArr2[1] = iArr2[1] + iArr4[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                this.A0m = x2 - iArr4[0];
                                this.A0n = y2 - iArr4[1];
                                if (A0c(motionEvent, zA1n ? iA02 : 0, zA1o ? iA03 : 0, 0)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                C2Cr c2Cr = this.A0G;
                                if (c2Cr != null && (iA02 != 0 || iA03 != 0)) {
                                    c2Cr.A01(this, iA02, iA03);
                                }
                            }
                        }
                    } else if (actionMasked == 3) {
                        A0A();
                    } else if (actionMasked == 5) {
                        this.A0o = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.A0m = x3;
                        this.A0h = x3;
                        int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.A0n = y3;
                        this.A0i = y3;
                    } else if (actionMasked == 6) {
                        A0J(motionEvent);
                    }
                    this.A07.addMovement(motionEventObtain);
                    motionEventObtain.recycle();
                    i2 = -1566780113;
                }
            }
            C0DX.A0B(i2, iA05);
            return true;
        }
        i = 525944476;
        C0DX.A0B(i, iA05);
        return false;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        C44C c44cA08 = A08(view);
        if (c44cA08 != null) {
            int i = c44cA08.A00;
            if ((i & 256) != 0) {
                c44cA08.A00 = i & (-257);
            } else if (!c44cA08.A09()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sbA0k.append(c44cA08);
                throw AnonymousClass001.A0M(A0o(), sbA0k);
            }
        }
        view.clearAnimation();
        A18(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        C4O7 c4o7 = this.A0K.A06;
        if ((c4o7 == null || !c4o7.A05) && this.A04 <= 0 && view2 != null) {
            A0M(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.A0K.A13(rect, view, this, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.A16;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC88834Ce) arrayList.get(i)).CPg(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.A0j != 0 || this.A0c) {
            this.A0d = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.A0c) {
            return;
        }
        boolean zA1n = abstractC882949k.A1n();
        boolean zA1o = this.A0K.A1o();
        if (zA1n || zA1o) {
            if (!zA1n) {
                i = 0;
            }
            if (!zA1o) {
                i2 = 0;
            }
            A0c(null, i, i2, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int contentChangeTypes;
        if (this.A04 <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
            return;
        }
        int i = 0;
        if (accessibilityEvent != null && (contentChangeTypes = accessibilityEvent.getContentChangeTypes()) != 0) {
            i = contentChangeTypes;
        }
        this.A03 |= i;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.A0U) {
            this.A08 = null;
            this.A0B = null;
            this.A0A = null;
            this.A09 = null;
        }
        this.A0U = z;
        super.setClipToPadding(z);
        if (this.A0X) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw AnonymousClass001.A0L("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        A07(this).A04(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return A07(this).A07(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        A07(this).A03(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.A0c) {
            if (this.A04 > 0 || this.A02 > 0) {
                A1M("Do not suppressLayout in layout or scroll");
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.A0c = true;
                this.A0s = true;
                A0t();
                return;
            }
            this.A0c = false;
            if (this.A0d && this.A0K != null && this.A0H != null) {
                requestLayout();
            }
            this.A0d = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC882949k abstractC882949k = this.A0K;
        if (abstractC882949k != null) {
            return abstractC882949k.A1O(layoutParams);
        }
        throw C18O.A0W("RecyclerView has no LayoutManager", A0o());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:210|(1:212)(9:214|(1:216)|251|217|(1:219)(1:221)|220|249|222|226)|213|251|217|(0)(0)|220|249|222|226) */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0225, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0226, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0227, code lost:
    
        r5 = r6.getConstructor(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0238, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0239, code lost:
    
        r2.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x024b, code lost:
    
        throw new java.lang.IllegalStateException(p000X.AbstractC10760Rg.A0k(r16.getPositionDescription(), ": Error creating LayoutManager ", r3), r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01fa A[Catch: ClassCastException -> 0x024c, IllegalAccessException -> 0x025d, InstantiationException -> 0x026e, InvocationTargetException -> 0x027d, ClassNotFoundException -> 0x028c, TryCatch #4 {ClassCastException -> 0x024c, ClassNotFoundException -> 0x028c, IllegalAccessException -> 0x025d, InstantiationException -> 0x026e, InvocationTargetException -> 0x027d, blocks: (B:217:0x01f4, B:219:0x01fa, B:220:0x0202, B:222:0x0212, B:226:0x022b, B:225:0x0227, B:228:0x0239, B:229:0x024b, B:221:0x020d), top: B:251:0x01f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x020d A[Catch: ClassCastException -> 0x024c, IllegalAccessException -> 0x025d, InstantiationException -> 0x026e, InvocationTargetException -> 0x027d, ClassNotFoundException -> 0x028c, TRY_LEAVE, TryCatch #4 {ClassCastException -> 0x024c, ClassNotFoundException -> 0x028c, IllegalAccessException -> 0x025d, InstantiationException -> 0x026e, InvocationTargetException -> 0x027d, blocks: (B:217:0x01f4, B:219:0x01fa, B:220:0x0202, B:222:0x0212, B:226:0x022b, B:225:0x0227, B:228:0x0239, B:229:0x024b, B:221:0x020d), top: B:251:0x01f4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException, NoSuchMethodException, SecurityException {
        StringBuilder sbA0k;
        ClassLoader classLoader;
        super(context, attributeSet, i);
        this.A11 = new AbstractC872343z() { // from class: X.1vp
            public C43581vp() {
            }

            private void A00() {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A0Y && recyclerView.A0Z) {
                    recyclerView.postOnAnimation(recyclerView.A14);
                } else {
                    recyclerView.A0T = true;
                    recyclerView.requestLayout();
                }
            }

            @Override // p000X.AbstractC872343z
            public void A02() {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                    recyclerView.A1M(null);
                }
                recyclerView.mState.A0C = true;
                recyclerView.A1O(true);
                if (recyclerView.A0D.A04.size() <= 0) {
                    recyclerView.requestLayout();
                }
            }

            @Override // p000X.AbstractC872343z
            public void A03(int i2, int i3) {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                    recyclerView.A1M(null);
                }
                C43711w2 c43711w2 = recyclerView.A0D;
                if (i2 != i3) {
                    ArrayList arrayList = c43711w2.A04;
                    arrayList.add(c43711w2.Bn2(null, 8, i2, i3));
                    c43711w2.A00 |= 8;
                    if (arrayList.size() == 1) {
                        A00();
                    }
                }
            }

            @Override // p000X.AbstractC872343z
            public void A04(int i2, int i3) {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                    recyclerView.A1M(null);
                }
                C43711w2 c43711w2 = recyclerView.A0D;
                if (i3 >= 1) {
                    ArrayList arrayList = c43711w2.A04;
                    arrayList.add(c43711w2.Bn2(null, 2, i2, i3));
                    c43711w2.A00 |= 2;
                    if (arrayList.size() == 1) {
                        A00();
                    }
                }
            }

            @Override // p000X.AbstractC872343z
            public void A05(int i2, int i3) {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                    recyclerView.A1M(null);
                }
                C43711w2 c43711w2 = recyclerView.A0D;
                if (i3 >= 1) {
                    ArrayList arrayList = c43711w2.A04;
                    arrayList.add(c43711w2.Bn2(null, 1, i2, i3));
                    c43711w2.A00 |= 1;
                    if (arrayList.size() == 1) {
                        A00();
                    }
                }
            }

            @Override // p000X.AbstractC872343z
            public void A06(int i2, int i3, Object obj) {
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A04 > 0 || recyclerView.A02 > 0) {
                    recyclerView.A1M(null);
                }
                C43711w2 c43711w2 = recyclerView.A0D;
                if (i3 >= 1) {
                    ArrayList arrayList = c43711w2.A04;
                    arrayList.add(c43711w2.Bn2(obj, 4, i2, i3));
                    c43711w2.A00 |= 4;
                    if (arrayList.size() == 1) {
                        A00();
                    }
                }
            }
        };
        this.A10 = new C43591vq(this);
        this.A13 = new C43601vr();
        this.A14 = new Runnable() { // from class: X.1vs
            public static final String __redex_internal_original_name = "RecyclerView$1";

            public RunnableC43611vs() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = this.A00;
                if (!recyclerView.A0X || recyclerView.isLayoutRequested()) {
                    return;
                }
                if (!recyclerView.A0Z) {
                    recyclerView.requestLayout();
                } else if (recyclerView.A0c) {
                    recyclerView.A0d = true;
                } else {
                    recyclerView.A0p();
                }
            }
        };
        this.A0w = new Rect();
        this.A0x = new Rect();
        this.A0y = new RectF();
        this.A18 = new ArrayList();
        this.A15 = new ArrayList();
        this.A16 = new ArrayList();
        this.A0j = 0;
        this.A0V = false;
        this.A0W = false;
        this.A04 = 0;
        this.A02 = 0;
        this.A0I = A1H;
        this.A0J = new C43621vt();
        this.A05 = 0;
        this.A0o = -1;
        this.A00 = Float.MIN_VALUE;
        this.A01 = Float.MIN_VALUE;
        this.A0g = true;
        this.mViewFlinger = new RunnableC43631vu(this);
        this.A0F = new C43641vv();
        this.mState = new C43651vw();
        this.A0a = false;
        this.A0b = false;
        this.A0r = new C43661vx(this);
        this.A0f = false;
        this.A19 = new int[2];
        this.A1E = new int[2];
        this.A1D = new int[2];
        this.A1A = new int[2];
        this.A17 = new ArrayList();
        this.A0Q = new Runnable() { // from class: X.1vy
            public static final String __redex_internal_original_name = "RecyclerView$2";

            public RunnableC43671vy() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = this.A00;
                C4FK c4fk = recyclerView.A0J;
                if (c4fk != null) {
                    c4fk.A08();
                }
                recyclerView.A0f = false;
            }
        };
        this.A0l = 0;
        this.A0k = 0;
        this.A12 = new C43681vz(this);
        C43691w0 c43691w0 = new C0KK() { // from class: X.1w0
            public C43691w0() {
            }

            @Override // p000X.C0KK
            public float BBo() {
                float f;
                RecyclerView recyclerView = this.A00;
                if (recyclerView.A0K.A1o()) {
                    f = recyclerView.A01;
                } else {
                    if (!recyclerView.A0K.A1n()) {
                        return 0.0f;
                    }
                    f = recyclerView.A00;
                }
                return -f;
            }

            /* JADX WARN: Code restructure failed: missing block: B:33:0x000d, code lost:
            
                if (r2 == 0) goto L34;
             */
            @Override // p000X.C0KK
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean DC0(float f) {
                int i2;
                int i3;
                RecyclerView recyclerView = this.A00;
                if (!recyclerView.A0K.A1o()) {
                    if (recyclerView.A0K.A1n()) {
                        i2 = (int) f;
                        i3 = 0;
                        if (i2 == 0) {
                            return false;
                        }
                        recyclerView.A0t();
                        return RecyclerView.A0f(recyclerView, i2, i3, 0, Integer.MAX_VALUE);
                    }
                    return false;
                }
                i3 = (int) f;
                i2 = 0;
            }

            @Override // p000X.C0KK
            public void DDG() {
                this.A00.A0t();
            }
        };
        this.A1C = c43691w0;
        Context context2 = getContext();
        this.A0C = new C07520Bf(context2, c43691w0);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.A06 = viewConfiguration.getScaledTouchSlop();
        this.A00 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.A01 = viewConfiguration.getScaledVerticalScrollFactor();
        this.A0v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A1B = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A0u = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.A0J.A04 = this.A0r;
        this.A0D = new C43711w2(new C43701w1(this));
        this.A0E = new C1w5(new C43731w4(this));
        if (getImportantForAutofill() == 0) {
            setImportantForAutofill(8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.A0z = (AccessibilityManager) context2.getSystemService("accessibility");
        C43751w7 c43751w7 = new C43751w7(this);
        this.A0P = c43751w7;
        C0AH.A0B(this, c43751w7);
        int[] iArr = C1w9.A00;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        }
        this.A0U = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            A0I(typedArrayObtainStyledAttributes.getDrawable(7), typedArrayObtainStyledAttributes.getDrawable(5), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.A0e = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                try {
                    if (strTrim.charAt(0) == '.') {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(context.getPackageName());
                    } else {
                        if (!strTrim.contains(".")) {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(RecyclerView.class.getPackage().getName());
                            sbA0k.append('.');
                        }
                        if (!isInEditMode()) {
                            classLoader = getClass().getClassLoader();
                        } else {
                            classLoader = context.getClassLoader();
                        }
                        Class<? extends U> clsAsSubclass = Class.forName(strTrim, false, classLoader).asSubclass(AbstractC882949k.class);
                        Constructor constructor = clsAsSubclass.getConstructor(A1I);
                        Object[] objArr = {context, attributeSet, Integer.valueOf(i), 0};
                        constructor.setAccessible(true);
                        A1G((AbstractC882949k) constructor.newInstance(objArr));
                    }
                    if (!isInEditMode()) {
                    }
                    Class<? extends U> clsAsSubclass2 = Class.forName(strTrim, false, classLoader).asSubclass(AbstractC882949k.class);
                    Constructor constructor2 = clsAsSubclass2.getConstructor(A1I);
                    Object[] objArr2 = {context, attributeSet, Integer.valueOf(i), 0};
                    constructor2.setAccessible(true);
                    A1G((AbstractC882949k) constructor2.newInstance(objArr2));
                } catch (ClassCastException e) {
                    throw new IllegalStateException(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", strTrim), e);
                } catch (ClassNotFoundException e2) {
                    throw new IllegalStateException(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", strTrim), e2);
                } catch (IllegalAccessException e3) {
                    throw new IllegalStateException(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", strTrim), e3);
                } catch (InstantiationException e4) {
                    throw new IllegalStateException(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strTrim), e4);
                } catch (InvocationTargetException e5) {
                    throw new IllegalStateException(AbstractC10760Rg.A0k(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", strTrim), e5);
                }
                strTrim = AnonymousClass001.A0e(strTrim, sbA0k);
            }
        }
        int[] iArr2 = A1J;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        C0AH.A07(context, typedArrayObtainStyledAttributes2, attributeSet, this, iArr2, i, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b0be4, true);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040b3d);
    }
}

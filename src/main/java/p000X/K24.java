package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.facebook.media.attachment.Kaleidoscope;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class K24 implements InterfaceC44546KyS {
    public static Method A0N;
    public static Method A0O;
    public int A01;
    public int A02;
    public Context A04;
    public Rect A05;
    public View A06;
    public AdapterView.OnItemClickListener A07;
    public ListAdapter A08;
    public PopupWindow A09;
    public C37335Ho0 A0A;
    public Runnable A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public DataSetObserver A0G;
    public final Handler A0I;
    public int A03 = -2;
    public int A00 = 0;
    public final KQS A0K = new KQS(this);
    public final K0T A0M = new K0T(this);
    public final K1D A0J = new K1D(this);
    public final KQR A0L = new KQR(this);
    public final Rect A0H = AbstractC36435HSq.A0Y();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                A0N = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                A0O = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public K24(Context context, AttributeSet attributeSet, int i, int i2) {
        this.A04 = context;
        this.A0I = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A0E, i, i2);
        this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.A02 = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.A0C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C37338Ho6 c37338Ho6 = new C37338Ho6(context, attributeSet, i, i2);
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, AbstractC1072351x.A0I, i, i2);
        TypedArray typedArray = c1072451yA0b.A02;
        if (typedArray.hasValue(2)) {
            c37338Ho6.setOverlapAnchor(typedArray.getBoolean(2, false));
        }
        c37338Ho6.setBackgroundDrawable(c1072451yA0b.A01(0));
        typedArray.recycle();
        this.A09 = c37338Ho6;
        c37338Ho6.setInputMethodMode(1);
    }

    public void A01(int i) {
        Drawable background = this.A09.getBackground();
        if (background == null) {
            this.A03 = i;
            return;
        }
        Rect rect = this.A0H;
        background.getPadding(rect);
        this.A03 = rect.left + rect.right + i;
    }

    public Drawable Aao() {
        return this.A09.getBackground();
    }

    public int Arp() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44546KyS
    public C37335Ho0 AwL() {
        return this.A0A;
    }

    public int BN4() {
        if (this.A0C) {
            return this.A02;
        }
        return 0;
    }

    @Override // p000X.InterfaceC44546KyS
    public boolean BbF() {
        return this.A09.isShowing();
    }

    public void Cw0(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.A0G;
        if (dataSetObserver == null) {
            this.A0G = new C37040HhZ(this);
        } else {
            ListAdapter listAdapter2 = this.A08;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.A08 = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.A0G);
        }
        C37335Ho0 c37335Ho0 = this.A0A;
        if (c37335Ho0 != null) {
            c37335Ho0.setAdapter(this.A08);
        }
    }

    public void Cwb(Drawable drawable) {
        this.A09.setBackgroundDrawable(drawable);
    }

    public void Czn(int i) {
        this.A01 = i;
    }

    public void D66(int i) {
        this.A02 = i;
        this.A0C = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0181 A[PHI: r7
      0x0181: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:107:0x0097, B:109:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC44546KyS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D9M() {
        PopupWindow popupWindow;
        int paddingTop;
        int i;
        C37335Ho0 c37335Ho0;
        C37335Ho0 c37335Ho02;
        int i2 = Integer.MIN_VALUE;
        if (this.A0A == null) {
            Context context = this.A04;
            this.A0B = new KQQ(this);
            boolean z = !this.A0D;
            if (this instanceof C37390HpS) {
                C37390HpS c37390HpS = (C37390HpS) this;
                C37384HpK c37384HpK = new C37384HpK(context, z);
                if (1 == AbstractC165617oR.A0A(context).getLayoutDirection()) {
                    c37384HpK.A00 = 21;
                    c37384HpK.A01 = 22;
                } else {
                    c37384HpK.A00 = 22;
                    c37384HpK.A01 = 21;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37384HpK.A02 = c37390HpS;
                c37335Ho02 = c37384HpK;
            } else {
                c37335Ho02 = new C37335Ho0(context, z);
            }
            this.A0A = c37335Ho02;
            c37335Ho02.setAdapter(this.A08);
            this.A0A.setOnItemClickListener(this.A07);
            this.A0A.setFocusable(true);
            this.A0A.setFocusableInTouchMode(true);
            this.A0A.setOnItemSelectedListener(new K1L(this, 0));
            this.A0A.setOnScrollListener(this.A0J);
            C37335Ho0 c37335Ho03 = this.A0A;
            paddingTop = 0;
            popupWindow = this.A09;
            popupWindow.setContentView(c37335Ho03);
        } else {
            popupWindow = this.A09;
            popupWindow.getContentView();
            paddingTop = 0;
        }
        Drawable background = popupWindow.getBackground();
        Rect rect = this.A0H;
        if (background != null) {
            background.getPadding(rect);
            int i3 = rect.top;
            i = i3 + rect.bottom;
            if (!this.A0C) {
                this.A02 = -i3;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = popupWindow.getMaxAvailableHeight(this.A06, this.A02, popupWindow.getInputMethodMode() == 2);
        int i4 = this.A03;
        if (i4 != -2) {
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
            if (i4 == -1) {
                i4 = C18O.A08(this.A04).widthPixels - (rect.left + rect.right);
            }
        }
        int iA00 = this.A0A.A00(View.MeasureSpec.makeMeasureSpec(i4, i2), maxAvailableHeight);
        if (iA00 > 0) {
            paddingTop += i + this.A0A.getPaddingTop() + this.A0A.getPaddingBottom();
        }
        int i5 = iA00 + paddingTop;
        popupWindow.getInputMethodMode();
        popupWindow.setWindowLayoutType(1002);
        if (popupWindow.isShowing()) {
            if (this.A06.isAttachedToWindow()) {
                int width = this.A03;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.A06.getWidth();
                }
                popupWindow.setOutsideTouchable(true);
                View view = this.A06;
                int i6 = this.A01;
                int i7 = this.A02;
                if (width < 0) {
                    width = -1;
                }
                if (i5 < 0) {
                    i5 = -1;
                }
                popupWindow.update(view, i6, i7, width, i5);
                return;
            }
            return;
        }
        int width2 = this.A03;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.A06.getWidth();
        }
        popupWindow.setWidth(width2);
        popupWindow.setHeight(i5);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 <= 28) {
            Method method = A0N;
            if (method != null) {
                try {
                    method.invoke(popupWindow, true);
                } catch (Exception unused) {
                }
            }
        } else {
            AbstractC40998JaV.A01(popupWindow);
        }
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(this.A0M);
        if (this.A0F) {
            popupWindow.setOverlapAnchor(this.A0E);
        }
        if (i8 <= 28) {
            Method method2 = A0O;
            if (method2 != null) {
                try {
                    method2.invoke(popupWindow, this.A05);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            AbstractC40998JaV.A00(this.A05, popupWindow);
        }
        popupWindow.showAsDropDown(this.A06, this.A01, this.A02, this.A00);
        this.A0A.setSelection(-1);
        if ((!this.A0D || this.A0A.isInTouchMode()) && (c37335Ho0 = this.A0A) != null) {
            c37335Ho0.A08 = true;
            c37335Ho0.requestLayout();
        }
        if (this.A0D) {
            return;
        }
        this.A0I.post(this.A0L);
    }

    @Override // p000X.InterfaceC44546KyS
    public void dismiss() {
        PopupWindow popupWindow = this.A09;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.A0A = null;
        this.A0I.removeCallbacks(this.A0K);
    }
}

package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AbstractC1072351x;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36436HSr;
import p000X.AbstractViewOnTouchListenerC42257K0o;
import p000X.C0DX;
import p000X.C37385HpL;
import p000X.C41566Jji;
import p000X.HZO;
import p000X.InterfaceC44199Ksh;
import p000X.InterfaceC44407KwB;
import p000X.InterfaceC44408KwC;
import p000X.K2Q;

/* loaded from: classes8.dex */
public class ActionMenuItemView extends HZO implements View.OnClickListener, InterfaceC44407KwB, InterfaceC44408KwC {
    public int A00;
    public Drawable A01;
    public InterfaceC44199Ksh A02;
    public K2Q A03;
    public C41566Jji A04;
    public CharSequence A05;
    public int A06;
    public int A07;
    public AbstractViewOnTouchListenerC42257K0o A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        Configuration configurationA0A = AbstractC165617oR.A0A(getContext());
        if (configurationA0A.screenWidthDp < 480) {
            z = configurationA0A.orientation == 2;
        }
        this.A09 = z;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1072351x.A02, i, 0);
        this.A06 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.A00 = AbstractC36436HSr.A05(resources.getDisplayMetrics().density, 32.0f);
        setOnClickListener(this);
        this.A07 = -1;
        setSaveEnabled(false);
    }

    private void A00() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.A05);
        if (this.A01 != null && ((this.A03.A0A & 4) != 4 || !this.A09)) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.A05 : null);
        CharSequence contentDescription = this.A03.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z3 ? null : this.A03.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.A03.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            setTooltipText(z3 ? null : this.A03.getTitle());
        } else {
            setTooltipText(tooltipText);
        }
    }

    @Override // p000X.InterfaceC44407KwB
    public K2Q Aud() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44407KwB
    public void BTx(K2Q k2q) {
        this.A03 = k2q;
        Drawable icon = k2q.getIcon();
        this.A01 = icon;
        if (icon != null) {
            int intrinsicWidth = icon.getIntrinsicWidth();
            int intrinsicHeight = icon.getIntrinsicHeight();
            int i = this.A00;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            icon.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(icon, null, null, null);
        A00();
        this.A05 = k2q.getTitleCondensed();
        A00();
        setId(k2q.getItemId());
        setVisibility(AbstractC165627oS.A01(k2q.isVisible() ? 1 : 0));
        setEnabled(k2q.isEnabled());
        if (k2q.hasSubMenu() && this.A08 == null) {
            this.A08 = new C37385HpL(this);
        }
    }

    @Override // p000X.InterfaceC44408KwC
    public boolean Bl4() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p000X.InterfaceC44408KwC
    public boolean Bl5() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.A03.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-1268696158);
        InterfaceC44199Ksh interfaceC44199Ksh = this.A02;
        if (interfaceC44199Ksh != null) {
            interfaceC44199Ksh.BUq(this.A03);
        }
        C0DX.A0B(-1262562698, iA05);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0017  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onConfigurationChanged(Configuration configuration) {
        boolean z;
        super.onConfigurationChanged(configuration);
        Configuration configurationA0A = AbstractC165617oR.A0A(getContext());
        if (configurationA0A.screenWidthDp < 480) {
            z = configurationA0A.orientation == 2;
        }
        this.A09 = z;
        A00();
    }

    @Override // p000X.HZO, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iMin;
        int i3;
        int i4;
        int iA06 = C0DX.A06(1845867706);
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i4 = this.A07) >= 0) {
            super.setPadding(i4, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i3 = this.A06;
            iMin = Math.min(size, i3);
        } else {
            iMin = this.A06;
            i3 = iMin;
        }
        if (mode != 1073741824 && i3 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), i2);
        }
        if (!z && this.A01 != null) {
            super.setPadding((getMeasuredWidth() - AbstractC22355AkG.A01(this.A01)) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        C0DX.A0C(1295482007, iA06);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC42257K0o abstractViewOnTouchListenerC42257K0o;
        int iA05 = C0DX.A05(1971064676);
        if (this.A03.hasSubMenu() && (abstractViewOnTouchListenerC42257K0o = this.A08) != null && abstractViewOnTouchListenerC42257K0o.onTouch(this, motionEvent)) {
            C0DX.A0B(-1481508837, iA05);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-543317402, iA05);
        return zOnTouchEvent;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.A07 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

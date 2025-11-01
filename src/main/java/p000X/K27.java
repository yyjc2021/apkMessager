package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class K27 implements InterfaceC44595KzF {
    public int A00;
    public int A01;
    public Drawable A02;
    public Drawable A03;
    public Drawable A04;
    public Drawable A05;
    public View A06;
    public Window.Callback A07;
    public K23 A08;
    public Toolbar A09;
    public CharSequence A0A;
    public CharSequence A0B;
    public CharSequence A0C;
    public boolean A0D;
    public boolean A0E;

    public K27(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.A00 = 0;
        this.A09 = toolbar;
        CharSequence charSequence = toolbar.A0N;
        this.A0C = charSequence;
        this.A0B = toolbar.A0M;
        this.A0E = AnonymousClass001.A1S(charSequence);
        this.A05 = toolbar.A0E();
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(toolbar.getContext(), null, AbstractC1072351x.A00, R.attr._name_removed__res_0x7f040016, 0);
        this.A02 = c1072451yA0b.A01(15);
        if (z) {
            TypedArray typedArray = c1072451yA0b.A02;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                D5Z(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.A0B = text2;
                if ((this.A01 & 8) != 0) {
                    this.A09.A0R(text2);
                }
            }
            Drawable drawableA01 = c1072451yA0b.A01(20);
            if (drawableA01 != null) {
                this.A04 = drawableA01;
                A00();
            }
            Drawable drawableA012 = c1072451yA0b.A01(17);
            if (drawableA012 != null) {
                this.A03 = drawableA012;
                A00();
            }
            if (this.A05 == null && (drawable = this.A02) != null) {
                D1h(drawable);
            }
            CyW(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                Cy6(ECH.A06(this.A09).inflate(resourceId, (ViewGroup) this.A09, false));
                CyW(this.A01 | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = this.A09.getLayoutParams();
                layoutParams.height = layoutDimension;
                this.A09.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                Toolbar toolbar2 = this.A09;
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                JX8 jx8 = toolbar2.A0I;
                if (jx8 == null) {
                    jx8 = new JX8();
                    toolbar2.A0I = jx8;
                }
                jx8.A00(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Toolbar toolbar3 = this.A09;
                Context context = toolbar3.getContext();
                toolbar3.A04 = resourceId2;
                TextView textView = toolbar3.A0D;
                if (textView != null) {
                    textView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Toolbar toolbar4 = this.A09;
                Context context2 = toolbar4.getContext();
                toolbar4.A03 = resourceId3;
                TextView textView2 = toolbar4.A0C;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                Toolbar toolbar5 = this.A09;
                if (toolbar5.A02 != resourceId4) {
                    toolbar5.A02 = resourceId4;
                    toolbar5.A05 = new ContextThemeWrapper(toolbar5.getContext(), resourceId4);
                }
            }
        } else {
            Toolbar toolbar6 = this.A09;
            int i = 11;
            if (toolbar6.A0E() != null) {
                i = 15;
                this.A02 = toolbar6.A0E();
            }
            this.A01 = i;
        }
        c1072451yA0b.A02.recycle();
        if (2132017725 != this.A00) {
            this.A00 = 2132017725;
            ImageButton imageButton = this.A09.A0A;
            if (TextUtils.isEmpty(imageButton != null ? imageButton.getContentDescription() : null)) {
                D1g(this.A00);
            }
        }
        ImageButton imageButton2 = this.A09.A0A;
        this.A0A = imageButton2 != null ? imageButton2.getContentDescription() : null;
        this.A09.A0P(new K0A(this));
    }

    private void A00() {
        Drawable drawable;
        int i = this.A01;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.A04) == null) {
            drawable = this.A03;
        }
        this.A09.A0N(drawable);
    }

    @Override // p000X.InterfaceC44595KzF
    public void AOo() {
        K23 k23;
        ActionMenuView actionMenuView = this.A09.A0H;
        if (actionMenuView == null || (k23 = actionMenuView.A07) == null) {
            return;
        }
        k23.A01();
        C37371Hou c37371Hou = k23.A08;
        if (c37371Hou != null) {
            c37371Hou.A01();
        }
    }

    @Override // p000X.InterfaceC44595KzF
    public void Cy6(View view) {
        View view2 = this.A06;
        if (view2 != null && (this.A01 & 16) != 0) {
            this.A09.removeView(view2);
        }
        this.A06 = view;
        if (view == null || (this.A01 & 16) == 0) {
            return;
        }
        this.A09.addView(view);
    }

    @Override // p000X.InterfaceC44595KzF
    public void CyW(int i) {
        View view;
        CharSequence charSequence;
        Drawable drawable;
        int i2 = this.A01 ^ i;
        this.A01 = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    boolean zIsEmpty = TextUtils.isEmpty(this.A0A);
                    Toolbar toolbar = this.A09;
                    if (zIsEmpty) {
                        toolbar.A0K(this.A00);
                    } else {
                        toolbar.A0Q(this.A0A);
                    }
                }
                int i3 = this.A01 & 4;
                Toolbar toolbar2 = this.A09;
                if (i3 != 0) {
                    drawable = this.A05;
                    if (drawable == null) {
                        drawable = this.A02;
                    }
                } else {
                    drawable = null;
                }
                toolbar2.A0O(drawable);
            }
            if ((i2 & 3) != 0) {
                A00();
            }
            if ((i2 & 8) != 0) {
                int i4 = i & 8;
                Toolbar toolbar3 = this.A09;
                if (i4 != 0) {
                    toolbar3.A0S(this.A0C);
                    charSequence = this.A0B;
                } else {
                    charSequence = null;
                    toolbar3.A0S(null);
                }
                toolbar3.A0R(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.A06) == null) {
                return;
            }
            int i5 = i & 16;
            Toolbar toolbar4 = this.A09;
            if (i5 != 0) {
                toolbar4.addView(view);
            } else {
                toolbar4.removeView(view);
            }
        }
    }

    @Override // p000X.InterfaceC44595KzF
    public void D1g(int i) {
        String string = i == 0 ? null : this.A09.getContext().getString(i);
        this.A0A = string;
        if ((this.A01 & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(string);
            Toolbar toolbar = this.A09;
            if (zIsEmpty) {
                toolbar.A0K(this.A00);
            } else {
                toolbar.A0Q(this.A0A);
            }
        }
    }

    @Override // p000X.InterfaceC44595KzF
    public void D1h(Drawable drawable) {
        this.A05 = drawable;
        int i = this.A01 & 4;
        Toolbar toolbar = this.A09;
        Drawable drawable2 = null;
        if (i != 0) {
            drawable2 = drawable;
            if (drawable == null) {
                drawable2 = this.A02;
            }
        }
        toolbar.A0O(drawable2);
    }

    @Override // p000X.InterfaceC44595KzF
    public void D5Z(CharSequence charSequence) {
        this.A0E = true;
        this.A0C = charSequence;
        if ((this.A01 & 8) != 0) {
            Toolbar toolbar = this.A09;
            toolbar.A0S(charSequence);
            if (this.A0E) {
                C0AH.A0F(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000X.InterfaceC44595KzF
    public void D6r(CharSequence charSequence) {
        if (this.A0E) {
            return;
        }
        this.A0C = charSequence;
        if ((this.A01 & 8) != 0) {
            Toolbar toolbar = this.A09;
            toolbar.A0S(charSequence);
            if (this.A0E) {
                C0AH.A0F(toolbar.getRootView(), charSequence);
            }
        }
    }
}

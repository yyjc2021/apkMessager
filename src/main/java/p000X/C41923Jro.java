package p000X;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.fbui.widget.contentview.ContentView;

/* renamed from: X.Jro */
/* loaded from: classes8.dex */
public final class C41923Jro {
    public int A00;
    public int A01;
    public View A04;
    public final /* synthetic */ ContentView A06;
    public C50122Iq A05 = new C50122Iq();
    public Layout A03 = null;
    public int A02 = 0;

    public C41923Jro(ContentView contentView) {
        this.A06 = contentView;
    }

    public static int A00(C41923Jro c41923Jro) {
        return A01(c41923Jro).intValue();
    }

    public static Integer A01(C41923Jro c41923Jro) {
        return c41923Jro.A04 != null ? C0RG.A00 : c41923Jro.A05 != null ? C0RG.A01 : C0RG.A0C;
    }

    public int A02() {
        Layout layout;
        int iA00 = A00(this);
        if (iA00 == 0) {
            if (this.A04.getVisibility() != 8) {
                return this.A04.getMeasuredHeight();
            }
            return 0;
        }
        if (iA00 != 1 || this.A02 == 8 || (layout = this.A03) == null) {
            return 0;
        }
        return layout.getHeight();
    }

    public int A03() {
        if (A01(this) != C0RG.A00) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A04);
        return marginLayoutParamsA0i.topMargin + marginLayoutParamsA0i.bottomMargin;
    }

    public int A04() {
        int iA00 = A00(this);
        if (iA00 == 0) {
            return this.A04.getMeasuredWidth();
        }
        if (iA00 != 1) {
            return 0;
        }
        return JCA.A00(this.A03);
    }

    public CharSequence A05() {
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 == 1) {
                return this.A05.A06.A0I;
            }
            return null;
        }
        View view = this.A04;
        if (view instanceof TextView) {
            return ((TextView) view).getText();
        }
        return null;
    }

    public void A06(int i) {
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 == 1) {
                C50122Iq c50122Iq = this.A05;
                c50122Iq.A0I(i == 1);
                c50122Iq.A08(i);
                return;
            }
            return;
        }
        View view = this.A04;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setSingleLine(i == 1);
            textView.setMaxLines(i);
        }
    }

    public void A07(int i) {
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 == 1) {
                AbstractC41011Jai.A00(this.A06.getContext(), this.A05, i);
                return;
            }
            return;
        }
        View view = this.A04;
        if (view instanceof TextView) {
            ((TextView) view).setTextAppearance(view.getContext(), i);
        }
    }

    public void A08(int i, int i2) {
        Layout layoutA00;
        int iA00 = A00(this);
        if (iA00 == 0) {
            if (this.A04.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A04);
                this.A06.measureChildWithMargins(this.A04, i, marginLayoutParamsA0i.rightMargin + marginLayoutParamsA0i.leftMargin, i2, marginLayoutParamsA0i.topMargin + marginLayoutParamsA0i.bottomMargin);
                return;
            }
            return;
        }
        if (iA00 == 1) {
            if (this.A02 != 8) {
                C50122Iq c50122Iq = this.A05;
                int size = View.MeasureSpec.getSize(i);
                c50122Iq.A0B(size, size <= 0 ? 0 : 1);
                layoutA00 = this.A05.A00();
            } else {
                layoutA00 = null;
            }
            this.A03 = layoutA00;
        }
    }

    public void A09(int i, int i2, int i3) {
        int i4;
        int i5;
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 != 1 || this.A02 == 8) {
                return;
            }
            if (this.A06.getLayoutDirection() != 0) {
                i = i3 - A04();
            }
            this.A00 = i;
            this.A01 = i2;
            return;
        }
        if (this.A04.getVisibility() != 8) {
            View view = this.A04;
            boolean zA1O = AnonymousClass001.A1O(this.A06.getLayoutDirection());
            C37245Hlf c37245Hlf = (C37245Hlf) view.getLayoutParams();
            int i6 = c37245Hlf.A00;
            if (i6 < 0) {
                i6 = 8388611;
            }
            int i7 = i6 & 7;
            int marginStart = c37245Hlf.getMarginStart();
            int marginEnd = c37245Hlf.getMarginEnd();
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (!zA1O) {
                if (i7 != 5) {
                    i5 = i3 - marginStart;
                    if (i7 == 1) {
                        i += AbstractC36437HSs.A06(i3 - i, marginStart, measuredWidth, marginEnd);
                    }
                    i4 = i5 - measuredWidth;
                }
                i4 = i + marginEnd;
            } else if (i7 == 5) {
                i5 = i3 - marginEnd;
                i4 = i5 - measuredWidth;
            } else {
                if (i7 == 1) {
                    i += AbstractC36437HSs.A06(i3 - i, marginStart, measuredWidth, marginEnd);
                }
                i4 = i + marginStart;
            }
            AbstractC36436HSr.A0t(measuredWidth, i4, measuredHeight, i2, view);
        }
    }

    public void A0A(Canvas canvas) {
        if (A01(this) == C0RG.A01 && this.A02 == 0 && this.A03 != null) {
            canvas.translate(this.A00, this.A01);
            this.A03.draw(canvas);
            canvas.translate(-this.A00, -this.A01);
        }
    }

    public void A0B(CharSequence charSequence) {
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 == 1) {
                this.A05.A0G(charSequence);
            }
        } else {
            View view = this.A04;
            if (view instanceof TextView) {
                ((TextView) view).setText(charSequence);
            }
        }
    }

    public boolean A0C() {
        int iA00 = A00(this);
        if (iA00 != 0) {
            if (iA00 == 1) {
                return !TextUtils.isEmpty(A05());
            }
        } else if (!(this.A04 instanceof TextView) || !TextUtils.isEmpty(A05())) {
            return true;
        }
        return false;
    }
}

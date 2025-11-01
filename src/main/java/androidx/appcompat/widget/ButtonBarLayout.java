package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import p000X.AbstractC1072351x;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.C0AH;

/* loaded from: classes8.dex */
public class ButtonBarLayout extends LinearLayout {
    public boolean A00;
    public int A01;
    public boolean A02;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = -1;
        int[] iArr = AbstractC1072351x.A0A;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0AH.A07(context, typedArrayObtainStyledAttributes, attributeSet, this, iArr, 0, 0);
        this.A02 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            A00(this.A02);
        }
    }

    private void A00(boolean z) {
        if (this.A00 != z) {
            if (!z || this.A02) {
                this.A00 = z;
                setOrientation(z ? 1 : 0);
                setGravity(z ? 8388613 : 80);
                View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b14fc);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:36:0x008e BREAK  A[LOOP:0: B:24:0x0047->B:44:0x00a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int iA06;
        boolean z;
        int i3;
        int childCount;
        int size = View.MeasureSpec.getSize(i);
        boolean z2 = this.A02;
        int iA0G = 0;
        if (z2) {
            if (size > this.A01 && this.A00) {
                A00(false);
            }
            this.A01 = size;
        }
        if (this.A00 || View.MeasureSpec.getMode(i) != 1073741824) {
            iA06 = i;
            z = false;
        } else {
            iA06 = AbstractC36436HSr.A06(size);
            z = true;
        }
        super.onMeasure(iA06, i2);
        if (!z2 || this.A00 || (getMeasuredWidthAndState() & (-16777216)) != 16777216) {
            if (z) {
            }
            i3 = 0;
            childCount = getChildCount();
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                if (AbstractC36437HSs.A0I(this, i3) != 0) {
                    i3++;
                } else if (i3 >= 0) {
                    View childAt = getChildAt(i3);
                    iA0G = AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(childAt), getPaddingTop() + childAt.getMeasuredHeight());
                    if (this.A00) {
                        int i4 = i3 + 1;
                        int childCount2 = getChildCount();
                        while (true) {
                            if (i4 >= childCount2) {
                                break;
                            }
                            if (AbstractC36437HSs.A0I(this, i4) != 0) {
                                i4++;
                            } else if (i4 >= 0) {
                                iA0G += getChildAt(i4).getPaddingTop() + ((int) (AbstractC36437HSs.A0X(this).density * 16.0f));
                            }
                        }
                    } else {
                        iA0G += getPaddingBottom();
                    }
                }
            }
            if (getMinimumHeight() == iA0G) {
                setMinimumHeight(iA0G);
                if (i2 == 0) {
                    super.onMeasure(i, i2);
                    return;
                }
                return;
            }
            return;
        }
        A00(true);
        super.onMeasure(i, i2);
        i3 = 0;
        childCount = getChildCount();
        while (true) {
            if (i3 >= childCount) {
            }
            i3++;
        }
        if (getMinimumHeight() == iA0G) {
        }
    }
}

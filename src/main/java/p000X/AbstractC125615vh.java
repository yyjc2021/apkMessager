package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.facebook.resources.compat.RedexResourcesCompat;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.5vh */
/* loaded from: classes4.dex */
public abstract class AbstractC125615vh extends View {
    public int A00;
    public Context A01;
    public InterfaceC93144Ya A02;
    public String A03;
    public HashMap A04;
    public int[] A05;
    public String A06;

    public static int A00(AbstractC125615vh abstractC125615vh, ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = abstractC125615vh.A01.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = constraintLayout.getChildAt(i);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public static void A01(AbstractC125615vh abstractC125615vh, int i) {
        if (i != abstractC125615vh.getId()) {
            int i2 = abstractC125615vh.A00 + 1;
            int[] iArrCopyOf = abstractC125615vh.A05;
            int length = iArrCopyOf.length;
            if (i2 > length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, length * 2);
                abstractC125615vh.A05 = iArrCopyOf;
            }
            int i3 = abstractC125615vh.A00;
            iArrCopyOf[i3] = i;
            abstractC125615vh.A00 = i3 + 1;
        }
    }

    @NeverInline
    public static void A02(AbstractC125615vh abstractC125615vh, String str) {
        abstractC125615vh.A03 = str;
        if (str == null) {
            return;
        }
        int i = 0;
        abstractC125615vh.A00 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                abstractC125615vh.A03(str.substring(i));
                return;
            } else {
                abstractC125615vh.A03(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0052 A[EXC_TOP_SPLITTER, PHI: r2
      0x0052: PHI (r2v1 int) = (r2v0 int), (r2v7 int), (r2v0 int) binds: [B:71:0x004d, B:68:0x0048, B:56:0x0026] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(String str) throws IllegalAccessException, IllegalArgumentException {
        HashMap map;
        if (str == null || str.length() == 0 || this.A01 == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int identifier = 0;
        if (isInEditMode()) {
            if (constraintLayout == null) {
                try {
                    identifier = C7TW.class.getField(strTrim).getInt(null);
                } catch (Exception unused) {
                }
                if (identifier == 0) {
                    Context context = this.A01;
                    identifier = RedexResourcesCompat.getIdentifier(context.getResources(), strTrim, "id", context.getPackageName());
                    if (identifier == 0) {
                        Log.w("ConstraintHelper", AbstractC10760Rg.A0k("Could not find id of \"", strTrim, "\""));
                        return;
                    }
                }
            } else {
                Object obj = (strTrim == null || (map = constraintLayout.A0D) == null || !map.containsKey(strTrim)) ? null : constraintLayout.A0D.get(strTrim);
                if (!(obj instanceof Integer) || (identifier = AnonymousClass001.A01(obj)) == 0) {
                    identifier = A00(this, constraintLayout, strTrim);
                    if (identifier == 0) {
                    }
                }
            }
        } else if (constraintLayout != null) {
        }
        this.A04.put(Integer.valueOf(identifier), strTrim);
        A01(this, identifier);
    }

    private void A04(String str) {
        if (str == null || str.length() == 0 || this.A01 == null) {
            return;
        }
        String strTrim = str.trim();
        ViewGroup viewGroup = getParent() instanceof ConstraintLayout ? (ViewGroup) getParent() : null;
        if (viewGroup == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof C125605vf) && strTrim.equals(((C125605vf) layoutParams).A0y)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", AbstractC10760Rg.A0k("to use ConstraintTag view ", AnonymousClass001.A0X(childAt), " must have an ID"));
                } else {
                    A01(this, childAt.getId());
                }
            }
        }
    }

    private void A05(String str) {
        this.A06 = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.A00 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                A04(str.substring(i));
                return;
            } else {
                A04(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void A06() {
        if (this instanceof Group) {
            C91044Mv c91044Mv = ((C125605vf) getLayoutParams()).A0x;
            c91044Mv.A0F(0);
            c91044Mv.A0E(0);
        }
    }

    public void A07() {
        if (this.A02 != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof C125605vf) {
                ((C125605vf) layoutParams).A0x = (C91044Mv) this.A02;
            }
        }
    }

    public void A08(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC84433wA.A01);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.A03 = string;
                    A02(this, string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.A06 = string2;
                    A05(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void A09(C91044Mv c91044Mv, boolean z) {
    }

    public void A0A(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.A00; i++) {
            View view = (View) constraintLayout.A06.get(this.A05[i]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void A0B(ConstraintLayout constraintLayout) {
        if (this instanceof Group) {
            A0A(constraintLayout);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1786512111);
        super.onAttachedToWindow();
        String str = this.A03;
        if (str != null) {
            A02(this, str);
        }
        String str2 = this.A06;
        if (str2 != null) {
            A05(str2);
        }
        C0DX.A0C(-239184327, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.A03 == null) {
            A01(this, i);
        }
    }
}

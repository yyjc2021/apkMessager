package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Z5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Z5 {
    public InterfaceC163307kE A00;
    public InterfaceC163307kE A01;
    public InterfaceC163307kE A02;
    public InterfaceC163307kE A03;
    public C7ND A04;
    public C7ND A05;
    public C7ND A06;
    public C7ND A07;
    public C5Z9 A08;
    public C5Z9 A09;
    public C5Z9 A0A;
    public C5Z9 A0B;

    public C5Z5(C5Z7 c5z7) {
        this.A06 = c5z7.A06;
        this.A07 = c5z7.A07;
        this.A05 = c5z7.A05;
        this.A04 = c5z7.A04;
        this.A02 = c5z7.A02;
        this.A03 = c5z7.A03;
        this.A01 = c5z7.A01;
        this.A00 = c5z7.A00;
        this.A0B = c5z7.A0B;
        this.A0A = c5z7.A0A;
        this.A08 = c5z7.A08;
        this.A09 = c5z7.A09;
    }

    public static InterfaceC163307kE A00(TypedArray typedArray, InterfaceC163307kE interfaceC163307kE, int i) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return interfaceC163307kE;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new C5Z6(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        if (i2 != 6) {
            return interfaceC163307kE;
        }
        float fraction = typedValuePeekValue.getFraction(1.0f, 1.0f);
        C125995wP c125995wP = new C125995wP();
        c125995wP.A00 = fraction;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c125995wP;
    }

    public static C7ND A01(int i) {
        if (i != 0 && i == 1) {
            return new C7MQ();
        }
        return new C5Z8();
    }

    public static C5Z7 A02(Context context, AttributeSet attributeSet, int i, int i2) {
        C5Z6 c5z6 = new C5Z6(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A0F, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return A03(context, c5z6, resourceId, resourceId2);
    }

    public static C5Z7 A03(Context context, InterfaceC163307kE interfaceC163307kE, int i, int i2) throws Resources.NotFoundException {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C5Z3.A0K);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            InterfaceC163307kE interfaceC163307kEA00 = A00(typedArrayObtainStyledAttributes, interfaceC163307kE, 5);
            InterfaceC163307kE interfaceC163307kEA002 = A00(typedArrayObtainStyledAttributes, interfaceC163307kEA00, 8);
            InterfaceC163307kE interfaceC163307kEA003 = A00(typedArrayObtainStyledAttributes, interfaceC163307kEA00, 9);
            InterfaceC163307kE interfaceC163307kEA004 = A00(typedArrayObtainStyledAttributes, interfaceC163307kEA00, 7);
            InterfaceC163307kE interfaceC163307kEA005 = A00(typedArrayObtainStyledAttributes, interfaceC163307kEA00, 6);
            C5Z7 c5z7 = new C5Z7();
            c5z7.A06 = A01(i4);
            c5z7.A02 = interfaceC163307kEA002;
            c5z7.A07 = A01(i5);
            c5z7.A03 = interfaceC163307kEA003;
            c5z7.A05 = A01(i6);
            c5z7.A01 = interfaceC163307kEA004;
            c5z7.A04 = A01(i7);
            c5z7.A00 = interfaceC163307kEA005;
            return c5z7;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04(RectF rectF) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.A09.getClass().equals(C5Z9.class) && this.A0A.getClass().equals(C5Z9.class) && this.A0B.getClass().equals(C5Z9.class)) {
            z = true;
            if (!this.A08.getClass().equals(C5Z9.class)) {
            }
        } else {
            z = false;
        }
        float fAgi = this.A02.Agi(rectF);
        if (this.A03.Agi(rectF) == fAgi && this.A00.Agi(rectF) == fAgi) {
            z2 = true;
            if (this.A01.Agi(rectF) != fAgi) {
            }
        } else {
            z2 = false;
        }
        if ((this.A07 instanceof C5Z8) && (this.A06 instanceof C5Z8) && (this.A05 instanceof C5Z8)) {
            z3 = true;
            if (!(this.A04 instanceof C5Z8)) {
            }
        } else {
            z3 = false;
        }
        return z && z2 && z3;
    }

    public C5Z5() {
        this.A06 = new C5Z8();
        this.A07 = new C5Z8();
        this.A05 = new C5Z8();
        this.A04 = new C5Z8();
        this.A02 = new C5Z6(0.0f);
        this.A03 = new C5Z6(0.0f);
        this.A01 = new C5Z6(0.0f);
        this.A00 = new C5Z6(0.0f);
        this.A0B = new C5Z9();
        this.A0A = new C5Z9();
        this.A08 = new C5Z9();
        this.A09 = new C5Z9();
    }
}

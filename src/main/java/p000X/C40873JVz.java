package p000X;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.JVz */
/* loaded from: classes8.dex */
public final class C40873JVz {
    public final C40112J1b A00;
    public final TextView A01;

    public C40873JVz(TextView textView) {
        this.A01 = textView;
        C40112J1b c40112J1b = new C40112J1b();
        C37428HqT c37428HqT = new C37428HqT();
        C37429HqU c37429HqU = new C37429HqU();
        c37429HqU.A00 = textView;
        c37429HqU.A02 = true;
        C42126Jy7 c42126Jy7 = new C42126Jy7();
        c42126Jy7.A00 = textView;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37429HqU.A01 = c42126Jy7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37428HqT.A00 = c37429HqU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c40112J1b.A00 = c37428HqT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c40112J1b;
    }

    public void A00(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.getContext().obtainStyledAttributes(attributeSet, AbstractC1072351x.A08, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            this.A00.A00.A02(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}

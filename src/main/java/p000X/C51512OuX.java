package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* renamed from: X.OuX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51512OuX extends AbstractC53780Qb1 implements InterfaceC55522Rjn {
    public String A00;

    @Override // p000X.AbstractC53780Qb1
    public void A03(Context context, AttributeSet attributeSet) {
        C18O.A1K(context, 0, attributeSet);
        super.A03(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, QD6.A00);
        C24750yX.A0C(typedArrayObtainAttributes);
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.A00 = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // p000X.AbstractC53780Qb1
    public boolean equals(Object obj) {
        return this == obj || (obj != null && (obj instanceof C51512OuX) && super.equals(obj) && C24750yX.areEqual(this.A00, ((C51512OuX) obj).A00));
    }

    @Override // p000X.AbstractC53780Qb1
    public int hashCode() {
        return (super.hashCode() * 31) + C18P.A06(this.A00);
    }
}

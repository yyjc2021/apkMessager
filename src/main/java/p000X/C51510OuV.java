package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.OuV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51510OuV extends AbstractC53780Qb1 {
    public String A00;

    @Override // p000X.AbstractC53780Qb1
    public void A03(Context context, AttributeSet attributeSet) {
        C18O.A1K(context, 0, attributeSet);
        super.A03(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, QD6.A01);
        C24750yX.A0C(typedArrayObtainAttributes);
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.A00 = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // p000X.AbstractC53780Qb1
    public boolean equals(Object obj) {
        return this == obj || (obj != null && (obj instanceof C51510OuV) && super.equals(obj) && C24750yX.areEqual(this.A00, ((C51510OuV) obj).A00));
    }

    @Override // p000X.AbstractC53780Qb1
    public int hashCode() {
        return (super.hashCode() * 31) + C18P.A06(this.A00);
    }

    @Override // p000X.AbstractC53780Qb1
    public String toString() {
        String string = super.toString();
        String str = this.A00;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        String strA0k = AbstractC10760Rg.A0k(string, " class=", str);
        C24750yX.A0C(strA0k);
        return strA0k;
    }
}

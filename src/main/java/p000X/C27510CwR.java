package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* renamed from: X.CwR */
/* loaded from: classes6.dex */
public final class C27510CwR {
    public final Context A00 = C18N.A0D();
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, new C187728sQ(this, 0));

    public final ArrayList A00(int i) throws Resources.NotFoundException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        TypedArray typedArrayObtainTypedArray = this.A00.getResources().obtainTypedArray(i);
        C24750yX.A0C(typedArrayObtainTypedArray);
        int length = typedArrayObtainTypedArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Drawable drawable = typedArrayObtainTypedArray.getDrawable(i2);
            if (drawable != null) {
                arrayListA0t.add(drawable);
            }
        }
        typedArrayObtainTypedArray.recycle();
        return arrayListA0t;
    }
}

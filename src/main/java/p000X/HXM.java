package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public abstract class HXM {
    public static Drawable A00(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    public static InterfaceC84623wX A01(TypedArray typedArray, int i) {
        switch (typedArray.getInt(i, -2)) {
            case -1:
                return null;
            case 0:
                return InterfaceC84623wX.A09;
            case 1:
                return InterfaceC84623wX.A07;
            case 2:
                return InterfaceC84623wX.A05;
            case 3:
                return InterfaceC84623wX.A06;
            case 4:
                return InterfaceC84623wX.A00;
            case 5:
                return InterfaceC84623wX.A02;
            case 6:
                return InterfaceC84623wX.A01;
            case 7:
                return InterfaceC84623wX.A0B;
            case 8:
                return InterfaceC84623wX.A04;
            default:
                throw AnonymousClass001.A0T("XML attribute not specified!");
        }
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;

/* renamed from: X.9uy */
/* loaded from: classes5.dex */
public final class C208409uy {
    public final boolean A00(Context context) {
        EnumC78313kS enumC78313kS;
        Activity activityA00 = C0A0.A00(context);
        AbstractC93754aD.A13(context);
        if (activityA00 == null) {
            return true;
        }
        String[] strArr = Build.VERSION.SDK_INT > 30 ? new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA", AnonymousClass000.A00(41)} : new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"};
        L77 l77 = (L77) C272118f.A01(65777);
        C271818c c271818cA00 = C271818c.A00(148105);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = strArr.length;
        int i = 0;
        do {
            String str = strArr[i];
            if (!l77.A08(str)) {
                if (!l77.A07(str)) {
                    c271818cA00.get();
                    C24750yX.A0G(str, 2);
                    int iHashCode = str.hashCode();
                    if (iHashCode != -5573545) {
                        if (iHashCode != 463403621) {
                            if (iHashCode == 1831139720 && str.equals("android.permission.RECORD_AUDIO")) {
                                enumC78313kS = EnumC78313kS.A0P;
                                AbstractC78323kT.A00(enumC78313kS, null, "", "", null);
                            }
                        } else if (str.equals("android.permission.CAMERA")) {
                            enumC78313kS = EnumC78313kS.A0O;
                            AbstractC78323kT.A00(enumC78313kS, null, "", "", null);
                        }
                    } else if (str.equals(AnonymousClass000.A00(41))) {
                        enumC78313kS = EnumC78313kS.A0Q;
                        AbstractC78323kT.A00(enumC78313kS, null, "", "", null);
                    }
                }
                if (l77.A05(activityA00, str)) {
                    arrayListA0t.add(str);
                }
            }
            i++;
        } while (i < length);
        return (arrayListA0t.isEmpty() || (arrayListA0t.size() == 1 && arrayListA0t.contains("android.permission.CAMERA"))) ? false : true;
    }
}

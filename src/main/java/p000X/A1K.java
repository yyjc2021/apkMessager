package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class A1K {
    public static final A1K A00 = new A1K();

    public final C1920993o A00(Context context, WindowLayoutInfo windowLayoutInfo) throws Exception {
        C40821qR c40821qRAHK;
        C208859wD c208859wD;
        C208849wC c208849wC;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c40821qRAHK = C40791qO.A00.A03(context);
        } else {
            if (i < 29 || !(context instanceof Activity)) {
                throw AnonymousClass001.A0q("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            c40821qRAHK = C40791qO.A00.AHK((Activity) context);
        }
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        C24750yX.A0C(displayFeatures);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                if (foldingFeature == null) {
                    C24750yX.A0L(foldingFeature, AbstractC93724aA.A00(241));
                    throw C0RU.createAndThrow();
                }
                FoldingFeature foldingFeature2 = foldingFeature;
                C24750yX.A0G(foldingFeature2, 1);
                int type = foldingFeature2.getType();
                if (type == 1) {
                    c208859wD = C208859wD.A01;
                } else if (type == 2) {
                    c208859wD = C208859wD.A02;
                }
                int state = foldingFeature2.getState();
                if (state == 1) {
                    c208849wC = C208849wC.A01;
                } else if (state == 2) {
                    c208849wC = C208849wC.A02;
                }
                Rect bounds = foldingFeature2.getBounds();
                C24750yX.A0C(bounds);
                C40811qQ c40811qQ = new C40811qQ(bounds);
                Rect rectA00 = c40821qRAHK.A00();
                int i2 = c40811qQ.A00 - c40811qQ.A03;
                if (i2 != 0 || c40811qQ.A02 - c40811qQ.A01 != 0) {
                    int i3 = c40811qQ.A02 - c40811qQ.A01;
                    if (i3 == rectA00.width() || i2 == rectA00.height()) {
                        if (i3 >= rectA00.width() || i2 >= rectA00.height()) {
                            if (i3 != rectA00.width() || i2 != rectA00.height()) {
                                Rect bounds2 = foldingFeature2.getBounds();
                                C24750yX.A0C(bounds2);
                                arrayListA0t.add(new C21101A8i(new C40811qQ(bounds2), c208849wC, c208859wD));
                            }
                        }
                    }
                }
            }
        }
        return new C1920993o(arrayListA0t);
    }
}

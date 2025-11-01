package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.List;

/* renamed from: X.RwF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56115RwF extends InterfaceC163437kS {
    static void A00(Matrix matrix, Path path, List list, int i) {
        path.addPath(((InterfaceC56115RwF) list.get(i)).B4p(), matrix);
    }

    Path B4p();
}

package p000X;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Qgw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53831Qgw {
    public static final C53992Qki A01 = new C53992Qki(1280, 720);
    public static final C53992Qki A00 = new C53992Qki(1920, 1080);

    public static List A00(C53992Qki c53992Qki, List list) {
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            C53992Qki c53992Qki2 = (C53992Qki) list.get(i);
            int i2 = c53992Qki2.A02;
            int i3 = c53992Qki.A02;
            if ((i2 <= i3 && c53992Qki2.A01 <= c53992Qki.A01) || (c53992Qki2.A02 <= c53992Qki.A01 && c53992Qki2.A01 <= i3)) {
                arrayListA0u.add(c53992Qki2);
            }
        }
        return Collections.unmodifiableList(arrayListA0u);
    }

    public static List A01(Size[] sizeArr) {
        int length;
        if (sizeArr == null || (length = sizeArr.length) == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        int i = 0;
        do {
            arrayListA0u.add(new C53992Qki(sizeArr[i].getWidth(), sizeArr[i].getHeight()));
            i++;
        } while (i < length);
        return Collections.unmodifiableList(arrayListA0u);
    }
}

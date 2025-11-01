package p000X;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.607, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass607 {
    public final List A00 = new ArrayList();

    public void A00(Path path) {
        List list = this.A00;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C60D c60d = (C60D) list.get(size);
            if (c60d != null && !c60d.A05) {
                AbstractC111935Mk.A03(path, ((C127705zx) c60d.A02).A0D() / 100.0f, ((C127705zx) c60d.A00).A0D() / 100.0f, ((C127705zx) c60d.A01).A0D() / 360.0f);
            }
        }
    }
}

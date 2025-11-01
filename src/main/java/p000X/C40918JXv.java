package p000X;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;

/* renamed from: X.JXv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40918JXv {
    public boolean A00;
    public final Bitmap A01;
    public final /* synthetic */ JSM A02;

    public C40918JXv(Bitmap bitmap, JSM jsm) {
        C24750yX.A0G(bitmap, 2);
        this.A02 = jsm;
        this.A01 = bitmap;
    }

    public Bitmap A00() {
        if (this.A00) {
            throw AnonymousClass001.A0P("Bitmap is already released to pool");
        }
        return this.A01;
    }

    public void A01() {
        if (this.A00) {
            return;
        }
        JSM jsm = this.A02;
        String strA0A = AbstractC10760Rg.A0A(',', A00().getWidth(), A00().getHeight());
        if (jsm.A02) {
            A00().recycle();
        } else {
            Map map = jsm.A01;
            List listA0t = (List) map.get(strA0A);
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                map.put(strA0A, listA0t);
            }
            listA0t.add(A00());
        }
        this.A00 = true;
    }
}

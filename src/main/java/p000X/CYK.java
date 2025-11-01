package p000X;

import android.graphics.Bitmap;
import java.util.List;

/* loaded from: classes6.dex */
public final class CYK {
    public int A00;
    public Bitmap A01;
    public List A02;

    public final boolean A00() {
        List list = this.A02;
        return !list.isEmpty() && this.A00 < list.size() - 1;
    }

    public final boolean A01() {
        return !this.A02.isEmpty() && this.A00 >= 0;
    }
}

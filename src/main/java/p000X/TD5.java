package p000X;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public final class TD5 {
    public final int A00;
    public final Rect A01;
    public final C57146Sgy A02;
    public final SUO A03;

    public TD5(C57146Sgy c57146Sgy, SUO suo) {
        this.A03 = suo;
        this.A02 = c57146Sgy;
        Rect rect = new Rect(0, 0, (int) c57146Sgy.A01.AuM(), (int) c57146Sgy.A01.AuL());
        rect.offset((-rect.width()) / 2, (-rect.height()) / 2);
        this.A01 = rect;
        this.A00 = Math.max(rect.width(), rect.height());
    }
}

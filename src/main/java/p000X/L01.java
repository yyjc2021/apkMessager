package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;

/* loaded from: classes8.dex */
public interface L01 {
    static void A00(L01 l01, C37347HoQ c37347HoQ) {
        if (l01.BbF()) {
            return;
        }
        c37347HoQ.A05.D9N(c37347HoQ.getTextDirection(), c37347HoQ.getTextAlignment());
    }

    Drawable Aao();

    CharSequence Arl();

    int Arp();

    int BN4();

    boolean BbF();

    void Cw0(ListAdapter listAdapter);

    void Cwb(Drawable drawable);

    void Czn(int i);

    void Czo(int i);

    void D3f(CharSequence charSequence);

    void D66(int i);

    void D9N(int i, int i2);

    void dismiss();
}

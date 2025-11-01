package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Movie;
import java.util.List;

/* renamed from: X.QPn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53581QPn {
    public int A00;
    public Movie A01;
    public C2D2 A02;
    public List A03;

    public C2D2 A00() {
        Movie movie = this.A01;
        List list = this.A03;
        if (movie == null || list == null) {
            return null;
        }
        int size = list.size();
        int i = this.A00;
        if (size <= i) {
            return null;
        }
        C52600Pq7 c52600Pq7 = (C52600Pq7) list.get(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c52600Pq7.A03, c52600Pq7.A01, Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
        bitmapCreateBitmap.eraseColor(0);
        movie.draw(canvasA0S, 0.0f, 0.0f);
        return C2D2.A00(C2D2.A05, C54392R3s.A00, bitmapCreateBitmap);
    }

    public void A01(int i) {
        Movie movie = this.A01;
        List list = this.A03;
        if (movie == null || list == null || list.size() <= i) {
            return;
        }
        this.A00 = i;
        movie.setTime(((C52600Pq7) list.get(i)).A02);
    }
}

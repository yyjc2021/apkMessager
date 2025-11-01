package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KDP implements InterfaceC44300KuL {
    public final Context A00 = C18N.A0D();

    @Override // p000X.InterfaceC44300KuL
    public C2D2 AM2(C4KU c4ku, List list, int i) {
        C24750yX.A0G(c4ku, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC36439HSu.A1X(arrayListA0t, it);
        }
        if (arrayListA0t.size() <= 1) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C2D2 c2d2 = (C2D2) it2.next();
                if (c2d2.A09() instanceof C2D5) {
                    C18960nH.A0O("GridGroupTileCreator", "Only one CloseableBitmap found in a CloseableImage list of size %d", AnonymousClass001.A1Z(list.size()));
                    return c2d2;
                }
            }
            C18960nH.A0O("GridGroupTileCreator", "No CloseableBitmap found in a CloseableImage list of size %d", AnonymousClass001.A1Z(list.size()));
            return null;
        }
        if (arrayListA0t.size() > 3) {
            C18960nH.A0O("GridGroupTileCreator", "%d images were supplied to create the thread tile for a group. Only 3 are needed.", AnonymousClass001.A1Z(arrayListA0t.size()));
        }
        C2D2 c2d2A03 = c4ku.A03(i, i);
        C2D2 c2d2A032 = C2D2.A03(AbstractC54852cS.A01(c2d2A03, C54572by.A03, 0, 0));
        C24750yX.A0C(c2d2A032);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        c2d2A03.close();
        int iA00 = C0CS.A00(this.A00, 1.0f);
        int i2 = i - iA00;
        int i3 = (int) (i2 * 0.5f);
        int i4 = (int) (i * 0.5f);
        int i5 = (i - i4) / 2;
        int i6 = (i4 + i) / 2;
        canvasA0D.drawBitmap((Bitmap) arrayListA0t.get(0), AbstractC36435HSq.A0Z(i5, 0, i6, i), new Rect(0, 0, i3, i), (Paint) null);
        if (arrayListA0t.size() == 2) {
            canvasA0D.drawBitmap((Bitmap) arrayListA0t.get(1), AbstractC36435HSq.A0Z(i5, 0, i6, i), new Rect(i3 + iA00, 0, i, i), (Paint) null);
            return c2d2A032;
        }
        int i7 = i2 / 2;
        int i8 = i3 + iA00;
        canvasA0D.drawBitmap((Bitmap) arrayListA0t.get(1), (Rect) null, AbstractC36435HSq.A0Z(i8, 0, i, i7), (Paint) null);
        canvasA0D.drawBitmap((Bitmap) arrayListA0t.get(2), (Rect) null, new Rect(i8, i7 + iA00, i, i), (Paint) null);
        return c2d2A032;
    }
}

package p000X;

import android.graphics.Rect;
import androidx.cardview.widget.CardView;

/* renamed from: X.5vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC125435vN {
    public static void A00(InterfaceC161107ga interfaceC161107ga, float f) {
        int i;
        int i2;
        int i3;
        int i4;
        C125405vK c125405vK = (C125405vK) interfaceC161107ga;
        C125425vM c125425vM = (C125425vM) c125405vK.A00;
        CardView cardView = c125405vK.A01;
        boolean z = cardView.A00;
        boolean z2 = cardView.A01;
        if (f != c125425vM.A00 || c125425vM.A03 != z || c125425vM.A04 != z2) {
            c125425vM.A00 = f;
            c125425vM.A03 = z;
            c125425vM.A04 = z2;
            C125425vM.A00(null, c125425vM);
            c125425vM.invalidateSelf();
        }
        if (cardView.A00) {
            C125425vM c125425vM2 = (C125425vM) c125405vK.A00;
            float f2 = c125425vM2.A00;
            float f3 = c125425vM2.A01;
            boolean z3 = cardView.A01;
            float fA00 = f2;
            double d = C7C0.A00;
            if (z3) {
                fA00 = AbstractC93764aE.A00(f2, f3);
            }
            int iCeil = (int) Math.ceil(fA00);
            float fA002 = f2 * 1.5f;
            if (z3) {
                fA002 = AbstractC93764aE.A00(fA002, f3);
            }
            int iCeil2 = (int) Math.ceil(fA002);
            cardView.A03.set(iCeil, iCeil2, iCeil, iCeil2);
            Rect rect = cardView.A02;
            i = iCeil + rect.left;
            i2 = iCeil2 + rect.top;
            i3 = iCeil + rect.right;
            i4 = iCeil2 + rect.bottom;
        } else {
            cardView.A03.set(0, 0, 0, 0);
            Rect rect2 = cardView.A02;
            i = rect2.left;
            i2 = rect2.top;
            i3 = rect2.right;
            i4 = rect2.bottom;
        }
        super/*android.view.View*/.setPadding(i, i2, i3, i4);
    }
}

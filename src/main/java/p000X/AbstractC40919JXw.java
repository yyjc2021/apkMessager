package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;

/* renamed from: X.JXw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40919JXw {
    public View A00;
    public final GestureDetector A01;
    public final boolean A02;

    public AbstractC40919JXw(Context context, boolean z) {
        C24750yX.A0G(context, 1);
        this.A02 = z;
        this.A01 = new C184748mW(context, new C37216HkY(this, 15));
    }

    public final C29X A00() {
        C43986Kod c43986KodA00;
        Integer num;
        boolean z = this.A02;
        C29Y c29y = C29X.A02;
        if (z) {
            c43986KodA00 = C43986Kod.A00(this, 48);
            num = C0RG.A04;
        } else {
            c43986KodA00 = C43986Kod.A00(this, 49);
            num = C0RG.A1G;
        }
        return AbstractC165637oT.A0T(null, num, c43986KodA00);
    }

    public void A01(View view) {
        if (!(this instanceof C39597Irn)) {
            (this instanceof C39596Irm ? ((C39596Irm) this).A00 : ((C39595Irl) this).A00.A02).invoke();
        } else {
            IQC iqc = ((C39597Irn) this).A00;
            AbstractC22354AkF.A1Y(view, iqc.A05, iqc.A06);
        }
    }
}

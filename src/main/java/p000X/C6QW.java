package p000X;

import android.graphics.Canvas;
import android.graphics.RectF;

/* renamed from: X.6QW */
/* loaded from: classes4.dex */
public final class C6QW extends AbstractC56265RzH {
    @Override // p000X.AbstractC56265RzH
    public void A08(float f) {
    }

    @Override // p000X.AbstractC56265RzH
    public void A09(Canvas canvas) {
    }

    @Override // p000X.AbstractC56265RzH
    public void A0C(RectF rectF) {
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void A0D(C6QR c6qr) {
        C6QR c6qr2 = this.A0B;
        AbstractC56263RzF abstractC56263RzF = this.A04;
        int i = abstractC56263RzF.A0N;
        if (i >= 0) {
            AbstractC57168Sha[] abstractC57168ShaArr = c6qr2.A0D.A05;
            if (i < abstractC57168ShaArr.length) {
                C6QU c6quA00 = C6QU.A00(abstractC57168ShaArr[i], c6qr);
                ((AbstractC56265RzH) c6quA00).A00 = abstractC56263RzF.A07;
                AbstractC56265RzH[] abstractC56265RzHArr = this.A08;
                if (abstractC56265RzHArr != null) {
                    abstractC56265RzHArr[abstractC56265RzHArr.length - 1] = c6quA00;
                    return;
                } else {
                    this.A06 = c6quA00;
                    return;
                }
            }
        }
        throw new C79373mT("index out of range");
    }
}

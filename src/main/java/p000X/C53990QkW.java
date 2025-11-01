package p000X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* renamed from: X.QkW */
/* loaded from: classes10.dex */
public final class C53990QkW {
    public final C273418w A00 = C273318u.A00(148327);

    public static final RectF A00(Pg8 pg8) {
        QJY qjy = (QJY) C54079Qo6.A03(pg8, (C54079Qo6) C272118f.A01(148328)).get(0);
        if (qjy == null) {
            throw AnonymousClass001.A0O();
        }
        return new RectF(0.0f, qjy.A02, qjy.A03 * 2, r1 + qjy.A00);
    }

    public static final PersistableRect A01(int i, int i2, int i3, int i4, boolean z) {
        C53479QJe c53479QJe;
        float f = i;
        float f2 = i2;
        float f3 = f / f2;
        float f4 = i3;
        float f5 = i4;
        float f6 = f4 / f5;
        if (AbstractC165607oQ.A01(f6, f3) < 0.01f) {
            c53479QJe = new C53479QJe();
            c53479QJe.A01 = 0.0f;
            c53479QJe.A03 = 0.0f;
            c53479QJe.A02 = f4;
        } else {
            if (z || f3 > f6) {
                int i5 = (int) (f2 * (f4 / f));
                c53479QJe = new C53479QJe();
                c53479QJe.A01 = 0.0f;
                c53479QJe.A03 = (i4 - i5) / 2;
                c53479QJe.A02 = f4;
                c53479QJe.A00 = (i4 + i5) / 2;
                return new PersistableRect(c53479QJe);
            }
            int i6 = (int) (f * (f5 / f2));
            c53479QJe = new C53479QJe();
            c53479QJe.A01 = (i3 - i6) / 2;
            c53479QJe.A03 = 0.0f;
            c53479QJe.A02 = (i3 + i6) / 2;
        }
        c53479QJe.A00 = f5;
        return new PersistableRect(c53479QJe);
    }

    public static final PersistableRect A02(QJY qjy, int i, int i2) {
        float fMax = Math.max(AbstractC36435HSq.A01(i2 - qjy.A00), 0.0f);
        float f = i;
        float f2 = i2;
        PersistableRect persistableRect = new PersistableRect(f2 - fMax, 0.0f, f, fMax);
        float f3 = persistableRect.A03 / f2;
        return new PersistableRect(persistableRect.A00 / f2, 0.0f / f, persistableRect.A02 / f, f3);
    }

    public final PointF A03(Pg8 pg8, float f) {
        QJY qjy;
        int iA01;
        C54079Qo6 c54079Qo6 = (C54079Qo6) C272118f.A01(148328);
        if (pg8 == Pg8.A02) {
            qjy = (QJY) C54079Qo6.A03(pg8, c54079Qo6).get(0);
        } else {
            qjy = (QJY) C54079Qo6.A03(pg8, c54079Qo6).get(1);
            if (qjy == null) {
                throw AnonymousClass001.A0O();
            }
        }
        int i = qjy.A03;
        float fA00 = i;
        float f2 = fA00 / f;
        if (Float.isNaN(f2)) {
            InterfaceC09250Jq interfaceC09250JqA02 = ((C51155Ol7) C272118f.A01(99493)).A02("division_result_nan", "InspirationMediaPreviewUtil", "division result is not a valid number");
            if (interfaceC09250JqA02 != null) {
                interfaceC09250JqA02.A8a("originalVideoLayoutSectionInfoWidth", i);
                interfaceC09250JqA02.A8Z("videoAspectRatio", f);
                interfaceC09250JqA02.report();
            }
            C0M4 c0m4 = this.A00.A00;
            fA00 = C54058QnI.A00(c0m4) / 2;
            iA01 = ((C54058QnI) c0m4.get()).A0A() / 2;
        } else {
            iA01 = C09670Ly.A01(f2);
        }
        return new PointF(fA00, iA01);
    }

    public final PersistableRect A04(int i, int i2) {
        C0M4 c0m4 = this.A00.A00;
        return A01(i, i2, C54058QnI.A00(c0m4), ((C54058QnI) c0m4.get()).A08(), false);
    }

    public final PersistableRect A05(Pg8 pg8, QJY qjy, int i) {
        int i2 = qjy.A00;
        float fMax = Math.max(0.0f, AbstractC36435HSq.A01(i2 - i));
        PersistableRect persistableRect = new PersistableRect(Math.min(i + fMax, i2), qjy.A01, r2 + qjy.A03, fMax);
        RectF rectFA00 = A00(pg8);
        float fWidth = rectFA00.width();
        float fHeight = rectFA00.height();
        return new PersistableRect(persistableRect.A00 / fHeight, persistableRect.A01 / fWidth, persistableRect.A02 / fWidth, persistableRect.A03 / fHeight);
    }
}

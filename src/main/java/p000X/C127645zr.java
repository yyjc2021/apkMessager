package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.5zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127645zr extends AbstractC50929OhB {
    public float A00;
    public boolean A01;
    public AbstractC50930OhC A02;
    public final Paint A03;
    public final RectF A04;
    public final RectF A05;
    public final List A06;

    public C127645zr(final C111875Me c111875Me, final C5MC c5mc, C5NA c5na, List list) {
        AbstractC50929OhB abstractC50929OhB;
        AbstractC50929OhB c127645zr;
        String str;
        super(c5mc, c5na);
        this.A06 = new ArrayList();
        this.A05 = new RectF();
        this.A04 = new RectF();
        this.A03 = new Paint();
        this.A01 = true;
        C5N0 c5n0 = c5na.A0A;
        if (c5n0 != null) {
            C127705zx c127705zx = new C127705zx(c5n0.A00);
            this.A02 = c127705zx;
            A0A(c127705zx);
            this.A02.A0B(this);
        } else {
            this.A02 = null;
        }
        AnonymousClass033 anonymousClass033 = new AnonymousClass033(c111875Me.A08.size());
        int size = list.size() - 1;
        AbstractC50929OhB abstractC50929OhB2 = null;
        while (true) {
            if (size < 0) {
                for (int i = 0; i < anonymousClass033.A01(); i++) {
                    AbstractC50929OhB abstractC50929OhB3 = (AbstractC50929OhB) anonymousClass033.A06(anonymousClass033.A03(i));
                    if (abstractC50929OhB3 != null && (abstractC50929OhB = (AbstractC50929OhB) anonymousClass033.A06(abstractC50929OhB3.A0J.A08)) != null) {
                        abstractC50929OhB3.A05 = abstractC50929OhB;
                    }
                }
                return;
            }
            final C5NA c5na2 = (C5NA) list.get(size);
            int iIntValue = c5na2.A0H.intValue();
            switch (iIntValue) {
                case 0:
                    c127645zr = new C127645zr(c111875Me, c5mc, c5na2, (List) c111875Me.A0C.get(c5na2.A0K));
                    break;
                case 1:
                    c127645zr = new C51574Ovg(c5mc, c5na2);
                    break;
                case 2:
                    c127645zr = new C51573Ovf(c5mc, c5na2);
                    break;
                case 3:
                    c127645zr = new C7CK(c5mc, c5na2);
                    break;
                case 4:
                    c127645zr = new AbstractC50929OhB(c111875Me, c5mc, this, c5na2) { // from class: X.5zu
                        public final AnonymousClass605 A00;
                        public final C127645zr A01;

                        {
                            super(c5mc, c5na2);
                            this.A01 = this;
                            AnonymousClass605 anonymousClass605 = new AnonymousClass605(c111875Me, c5mc, new C5NK("__container", c5na2.A0N, false), this);
                            this.A00 = anonymousClass605;
                            anonymousClass605.Cxo(Collections.emptyList(), Collections.emptyList());
                        }

                        @Override // p000X.AbstractC50929OhB
                        public C52361Plz A06() {
                            C52361Plz c52361Plz = this.A0J.A0E;
                            return c52361Plz == null ? this.A01.A06() : c52361Plz;
                        }

                        @Override // p000X.AbstractC50929OhB
                        public QJw A07() {
                            QJw qJw = this.A0J.A0F;
                            return qJw == null ? this.A01.A07() : qJw;
                        }

                        @Override // p000X.AbstractC50929OhB
                        public void A09(Canvas canvas, Matrix matrix, int i2) {
                            this.A00.APP(canvas, matrix, i2);
                        }

                        @Override // p000X.AbstractC50929OhB
                        public void A0B(C127275z8 c127275z8, C127275z8 c127275z82, List list2, int i2) {
                            this.A00.CsI(c127275z8, c127275z82, list2, i2);
                        }

                        @Override // p000X.AbstractC50929OhB, p000X.InterfaceC165237nb
                        public void AcQ(Matrix matrix, RectF rectF, boolean z) {
                            super.AcQ(matrix, rectF, z);
                            this.A00.AcQ(this.A08, rectF, z);
                        }
                    };
                    break;
                case 5:
                    c127645zr = new C51575Ovh(c5mc, c5na2);
                    break;
                default:
                    switch (iIntValue) {
                        case 1:
                            str = "SOLID";
                            break;
                        case 2:
                            str = "IMAGE";
                            break;
                        case 3:
                            str = "NULL";
                            break;
                        case 4:
                            str = "SHAPE";
                            break;
                        case 5:
                            str = "TEXT";
                            break;
                        case 6:
                            str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                            break;
                        default:
                            str = "PRE_COMP";
                            break;
                    }
                    QSc.A00(AbstractC10760Rg.A0Z("Unknown layer type ", str));
                    continue;
                    size--;
            }
            anonymousClass033.A0D(c127645zr.A0J.A07, c127645zr);
            if (abstractC50929OhB2 != null) {
                abstractC50929OhB2.A04 = c127645zr;
                abstractC50929OhB2 = null;
            } else {
                this.A06.add(0, c127645zr);
                int iIntValue2 = c5na2.A0I.intValue();
                if (iIntValue2 == 1 || iIntValue2 == 2) {
                    abstractC50929OhB2 = c127645zr;
                }
            }
            size--;
        }
    }

    @Override // p000X.AbstractC50929OhB
    public void A08(float f) {
        this.A00 = f;
        super.A08(f);
        AbstractC50930OhC abstractC50930OhC = this.A02;
        if (abstractC50930OhC != null) {
            C111875Me c111875Me = this.A0H.A0D;
            float f2 = (c111875Me.A00 - c111875Me.A03) + 0.01f;
            C111875Me c111875Me2 = this.A0J.A09;
            f = ((C18N.A00(abstractC50930OhC.A06()) * c111875Me2.A01) - c111875Me2.A03) / f2;
        }
        if (this.A02 == null) {
            C5NA c5na = this.A0J;
            float f3 = c5na.A02;
            C111875Me c111875Me3 = c5na.A09;
            f -= f3 / (c111875Me3.A00 - c111875Me3.A03);
        }
        C5NA c5na2 = this.A0J;
        float f4 = c5na2.A03;
        if (f4 != 0.0f && !"__container".equals(c5na2.A0J)) {
            f /= f4;
        }
        List list = this.A06;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((AbstractC50929OhB) list.get(size)).A08(f);
            }
        }
    }

    @Override // p000X.AbstractC50929OhB
    public void A09(Canvas canvas, Matrix matrix, int i) {
        RectF rectF = this.A04;
        C5NA c5na = this.A0J;
        rectF.set(0.0f, 0.0f, c5na.A01, c5na.A00);
        matrix.mapRect(rectF);
        canvas.save();
        List list = this.A06;
        for (int size = list.size() - 1; size >= 0; size--) {
            if ((!this.A01 && "__container".equals(c5na.A0J)) || rectF.isEmpty() || canvas.clipRect(rectF)) {
                ((AbstractC50929OhB) list.get(size)).APP(canvas, matrix, i);
            }
        }
        canvas.restore();
    }

    @Override // p000X.AbstractC50929OhB
    public void A0B(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        int i2 = 0;
        while (true) {
            List list2 = this.A06;
            if (i2 >= list2.size()) {
                return;
            }
            ((AbstractC50929OhB) list2.get(i2)).CsI(c127275z8, c127275z82, list, i);
            i2++;
        }
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        super.A7t(c50936OhI, obj);
        if (obj == InterfaceC127285z9.A0S) {
            if (c50936OhI == null) {
                AbstractC50930OhC abstractC50930OhC = this.A02;
                if (abstractC50930OhC != null) {
                    abstractC50930OhC.A0C(null);
                    return;
                }
                return;
            }
            AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
            this.A02 = anonymousClass600;
            anonymousClass600.A0B(this);
            A0A(this.A02);
        }
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        super.AcQ(matrix, rectF, z);
        List list = this.A06;
        for (int size = list.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.A05;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((AbstractC50929OhB) list.get(size)).AcQ(this.A08, rectF2, true);
            rectF.union(rectF2);
        }
    }
}

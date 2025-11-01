package p000X;

import androidx.appcompat.widget.ActionBarContextView;

/* loaded from: classes8.dex */
public abstract class J85 {
    public Object A00;
    public boolean A01;

    public void A00() {
        if (this instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) this;
            if (c37363Hom.A05) {
                return;
            }
            c37363Hom.A05 = true;
            c37363Hom.A01.C0A(c37363Hom);
            return;
        }
        C37364Hon c37364Hon = (C37364Hon) this;
        C37355Hod c37355Hod = c37364Hon.A04;
        if (c37355Hod.A04 == c37364Hon) {
            boolean z = c37355Hod.A0F;
            boolean z2 = c37355Hod.A0G;
            if (z || z2) {
                c37355Hod.A06 = c37364Hon;
                c37355Hod.A05 = c37364Hon.A00;
            } else {
                c37364Hon.A00.C0A(c37364Hon);
            }
            c37364Hon.A00 = null;
            c37355Hod.A07(false);
            ActionBarContextView actionBarContextView = c37355Hod.A09;
            if (actionBarContextView.A01 == null) {
                actionBarContextView.A04();
            }
            c37355Hod.A0A.A03(c37355Hod.A0H);
            c37355Hod.A04 = null;
        }
    }

    public void A01() {
        if (this instanceof C37363Hom) {
            C37363Hom c37363Hom = (C37363Hom) this;
            c37363Hom.A01.CLh(c37363Hom.A02, c37363Hom);
            return;
        }
        C37364Hon c37364Hon = (C37364Hon) this;
        if (c37364Hon.A04.A04 == c37364Hon) {
            K2O k2o = c37364Hon.A03;
            k2o.A07();
            try {
                c37364Hon.A00.CLh(k2o, c37364Hon);
            } finally {
                k2o.A06();
            }
        }
    }
}

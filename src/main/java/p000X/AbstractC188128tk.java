package p000X;

import android.util.Pair;
import kotlin.Deprecated;

@Deprecated(message = "In favor of Player Profile Config")
/* renamed from: X.8tk */
/* loaded from: classes5.dex */
public abstract class AbstractC188128tk {
    public Pair A00;
    public Pair A01 = new Pair(C18N.A0g(), EnumC105054wK.A2g);
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public Float A09;

    public Pair A00() {
        if (!(this instanceof C9V6)) {
            return this.A00;
        }
        C9V6 c9v6 = (C9V6) this;
        return c9v6.f702$t != 0 ? c9v6.A00 : Pair.create(C18N.A0g(), EnumC105054wK.A09);
    }

    public Pair A01() {
        Boolean boolA0g;
        EnumC105054wK enumC105054wK;
        if (this instanceof C9V6) {
            C9V6 c9v6 = (C9V6) this;
            switch (c9v6.f702$t) {
                case 0:
                case 2:
                    boolA0g = AnonymousClass001.A0K();
                    enumC105054wK = EnumC105054wK.A09;
                    break;
                case 1:
                default:
                    return c9v6.A01;
            }
        } else {
            if (!(this instanceof C9V4)) {
                return this.A01;
            }
            boolA0g = C18N.A0g();
            enumC105054wK = EnumC105054wK.A2g;
        }
        return new Pair(boolA0g, enumC105054wK);
    }

    public Float A02() {
        return this.A09;
    }

    public final void A03(EnumC105054wK enumC105054wK, boolean z) {
        this.A00 = new Pair(Boolean.valueOf(z), enumC105054wK);
    }

    public final void A04(EnumC105054wK enumC105054wK, boolean z) {
        this.A01 = new Pair(Boolean.valueOf(z), enumC105054wK);
    }

    public void A05(Float f) {
        this.A09 = f;
    }

    public boolean A06() {
        return this.A03;
    }

    public boolean A07() {
        return this.A04;
    }

    public boolean A08() {
        if (!(this instanceof C9V5)) {
            return !(this instanceof C9V6) || ((C9V6) this).f702$t == 0;
        }
        C9V5 c9v5 = (C9V5) this;
        return c9v5 instanceof C188258ty ? ((C188258ty) c9v5).A00 : c9v5 instanceof C9V1;
    }
}

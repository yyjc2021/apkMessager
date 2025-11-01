package p000X;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;

/* renamed from: X.SLy */
/* loaded from: classes11.dex */
public final class C56623SLy extends N3S {
    @Override // p000X.N3S
    public AbstractC58375TCb A00(NMM nmm) {
        Rect rect;
        if (!TWF.A0E(nmm) || (rect = (Rect) nmm.A0d().A00(SX7.A0B)) == null) {
            SM0 sm0 = new SM0();
            AbstractC58375TCb.A00(this, sm0, nmm);
            return sm0;
        }
        nmm.A0d().A01(SX7.A1H, new Rect(0, 0, rect.width(), rect.height()));
        Object objA00 = nmm.A0d().A00(SX7.A1C);
        C24750yX.A0K(objA00, AbstractC76793hO.A00(0));
        float fA00 = C18N.A00(objA00);
        float fHeight = rect.height() / fA00;
        if (rect.width() / fA00 >= 44.0f && fHeight >= 44.0f) {
            SM1 sm1 = new SM1();
            AbstractC58375TCb.A00(this, sm1, nmm);
            return sm1;
        }
        C56624SLz c56624SLz = new C56624SLz();
        AbstractC58375TCb.A00(this, c56624SLz, nmm);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(44.0f);
        sbA0k.append("dp x ");
        sbA0k.append(44.0f);
        c56624SLz.A02 = C24750yX.A07(AbstractC10760Rg.A0a("Increase the tap target to at least ", AnonymousClass001.A0e("dp", sbA0k), '.'));
        return c56624SLz;
    }

    @Override // p000X.N3S
    public String A01() {
        return "SMALL_TAP_TARGET_SPAN";
    }

    @Override // p000X.N3S
    public List A02() {
        return C24750yX.A07(SUN.CLICKABLE_SPAN);
    }

    @Override // p000X.N3S
    public Set A03() {
        Set setA06 = AbstractC23750vr.A06(SX7.A1C, SX7.A0B);
        setA06.addAll(TWF.A03);
        return setA06;
    }
}

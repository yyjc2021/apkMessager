package p000X;

import android.graphics.Paint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32010ExW extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    public C32010ExW() {
        super("LobbyPulsingCircle");
    }

    public static C31855EuU A05(C41681s6 c41681s6) {
        C32010ExW c32010ExW = new C32010ExW();
        C31855EuU c31855EuU = new C31855EuU(c32010ExW, c41681s6, 0, 0);
        c31855EuU.A03 = new String[]{"tintColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31855EuU.A02 = bitSetA1D;
        c31855EuU.A01 = c32010ExW;
        c31855EuU.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31855EuU;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C38659IUa c38659IUa = new C38659IUa();
        C31874Eur c31874Eur = new C31874Eur(c38659IUa, c41681s6, 0, 0);
        String[] strArr = {"tintColor"};
        c31874Eur.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31874Eur.A02 = bitSetA1D;
        c31874Eur.A01 = c38659IUa;
        c31874Eur.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38659IUa.A04 = i;
        bitSetA1D.set(0);
        c38659IUa.A03 = 60;
        c38659IUa.A05 = Paint.Style.FILL;
        c38659IUa.A02 = 0.125f;
        c38659IUa.A00 = 0.5f;
        c38659IUa.A01 = 0.4375f;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 1);
        c31874Eur.A0D();
        return c31874Eur.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1Z(this.A00);
    }
}

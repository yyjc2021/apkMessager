package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.9Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196099Me extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("PaymentsUriIconPileSpec");
    public ImmutableList A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = AbstractC12100Xa.A0p(this.A00, 5).iterator();
        while (it.hasNext()) {
            arrayListA0t.add(AbstractC93734aB.A0F(AnonymousClass001.A0h(it)));
        }
        if (arrayListA0t.isEmpty()) {
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A0A, null)), C0RG.A00, 0, Double.doubleToRawLongBits((Math.min(r2.size(), 5) * 24.0f) + 8.0f));
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A0g(c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00, null, null, c28u, null, null, true);
        }
        C41681s6 c41681s62 = c479229a.A06;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s62.A0C.getApplicationContext(), 66203);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53V.A05;
        ((HTF) c53gA0E).A04 = new JZA(4.0f, 0.0f, migColorSchemeA0Z.Ab7(), false);
        c53gA0E.A01(InterfaceC84623wX.A09);
        C53F c53f = new C53F(c53gA0E);
        C0XM.A0D(arrayListA0t);
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            float f = i * (-8.0f);
            C53E c53eA06 = C53C.A06(c41681s62);
            c53eA06.A2P((Uri) next);
            c53eA06.A2T(A01);
            c53eA06.A2R(c53f);
            c53eA06.A0Z(0.0f);
            c53eA06.A0p(32.0f);
            c53eA06.A0a(32.0f);
            c53eA06.A1v(AnonymousClass277.END, f);
            arrayListA1R.add(AbstractC165617oR.A0E(c53eA06));
            i = i2;
        }
        C28u c28u2 = C28u.CENTER;
        C29Y c29y2 = C29X.A02;
        C29X c29xA002 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A0A, null)), C0RG.A00, 0, Double.doubleToRawLongBits((Math.min(r2.size(), 5) * 24.0f) + 8.0f));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        Iterator it3 = arrayListA1R.iterator();
        while (it3.hasNext()) {
            c2h4A0V.A00((C1GB) it3.next());
        }
        return C2H5.A0g(c41681s62, c2h4A0V, c29xA002, null, null, c28u2, null, null, true);
    }
}

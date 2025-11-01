package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.quicklog.reliability.UserFlowLogger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R52 implements InterfaceC55675Rmc {

    /* renamed from: $t */
    public final int f3165$t;
    public final Object A00;

    public R52(Object obj, int i) {
        this.f3165$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55675Rmc
    public final void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        switch (this.f3165$t) {
            case 0:
                C51620OwQ c51620OwQ = (C51620OwQ) this.A00;
                R1V r1v = ((C54416R4y) interfaceC44620Kze).A00;
                Integer num = c51620OwQ.A0U.A04;
                C24750yX.A0I(r1v, num);
                Context context = c51620OwQ.getContext();
                Drawable drawable = context.getDrawable(C01892.fb_ic_info_circle_filled_16);
                C24750yX.A0F(drawable);
                C41761Jn6 c41761Jn6 = new C41761Jn6(context);
                C51617OwN c51617OwN = new C51617OwN(r1v);
                Paint paintA0U = AbstractC36435HSq.A0U();
                c51617OwN.A02 = paintA0U;
                c51617OwN.A04 = AbstractC36435HSq.A0a();
                c51617OwN.A05 = AbstractC36435HSq.A0a();
                c51617OwN.A03 = AbstractC36435HSq.A0Y();
                c51617OwN.A07 = c41761Jn6;
                c51617OwN.A06 = drawable;
                c51617OwN.A00 = (((AbstractC53782Qb4) c51617OwN).A05 * 48.0f) / 2.0f;
                c51617OwN.A01 = (int) (r2 * 8.0f);
                ((AbstractC53782Qb4) c51617OwN).A03 = 5;
                ((AbstractC53782Qb4) c51617OwN).A02 = 4.0f;
                c51617OwN.A08 = num;
                paintA0U.setColor(-1);
                paintA0U.setAlpha(178);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51620OwQ.A00 = c51617OwN;
                C41761Jn6 c41761Jn62 = c51620OwQ.A01;
                if (c41761Jn62 != null) {
                    c51617OwN.A07 = c41761Jn62;
                }
                interfaceC44620Kze.A6a(c51617OwN).A05(c51620OwQ.A03);
                return;
            case 1:
                FbMapViewDelegate fbMapViewDelegate = (FbMapViewDelegate) this.A00;
                C06D.A02(fbMapViewDelegate.A02);
                R1X r1x = fbMapViewDelegate.A02;
                C24750yX.A0G(interfaceC44620Kze, 0);
                r1x.A06 = interfaceC44620Kze;
                String str = "mapDelegate";
                LatLngBounds latLngBoundsA00 = C53598QQw.A00(interfaceC44620Kze);
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(r1x.A04);
                QX3 qx3 = r1x.A0C;
                if (qx3 == null) {
                    str = "falcoLogger";
                } else {
                    InterfaceC44620Kze interfaceC44620Kze2 = r1x.A06;
                    if (interfaceC44620Kze2 != null) {
                        double dA00 = R1X.A00(interfaceC44620Kze2);
                        LatLng latLng = latLngBoundsA00.A00;
                        double d = latLng.A00;
                        LatLng latLng2 = latLngBoundsA00.A01;
                        double d2 = latLng2.A01;
                        double d3 = latLng2.A00;
                        double d4 = latLng.A01;
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(qx3.A01), C18M.A00(1290));
                        if (c62112rgA0A.isSampled()) {
                            QX3.A01(c62112rgA0A, qx3, dA00);
                            AbstractC50867Og2.A0v(C51612OwI.A00(d, d2), c62112rgA0A, Double.valueOf(d3), d4);
                            c62112rgA0A.A7h(null, "extra_struct");
                            c62112rgA0A.Beo();
                        }
                        C06D.A02(r1x.A08);
                        r1x.A05 = interfaceC44620Kze;
                        C52442PnS c52442PnS = r1x.A0B;
                        UserFlowLogger userFlowLogger = c52442PnS.A01;
                        if (userFlowLogger != null) {
                            userFlowLogger.flowMarkPoint(c52442PnS.A00, "map_ready");
                        }
                        if (r1x.A08 == EnumC39989IyE.MAPBOX) {
                            r1x.A02.postAtFrontOfQueue(new RQY(interfaceC44620Kze, r1x));
                            interfaceC44620Kze.A6s(r1x);
                        }
                        interfaceC44620Kze.A6z(r1x);
                        interfaceC44620Kze.A6y(r1x);
                        interfaceC44620Kze.A6x(r1x);
                        interfaceC44620Kze.A6r(r1x);
                        while (true) {
                            InterfaceC55675Rmc interfaceC55675Rmc = (InterfaceC55675Rmc) fbMapViewDelegate.A09.poll();
                            if (interfaceC55675Rmc == null) {
                                return;
                            } else {
                                interfaceC55675Rmc.CDj(interfaceC44620Kze);
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return;
        }
    }
}

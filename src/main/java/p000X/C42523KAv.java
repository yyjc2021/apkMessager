package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.view.View;
import android.widget.ImageView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import java.util.Map;

/* renamed from: X.KAv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42523KAv implements InterfaceC55675Rmc, L0H {
    public Context A00;
    public Drawable A01;
    public View A02;
    public ImageView A03;
    public C48993Nee A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public FbMapViewDelegate A08;
    public InterfaceC44102Kr8 A09;
    public InterfaceC44620Kze A0A;
    public C40616JLk A0B;
    public JY2 A0C;
    public MigColorScheme A0D;
    public List A0E;
    public Map A0F;
    public boolean A0G;

    private final void A00(JYM jym) {
        JY1 jy1 = new JY1();
        if (AbstractC41087Jbw.A01(jym)) {
            jy1.A01(new LatLng(jym.A00, jym.A01));
        }
        C4GG c4ggA0e = C18N.A0e(jym.A07);
        while (c4ggA0e.hasNext()) {
            JYN jyn = (JYN) c4ggA0e.next();
            C24750yX.A0F(jyn);
            if (JDJ.A00(jyn)) {
                jy1.A01(new LatLng(jyn.A00, jyn.A01));
            }
        }
        InterfaceC44620Kze interfaceC44620Kze = this.A0A;
        if (interfaceC44620Kze != null) {
            interfaceC44620Kze.A8J(C41619JkZ.A01(jy1.A00(), this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000f)), this.A09, 200);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    @Override // p000X.InterfaceC44212Ksu
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpr(JZ9 jz9) {
        boolean z;
        JY2 jy2;
        C48993Nee c48993Nee;
        InterfaceC44620Kze interfaceC44620Kze;
        C24750yX.A0G(jz9, 0);
        if (this.A0A == null) {
            this.A0E.add(jz9);
            return;
        }
        Object objA00 = JZ9.A00(jz9);
        C24750yX.A0C(objA00);
        JYM jym = (JYM) objA00;
        if (this.A0G && AbstractC41087Jbw.A01(jym) && (interfaceC44620Kze = this.A0A) != null) {
            LatLng latLng = new LatLng(jym.A00, jym.A01);
            this.A0G = false;
            interfaceC44620Kze.A8J(C41619JkZ.A00(latLng, 12.0f), this.A09, 200);
        }
        if (this.A04 != null && AbstractC41087Jbw.A01(jym) && (c48993Nee = this.A04) != null) {
            double d = jym.A00;
            double d2 = jym.A01;
            Location location = new Location("gps");
            location.setLatitude(d);
            location.setLongitude(d2);
            c48993Nee.A01(location);
        }
        C24750yX.A0G(jym, 0);
        double dA00 = AbstractC41087Jbw.A00(jym);
        if (dA00 >= 0.0d) {
            z = dA00 <= 1.0d;
        }
        ImageView imageView = this.A03;
        if (imageView != null) {
            C45811zp c45811zp = C45801zo.A03;
            Context context = this.A00;
            Resources resourcesA0F = C18N.A0F(context);
            Drawable drawable = this.A01;
            int i = C01872._name_removed__res_0x7f18000c;
            if (z) {
                i = C01872._name_removed__res_0x7f180027;
            }
            imageView.setImageDrawable(c45811zp.A03(resourcesA0F, drawable, context.getColor(i)));
        }
        if (AbstractC41087Jbw.A01(jym)) {
            InterfaceC44620Kze interfaceC44620Kze2 = this.A0A;
            if (interfaceC44620Kze2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int i2 = jym.A04;
            boolean z2 = i2 > 0 || i2 == -1;
            boolean z3 = false;
            boolean z4 = true;
            JY2 jy22 = this.A0C;
            if (z2) {
                if (jy22 == null) {
                    JY2 jy2A00 = ((JVI) C273418w.A0D(this.A07)).A00(this.A00, interfaceC44620Kze2);
                    this.A0C = jy2A00;
                    jy2A00.A02(C18N.A0a(jym.A0A));
                } else {
                    z4 = false;
                }
                JY2 jy23 = this.A0C;
                if (jy23 != null) {
                    jy23.A03.D3B(new LatLng(jym.A00, jym.A01));
                }
                interfaceC44620Kze2.D1e(false);
            } else {
                if (jy22 != null) {
                    jy22.A01();
                    this.A0C = null;
                    z3 = true;
                }
                interfaceC44620Kze2.D1e(true);
                z4 = z3;
            }
            if (z4) {
                A00(jym);
            }
        }
        InterfaceC44620Kze interfaceC44620Kze3 = this.A0A;
        if (interfaceC44620Kze3 != null) {
            C4GG c4ggA0e = C18N.A0e(jym.A07);
            boolean z5 = false;
            while (c4ggA0e.hasNext()) {
                JYN jyn = (JYN) c4ggA0e.next();
                String str = jyn.A07;
                C24750yX.A0C(str);
                LatLng latLng2 = new LatLng(jyn.A00, jyn.A01);
                Map map = this.A0F;
                if (map.containsKey(str) || jyn.A0B) {
                    if (jyn.A0B || jyn.A03 <= 0) {
                        JY2 jy24 = (JY2) map.remove(str);
                        if (jy24 != null) {
                            jy24.A01();
                        }
                    } else if (jyn.A0C && (jy2 = (JY2) map.get(str)) != null) {
                        jy2.A03.D3B(latLng2);
                    }
                    if (z5) {
                        A00(jym);
                    }
                } else {
                    JY2 jy2A002 = ((JVI) C273418w.A0D(this.A07)).A00(this.A00, interfaceC44620Kze3);
                    jy2A002.A03.D3B(latLng2);
                    jy2A002.A02(C18N.A0a(str));
                    map.put(str, jy2A002);
                }
                z5 = true;
                A00(jym);
            }
        }
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        String str;
        if (interfaceC44620Kze == null) {
            str = "onMapReady called with null map delegate ";
        } else {
            if (interfaceC44620Kze.Axr() == C0RG.A00) {
                interfaceC44620Kze.D0z(new K3U(this));
                Context context = this.A00;
                int iA0A = AbstractC36436HSr.A0A(context.getResources());
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190027) + iA0A;
                interfaceC44620Kze.D2U(iA0A, dimensionPixelSize, iA0A, dimensionPixelSize);
                interfaceC44620Kze.D1e(true);
                InterfaceC44434Kwc interfaceC44434KwcBLe = interfaceC44620Kze.BLe();
                C24750yX.A0C(interfaceC44434KwcBLe);
                interfaceC44434KwcBLe.D1d();
                interfaceC44620Kze.A6r(new C42509KAh(this));
                this.A0A = interfaceC44620Kze;
                return;
            }
            str = "type FACEBOOK_MAP is required for ecrypted location share";
        }
        C18960nH.A0E("EncryptedLocationSharingMapViewHelper", str);
    }
}

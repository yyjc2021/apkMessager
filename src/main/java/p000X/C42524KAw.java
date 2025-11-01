package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.android.maps.model.LatLng;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.PointOfInterestViewModel;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.KAw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42524KAw implements InterfaceC55675Rmc, L0H {
    public int A00;
    public Context A01;
    public Resources A02;
    public Drawable A03;
    public View A04;
    public View A05;
    public View A06;
    public View A07;
    public ImageView A08;
    public ViewPager2 A09;
    public C48993Nee A0A;
    public FbUserSession A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public FbMapViewDelegate A0E;
    public InterfaceC44102Kr8 A0F;
    public InterfaceC44620Kze A0G;
    public L0G A0H;
    public C40617JLl A0I;
    public C38767IYe A0J;
    public C37630Hu4 A0K;
    public JY2 A0L;
    public Boolean A0M;
    public String A0N;
    public LinkedList A0O;
    public Map A0P;
    public boolean A0Q;

    /* JADX WARN: Multi-variable type inference failed */
    public static final Pair A00(JYM jym) {
        Pair pairCreate;
        String str = jym.A09;
        ImmutableList immutableList = jym.A07;
        C24750yX.A0C(immutableList);
        for (int i = 0; i < immutableList.size() && str != null; i++) {
            JYN jyn = (JYN) immutableList.get(i);
            if (str.equals(jyn.A07)) {
                pairCreate = Pair.create(Integer.valueOf(i), jyn);
                break;
            }
        }
        pairCreate = Pair.create(AbstractC22354AkF.A0r(), null);
        C24750yX.A0C(pairCreate);
        return pairCreate;
    }

    private void A01(JYM jym) {
        JY1 jy1 = new JY1();
        if (AbstractC41087Jbw.A01(jym)) {
            jy1.A01(new LatLng(jym.A00, jym.A01));
        }
        C4GG it = jym.A07.iterator();
        while (it.hasNext()) {
            JYN jyn = (JYN) it.next();
            if (JDJ.A00(jyn)) {
                jy1.A01(new LatLng(jyn.A00, jyn.A01));
            }
        }
        InterfaceC44620Kze interfaceC44620Kze = this.A0G;
        Preconditions.checkNotNull(interfaceC44620Kze);
        interfaceC44620Kze.A8J(C41619JkZ.A01(jy1.A00(), this.A02.getDimensionPixelSize(C01882._name_removed__res_0x7f19000f)), this.A0F, 200);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    @Override // p000X.InterfaceC44212Ksu
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpr(JZ9 jz9) {
        int i;
        View view;
        boolean z;
        LatLng latLng;
        PointOfInterestViewModel pointOfInterestViewModel;
        L0G l0gA6b;
        PointOfInterestViewModel pointOfInterestViewModel2;
        JY2 jy2;
        ViewPager2 viewPager2;
        if (this.A0G == null) {
            this.A0O.add(jz9);
            return;
        }
        JYM jym = (JYM) JZ9.A00(jz9);
        String str = jym.A09;
        View view2 = this.A07;
        boolean zBooleanValue = this.A0M.booleanValue();
        int i2 = 0;
        view2.setVisibility(AbstractC165627oS.A01(zBooleanValue ? 1 : 0));
        if (str != null) {
            this.A09.setVisibility(0);
            View view3 = this.A06;
            Preconditions.checkNotNull(view3);
            view3.setVisibility(8);
            this.A05.setVisibility(8);
            view = this.A04;
        } else {
            boolean zA1S = C18O.A1S(jym.A05);
            this.A09.setVisibility(8);
            View view4 = this.A06;
            Preconditions.checkNotNull(view4);
            view4.setVisibility(zA1S ? 8 : 0);
            View view5 = this.A05;
            if (!zBooleanValue || zA1S || jym.A0B) {
                i = 8;
                view5.setVisibility(i);
                view = this.A04;
                if (!zA1S) {
                    i2 = 8;
                }
            } else {
                i = 0;
                if (C18N.A1X(C18N.A0N(this.A0C), 36323663703724588L)) {
                }
                view5.setVisibility(i);
                view = this.A04;
                if (!zA1S) {
                }
            }
        }
        view.setVisibility(i2);
        C38767IYe c38767IYe = this.A0J;
        ImmutableList immutableList = jym.A07;
        if (!immutableList.equals(c38767IYe.A04)) {
            c38767IYe.A04 = immutableList;
            c38767IYe.A07();
        }
        Object obj = A00(jym).first;
        C24750yX.A0B(obj);
        int iA01 = AnonymousClass001.A01(obj);
        if (iA01 >= 0 && (viewPager2 = this.A09) != null) {
            viewPager2.A05(iA01, true);
        }
        if (AbstractC41087Jbw.A01(jym)) {
            int i3 = jym.A04;
            boolean z2 = i3 > 0 || i3 == -1;
            boolean z3 = false;
            boolean z4 = true;
            JY2 jy22 = this.A0L;
            if (z2) {
                if (jy22 == null) {
                    JVI jvi = (JVI) this.A0D.get();
                    Context context = this.A01;
                    InterfaceC44620Kze interfaceC44620Kze = this.A0G;
                    Preconditions.checkNotNull(interfaceC44620Kze);
                    JY2 jy2A00 = jvi.A00(context, interfaceC44620Kze);
                    this.A0L = jy2A00;
                    jy2A00.A02(C18N.A0a(jym.A0A));
                } else {
                    z4 = false;
                }
                this.A0L.A03.D3B(new LatLng(jym.A00, jym.A01));
                InterfaceC44620Kze interfaceC44620Kze2 = this.A0G;
                Preconditions.checkNotNull(interfaceC44620Kze2);
                interfaceC44620Kze2.D1e(false);
            } else {
                if (jy22 != null) {
                    jy22.A01();
                    this.A0L = null;
                    z3 = true;
                }
                InterfaceC44620Kze interfaceC44620Kze3 = this.A0G;
                Preconditions.checkNotNull(interfaceC44620Kze3);
                interfaceC44620Kze3.D1e(true);
                z4 = z3;
            }
            if (z4) {
                A01(jym);
            }
        }
        C4GG it = immutableList.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            JYN jyn = (JYN) it.next();
            String str2 = jyn.A07;
            LatLng latLng2 = new LatLng(jyn.A00, jyn.A01);
            if (jyn.A0A) {
                Map map = this.A0P;
                if (map.containsKey(str2)) {
                    if (jyn.A0B) {
                        JY2 jy23 = (JY2) this.A0P.remove(str2);
                        if (jy23 != null) {
                            jy23.A01();
                        }
                    } else if (jyn.A0C && (jy2 = (JY2) this.A0P.get(str2)) != null) {
                        jy2.A03.D3B(latLng2);
                    }
                    if (z5) {
                        A01(jym);
                    }
                } else {
                    JVI jvi2 = (JVI) this.A0D.get();
                    Context context2 = this.A01;
                    InterfaceC44620Kze interfaceC44620Kze4 = this.A0G;
                    Preconditions.checkNotNull(interfaceC44620Kze4);
                    JY2 jy2A002 = jvi2.A00(context2, interfaceC44620Kze4);
                    jy2A002.A03.D3B(latLng2);
                    jy2A002.A02(C18N.A0a(str2));
                    map.put(str2, jy2A002);
                }
                z5 = true;
                A01(jym);
            }
        }
        if (this.A0G != null) {
            int i4 = jym.A05;
            ImmutableList immutableList2 = jym.A06;
            C24750yX.A0C(immutableList2);
            if (i4 < 0 || i4 >= immutableList2.size() || (pointOfInterestViewModel2 = (PointOfInterestViewModel) immutableList2.get(i4)) == null) {
                L0G l0g = this.A0H;
                if (l0g != null) {
                    l0g.remove();
                    l0gA6b = null;
                    this.A0H = l0gA6b;
                }
            } else {
                LatLng latLng3 = new LatLng(pointOfInterestViewModel2.A00, pointOfInterestViewModel2.A01);
                L0G l0g2 = this.A0H;
                if (l0g2 == null || !latLng3.equals(l0g2.B6e())) {
                    L0G l0g3 = this.A0H;
                    if (l0g3 != null) {
                        l0g3.remove();
                    }
                    InterfaceC44620Kze interfaceC44620Kze5 = this.A0G;
                    QXI qxi = new QXI();
                    qxi.A02 = AbstractC41948JsI.A01(Q10.A00(pointOfInterestViewModel2.A05, true, true));
                    qxi.A01 = latLng3;
                    l0gA6b = interfaceC44620Kze5.A6b(qxi);
                    this.A0H = l0gA6b;
                }
            }
        }
        if (this.A0G != null) {
            int i5 = jym.A05;
            boolean z6 = true;
            if (C18O.A1S(i5)) {
                ImmutableList immutableList3 = jym.A06;
                C24750yX.A0C(immutableList3);
                if (i5 >= 0 && i5 < immutableList3.size() && (pointOfInterestViewModel = (PointOfInterestViewModel) immutableList3.get(i5)) != null && this.A00 != i5) {
                    latLng = new LatLng(pointOfInterestViewModel.A00, pointOfInterestViewModel.A01);
                    this.A00 = i5;
                    this.A0Q = z6;
                    this.A0G.A8J(C41619JkZ.A00(latLng, 16.0f), this.A0F, 200);
                }
            } else if (str != null) {
                JYN jyn2 = (JYN) A00(jym).second;
                if (jyn2 != null && !TextUtils.equals(this.A0N, str)) {
                    latLng = new LatLng(jyn2.A00, jyn2.A01);
                    this.A0N = str;
                    this.A0Q = z6;
                    this.A0G.A8J(C41619JkZ.A00(latLng, 16.0f), this.A0F, 200);
                }
            } else if (this.A0Q && AbstractC41087Jbw.A01(jym)) {
                latLng = new LatLng(jym.A00, jym.A01);
                this.A00 = -1;
                z6 = false;
                this.A0Q = z6;
                this.A0G.A8J(C41619JkZ.A00(latLng, 16.0f), this.A0F, 200);
            }
        }
        if (this.A0A != null && AbstractC41087Jbw.A01(jym)) {
            C48993Nee c48993Nee = this.A0A;
            double d = jym.A00;
            double d2 = jym.A01;
            Location location = new Location("gps");
            location.setLatitude(d);
            location.setLongitude(d2);
            c48993Nee.A01(location);
        }
        double dA00 = AbstractC41087Jbw.A00(jym);
        if (dA00 >= 0.0d) {
            z = dA00 <= 1.0d;
        }
        ImageView imageView = this.A08;
        Preconditions.checkNotNull(imageView);
        Resources resources = this.A02;
        Drawable drawable = this.A03;
        Context context3 = this.A01;
        int i6 = C01872._name_removed__res_0x7f18000c;
        if (z) {
            i6 = C01872._name_removed__res_0x7f1802a5;
        }
        imageView.setImageDrawable(C45801zo.A00(resources, drawable, context3.getColor(i6)));
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        Resources resources = this.A02;
        int iA0A = AbstractC36436HSr.A0A(resources);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190027) + iA0A;
        interfaceC44620Kze.D2U(iA0A, dimensionPixelSize, iA0A, dimensionPixelSize);
        if (interfaceC44620Kze.Axr() == C0RG.A00) {
            interfaceC44620Kze.D0z(new K3V(this));
        }
        interfaceC44620Kze.D1e(true);
        interfaceC44620Kze.BLe().D1d();
        interfaceC44620Kze.D26(new C42516KAo(this, 0));
        interfaceC44620Kze.A6r(new C42510KAi(this));
        this.A0G = interfaceC44620Kze;
        while (true) {
            LinkedList linkedList = this.A0O;
            if (linkedList.isEmpty()) {
                return;
            } else {
                Cpr((JZ9) linkedList.removeFirst());
            }
        }
    }
}

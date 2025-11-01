package p000X;

import android.os.Bundle;
import android.os.Handler;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import com.facebook.locationsharing.core.models.Place;
import com.facebook.locationsharing.core.models.PointOfInterest;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hvw */
/* loaded from: classes8.dex */
public final class C37744Hvw extends AbstractC37745Hvx {
    public static final C37740Hvs A0Q = new C37740Hvs();
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public Handler A04;
    public AbstractC21115A8x A05;
    public InterfaceC36417HRx A06;
    public InterfaceC36417HRx A07;
    public InterfaceC44263Ktk A08;
    public InterfaceC44515Kxx A09;
    public InterfaceC44552KyY A0A;
    public AbstractC32131EzV A0B;
    public AbstractC32132EzW A0C;
    public AbstractC40987JaH A0D;
    public JB2 A0E;
    public InterfaceC44433Kwb A0F;
    public InterfaceC44516Kxy A0G;
    public Runnable A0H;
    public Runnable A0I;
    public Runnable A0J;
    public Runnable A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public boolean A0P;

    public static LocationSharingPresenterState A00(C37744Hvw c37744Hvw) {
        JAP jap = ((AbstractC37745Hvx) c37744Hvw).A02;
        if (jap != null) {
            return (LocationSharingPresenterState) jap.A01.A00(jap.A02);
        }
        throw AnonymousClass001.A0P("Presenter is not attached.");
    }

    public static void A01(C37744Hvw c37744Hvw) {
        AbstractC32131EzV abstractC32131EzV = c37744Hvw.A0B;
        AbstractC21115A8x[] abstractC21115A8xArr = {c37744Hvw.A05};
        HashSet hashSet = new HashSet(((EGB) abstractC32131EzV).A00);
        hashSet.removeAll(Arrays.asList(abstractC21115A8xArr));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            abstractC32131EzV.A04((HRT) it.next());
        }
    }

    public static void A02(C37744Hvw c37744Hvw, LiveLocationSession liveLocationSession, String str, boolean z) {
        c37744Hvw.A0A("Calling stopLiveLocation(). session=%s userInitiatedStop=%b", AbstractC36436HSr.A1b(liveLocationSession, z));
        AbstractC37745Hvx.A07(c37744Hvw, null, "LOADING");
        InterfaceC44515Kxx interfaceC44515Kxx = c37744Hvw.A09;
        InterfaceC44552KyY interfaceC44552KyY = c37744Hvw.A0A;
        InterfaceC44516Kxy interfaceC44516Kxy = c37744Hvw.A0G;
        C42340K3t c42340K3t = new C42340K3t();
        c42340K3t.A00 = interfaceC44515Kxx;
        c42340K3t.A01 = interfaceC44552KyY;
        c42340K3t.A02 = interfaceC44516Kxy;
        c42340K3t.A04 = liveLocationSession.A05;
        c42340K3t.A03 = liveLocationSession;
        c42340K3t.A05 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c42340K3t.A00(new C42325K3e(c37744Hvw, liveLocationSession, z));
    }

    public static void A03(C37744Hvw c37744Hvw, String str, boolean z) {
        LiveLocationSession liveLocationSession = A00(c37744Hvw).A03;
        if (liveLocationSession == null) {
            AbstractC37745Hvx.A07(c37744Hvw, null, "LIVE_LOCATION_STOPPED");
        } else {
            A02(c37744Hvw, liveLocationSession, str, z);
        }
    }

    public static void A04(C37744Hvw c37744Hvw, Throwable th) {
        AbstractC37745Hvx.A07(c37744Hvw, th, "ERROR");
        AbstractC37745Hvx.A06(EnumC39814IvL.ERROR, c37744Hvw, "screen error", th, C18N.A1Z());
        ((AbstractC37745Hvx) c37744Hvw).A00.A02(th);
    }

    @Override // p000X.AbstractC37745Hvx
    public void A08() {
        C38760IXx c38760IXx;
        N3H n3h;
        Handler handler = this.A04;
        handler.removeCallbacks(this.A0I);
        handler.removeCallbacks(this.A0H);
        this.A0C.A06(this.A06);
        this.A0B.A06(this.A05);
        JB2 jb2 = this.A0E;
        if ((jb2 instanceof C38760IXx) && (n3h = (c38760IXx = (C38760IXx) jb2).A04) != null) {
            n3h.A00();
            c38760IXx.A04 = null;
        }
        super.A08();
    }

    @Override // p000X.AbstractC37745Hvx
    public void A09(Bundle bundle) {
        super.A09(bundle);
        AbstractC37745Hvx.A07(this, null, "LOADING");
        Handler handler = this.A04;
        Runnable runnable = this.A0I;
        long j = this.A00;
        if (j <= 0) {
            j = 10000;
        }
        handler.postDelayed(runnable, j);
        this.A0C.A07(this.A06);
        this.A0B.A07(this.A05);
        JB3 jb3 = ((AbstractC37745Hvx) this).A00;
        if (jb3.A04) {
            return;
        }
        jb3.A01("onScreenLoaded", C18N.A1Z());
        jb3.A04 = true;
    }

    public void A0B() {
        A0A("refresh", new Object[0]);
        if (this.A0P) {
            this.A0F.B2o(new C42331K3k(this, this, 0));
            AbstractC40987JaH abstractC40987JaH = this.A0D;
            abstractC40987JaH.A00.add(this.A07);
            if (!abstractC40987JaH.A03) {
                abstractC40987JaH.A02();
                abstractC40987JaH.A03 = true;
            }
            Handler handler = this.A04;
            Runnable runnable = this.A0K;
            handler.removeCallbacks(runnable);
            handler.post(runnable);
            Handler handler2 = this.A04;
            Runnable runnable2 = this.A0J;
            handler2.removeCallbacks(runnable2);
            long j = this.A02;
            if (j <= 0) {
                j = 10000;
            }
            handler2.postDelayed(runnable2, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0C() {
        int i = A00(this).A00;
        ImmutableList immutableList = A00(this).A07;
        if (i < 0 || i >= immutableList.size()) {
            return;
        }
        A0I((PointOfInterest) immutableList.get(i));
    }

    public void A0D() {
        C38760IXx c38760IXx;
        InterfaceC44599KzJ interfaceC44599KzJ;
        F0l f0l;
        C42543KBp c42543KBp;
        Location location = A00(this).A04;
        JB2 jb2 = this.A0E;
        if (location == null) {
            jb2.A01(this, C0RG.A0Y, this.A0L, false);
            return;
        }
        if (!(jb2 instanceof C38760IXx) || (interfaceC44599KzJ = (c38760IXx = (C38760IXx) jb2).A03) == null) {
            return;
        }
        interfaceC44599KzJ.D5a(c38760IXx.A00.getString(2132018050));
        interfaceC44599KzJ.D5u(true);
        if (c38760IXx.A01 != null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c38760IXx.A00);
            c0a7A0L.A0L(c38760IXx.A01);
            c0a7A0L.A06();
            c38760IXx.A01 = null;
        }
        AbstractC272018e.A05(82532);
        if ("m_armadillo_thread".equalsIgnoreCase(this.A0N)) {
            f0l = new F0l();
            f0l.A01 = true;
            c42543KBp = new C42543KBp(this, 1);
        } else {
            f0l = new F0l();
            c42543KBp = new C42543KBp(this, 2);
        }
        f0l.A00 = c42543KBp;
        C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(c38760IXx.A00);
        c0a7A0L2.A0O(f0l, R.id._name_removed__res_0x7f0b0ca8);
        c0a7A0L2.A06();
        c38760IXx.A01 = f0l;
    }

    public void A0E() {
        if (this.A0P) {
            AbstractC40987JaH abstractC40987JaH = this.A0D;
            InterfaceC36417HRx interfaceC36417HRx = this.A07;
            Set set = abstractC40987JaH.A00;
            set.remove(interfaceC36417HRx);
            if (abstractC40987JaH.A03 && set.isEmpty()) {
                abstractC40987JaH.A04();
                abstractC40987JaH.A03 = false;
            }
            Handler handler = this.A04;
            handler.removeCallbacks(this.A0K);
            handler.removeCallbacks(this.A0J);
        }
        A0A("suspend", C18N.A1Z());
    }

    public void A0F(double d, double d2) {
        if (((AbstractC40147J2l) this).A01) {
            Handler handler = this.A04;
            Runnable runnable = this.A0H;
            handler.removeCallbacks(runnable);
            if (A00(this).A0D) {
                long j = this.A01;
                if (j <= 0) {
                    j = 200;
                }
                handler.postDelayed(runnable, j);
            }
            AbstractC37745Hvx.A07(this, new Location(AnonymousClass001.A0x(), d, d2, -1, -1L), "MAP_MOVED");
        }
    }

    public void A0G(int i) {
        if (!((AbstractC40147J2l) this).A01 || i < 0 || i >= A00(this).A07.size()) {
            return;
        }
        AbstractC37745Hvx.A07(this, Integer.valueOf(i), "POINTS_OF_INTEREST_SELECTED");
    }

    public void A0H(Address address) {
        AbstractC37745Hvx.A07(this, null, "LOADING");
        InterfaceC44516Kxy interfaceC44516Kxy = this.A0G;
        String str = this.A0L;
        C42328K3h c42328K3h = new C42328K3h(this, 3);
        if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
            ((AbstractC42502KAa) interfaceC44516Kxy).A02(c42328K3h, address, str, null);
        } else {
            interfaceC44516Kxy.D7D(c42328K3h, address, str);
        }
    }

    public void A0I(PointOfInterest pointOfInterest) {
        String str;
        C24750yX.A0G(pointOfInterest, 0);
        String str2 = pointOfInterest.A02;
        if (str2 == null || str2.length() == 0 || (str = pointOfInterest.A04) == null || str.length() == 0) {
            A0H(JDL.A00(pointOfInterest));
            return;
        }
        Location location = pointOfInterest.A00;
        C2N6.A07(location, "location");
        String str3 = pointOfInterest.A04;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Place place = new Place();
        place.A01 = str2;
        C2N6.A07(location, "location");
        place.A00 = location;
        place.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC37745Hvx.A07(this, null, "LOADING");
        this.A0G.D7F(new C42328K3h(this, 4), place, this.A0L);
    }

    public void A0J(String str) {
        Location location = A00(this).A04;
        if (location == null) {
            this.A0E.A01(this, C0RG.A0N, this.A0L, false);
            return;
        }
        AbstractC37745Hvx.A07(this, null, "LOADING");
        InterfaceC44516Kxy interfaceC44516Kxy = this.A0G;
        String str2 = this.A0L;
        Address address = new Address(location, "", true);
        C42328K3h c42328K3h = new C42328K3h(this, 2);
        if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
            ((AbstractC42502KAa) interfaceC44516Kxy).A02(c42328K3h, address, str2, str);
        } else {
            interfaceC44516Kxy.D7D(c42328K3h, address, str2);
        }
    }

    public void A0K(String str) {
        Address address = A00(this).A02;
        if (address == null) {
            Location location = A00(this).A05;
            if (location == null) {
                return;
            } else {
                address = new Address(location, "", true);
            }
        }
        AbstractC37745Hvx.A07(this, null, "LOADING");
        InterfaceC44516Kxy interfaceC44516Kxy = this.A0G;
        String str2 = this.A0L;
        C42328K3h c42328K3h = new C42328K3h(this, 1);
        if (interfaceC44516Kxy instanceof AbstractC42502KAa) {
            ((AbstractC42502KAa) interfaceC44516Kxy).A02(c42328K3h, address, str2, str);
        } else {
            interfaceC44516Kxy.D7D(c42328K3h, address, str2);
        }
    }

    public void A0L(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() + 3600000;
        if (A00(this).A03 == null) {
            Location location = A00(this).A04;
            if (location == null) {
                this.A0E.A01(this, C0RG.A0C, this.A0L, AnonymousClass001.A1O((jCurrentTimeMillis > (-1L) ? 1 : (jCurrentTimeMillis == (-1L) ? 0 : -1))));
                A04(this, new Throwable("Failed to start live location because location data is null"));
                return;
            }
            AbstractC37745Hvx.A07(this, null, "LOADING");
            InterfaceC44515Kxx interfaceC44515Kxx = this.A09;
            InterfaceC44552KyY interfaceC44552KyY = this.A0A;
            InterfaceC44516Kxy interfaceC44516Kxy = this.A0G;
            String str2 = this.A0L;
            C42339K3s c42339K3s = new C42339K3s();
            c42339K3s.A01 = interfaceC44515Kxx;
            c42339K3s.A02 = interfaceC44552KyY;
            c42339K3s.A03 = interfaceC44516Kxy;
            c42339K3s.A05 = str2;
            c42339K3s.A04 = location;
            c42339K3s.A00 = jCurrentTimeMillis;
            c42339K3s.A06 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44515Kxx.DCn(new C42331K3k(new C42330K3j(this, 3), c42339K3s, 1), location, str2, jCurrentTimeMillis);
        }
    }
}

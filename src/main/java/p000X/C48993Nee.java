package p000X;

import android.app.Activity;
import android.content.Context;
import android.location.Location;

/* renamed from: X.Nee */
/* loaded from: classes9.dex */
public final class C48993Nee implements InterfaceC50502OVt {
    public static final String[] A07 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public Context A00;
    public Location A01;
    public InterfaceC55619Rlg A02;
    public InterfaceC50502OVt A03;
    public InterfaceC50548OXz A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Location location, Location location2) {
        boolean z;
        if (location != null) {
            if (location2 != null) {
                long time = location.getTime() - location2.getTime();
                if (time <= 120000) {
                    if (time >= -120000) {
                        boolean zA1T = C18O.A1T((time > 0L ? 1 : (time == 0L ? 0 : -1)));
                        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
                        boolean z2 = true;
                        if (accuracy > 0) {
                            z2 = false;
                            z = true;
                            if (accuracy <= 200) {
                            }
                            String provider = location.getProvider();
                            String provider2 = location2.getProvider();
                            boolean zA1T2 = provider != null ? AnonymousClass001.A1T(provider2) : provider.equals(provider2);
                            if (!z2 || (zA1T && !z && zA1T2)) {
                            }
                        }
                        z = false;
                        String provider3 = location.getProvider();
                        String provider22 = location2.getProvider();
                        if (provider3 != null) {
                        }
                        if (!z2) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void A01(Location location) {
        if (A00(location, this.A01)) {
            this.A01 = location;
            InterfaceC55619Rlg interfaceC55619Rlg = this.A02;
            if (interfaceC55619Rlg != null) {
                interfaceC55619Rlg.CGg(location);
            }
        }
    }

    public void A02(boolean z) {
        C53996QlE c53996QlE;
        String str;
        if (this.A03 == null) {
            this.A03 = this;
        }
        this.A06 = z;
        if (z) {
            Context context = this.A00;
            if (context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0 || context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                if (context instanceof Activity) {
                    C47722Mn7 c47722Mn7 = AbstractC85703yw.A03;
                    if (c47722Mn7 != null) {
                        String[] strArr = A07;
                        C47648Mls c47648Mls = new C47648Mls(this);
                        c47722Mn7.A00.A0C((Activity) context).AHf(new C49799Nzc(c47648Mls, c47722Mn7, 0), strArr);
                        return;
                    }
                    c53996QlE = C53996QlE.A0O;
                    str = "Runtime permission manager not provided";
                } else {
                    c53996QlE = C53996QlE.A0O;
                    str = "Context is not an instance of activity";
                }
                c53996QlE.A03(str);
                return;
            }
        }
        boolean z2 = this.A06;
        InterfaceC50502OVt interfaceC50502OVt = this.A03;
        if (z2) {
            interfaceC50502OVt.A3x(this);
        } else {
            interfaceC50502OVt.deactivate();
        }
    }

    @Override // p000X.InterfaceC50502OVt
    public void A3x(C48993Nee c48993Nee) {
        if (this.A05) {
            return;
        }
        this.A05 = true;
        Location location = this.A01;
        InterfaceC50548OXz interfaceC50548OXz = this.A04;
        Location locationAhh = interfaceC50548OXz.Ahh("MyLocationHelper");
        if (A00(locationAhh, location)) {
            location = locationAhh;
        }
        if (location == null || System.currentTimeMillis() - location.getTime() >= -1389934592) {
            this.A01 = null;
        } else {
            this.A01 = location;
            InterfaceC55619Rlg interfaceC55619Rlg = this.A02;
            if (interfaceC55619Rlg != null) {
                interfaceC55619Rlg.CGg(location);
            }
        }
        interfaceC50548OXz.CmR(this, C48993Nee.class.getName());
    }

    @Override // p000X.InterfaceC50502OVt
    public void deactivate() {
        this.A05 = false;
        this.A04.DGy();
    }
}

package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2H {
    public C46865MTp A00;
    public final C0M4 A03 = C271818c.A00(131603);
    public final C0M4 A02 = C271918d.A00(131831);
    public final Context A01 = FbInjector.A00();

    /* JADX WARN: Removed duplicated region for block: B:128:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(N0e n0e) {
        boolean z;
        int iFloor;
        C1G8 c1g8;
        C46865MTp c46865MTp = this.A00;
        if (c46865MTp == null) {
            Context context = this.A01;
            AbstractC93744aC.A17(context);
            C056302e c056302eA0C = AbstractC44815L6u.A0C(context);
            AbstractC46707MMn abstractC46707MMn = (AbstractC46707MMn) this.A02.get();
            AbstractC46708MMo abstractC46708MMo = (AbstractC46708MMo) this.A03.get();
            c46865MTp = new C46865MTp();
            c46865MTp.A01 = abstractC46707MMn;
            c46865MTp.A02 = abstractC46708MMo;
            C28051Cd c28051Cd = AbstractC48602NBs.A00;
            Date time = Calendar.getInstance().getTime();
            C24750yX.A0C(time);
            c46865MTp.A03 = time;
            c46865MTp.A00 = c056302eA0C.A00("fdid_oe");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c46865MTp;
        }
        Preconditions.checkNotNull(c46865MTp);
        Lw9 lw9 = (Lw9) c46865MTp.A02;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(lw9.A01);
        lightweightQuickPerformanceLoggerA0U.markerStart(403775717);
        try {
            c1g8 = (C1G8) ((C28591Fj) lw9.A00.get()).A01.get(C28591Fj.A00() ? 0L : 2L, TimeUnit.SECONDS);
            lightweightQuickPerformanceLoggerA0U.markerEnd(403775717, (short) 2);
        } catch (InterruptedException | ExecutionException unused) {
            lightweightQuickPerformanceLoggerA0U.markerEnd(403775717, (short) 3);
        } catch (TimeoutException unused2) {
            lightweightQuickPerformanceLoggerA0U.markerEnd(403775717, (short) 113);
        }
        String str = c1g8 != null ? c1g8.A01 : null;
        Date date = n0e.A04;
        Date date2 = n0e.A03;
        Date date3 = c46865MTp.A03;
        C28051Cd c28051Cd2 = AbstractC48602NBs.A00;
        C24750yX.A0G(date3, 2);
        if (!date3.before(date)) {
            z = date3.after(date2);
        }
        boolean z2 = false;
        if (!z && n0e.A01 != 0 && !n0e.A00().booleanValue()) {
            z2 = true;
        }
        int i = -1;
        if (z2 && str != null) {
            InterfaceC056402f interfaceC056402f = c46865MTp.A00;
            String str2 = n0e.A02;
            int i2 = interfaceC056402f.getInt(AbstractC48602NBs.A00(str2), -1);
            if (i2 == -1) {
                C24750yX.A0G(str2, 1);
                String strA0Z = AbstractC10760Rg.A0Z(str, str2);
                C24750yX.A0G(strA0Z, 0);
                i2 = (int) (Long.parseLong(AbstractC93734aB.A18(C0DI.A00(strA0Z), r1.length() - 15), 16) % 10000);
                C06F c06fAQD = c46865MTp.A00.AQD();
                c06fAQD.A08(AbstractC48602NBs.A00(str2), i2);
                c06fAQD.A0D();
            }
            int i3 = n0e.A01;
            if (i3 >= 2) {
                int i4 = n0e.A00;
                if (i4 * i3 > 10000) {
                    iFloor = -2;
                } else if (i2 >= 0 && (iFloor = (int) Math.floor(i2 / i3)) < i4) {
                }
                i = iFloor;
                if (iFloor >= 0) {
                    C46309Lw8 c46309Lw8 = (C46309Lw8) c46865MTp.A01;
                    C56332fO c56332fOA0I = ECF.A0I(AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(c46309Lw8.A02), "fdid_offline_experiment_exposure"), 56);
                    InterfaceC056402f interfaceC056402fA00 = c46309Lw8.A00;
                    if (interfaceC056402fA00 == null) {
                        interfaceC056402fA00 = AbstractC44815L6u.A0C(c46309Lw8.A01).A00("fdid_oe_exposure_time");
                        c46309Lw8.A00 = interfaceC056402fA00;
                    }
                    int i5 = n0e.A00;
                    if (!(iFloor >= i5 ? "not_in_experiment" : n0e.A05[iFloor]).equals("not_in_experiment") && interfaceC056402fA00 != null) {
                        C24750yX.A0G(str2, 0);
                        C28051Cd c28051Cd3 = AbstractC48602NBs.A02;
                        String strA01 = c28051Cd3.A06(AbstractC10760Rg.A0M(str2, '/')).A06("fdid/").A06("last_expose_time").A01();
                        C24750yX.A0C(strA01);
                        if (System.currentTimeMillis() - interfaceC056402fA00.getLong(strA01, -1L) >= C46309Lw8.A03 && C0JZ.A00(c56332fOA0I)) {
                            c56332fOA0I.A0C("exp_name", str2);
                            c56332fOA0I.A0C("exp_group", iFloor < i5 ? n0e.A05[iFloor] : "not_in_experiment");
                            c56332fOA0I.A0C("family_device_id", str);
                            c56332fOA0I.Beo();
                            C06F c06fAQD2 = interfaceC056402fA00.AQD();
                            String strA012 = c28051Cd3.A06(AbstractC10760Rg.A0M(str2, '/')).A06("fdid/").A06("last_expose_time").A01();
                            C24750yX.A0C(strA012);
                            c06fAQD2.A09(strA012, System.currentTimeMillis());
                            c06fAQD2.A0D();
                            return iFloor;
                        }
                    }
                }
            }
        }
        return i;
    }

    public void A01(N0e n0e) {
        C46865MTp c46865MTp = this.A00;
        if (c46865MTp != null) {
            C06F c06fAQD = c46865MTp.A00.AQD();
            c06fAQD.A07(AbstractC48602NBs.A00(n0e.A02));
            c06fAQD.A05();
        }
    }
}

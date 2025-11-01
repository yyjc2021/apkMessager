package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aqm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22738Aqm {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C1YE A03;
    public MeSettingsDrawerHeaderImplementation A04;
    public C22598AoH A05;
    public Object A06;

    public static MeSettingsDrawerHeaderImplementation A00(Context context, FbUserSession fbUserSession, C22598AoH c22598AoH) {
        int iA04 = AbstractC93754aD.A04(context, c22598AoH, 1);
        C24750yX.A0G(fbUserSession, 3);
        MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = new MeSettingsDrawerHeaderImplementation();
        meSettingsDrawerHeaderImplementation.A00 = context;
        meSettingsDrawerHeaderImplementation.A0B = c22598AoH;
        meSettingsDrawerHeaderImplementation.A01 = fbUserSession;
        meSettingsDrawerHeaderImplementation.A07 = C273318u.A00(16396);
        meSettingsDrawerHeaderImplementation.A06 = C273518x.A00(83206);
        meSettingsDrawerHeaderImplementation.A04 = AbstractC165607oQ.A0M();
        meSettingsDrawerHeaderImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 101289);
        meSettingsDrawerHeaderImplementation.A05 = C273518x.A00(68049);
        meSettingsDrawerHeaderImplementation.A09 = C124255t9.A00(context, fbUserSession, new C35429Grt(meSettingsDrawerHeaderImplementation, 3));
        meSettingsDrawerHeaderImplementation.A02 = C273518x.A00(148028);
        meSettingsDrawerHeaderImplementation.A08 = new DKZ(meSettingsDrawerHeaderImplementation, iA04);
        meSettingsDrawerHeaderImplementation.A0A = new DUF(meSettingsDrawerHeaderImplementation, 5);
        meSettingsDrawerHeaderImplementation.A0D = new RunnableC28639DeO(meSettingsDrawerHeaderImplementation);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return meSettingsDrawerHeaderImplementation;
    }

    public static boolean A01(C22738Aqm c22738Aqm) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c22738Aqm.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c22738Aqm.A03;
            c1ye.A02(AbstractC93724aA.A00(1358));
            try {
                try {
                    C4H2 c4h2 = c22738Aqm.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.settings.plugins.iadrawer.SettingsIadrawerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQY.A00;
                        if (i2 != i || (bool = CQY.A01) == null) {
                            if (CQY.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.settings.iadrawer.SettingsIadrawerKillSwitch");
                                try {
                                    try {
                                        CQY.A01 = true;
                                        CQY.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = CQY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        c22738Aqm.A04 = A00(c22738Aqm.A00, c22738Aqm.A01, c22738Aqm.A05);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c22738Aqm.A06 = obj;
                } catch (Exception e2) {
                    c22738Aqm.A06 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c22738Aqm.A06 != C1Y5.A03;
    }
}

package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GeQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34733GeQ implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public C1YE A06;
    public InterfaceC36308HNj A07;
    public Object A08;

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        String strA1F = ECF.A1F(c1ye);
        try {
            if (str.equals("Orders")) {
                if (this.A08 == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = this.A06;
                    c1ye2.A02("messaging.business.ads.orderhistory.inboxorderhistory.mesettingsordersrow.OrdersMeSettingRow");
                    try {
                        try {
                            C4H2 c4h2 = this.A04;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.ads.orderhistory.plugins.inboxorderhistory.BusinessAdsOrderhistoryInboxorderhistoryKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                int i3 = FR3.A00;
                                if (i3 != i2 || (bool = FR3.A01) == null) {
                                    if (FR3.A01 == null || i3 != i2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2.A03("messaging.business.ads.orderhistory.inboxorderhistory.BusinessAdsOrderhistoryInboxorderhistoryKillSwitch");
                                        try {
                                            try {
                                                FR3.A01 = true;
                                                FR3.A00 = i2;
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            c1ye2.A01();
                                        }
                                    }
                                    zBooleanValue = FR3.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            if (zBooleanValue) {
                                FbUserSession fbUserSession = this.A03;
                                C24750yX.A0G(fbUserSession, 1);
                                if (ECI.A0L().A03(fbUserSession, 68)) {
                                    AbstractC272018e.A05(131734);
                                    C1DO c1do = C1DO.A07;
                                    C24750yX.A0D(c1do);
                                    if (C18N.A1V(c1do, C1CO.A08(), 36316671496957237L)) {
                                        obj = C1Y5.A02;
                                    }
                                    this.A08 = obj;
                                    C18P.A17(c1ye2);
                                }
                            }
                            obj = C1Y5.A03;
                            this.A08 = obj;
                            C18P.A17(c1ye2);
                        } catch (Exception e2) {
                            this.A08 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (this.A08 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.ads.orderhistory.inboxorderhistory.mesettingsordersrow.OrdersMeSettingRow", strA1F);
                    try {
                        try {
                            Context context = this.A00;
                            FbUserSession fbUserSession2 = this.A03;
                            int iA04 = AbstractC93754aD.A04(context, fbUserSession2, 0);
                            C273418w c273418wA00 = C273318u.A00(147689);
                            GRY gryA00 = GRY.A00();
                            GRY.A01(context, gryA00, 2132029841);
                            gryA00.A00 = EnumC34131dQ.A6r;
                            GLA glaA00 = GLA.A00(gryA00, new Gv3(context, fbUserSession2, c273418wA00, iA04));
                            C18P.A18(c1ye);
                            return glaA00;
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
            }
            return null;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A06);
    }

    @Override // p000X.HQR
    public void dispose() {
        C18N.A19();
        ECI.A1R(this.A06);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A06);
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dma.plugins.msplitaccountsettings.impl.MsplitAccountSettings;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34735GeS implements HQR {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC875145m A05;
    public MsplitAccountSettings A06;
    public C1YE A07;
    public InterfaceC36308HNj A08;
    public Object A09;

    @Override // p000X.HQR
    public GLA ALq(MigColorScheme migColorScheme, String str) {
        long j;
        int i;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = this.A07;
        String strA1F = ECF.A1F(c1ye2);
        try {
            if (str.equals("MsplitAccountSettings")) {
                if (this.A09 == null) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye = this.A07;
                        c1ye.A02("messaging.dma.msplitaccountsettings.impl.MsplitAccountSettings");
                        try {
                            C4H2 c4h2 = this.A04;
                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.dma.plugins.msplitaccountsettings.DmaMsplitaccountsettingsKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                int i3 = FRL.A00;
                                if (i3 != i2 || (bool = FRL.A01) == null) {
                                    if (FRL.A01 == null || i3 != i2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A03("messaging.dma.msplitaccountsettings.DmaMsplitaccountsettingsKillSwitch");
                                        try {
                                            try {
                                                FRL.A01 = true;
                                                FRL.A00 = i2;
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            c1ye.A01();
                                        }
                                    }
                                    zBooleanValue = FRL.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            } else {
                                zBooleanValue = boolBZU.booleanValue();
                            }
                            if (zBooleanValue) {
                                FbUserSession fbUserSession = this.A03;
                                if (AbstractC93764aE.A1G()) {
                                    Context context = this.A00;
                                    C24750yX.A0H(fbUserSession, 1, context);
                                    MsplitAccountSettings msplitAccountSettings = new MsplitAccountSettings();
                                    msplitAccountSettings.A01 = fbUserSession;
                                    msplitAccountSettings.A00 = context;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A06 = msplitAccountSettings;
                                    obj = C1Y5.A02;
                                }
                                this.A09 = obj;
                                C18P.A17(c1ye);
                            }
                            obj = C1Y5.A03;
                            this.A09 = obj;
                            C18P.A17(c1ye);
                        } catch (Exception e2) {
                            this.A09 = C1Y5.A03;
                            throw e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (this.A09 != C1Y5.A03) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye2.A04("messaging.dma.msplitaccountsettings.impl.MsplitAccountSettings", strA1F);
                    try {
                        try {
                            MsplitAccountSettings msplitAccountSettings2 = this.A06;
                            C19p c19pA0L = AbstractC165627oS.A0L();
                            Context context2 = msplitAccountSettings2.A00;
                            C24750yX.A0K(context2, C18M.A00(2));
                            FbUserSession fbUserSessionA03 = c19pA0L.A03((Activity) context2);
                            GRY gryA00 = GRY.A00();
                            GRY.A01(context2, gryA00, 2132027642);
                            gryA00.A00 = EnumC34131dQ.A6h;
                            GLA glaA00 = GLA.A00(gryA00, new Gv2(fbUserSessionA03, msplitAccountSettings2, 9));
                            C18P.A18(c1ye2);
                            return glaA00;
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    } catch (Exception e3) {
                        throw e3;
                    }
                }
            }
            return null;
        } finally {
            c1ye2.A00();
        }
    }

    @Override // p000X.HQR
    public ImmutableList ALr(MigColorScheme migColorScheme, String str) {
        C18N.A19();
        return ECJ.A0X(this.A07);
    }

    @Override // p000X.HQR
    public void dispose() {
        C18N.A19();
        ECI.A1R(this.A07);
    }

    @Override // p000X.HQR
    public void init() {
        C18N.A19();
        ECI.A1Q(this.A07);
    }
}

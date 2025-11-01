package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.ECp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30197ECp implements InterfaceC36367HPs {
    public Object A00;
    public final FbUserSession A01;
    public final C4H2 A02 = C1Y9.A02;
    public final C1YE A03 = C1YE.A01;

    public C30197ECp(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    private boolean A00() {
        if (this.A00 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A03;
            c1ye.A02("messaging.aibot.core.core.AiBotPluginImpl");
            try {
                try {
                    Boolean boolBZU = this.A02.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null ? boolBZU.booleanValue() : ECJ.A1W(c1ye, atomicIntegerA15)) {
                        this.A00 = C1Y5.A02;
                    } else {
                        this.A00 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A00 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A00 != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36367HPs
    public C33012Fhp AYQ() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "getAiBotFacebookProfileProvider");
        try {
            if (!A00()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.aibot.core.core.AiBotPluginImpl", "getAiBotFacebookProfileProvider");
            try {
                try {
                    return new C33012Fhp();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36367HPs
    public C22367AkT Avm() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "getLauncher");
        try {
            if (!A00()) {
                c1ye.A00();
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.aibot.core.core.AiBotPluginImpl", "getLauncher");
            try {
                try {
                    return new C22367AkT();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36367HPs
    public void CiM(Context context, C2ON c2on, FbUserSession fbUserSession) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "prefetchUgcAiHome");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.aibot.core.core.AiBotPluginImpl", "prefetchUgcAiHome");
                try {
                    try {
                        C24750yX.A0I(context, fbUserSession);
                        Integer num = C0RG.A00;
                        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22938AuA(fbUserSession, context, c2on, (InterfaceC09350Kg) null, 20), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}

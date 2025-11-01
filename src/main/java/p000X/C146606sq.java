package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6sq */
/* loaded from: classes4.dex */
public final class C146606sq {
    public final C273418w A01 = C273518x.A00(131091);
    public final C273418w A00 = C273518x.A00(67656);

    public static final InterfaceC90164Io A00(C146606sq c146606sq) {
        return (InterfaceC90164Io) c146606sq.A01.A00.get();
    }

    @NeverInline
    public final List A01() {
        String strBGU = ((MobileConfigUnsafeContext) A00(this)).BGU(C1DO.A0A, 36882516260357500L);
        C24750yX.A0C(strBGU);
        return AbstractC16950jO.A1N(C18O.A0w(strBGU, ", ", 0));
    }

    public final boolean A02() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36319566308589001L);
    }

    public final boolean A03() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36319566308523464L);
    }

    public final boolean A04(ThreadKey threadKey) {
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        Boolean boolValueOf = threadKey != null ? Boolean.valueOf(threadKey.A15()) : null;
        if (C24750yX.areEqual(boolValueOf, true)) {
            interfaceC90164IoA00 = A00(this);
            j = 36319566308654538L;
        } else {
            if (!C18O.A1Y(boolValueOf, false)) {
                return false;
            }
            interfaceC90164IoA00 = A00(this);
            j = 36319566308523464L;
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA00).Ac4(j);
    }

    public final boolean A05(ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        if (!AbstractC93754aD.A1Y(this.A00) && capabilities.A00(149) && C18N.A1X(A00(this), 36319566304918964L)) {
            return threadKey == null || !threadKey.A17() || C18N.A1X(A00(this), 36319566307933634L);
        }
        return false;
    }

    public final boolean A06(ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        if (capabilities.A00(149) && C18N.A1X(A00(this), 36319566306360762L)) {
            return threadKey == null || !threadKey.A17() || C18N.A1X(A00(this), 36319566307933634L);
        }
        return false;
    }

    public final boolean A07(Capabilities capabilities) {
        return !AbstractC93754aD.A1Y(this.A00) && capabilities.A00(149) && C18N.A1X(A00(this), 36319566305902007L);
    }

    public final boolean A08(Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        return capabilities.A00(149) && C18N.A1X(A00(this), 36319566306688444L);
    }
}

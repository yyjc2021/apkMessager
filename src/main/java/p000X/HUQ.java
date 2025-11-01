package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class HUQ {
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public double A00;
    public int A01;
    public long A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final Map A06;
    public final Set A07;

    static {
        C28051Cd c28051Cd = AbstractC28041Cc.A02;
        A08 = C18N.A0S(c28051Cd, "survey_platform/last_invitation_impression_ts");
        A09 = C18N.A0S(c28051Cd, "survey_platform/survey_cool_down");
    }

    public HUQ() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A07 = hashSetA0x;
        this.A06 = AnonymousClass001.A0w();
        this.A03 = AbstractC93744aC.A0H();
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A05 = c273418wA0b;
        this.A04 = AbstractC93744aC.A0F();
        C0M4 c0m4 = c273418wA0b.A00;
        hashSetA0x.addAll(Arrays.asList(C18N.A0v((InterfaceC88924Cq) c0m4.get(), 36873647151120555L).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)));
        this.A02 = (long) ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AkJ(37155122128027735L);
        this.A00 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AkJ(37155122128093272L);
        this.A01 = C1Vd.A00(HUR.A00, (InterfaceC88924Cq) c0m4.get(), -1);
    }

    public void A00() {
        long jA0D = C18P.A0D(this.A03);
        C48c c48cA0V = C18P.A0V(this.A04);
        c48cA0V.CkB(A08, jA0D);
        c48cA0V.commit();
    }
}

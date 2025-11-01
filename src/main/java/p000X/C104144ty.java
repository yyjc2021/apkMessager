package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4ty */
/* loaded from: classes4.dex */
public final class C104144ty {
    public static String A04;
    public static final C28051Cd A05 = (C28051Cd) C1DM.A2X.A06("send_failure_reliability_serialized");
    public final ELR A00;
    public final InterfaceC17960lN A01 = (InterfaceC17960lN) C272118f.A01(131160);
    public final C82883ss A02 = (C82883ss) C272118f.A01(32873);
    public final InterfaceC90164Io A03;

    public C104144ty() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A03 = interfaceC90164IoA08;
        boolean zAc4 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36311470292012260L);
        int iA00 = C1Vd.A00(AbstractC104154tz.A00, interfaceC90164IoA08, 500);
        int iA002 = C1Vd.A00(AbstractC104154tz.A02, interfaceC90164IoA08, 72);
        C104164u0 c104164u0 = new C104164u0();
        c104164u0.A00 = iA00;
        c104164u0.A01 = iA002;
        c104164u0.A03 = zAc4;
        c104164u0.A02 = "reliabilities_serialization_failed";
        ELR elr = (ELR) AbstractC272018e.A05(49412);
        this.A00 = elr;
        C28051Cd c28051Cd = A05;
        elr.A00 = c104164u0;
        elr.A01 = c28051Cd;
        elr.A02 = C104194u3.class;
    }
}

package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.688, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass688 implements C67T {
    public static final AnonymousClass688 A01 = new AnonymousClass688();
    public static final C273418w A00 = C273518x.A00(65574);

    @Override // p000X.C67T
    public AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C8Y9 c8y9AYC;
        C24750yX.A0G(interfaceC165077nI, 1);
        InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
        String strA0A = (interfaceC113135SiB8u == null || (c8y9AYC = interfaceC113135SiB8u.AYC()) == null) ? null : c8y9AYC.A0A(ECE.A00(541));
        if (!C6DK.A02(interfaceC165077nI, i) || (strA0A != null && C24750yX.A0W("ig_detected_outcome", 1, strA0A))) {
            return null;
        }
        if (C5OR.A02(i2) && interfaceC165077nI.BV5(i)) {
            return null;
        }
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("Got unknown message in prod build", 794496092);
        interfaceC09250JqACl.A8a("msgType", interfaceC165077nI.Azs(i));
        interfaceC09250JqACl.A8a("threadType", i2);
        interfaceC09250JqACl.report();
        C131206Fh c131206Fh = new C131206Fh();
        c131206Fh.A00 = AbstractC93744aC.A0k(AbstractC93744aC.A06(A00), 2132025823);
        return c131206Fh;
    }
}

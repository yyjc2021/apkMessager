package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Fde */
/* loaded from: classes7.dex */
public final class C32866Fde {
    public FbUserSession A00;
    public C273418w A01;

    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        int i = z ? SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : 0;
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01);
        EDK edkA01 = EDK.A01(c42811uK, this, 57);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(edkA01, c1070751eA07, "loadGetClientThreadPkForResultIdWithPriority");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59031Th3(iA00, i, 0, j, c1070751eA07, mailboxFeatureA0Z), false), iA00);
        return c42811uK.A0F();
    }
}

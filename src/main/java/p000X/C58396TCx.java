package p000X;

import com.facebook.msys.mca.MailboxFeature;
import kotlin.jvm.functions.Function0;

/* renamed from: X.TCx */
/* loaded from: classes11.dex */
public final class C58396TCx {
    public long A00;
    public C273418w A01;
    public C273418w A02;
    public String A03;

    public static final void A00(C58396TCx c58396TCx, Function0 function0) {
        if (c58396TCx.A03.length() == 0) {
            long j = c58396TCx.A00;
            if (j != -1) {
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c58396TCx.A01);
                C56232Ryg c56232Ryg = new C56232Ryg(function0, c58396TCx, 15);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                int iA00 = AbstractC62092re.A00(c56232Ryg, c1070751e, "loadThreadJid");
                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59119TiW(iA00, 4, j, mailboxFeatureA0Z, c1070751e), false), iA00);
                return;
            }
        }
        function0.invoke();
    }
}

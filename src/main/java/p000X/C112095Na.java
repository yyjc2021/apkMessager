package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5Na */
/* loaded from: classes4.dex */
public final class C112095Na {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Map A05;

    public C112095Na(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273518x.A00(16414);
        this.A01 = C273518x.A00(16413);
        this.A02 = C273318u.A00(66183);
        this.A03 = C273518x.A00(68032);
        this.A05 = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020a A[Catch: all -> 0x0214, TryCatch #0 {, blocks: (B:97:0x0005, B:100:0x0017, B:102:0x0044, B:104:0x004a, B:106:0x0050, B:109:0x0059, B:117:0x0068, B:119:0x006e, B:120:0x0081, B:121:0x0082, B:123:0x0088, B:125:0x008e, B:126:0x0092, B:128:0x00b5, B:136:0x00d0, B:138:0x00f1, B:141:0x00fd, B:145:0x0115, B:147:0x0130, B:150:0x014b, B:152:0x015b, B:154:0x0161, B:157:0x0169, B:159:0x01a3, B:161:0x01b4, B:163:0x01c7, B:165:0x01dd, B:167:0x01e3, B:169:0x01eb, B:171:0x01fa, B:172:0x01ff, B:173:0x0204, B:174:0x020a, B:162:0x01bd, B:144:0x0106, B:135:0x00ca, B:132:0x00bf, B:131:0x00bc), top: B:181:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized InterfaceC112105Nb A00(MailboxThreadSourceKey mailboxThreadSourceKey) {
        InterfaceC112105Nb interfaceC112105Nb;
        InterfaceC112105Nb c9wt;
        C24750yX.A0G(mailboxThreadSourceKey, 0);
        ThreadKey threadKey = mailboxThreadSourceKey.A00;
        try {
            Map map = this.A05;
            interfaceC112105Nb = (InterfaceC112105Nb) map.get(mailboxThreadSourceKey);
            if (interfaceC112105Nb == null) {
                C112115Nc c112115Nc = (C112115Nc) this.A02.A00.get();
                FbUserSession fbUserSession = this.A00;
                C24750yX.A0G(threadKey, 1);
                c112115Nc.A00.A00.get();
                C112135Ne c112135Ne = new C112135Ne(fbUserSession, threadKey);
                C0M4 c0m4 = this.A03.A00;
                c0m4.get();
                int i = 4096;
                if (!ThreadKey.A0Y(threadKey) && !threadKey.A1E() && !ThreadKey.A0f(threadKey)) {
                    if (ThreadKey.A0t(threadKey)) {
                        i = -1;
                    } else {
                        i = 0;
                        if (!(threadKey.A1S()) && !ThreadKey.A0Z(threadKey)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Received an unsupported thread type: ");
                            throw AnonymousClass001.A0L(AnonymousClass001.A0b(threadKey.A06, sbA0k));
                        }
                    }
                }
                long jA0w = (threadKey.A1U() || ThreadKey.A0t(threadKey)) ? threadKey.A03 : threadKey.A0w();
                int iHashCode = threadKey.A0z().hashCode();
                int iA00 = ((C112185Nj) c112135Ne.A04.A00.get()).A00(threadKey);
                String strValueOf = String.valueOf(threadKey.A0x());
                if (strValueOf == null) {
                    C2N6.A07(strValueOf, "msysThreadKey");
                    throw C0RU.createAndThrow();
                }
                int iA002 = ThreadKey.A0t(threadKey) ? -1 : ThreadKey.A00(threadKey.A06);
                Long lValueOf = Long.valueOf(threadKey.A01);
                long j = threadKey.A02;
                long j2 = threadKey.A05;
                boolean z = !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325587850582667L);
                if (threadKey.A17()) {
                    boolean z2 = C1CO.A0C(36325587850582667L) ^ true;
                    boolean zA15 = threadKey.A15();
                    boolean zAc4 = zA15 ? true : ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322156170463839L);
                    Integer numA08 = AbstractC33121bL.A08(threadKey);
                    boolean zAc42 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36314700108145330L);
                    if (zA15) {
                        boolean z3 = ((MobileConfigUnsafeContext) C1OH.A00((C1OH) c0m4.get())).Ac4(36317410234413560L);
                        boolean zA02 = ((C1OH) c0m4.get()).A02(threadKey);
                        boolean z4 = EndToEnd.A05() || EndToEnd.A04() || EndToEnd.isRunningEndToEndTest();
                        c0m4.get();
                        Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
                        C112225Nn c112225Nn = new C112225Nn(numA08, lValueOf, strValueOf, iHashCode, iA00, i, iA002, jA0w, j, j2, zA02, zAc4, AbstractC112195Nk.A00(fbUserSession).Ac4(54324717749796981L), z2, z4, ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72342169981362532L), z, zAc42, zA15, z3);
                        C112235No c112235No = new C112235No(fbUserSession, c112135Ne, c112225Nn, (zA15 || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322156170398302L)) ? (ExecutorService) this.A01.A00.get() : (ExecutorService) C273418w.A0D(this.A04));
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039266264L)) {
                            Long l = c112225Nn.A06;
                            if (l != null) {
                                long jLongValue = l.longValue();
                                C7M1 c56569SIa = (jLongValue == -1 || !C18N.A1X(C1CO.A03(), 72342745506784323L)) ? new C56569SIa(fbUserSession, threadKey, c112225Nn) : new SIZ(fbUserSession, jLongValue);
                                c9wt = new C9WT(c56569SIa, c112135Ne, c112235No, c112225Nn);
                            }
                        } else {
                            c9wt = c112235No;
                        }
                        map.put(mailboxThreadSourceKey, c9wt);
                        interfaceC112105Nb = c9wt;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return interfaceC112105Nb;
    }
}

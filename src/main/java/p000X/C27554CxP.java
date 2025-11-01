package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.CxP */
/* loaded from: classes6.dex */
public final class C27554CxP {
    public Context A00;
    public FbUserSession A01;
    public C25730CAu A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C27521Cwd A06;
    public C27591CyC A07;
    public C4GJ A08;
    public Map A09;

    public static final void A00(C27554CxP c27554CxP, String str) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27554CxP.A05);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C56232Ryg(mailboxFeatureA0Z, mailboxFutureImplA04, 1));
        C27591CyC c27591CyC = c27554CxP.A07;
        C273418w.A0C(c27591CyC.A01).markerAnnotate(976892663, "cancel_reason", str);
        C273418w.A0C(c27591CyC.A01).markerEnd(976892663, (short) 4);
    }

    public final synchronized void A01(CKA cka, CJ0 cj0) {
        HashMap map;
        C24750yX.A0G(cka, 0);
        Map map2 = this.A09;
        if ((map2 instanceof HashMap) && (map = (HashMap) map2) != null) {
            CJ0 cj02 = CJ0.A03;
            if (cj0 == cj02) {
                cj02 = CJ0.A02;
            }
            CKA cka2 = (CKA) map.get(cj02);
            if (cka2 != null) {
                int iOrdinal = cka.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 2) {
                        if (cka2 == CKA.A04) {
                            if (cj02 == cj02) {
                                A00(this, "minos_verification_failure");
                            } else {
                                InterfaceC44248KtU interfaceC44248KtU = ((C26944Cm7) C273418w.A0D(this.A04)).A00;
                                if (interfaceC44248KtU != null) {
                                    interfaceC44248KtU.cancel();
                                }
                                this.A07.A00("signal_verification_failure");
                            }
                        }
                        C27521Cwd c27521Cwd = this.A06;
                        if (c27521Cwd == null) {
                            C24750yX.A0O("completionHandler");
                            throw C0RU.createAndThrow();
                        }
                        c27521Cwd.A00(cka.name());
                        this.A09 = null;
                    } else if (iOrdinal == 1) {
                        if (cka2 != CKA.A04) {
                            C27521Cwd c27521Cwd2 = this.A06;
                            if (c27521Cwd2 == null) {
                                C24750yX.A0O("completionHandler");
                                throw C0RU.createAndThrow();
                            }
                            c27521Cwd2.A00(cka.name());
                            this.A09 = null;
                        }
                        map.put(cj0, cka);
                    } else if (iOrdinal == 3) {
                        if (cka2 != CKA.A04) {
                            C27521Cwd c27521Cwd3 = this.A06;
                            if (c27521Cwd3 == null) {
                                C24750yX.A0O("completionHandler");
                                throw C0RU.createAndThrow();
                            }
                            c27521Cwd3.A00(cka2.name());
                            this.A09 = null;
                        }
                        map.put(cj0, cka);
                    } else if (iOrdinal != 4) {
                        throw C18N.A16();
                    }
                } else if (cka2 == CKA.A04) {
                    map.put(cj0, cka);
                } else if (cka2 == CKA.A06 || cka2 == CKA.A02) {
                    C27521Cwd c27521Cwd4 = this.A06;
                    if (c27521Cwd4 == null) {
                        C24750yX.A0O("completionHandler");
                        throw C0RU.createAndThrow();
                    }
                    c27521Cwd4.A00(cka.name());
                    this.A09 = null;
                } else if (cka2 == CKA.A05) {
                    C27521Cwd c27521Cwd5 = this.A06;
                    if (c27521Cwd5 == null) {
                        C24750yX.A0O("completionHandler");
                        throw C0RU.createAndThrow();
                    }
                    c27521Cwd5.A00("PENDING");
                    this.A09 = null;
                }
            }
        }
    }
}

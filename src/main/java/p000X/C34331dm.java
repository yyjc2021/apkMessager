package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.capability.plugins.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1dm */
/* loaded from: classes2.dex */
public final class C34331dm {
    public Capabilities A00;
    public final Context A01;
    public final Set A05;
    public final C273418w A04 = C273318u.A00(65552);
    public final C273418w A03 = C273318u.A00(68495);
    public final C273418w A02 = C273518x.A00(68496);

    public C34331dm() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = AbstractC061004r.A0G(new Integer[]{0, 1});
    }

    @NeverInline
    public static final C34351do A00(FbUserSession fbUserSession) {
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return null;
        }
        return (C34351do) C1C7.A05(fbUserSession, 67364);
    }

    public static final Capabilities A01(Capabilities capabilities) {
        Parcelable.Creator creator = Capabilities.CREATOR;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) capabilities);
        C24750yX.A0C(immutableListM411of);
        C34441dx c34441dxA00 = C1DG.A00(immutableListM411of);
        c34441dxA00.A02(capabilities);
        C34461dz c34461dz = ((C34451dy) C1Y5.A00("com_facebook_messaging_capability_plugins_interfaces_accountcapabilitycomputation_AccountCapabilityComputationSpec", "All", new Object[]{c34441dxA00})).A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c34461dz.A00;
        c1ye.A05("messaging.capability.accountcapabilitycomputation.AccountCapabilityComputationSpec", "compute");
        c1ye.A00();
        return new Capabilities(c34441dxA00.A00);
    }

    @NeverInline
    public final int A02() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
        this.A02.A00.get();
        return C34411du.A00(fbUserSessionA06);
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x012c, code lost:
    
        if (p000X.C34341dn.A00() != false) goto L118;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(FbUserSession fbUserSession, int i) {
        Capabilities capabilitiesA01;
        String str;
        C34351do c34351doA00;
        C34351do c34351doA002;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        C34351do c34351doA003 = A00(fbUserSession);
        if (c34351doA003 == null) {
            capabilitiesA01 = this.A00;
            if (capabilitiesA01 == null) {
                capabilitiesA01 = A01(((C34411du) C273418w.A0D(this.A02)).A01(fbUserSession));
            }
            this.A00 = capabilitiesA01;
        } else {
            this.A00 = null;
            UserKey userKey = (UserKey) AbstractC272018e.A05(66272);
            if (userKey != null && (str = userKey.f3830id) != null && str.length() != 0 && (((c34351doA00 = A00(fbUserSession)) == null || c34351doA00.A00 == null) && (c34351doA002 = A00(fbUserSession)) != null)) {
                Context context = this.A01;
                String str2 = userKey.f3830id;
                C24750yX.A0C(str2);
                C34381dr c34381dr = new C34381dr((C34361dp) C1Y5.A00("com_facebook_messaging_capability_plugins_interfaces_accountcapabilities_AccountCapabilityStoreSpec", "All", new Object[]{fbUserSession, context, Long.valueOf(Long.parseLong(str2))}));
                C34371dq c34371dq = c34381dr.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c34371dq.A03;
                c1ye.A05("messaging.capability.accountcapabilities.AccountCapabilityStoreSpec", "init");
                try {
                    if (C34371dq.A00(c34371dq)) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.capability.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation", "init");
                            try {
                                MsysAccountCapabilitiesStoreImplementation msysAccountCapabilitiesStoreImplementation = c34371dq.A00;
                                long j = c34371dq.A02;
                                msysAccountCapabilitiesStoreImplementation.A00 = j;
                                FbUserSession fbUserSession2 = msysAccountCapabilitiesStoreImplementation.A03;
                                AbstractC45281yp.A00(msysAccountCapabilitiesStoreImplementation.A04, (C4GJ) AbstractC29061Hl.A06(fbUserSession2, 16585));
                                C34N c34n = (C34N) AbstractC29061Hl.A06(fbUserSession2, 99774);
                                msysAccountCapabilitiesStoreImplementation.A01 = c34n;
                                if (c34n == null) {
                                    C24750yX.A0O("mailboxAccountInformation");
                                    throw C0RU.createAndThrow();
                                }
                                C72013Sm c72013Sm = new MailboxCallback() { // from class: X.3Sm
                                    @Override // com.facebook.msys.mca.MailboxCallback
                                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                    }
                                };
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c34n, 0);
                                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c72013Sm);
                                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C35636Gwl(0, j, c34n, mailboxFutureImplA06), false);
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    c1ye.A00();
                    C34401dt c34401dt = new C34401dt(fbUserSession, this);
                    atomicInteger.getAndIncrement();
                    c1ye.A05("messaging.capability.accountcapabilities.AccountCapabilityStoreSpec", "observeCapabilities");
                    if (C34371dq.A00(c34371dq)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.capability.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation", "observeCapabilities");
                        try {
                            try {
                                c34371dq.A00.A00(c34401dt);
                                C18P.A18(c1ye);
                            } catch (Throwable th2) {
                                C18P.A18(c1ye);
                                throw th2;
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    c1ye.A00();
                    c34351doA002.A00 = c34381dr;
                } catch (Throwable th3) {
                    c1ye.A00();
                    throw th3;
                }
            }
            capabilitiesA01 = c34351doA003.A02;
            if (capabilitiesA01 != null && this.A05.contains(Integer.valueOf(A02()))) {
                c0m4.get();
            }
            capabilitiesA01 = c34351doA003.A01;
            if (capabilitiesA01 == null) {
                capabilitiesA01 = A01(((C34411du) this.A02.A00.get()).A01(fbUserSession));
            }
            c34351doA003.A01 = capabilitiesA01;
        }
        if (capabilitiesA01 == null) {
            C24750yX.A0K(capabilitiesA01, "null cannot be cast to non-null type com.facebook.xapp.messaging.capability.vector.Capabilities");
            throw C0RU.createAndThrow();
        }
        return capabilitiesA01.A00(i);
    }
}

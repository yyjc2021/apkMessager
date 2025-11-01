package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.sdk.mca.MailboxSDK$TamThreadCreationOptions;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* renamed from: X.5Q4 */
/* loaded from: classes4.dex */
public final class C5Q4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;

    public C5Q4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 65700);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 99116);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66937);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65701);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 81934);
        this.A09 = C273518x.A00(68032);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 66058);
        this.A01 = C273318u.A00(16441);
        this.A02 = C273518x.A00(65727);
    }

    public static final C183488kJ A00(ThreadKey threadKey, C5Q4 c5q4, MailboxCallback mailboxCallback, boolean z, boolean z2, boolean z3) throws ExecutionException, InterruptedException {
        if (!threadKey.A15() && !threadKey.A1O()) {
            return null;
        }
        C1070751e c1070751eA01 = ((C37771kB) c5q4.A05.A00.get()).A01(Long.valueOf(threadKey.A01), AbstractC33121bL.A08(threadKey), String.valueOf(threadKey.A0x()), null, 4096, -1, -1, 0L, z, z2, z2, false, true, true, false, z3);
        if (mailboxCallback != null) {
            c1070751eA01.addResultCallback(mailboxCallback);
            return null;
        }
        try {
            Object obj = c1070751eA01.get();
            C24750yX.A0C(obj);
            return (C183488kJ) obj;
        } catch (InterruptedException e) {
            throw C18N.A0r("getOrcaThreadViewData failed: Error while getting thread for threadPk", e);
        } catch (ExecutionException e2) {
            throw C18N.A0r("getOrcaThreadViewData failed: Error while getting thread for threadPk", e2);
        }
    }

    @NeverInline
    public static final C37781kC A01(C5Q4 c5q4) {
        return (C37781kC) c5q4.A0A.A00.get();
    }

    public static final SettableFuture A02(C5Q4 c5q4, int i, long j, long j2) {
        SettableFuture settableFutureA0f = C18N.A0f();
        SettableFuture settableFutureA0f2 = C18N.A0f();
        C9T0 c9t0 = (C9T0) C273418w.A0D(c5q4.A04);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9t0.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59025Tgw(c9t0, mailboxFutureImplA04, 4096, i, j, j2), false);
        mailboxFutureImplA04.addResultCallback(new C187738sR(settableFutureA0f2, c5q4, 17));
        C273418w.A0J(c5q4.A01, new C8sM(settableFutureA0f, 7), settableFutureA0f2);
        return settableFutureA0f;
    }

    public static final SettableFuture A03(C5Q4 c5q4, MailboxCallback mailboxCallback, int i, long j) {
        SettableFuture settableFutureA0f = C18N.A0f();
        SettableFuture settableFutureA0f2 = C18N.A0f();
        A01(c5q4).A02(j).addResultCallback(new C187358rd(settableFutureA0f2, 10));
        C273418w.A0J(c5q4.A01, new C28521DcB(c5q4, mailboxCallback, settableFutureA0f, i, j), settableFutureA0f2);
        return settableFutureA0f;
    }

    public static final void A04(C5Q4 c5q4, C5Q8 c5q8, long j) {
        C273418w.A06(c5q4.A02).DBJ("MsysSDKCreateEncryptedThread", AbstractC10760Rg.A0X("Failed to create encrypted thread. - threadKey ", j, c5q8 == null ? ", result is null" : c5q8.A00 == null ? ", result.threadKey is null" : c5q8.A01 == null ? ", result.threadPk is null" : ", result.operationSuccess is false"), 1);
    }

    public static final void A05(C5Q4 c5q4, SettableFuture settableFuture, Number number) {
        C37771kB c37771kB = (C37771kB) c5q4.A05.A00.get();
        String strA00 = C5Q9.A00("AdvancedCrypto");
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("loadTamThreadForThreadFbid", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C5QA(c1070751e, c37771kB, number, strA00, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        c1070751e.addResultCallback(new C30190ECh(settableFuture, c5q4, 6));
    }

    public final ThreadSummary A06(ThreadKey threadKey) throws ExecutionException, InterruptedException {
        C183488kJ c183488kJA00 = A00(threadKey, this, null, true, false, false);
        if (c183488kJA00 == null) {
            return null;
        }
        C112335Oa c112335Oa = c183488kJA00.A05;
        return ((C45G) C273418w.A0D(this.A08)).A07(C5SN.A00(c183488kJA00.A00, null, c183488kJA00.A01, c183488kJA00.A02, null, c112335Oa, null, null)).A00;
    }

    public final ThreadSummary A07(ImmutableSet immutableSet) {
        C24750yX.A0G(immutableSet, 0);
        try {
            return (ThreadSummary) A08(immutableSet, null).get();
        } catch (InterruptedException e) {
            throw C18N.A0r("Execution is interrupted while getting thread for participants", e);
        } catch (ExecutionException e2) {
            boolean z = e2.getCause() instanceof RuntimeException;
            Throwable cause = e2.getCause();
            if (!z) {
                throw AnonymousClass001.A0U(cause);
            }
            C24750yX.A0F(cause);
            throw cause;
        }
    }

    public final SettableFuture A08(final ImmutableSet immutableSet, String str) {
        C1070751e c1070751eA03;
        MailboxCallback c35641Gwq;
        C24750yX.A0G(immutableSet, 0);
        final SettableFuture settableFuture = new SettableFuture();
        FbUserSession fbUserSession = this.A00;
        final boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039856094L);
        ArrayList arrayList = new ArrayList();
        C4GG it = immutableSet.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            UserKey userKey = ((User) it.next()).A0n;
            if (userKey.type != EnumC27841Bf.FACEBOOK) {
                throw AbstractC93744aC.A0V();
            }
            String str2 = userKey.f3830id;
            C24750yX.A0C(str2);
            arrayList.add(Long.valueOf(Long.parseLong(str2)));
        }
        Long lValueOf = Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A02));
        if (!arrayList.contains(lValueOf)) {
            arrayList.add(lValueOf);
        }
        if (arrayList.size() > 2) {
            int iHashCode = AbstractC066106z.A00().hashCode();
            AbstractC34434GRt.A00(iHashCode);
            AbstractC34434GRt.A01(iHashCode, "group_size", arrayList.size());
            AbstractC34434GRt.A03(iHashCode, "is_pending_group", true);
            AbstractC34434GRt.A02(iHashCode, ECE.A00(166), C2M9.A01.toString());
            C877146l c877146l = (C877146l) C273418w.A0D(this.A06);
            String strA00 = str == null ? null : C5Q9.A00(str);
            MailboxSDK$TamThreadCreationOptions mailboxSDK$TamThreadCreationOptions = new MailboxSDK$TamThreadCreationOptions();
            mailboxSDK$TamThreadCreationOptions.isPlaceholder = true;
            c1070751eA03 = c877146l.A02(null, mailboxSDK$TamThreadCreationOptions, strA00, arrayList);
            c35641Gwq = new C35641Gwq(this, settableFuture, arrayList, iHashCode, zAc4);
        } else {
            c1070751eA03 = ((C877146l) this.A06.A00.get()).A03(Long.valueOf(C5Q5.A00(immutableSet)));
            c35641Gwq = new MailboxCallback(this) { // from class: X.5Q7
                public final /* synthetic */ C5Q4 A00;

                {
                    this.A00 = this;
                }

                @Override // com.facebook.msys.mca.MailboxCallback
                public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws ExecutionException, InterruptedException {
                    C5Q8 c5q8 = (C5Q8) obj;
                    if (c5q8 != null) {
                        Number number = c5q8.A00;
                        Number number2 = c5q8.A01;
                        if (number != null && ((number2 != null || !zAc4) && c5q8.A02)) {
                            boolean z = zAc4;
                            C5Q4 c5q4 = this.A00;
                            if (!z) {
                                C5Q4.A05(c5q4, settableFuture, number);
                                return;
                            }
                            if (number2 == null) {
                                C24750yX.A0F(number2);
                            }
                            C5Q4.A00(ThreadKey.A02(number2.longValue()), c5q4, new C187738sR(new C186608qJ(settableFuture, 41), c5q4, 16), true, false, true);
                            return;
                        }
                    }
                    C5Q4.A04(this.A00, c5q8, C5Q5.A00(immutableSet));
                    settableFuture.set(null);
                }
            };
        }
        c1070751eA03.addResultCallback(c35641Gwq);
        return settableFuture;
    }

    public final void A09() {
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A03);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeature);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C30190ECh(mailboxFeature, mailboxFutureImplA04, 0));
        mailboxFutureImplA04.addResultCallback(new MailboxCallback() { // from class: X.7cz
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                Number number;
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (number = (Number) mailboxNullable.value) == null) {
                    return;
                }
                int iIntValue = number.intValue();
                synchronized (C5QC.A01) {
                    C5QC.A00 = iIntValue;
                }
            }
        });
    }

    public final void A0A() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", C18M.A00(667));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        C37781kC c37781kCA01 = A01(this);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kCA01.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientSpamMessageFetch");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59009Tgg(iA02, 1, c37781kCA01, c1070751eA07, privacyContextNewPrivacyContextNative), false), iA02);
    }
}

package p000X;

import com.encryptedbackups.statemanager.model.FetchAutoRestoreStatusException;
import com.encryptedbackups.statemanager.model.NaiveParseRecoveryCodeException;
import com.encryptedbackups.statemanager.model.PersistOnboardingDecisionException;
import com.encryptedbackups.statemanager.model.PersistOnboardingStageException;
import com.encryptedbackups.statemanager.model.RemoveVirtualDeviceException;
import com.encryptedbackups.statemanager.model.TPIDException;
import com.encryptedbackups.statemanager.model.ValidateRecoveryCodeException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkS */
/* loaded from: classes6.dex */
public final class C22366AkS implements MailboxCallback {

    /* renamed from: $t */
    public final int f852$t;
    public final Object A00;

    public C22366AkS(Object obj, int i) {
        this.f852$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0026, code lost:
    
        if (r1 != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Object obj, Object obj2) {
        int i;
        C22366AkS c22366AkS = (C22366AkS) obj;
        Number number = (Number) obj2;
        if (number == null) {
            C22I.A01((C22I) c22366AkS.A00, new FetchAutoRestoreStatusException());
            return;
        }
        int iIntValue = number.intValue();
        Integer[] numArrA1b = AbstractC22354AkF.A1b();
        int length = numArrA1b.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                Integer num = numArrA1b[i2];
                switch (num.intValue()) {
                    case 1:
                        i = 1;
                        break;
                    case 2:
                        i = -1;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == iIntValue) {
                    int iIntValue2 = num.intValue();
                    boolean z = iIntValue2 == 1;
                    ((C22I) c22366AkS.A00).A05(new C93844aN(Boolean.valueOf(z)));
                    return;
                }
                i2++;
            }
        }
        C22I.A01((C22I) c22366AkS.A00, new FetchAutoRestoreStatusException());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Object obj, Object obj2) {
        String str;
        String str2;
        C22I c22i;
        Object objA00;
        C22366AkS c22366AkS = (C22366AkS) obj;
        CT9 ct9 = (CT9) obj2;
        Number number = null;
        if (ct9 != null) {
            str = ct9.A02;
            str2 = ct9.A01;
            number = ct9.A00;
        } else {
            str = null;
            str2 = null;
        }
        if (str == null || str2 == null || number == null) {
            C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups validateRecoveryCode fails.");
            if (C24750yX.areEqual(number, 1)) {
                c22i = (C22I) c22366AkS.A00;
                C24750yX.A0G(number, 3);
                CZ2 cz2 = new CZ2();
                cz2.A02 = str;
                cz2.A01 = str2;
                cz2.A00 = number;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = new C93844aN(cz2);
            } else {
                c22i = (C22I) c22366AkS.A00;
                objA00 = C23227AzL.A00(new ValidateRecoveryCodeException());
            }
        }
        c22i.A05(objA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x02bc A[ADDED_TO_REGION] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22I c22i;
        Object objA00;
        Object obj2;
        String str;
        Mailbox mailbox;
        InterfaceC76223ei interfaceC76223ei;
        C22E c22e;
        InterfaceC76223ei interfaceC76223ei2;
        boolean z;
        boolean z2;
        Object obj3;
        int i;
        Mailbox mailbox2;
        InterfaceC76223ei interfaceC76223ei3;
        switch (this.f852$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                obj2 = mailboxNullable.value;
                c22i = (C22I) this.A00;
                objA00 = obj2 == null ? new C23227AzL(null) : new C93844aN(obj2);
                c22i.A05(objA00);
                break;
            case 1:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null) {
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new TPIDException());
                    c22i.A05(objA00);
                    break;
                }
                c22i = (C22I) this.A00;
                c22i.A05(objA00);
                break;
            case 2:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (obj2 = mailboxNullable3.value) == null) {
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(null);
                    c22i.A05(objA00);
                    break;
                }
                c22i = (C22I) this.A00;
                c22i.A05(objA00);
                break;
            case 3:
                A00(this, obj);
                break;
            case 4:
                c22i = (C22I) this.A00;
                if (obj == null) {
                    obj = C18N.A0g();
                }
                objA00 = new C93844aN(obj);
                c22i.A05(objA00);
                break;
            case 5:
                CS1 cs1 = (CS1) obj;
                String str2 = null;
                if (cs1 != null) {
                    str = cs1.A01;
                    str2 = cs1.A00;
                } else {
                    str = null;
                }
                if (str == null || str2 == null) {
                    C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups naiveParseRecoveryCode fails.");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new NaiveParseRecoveryCodeException());
                } else {
                    c22i = (C22I) this.A00;
                    C26213CYu c26213CYu = new C26213CYu();
                    c26213CYu.A01 = str;
                    c26213CYu.A00 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA00 = new C93844aN(c26213CYu);
                }
                c22i.A05(objA00);
                break;
            case 6:
                boolean zA1U = AnonymousClass001.A1U(obj);
                c22i = (C22I) this.A00;
                if (zA1U) {
                    obj2 = C0Es.A00;
                    c22i.A05(objA00);
                    break;
                } else {
                    objA00 = C23227AzL.A00(new PersistOnboardingDecisionException());
                    c22i.A05(objA00);
                }
            case 7:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                c22i = (C22I) this.A00;
                objA00 = zBooleanValue ? new C93844aN(bool) : C23227AzL.A00(new PersistOnboardingStageException());
                c22i.A05(objA00);
                break;
            case 8:
            case 21:
            case 23:
                mailbox = (Mailbox) obj;
                interfaceC76223ei = (InterfaceC76223ei) this.A00;
                mailbox.addStoredProcedureChangedListener(interfaceC76223ei);
                break;
            case 9:
                c22i = (C22I) this.A00;
                objA00 = new C93844aN(obj);
                c22i.A05(objA00);
                break;
            case 10:
                if (AnonymousClass001.A1U(obj)) {
                    c22i = (C22I) this.A00;
                    obj2 = EnumC25932CKe.A02;
                    c22i.A05(objA00);
                    break;
                } else {
                    C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups removeVirtualDevice fails.");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new RemoveVirtualDeviceException());
                    c22i.A05(objA00);
                }
            case 11:
                A01(this, obj);
                break;
            case 12:
                if (((MailboxNullable) obj).value != null && (interfaceC76223ei2 = (c22e = (C22E) this.A00).A06) != null) {
                    C4GJ mailboxProvider = c22e.A05.getMailboxProvider();
                    if (mailboxProvider == null) {
                        C24750yX.A0F(mailboxProvider);
                    }
                    mailboxProvider.A09(new C22388Ako(interfaceC76223ei2, 5));
                    break;
                }
                break;
            case 13:
                ((C2X2) this.A00).A07.A00(((Boolean) obj).booleanValue() ? C0RG.A00 : C0RG.A01);
                break;
            case 14:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                boolean z3 = false;
                C24750yX.A0G(mailboxNullable4, 0);
                Object obj4 = mailboxNullable4.value;
                if (obj4 != null) {
                    ECS ecs = (ECS) obj4;
                    C471725o c471725o = (C471725o) this.A00;
                    Iterable iterableA09 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                    if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
                        Iterator it = iterableA09.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (ecs.mResultSet.getInteger(AbstractC22352AkD.A03(it), 1) == 24) {
                                    long jA02 = c471725o.A02();
                                    if (jA02 >= 0) {
                                        if (C273418w.A00(c471725o.A01) - jA02 > TimeUnit.SECONDS.toMillis(C18N.A0A(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(c471725o.A03), 36597201601105648L))) {
                                            z3 = false;
                                        } else {
                                            Iterable iterableA14 = AbstractC22359AkK.A14(ecs);
                                            if ((iterableA14 instanceof Collection) && ((Collection) iterableA14).isEmpty()) {
                                                z = false;
                                                boolean zA1O = AnonymousClass001.A1O(C18N.A04(ecs));
                                                if (z) {
                                                }
                                            } else {
                                                Iterator it2 = iterableA14.iterator();
                                                while (it2.hasNext()) {
                                                    if (ecs.mResultSet.getInteger(AbstractC22352AkD.A03(it2), 1) == 24) {
                                                        z = true;
                                                        boolean zA1O2 = AnonymousClass001.A1O(C18N.A04(ecs));
                                                        if (z && !zA1O2) {
                                                            if (c471725o.A02() < 0) {
                                                                c471725o.A03(C273418w.A00(c471725o.A01));
                                                            }
                                                            z3 = true;
                                                        }
                                                    }
                                                }
                                                z = false;
                                                boolean zA1O22 = AnonymousClass001.A1O(C18N.A04(ecs));
                                                if (z) {
                                                    z3 = false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C471725o.A01(c471725o, z3);
                    break;
                }
                break;
            case 15:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable5, 0);
                Object obj5 = mailboxNullable5.value;
                if (obj5 != null) {
                    ECS ecs2 = (ECS) obj5;
                    boolean z4 = false;
                    Iterable iterableA092 = AbstractC066207a.A09(0, C18N.A04(ecs2));
                    if (!(iterableA092 instanceof Collection) || !((Collection) iterableA092).isEmpty()) {
                        Iterator it3 = iterableA092.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (ecs2.mResultSet.getInteger(AbstractC22352AkD.A03(it3), 1) == 7) {
                                    z4 = true;
                                }
                            }
                        }
                    }
                    CVN cvn = (CVN) this.A00;
                    AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(cvn.A03), cvn.A01, z4);
                    break;
                }
                break;
            case 16:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable6, 0);
                Object obj6 = mailboxNullable6.value;
                if (obj6 != null) {
                    ECS ecs3 = (ECS) obj6;
                    Iterable iterableA093 = AbstractC066207a.A09(0, ecs3.mResultSet.getCount());
                    if (!(iterableA093 instanceof Collection) || !((Collection) iterableA093).isEmpty()) {
                        Iterator it4 = iterableA093.iterator();
                        while (it4.hasNext()) {
                            if (ecs3.mResultSet.getInteger(((AbstractC09700Me) it4).A00(), 1) == 9) {
                                C471925q c471925q = (C471925q) this.A00;
                                C78593kx c78593kx = (C78593kx) c471925q.A05.A00.get();
                                FbUserSession fbUserSession = c471925q.A01;
                                C0M4 c0m4 = c78593kx.A03.A00;
                                if (((C78603ky) c0m4.get()).A00()) {
                                    C0M4 c0m42 = c78593kx.A02.A00;
                                    z2 = false;
                                    if (((AnonymousClass223) c0m42.get()).A05() == EnumC78943li.A04) {
                                        long jA00 = C78593kx.A00(c78593kx);
                                        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m42.get()).A06();
                                        C1DO c1do = C1DO.A07;
                                        C24750yX.A0D(c1do);
                                        long jA03 = AbstractC065506r.A03(C06q.A06, ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201597239015L));
                                        if (jA00 >= 0) {
                                            i = ((((InterfaceC17960lN) c78593kx.A00.A00.get()).now() - jA00) > C065606s.A04(jA03) ? 1 : ((((InterfaceC17960lN) c78593kx.A00.A00.get()).now() - jA00) == C065606s.A04(jA03) ? 0 : -1));
                                        }
                                        z2 = true;
                                        if (C78593kx.A00(c78593kx) < 0) {
                                            obj3 = c78593kx.A00.A00.get();
                                            C78593kx.A02(c78593kx, ((InterfaceC17960lN) obj3).now());
                                        }
                                    } else {
                                        i = ((((InterfaceC17960lN) c78593kx.A00.A00.get()).now() - ((C22F) c78593kx.A04.A00.get()).A0B()) > C78593kx.A01(c78593kx) ? 1 : ((((InterfaceC17960lN) c78593kx.A00.A00.get()).now() - ((C22F) c78593kx.A04.A00.get()).A0B()) == C78593kx.A01(c78593kx) ? 0 : -1));
                                    }
                                    if (i < 0) {
                                        z2 = true;
                                        if (C78593kx.A00(c78593kx) < 0) {
                                        }
                                    }
                                } else if (((C78603ky) c0m4.get()).A01(fbUserSession)) {
                                    C0M4 c0m43 = c78593kx.A00.A00;
                                    z2 = false;
                                    if (((InterfaceC17960lN) c0m43.get()).now() - ((C22F) c78593kx.A04.A00.get()).A0B() < C78593kx.A01(c78593kx)) {
                                        z2 = true;
                                        if (C78593kx.A00(c78593kx) < 0) {
                                            obj3 = c0m43.get();
                                            C78593kx.A02(c78593kx, ((InterfaceC17960lN) obj3).now());
                                        }
                                    }
                                } else {
                                    C0M4 c0m44 = c78593kx.A01.A00;
                                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m44.get();
                                    C28061Ce c28061Ce = C1DM.A6Q;
                                    C0M4 c0m45 = c78593kx.A05.A00;
                                    z2 = false;
                                    if (!fbSharedPreferences.Ac7(AbstractC462821t.A01((C462721s) c0m45.get(), c28061Ce), false)) {
                                        long jA002 = C78593kx.A00(c78593kx);
                                        if (jA002 < 0) {
                                            C78593kx.A02(c78593kx, ((InterfaceC17960lN) c78593kx.A00.A00.get()).now());
                                        } else {
                                            long jA01 = C78593kx.A01(c78593kx);
                                            if (jA01 > 0) {
                                                long jNow = (((InterfaceC17960lN) c78593kx.A00.A00.get()).now() - jA002) / jA01;
                                                if (jNow >= 1) {
                                                    if (jNow >= 2) {
                                                        if (jNow >= 3) {
                                                            ((FbSharedPreferences) c0m44.get()).edit().putBoolean(AbstractC462821t.A01((C462721s) c0m45.get(), c28061Ce), true).commitImmediately();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z2 = true;
                                    }
                                }
                                C471925q.A01(c471925q, z2);
                                break;
                            }
                        }
                    }
                    C471925q.A01((C471925q) this.A00, false);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
            case 22:
            default:
                mailbox2 = (Mailbox) obj;
                interfaceC76223ei3 = (InterfaceC76223ei) this.A00;
                mailbox2.removeStoredProcedureChangedListener(interfaceC76223ei3);
                break;
            case 19:
                mailbox = (Mailbox) obj;
                interfaceC76223ei = ((C96934gO) this.A00).A02;
                mailbox.addStoredProcedureChangedListener(interfaceC76223ei);
                break;
            case 20:
                mailbox2 = (Mailbox) obj;
                interfaceC76223ei3 = ((C96934gO) this.A00).A02;
                mailbox2.removeStoredProcedureChangedListener(interfaceC76223ei3);
                break;
        }
    }
}

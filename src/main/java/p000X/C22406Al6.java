package p000X;

import com.encryptedbackups.statemanager.model.InitializeRestoreException;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.presence.api.model.ColorFilterGlobalSetting;
import com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnReactMutationFailure;
import com.facebook.xapp.messaging.composer.broadcast.threadview.reactions.events.OnReactMutationSuccess;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al6 */
/* loaded from: classes6.dex */
public final class C22406Al6 implements MailboxCallback {

    /* renamed from: $t */
    public final int f886$t;
    public final Object A00;

    @NeverInline
    public C22406Al6(Object obj, int i) {
        this.f886$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x02fa, code lost:
    
        if (r0.equals(0) != false) goto L321;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22I c22i;
        Object objA00;
        int i;
        Integer num;
        Object obj2;
        C1CI c1ciA07;
        Runnable runnableC22804Arx;
        Integer nullableInteger;
        InterfaceC875945w interfaceC875945w;
        InterfaceC872644c interfaceC872644c;
        Long lValueOf;
        String string;
        switch (this.f886$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Object obj3 = mailboxNullable.value;
                c22i = (C22I) this.A00;
                obj2 = obj3;
                objA00 = obj3 == null ? new C23227AzL(null) : new C93844aN(obj2);
                c22i.A05(objA00);
                return;
            case 1:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                Object obj4 = mailboxNullable2.value;
                if (obj4 != null) {
                    num = 0;
                    break;
                }
                c22i = (C22I) this.A00;
                objA00 = C23227AzL.A00(new InitializeRestoreException());
                c22i.A05(objA00);
                return;
            case 2:
                ((C22I) this.A00).A03();
                return;
            case 3:
                Number number = (Number) obj;
                if (number == null) {
                    C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "enterOneTimeCode failed");
                    C22I.A01((C22I) this.A00, new C26027COu());
                    return;
                }
                int iIntValue = number.intValue();
                for (Integer num2 : C0RG.A00(8)) {
                    switch (num2.intValue()) {
                        case 1:
                            i = -1;
                            break;
                        case 2:
                            i = -2;
                            break;
                        case 3:
                            i = -3;
                            break;
                        case 4:
                            i = -4;
                            break;
                        case 5:
                            i = -5;
                            break;
                        case 6:
                            i = -6;
                            break;
                        case 7:
                            i = -7;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i == iIntValue) {
                        C22I c22i2 = (C22I) this.A00;
                        C26065CQi c26065CQi = new C26065CQi();
                        c26065CQi.A00 = num2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22i2.A05(new C93844aN(c26065CQi));
                        return;
                    }
                }
                C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "enterOneTimeCode failed with unknown status");
                C22I.A01((C22I) this.A00, new C26027COu());
                return;
            case 4:
                C26127CSy c26127CSy = (C26127CSy) obj;
                Number number2 = c26127CSy.A00;
                String str = c26127CSy.A01;
                if (number2 == null || str == null) {
                    C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "generateOneTimeCode failed");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new C26028COv());
                    c22i.A05(objA00);
                    return;
                }
                c22i = (C22I) this.A00;
                long jLongValue = number2.longValue();
                C26214CYv c26214CYv = new C26214CYv();
                c26214CYv.A00 = jLongValue;
                c26214CYv.A01 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj2 = c26214CYv;
                c22i.A05(objA00);
                return;
            case 5:
                if (obj == null) {
                    C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "loadCodeRequested failed");
                    return;
                }
                C5LH c5lh = (C5LH) this.A00;
                InterfaceC76223ei interfaceC76223ei = c5lh.A01;
                if (interfaceC76223ei != null) {
                    C4GJ mailboxProvider = c5lh.A02.getMailboxProvider();
                    if (mailboxProvider == null) {
                        throw C18N.A0j();
                    }
                    C22388Ako.A05(mailboxProvider, interfaceC76223ei, 10);
                    return;
                }
                return;
            case 6:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                num = bool;
                if (!zBooleanValue) {
                    C18960nH.A0E("EncryptedBackupOneTimeCodeStorageManager", "listenForPakeMessages failed");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new C26029COw());
                    c22i.A05(objA00);
                    return;
                }
                c22i = (C22I) this.A00;
                obj2 = num;
                c22i.A05(objA00);
                return;
            case 7:
                C25758CBw c25758CBw = (C25758CBw) ((MailboxNullable) obj).value;
                if (c25758CBw != null) {
                    PersistentNavigationComposerLifecycleImplementation persistentNavigationComposerLifecycleImplementation = (PersistentNavigationComposerLifecycleImplementation) this.A00;
                    C183598kV c183598kV = (C183598kV) AbstractC29061Hl.A06(persistentNavigationComposerLifecycleImplementation.A00, 67361);
                    if (c25758CBw.mResultSet.getCount() <= 0 || !c25758CBw.mResultSet.getBoolean(0, 4)) {
                        AbstractC42681u7.A02(null, null, new C8q5(c183598kV, null, 5), c183598kV, 3);
                    } else {
                        InterfaceC880948m interfaceC880948m = c183598kV.A01;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        c183598kV.A01 = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C22429AlT(c183598kV, null, 45), c183598kV);
                    }
                    int iIntValue2 = (c25758CBw.mResultSet.getCount() <= 0 || (nullableInteger = c25758CBw.mResultSet.getNullableInteger(0, 8)) == null) ? 0 : nullableInteger.intValue();
                    if (c25758CBw.mResultSet.getCount() <= 0 || (!c25758CBw.mResultSet.getBoolean(0, 1) && iIntValue2 <= 0)) {
                        c1ciA07 = (C1CI) persistentNavigationComposerLifecycleImplementation.A01.A00.get();
                        runnableC22804Arx = new RunnableC22804Arx(persistentNavigationComposerLifecycleImplementation);
                    } else {
                        c1ciA07 = C273418w.A07(persistentNavigationComposerLifecycleImplementation.A01);
                        runnableC22804Arx = new RunnableC28792Dgr(c25758CBw, persistentNavigationComposerLifecycleImplementation, iIntValue2);
                    }
                    c1ciA07.A06(runnableC22804Arx);
                    return;
                }
                return;
            case 8:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                C120025lF c120025lF = (C120025lF) this.A00;
                c120025lF.A04.A00(zBooleanValue2 ? C0RG.A00 : C0RG.A01);
                c120025lF.A03.COy();
                return;
            case 9:
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                AbstractC22555Ana.A02(((C120055lI) this.A00).A02.A00, 7L, null, 10L, 32L);
                return;
            case 10:
                C24750yX.A0G(obj, 0);
                return;
            case 11:
                ((Function1) this.A00).invoke(obj);
                return;
            case 12:
            case 13:
            default:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable3, 0);
                Object obj5 = mailboxNullable3.value;
                if (obj5 != null) {
                    ((AnonymousClass794) this.A00).A09(obj5);
                    return;
                }
                return;
            case 14:
                ((Mailbox) obj).addStoredProcedureChangedListener(((C5OK) this.A00).A03);
                return;
            case 15:
                ((Mailbox) obj).removeStoredProcedureChangedListener(((C5OK) this.A00).A03);
                return;
            case 16:
                int iIntValue3 = ((C22547AnR) obj).A00.intValue();
                if (iIntValue3 < 2) {
                    ((C2S9) this.A00).A06(C28280DTa.A00, AbstractC165597oP.A00(634), iIntValue3 + 1);
                    return;
                }
                return;
            case 17:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null) {
                    ((AbstractC62992t9) this.A00).setException(AnonymousClass001.A0T(C18M.A00(38)));
                    return;
                }
                int iA04 = C18N.A04(ecsA0e);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (iA04 < 1) {
                    abstractC62992t9.setException(AnonymousClass001.A0T("Table contained no rows for this user"));
                    return;
                }
                int integer = ecsA0e.mResultSet.getInteger(0, 1);
                ColorFilterGlobalSetting colorFilterGlobalSetting = new ColorFilterGlobalSetting();
                colorFilterGlobalSetting.A00 = integer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC62992t9.set(colorFilterGlobalSetting);
                return;
            case 18:
                ((C141226jA) this.A00).A04.A00(((Boolean) obj).booleanValue() ? C0RG.A00 : C0RG.A01);
                return;
            case 19:
                int i2 = ((C5RU) obj).A00;
                if (i2 == 0) {
                    interfaceC875945w = ((C167487sb) this.A00).A02;
                    if (interfaceC875945w == null) {
                        return;
                    } else {
                        interfaceC872644c = OnReactMutationSuccess.A00;
                    }
                } else if (i2 != 1 || (interfaceC875945w = ((C167487sb) this.A00).A02) == null) {
                    return;
                } else {
                    interfaceC872644c = OnReactMutationFailure.A00;
                }
                interfaceC875945w.Cjl(interfaceC872644c);
                return;
            case 20:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) <= 0 || (lValueOf = Long.valueOf(AbstractC22353AkE.A06(ecsA0n))) == null) {
                    return;
                }
                C146536sj.A00((C146536sj) this.A00, lValueOf.toString());
                return;
            case 21:
                ECS ecsA0n2 = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n2 == null || C18N.A04(ecsA0n2) <= 0 || (string = ecsA0n2.mResultSet.getString(0, 0)) == null) {
                    return;
                }
                C146536sj.A00((C146536sj) this.A00, string);
                return;
        }
    }
}

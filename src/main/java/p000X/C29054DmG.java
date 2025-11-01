package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.contactstab.plugins.loader.customstatus.ContactsTabCustomStatusLoader;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.eventhandler.ThirdPartyChatsUsernameRevocationEventHandlerUtils;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbDefaultUpsellBottomSheetViewModel$Lce;
import com.facebook.messaging.encryptedbackups.defaulteb.bottomsheet.EbUpsellBsIntroFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.reminderv2.fragment.PinReminderConfirmFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.fragment.EbIrbProgressBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmG */
/* loaded from: classes6.dex */
public final class C29054DmG extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1474$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29054DmG(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1474$t = i;
        this.A01 = obj;
    }

    public static CBS A00(Object obj, C29054DmG c29054DmG) {
        C0AX.A01(obj);
        return CuckooApiManager.A00((CuckooApiManager) c29054DmG.A01);
    }

    public static Object A01(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf, int i) {
        return AbstractC42681u7.A00(interfaceC09350Kg, interfaceC09530Lf, new C29054DmG(obj, null, i));
    }

    public static Object A02(Object obj, C29054DmG c29054DmG) {
        C0AX.A01(obj);
        return c29054DmG.A01;
    }

    public static Object A03(Object obj, C29054DmG c29054DmG, InterfaceC12090Wz interfaceC12090Wz, int i, int i2) {
        C22412AlC c22412AlC = new C22412AlC(obj, i);
        c29054DmG.A00 = i2;
        return interfaceC12090Wz.collect(c22412AlC, c29054DmG);
    }

    @NeverInline
    public static void A04(Object obj, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C29054DmG(obj, interfaceC09350Kg, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C29054DmG(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f1474$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29054DmG) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1014:0x0a45 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x01d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:717:0x03d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:869:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:928:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:953:0x08f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:957:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:984:0x0965  */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA0t;
        boolean zBooleanValue;
        Boolean bool;
        C0AY c0ay;
        CBS cbsA00;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        int i;
        int iIntValue;
        String str;
        ECS ecsA0e;
        ECS ecs;
        DMU dmu;
        int size;
        C0AY c0ay2;
        Object objA08;
        int i2;
        Fragment fragment;
        Lifecycle.State state;
        InterfaceC09350Kg interfaceC09350Kg;
        int i3;
        C0AY c0ay3;
        Object objEmit;
        int i4;
        Fragment fragment2;
        Lifecycle.State state2;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i5;
        String str2;
        switch (this.f1474$t) {
            case 0:
                C0AY c0ay4 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(obj);
                    EB7 eb7 = (EB7) AbstractC29061Hl.A06(((ContactsTabCustomStatusLoader) this.A01).A01, 65623);
                    this.A00 = 1;
                    obj = eb7.ATl(this);
                    if (obj == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                ContactsTabCustomStatusLoader.A01((ContactsTabCustomStatusLoader) this.A01, (List) obj);
                return C0Es.A00;
            case 1:
                C0AY c0ay5 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    CBS cbsA002 = A00(obj, this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = cbsA002.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C22463Am3(cbsA002, mailboxFutureImplA042, 11), false);
                    this.A00 = 1;
                    obj = C2C2.A00(mailboxFutureImplA042, this);
                    if (obj == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0F(mailboxNullable);
                ECS ecs2 = (ECS) mailboxNullable.value;
                if (ecs2 == null) {
                    return null;
                }
                objA0t = AnonymousClass001.A0t();
                int iA04 = C18N.A04(ecs2);
                for (int i8 = 0; i8 < iA04; i8++) {
                    int integer = ecs2.mResultSet.getInteger(i8, 0);
                    String strA16 = AbstractC93734aB.A16(ecs2, i8, 1);
                    C24750yX.A0C(strA16);
                    String strA0o = AbstractC22357AkI.A0o(ecs2, i8);
                    C24750yX.A0C(strA0o);
                    objA0t.add(new BR7(strA16, strA0o, integer, true));
                }
                return objA0t;
            case 2:
                C0AY c0ay6 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    CuckooApiManager cuckooApiManager = (CuckooApiManager) A02(obj, this);
                    long jA05 = AbstractC22362AkN.A05(cuckooApiManager.A00);
                    CBS cbsA003 = CuckooApiManager.A00(cuckooApiManager);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = cbsA003.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                    C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rARm3, new C28276DSw(9, jA05, cbsA003, mailboxFutureImplA043), false);
                    this.A00 = 1;
                    obj = C2C2.A00(mailboxFutureImplA043, this);
                    if (obj == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                objA0t = ((MailboxNullable) obj).value;
                if (objA0t != 0) {
                    return objA0t;
                }
                return null;
            case 3:
                C0AY c0ay7 = C0AY.A02;
                int i10 = this.A00;
                zBooleanValue = true;
                if (i10 == 0) {
                    CBS cbsA004 = A00(obj, this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm4 = cbsA004.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rARm4);
                    MailboxFutureImpl mailboxFutureImplA045 = AbstractC62092re.A04(interfaceExecutorC879147rARm4);
                    AbstractC22360AkL.A1J(mailboxFutureImplA044, mailboxFutureImplA045, interfaceExecutorC879147rARm4, new C56253Rz5(3, cbsA004, mailboxFutureImplA044, mailboxFutureImplA045), false);
                    C4AO c4ao = new C5Qk(mailboxFutureImplA044, mailboxFutureImplA045).A01;
                    C24750yX.A0C(c4ao);
                    this.A00 = 1;
                    obj = C2C2.A00(c4ao, this);
                    if (obj == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                if (((C5RU) obj).A00 != 0) {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            case 4:
                C0AY c0ay8 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    CuckooApiManager cuckooApiManager2 = (CuckooApiManager) A02(obj, this);
                    CuckooApiManager.A01("fetch_integrator_list", null, null);
                    C4AO c4ao2 = CuckooApiManager.A00(cuckooApiManager2).A01().A01;
                    C24750yX.A0C(c4ao2);
                    this.A00 = 1;
                    obj = C2C2.A00(c4ao2, this);
                    if (obj == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i11 != 1) {
                        C0AX.A01(obj);
                        MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                        C24750yX.A0F(mailboxNullable2);
                        ecs = (ECS) mailboxNullable2.value;
                        if (ecs != null) {
                            return null;
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int iA042 = C18N.A04(ecs);
                        for (int i12 = 0; i12 < iA042; i12++) {
                            int integer2 = ecs.mResultSet.getInteger(i12, 0);
                            String strA162 = AbstractC93734aB.A16(ecs, i12, 1);
                            C24750yX.A0C(strA162);
                            String strA163 = AbstractC93734aB.A16(ecs, i12, 2);
                            C24750yX.A0C(strA163);
                            arrayListA0t.add(new BR7(strA162, strA163, integer2, ecs.mResultSet.getBoolean(i12, 3)));
                        }
                        return arrayListA0t;
                    }
                    C0AX.A01(obj);
                }
                C5RU c5ru = (C5RU) obj;
                int i13 = c5ru.A00;
                String str3 = c5ru.A02;
                Integer num = c5ru.A01;
                if (i13 != 0) {
                    CuckooApiManager.A01("fetch_integrator_list_failure", num, str3);
                    return null;
                }
                CuckooApiManager.A01("fetch_integrator_list_success", num, str3);
                CBS cbsA005 = CuckooApiManager.A00((CuckooApiManager) this.A01);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm5 = cbsA005.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA046 = AbstractC62092re.A04(interfaceExecutorC879147rARm5);
                C18P.A1A(mailboxFutureImplA046, interfaceExecutorC879147rARm5, new C22463Am3(cbsA005, mailboxFutureImplA046, 12), false);
                this.A00 = 2;
                obj = C2C2.A00(mailboxFutureImplA046, this);
                if (obj == c0ay8) {
                    return c0ay8;
                }
                MailboxNullable mailboxNullable22 = (MailboxNullable) obj;
                C24750yX.A0F(mailboxNullable22);
                ecs = (ECS) mailboxNullable22.value;
                if (ecs != null) {
                }
            case 5:
                C0AY c0ay9 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    CBS cbsA006 = A00(obj, this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm6 = cbsA006.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA047 = AbstractC62092re.A04(interfaceExecutorC879147rARm6);
                    C18P.A1A(mailboxFutureImplA047, interfaceExecutorC879147rARm6, new C22463Am3(cbsA006, mailboxFutureImplA047, 16), false);
                    this.A00 = 1;
                    obj = C2C2.A00(mailboxFutureImplA047, this);
                    if (obj == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 != null && (bool = (Boolean) mailboxNullable3.value) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 6:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                zBooleanValue = true;
                zBooleanValue = true;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    ecsA0e = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e != null || C18N.A04(ecsA0e) <= 0 || !ecsA0e.mResultSet.getBoolean(0, 0)) {
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
                cbsA00 = A00(obj, this);
                z = false;
                interfaceExecutorC879147rARm = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                i = 13;
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C22463Am3(cbsA00, mailboxFutureImplA04, i), z);
                this.A00 = zBooleanValue ? 1 : 0;
                obj = C2C2.A00(mailboxFutureImplA04, this);
                if (obj == c0ay) {
                    return c0ay;
                }
                ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            case 7:
                C0AY c0ay10 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    CuckooApiManager cuckooApiManager3 = (CuckooApiManager) A02(obj, this);
                    CuckooApiManager.A01("fetch_onboarding_state_for_opted_out_device", null, null);
                    CBS cbsA007 = CuckooApiManager.A00(cuckooApiManager3);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm7 = cbsA007.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA048 = AbstractC62092re.A04(interfaceExecutorC879147rARm7);
                    MailboxFutureImpl mailboxFutureImplA049 = AbstractC62092re.A04(interfaceExecutorC879147rARm7);
                    AbstractC22360AkL.A1J(mailboxFutureImplA048, mailboxFutureImplA049, interfaceExecutorC879147rARm7, new C56253Rz5(4, cbsA007, mailboxFutureImplA048, mailboxFutureImplA049), false);
                    C4AO c4ao3 = new C5Qk(mailboxFutureImplA048, mailboxFutureImplA049).A01;
                    C24750yX.A0C(c4ao3);
                    this.A00 = 1;
                    obj = C2C2.A00(c4ao3, this);
                    if (obj == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i16 != 1) {
                        C0AX.A01(obj);
                        Number number = (Number) ((MailboxNullable) obj).value;
                        iIntValue = number == null ? number.intValue() : 0;
                        return AbstractC22352AkD.A0k(iIntValue);
                    }
                    C0AX.A01(obj);
                }
                C5RU c5ru2 = (C5RU) obj;
                if (c5ru2.A00 != 0) {
                    C18960nH.A0E("CuckooApiManager", "Failed to fetch onboard state for opted out device");
                    CuckooApiManager.A01("fetch_onboarding_state_for_opted_out_device_failure", c5ru2.A01, c5ru2.A02);
                    iIntValue = -1;
                    return AbstractC22352AkD.A0k(iIntValue);
                }
                CuckooApiManager.A01("fetch_onboarding_state_for_opted_out_device_success", c5ru2.A01, c5ru2.A02);
                CBS cbsA008 = CuckooApiManager.A00((CuckooApiManager) this.A01);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm8 = cbsA008.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA0410 = AbstractC62092re.A04(interfaceExecutorC879147rARm8);
                C18P.A1A(mailboxFutureImplA0410, interfaceExecutorC879147rARm8, new C56232Ryg(cbsA008, mailboxFutureImplA0410, 7), false);
                this.A00 = 2;
                obj = C2C2.A00(mailboxFutureImplA0410, this);
                if (obj == c0ay10) {
                    return c0ay10;
                }
                Number number2 = (Number) ((MailboxNullable) obj).value;
                if (number2 == null) {
                }
                return AbstractC22352AkD.A0k(iIntValue);
            case 8:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                zBooleanValue = true;
                zBooleanValue = true;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    ecsA0e = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e != null) {
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
                cbsA00 = A00(obj, this);
                z = false;
                interfaceExecutorC879147rARm = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                i = 15;
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C22463Am3(cbsA00, mailboxFutureImplA04, i), z);
                this.A00 = zBooleanValue ? 1 : 0;
                obj = C2C2.A00(mailboxFutureImplA04, this);
                if (obj == c0ay) {
                }
                ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                }
                return Boolean.valueOf(zBooleanValue);
            case 9:
                C0AY c0ay11 = C0AY.A02;
                int i18 = this.A00;
                boolean z2 = true;
                if (i18 == 0) {
                    CuckooApiManager cuckooApiManager4 = (CuckooApiManager) A02(obj, this);
                    CuckooApiManager.A01("opt_out", null, null);
                    CBS cbsA009 = CuckooApiManager.A00(cuckooApiManager4);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm9 = cbsA009.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA0411 = AbstractC62092re.A04(interfaceExecutorC879147rARm9);
                    MailboxFutureImpl mailboxFutureImplA0412 = AbstractC62092re.A04(interfaceExecutorC879147rARm9);
                    AbstractC22360AkL.A1J(mailboxFutureImplA0411, mailboxFutureImplA0412, interfaceExecutorC879147rARm9, new C56253Rz5(5, cbsA009, mailboxFutureImplA0411, mailboxFutureImplA0412), false);
                    C4AO c4ao4 = new C5Qk(mailboxFutureImplA0411, mailboxFutureImplA0412).A01;
                    C24750yX.A0C(c4ao4);
                    this.A00 = 1;
                    obj = C2C2.A00(c4ao4, this);
                    if (obj == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C5RU c5ru3 = (C5RU) obj;
                if (c5ru3.A00 == 0) {
                    str = "opt_out_success";
                } else {
                    z2 = false;
                    str = "opt_out_failure";
                }
                CuckooApiManager.A01(str, c5ru3.A01, c5ru3.A02);
                return Boolean.valueOf(z2);
            case 10:
                C0AY c0ay12 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    CBS cbsA0010 = A00(obj, this);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm10 = cbsA0010.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA0413 = AbstractC62092re.A04(interfaceExecutorC879147rARm10);
                    C18P.A1A(mailboxFutureImplA0413, interfaceExecutorC879147rARm10, new C22463Am3(cbsA0010, mailboxFutureImplA0413, 11), false);
                    this.A00 = 1;
                    obj = C2C2.A00(mailboxFutureImplA0413, this);
                    if (obj == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null) {
                    iIntValue = C18N.A04(ecsA0e2);
                }
                return AbstractC22352AkD.A0k(iIntValue);
            case 11:
                C0AY c0ay13 = C0AY.A02;
                int i20 = this.A00;
                zBooleanValue = true;
                zBooleanValue = true;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    ecsA0e = AbstractC22352AkD.A0e(obj);
                    if (ecsA0e != null) {
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
                CBS cbsA0011 = A00(obj, this);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm11 = cbsA0011.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA0414 = AbstractC62092re.A04(interfaceExecutorC879147rARm11);
                C18P.A1A(mailboxFutureImplA0414, interfaceExecutorC879147rARm11, new C22463Am3(cbsA0011, mailboxFutureImplA0414, 14), false);
                this.A00 = 1;
                obj = C2C2.A00(mailboxFutureImplA0414, this);
                if (obj == c0ay13) {
                    return c0ay13;
                }
                ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                }
                return Boolean.valueOf(zBooleanValue);
            case 12:
                c0ay2 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = ((C28426DaI) A02(obj, this)).A00;
                this.A00 = 1;
                objA08 = thirdPartyAppsSettingsRepository.A08(this);
                if (objA08 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 13:
                c0ay2 = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = (ThirdPartyAppsSettingsRepository) A02(obj, this);
                this.A00 = 1;
                objA08 = thirdPartyAppsSettingsRepository2.A08(this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 14:
                c0ay2 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository3 = (ThirdPartyAppsSettingsRepository) A02(obj, this);
                this.A00 = 1;
                objA08 = thirdPartyAppsSettingsRepository3.A04(this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 15:
                C0AY c0ay14 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C6H c6h = (C6H) A02(obj, this);
                    if (A03(c6h, this, ((C23151Ay3) c6h.A06.getValue()).A06, 64, 1) == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 16:
                c0ay2 = C0AY.A02;
                int i25 = this.A00;
                i2 = 1;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment = (Fragment) A02(obj, this);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i3 = 15;
                C29054DmG c29054DmG = new C29054DmG(fragment, interfaceC09350Kg, i3);
                this.A00 = i2;
                objA08 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29054DmG, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay15 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C6H c6h2 = (C6H) A02(obj, this);
                    if (A03(c6h2, this, ((C23151Ay3) c6h2.A06.getValue()).A05, 65, 1) == c0ay15) {
                        return c0ay15;
                    }
                } else {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 18:
                c0ay2 = C0AY.A02;
                int i27 = this.A00;
                i2 = 1;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment = (Fragment) A02(obj, this);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i3 = 17;
                C29054DmG c29054DmG2 = new C29054DmG(fragment, interfaceC09350Kg, i3);
                this.A00 = i2;
                objA08 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29054DmG2, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 19:
                C0AY c0ay16 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository4 = ((C23151Ay3) A02(obj, this)).A01;
                    this.A00 = 1;
                    if (thirdPartyAppsSettingsRepository4.A04(this) == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i28 != 1) {
                        C0AX.A01(obj);
                        throw AbstractC22352AkD.A0t();
                    }
                    C0AX.A01(obj);
                }
                C23151Ay3 c23151Ay3 = (C23151Ay3) this.A01;
                if (A03(c23151Ay3, this, c23151Ay3.A01.A0F, 66, 2) == c0ay16) {
                    return c0ay16;
                }
                throw AbstractC22352AkD.A0t();
            case 20:
                C0AY c0ay17 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository5 = ((C23151Ay3) A02(obj, this)).A01;
                    this.A00 = 1;
                    if (thirdPartyAppsSettingsRepository5.A03(this) == c0ay17) {
                        return c0ay17;
                    }
                } else {
                    if (i29 != 1) {
                        C0AX.A01(obj);
                        throw AbstractC22352AkD.A0t();
                    }
                    C0AX.A01(obj);
                }
                C23151Ay3 c23151Ay32 = (C23151Ay3) this.A01;
                if (A03(c23151Ay32, this, c23151Ay32.A01.A0E, 67, 2) == c0ay17) {
                    return c0ay17;
                }
                throw AbstractC22352AkD.A0t();
            case 21:
                c0ay2 = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository6 = ((C23151Ay3) A02(obj, this)).A01;
                this.A00 = 1;
                objA08 = thirdPartyAppsSettingsRepository6.A05(this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 22:
                C0AY c0ay18 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository7 = ((C23151Ay3) A02(obj, this)).A01;
                    this.A00 = 1;
                    CuckooApiManager cuckooApiManager5 = (CuckooApiManager) C273418w.A0D(thirdPartyAppsSettingsRepository7.A03);
                    Set set = thirdPartyAppsSettingsRepository7.A0B;
                    if (set == null) {
                        throw AnonymousClass001.A0O();
                    }
                    obj = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29046Dm8(AbstractC12100Xa.A0m(set), cuckooApiManager5, null, 25));
                    if (obj == c0ay18) {
                        return c0ay18;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                if (AnonymousClass001.A1U(obj)) {
                    C23151Ay3 c23151Ay33 = (C23151Ay3) this.A01;
                    if (c23151Ay33.A02 == C0RG.A0C) {
                        c23151Ay33.A03.DG3(C28085DLf.A00);
                    } else {
                        C23151Ay3.A00(c23151Ay33);
                    }
                }
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                ThirdPartyChatsUsernameRevocationEventHandlerUtils thirdPartyChatsUsernameRevocationEventHandlerUtils = ThirdPartyChatsUsernameRevocationEventHandlerUtils.A00;
                DaJ daJ = (DaJ) this.A01;
                Context context = daJ.A01;
                FbUserSession fbUserSession = daJ.A02;
                EnumC25894CIo enumC25894CIo = EnumC25894CIo.A02;
                this.A00 = 1;
                objA08 = thirdPartyChatsUsernameRevocationEventHandlerUtils.A00(context, fbUserSession, enumC25894CIo, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 24:
                C0AY c0ay19 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C23344B4p c23344B4p = (C23344B4p) A02(obj, this);
                    if (A03(c23344B4p, this, AbstractC22356AkH.A0S(c23344B4p).A09, 68, 1) == c0ay19) {
                        return c0ay19;
                    }
                } else {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 25:
                c0ay2 = C0AY.A02;
                int i34 = this.A00;
                i2 = 1;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment = (Fragment) A02(obj, this);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i3 = 24;
                C29054DmG c29054DmG22 = new C29054DmG(fragment, interfaceC09350Kg, i3);
                this.A00 = i2;
                objA08 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29054DmG22, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 26:
                C0AY c0ay20 = C0AY.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    C23344B4p c23344B4p2 = (C23344B4p) A02(obj, this);
                    if (A03(c23344B4p2, this, AbstractC22356AkH.A0S(c23344B4p2).A08, 69, 1) == c0ay20) {
                        return c0ay20;
                    }
                } else {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 27:
                c0ay2 = C0AY.A02;
                int i36 = this.A00;
                i2 = 1;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment = (Fragment) A02(obj, this);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i3 = 26;
                C29054DmG c29054DmG222 = new C29054DmG(fragment, interfaceC09350Kg, i3);
                this.A00 = i2;
                objA08 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29054DmG222, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay21 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    InteropAppRepository interopAppRepository = ((C23142Axt) A02(obj, this)).A03;
                    this.A00 = 1;
                    if (interopAppRepository.A01(this) == c0ay21) {
                        return c0ay21;
                    }
                } else {
                    if (i37 != 1) {
                        C0AX.A01(obj);
                        throw AbstractC22352AkD.A0t();
                    }
                    C0AX.A01(obj);
                }
                C23142Axt c23142Axt = (C23142Axt) this.A01;
                if (A03(c23142Axt, this, c23142Axt.A03.A05, 70, 2) == c0ay21) {
                    return c0ay21;
                }
                throw AbstractC22352AkD.A0t();
            case 29:
                c0ay2 = C0AY.A02;
                int i38 = this.A00;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C23142Axt c23142Axt2 = (C23142Axt) A02(obj, this);
                InterfaceC17500kW interfaceC17500kW = c23142Axt2.A03.A03;
                C22412AlC c22412AlCA00 = C22412AlC.A00(c23142Axt2, 71);
                this.A00 = 1;
                objA08 = interfaceC17500kW.collect(c22412AlCA00, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 30:
                C0AY c0ay22 = C0AY.A02;
                int i39 = this.A00;
                if (i39 == 0) {
                    AutoBackupSetupManager autoBackupSetupManager = (AutoBackupSetupManager) A02(obj, this);
                    this.A00 = 1;
                    obj = AutoBackupSetupManager.A02(autoBackupSetupManager, this);
                    if (obj == c0ay22) {
                        return c0ay22;
                    }
                } else {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                String str4 = (String) obj;
                if (str4 != null) {
                    ((AutoBackupSetupManager) this.A01).A03.A01(str4);
                }
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                D8b d8b = (D8b) A02(obj, this);
                THD thd = d8b.A01;
                if (thd == null) {
                    ((D9G) C273418w.A0D(d8b.A06)).A05("DEVICE_NOT_SUPPORTED");
                    AbstractC22357AkI.A0G(d8b.A08).A01(d8b.A03, CLF.A02);
                    D8b.A01(d8b, "RESTORE_BACKUP_BLOCK_STORE_NOT_AVAILABLE");
                } else {
                    C27991DHn.A00(thd.A03(), d8b, 4);
                }
                return C0Es.A00;
            case 32:
                c0ay2 = C0AY.A02;
                int i40 = this.A00;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A02(obj, this);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C29046Dm8 c29046Dm8 = new C29046Dm8(fragment3, null, 37);
                this.A00 = 1;
                objA08 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c29046Dm8, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay2 = C0AY.A02;
                int i41 = this.A00;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt = ((C23081Awm) A02(obj, this)).A07;
                C1Y c1y = C1Y.A00;
                this.A00 = 1;
                objA08 = interfaceC12030Wt.emit(c1y, this);
                if (objA08 == c0ay2) {
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay23 = C0AY.A02;
                int i42 = this.A00;
                if (i42 == 0) {
                    CST cst = ((C23081Awm) A02(obj, this)).A04;
                    C22I c22iA00 = C22I.A00();
                    C37781kC c37781kC = (C37781kC) C273418w.A0D(cst.A01);
                    C22388Ako c22388AkoA00 = C22388Ako.A00(c22iA00, 69);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm12 = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm12);
                    int iA00 = AbstractC62092re.A00(c22388AkoA00, c1070751e, "loadTamClientRecentThreadsProfilePictureMetadata");
                    C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm12, new C28285DTf(c1070751e, c37781kC, iA00, 7), false), iA00);
                    this.A00 = 1;
                    obj = CompletableFutureExtensionsKt.A01(c22iA00, this);
                    if (obj == c0ay23) {
                        return c0ay23;
                    }
                } else {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                CP8 cp8 = (CP8) obj;
                if (cp8 instanceof C93844aN) {
                    List list = (List) ((C22571Anq) ((C93844aN) cp8).A00).A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((C23950BSn) it.next()).A02);
                    }
                    C23081Awm c23081Awm = (C23081Awm) this.A01;
                    C0WC c0wc = c23081Awm.A08;
                    EbDefaultUpsellBottomSheetViewModel$Lce.Content content = new EbDefaultUpsellBottomSheetViewModel$Lce.Content();
                    content.A00 = arrayListA1R;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(c0wc, content);
                    dmu = c23081Awm.A03;
                    size = arrayListA1R.size();
                } else {
                    C23081Awm c23081Awm2 = (C23081Awm) this.A01;
                    C0WC c0wc2 = c23081Awm2.A08;
                    Integer numA0k = AbstractC22352AkD.A0k(1);
                    EbDefaultUpsellBottomSheetViewModel$Lce.Failure failure = new EbDefaultUpsellBottomSheetViewModel$Lce.Failure();
                    failure.A00 = numA0k;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(c0wc2, failure);
                    dmu = c23081Awm2.A03;
                    size = -1;
                }
                dmu.A0B("FACEPILE_ICONS_COUNT", size);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay3 = C0AY.A02;
                int i43 = this.A00;
                if (i43 != 0) {
                    if (i43 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt2 = ((C23081Awm) A02(obj, this)).A07;
                C1X c1x = C1X.A00;
                this.A00 = 1;
                objEmit = interfaceC12030Wt2.emit(c1x, this);
                if (objEmit == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 36:
                C0AY c0ay24 = C0AY.A02;
                int i44 = this.A00;
                if (i44 == 0) {
                    EbUpsellBsIntroFragment ebUpsellBsIntroFragment = (EbUpsellBsIntroFragment) A02(obj, this);
                    C23081Awm c23081Awm3 = ebUpsellBsIntroFragment.A00;
                    if (c23081Awm3 != null) {
                        if (A03(ebUpsellBsIntroFragment, this, c23081Awm3.A0B, 77, 1) == c0ay24) {
                            return c0ay24;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i44 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay3 = C0AY.A02;
                int i45 = this.A00;
                i4 = 1;
                if (i45 != 0) {
                    if (i45 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment2 = (Fragment) A02(obj, this);
                state2 = Lifecycle.State.STARTED;
                interfaceC09350Kg2 = null;
                i5 = 36;
                C29054DmG c29054DmG3 = new C29054DmG(fragment2, interfaceC09350Kg2, i5);
                this.A00 = i4;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c29054DmG3, this);
                if (objEmit == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay3 = C0AY.A02;
                int i46 = this.A00;
                if (i46 != 0) {
                    if (i46 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) A02(obj, this);
                InterfaceC17500kW interfaceC17500kW2 = hsmPinCodeSetupBaseFragment.A1p().A0I;
                C22412AlC c22412AlCA002 = C22412AlC.A00(hsmPinCodeSetupBaseFragment, 78);
                this.A00 = 1;
                objEmit = interfaceC17500kW2.collect(c22412AlCA002, this);
                if (objEmit == c0ay3) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22355AkG.A17((HT8) A02(obj, this));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22352AkD.A1R(A02(obj, this));
                return C0Es.A00;
            case 44:
                C0AY c0ay25 = C0AY.A02;
                int i47 = this.A00;
                if (i47 == 0) {
                    PinReminderConfirmFragment pinReminderConfirmFragment = (PinReminderConfirmFragment) A02(obj, this);
                    C23096Ax2 c23096Ax2 = pinReminderConfirmFragment.A01;
                    if (c23096Ax2 != null) {
                        if (A03(pinReminderConfirmFragment, this, c23096Ax2.A08, 79, 1) == c0ay25) {
                            return c0ay25;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i47 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case 45:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = (HsmPinCodeRestoreFragment) A02(obj, this);
                C27562Cxb c27562CxbA1o = hsmPinCodeRestoreFragment.A1o();
                boolean z3 = hsmPinCodeRestoreFragment.A08;
                AbstractC22356AkH.A0T(c27562CxbA1o.A0B).A08("PIN_CODE_RESTORE_SECONDARY_ACTION_CLICK");
                C26836CkL c26836CkL = c27562CxbA1o.A0G;
                if (c26836CkL == null) {
                    str2 = "restoreListener";
                } else {
                    C27850D9t c27850D9t = (C27850D9t) c27562CxbA1o.A0K.getValue();
                    AbstractC26031CPa abstractC26031CPa = c27562CxbA1o.A0H;
                    if (abstractC26031CPa != null) {
                        CPZ cpzA02 = c27850D9t.A02(abstractC26031CPa, z3);
                        HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment2 = c26836CkL.A00;
                        if (hsmPinCodeRestoreFragment2 instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                            EncryptedBackupsHsmPinCodeRestoreFragment encryptedBackupsHsmPinCodeRestoreFragment = (EncryptedBackupsHsmPinCodeRestoreFragment) hsmPinCodeRestoreFragment2;
                            if (cpzA02 instanceof C25676C3j) {
                                FbUserSession fbUserSessionA1b = encryptedBackupsHsmPinCodeRestoreFragment.A1b();
                                String str5 = ((C25676C3j) cpzA02).A00.key;
                                if (encryptedBackupsHsmPinCodeRestoreFragment.A02 == null) {
                                    str2 = "intentBuilder";
                                } else {
                                    Intent intentA00 = AbstractC26397Cco.A00(fbUserSessionA1b, encryptedBackupsHsmPinCodeRestoreFragment, str5);
                                    if (intentA00 != null) {
                                        encryptedBackupsHsmPinCodeRestoreFragment.A1Y(intentA00);
                                    }
                                }
                            } else {
                                if (!(cpzA02 instanceof C25677C3k)) {
                                    throw C18N.A16();
                                }
                                DMR dmr = ((HsmPinCodeRestoreFragment) encryptedBackupsHsmPinCodeRestoreFragment).A03;
                                if (dmr != null) {
                                    encryptedBackupsHsmPinCodeRestoreFragment.A1b();
                                    dmr.A08("RESTORE_OPEN_HELP_CENTER");
                                    GTB gtb = encryptedBackupsHsmPinCodeRestoreFragment.A00;
                                    if (gtb != null) {
                                        gtb.A0B(encryptedBackupsHsmPinCodeRestoreFragment.requireContext(), ((C25677C3k) cpzA02).A00, encryptedBackupsHsmPinCodeRestoreFragment.A1b());
                                    } else {
                                        str2 = "messengerBrowserLauncher";
                                    }
                                } else {
                                    str2 = "restoreFlowLogger";
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    str2 = "ctaType";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 46:
                C0AY c0ay26 = C0AY.A02;
                int i48 = this.A00;
                if (i48 == 0) {
                    EbIrbProgressBottomSheetFragment ebIrbProgressBottomSheetFragment = (EbIrbProgressBottomSheetFragment) A02(obj, this);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C23077Awi c23077Awi = ebIrbProgressBottomSheetFragment.A00;
                    if (c23077Awi != null) {
                        if (A03(ebIrbProgressBottomSheetFragment, this, ((EbIrbBackupProgressApi) C273418w.A0D(c23077Awi.A01)).A01, 80, 1) == c0ay26) {
                            return c0ay26;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i48 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case 47:
                c0ay3 = C0AY.A02;
                int i49 = this.A00;
                i4 = 1;
                if (i49 != 0) {
                    if (i49 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                fragment2 = (Fragment) A02(obj, this);
                state2 = Lifecycle.State.STARTED;
                interfaceC09350Kg2 = null;
                i5 = 46;
                C29054DmG c29054DmG32 = new C29054DmG(fragment2, interfaceC09350Kg2, i5);
                this.A00 = i4;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c29054DmG32, this);
                if (objEmit == c0ay3) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay27 = C0AY.A02;
                int i50 = this.A00;
                if (i50 == 0) {
                    EbIrbBackupProgressApi ebIrbBackupProgressApi = (EbIrbBackupProgressApi) C273418w.A0D(((C23077Awi) A02(obj, this)).A01);
                    this.A00 = 1;
                    if (ebIrbBackupProgressApi.A03(this) == c0ay27) {
                        return c0ay27;
                    }
                } else {
                    if (i50 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C23077Awi c23077Awi2 = (C23077Awi) this.A01;
                if (AbstractC22362AkN.A0i(c23077Awi2.A01).A01 <= 0) {
                    AbstractC22358AkJ.A0M(c23077Awi2.A02).A0H(3, false);
                }
                return C0Es.A00;
            case 49:
                c0ay3 = C0AY.A02;
                int i51 = this.A00;
                if (i51 != 0) {
                    if (i51 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbIrbBackupProgressApi ebIrbBackupProgressApi2 = (EbIrbBackupProgressApi) A02(obj, this);
                this.A00 = 1;
                if (ebIrbBackupProgressApi2.A03(this) == c0ay3) {
                    return c0ay3;
                }
                EbIrbBackupProgressApi ebIrbBackupProgressApi3 = (EbIrbBackupProgressApi) this.A01;
                this.A00 = 2;
                objEmit = ebIrbBackupProgressApi3.A02(this);
                if (objEmit == c0ay3) {
                }
                return C0Es.A00;
        }
    }
}

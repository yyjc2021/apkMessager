package p000X;

import android.app.Activity;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EbTransientAutoRestoreViewModel;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.passkey.appjob.EbPasskeyAutoLinkJob;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Optional;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alo */
/* loaded from: classes6.dex */
public final class C22448Alo extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f920$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22448Alo(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f920$t = i;
        this.A01 = obj;
    }

    public static C26168CVq A00(Object obj, C22448Alo c22448Alo) {
        C0AX.A01(obj);
        return ((C6L) c22448Alo.A01).A02;
    }

    public static Object A01(Object obj, C22448Alo c22448Alo) {
        C0AX.A01(obj);
        return c22448Alo.A01;
    }

    public static void A02(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22448Alo(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C22448Alo(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f920$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC09350Kg interfaceC09350KgA13;
        switch (this.f920$t) {
            case 15:
                interfaceC09350KgA13 = AbstractC22353AkE.A13(obj2, obj, this);
                break;
            case 18:
                interfaceC09350KgA13 = create(Integer.valueOf(AnonymousClass001.A01(obj)), (InterfaceC09350Kg) obj2);
                break;
            case 31:
                obj = null;
            case 19:
            case 20:
                interfaceC09350KgA13 = AbstractC22353AkE.A13(obj2, obj, this);
                break;
            default:
                interfaceC09350KgA13 = AbstractC22353AkE.A13(obj2, obj, this);
                break;
        }
        return ((C22448Alo) interfaceC09350KgA13).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:738:0x0586, code lost:
    
        if ((r1 instanceof p000X.C23227AzL) != false) goto L739;
     */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x06c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:808:0x06c9 A[PHI: r3
      0x06c9: PHI (r3v30 X.0AY) = (r3v8 X.0AY), (r3v13 X.0AY), (r3v31 X.0AY) binds: [B:738:0x0586, B:660:0x0401, B:805:0x06c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:684:0x0486 -> B:680:0x0450). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C93844aN c93844aN;
        C0AY c0ay;
        InterfaceC43091uq interfaceC43091uq;
        Object obj2;
        Object objA00;
        C27376Ctp c27376Ctp;
        BaseFragment baseFragment;
        String str;
        C0WC c0wc;
        switch (this.f920$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C6V c6v = (C6V) A01(obj, this);
                    C23090Aww c23090Aww = c6v.A00;
                    if (c23090Aww != null) {
                        C0WC c0wc2 = c23090Aww.A00;
                        C22412AlC c22412AlCA00 = C22412AlC.A00(c6v, 81);
                        this.A00 = 1;
                        if (c0wc2.collect(c22412AlCA00, this) == c0ay2) {
                            return c0ay2;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A01(obj, this);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C22448Alo c22448Alo = new C22448Alo(fragment, null, 0);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22448Alo, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C22E c22e = AbstractC22358AkJ.A0M(((C23080Awl) A01(obj, this)).A03).A01;
                    C22I c22iA00 = C22I.A00();
                    AnonymousClass229 anonymousClass229 = c22e.A03;
                    L9C l9c = new L9C(c22iA00, 17);
                    L9C l9c2 = new L9C(c22iA00, 18);
                    try {
                        Object objA0n = AbstractC93754aD.A0n(C27661CzW.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.statemanager.minosgraphql.EBFetchIsMinosEnabledQuery.Builder");
                        InterfaceC89604Fx interfaceC89604FxACR = ((C28021DIs) objA0n).ACR();
                        interfaceC89604FxACR.setEnsureCacheWrite(false);
                        interfaceC89604FxACR.setRetryPolicy(1);
                        interfaceC89604FxACR.setNetworkTimeoutSeconds(15);
                        interfaceC89604FxACR.setRequestPurpose(2);
                        interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                        anonymousClass229.A02.ASc(new C28014DIl((Function1) l9c2, 1), new C28018DIp(l9c, 0), interfaceC89604FxACR, anonymousClass229.A06);
                        this.A00 = 1;
                        obj = CompletableFutureExtensionsKt.A01(c22iA00, this);
                        if (obj == c0ay3) {
                            return c0ay3;
                        }
                    } catch (Exception e) {
                        if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e);
                        }
                        throw e;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                CP8 cp8 = (CP8) obj;
                AbstractC22355AkG.A1W(((C23080Awl) this.A01).A06, (!(cp8 instanceof C93844aN) || (c93844aN = (C93844aN) cp8) == null) ? false : AnonymousClass001.A1U(c93844aN.A00));
                return C0Es.A00;
            case 3:
                C0AY c0ay4 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = (VerifyKeysActionDrawerBottomSheetFragment) A01(obj, this);
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    C0WF c0wf = ((C23107AxE) verifyKeysActionDrawerBottomSheetFragment.A03.getValue()).A08;
                    C22412AlC c22412AlCA002 = C22412AlC.A00(verifyKeysActionDrawerBottomSheetFragment, 83);
                    this.A00 = 1;
                    if (c0wf.collect(c22412AlCA002, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A01(obj, this);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22458Aly c22458Aly = new C22458Aly(fragment2, null, 0);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22458Aly, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                try {
                } catch (Exception unused) {
                    C23107AxE.A01((C23107AxE) this.A01);
                }
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C23107AxE c23107AxE = (C23107AxE) this.A01;
                this.A00 = 1;
                objA00 = C23107AxE.A00(c23107AxE, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                NetworkVerificationViewData networkVerificationViewData = (NetworkVerificationViewData) A01(obj, this);
                this.A00 = 1;
                objA00 = NetworkVerificationViewData.A00(networkVerificationViewData, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC165607oQ.A1D(AbstractC22353AkE.A0C(A01(obj, this)), 2132023070, 1);
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) A01(obj, this);
                InterfaceC17500kW interfaceC17500kW = hsmPinCodeSetupBaseFragment.A1p().A0I;
                C22412AlC c22412AlCA003 = C22412AlC.A00(hsmPinCodeSetupBaseFragment, 84);
                this.A00 = 1;
                objA00 = interfaceC17500kW.collect(c22412AlCA003, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment2 = (HsmPinCodeSetupBaseFragment) A01(obj, this);
                InterfaceC17500kW interfaceC17500kW2 = hsmPinCodeSetupBaseFragment2.A1p().A0I;
                C22412AlC c22412AlCA004 = C22412AlC.A00(hsmPinCodeSetupBaseFragment2, 85);
                this.A00 = 1;
                objA00 = interfaceC17500kW2.collect(c22412AlCA004, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC165607oQ.A1D(AbstractC22353AkE.A0C(A01(obj, this)), 2132023070, 1);
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel = ((EbTransientAutoRestoreFragment) A01(obj, this)).A00;
                if (ebTransientAutoRestoreViewModel != null) {
                    this.A00 = 1;
                    objA00 = AbstractC42831uN.A00(this, new C22448Alo(ebTransientAutoRestoreViewModel, null, 16));
                    if (objA00 != c0ay) {
                        objA00 = C0Es.A00;
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            case 12:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                NuxLoadingFragment nuxLoadingFragment = (NuxLoadingFragment) A01(obj, this);
                NuxLoadingViewData nuxLoadingViewData = nuxLoadingFragment.A00;
                if (nuxLoadingViewData != null) {
                    InterfaceC17500kW interfaceC17500kW3 = nuxLoadingViewData.A0M;
                    C22412AlC c22412AlCA005 = C22412AlC.A00(nuxLoadingFragment, 86);
                    this.A00 = 1;
                    objA00 = interfaceC17500kW3.collect(c22412AlCA005, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 13:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A01(obj, this);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C22448Alo c22448Alo2 = new C22448Alo(fragment3, null, 12);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c22448Alo2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC43091uq interfaceC43091uq2 = ((Cr1) A01(obj, this)).A01;
                CIs cIs = CIs.A03;
                this.A00 = 1;
                objA00 = interfaceC43091uq2.Cuo(cIs, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                c0wc = ((EbTransientAutoRestoreViewModel) A01(obj, this)).A0I;
                AbstractC22356AkH.A1U(c0wc, AnonymousClass001.A0K());
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel2 = (EbTransientAutoRestoreViewModel) A01(obj, this);
                this.A00 = 1;
                obj = ebTransientAutoRestoreViewModel2.A01(this);
                if (obj == c0ay) {
                    return c0ay;
                }
                boolean zA1U = AnonymousClass001.A1U(obj);
                EbTransientAutoRestoreViewModel ebTransientAutoRestoreViewModel3 = (EbTransientAutoRestoreViewModel) this.A01;
                if (zA1U) {
                    this.A00 = 2;
                    objA00 = ebTransientAutoRestoreViewModel3.A0H.emit(D5D.A00, this);
                } else {
                    this.A00 = 3;
                    objA00 = ebTransientAutoRestoreViewModel3.A0H.emit(D5E.A00, this);
                }
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 17:
            case 18:
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22352AkD.A1R(A01(obj, this));
                return C0Es.A00;
            case 20:
            case 21:
            case 23:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                baseFragment = (BaseFragment) A01(obj, this);
                baseFragment.A1g();
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = ((EbOneTimeCodeWaitFragment) A01(obj, this)).A04;
                if (ebOneTimeCodeRestoreViewModel != null) {
                    this.A00 = 1;
                    objA00 = ebOneTimeCodeRestoreViewModel.A03(this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            case 24:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbPasskeyAutoLinkJob ebPasskeyAutoLinkJob = (EbPasskeyAutoLinkJob) A01(obj, this);
                this.A00 = 1;
                objA00 = ebPasskeyAutoLinkJob.A00(this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C6K c6k = (C6K) A01(obj, this);
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData = c6k.A02;
                if (ebPasskeyDeveloperViewData != null) {
                    Activity activityA1R = c6k.A1R();
                    this.A00 = 1;
                    objA00 = AbstractC42831uN.A00(this, new C22458Aly(activityA1R, ebPasskeyDeveloperViewData, null, 30));
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 26:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData2 = ((C6K) A01(obj, this)).A02;
                if (ebPasskeyDeveloperViewData2 != null) {
                    this.A00 = 1;
                    objA00 = AbstractC27653CzO.A01(this, new C29053DmF(ebPasskeyDeveloperViewData2, ((FbUserSessionImpl) ebPasskeyDeveloperViewData2.A00).A00, null, 27));
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 27:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C6K c6k2 = (C6K) A01(obj, this);
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData3 = c6k2.A02;
                if (ebPasskeyDeveloperViewData3 != null) {
                    Activity activityA1R2 = c6k2.A1R();
                    this.A00 = 1;
                    objA00 = ebPasskeyDeveloperViewData3.A00(activityA1R2, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 28:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData4 = ((C6K) A01(obj, this)).A02;
                if (ebPasskeyDeveloperViewData4 != null) {
                    this.A00 = 1;
                    objA00 = ebPasskeyDeveloperViewData4.A01(this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 29:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData5 = ((C6K) A01(obj, this)).A02;
                if (ebPasskeyDeveloperViewData5 != null) {
                    this.A00 = 1;
                    objA00 = AbstractC27653CzO.A01(this, new C29053DmF(ebPasskeyDeveloperViewData5, ((FbUserSessionImpl) ebPasskeyDeveloperViewData5.A00).A00, null, 28));
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData6 = ((C6K) A01(obj, this)).A02;
                if (ebPasskeyDeveloperViewData6 != null) {
                    C48302Myu c48302Myu = (C48302Myu) C273418w.A0D(ebPasskeyDeveloperViewData6.A02);
                    E43 e43 = new E43(((FbUserSessionImpl) ebPasskeyDeveloperViewData6.A00).A00, c48302Myu, 0);
                    SharedPreferences.Editor editorEdit = c48302Myu.A00.edit();
                    C24750yX.A0F(editorEdit);
                    e43.invoke(editorEdit, C48302Myu.A00(c48302Myu));
                    editorEdit.apply();
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((AbstractC25831CFz) A01(obj, this)).A1d();
                return C0Es.A00;
            case 32:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C22458Aly c22458Aly2 = new C22458Aly(A01(obj, this), null, 31);
                this.A00 = 1;
                objA00 = AbstractC27653CzO.A01(this, c22458Aly2);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0WC c0wc3 = ((CW3) A01(obj, this)).A09;
                while (!c0wc3.AH4(c0wc3.getValue(), new C23961BSy(true, 1))) {
                }
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                EbPasskeySetupFragment ebPasskeySetupFragment = (EbPasskeySetupFragment) A01(obj, this);
                C23088Awu c23088Awu = ebPasskeySetupFragment.A00;
                if (c23088Awu != null) {
                    FragmentActivity fragmentActivityRequireActivity = ebPasskeySetupFragment.requireActivity();
                    c23088Awu.A0A.getValue();
                    AbstractC42681u7.A02(null, null, new C22458Aly(fragmentActivityRequireActivity, c23088Awu, null, 32), AbstractC22361AkM.A0w(c23088Awu), 3);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                c0wc = ((C23088Awu) A01(obj, this)).A0A;
                AbstractC22356AkH.A1U(c0wc, AnonymousClass001.A0K());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EbRestoreOptionsFragment ebRestoreOptionsFragment = (EbRestoreOptionsFragment) A01(obj, this);
                if (!ebRestoreOptionsFragment.A1e().A0E()) {
                    CZK czk = ebRestoreOptionsFragment.A02;
                    if (czk == null) {
                        str = "viewData";
                    } else {
                        czk.A02();
                        CW3 cw3 = ebRestoreOptionsFragment.A01;
                        if (cw3 == null) {
                            str = "passkeyRestoreViewData";
                        } else {
                            this.A00 = 1;
                            if (!((C23961BSy) cw3.A09.getValue()).A00) {
                                objA00 = AbstractC42831uN.A00(this, new C22448Alo(cw3, null, 32));
                                if (objA00 != c0ay) {
                                    objA00 = C0Es.A00;
                                }
                                if (objA00 != c0ay) {
                                }
                                if (objA00 == c0ay) {
                                }
                            }
                            objA00 = C0Es.A00;
                            if (objA00 == c0ay) {
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                baseFragment = (BaseFragment) A01(obj, this);
                baseFragment.A1g();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC165607oQ.A1D(AbstractC22353AkE.A0C(A01(obj, this)), 2132023070, 1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC165607oQ.A1D(AbstractC22353AkE.A0C(A01(obj, this)), 2132023070, 1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay5 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C0AX.A01(obj);
                    c27376Ctp = (C27376Ctp) this.A01;
                    if (c27376Ctp.A00 > 0) {
                    }
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    C27376Ctp c27376Ctp2 = (C27376Ctp) this.A01;
                    c27376Ctp2.A00--;
                    C22G c22gA0G = AbstractC22357AkI.A0G(c27376Ctp2.A09);
                    C23J c23j = c27376Ctp2.A03;
                    long j = c27376Ctp2.A00;
                    C25683C3u c25683C3u = new C25683C3u();
                    c25683C3u.A00 = j;
                    c25683C3u.A01 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22gA0G.A01(c23j, c25683C3u);
                    c27376Ctp = (C27376Ctp) this.A01;
                    if (c27376Ctp.A00 > 0) {
                        this.A00 = 1;
                        if (AbstractC22357AkI.A0m(this) == c0ay5) {
                            return c0ay5;
                        }
                        C27376Ctp c27376Ctp22 = (C27376Ctp) this.A01;
                        c27376Ctp22.A00--;
                        C22G c22gA0G2 = AbstractC22357AkI.A0G(c27376Ctp22.A09);
                        C23J c23j2 = c27376Ctp22.A03;
                        long j2 = c27376Ctp22.A00;
                        C25683C3u c25683C3u2 = new C25683C3u();
                        c25683C3u2.A00 = j2;
                        c25683C3u2.A01 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22gA0G2.A01(c23j2, c25683C3u2);
                        c27376Ctp = (C27376Ctp) this.A01;
                        if (c27376Ctp.A00 > 0) {
                            C22G c22gA0G3 = AbstractC22357AkI.A0G(c27376Ctp.A09);
                            C23J c23j3 = c27376Ctp.A03;
                            long j3 = c27376Ctp.A00;
                            C25683C3u c25683C3u3 = new C25683C3u();
                            c25683C3u3.A00 = j3;
                            c25683C3u3.A01 = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c22gA0G3.A01(c23j3, c25683C3u3);
                            return C0Es.A00;
                        }
                    }
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA00 = A00(obj, this);
                if (c26168CVqA00 != null) {
                    this.A00 = 1;
                    C22I c22iA0D = AbstractC22358AkJ.A0M(c26168CVqA00.A01).A0D(CLS.A0E);
                    try {
                        c22iA0D.A01.await();
                    } catch (InterruptedException unused2) {
                    }
                    if (c22iA0D.A00 instanceof C93844aN) {
                        C22I c22iA04 = C22A.A04(AbstractC22358AkJ.A0M(c26168CVqA00.A01), AbstractC22361AkM.A0s(c26168CVqA00.A02));
                        try {
                            c22iA04.A01.await();
                        } catch (InterruptedException unused3) {
                        }
                        if (c22iA04.A00 instanceof C93844aN) {
                            interfaceC43091uq = c26168CVqA00.A05;
                            obj2 = C27724D1l.A00;
                        } else {
                            interfaceC43091uq = c26168CVqA00.A05;
                            obj2 = D1k.A00;
                        }
                        objA00 = interfaceC43091uq.Cuo(obj2, this);
                        if (objA00 != c0ay) {
                        }
                        if (objA00 == c0ay) {
                        }
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA002 = A00(obj, this);
                if (c26168CVqA002 != null) {
                    this.A00 = 1;
                    C22I c22iA002 = C22A.A00(AbstractC22358AkJ.A0M(c26168CVqA002.A01));
                    try {
                        c22iA002.A01.await();
                    } catch (InterruptedException unused4) {
                    }
                    boolean z = c22iA002.A00 instanceof C93844aN;
                    interfaceC43091uq = c26168CVqA002.A05;
                    obj2 = z ? C27726D1n.A00 : C27725D1m.A00;
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 44:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA003 = A00(obj, this);
                if (c26168CVqA003 != null) {
                    this.A00 = 1;
                    C22I c22iA0G = AbstractC22358AkJ.A0M(c26168CVqA003.A01).A0G("jest e2e test", false, true, false);
                    try {
                        c22iA0G.A01.await();
                    } catch (InterruptedException unused5) {
                    }
                    CP8 cp82 = (CP8) c22iA0G.A00;
                    if (!(cp82 instanceof C93844aN)) {
                        break;
                    } else {
                        int iOrdinal = ((C21n) ((C93844aN) cp82).A00).ordinal();
                        if (iOrdinal == 1) {
                            interfaceC43091uq = c26168CVqA003.A05;
                            obj2 = C27728D1p.A00;
                        } else if (iOrdinal == 2) {
                            interfaceC43091uq = c26168CVqA003.A05;
                            obj2 = C27727D1o.A00;
                        } else if (iOrdinal == 0) {
                            interfaceC43091uq = c26168CVqA003.A05;
                            obj2 = C27730D1r.A00;
                        }
                        objA00 = interfaceC43091uq.Cuo(obj2, this);
                        if (objA00 != c0ay) {
                        }
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    interfaceC43091uq = c26168CVqA003.A05;
                    obj2 = C27729D1q.A00;
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 45:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA004 = A00(obj, this);
                if (c26168CVqA004 != null) {
                    this.A00 = 1;
                    C22I c22iA03 = TUy.A03((TUy) C273418w.A0D(c26168CVqA004.A03), CL3.A05, c26168CVqA004.A04, AbstractC22361AkM.A0s(c26168CVqA004.A02));
                    try {
                        c22iA03.A01.await();
                    } catch (InterruptedException unused6) {
                    }
                    TFr tFr = (TFr) c22iA03.A00;
                    if (tFr == null || !C18O.A1Y(tFr.A01, true)) {
                        interfaceC43091uq = c26168CVqA004.A05;
                        obj2 = C27733D1u.A00;
                    } else {
                        interfaceC43091uq = c26168CVqA004.A05;
                        obj2 = C27734D1v.A00;
                    }
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 46:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA005 = A00(obj, this);
                if (c26168CVqA005 != null) {
                    this.A00 = 1;
                    C22I c22iA02 = C22A.A02(AbstractC22358AkJ.A0M(c26168CVqA005.A01));
                    try {
                        c22iA02.A01.await();
                    } catch (InterruptedException unused7) {
                    }
                    boolean z2 = c22iA02.A00 instanceof C93844aN;
                    interfaceC43091uq = c26168CVqA005.A05;
                    obj2 = z2 ? C27732D1t.A00 : C27731D1s.A00;
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 47:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA006 = A00(obj, this);
                if (c26168CVqA006 != null) {
                    this.A00 = 1;
                    C22B c22b = AbstractC22358AkJ.A0M(c26168CVqA006.A01).A00;
                    C22I c22iA003 = C22I.A00();
                    C22C c22c = c22b.A04;
                    C22463Am3 c22463Am3 = new C22463Am3(c22b, c22iA003, 2);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c22c, 2);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3);
                    C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C56253Rz5(7, c22c, mailboxFutureImplA06, 80));
                    try {
                        c22iA003.A01.await();
                    } catch (InterruptedException unused8) {
                    }
                    Optional optional = (Optional) c22iA003.A00;
                    if (optional == null || optional.isPresent()) {
                        interfaceC43091uq = c26168CVqA006.A05;
                        obj2 = C27722D1i.A00;
                    } else {
                        interfaceC43091uq = c26168CVqA006.A05;
                        obj2 = C27723D1j.A00;
                    }
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA007 = A00(obj, this);
                if (c26168CVqA007 != null) {
                    this.A00 = 1;
                    objA00 = AbstractC42831uN.A00(this, new C22494AmY(c26168CVqA007, null, 2));
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 49:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVqA008 = A00(obj, this);
                if (c26168CVqA008 != null) {
                    this.A00 = 1;
                    C22I c22iA0B = AbstractC22358AkJ.A0M(c26168CVqA008.A01).A0B();
                    try {
                        c22iA0B.A01.await();
                    } catch (InterruptedException unused9) {
                    }
                    boolean z3 = c22iA0B.A00 instanceof C93844aN;
                    interfaceC43091uq = c26168CVqA008.A05;
                    obj2 = z3 ? C27738D1z.A00 : C27737D1y.A00;
                    objA00 = interfaceC43091uq.Cuo(obj2, this);
                    if (objA00 != c0ay) {
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
        }
    }
}

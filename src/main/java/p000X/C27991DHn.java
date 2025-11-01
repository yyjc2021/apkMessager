package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.encryptedbackups.statemanager.model.AddDeviceException;
import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbPinCodeFreshlyCreatedRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.utils.debug.EncryptedBackupDebugActivity;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.orca.R;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DHn */
/* loaded from: classes6.dex */
public final class C27991DHn implements C48Y {

    /* renamed from: $t */
    public final int f1221$t;
    public final Object A00;

    @NeverInline
    public C27991DHn(Object obj, int i) {
        this.f1221$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static void A00(C22I c22i, Object obj, int i) {
        c22i.A04(new C27991DHn(obj, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x02a4  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C22I c22i;
        C22G c22gA0G;
        C23J c23j;
        Object obj2;
        MutableLiveData mutableLiveData;
        C22G c22gA0G2;
        BSk bSk;
        C26200CYh c26200CYh;
        C27634Cz1 c27634Cz1;
        String str;
        DMU dmuA0b;
        String message;
        U9X u9x;
        String str2;
        CRD crd;
        C23J c23j2;
        C26150CUf c26150CUf;
        Object objA0D;
        C22I c22iA01;
        C27991DHn c27991DHn;
        int i;
        Object obj3;
        Object obj4;
        C22G c22g;
        String message2;
        CXh cXh;
        String str3;
        CXh cXh2;
        C26150CUf c26150CUf2;
        DMR dmrA0T;
        String str4;
        Context context;
        int i2;
        Context context2;
        int i3;
        DMR dmrA0T2;
        String str5;
        Intent intentA08;
        C03R[] c03rArrA1b;
        Bundle bundleA0G;
        NL1 nl1;
        EbPinCodeFreshlyCreatedRestoreFragment ebPinCodeFreshlyCreatedRestoreFragment;
        Intent intentPutExtra;
        EbPinCodeFreshlyCreatedRestoreFragment ebPinCodeFreshlyCreatedRestoreFragment2;
        EbPinCodeFreshlyCreatedRestoreFragment ebPinCodeFreshlyCreatedRestoreFragment3;
        String str6;
        int iOrdinal;
        C27481Cvq c27481Cvq;
        Object obj5;
        EnumC56750SUk enumC56750SUk;
        int iOrdinal2;
        Context context3;
        int i4;
        CPQ cpq;
        int iOrdinal3;
        switch (this.f1221$t) {
            case 0:
                c22i = (C22I) this.A00;
                if (obj == null) {
                    obj = C23227AzL.A00(new C26026COb());
                }
                c22i.A05(obj);
                return;
            case 1:
                c22i = (C22I) this.A00;
                if (obj == null) {
                    obj = C23227AzL.A00(new C26026COb());
                }
                c22i.A05(obj);
                return;
            case 2:
                c22i = (C22I) this.A00;
                if (obj == null) {
                    obj = C23227AzL.A00(new AddDeviceException());
                }
                c22i.A05(obj);
                return;
            case 3:
                C22I c22i2 = (C22I) this.A00;
                if (obj != null) {
                    c22i2.A05(obj);
                    return;
                } else {
                    c22i2.A05(new C23230AzO(C23228AzM.A00));
                    return;
                }
            case 4:
                CP9 cp9 = (CP9) obj;
                if (cp9 != null && !(cp9 instanceof C23230AzO)) {
                    if (!(cp9 instanceof C23229AzN)) {
                        throw C18N.A16();
                    }
                    D8b.A00((C23229AzN) cp9, (D8b) this.A00);
                    return;
                }
                D8b d8b = (D8b) this.A00;
                D8b.A01(d8b, "RESTORE_BACKUP_BLOCK_STORE_RETRIEVE_WITHOUT_RC");
                C23230AzO c23230AzO = (C23230AzO) cp9;
                ((D9G) C273418w.A0D(d8b.A06)).A05(C24750yX.areEqual(c23230AzO != null ? c23230AzO.A00 : null, S9B.A00) ? "FAILED_TPID_FETCH" : "NO_CODE");
                c22gA0G = AbstractC22357AkI.A0G(d8b.A08);
                c23j = d8b.A03;
                obj2 = CLF.A05;
                c22gA0G.A01(c23j, obj2);
                return;
            case 5:
                TFr tFr = (TFr) obj;
                C27562Cxb c27562Cxb = (C27562Cxb) this.A00;
                if (tFr != null) {
                    AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_API_END");
                    EnumC56750SUk enumC56750SUk2 = tFr.A00;
                    if (enumC56750SUk2 == null || (iOrdinal = enumC56750SUk2.ordinal()) == -1 || iOrdinal == 0) {
                        dmrA0T = AbstractC22356AkH.A0T(c27562Cxb.A08);
                        str4 = "PIN_CODE_LOGIN_SUCCESS";
                    } else {
                        dmrA0T = AbstractC22356AkH.A0T(c27562Cxb.A08);
                        str4 = "PIN_CODE_LOGIN_FAIL";
                    }
                    dmrA0T.A08(str4);
                    AbstractC22357AkI.A0G(c27562Cxb.A0A).A00(c27562Cxb.A01, tFr);
                    EnumC56750SUk enumC56750SUk3 = tFr.A00;
                    if (enumC56750SUk3 != null) {
                        if (enumC56750SUk3 != EnumC56750SUk.A0G) {
                            C22G c22gA0G3 = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                            C23J c23j3 = c27562Cxb.A04;
                            c22gA0G3.A01(c23j3, AbstractC22360AkL.A0m(c23j3.getValue()));
                            c27562Cxb.A0I = "";
                        }
                        switch (enumC56750SUk3.ordinal()) {
                            case -1:
                            case 0:
                                break;
                            case 1:
                            case 4:
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_API_FAILURE");
                                context = c27562Cxb.A00;
                                i2 = 2132023633;
                                C27562Cxb.A00(c27562Cxb, C18N.A0t(context, i2));
                                return;
                            case 2:
                            case 8:
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_API_FAILURE");
                                context = c27562Cxb.A00;
                                i2 = 2132023642;
                                C27562Cxb.A00(c27562Cxb, C18N.A0t(context, i2));
                                return;
                            case 3:
                                Number number = tFr.A03;
                                if (number == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                int iIntValue = number.intValue();
                                if (iIntValue > 0) {
                                    Number number2 = tFr.A02;
                                    if (number2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    long jLongValue = number2.longValue() * 1000;
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    Context context4 = c27562Cxb.A00;
                                    sbA0k.append(context4.getString(2132023635, AnonymousClass001.A1Z(10 - iIntValue)));
                                    if (jLongValue > 0) {
                                        long jA00 = C273418w.A00(c27562Cxb.A07) + jLongValue;
                                        sbA0k.append(" ");
                                        sbA0k.append(C18O.A0f(c27562Cxb.A00, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(c27562Cxb.A0C), C0RG.A0O, jA00), 2132023644));
                                    }
                                    sbA0k.append(" ");
                                    sbA0k.append(AbstractC22360AkL.A0r(context4.getResources(), iIntValue, R.plurals._name_removed__res_0x7f12004d));
                                    String strA03 = C24750yX.A03(sbA0k);
                                    C22G c22gA0G4 = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                                    C23J c23j4 = c27562Cxb.A05;
                                    ViewState.RequestLimitError requestLimitError = new ViewState.RequestLimitError();
                                    requestLimitError.A02 = strA03;
                                    requestLimitError.A00 = iIntValue;
                                    requestLimitError.A01 = jLongValue;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c22gA0G4.A01(c23j4, requestLimitError);
                                    c27562Cxb.A0N = true;
                                    C26836CkL c26836CkL = c27562Cxb.A0G;
                                    if (c26836CkL != null) {
                                        HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = c26836CkL.A00;
                                        if (hsmPinCodeRestoreFragment instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                                            EncryptedBackupsHsmPinCodeRestoreFragment encryptedBackupsHsmPinCodeRestoreFragment = (EncryptedBackupsHsmPinCodeRestoreFragment) hsmPinCodeRestoreFragment;
                                            if (encryptedBackupsHsmPinCodeRestoreFragment.A1n()) {
                                                encryptedBackupsHsmPinCodeRestoreFragment.A1i();
                                                bundleA0G = C18N.A0G();
                                                bundleA0G.putAll(encryptedBackupsHsmPinCodeRestoreFragment.A1a());
                                                bundleA0G.putInt("attempts_left", iIntValue);
                                                bundleA0G.putLong("backoff_interval_millis", jLongValue);
                                                nl1 = encryptedBackupsHsmPinCodeRestoreFragment.A02;
                                                ebPinCodeFreshlyCreatedRestoreFragment3 = encryptedBackupsHsmPinCodeRestoreFragment;
                                                if (nl1 != null) {
                                                    str6 = "intentBuilder";
                                                } else {
                                                    intentPutExtra = NL1.A00(bundleA0G, ebPinCodeFreshlyCreatedRestoreFragment3.A1b(), ebPinCodeFreshlyCreatedRestoreFragment3, EnumC26000CMu.A0R.key);
                                                    ebPinCodeFreshlyCreatedRestoreFragment2 = ebPinCodeFreshlyCreatedRestoreFragment3;
                                                    if (intentPutExtra != null) {
                                                        ebPinCodeFreshlyCreatedRestoreFragment2.A1Y(intentPutExtra);
                                                    }
                                                    dmrA0T2 = AbstractC22356AkH.A0T(c27562Cxb.A08);
                                                    str5 = "PIN_CODE_LOGIN_LOCKED_PIN";
                                                }
                                            } else {
                                                intentA08 = AnonymousClass001.A08(EnumC26000CMu.A0R.key);
                                                c03rArrA1b = AbstractC22356AkH.A1b("backoff_interval_millis", Long.valueOf(jLongValue), C18O.A0y("attempts_left", iIntValue));
                                                ebPinCodeFreshlyCreatedRestoreFragment = encryptedBackupsHsmPinCodeRestoreFragment;
                                                intentPutExtra = intentA08.putExtra("bundle_extras", AbstractC071909t.A00(c03rArrA1b));
                                                ebPinCodeFreshlyCreatedRestoreFragment2 = ebPinCodeFreshlyCreatedRestoreFragment;
                                                ebPinCodeFreshlyCreatedRestoreFragment2.A1Y(intentPutExtra);
                                                dmrA0T2 = AbstractC22356AkH.A0T(c27562Cxb.A08);
                                                str5 = "PIN_CODE_LOGIN_LOCKED_PIN";
                                            }
                                        } else {
                                            EbPinCodeFreshlyCreatedRestoreFragment ebPinCodeFreshlyCreatedRestoreFragment4 = (EbPinCodeFreshlyCreatedRestoreFragment) hsmPinCodeRestoreFragment;
                                            if (ebPinCodeFreshlyCreatedRestoreFragment4.A1n()) {
                                                bundleA0G = C18N.A0G();
                                                bundleA0G.putAll(ebPinCodeFreshlyCreatedRestoreFragment4.A1a());
                                                bundleA0G.putInt("attempts_left", iIntValue);
                                                bundleA0G.putLong("backoff_interval_millis", jLongValue);
                                                nl1 = ebPinCodeFreshlyCreatedRestoreFragment4.A00;
                                                ebPinCodeFreshlyCreatedRestoreFragment3 = ebPinCodeFreshlyCreatedRestoreFragment4;
                                                if (nl1 != null) {
                                                }
                                            } else {
                                                intentA08 = AnonymousClass001.A08(EnumC26000CMu.A0R.key);
                                                c03rArrA1b = AbstractC22356AkH.A1b("backoff_interval_millis", Long.valueOf(jLongValue), C18O.A0y("attempts_left", iIntValue));
                                                ebPinCodeFreshlyCreatedRestoreFragment = ebPinCodeFreshlyCreatedRestoreFragment4;
                                                intentPutExtra = intentA08.putExtra("bundle_extras", AbstractC071909t.A00(c03rArrA1b));
                                                ebPinCodeFreshlyCreatedRestoreFragment2 = ebPinCodeFreshlyCreatedRestoreFragment;
                                                ebPinCodeFreshlyCreatedRestoreFragment2.A1Y(intentPutExtra);
                                                dmrA0T2 = AbstractC22356AkH.A0T(c27562Cxb.A08);
                                                str5 = "PIN_CODE_LOGIN_LOCKED_PIN";
                                            }
                                        }
                                        dmrA0T2.A08(str5);
                                        return;
                                    }
                                    str6 = "restoreListener";
                                    C24750yX.A0O(str6);
                                    throw C0RU.createAndThrow();
                                }
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_DISABLED_PIN");
                                C22G c22gA0G5 = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                                C23J c23j5 = c27562Cxb.A05;
                                String strA0t = C18N.A0t(c27562Cxb.A00, 2132023643);
                                ViewState.LockedOutError lockedOutError = new ViewState.LockedOutError();
                                lockedOutError.A00 = strA0t;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c22gA0G5.A01(c23j5, lockedOutError);
                                c27562Cxb.A0N = true;
                                return;
                            case 5:
                                Number number3 = tFr.A03;
                                if (number3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                int iIntValue2 = number3.intValue();
                                Number number4 = tFr.A02;
                                if (number4 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long jLongValue2 = number4.longValue();
                                if (iIntValue2 > 0) {
                                    if (jLongValue2 <= 0) {
                                        EnumC22467Am7 enumC22467Am7A01 = ((C22465Am5) C272118f.A01(82226)).A01(C21n.A03);
                                        if (c27562Cxb.A0O && enumC22467Am7A01.isHighFrictionRestore && AbstractC22359AkK.A1Y(AbstractC22357AkI.A0U(c27562Cxb.A0E).A00())) {
                                            context2 = c27562Cxb.A00;
                                            i3 = 2132023484;
                                        } else {
                                            context2 = c27562Cxb.A00;
                                            i3 = 2132023634;
                                        }
                                        C27562Cxb.A00(c27562Cxb, C18N.A0t(context2, i3));
                                        dmrA0T2 = AbstractC22356AkH.A0T(c27562Cxb.A08);
                                        str5 = "PIN_CODE_LOGIN_WRONG_PIN";
                                    }
                                    dmrA0T2.A08(str5);
                                    return;
                                }
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_DISABLED_PIN");
                                C22G c22gA0G52 = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                                C23J c23j52 = c27562Cxb.A05;
                                String strA0t2 = C18N.A0t(c27562Cxb.A00, 2132023643);
                                ViewState.LockedOutError lockedOutError2 = new ViewState.LockedOutError();
                                lockedOutError2.A00 = strA0t2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c22gA0G52.A01(c23j52, lockedOutError2);
                                c27562Cxb.A0N = true;
                                return;
                            case 6:
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_DISABLED_PIN");
                                C22G c22gA0G522 = AbstractC22357AkI.A0G(c27562Cxb.A0A);
                                C23J c23j522 = c27562Cxb.A05;
                                String strA0t22 = C18N.A0t(c27562Cxb.A00, 2132023643);
                                ViewState.LockedOutError lockedOutError22 = new ViewState.LockedOutError();
                                lockedOutError22.A00 = strA0t22;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c22gA0G522.A01(c23j522, lockedOutError22);
                                c27562Cxb.A0N = true;
                                return;
                            case 7:
                            default:
                                AbstractC22356AkH.A0T(c27562Cxb.A08).A08("PIN_CODE_LOGIN_API_FAILURE");
                                C27562Cxb.A00(c27562Cxb, C18N.A0t(c27562Cxb.A00, 2132023641));
                                c27562Cxb.A0N = true;
                                return;
                        }
                    }
                    C21y.A03(C21n.A04, (C21y) C273418w.A0D(c27562Cxb.A06), true);
                    return;
                }
                return;
            case 6:
                SkN skN = (SkN) obj;
                C27856DAm c27856DAm = (C27856DAm) this.A00;
                if (skN != null) {
                    C27535Cwr c27535Cwr = c27856DAm.A0C;
                    c27535Cwr.A00("PIN_CODE_REGISTER_API_END");
                    EnumC56750SUk enumC56750SUk4 = skN.A00;
                    c27535Cwr.A00((enumC56750SUk4 == null || (iOrdinal3 = enumC56750SUk4.ordinal()) == -1 || iOrdinal3 == 0) ? "PIN_CODE_SETUP_SUCCESS" : "PIN_CODE_SETUP_FAIL");
                }
                if (skN == null || !C18O.A1Y(skN.A01, true)) {
                    String string = null;
                    if (skN != null && (enumC56750SUk = skN.A00) != null && (iOrdinal2 = enumC56750SUk.ordinal()) != -1 && iOrdinal2 != 0) {
                        if (iOrdinal2 == 1 || iOrdinal2 == 4) {
                            context3 = c27856DAm.A00;
                            i4 = 2132023605;
                        } else {
                            context3 = c27856DAm.A00;
                            i4 = 2132023604;
                        }
                        string = context3.getString(i4);
                    }
                    C25666C1y c25666C1y = new C25666C1y();
                    c25666C1y.A00 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    cpq = c25666C1y;
                } else {
                    cpq = C1z.A00;
                }
                c27856DAm.A0J.D60(cpq);
                if (cpq instanceof C25666C1y) {
                    String str7 = ((C25666C1y) cpq).A00;
                    if (str7 == null) {
                        str7 = "";
                    }
                    C27856DAm.A02(c27856DAm, str7);
                    return;
                }
                return;
            case 7:
                CP8 cp8 = (CP8) obj;
                CV1 cv1 = (CV1) this.A00;
                if (cp8 != null && (cp8 instanceof C93844aN) && ((C26065CQi) ((C93844aN) cp8).A00).A00.intValue() == 0) {
                    AbstractC22358AkJ.A0M(cv1.A02).A0H(1, false);
                    mutableLiveData = cv1.A01;
                    BSk bSk2 = (BSk) mutableLiveData.getValue();
                    if (bSk2 == null) {
                        bSk2 = new BSk(null, 7, 4, false, false, false);
                    }
                    c22gA0G2 = AbstractC22357AkI.A0G(cv1.A03);
                    bSk = new BSk(4, true, bSk2.A01, bSk2.A00);
                } else {
                    mutableLiveData = cv1.A01;
                    BSk bSk3 = (BSk) mutableLiveData.getValue();
                    if (bSk3 == null) {
                        bSk3 = new BSk(null, 7, 4, false, false, false);
                    }
                    c22gA0G2 = AbstractC22357AkI.A0G(cv1.A03);
                    bSk = new BSk(4, bSk3.A02, true, bSk3.A00);
                }
                c22gA0G2.A00(mutableLiveData, bSk);
                return;
            case 8:
                CP8 cp82 = (CP8) obj;
                if (cp82 instanceof C23227AzL) {
                    Exception exc = ((C23227AzL) cp82).A00;
                    if (exc != null) {
                        C26200CYh c26200CYh2 = (C26200CYh) this.A00;
                        C22G c22gA0G6 = AbstractC22357AkI.A0G(c26200CYh2.A08);
                        C23J c23j6 = c26200CYh2.A02;
                        C2v c2v = new C2v();
                        c2v.A00 = exc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c22gA0G6.A01(c23j6, c2v);
                    }
                    c26200CYh = (C26200CYh) this.A00;
                    c27634Cz1 = (C27634Cz1) C273418w.A0D(c26200CYh.A0A);
                    str = "DELETE_BACKUP_FAILED";
                } else {
                    c26200CYh = (C26200CYh) this.A00;
                    THD thd = c26200CYh.A00;
                    if (thd != null) {
                        thd.A01();
                    }
                    AbstractC22357AkI.A0G(c26200CYh.A08).A01(c26200CYh.A02, C2w.A00);
                    c27634Cz1 = (C27634Cz1) C273418w.A0D(c26200CYh.A0A);
                    str = "DELETE_BACKUP_SUCCESS";
                }
                c27634Cz1.A01(str);
                c22gA0G = AbstractC22357AkI.A0G(c26200CYh.A08);
                c23j = c26200CYh.A02;
                obj2 = C2y.A00;
                c22gA0G.A01(c23j, obj2);
                return;
            case 9:
                CP8 cp83 = (CP8) obj;
                String str8 = "empty error message";
                if (cp83 instanceof C23227AzL) {
                    Exception exc2 = ((C23227AzL) cp83).A00;
                    C0M4 c0m4 = ((Cr1) this.A00).A00.A00;
                    AbstractC22353AkE.A0b(c0m4).A0D("SET_OPTED_OUT", "FAIL");
                    dmuA0b = AbstractC22353AkE.A0b(c0m4);
                    if (exc2 != null && (message = exc2.getMessage()) != null) {
                        str8 = message;
                    }
                } else if (cp83 instanceof C93844aN) {
                    C0M4 c0m42 = ((Cr1) this.A00).A00.A00;
                    AbstractC22353AkE.A0b(c0m42).A0D("SET_OPTED_OUT", "SUCCESS");
                    AbstractC22353AkE.A0b(c0m42).A05(CLG.A03);
                    return;
                } else {
                    if (cp83 != null) {
                        throw C18N.A16();
                    }
                    C0M4 c0m43 = ((Cr1) this.A00).A00.A00;
                    AbstractC22353AkE.A0b(c0m43).A0D("SET_OPTED_OUT", "FAIL");
                    dmuA0b = AbstractC22353AkE.A0b(c0m43);
                }
                dmuA0b.A08(str8);
                return;
            case 10:
                CP8 cp84 = (CP8) obj;
                if (cp84 == null) {
                    throw AnonymousClass001.A0O();
                }
                EncryptedBackupsNuxViewData encryptedBackupsNuxViewData = (EncryptedBackupsNuxViewData) this.A00;
                C22G c22gA0G7 = AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09);
                C23J c23j7 = encryptedBackupsNuxViewData.A05;
                Boolean boolA0g = C18N.A0g();
                c22gA0G7.A01(c23j7, boolA0g);
                encryptedBackupsNuxViewData.A00.AV3("RESTORE_WITH_RC_API_END");
                if (cp84 instanceof C93844aN) {
                    AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09).A01(encryptedBackupsNuxViewData.A04, boolA0g);
                    AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09).A00(encryptedBackupsNuxViewData.A02, EnumC25895CIt.A03);
                    return;
                }
                if (!(cp84 instanceof C23227AzL)) {
                    throw C18N.A16();
                }
                boolean z = ((C23227AzL) cp84).A00 instanceof WrongRecoveryCodeException;
                C22G c22gA0G8 = AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09);
                C23J c23j8 = encryptedBackupsNuxViewData.A04;
                if (z) {
                    c22gA0G8.A01(c23j8, AnonymousClass001.A0K());
                    u9x = encryptedBackupsNuxViewData.A00;
                    str2 = "RESTORE_WITH_RC_WRONG_CODE";
                } else {
                    c22gA0G8.A01(c23j8, boolA0g);
                    AbstractC22357AkI.A0G(encryptedBackupsNuxViewData.A09).A00(encryptedBackupsNuxViewData.A02, EnumC25895CIt.A02);
                    u9x = encryptedBackupsNuxViewData.A00;
                    str2 = "RESTORE_WITH_RC_API_FAILURE";
                }
                u9x.AV3(str2);
                return;
            case 11:
                boolean z2 = obj instanceof C93844aN;
                C27548CxF c27548CxF = (C27548CxF) this.A00;
                if (z2) {
                    AbstractC22357AkI.A0T(c27548CxF.A05).A0D("SETUP_TYPE", CLG.A03.type);
                    AbstractC22356AkH.A0U(c27548CxF.A04).A0F();
                    crd = C32.A00;
                } else {
                    crd = C2z.A00;
                }
                AbstractC22357AkI.A0T(c27548CxF.A05).A0C("SET_OPTED_OUT", crd.A00);
                C22G c22gA0G9 = AbstractC22357AkI.A0G(c27548CxF.A03);
                c23j2 = c27548CxF.A00;
                c22g = c22gA0G9;
                obj4 = crd;
                c22g.A01(c23j2, obj4);
                return;
            case 12:
                boolean z3 = obj instanceof C93844aN;
                c26150CUf = (C26150CUf) this.A00;
                if (z3) {
                    THD thd2 = (THD) C273418w.A0D(c26150CUf.A03);
                    DMU dmuA0T = AbstractC22357AkI.A0T(c26150CUf.A04);
                    C24750yX.A0G(dmuA0T, 0);
                    thd2.A03 = dmuA0T;
                    c22iA01 = ((THD) C273418w.A0D(c26150CUf.A03)).A01();
                    c27991DHn = new C27991DHn(c26150CUf, 13);
                    c22iA01.A04(c27991DHn);
                    return;
                }
                Object obj6 = C33.A00;
                objA0D = C273418w.A0D(c26150CUf.A02);
                obj3 = obj6;
                c23j2 = c26150CUf.A00;
                c22g = (C22G) objA0D;
                obj4 = obj3;
                c22g.A01(c23j2, obj4);
                return;
            case 13:
                if (obj instanceof C0UP) {
                    AbstractC22357AkI.A0T(((C26150CUf) this.A00).A04).A09("SETUP_ADVANCED_SETUP_LOCAL_STORAGE_FAILED_TO_DELETE_RC");
                }
                C26150CUf c26150CUf3 = (C26150CUf) this.A00;
                c22iA01 = C22A.A03(AbstractC22358AkJ.A0M(c26150CUf3.A01), CL2.A04);
                i = 14;
                c26150CUf2 = c26150CUf3;
                c27991DHn = new C27991DHn(c26150CUf2, i);
                c22iA01.A04(c27991DHn);
                return;
            case 14:
                boolean z4 = obj instanceof C93844aN;
                c26150CUf = (C26150CUf) this.A00;
                Object obj7 = z4 ? C36.A00 : C33.A00;
                objA0D = C273418w.A0D(c26150CUf.A02);
                obj3 = obj7;
                c23j2 = c26150CUf.A00;
                c22g = (C22G) objA0D;
                obj4 = obj3;
                c22g.A01(c23j2, obj4);
                return;
            case 15:
                CP8 cp85 = (CP8) obj;
                boolean z5 = cp85 instanceof C93844aN;
                C27609CyX c27609CyX = (C27609CyX) this.A00;
                if (z5) {
                    c27609CyX.A00 = (String) ((C93844aN) cp85).A00;
                    c27609CyX.A01 = false;
                    c22gA0G = AbstractC22357AkI.A0G(c27609CyX.A05);
                    c23j = c27609CyX.A02;
                    obj2 = C39.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                }
                Object obj8 = C37.A00;
                c27609CyX.A01 = false;
                C22G c22gA0G10 = AbstractC22357AkI.A0G(c27609CyX.A05);
                c23j2 = c27609CyX.A02;
                c22g = c22gA0G10;
                obj4 = obj8;
                c22g.A01(c23j2, obj4);
                return;
            case 16:
                CP8 cp86 = (CP8) obj;
                str6 = "stateMachine";
                if ((cp86 instanceof C93844aN) && AnonymousClass001.A1U(((C93844aN) cp86).A00)) {
                    C27481Cvq c27481Cvq2 = ((EbOneTimeCodeGenerateFlowViewData) this.A00).A04;
                    if (c27481Cvq2 != null) {
                        obj5 = D5K.A00;
                        c27481Cvq = c27481Cvq2;
                        c27481Cvq.A01(obj5);
                        return;
                    }
                    C24750yX.A0O(str6);
                    throw C0RU.createAndThrow();
                }
                C27481Cvq c27481Cvq3 = ((EbOneTimeCodeGenerateFlowViewData) this.A00).A04;
                if (c27481Cvq3 != null) {
                    obj5 = D5J.A00;
                    c27481Cvq = c27481Cvq3;
                    c27481Cvq.A01(obj5);
                    return;
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 17:
                CP8 cp87 = (CP8) obj;
                if (cp87 instanceof C93844aN) {
                    C26214CYv c26214CYv = (C26214CYv) ((C93844aN) cp87).A00;
                    long j = c26214CYv.A00;
                    String str9 = c26214CYv.A01;
                    EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = (EbOneTimeCodeGenerateFlowViewData) this.A00;
                    str6 = "stateMachine";
                    if (Long.valueOf(j) == null || str9 == null) {
                        C27481Cvq c27481Cvq4 = ebOneTimeCodeGenerateFlowViewData.A04;
                        if (c27481Cvq4 != null) {
                            obj5 = D5H.A00;
                            c27481Cvq = c27481Cvq4;
                            c27481Cvq.A01(obj5);
                            return;
                        }
                    } else {
                        C27481Cvq c27481Cvq5 = ebOneTimeCodeGenerateFlowViewData.A04;
                        if (c27481Cvq5 != null) {
                            C23893BPv c23893BPv = new C23893BPv();
                            c23893BPv.A01 = str9;
                            c23893BPv.A00 = j;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj5 = c23893BPv;
                            c27481Cvq = c27481Cvq5;
                            c27481Cvq.A01(obj5);
                            return;
                        }
                    }
                } else {
                    str6 = "stateMachine";
                    C27481Cvq c27481Cvq6 = ((EbOneTimeCodeGenerateFlowViewData) this.A00).A04;
                    if (c27481Cvq6 != null) {
                        c27481Cvq6.A01(D5H.A00);
                        return;
                    }
                }
                C24750yX.A0O(str6);
                throw C0RU.createAndThrow();
            case 18:
                CP8 cp88 = (CP8) obj;
                boolean z6 = cp88 instanceof C23227AzL;
                CX3 cx3 = (CX3) this.A00;
                DMU dmu = cx3.A03;
                if (z6) {
                    Exception exc3 = ((C23227AzL) cp88).A00;
                    if (exc3 == null || (message2 = exc3.getMessage()) == null) {
                        message2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    }
                    dmu.A0C("ERROR_REASON", message2);
                    dmu.A09("DELETE_BACKUP_FAILURE");
                    c22gA0G = AbstractC22357AkI.A0G(cx3.A02);
                    c23j = cx3.A00;
                    obj2 = C25672C3f.A00;
                } else {
                    dmu.A09("DELETE_BACKUP_SUCCESS");
                    c22gA0G = AbstractC22357AkI.A0G(cx3.A02);
                    c23j = cx3.A00;
                    obj2 = C25673C3g.A00;
                }
                c22gA0G.A01(c23j, obj2);
                return;
            case 19:
                CP8 cp89 = (CP8) obj;
                if (!(cp89 instanceof C23227AzL)) {
                    C26167CVp c26167CVp = (C26167CVp) this.A00;
                    if (c26167CVp.A08) {
                        ((C27582Cy0) C273418w.A0D(c26167CVp.A06)).A01("WEB_EOTR_RESET_CH_MOBILE_DELETE_EB_SUCCESS");
                    }
                    AbstractC22356AkH.A0T(c26167CVp.A07).A02(c26167CVp.A01, "RESTORE_END_OF_ROAD_RESET_CHAT_HISTORY_DELETE_BACKUP_SUCCESS");
                    THD thd3 = c26167CVp.A00;
                    if (thd3 != null) {
                        thd3.A01();
                    }
                    c22gA0G = AbstractC22357AkI.A0G(c26167CVp.A05);
                    c23j = c26167CVp.A02;
                    obj2 = C3r.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                }
                Exception exc4 = ((C23227AzL) cp89).A00;
                if (exc4 != null) {
                    C26167CVp c26167CVp2 = (C26167CVp) this.A00;
                    C22G c22gA0G11 = AbstractC22357AkI.A0G(c26167CVp2.A05);
                    C23J c23j9 = c26167CVp2.A02;
                    C3q c3q = new C3q();
                    c3q.A00 = exc4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22gA0G11.A01(c23j9, c3q);
                }
                C26167CVp c26167CVp3 = (C26167CVp) this.A00;
                if (c26167CVp3.A08) {
                    ((C27582Cy0) C273418w.A0D(c26167CVp3.A06)).A01("WEB_EOTR_RESET_CH_MOBILE_DELETE_EB_FAILED");
                    return;
                }
                dmrA0T2 = AbstractC22356AkH.A0T(c26167CVp3.A07);
                str5 = "RESTORE_END_OF_ROAD_RESET_CHAT_HISTORY_DELETE_BACKUP_FAILED";
                dmrA0T2.A08(str5);
                return;
            case 20:
                CP8 cp810 = (CP8) obj;
                boolean z7 = cp810 instanceof C93844aN;
                cXh = (CXh) this.A00;
                c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                if (!z7) {
                    c23j = cXh.A02;
                    obj2 = C3x.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                } else {
                    c22gA0G.A01(cXh.A01, ((C93844aN) cp810).A00);
                    c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                    c23j = cXh.A02;
                    obj2 = C40.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                }
            case 21:
                boolean z8 = obj instanceof C93844aN;
                cXh = (CXh) this.A00;
                if (!z8) {
                    c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                    c23j = cXh.A02;
                    obj2 = C3x.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                }
                cXh.A00();
                c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                c23j = cXh.A02;
                obj2 = C40.A00;
                c22gA0G.A01(c23j, obj2);
                return;
            case 22:
                boolean z9 = obj instanceof C93844aN;
                CXh cXh3 = (CXh) this.A00;
                if (!z9) {
                    AbstractC22357AkI.A0G(cXh3.A07).A01(cXh3.A02, C3x.A00);
                    ((C27643CzE) C273418w.A0D(cXh3.A04)).A02("SETUP_END");
                    ((C27643CzE) C273418w.A0D(cXh3.A04)).A02("SETUP_FAILURE");
                    return;
                }
                cXh3.A00();
                C22G c22gA0G12 = AbstractC22357AkI.A0G(cXh3.A07);
                C23J c23j10 = cXh3.A02;
                c22gA0G12.A01(c23j10, C3y.A00);
                if (C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(cXh3.A06), 36315726617126963L)) {
                    AbstractC42681u7.A02(null, null, new C22938AuA(C273418w.A0D(cXh3.A03), EnumC25999CMt.A0Y, (Object) null, (InterfaceC09350Kg) null, 45), AbstractC93754aD.A10(), 3);
                }
                ((C27643CzE) C273418w.A0D(cXh3.A04)).A02("SETUP_END");
                ((C27643CzE) C273418w.A0D(cXh3.A04)).A02("SETUP_SUCCESS");
                AbstractC22357AkI.A0G(cXh3.A07).A01(c23j10, C40.A00);
                return;
            case 23:
                CP8 cp811 = (CP8) obj;
                if (cp811 instanceof C93844aN) {
                    List list = ((C26063CQg) ((C93844aN) cp811).A00).A00;
                    ArrayList<CZH> arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj9 : list) {
                        if (((CZH) obj9).A00 == CLS.A07) {
                            arrayListA0t.add(obj9);
                        }
                    }
                    C0BN c0bn = new C0BN();
                    for (CZH czh : arrayListA0t) {
                        CXh cXh4 = (CXh) this.A00;
                        C27992DHo.A00(AbstractC22358AkJ.A0M(cXh4.A05).A0F(czh.A05), c0bn, cXh4, 23);
                    }
                    boolean z10 = c0bn.element;
                    CXh cXh5 = (CXh) this.A00;
                    ((C27643CzE) C273418w.A0D(cXh5.A04)).A03("REMOVE_ALL_END");
                    ((C27643CzE) C273418w.A0D(cXh5.A04)).A03(z10 ? "REMOVE_ALL_FAILURE" : "REMOVE_ALL_SUCCESS");
                    return;
                }
                return;
            case 24:
                boolean z11 = obj instanceof C93844aN;
                CXh cXh6 = (CXh) this.A00;
                ((C27643CzE) C273418w.A0D(cXh6.A04)).A02("OPT_IN_END");
                C27643CzE c27643CzE = (C27643CzE) C273418w.A0D(cXh6.A04);
                if (z11) {
                    c27643CzE.A02("OPT_IN_SUCCESS");
                    ((C27643CzE) C273418w.A0D(cXh6.A04)).A02("SETUP_START");
                    A00(AbstractC22358AkJ.A0M(cXh6.A05).A0G("EncryptedBackupsMoreOptionsViewData", false, true, true), cXh6, 22);
                    AbstractC22357AkI.A0G(cXh6.A07).A01(cXh6.A02, C40.A00);
                    C27643CzE c27643CzE2 = (C27643CzE) C273418w.A0D(cXh6.A04);
                    AbstractC93744aC.A0O(c27643CzE2.A06).flowEndSuccess(c27643CzE2.A00);
                    return;
                }
                str3 = "OPT_IN_FAILURE";
                c27643CzE.A02("OPT_IN_FAILURE");
                cXh2 = cXh6;
                C27643CzE c27643CzE3 = (C27643CzE) C273418w.A0D(cXh2.A04);
                AbstractC93744aC.A0O(c27643CzE3.A06).flowEndFail(c27643CzE3.A00, str3, null);
                c22gA0G = AbstractC22357AkI.A0G(cXh2.A07);
                c23j = cXh2.A02;
                obj2 = C3x.A00;
                c22gA0G.A01(c23j, obj2);
                return;
            case 25:
                CXh cXh7 = (CXh) this.A00;
                ((C27643CzE) C273418w.A0D(cXh7.A04)).A03("OPT_OUT_END");
                boolean z12 = obj instanceof C93844aN;
                C27643CzE c27643CzE4 = (C27643CzE) C273418w.A0D(cXh7.A04);
                if (!z12) {
                    str3 = "OPT_OUT_FAILURE";
                    c27643CzE4.A03("OPT_OUT_FAILURE");
                    cXh2 = cXh7;
                    C27643CzE c27643CzE32 = (C27643CzE) C273418w.A0D(cXh2.A04);
                    AbstractC93744aC.A0O(c27643CzE32.A06).flowEndFail(c27643CzE32.A00, str3, null);
                    c22gA0G = AbstractC22357AkI.A0G(cXh2.A07);
                    c23j = cXh2.A02;
                    obj2 = C3x.A00;
                    c22gA0G.A01(c23j, obj2);
                    return;
                }
                c27643CzE4.A03("OPT_OUT_SUCCESS");
                ((C27643CzE) C273418w.A0D(cXh7.A04)).A03("REMOVE_ALL_START");
                C22G c22gA0G13 = AbstractC22357AkI.A0G(cXh7.A07);
                C23J c23j11 = cXh7.A02;
                C3y c3y = C3y.A00;
                c22gA0G13.A01(c23j11, c3y);
                A00(AbstractC22358AkJ.A0M(cXh7.A05).A07(), cXh7, 23);
                C29054DmG.A04(C273418w.A0D(cXh7.A03), null, AbstractC93754aD.A10(), 30);
                C27643CzE c27643CzE5 = (C27643CzE) C273418w.A0D(cXh7.A04);
                AbstractC93744aC.A0O(c27643CzE5.A06).flowEndSuccess(c27643CzE5.A01);
                AbstractC22357AkI.A0G(cXh7.A07).A01(cXh7.A02, c3y);
                c22iA01 = AbstractC22358AkJ.A0M(cXh7.A05).A0G("EncryptedBackupsMoreOptionsViewData", false, true, false);
                i = 21;
                c26150CUf2 = cXh7;
                c27991DHn = new C27991DHn(c26150CUf2, i);
                c22iA01.A04(c27991DHn);
                return;
            case 26:
                boolean z13 = obj instanceof C93844aN;
                EncryptedBackupDebugActivity encryptedBackupDebugActivity = (EncryptedBackupDebugActivity) this.A00;
                if (!z13) {
                    encryptedBackupDebugActivity.A04.postDelayed(new DdS(encryptedBackupDebugActivity), 500L);
                    return;
                }
                C27643CzE c27643CzE6 = (C27643CzE) C272118f.A01(82209);
                c27643CzE6.A00(EnumC25999CMt.A0Y);
                AbstractC93744aC.A0O(c27643CzE6.A06).flowEndSuccess(c27643CzE6.A02);
                encryptedBackupDebugActivity.finish();
                encryptedBackupDebugActivity.A04.post(new RunnableC28723Dfk(encryptedBackupDebugActivity, "optout backup on device"));
                return;
            case 27:
                ((AbstractC62992t9) this.A00).set(C18N.A0g());
                return;
            default:
                CP8 cp812 = (CP8) obj;
                if (cp812 instanceof C93844aN) {
                    Object obj10 = ((C93844aN) cp812).A00;
                    if (obj10 instanceof C21n) {
                        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                        Boolean boolValueOf = Boolean.valueOf(C18O.A1W(C21n.A04, obj10));
                        advancedCryptoSharedMediaTabContentImplementation.A0M = boolValueOf;
                        if (C18O.A1Y(boolValueOf, true)) {
                            AdvancedCryptoSharedMediaTabContentImplementation.A02(advancedCryptoSharedMediaTabContentImplementation.A03, advancedCryptoSharedMediaTabContentImplementation);
                            return;
                        }
                        advancedCryptoSharedMediaTabContentImplementation.A0I.A0A(AdvancedCryptoSharedMediaTabContentImplementation.A0l, C0RG.A0Y);
                        advancedCryptoSharedMediaTabContentImplementation.A0j = true;
                        C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
                        C27859DAp.A04(c27859DAp, C28534DcO.A00(C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 10), 29), C5Q4.A03((C5Q4) C273418w.A0D(c27859DAp.A07().A01), C22388Ako.A00(advancedCryptoSharedMediaTabContentImplementation, 129), 0, c27859DAp.A0G.A01));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.encryptedbackups.statemanager.model.C0066x4673a476;
import com.encryptedbackups.statemanager.model.CreateVirtualDeviceException;
import com.encryptedbackups.statemanager.model.TPIDException;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DHo */
/* loaded from: classes6.dex */
public final class C27992DHo implements C48Y {

    /* renamed from: $t */
    public final int f1222$t;
    public final Object A00;
    public final Object A01;

    public C27992DHo(Object obj, Object obj2, int i) {
        this.f1222$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @NeverInline
    public static void A00(C22I c22i, Object obj, Object obj2, int i) {
        c22i.A04(new C27992DHo(obj, obj2, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:263:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0317  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        CP8 cp8A00;
        Object obj2;
        EnumC25935CKh enumC25935CKh;
        String strA0b;
        Context context;
        String str;
        EnumC56750SUk enumC56750SUk;
        String string;
        C27645CzG c27645CzG;
        String str2;
        Number number;
        int i;
        Function1 function1;
        CKQ ckq;
        C41796Jnj c41796Jnj;
        Integer num;
        C22G c22gA0G;
        C23J c23j;
        Object obj3;
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel;
        Integer num2;
        ViewState error;
        LifecycleOwner lifecycleOwner;
        switch (this.f1222$t) {
            case 0:
                CP8 cp8A002 = (CP8) obj;
                ((C3K0) this.A00).A01(cp8A002);
                C22I c22i = (C22I) this.A01;
                if (cp8A002 == null) {
                    cp8A002 = C23227AzL.A00(new CreateVirtualDeviceException());
                }
                c22i.A05(cp8A002);
                return;
            case 1:
                cp8A00 = (CP8) obj;
                ((C3K0) this.A00).A01(cp8A00);
                if (cp8A00 == null) {
                    C22I.A01((C22I) this.A01, new TPIDException());
                    return;
                }
                obj2 = this.A01;
                ((C22I) obj2).A05(cp8A00);
                return;
            case 2:
                cp8A00 = (CP8) obj;
                ((C3K0) this.A00).A01(cp8A00);
                if (cp8A00 == null) {
                    C22I.A01((C22I) this.A01, new TPIDException());
                    return;
                }
                obj2 = this.A01;
                ((C22I) obj2).A05(cp8A00);
                return;
            case 3:
                cp8A00 = (CP8) obj;
                ((C3K0) this.A00).A01(cp8A00);
                if (cp8A00 == null) {
                    C22I.A01((C22I) this.A01, new TPIDException());
                    return;
                }
                obj2 = this.A01;
                ((C22I) obj2).A05(cp8A00);
                return;
            case 4:
                cp8A00 = (CP8) obj;
                ((C3K0) this.A00).A01(cp8A00);
                if (cp8A00 == null) {
                    C22I.A01((C22I) this.A01, new TPIDException());
                    return;
                }
                obj2 = this.A01;
                ((C22I) obj2).A05(cp8A00);
                return;
            case 5:
                CP8 cp8 = (CP8) obj;
                C3K0 c3k0 = (C3K0) this.A01;
                c3k0.A02.markerPoint(1021652377, c3k0.A01, "update_virtual_device_timestamp_end");
                if (cp8 instanceof C93844aN) {
                    boolean zA1U = AnonymousClass001.A1U(((C93844aN) cp8).A00);
                    if (zA1U) {
                        enumC25935CKh = EnumC25935CKh.A02;
                    } else {
                        if (zA1U) {
                            throw C18N.A16();
                        }
                        enumC25935CKh = EnumC25935CKh.A03;
                    }
                    cp8A00 = new C93844aN(enumC25935CKh);
                    c3k0.A00();
                } else {
                    cp8A00 = C23227AzL.A00(new C0066x4673a476());
                    c3k0.A01(cp8A00);
                }
                obj2 = this.A00;
                ((C22I) obj2).A05(cp8A00);
                return;
            case 6:
                if (obj != null) {
                    if (obj instanceof C11260To) {
                        AbstractC22359AkK.A1Q(C273418w.A0A(((C22447Aln) this.A01).A04), C1YC.A0X);
                        return;
                    } else {
                        if (!(obj instanceof C0UP)) {
                            throw C18N.A16();
                        }
                        ((L8B) C273418w.A0D(((C22447Aln) this.A01).A03)).A0A("machine_id_store_error");
                        return;
                    }
                }
                return;
            case 7:
                if (obj != null) {
                    if (obj instanceof C11260To) {
                        c41796Jnj = (C41796Jnj) C273418w.A0D(((C27851D9w) this.A01).A00);
                        num = C0RG.A05;
                    } else {
                        if (!(obj instanceof C0UP)) {
                            throw C18N.A16();
                        }
                        c41796Jnj = (C41796Jnj) C273418w.A0D(((C27851D9w) this.A01).A00);
                        num = C0RG.A04;
                    }
                    c41796Jnj.A03(num, (HashMap) this.A00);
                    return;
                }
                return;
            case 8:
                CP8 cp82 = (CP8) obj;
                if (cp82 instanceof C93844aN) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Backup status: ");
                    strA0b = AnonymousClass001.A0b(((C93844aN) cp82).A00, sbA0k);
                } else {
                    strA0b = "Error fetching backup state";
                }
                C27382Cty.A00((Context) this.A00, strA0b, 0);
                return;
            case 9:
                CP8 cp83 = (CP8) obj;
                if (cp83 instanceof C93844aN) {
                    String str3 = (String) ((C93844aN) cp83).A00;
                    C27382Cty c27382Cty = (C27382Cty) this.A01;
                    C22A.A04(AbstractC22358AkJ.A0M(c27382Cty.A07), AbstractC22361AkM.A0s(c27382Cty.A0I)).A04(new C58823TdH(this.A00, c27382Cty, str3, 1));
                    return;
                } else {
                    context = (Context) this.A00;
                    str = "Creating a Block store VD failed";
                    C27382Cty.A00(context, str, 0);
                    return;
                }
            case 10:
                strA0b = obj instanceof C93844aN ? "Backup restore succeeded" : "Backup restore failed";
                C27382Cty.A00((Context) this.A00, strA0b, 0);
                return;
            case 11:
                CP9 cp9 = (CP9) obj;
                if (cp9 != null && (cp9 instanceof C23229AzN)) {
                    C27382Cty c27382Cty2 = (C27382Cty) this.A01;
                    A00(AbstractC22358AkJ.A0M(c27382Cty2.A07).A0E(CLS.A04, ((C23229AzN) cp9).A00, AbstractC22361AkM.A0s(c27382Cty2.A0I), null, null), this.A00, c27382Cty2, 10);
                    return;
                }
                context = (Context) this.A00;
                str = "Couldn't fetch recovery code from Block Store";
                C27382Cty.A00(context, str, 0);
                return;
            case 12:
                strA0b = obj instanceof C93844aN ? "Update Base Timestamp for TTL succeeded" : "Update Base Timestamp for TTL failed";
                C27382Cty.A00((Context) this.A00, strA0b, 0);
                return;
            case 13:
                CP9 cp92 = (CP9) obj;
                if (cp92 != null && (cp92 instanceof C23229AzN)) {
                    C27382Cty c27382Cty3 = (C27382Cty) this.A01;
                    A00(C22A.A05(AbstractC22358AkJ.A0M(c27382Cty3.A07), ((C23229AzN) cp92).A00), this.A00, c27382Cty3, 12);
                    return;
                }
                context = (Context) this.A00;
                str = "Couldn't fetch recovery code from Block Store";
                C27382Cty.A00(context, str, 0);
                return;
            case 14:
                CP9 cp93 = (CP9) obj;
                if (cp93 == null || (cp93 instanceof C23230AzO)) {
                    context = (Context) this.A00;
                    str = "Couldn't find recovery code from block store";
                    C27382Cty.A00(context, str, 0);
                    return;
                } else {
                    if (!(cp93 instanceof C23229AzN)) {
                        throw C18N.A16();
                    }
                    C27382Cty c27382Cty4 = (C27382Cty) this.A01;
                    Context context2 = (Context) this.A00;
                    C24750yX.A0K(context2, C18M.A00(2));
                    ((Activity) context2).runOnUiThread(new RunnableC28802Dh1(context2, (C23229AzN) cp93, c27382Cty4));
                    return;
                }
            case 15:
                strA0b = obj instanceof C93844aN ? "Opt out succeeded" : "Opt out failed";
                C27382Cty.A00((Context) this.A00, strA0b, 0);
                return;
            case 16:
                CP8 cp84 = (CP8) obj;
                strA0b = ((cp84 instanceof C93844aN) && AnonymousClass001.A1U(((C93844aN) cp84).A00)) ? "Remove device succeeded" : "Remove device failed";
                C27382Cty.A00((Context) this.A00, strA0b, 0);
                return;
            case 17:
                CP8 cp85 = (CP8) obj;
                boolean z = cp85 instanceof C93844aN;
                C27382Cty c27382Cty5 = (C27382Cty) this.A01;
                String strA0T = z ? AbstractC10760Rg.A0T("Opted out check succeeded\nis_user_opted_out = (", ')', AnonymousClass001.A1U(((C93844aN) cp85).A00)) : "Opted out check failed";
                Context context3 = (Context) this.A00;
                C24750yX.A0K(context3, C18M.A00(2));
                ((Activity) context3).runOnUiThread(new RunnableC28801Dh0(context3, c27382Cty5, strA0T));
                return;
            case 18:
                CP8 cp86 = (CP8) obj;
                if (!(cp86 instanceof C93844aN)) {
                    context = (Context) this.A00;
                    str = "Error fetching trusted contact ids";
                    C27382Cty.A00(context, str, 0);
                    return;
                } else {
                    String strA0j = C18O.A0j(", ", (Iterable) ((C93844aN) cp86).A00, null);
                    C27382Cty c27382Cty6 = (C27382Cty) this.A01;
                    String strA0Z = AbstractC10760Rg.A0Z("Trusted contact ids: ", strA0j);
                    Context context4 = (Context) this.A00;
                    C24750yX.A0K(context4, C18M.A00(2));
                    ((Activity) context4).runOnUiThread(new RunnableC28801Dh0(context4, c27382Cty6, strA0Z));
                    return;
                }
            case 19:
                SkV skV = (SkV) obj;
                C23096Ax2 c23096Ax2 = (C23096Ax2) this.A01;
                Context context5 = (Context) this.A00;
                if (skV != null && (enumC56750SUk = skV.A00) != null) {
                    switch (enumC56750SUk.ordinal()) {
                        case -1:
                        case 0:
                            break;
                        case 1:
                        case 4:
                            string = context5.getString(2132023633);
                            C24750yX.A0C(string);
                            C23096Ax2.A00(c23096Ax2, string);
                            boolean z2 = c23096Ax2.A09;
                            c27645CzG = c23096Ax2.A06;
                            str2 = !z2 ? "HIGH_FRICTION_PIN_REMINDER_ERROR_RETRY" : "LOW_FRICTION_PIN_REMINDER_ERROR_RETRY";
                            c27645CzG.A01(str2);
                            return;
                        case 2:
                        case 8:
                            i = 2132023642;
                            C23096Ax2.A00(c23096Ax2, C18N.A0t(context5, i));
                            boolean z3 = c23096Ax2.A09;
                            c27645CzG = c23096Ax2.A06;
                            str2 = !z3 ? "HIGH_FRICTION_PIN_REMINDER_ERROR_NO_RETRY" : "LOW_FRICTION_PIN_REMINDER_ERROR_NO_RETRY";
                            c27645CzG.A01(str2);
                            return;
                        case 3:
                            number = skV.A02;
                            if (number != null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iIntValue = number.intValue();
                            if (iIntValue > 0) {
                                Number number2 = skV.A01;
                                if (number2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long jLongValue = number2.longValue() * 1000;
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append(context5.getString(2132023635, AnonymousClass001.A1Z(10 - iIntValue)));
                                if (jLongValue > 0) {
                                    long jA00 = C273418w.A00(c23096Ax2.A02) + jLongValue;
                                    sbA0k2.append(" ");
                                    sbA0k2.append(C18O.A0f(context5, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(c23096Ax2.A03), C0RG.A0O, jA00), 2132023644));
                                }
                                sbA0k2.append(" ");
                                string = AnonymousClass001.A0e(AbstractC22360AkL.A0r(context5.getResources(), iIntValue, R.plurals._name_removed__res_0x7f12004d), sbA0k2);
                                C24750yX.A0C(string);
                                C23096Ax2.A00(c23096Ax2, string);
                                boolean z22 = c23096Ax2.A09;
                                c27645CzG = c23096Ax2.A06;
                                if (!z22) {
                                }
                                c27645CzG.A01(str2);
                                return;
                            }
                            C23096Ax2.A00(c23096Ax2, C18N.A0t(context5, 2132023643));
                            boolean z4 = c23096Ax2.A09;
                            c27645CzG = c23096Ax2.A06;
                            str2 = !z4 ? "HIGH_FRICTION_PIN_REMINDER_LOCKOUT" : "LOW_FRICTION_PIN_REMINDER_LOCKOUT";
                            c27645CzG.A01(str2);
                            return;
                        case 5:
                            Number number3 = skV.A02;
                            if (number3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iIntValue2 = number3.intValue();
                            Number number4 = skV.A01;
                            if (number4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long jLongValue2 = number4.longValue();
                            if (iIntValue2 <= 0) {
                                C23096Ax2.A00(c23096Ax2, C18N.A0t(context5, 2132023643));
                                boolean z42 = c23096Ax2.A09;
                                c27645CzG = c23096Ax2.A06;
                                if (!z42) {
                                }
                            } else {
                                if (jLongValue2 <= 0) {
                                    C23096Ax2.A00(c23096Ax2, C18N.A0t(context5, 2132023634));
                                    boolean z5 = c23096Ax2.A09;
                                    c27645CzG = c23096Ax2.A06;
                                    str2 = z5 ? "HIGH_FRICTION_PIN_REMINDER_WRONG_PIN" : "LOW_FRICTION_PIN_REMINDER_WRONG_PIN";
                                }
                                number = skV.A02;
                                if (number != null) {
                                }
                            }
                            c27645CzG.A01(str2);
                            return;
                        case 6:
                            break;
                        case 7:
                        default:
                            i = 2132023641;
                            C23096Ax2.A00(c23096Ax2, C18N.A0t(context5, i));
                            boolean z32 = c23096Ax2.A09;
                            c27645CzG = c23096Ax2.A06;
                            if (!z32) {
                            }
                            c27645CzG.A01(str2);
                            return;
                    }
                }
                C0WC c0wc = c23096Ax2.A07;
                BSO bso = (BSO) c0wc.getValue();
                AbstractC22356AkH.A1U(c0wc, new BSO(bso.A00, bso.A01, true, 0));
                return;
            case 20:
                CP8 cp87 = (CP8) obj;
                if (cp87 instanceof C93844aN) {
                    C34446GSu c34446GSu = (C34446GSu) this.A01;
                    if (C34446GSu.A07(c34446GSu)) {
                        C34446GSu.A00(c34446GSu).markerPoint(948058566, 0, "SPECTRA_EB_ADD_DEVICE_SUCCESS");
                        C34446GSu.A00(c34446GSu).markerEnd(948058566, 0, (short) 2);
                    }
                    function1 = (Function1) this.A00;
                    ckq = CKQ.A09;
                } else {
                    if (cp87 instanceof C23227AzL) {
                        C18960nH.A0H("EncryptedBackupsMetaOwnedHelpers", "Failed to add device to backup", ((C23227AzL) cp87).A00);
                    } else {
                        if (cp87 != null) {
                            throw C18N.A16();
                        }
                        C18960nH.A0E("EncryptedBackupsMetaOwnedHelpers", "Add device result is null");
                    }
                    C34446GSu c34446GSu2 = (C34446GSu) this.A01;
                    if (C34446GSu.A07(c34446GSu2)) {
                        AbstractC22362AkN.A1Q(c34446GSu2, C34446GSu.A00(c34446GSu2), "SPECTRA_EB_ADD_DEVICE_ERROR");
                    }
                    function1 = (Function1) this.A00;
                    ckq = CKQ.A02;
                }
                function1.invoke(ckq);
                return;
            case 21:
                CP8 cp88 = (CP8) obj;
                if (cp88 instanceof C93844aN) {
                    ((Function1) this.A00).invoke(((C93844aN) cp88).A00);
                    return;
                } else {
                    C469124m c469124m = (C469124m) this.A01;
                    AbstractC22357AkI.A0G(c469124m.A07).A01(c469124m.A04, C2t.A00);
                    return;
                }
            case 22:
                CP8 cp89 = (CP8) obj;
                if (cp89 != null && (cp89 instanceof C93844aN)) {
                    switch (((C26065CQi) ((C93844aN) cp89).A00).A00.intValue()) {
                        case 0:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_ADD_DEVICE_FINISHED");
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A06(C0RG.A0j);
                            C21y.A03(C21n.A04, (C21y) C273418w.A0D(ebOneTimeCodeRestoreViewModel.A04), true);
                            error = ViewState.Success.A00;
                            EbOneTimeCodeRestoreViewModel.A01(error, ebOneTimeCodeRestoreViewModel);
                            break;
                        case 1:
                        case 6:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_NO_SESSION");
                            num2 = C0RG.A0N;
                            error = new ViewState.Error(num2);
                            break;
                        case 2:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_INCORRECT_CODE");
                            num2 = C0RG.A00;
                            error = new ViewState.Error(num2);
                            break;
                        case 3:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_MAX_ATTEMPTS_REACHED");
                            num2 = C0RG.A01;
                            error = new ViewState.Error(num2);
                            break;
                        case 4:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_SESSION_EXPIRED");
                            num2 = C0RG.A0C;
                            error = new ViewState.Error(num2);
                            break;
                        case 7:
                            ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                            AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_API_FAILURE");
                            num2 = C0RG.A0j;
                            error = new ViewState.Error(num2);
                            break;
                    }
                } else {
                    ebOneTimeCodeRestoreViewModel = (EbOneTimeCodeRestoreViewModel) this.A01;
                    AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_API_FAILURE");
                    num2 = C0RG.A0j;
                    error = new ViewState.Error(num2);
                }
                if (!C24750yX.areEqual(error, ViewState.Success.A00)) {
                    ebOneTimeCodeRestoreViewModel.A0X = true;
                }
                C22458Aly c22458Aly = new C22458Aly(error, this.A00, null, 14);
                WeakReference weakReference = ebOneTimeCodeRestoreViewModel.A0E;
                if (weakReference == null || (lifecycleOwner = (LifecycleOwner) weakReference.get()) == null) {
                    return;
                }
                AbstractC42681u7.A02(null, null, new C22458Aly(null, c22458Aly), AbstractC22358AkJ.A11(lifecycleOwner), 3);
                return;
            case 23:
                CP8 cp810 = (CP8) obj;
                if (cp810 instanceof C23227AzL) {
                    ((C0BN) this.A00).element = true;
                    if (((C23227AzL) cp810).A00 == null) {
                        return;
                    }
                    CXh cXh = (CXh) this.A01;
                    c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                    c23j = cXh.A02;
                    obj3 = C3x.A00;
                } else {
                    CXh cXh2 = (CXh) this.A01;
                    c22gA0G = AbstractC22357AkI.A0G(cXh2.A07);
                    c23j = cXh2.A02;
                    obj3 = C40.A00;
                }
                c22gA0G.A01(c23j, obj3);
                return;
            default:
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) this.A01;
                if (C18N.A1X(C273418w.A09(encryptedBackupsSettingFragmentViewData.A09), 36320661522629272L)) {
                    ((TVh) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0A)).A09(true);
                    return;
                }
                return;
        }
    }
}

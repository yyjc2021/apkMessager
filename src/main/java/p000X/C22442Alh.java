package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackFollowUpData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackIndicatorData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;
import com.facebook.messagingprivacysettings.mca.MailboxMessagingPrivacySettingsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.simplejni.NativeHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alh */
/* loaded from: classes6.dex */
public final class C22442Alh implements MailboxCallback {

    /* renamed from: $t */
    public final int f915$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C22442Alh(int i, Object obj, Object obj2, Object obj3) {
        this.f915$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0229  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        CustomerFeedbackFollowUpData customerFeedbackFollowUpData;
        C27435Cv3 c27435Cv3;
        CQLResultSet cQLResultSet;
        int i;
        int iHashCode;
        int iA02;
        String strA0t;
        NativeHolder nativeHolder;
        int i2;
        MailboxObservableImpl mailboxObservableImpl;
        AbstractC89134Dp abstractC89134Dp;
        switch (this.f915$t) {
            case 0:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i2 = 5;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolder);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = null;
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 1:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i2 = 23;
                MailboxCommunityJNI.dispatchVOO(i2, obj, nativeHolder);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = null;
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    if (ecsA0e.mResultSet.getInteger(0, 3) != 1) {
                        if (ecsA0e.mResultSet.getInteger(0, 8) != 1) {
                            customerFeedbackFollowUpData = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String strValueOf = String.valueOf(AbstractC22353AkE.A06(ecsA0e));
                            String strA0t2 = ((HT4) ((InterfaceC22303AjQ) this.A00)).A0t(-1184643414);
                            CJK cjk = null;
                            Locale locale = Locale.ENGLISH;
                            C24750yX.A0D(locale);
                            String upperCase = "DEFAULT".toUpperCase(locale);
                            C24750yX.A0C(upperCase);
                            iHashCode = upperCase.hashCode();
                            if (iHashCode == -2032180703) {
                                if (iHashCode != -1159694117) {
                                    if (iHashCode == -591252731 && upperCase.equals("EXPIRED")) {
                                        cjk = CJK.A03;
                                    }
                                } else if (upperCase.equals("SUBMITTED")) {
                                    cjk = CJK.A04;
                                }
                            } else if (upperCase.equals("DEFAULT")) {
                                cjk = CJK.A02;
                            }
                            String string = ecsA0e.mResultSet.getString(0, 10);
                            String strA0x = AbstractC22357AkI.A0x(ecsA0e, 0);
                            String strA0w = AbstractC22357AkI.A0w(ecsA0e, 0);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            CustomerFeedbackPrivacy customerFeedbackPrivacy = new CustomerFeedbackPrivacy();
                            customerFeedbackPrivacy.A01 = string;
                            customerFeedbackPrivacy.A00 = strA0x;
                            customerFeedbackPrivacy.A02 = strA0w;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String strValueOf2 = String.valueOf(AbstractC22357AkI.A0z(ecsA0e, 0));
                            String string2 = ecsA0e.mResultSet.getString(0, 2);
                            iA02 = AbstractC22357AkI.A02(ecsA0e, 0);
                            int integer = ecsA0e.mResultSet.getInteger(0, 4);
                            String str = "unsupported";
                            switch (iA02) {
                                case 1:
                                    str = "FREE_FORM";
                                    break;
                                case 2:
                                    if (integer == 5) {
                                        str = "ONE_TO_FIVE";
                                        break;
                                    } else if (integer == 7) {
                                        str = "ONE_TO_SEVEN";
                                        break;
                                    } else if (integer == 11) {
                                        str = "ZERO_TO_TEN";
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (integer == 5) {
                                        str = "FIVE_STARS";
                                        break;
                                    }
                                    break;
                                case 4:
                                    if (integer == 5) {
                                        str = "FIVE_EMOJIS";
                                        break;
                                    }
                                    break;
                                case 5:
                                    if (integer == 2) {
                                        str = "YES_NO";
                                        break;
                                    }
                                    break;
                                case 6:
                                    if (integer == 2) {
                                        str = "TWO_THUMBS";
                                        break;
                                    }
                                    break;
                            }
                            EnumEntries enumEntries = EnumC25964CLk.A00;
                            EnumC25964CLk enumC25964CLk = null;
                            strA0t = AbstractC93754aD.A0t(str);
                            switch (strA0t.hashCode()) {
                                case -1912679753:
                                    if (strA0t.equals("FREE_FORM")) {
                                        enumC25964CLk = EnumC25964CLk.A04;
                                        break;
                                    }
                                    break;
                                case -1680683463:
                                    if (strA0t.equals("YES_NO")) {
                                        enumC25964CLk = EnumC25964CLk.A08;
                                        break;
                                    }
                                    break;
                                case -1435575550:
                                    if (strA0t.equals("ONE_TO_SEVEN")) {
                                        enumC25964CLk = EnumC25964CLk.A06;
                                        break;
                                    }
                                    break;
                                case -877976323:
                                    if (strA0t.equals("ONE_TO_FIVE")) {
                                        enumC25964CLk = EnumC25964CLk.A05;
                                        break;
                                    }
                                    break;
                                case -826463536:
                                    if (strA0t.equals("TWO_THUMBS")) {
                                        enumC25964CLk = EnumC25964CLk.A07;
                                        break;
                                    }
                                    break;
                                case -501165964:
                                    if (strA0t.equals("FIVE_STARS")) {
                                        enumC25964CLk = EnumC25964CLk.A03;
                                        break;
                                    }
                                    break;
                                case -236486224:
                                    if (strA0t.equals("ZERO_TO_TEN")) {
                                        enumC25964CLk = EnumC25964CLk.A09;
                                        break;
                                    }
                                    break;
                                case 1236860698:
                                    if (strA0t.equals("FIVE_EMOJIS")) {
                                        enumC25964CLk = EnumC25964CLk.A02;
                                        break;
                                    }
                                    break;
                            }
                            String strA0r = AbstractC22357AkI.A0r(ecsA0e, 0);
                            String strA0s = AbstractC22357AkI.A0s(ecsA0e, 0);
                            CustomerFeedbackIndicatorData customerFeedbackIndicatorData = new CustomerFeedbackIndicatorData();
                            customerFeedbackIndicatorData.A02 = "Indicator";
                            customerFeedbackIndicatorData.A00 = strA0r;
                            customerFeedbackIndicatorData.A01 = strA0s;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            CTACustomerFeedback cTACustomerFeedback = new CTACustomerFeedback(cjk, new CustomerFeedbackPageData(customerFeedbackFollowUpData, customerFeedbackIndicatorData, enumC25964CLk, strValueOf2, string2), customerFeedbackPrivacy, strValueOf, strA0t2, 0, 1);
                            Context context = ((View) this.A01).getContext();
                            Intent intentA0E = C18N.A0E(context, CustomerFeedbackActivity.class);
                            intentA0E.putExtra("arg_customer_feedback_cta_data", cTACustomerFeedback);
                            AbstractC10200Or.A09(context, intentA0E);
                            break;
                        } else {
                            c27435Cv3 = new C27435Cv3();
                            c27435Cv3.A00("free_form");
                            cQLResultSet = ecsA0e.mResultSet;
                            i = 9;
                        }
                    } else {
                        c27435Cv3 = new C27435Cv3();
                        c27435Cv3.A00("free_form");
                        cQLResultSet = ecsA0e.mResultSet;
                        i = 7;
                    }
                    String string3 = cQLResultSet.getString(0, i);
                    customerFeedbackFollowUpData = new CustomerFeedbackFollowUpData();
                    customerFeedbackFollowUpData.A00 = c27435Cv3.A00;
                    customerFeedbackFollowUpData.A01 = string3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strValueOf3 = String.valueOf(AbstractC22353AkE.A06(ecsA0e));
                    String strA0t22 = ((HT4) ((InterfaceC22303AjQ) this.A00)).A0t(-1184643414);
                    CJK cjk2 = null;
                    Locale locale2 = Locale.ENGLISH;
                    C24750yX.A0D(locale2);
                    String upperCase2 = "DEFAULT".toUpperCase(locale2);
                    C24750yX.A0C(upperCase2);
                    iHashCode = upperCase2.hashCode();
                    if (iHashCode == -2032180703) {
                    }
                    String string4 = ecsA0e.mResultSet.getString(0, 10);
                    String strA0x2 = AbstractC22357AkI.A0x(ecsA0e, 0);
                    String strA0w2 = AbstractC22357AkI.A0w(ecsA0e, 0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CustomerFeedbackPrivacy customerFeedbackPrivacy2 = new CustomerFeedbackPrivacy();
                    customerFeedbackPrivacy2.A01 = string4;
                    customerFeedbackPrivacy2.A00 = strA0x2;
                    customerFeedbackPrivacy2.A02 = strA0w2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strValueOf22 = String.valueOf(AbstractC22357AkI.A0z(ecsA0e, 0));
                    String string22 = ecsA0e.mResultSet.getString(0, 2);
                    iA02 = AbstractC22357AkI.A02(ecsA0e, 0);
                    int integer2 = ecsA0e.mResultSet.getInteger(0, 4);
                    String str2 = "unsupported";
                    switch (iA02) {
                    }
                    EnumEntries enumEntries2 = EnumC25964CLk.A00;
                    EnumC25964CLk enumC25964CLk2 = null;
                    strA0t = AbstractC93754aD.A0t(str2);
                    switch (strA0t.hashCode()) {
                        case -1912679753:
                            break;
                        case -1680683463:
                            break;
                        case -1435575550:
                            break;
                        case -877976323:
                            break;
                        case -826463536:
                            break;
                        case -501165964:
                            break;
                        case -236486224:
                            break;
                        case 1236860698:
                            break;
                    }
                    String strA0r2 = AbstractC22357AkI.A0r(ecsA0e, 0);
                    String strA0s2 = AbstractC22357AkI.A0s(ecsA0e, 0);
                    CustomerFeedbackIndicatorData customerFeedbackIndicatorData2 = new CustomerFeedbackIndicatorData();
                    customerFeedbackIndicatorData2.A02 = "Indicator";
                    customerFeedbackIndicatorData2.A00 = strA0r2;
                    customerFeedbackIndicatorData2.A01 = strA0s2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CTACustomerFeedback cTACustomerFeedback2 = new CTACustomerFeedback(cjk2, new CustomerFeedbackPageData(customerFeedbackFollowUpData, customerFeedbackIndicatorData2, enumC25964CLk2, strValueOf22, string22), customerFeedbackPrivacy2, strValueOf3, strA0t22, 0, 1);
                    Context context2 = ((View) this.A01).getContext();
                    Intent intentA0E2 = C18N.A0E(context2, CustomerFeedbackActivity.class);
                    intentA0E2.putExtra("arg_customer_feedback_cta_data", cTACustomerFeedback2);
                    AbstractC10200Or.A09(context2, intentA0E2);
                }
                break;
            case 3:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null && C18N.A04(ecsA0e2) != 0) {
                    AbstractC26323Cba.A00((Context) this.A00, (FbUserSession) this.A01, (C4LW) this.A02, AbstractC22353AkE.A06(ecsA0e2));
                    break;
                }
                break;
            case 4:
                C124645tt c124645tt = (C124645tt) obj;
                C24750yX.A0G(c124645tt, 0);
                boolean z = c124645tt.A00;
                C124325tI c124325tI = (C124325tI) this.A02;
                String str3 = ((FbUserSessionImpl) ((FbUserSession) this.A01)).A00;
                ((InterfaceC30077E7o) this.A00).D2i(z || (AbstractC10760Rg.A0Z("should_present_peer_device_change_security_alert/", str3) != null ? c124325tI.A00.getBoolean(AbstractC10760Rg.A0Z("should_present_peer_device_change_security_alert/", str3), false) : false));
                break;
            case 5:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n != null && C18N.A04(ecsA0n) != 0) {
                    C27800D4x.A00((Context) this.A00, (C27800D4x) AbstractC165617oR.A0o(this.A01), null, String.valueOf(AbstractC22353AkE.A06(ecsA0n)));
                    break;
                }
                break;
            case 6:
                NativeHolder nativeHolder2 = (NativeHolder) MailboxMessagingPrivacySettingsJNI.dispatchOOO(4, obj, new C22388Ako(this, 144));
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = (AbstractC89134Dp) this.A02;
                abstractC89134Dp.A01(nativeHolder2);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            default:
                MailboxMessagingPrivacySettingsJNI.dispatchVOO(5, obj, ((AbstractC89134Dp) this.A02).A00);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                abstractC89134Dp = null;
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
        }
    }
}

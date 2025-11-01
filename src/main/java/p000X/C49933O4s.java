package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.protocol.PreviouslyAuthenticatedNonceFacebookCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageResult;
import com.facebook.payments.paymentmethods.model.PayPalJwtToken;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4s */
/* loaded from: classes9.dex */
public final class C49933O4s implements C4LW {

    /* renamed from: $t */
    public final int f3001$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public C49933O4s(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3001$t = i;
        this.A01 = obj4;
        this.A04 = obj2;
        this.A02 = obj;
        this.A03 = obj5;
        this.A00 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C41796Jnj c41796JnjA0N;
        String message;
        ImmutableList immutableListM411of;
        switch (this.f3001$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C40754JQz c40754JQz = (C40754JQz) this.A01;
                if (c40754JQz == null || !c40754JQz.A01.get()) {
                    ((MYP) this.A00).A01(th);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(th, 0);
                if (!(th instanceof ExecutionException)) {
                    if (!(th instanceof InterruptedException)) {
                        if (!(th instanceof TimeoutException)) {
                            if (th instanceof Exception) {
                                c41796JnjA0N = AbstractC44810L6p.A0N(this.A04);
                                message = th.getMessage();
                                if (message == null) {
                                    message = "other_exception";
                                }
                            }
                            AbstractC22352AkD.A1R(this.A02);
                            ((AbstractC62992t9) this.A03).setException(th);
                            break;
                        } else {
                            C18960nH.A0S("MsgCaaAccountsHelper", th, "Timed out while fetching active IG accounts");
                            c41796JnjA0N = AbstractC44810L6p.A0N(this.A04);
                            message = "timeout";
                        }
                    } else {
                        C18960nH.A0S("MsgCaaAccountsHelper", th, "Interrupted when fetching active IG accounts");
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A04);
                        message = "interrupted";
                    }
                } else {
                    C18960nH.A0S("MsgCaaAccountsHelper", th, "Failed to fetch active IG accounts");
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A04);
                    message = "fetch_failed";
                }
                c41796JnjA0N.A06("instagram_active_session", message);
                AbstractC22352AkD.A1R(this.A02);
                ((AbstractC62992t9) this.A03).setException(th);
            case 2:
                C24750yX.A0G(th, 0);
                AbstractMap abstractMap = (AbstractMap) this.A01;
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = AbstractC22351AkC.A00(538);
                }
                abstractMap.put("error", message2);
                C41796Jnj c41796Jnj = (C41796Jnj) C273418w.A0D(((C37951kU) this.A04).A00);
                Integer num = C0RG.A0Y;
                C24750yX.A0G(num, 0);
                Integer num2 = C0RG.A00;
                C41796Jnj.A00(c41796Jnj, num, num2, num2, num2, abstractMap);
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("HorizonLinkHandlingHelper", AbstractC22351AkC.A00(309), th);
                ((Function2) this.A01).invoke(this.A04, th);
                break;
            case 4:
                NvW nvW = (NvW) this.A00;
                C6UO c6uo = (C6UO) nvW.A03.get();
                MZp mZpA00 = NEc.A00(nvW.A0A, "fail");
                mZpA00.A01(MLA.A0J);
                mZpA00.A03(((P2pPaymentData) this.A02).A04);
                SendPaymentMessageParams sendPaymentMessageParams = (SendPaymentMessageParams) this.A04;
                String str = sendPaymentMessageParams.A0H;
                if (str != null && (immutableListM411of = ImmutableList.m411of((Object) str)) != null) {
                    mZpA00.A00.A0E("target_user_ids", immutableListM411of.toString());
                }
                mZpA00.A00.A0E("credential_id", sendPaymentMessageParams.A0J);
                ML4 ml4 = sendPaymentMessageParams.A02;
                if (ml4 != null) {
                    mZpA00.A00.A0E("credential_type", ml4.mValue);
                }
                mZpA00.A00.A0G("has_rich_media", AnonymousClass001.A1S(sendPaymentMessageParams.A03));
                mZpA00.A00.A0E(TraceFieldType.ErrorCode, th.toString());
                mZpA00.A00.A0E("error_message", th.getMessage());
                c6uo.A06(mZpA00);
                break;
            default:
                C48388N2b c48388N2b = (C48388N2b) this.A00;
                c48388N2b.A03.DBI(AnonymousClass001.A0Y(c48388N2b), "Failed to fetch email and PaymentPin for the user.");
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00e5  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AbstractMap abstractMap;
        String message;
        HashMap map;
        String strA00;
        ImmutableList immutableListM411of;
        boolean z;
        boolean z2;
        switch (this.f3001$t) {
            case 0:
                JT1 jt1 = (JT1) obj;
                C24750yX.A0G(jt1, 0);
                C40754JQz c40754JQz = (C40754JQz) this.A01;
                if (c40754JQz == null || !c40754JQz.A01.get()) {
                    FbUserSession fbUserSession = (FbUserSession) this.A04;
                    Context context = (Context) this.A02;
                    AbstractC36766Hcw.A02(context, jt1, AbstractC44889LAi.A00(context, fbUserSession), C44871L9k.A01, (Map) this.A03);
                    ((MYP) this.A00).A00();
                    return;
                }
                return;
            case 1:
                List list = (List) obj;
                if (list == null || list.isEmpty()) {
                    AbstractC44810L6p.A0N(this.A04).A04("instagram_active_session");
                } else {
                    C57E c57e = ((C58F) C18N.A0p(list)).A01;
                    String str = c57e.A00;
                    if (str.length() != 0) {
                        List list2 = (List) this.A00;
                        String str2 = c57e.A01.A02;
                        C03R c03rA17 = C18N.A17("uid", str2);
                        C03R c03rA172 = C18N.A17("credential_type", "instagram_active_session");
                        C03R c03rA173 = C18N.A17("token", str);
                        NNI nni = (NNI) this.A04;
                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(nni.A05);
                        C28051Cd c28051Cd = AbstractC103834tM.A00;
                        String strBGH = fbSharedPreferencesA0B.BGH(MaN.A00(str2));
                        if (strBGH == null) {
                            strBGH = ConstantsKt.CAMERA_ID_FRONT;
                        }
                        list2.add(AbstractC165637oT.A10("metadata", C18O.A0x("last_access_time", strBGH), c03rA17, c03rA172, c03rA173));
                        NNI.A00(nni).A05("instagram_active_session");
                    }
                }
                AbstractC22352AkD.A1R(this.A02);
                ECF.A1Z(this.A03, list);
                return;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult != null) {
                    Bundle bundleA08 = operationResult.A08();
                    if (bundleA08 != null) {
                        try {
                            PreviouslyAuthenticatedNonceFacebookCredentials previouslyAuthenticatedNonceFacebookCredentials = (PreviouslyAuthenticatedNonceFacebookCredentials) bundleA08.getParcelable("result");
                            if (previouslyAuthenticatedNonceFacebookCredentials != null) {
                                String str3 = previouslyAuthenticatedNonceFacebookCredentials.mUserId;
                                String str4 = previouslyAuthenticatedNonceFacebookCredentials.mNonce;
                                if (str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0) {
                                    map = (HashMap) this.A01;
                                    strA00 = AbstractC22351AkC.A00(770);
                                } else {
                                    ((C0BN) this.A03).element = true;
                                    C37951kU c37951kU = (C37951kU) this.A04;
                                    C0M4 c0m4 = c37951kU.A00.A00;
                                    C41796Jnj c41796Jnj = (C41796Jnj) c0m4.get();
                                    Integer num = C0RG.A0N;
                                    C24750yX.A0G(num, 0);
                                    Integer num2 = C0RG.A00;
                                    C41796Jnj.A00(c41796Jnj, num, num2, num2, num2, null);
                                    FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                                    Context context2 = (Context) this.A00;
                                    C28051Cd c28051CdA0K = C18O.A0K(AbstractC37961kV.A01, str3);
                                    C48c c48cEdit = C37951kU.A00(c37951kU).edit();
                                    c48cEdit.CkF(c28051CdA0K, str4);
                                    c48cEdit.commit();
                                    String strA0j = AbstractC44810L6p.A0j((C30851Pw) C272118f.A01(114698));
                                    C28051Cd c28051CdA0K2 = C18O.A0K(AbstractC37961kV.A02, str3);
                                    C48c c48cEdit2 = C37951kU.A00(c37951kU).edit();
                                    c48cEdit2.CkF(c28051CdA0K2, strA0j);
                                    c48cEdit2.commit();
                                    ((C41796Jnj) c0m4.get()).A02(C0RG.A0u);
                                    AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C43322KdP(context2, fbUserSession2, c37951kU, str3, str4, strA0j, (InterfaceC09350Kg) null), AbstractC43031uk.A06(num2), 2);
                                }
                            } else {
                                map = (HashMap) this.A01;
                                strA00 = AbstractC22351AkC.A00(664);
                            }
                            map.put("error", strA00);
                        } catch (Exception e) {
                            abstractMap = (AbstractMap) this.A01;
                            message = e.getMessage();
                            if (message == null) {
                                message = AbstractC22351AkC.A00(8);
                            }
                        }
                    } else {
                        abstractMap = (AbstractMap) this.A01;
                        message = "null_bundle";
                    }
                    abstractMap.put("error", message);
                }
                if (((C0BN) this.A03).element) {
                    return;
                }
                C41796Jnj c41796Jnj2 = (C41796Jnj) C273418w.A0D(((C37951kU) this.A04).A00);
                Integer num3 = C0RG.A0Y;
                HashMap map2 = (HashMap) this.A01;
                C24750yX.A0I(num3, map2);
                Integer num4 = C0RG.A00;
                C41796Jnj.A00(c41796Jnj2, num3, num4, num4, num4, map2);
                return;
            case 3:
                Uri uri = (Uri) obj;
                if (uri == null || !NNA.A01(uri)) {
                    ((Function1) this.A03).invoke(this.A04);
                    return;
                } else {
                    AbstractC22352AkD.A1V(this.A02, uri);
                    return;
                }
            case 4:
                SendPaymentMessageResult sendPaymentMessageResult = (SendPaymentMessageResult) obj;
                NvW nvW = (NvW) this.A00;
                C6UO c6uo = (C6UO) nvW.A03.get();
                MZp mZpA00 = NEc.A00(nvW.A0A, "success");
                mZpA00.A01(MLA.A0J);
                SendPaymentMessageParams sendPaymentMessageParams = (SendPaymentMessageParams) this.A04;
                String str5 = sendPaymentMessageParams.A0H;
                if (str5 != null && (immutableListM411of = ImmutableList.m411of((Object) str5)) != null) {
                    mZpA00.A00.A0E("target_user_ids", immutableListM411of.toString());
                }
                mZpA00.A00.A0E("credential_id", sendPaymentMessageParams.A0J);
                ML4 ml4 = sendPaymentMessageParams.A02;
                if (ml4 != null) {
                    mZpA00.A00.A0E("credential_type", ml4.mValue);
                }
                mZpA00.A00.A0G("has_rich_media", AnonymousClass001.A1S(sendPaymentMessageParams.A03));
                mZpA00.A03(((P2pPaymentData) this.A02).A04);
                mZpA00.A08(sendPaymentMessageResult.f3803id);
                c6uo.A06(mZpA00);
                if (((P2pPaymentConfig) this.A01).A0B != null) {
                    C18N.A1I(C18P.A0V(nvW.A02), NjN.A0H, true);
                    return;
                }
                return;
            default:
                PaymentPin paymentPin = (PaymentPin) obj;
                C48388N2b c48388N2b = (C48388N2b) this.A00;
                C46974MYt c46974MYt = c48388N2b.A05;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                if (c46974MYt.A02.A00.A04(255) != 12) {
                    z = c46974MYt.A00(fbUserSession3, c46974MYt.A03) == C0RG.A0N;
                }
                if (z) {
                    z2 = c48388N2b.A06.A01(fbUserSession3) ? false : true;
                }
                boolean zA1X = AbstractC44811L6q.A1X(paymentPin);
                boolean z3 = (z2 || AbstractC44811L6q.A1X(paymentPin)) ? false : true;
                NuxFollowUpAction nuxFollowUpAction = new NuxFollowUpAction();
                if (z2 && z3) {
                    throw AnonymousClass001.A0P("showPinNux and showFingerprintNux can't both be true");
                }
                nuxFollowUpAction.A02 = z2;
                nuxFollowUpAction.A03 = z3;
                nuxFollowUpAction.A01 = false;
                nuxFollowUpAction.A00 = zA1X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                PaymentCard paymentCard = (PaymentCard) this.A02;
                if (paymentCard != null) {
                    c48388N2b.A0B.CdH(nuxFollowUpAction, paymentCard, (VerificationFollowUpAction) this.A04);
                    return;
                }
                PaymentMethod paymentMethod = (PaymentMethod) this.A03;
                if (!(paymentMethod instanceof PayPalJwtToken)) {
                    if (AbstractC85763z2.A02(c48388N2b.A0G)) {
                        c48388N2b.A0G.cancel(true);
                    }
                    C47g c47gA04 = c48388N2b.A0A.A04(fbUserSession3, paymentMethod.getId(), AbstractC44811L6q.A0k(c48388N2b.A0I));
                    c48388N2b.A0G = c47gA04;
                    C1E6.A0E(new C45219La3(fbUserSession3, c48388N2b, 3), c47gA04, c48388N2b.A0H);
                }
                c48388N2b.A0B.CJW(paymentMethod);
                return;
        }
    }
}

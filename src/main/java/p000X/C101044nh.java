package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.4nh */
/* loaded from: classes4.dex */
public final class C101044nh {
    public static final String A0B = new String(Character.toChars(128077));
    public InterfaceC76673fl A00;
    public final Context A01;
    public final C0M4 A03;
    public final InterfaceC12750aj A04;
    public final C0M4 A06;
    public final C83263ta A07;
    public final C2A7 A0A;
    public final C82883ss A09 = (C82883ss) C272118f.A01(32873);
    public final C83343tv A08 = (C83343tv) C272118f.A01(32879);
    public final C37991kY A02 = (C37991kY) AbstractC272018e.A09(null, 98420);
    public final C0M4 A05 = new C271818c(66545);

    public C101044nh(C45U c45u) {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A04 = new C187298rX(this, 25);
        this.A03 = new C271918d((InterfaceC76673fl) null, 66561);
        this.A06 = new C271918d((InterfaceC76673fl) null, 67470);
        this.A0A = (C2A7) C272118f.A01(16759);
        this.A07 = (C83263ta) AbstractC272018e.A09(null, 99882);
        this.A00 = c45u.BBz();
    }

    public static UserKey A00(C101044nh c101044nh) {
        InterfaceC76673fl interfaceC76673fl = c101044nh.A00;
        if (AbstractC272018e.A09(interfaceC76673fl, 66264) == null) {
            return null;
        }
        return new UserKey(EnumC27841Bf.FACEBOOK, ((ViewerContext) AbstractC272018e.A09(interfaceC76673fl, 66264)).mUserId);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A01(Message message, ThreadCustomization threadCustomization) {
        String strA01;
        UserKey userKey;
        UserKey userKey2;
        ParticipantInfo participantInfo = message.A0L;
        if (!((Boolean) C272118f.A01(65719)).booleanValue() || threadCustomization == null || (userKey2 = participantInfo.A0G) == null) {
            strA01 = null;
        } else {
            strA01 = threadCustomization.A00.A02(this.A02, userKey2.f3830id);
            if (AbstractC29281Ij.A0A(strA01)) {
            }
        }
        if (AbstractC29281Ij.A0A(strA01) && (userKey = participantInfo.A0G) != null) {
            strA01 = ((C2NL) C272118f.A01(16776)).A01(((C48332Ba) this.A04.get()).A00(userKey));
        }
        if (AbstractC29281Ij.A0A(strA01)) {
            strA01 = participantInfo.A0A.A00;
        }
        if (strA01 == null) {
            strA01 = participantInfo.A0A.A00;
        }
        if (AbstractC29281Ij.A0A(strA01)) {
            this.A07.A00("MessageSnippetHelper.getSenderNameForMessage", participantInfo.A0G.f3830id);
        }
        return strA01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x021e, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) == false) goto L263;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A02(Message message, ThreadCustomization threadCustomization, ThreadSummary threadSummary, C101044nh c101044nh) {
        String str;
        EnumC28011By enumC28011By;
        String str2;
        EnumC28011By enumC28011By2;
        SendPaymentMessageParams sendPaymentMessageParams;
        if (A04(message)) {
            return c101044nh.A07(message, threadCustomization);
        }
        boolean zEqual = Objects.equal(message.A0L.A0G, A00(c101044nh));
        String strA01 = !zEqual ? c101044nh.A01(message, threadCustomization) : "";
        C4DA c4daA00 = C82883ss.A00(c101044nh.A09, message);
        int i = 0;
        if (c4daA00 == C4DA.STICKER) {
            if (C5x9.A04(message.A1w)) {
                C57152hC c57152hC = InterfaceC77103i2.A00;
                return C57152hC.A00;
            }
            SecretString secretStringA0E = message.A0E();
            if (secretStringA0E != null) {
                str2 = secretStringA0E.A00;
            }
            Resources resources = c101044nh.A01.getResources();
            return zEqual ? resources.getString(2132035646) : resources.getString(2132029867, strA01);
        }
        if (c4daA00 == C4DA.AUDIO_CLIP) {
            Resources resources2 = c101044nh.A01.getResources();
            return zEqual ? resources2.getString(2132035648) : resources2.getString(2132029869, strA01);
        }
        if (c4daA00 == C4DA.VIDEO_CLIP) {
            Resources resources3 = c101044nh.A01.getResources();
            return zEqual ? resources3.getString(2132035647) : resources3.getString(2132029868, strA01);
        }
        C83343tv c83343tv = c101044nh.A08;
        if (c83343tv.A0H(message)) {
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty() || !C4IA.A01(message).isEmpty()) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    if (C82903su.A00((Attachment) it.next())) {
                        i++;
                    }
                }
                if (i <= 0) {
                    C4GG it2 = C4IA.A01(message).iterator();
                    while (it2.hasNext()) {
                        if (((MediaResource) it2.next()).A03()) {
                            i++;
                        }
                    }
                }
            }
            int iA08 = c83343tv.A08(message);
            Resources resources4 = c101044nh.A01.getResources();
            return i < iA08 ? zEqual ? resources4.getQuantityString(R.plurals._name_removed__res_0x7f120155, iA08, Integer.valueOf(iA08)) : resources4.getQuantityString(R.plurals._name_removed__res_0x7f1200db, iA08, strA01, Integer.valueOf(iA08)) : zEqual ? resources4.getQuantityString(R.plurals._name_removed__res_0x7f120154, i, Integer.valueOf(i)) : resources4.getQuantityString(R.plurals._name_removed__res_0x7f1200da, i, strA01, Integer.valueOf(i));
        }
        if (c4daA00 == C4DA.PAYMENT && !c101044nh.A0A.A13(message)) {
            boolean zA1L = message.A0V.A1L();
            PaymentTransactionData paymentTransactionData = message.A0P;
            if (paymentTransactionData != null) {
                return c101044nh.A03(((C183928l4) c101044nh.A05.get()).A01(new CurrencyAmount(paymentTransactionData.A03, paymentTransactionData.A00), C0RG.A0C), strA01, Long.toString(paymentTransactionData.A01), true, zEqual, zA1L);
            }
            PaymentRequestData paymentRequestData = message.A0O;
            if (paymentRequestData != null) {
                return c101044nh.A03(((C183928l4) c101044nh.A05.get()).A01(new CurrencyAmount(paymentRequestData.A03, paymentRequestData.A00), C0RG.A0C), strA01, Long.toString(paymentRequestData.A01), false, zEqual, zA1L);
            }
            SentShareAttachment sentShareAttachment = message.A0S;
            if (sentShareAttachment == null || (sendPaymentMessageParams = sentShareAttachment.A03) == null) {
                return "";
            }
            return c101044nh.A03(((C183928l4) c101044nh.A05.get()).A01(new CurrencyAmount(sendPaymentMessageParams.A00.A00, CurrencyAmount.A02.multiply(r0.A01).intValue()), C0RG.A0C), strA01, sendPaymentMessageParams.A0H, true, zEqual, zA1L);
        }
        C4DA c4da = C4DA.CALL_LOG;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (c4daA00 == c4da) {
            long j = message.A06;
            C24750yX.A0G(interfaceC22304AjR, 0);
            return ((C184388lq) c101044nh.A06.get()).ALs(new C184128lO(interfaceC22304AjR, null, null, j));
        }
        if (interfaceC22304AjR == null) {
            if ("sms".equals(message.A1v)) {
                MmsData mmsDataA07 = message.A07();
                if ((mmsDataA07.A00 != -1 || mmsDataA07.A01 != -1 || !mmsDataA07.A02.isEmpty()) && mmsDataA07.A02.isEmpty()) {
                    return c101044nh.A01.getResources().getString(2132026911);
                }
            }
            if (ThreadKey.A0k(message.A0V) && !zEqual) {
                return c101044nh.A01.getResources().getString(2132032895);
            }
            if (threadSummary != null && (str = threadSummary.A1i) != null && (enumC28011By = threadSummary.A0c) != null && enumC28011By == EnumC28011By.A0E) {
                return str;
            }
            if (zEqual) {
                return c101044nh.A01.getResources().getString(2132035641);
            }
            boolean zA0A = AbstractC29281Ij.A0A(strA01);
            Resources resources5 = c101044nh.A01.getResources();
            return !zA0A ? resources5.getString(2132029866, strA01) : resources5.getString(2132029865);
        }
        str2 = message.A0E().A00;
        if (AbstractC29281Ij.A0A(str2)) {
            String str3 = null;
            if (threadSummary != null && (enumC28011By2 = threadSummary.A0c) != null && enumC28011By2 == EnumC28011By.A0E) {
                str3 = str2;
            }
            long j2 = message.A06;
            return ((C184138lP) c101044nh.A03.get()).A01(zEqual ? new C184128lO(interfaceC22304AjR, null, str3, j2) : new C184128lO(interfaceC22304AjR, strA01, str3, j2));
        }
        return str2;
    }

    private String A03(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        Resources resources;
        int i;
        Object[] objArr;
        User userA00 = ((C48332Ba) this.A04.get()).A00(C18N.A0a(str3));
        String str4 = userA00 != null ? userA00.A0a.firstName : "";
        if (z2) {
            resources = this.A01.getResources();
            if (z3) {
                i = z ? 2132035643 : 2132035645;
                objArr = new Object[2];
                objArr[0] = str4;
                objArr[1] = str;
            } else {
                i = z ? 2132035642 : 2132035644;
                objArr = new Object[]{str};
            }
        } else {
            boolean zEquals = ((User) AbstractC272018e.A09(this.A00, 69404)).A17.equals(str3);
            resources = this.A01.getResources();
            if (zEquals) {
                if (z) {
                    i = 2132029886;
                } else {
                    i = 2132029887;
                    if (z3) {
                        i = 2132029888;
                    }
                }
                objArr = new Object[2];
                objArr[0] = str2;
                objArr[1] = str;
            } else {
                i = z ? 2132034079 : 2132034080;
                objArr = new Object[]{str2, str4, str};
            }
        }
        return resources.getString(i, objArr);
    }

    public static boolean A04(Message message) {
        ImmutableSet immutableSet = C2A7.A07;
        ImmutableMap immutableMap = message.A1B;
        return (immutableMap == null || immutableMap.isEmpty() || !"drawing".equals(immutableMap.get("photo_type"))) ? false : true;
    }

    public String A05(Message message, ThreadCustomization threadCustomization) {
        InterfaceC22304AjR interfaceC22304AjR;
        Integer num;
        Integer num2;
        ContentAppAttribution contentAppAttribution;
        if (A04(message)) {
            return A07(message, threadCustomization);
        }
        if (((Boolean) AbstractC272018e.A09(this.A00, 98455)).booleanValue() && (contentAppAttribution = message.A0A) != null && !AbstractC29281Ij.A0A(contentAppAttribution.A06)) {
            return A08(message, threadCustomization);
        }
        String str = message.A0F().A00;
        if (TextUtils.isEmpty(str) || ((interfaceC22304AjR = message.A09) != null && ((C184138lP) this.A03.get()).A00(interfaceC22304AjR, AnonymousClass001.A1N((message.A06 > 0L ? 1 : (message.A06 == 0L ? 0 : -1)))).D7L())) {
            return A02(message, threadCustomization, null, this);
        }
        if (C82883ss.A00(this.A09, message) == C4DA.STICKER) {
            return str;
        }
        if (!TextUtils.isEmpty(str) && ThreadKey.A0k(message.A0V)) {
            return this.A01.getResources().getString(Objects.equal(message.A0L.A0G, A00(this)) ? 2132035640 : 2132029864);
        }
        if (!ThreadKey.A0Y(message.A0V) || (num = message.A1K) == null || num.intValue() <= 1 || (num2 = message.A1L) == null || num2.intValue() != 0) {
            return str;
        }
        C272118f.A01(68761);
        return C18N.A1X(C1CO.A03(), 72342449154171686L) ? AbstractC93744aC.A0l(this.A01.getResources(), num, 2132029876) : str;
    }

    public String A06(Message message, ThreadCustomization threadCustomization) {
        String strA13 = AbstractC93734aB.A13(message);
        if (TextUtils.isEmpty(strA13)) {
            strA13 = A02(message, threadCustomization, null, this);
        }
        C57152hC c57152hC = InterfaceC77103i2.A00;
        if (C57152hC.A00.equals(strA13)) {
            strA13 = A0B;
        }
        return new C54212bL(this.A01, null, null, -1, -1, -1, -1, 1, -1, true, false, false, true, false, false, true).A01(strA13).toString();
    }

    public String A07(Message message, ThreadCustomization threadCustomization) {
        if (Objects.equal(message.A0L.A0G, A00(this))) {
            return this.A01.getResources().getString(2132027639);
        }
        C1BN.A0G(AbstractC272018e.A09(this.A00, 65552));
        return AbstractC93744aC.A0l(this.A01.getResources(), A01(message, threadCustomization), 2132027442);
    }

    public String A08(Message message, ThreadCustomization threadCustomization) {
        Resources resources;
        int i;
        Object[] objArr;
        ContentAppAttribution contentAppAttribution = message.A0A;
        Preconditions.checkNotNull(contentAppAttribution);
        String str = contentAppAttribution.A06;
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str));
        boolean zEqual = Objects.equal(message.A0L.A0G, A00(this));
        C4DA c4daA00 = C82883ss.A00(this.A09, message);
        String strA01 = A01(message, threadCustomization);
        if (c4daA00 == C4DA.AUDIO_CLIP) {
            resources = this.A01.getResources();
            i = 2132029884;
            if (zEqual) {
                i = 2132035661;
                objArr = new Object[]{str};
            }
            objArr = new Object[]{strA01, str};
        } else if (c4daA00 == C4DA.VIDEO_CLIP) {
            resources = this.A01.getResources();
            i = 2132029885;
            if (zEqual) {
                i = 2132035662;
                objArr = new Object[]{str};
            }
            objArr = new Object[]{strA01, str};
        } else {
            C83343tv c83343tv = this.A08;
            if (c83343tv.A0G(message)) {
                resources = this.A01.getResources();
                i = 2132029882;
                if (zEqual) {
                    i = 2132035659;
                    objArr = new Object[]{str};
                }
                objArr = new Object[]{strA01, str};
            } else {
                if (!c83343tv.A0H(message)) {
                    return A02(message, ThreadCustomization.A03, null, this);
                }
                resources = this.A01.getResources();
                i = 2132029883;
                if (zEqual) {
                    i = 2132035660;
                    objArr = new Object[]{str};
                }
                objArr = new Object[]{strA01, str};
            }
        }
        return resources.getString(i, objArr);
    }
}

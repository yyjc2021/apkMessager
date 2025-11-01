package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.8Z1 */
/* loaded from: classes5.dex */
public final class C8Z1 {
    public static final Pattern A0A;
    public static final Pattern A0B;
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C135916Yw A06;
    public final Context A07;
    public final C0M4 A08;
    public final C8Z2 A09;

    static {
        Pattern patternCompile = Pattern.compile("\u1f3b5 (.*)\\n(.*)");
        C24750yX.A0C(patternCompile);
        A0B = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\u1f3b5 (.*)\\n(.*)\\n(.*)");
        C24750yX.A0C(patternCompile2);
        A0A = patternCompile2;
    }

    public C8Z1(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(32879);
        this.A06 = (C135916Yw) AbstractC272018e.A05(68160);
        this.A09 = (C8Z2) AbstractC272018e.A05(68164);
        this.A02 = C273518x.A00(67605);
        this.A04 = C273318u.A00(68088);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A07 = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 68368);
        this.A05 = C27791Ba.A00(contextA00, 68363);
        this.A00 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 16671);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList A00(MessageRepliedTo messageRepliedTo) {
        C83343tv c83343tv = (C83343tv) this.A01.A00.get();
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = messageRepliedTo.A07;
        if (!C0DB.A01(immutableList)) {
            for (int i = 0; i < immutableList.size(); i++) {
                Attachment attachment = (Attachment) immutableList.get(i);
                if (C82903su.A01(attachment)) {
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession = C19p.A07;
                    builder.add((Object) c83343tv.A0B(C1BN.A06(interfaceC90234Iy), attachment, null, messageRepliedTo.A09));
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x00cb, code lost:
    
        if (p000X.C18N.A1X(p000X.C273418w.A09(r7.A00), 36322443933010819L) == false) goto L181;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A01(Message message, C8YU c8yu, Integer num) {
        MessageRepliedTo messageRepliedTo;
        boolean z;
        String str;
        String str2;
        Share share;
        ImmutableList immutableList;
        ShareMedia shareMedia;
        UserKey userKey;
        String str3;
        Attachment attachment;
        Attachment attachment2;
        EphemeralMediaData ephemeralMediaData;
        ShareMedia.Type type = null;
        if (message != null && (messageRepliedTo = message.A0G) != null && this.A06.A00()) {
            ImmutableList immutableList2 = messageRepliedTo.A07;
            if (immutableList2 == null || !(!immutableList2.isEmpty()) || (attachment2 = (Attachment) immutableList2.get(0)) == null || (ephemeralMediaData = attachment2.A06) == null || EphemeralMediaState.PERMANENT.equals(ephemeralMediaData.A01)) {
                if (C0DB.A00(immutableList2)) {
                    if (((immutableList2 == null || (attachment = (Attachment) immutableList2.get(0)) == null) ? null : attachment.A04) == EnumC55002cn.BROADCAST_CHANNEL_PROMPT_SUBMISSION) {
                        return C0RG.A05;
                    }
                }
                if (c8yu != null) {
                    C183788kq c183788kq = (C183788kq) c8yu.A00(C183788kq.class);
                    this.A03.A00.get();
                    FbUserSession fbUserSession = this.A00;
                    if ((c183788kq != null && c183788kq.A01) || messageRepliedTo.A01() || (((userKey = ((C181278g2) C1C7.A02(null, fbUserSession, 66539)).A00) != null && (str3 = messageRepliedTo.A0B) != null && str3.equals(userKey.f3830id)) || !messageRepliedTo.A0F)) {
                        C183808ks c183808ks = (C183808ks) this.A05.A00.get();
                        C183818kt c183818kt = (C183818kt) c8yu.A00(C183818kt.class);
                        if (c183818kt == null) {
                            if (!messageRepliedTo.A01()) {
                                if (messageRepliedTo.A06 == EnumC113175So.A04) {
                                }
                            }
                        } else if (!c183818kt.A01) {
                        }
                    }
                    return C0RG.A03;
                }
                if (messageRepliedTo.A01()) {
                    return C0RG.A0u;
                }
                ImmutableList immutableList3 = messageRepliedTo.A08;
                if (immutableList3 != null && (share = (Share) AbstractC12100Xa.A0a(immutableList3, 0)) != null && (immutableList = share.A04) != null && (shareMedia = (ShareMedia) AbstractC12100Xa.A0a(immutableList, 0)) != null) {
                    type = shareMedia.A00;
                }
                if (type == ShareMedia.Type.A02 && (str2 = messageRepliedTo.A0E) != null && str2.length() != 0) {
                    return C0RG.A1O;
                }
                if (messageRepliedTo.A0A != null) {
                    return C0RG.A02;
                }
                if (num != null && num.intValue() == 7 && (str = messageRepliedTo.A0E) != null && str.length() != 0) {
                    Matcher matcher = A0B.matcher(str);
                    Matcher matcher2 = A0A.matcher(str);
                    if (matcher.matches() || matcher2.matches()) {
                        return C0RG.A04;
                    }
                }
                String str4 = messageRepliedTo.A0E;
                if (str4 != null && str4.length() != 0) {
                    return C0RG.A00;
                }
                if (messageRepliedTo.A0D != null) {
                    return C0RG.A01;
                }
                if (num != null && num.intValue() == 28 && str4 != null && str4.length() != 0) {
                    return C0RG.A06;
                }
                if (immutableList2 == null || !(!immutableList2.isEmpty())) {
                    z = false;
                } else {
                    z = true;
                    C0M4 c0m4 = this.A01.A00;
                    if (((C83343tv) c0m4.get()).A09(messageRepliedTo) > 1) {
                        return C0RG.A0N;
                    }
                    Attachment attachment3 = (Attachment) immutableList2.get(0);
                    if (attachment3 != null && attachment3.A08 != null) {
                        return C0RG.A0j;
                    }
                    if (((C83343tv) c0m4.get()).A09(messageRepliedTo) == 1) {
                        return C0RG.A0C;
                    }
                }
                boolean z2 = messageRepliedTo.A02 != null;
                if (z || z2) {
                    return C0RG.A0Y;
                }
            }
        }
        return C0RG.A15;
    }

    public final boolean A02(Message message) {
        return (message == null || C4IA.A03(message) || A01(message, null, null) == C0RG.A15) ? false : true;
    }

    public final boolean A03(Message message) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA11;
        String strA16;
        if (!C2A7.A0D(message) && message.A09 == null) {
            return false;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (c118285hPA11 = c118275hOA0y.A11()) == null || (strA16 = AbstractC165607oQ.A16(c118285hPA11)) == null || !AbstractC18130li.A0V(strA16, AbstractC93724aA.A00(1587), false)) && this.A06.A00();
    }

    public final boolean A04(Message message) {
        String str;
        ParticipantInfo participantInfo;
        String str2;
        ThreadSummary threadSummaryA05;
        GenericAdminMessageInfo genericAdminMessageInfo;
        String str3 = ((FbUserSessionImpl) this.A00).A00;
        boolean zA0V = C2A7.A0V(message);
        if ((zA0V || message.A04() == C2A9.A0N) && !C4IA.A03(message) && !C2A7.A0l(message) && !C2A7.A0Q(message) && !C2A7.A0u(message) && (str = message.A1f) != null && str.length() != 0 && (participantInfo = message.A0L) != null && (str2 = participantInfo.A0G.f3830id) != null && str2.length() != 0) {
            C135916Yw c135916Yw = this.A06;
            if (c135916Yw.A00()) {
                C4IH c4ih = (C4IH) C273418w.A0D(this.A02);
                C0M4 c0m4 = this.A08;
                C36611i3 c36611i3 = (C36611i3) c0m4.get();
                ThreadKey threadKey = message.A0V;
                if (!c4ih.A03(C5T5.A02(c36611i3.A05(threadKey))) && ((!ThreadKey.A0m(threadKey) && !ThreadKey.A0o(threadKey) && !ThreadKey.A0b(threadKey)) || ((threadSummaryA05 = ((C36611i3) c0m4.get()).A05(threadKey)) != null && C5T5.A04(threadSummaryA05, str3)))) {
                    if (zA0V) {
                        if (C18N.A1X(AbstractC93744aC.A0L(((C8Ya) C273418w.A0D(this.A04)).A00), 36311079451167401L) && (genericAdminMessageInfo = message.A0D) != null && genericAdminMessageInfo.A03 != null && c135916Yw.A00()) {
                            return true;
                        }
                    } else {
                        if (C2A7.A0H(message)) {
                            return true;
                        }
                        if (C2A7.A0c(message) && c135916Yw.A00()) {
                            return true;
                        }
                        C0M4 c0m42 = this.A01.A00;
                        if (((C83343tv) c0m42.get()).A08(message) >= 1 && c135916Yw.A00()) {
                            return true;
                        }
                        if ((((C83343tv) c0m42.get()).A0C(message) != null && c135916Yw.A00()) || A03(message)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean A05(Message message) {
        String str;
        if (message == null || C4IA.A03(message)) {
            return false;
        }
        return (A01(message, null, null) == C0RG.A15 || (str = message.A0F().A00) == null || str.length() == 0 || ((C183868ky) AbstractC29061Hl.A02(this.A00, 115408).A00.get()).A07(message) || !this.A06.A00()) ? false : true;
    }

    public final boolean A06(EnumC182458iJ enumC182458iJ) {
        if (enumC182458iJ != null) {
            switch (enumC182458iJ.ordinal()) {
                case 14:
                case 16:
                case 17:
                case 18:
                case 19:
                case 21:
                case 22:
                case 23:
                case 24:
                case 27:
                    return this.A06.A00();
            }
        }
        return false;
    }
}

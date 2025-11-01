package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.communitymessaging.pages.noparticipation.bottomsheet.dialog.PagesCommunityMessagingNoParticipationBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.pages.hintcard.PagesAPPlusHintCardPluginImplementation;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.messageaspage.components.JoinAsPageDisclaimerBottomsheet;
import com.facebook.messaging.publicchats.plugins.threadview.joinaspagehintcard.JoinAsPageForJoinedChannelHintCardImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.scams.marketplace.plugins.hintcard.ScamMarketplaceHintCardImplementation;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.99f */
/* loaded from: classes5.dex */
public final class C1931299f extends ClickableSpan {

    /* renamed from: $t */
    public final int f655$t;
    public final Object A00;

    public C1931299f(Object obj, int i) {
        this.f655$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        String str;
        ParticipantInfo participantInfoA00;
        SecretString secretString;
        String str2;
        SecretString secretString2;
        ThreadKey threadKey;
        String strA0g;
        Object next;
        UserKey userKey;
        String str3;
        switch (this.f655$t) {
            case 0:
                new PagesCommunityMessagingNoParticipationBottomSheetDialogFragment().A0x(((PagesAPPlusHintCardPluginImplementation) this.A00).A01, "PagesCommunityMessagingNoParticipationBottomSheetDialogFragment");
                break;
            case 1:
                JoinAsPageForJoinedChannelHintCardImplementation joinAsPageForJoinedChannelHintCardImplementation = (JoinAsPageForJoinedChannelHintCardImplementation) this.A00;
                ThreadSummary threadSummary = joinAsPageForJoinedChannelHintCardImplementation.A06;
                if (threadSummary != null && (str = threadSummary.A1s) != null && (participantInfoA00 = AbstractC202889jq.A00(threadSummary)) != null && (secretString = participantInfoA00.A0A) != null && (str2 = secretString.A00) != null) {
                    ParticipantInfo participantInfoA002 = AbstractC202889jq.A00(threadSummary);
                    String str4 = (participantInfoA002 == null || (secretString2 = participantInfoA002.A0C) == null) ? null : secretString2.A00;
                    C202869jo c202869jo = JoinAsPageDisclaimerBottomsheet.A03;
                    C0X0 c0x0 = joinAsPageForJoinedChannelHintCardImplementation.A01;
                    C24750yX.A0G(c0x0, 3);
                    JoinAsPageDisclaimerBottomsheet joinAsPageDisclaimerBottomsheet = new JoinAsPageDisclaimerBottomsheet();
                    AbstractC165637oT.A13(C18N.A0G(), joinAsPageDisclaimerBottomsheet, str2, str, str4);
                    joinAsPageDisclaimerBottomsheet.A0x(c0x0, "JoinAsPageDisclaimerBottomsheet");
                    break;
                }
                break;
            default:
                ScamMarketplaceHintCardImplementation scamMarketplaceHintCardImplementation = (ScamMarketplaceHintCardImplementation) this.A00;
                ThreadSummary threadSummary2 = scamMarketplaceHintCardImplementation.A04;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null && (strA0g = C18O.A0g(threadKey)) != null) {
                    Object objA05 = AbstractC272018e.A05(66272);
                    ImmutableList immutableList = threadSummary2.A1B;
                    C24750yX.A0C(immutableList);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((ThreadParticipant) it.next()).A05.A0G);
                    }
                    Iterator it2 = arrayListA1R.iterator();
                    do {
                        next = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                        }
                        userKey = (UserKey) next;
                        if (userKey == null && (str3 = userKey.f3830id) != null) {
                            FbUserSession fbUserSession = scamMarketplaceHintCardImplementation.A02;
                            C50962Nh c50962Nh = (C50962Nh) AbstractC29061Hl.A06(fbUserSession, 68548);
                            Long lA12 = AbstractC165607oQ.A12(threadKey);
                            C51012Nm c51012NmA00 = AbstractC182758it.A00(fbUserSession, c50962Nh, lA12);
                            if (c51012NmA00 != null) {
                                C135256Vv c135256Vv = (C135256Vv) C273418w.A0D(scamMarketplaceHintCardImplementation.A03);
                                C21j c21j = c51012NmA00.A04;
                                c135256Vv.A01(c21j, lA12);
                                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                N3I n3iA0D = AbstractC165607oQ.A0D(ECE.A00(141));
                                n3iA0D.A02("other_user_id", str3);
                                n3iA0D.A02("thread_id", strA0g);
                                n3iA0D.A02(ECE.A00(171), C24750yX.A04(String.valueOf(c21j)));
                                c44827L7jA06.A0A(scamMarketplaceHintCardImplementation.A00, scamMarketplaceHintCardImplementation.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 75, 75);
                                break;
                            }
                        }
                    } while (next.equals(objA05));
                    userKey = (UserKey) next;
                    if (userKey == null) {
                    }
                }
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.f655$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 1:
            default:
                super.updateDrawState(textPaint);
                break;
            case 2:
                C24750yX.A0G(textPaint, 0);
                ScamMarketplaceHintCardImplementation scamMarketplaceHintCardImplementation = (ScamMarketplaceHintCardImplementation) this.A00;
                textPaint.linkColor = scamMarketplaceHintCardImplementation.A06.AwF();
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(AbstractC49822Hj.A04(C29T.A04).A00(scamMarketplaceHintCardImplementation.A00));
                break;
        }
    }
}

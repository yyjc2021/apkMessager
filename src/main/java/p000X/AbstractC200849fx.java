package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.missedaudio.MissedAudioRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.missedvideo.MissedVideoRtcCtaHandler;
import com.facebook.messaging.xma.template.plugins.core.cta.rtc.rtccallhours.RtcCallHoursCtaHandler;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.UserKey;

/* renamed from: X.9fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC200849fx {
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(View view, InterfaceC22303AjQ interfaceC22303AjQ, Message message, String str) {
        Context context;
        FragmentActivity fragmentActivityA0K;
        String str2;
        UserKey userKey;
        C201419hA c201419hAA00;
        String str3 = null;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            c201419hAA00 = C186968qu.A00();
            c201419hAA00.A01("location", "AbstractRtcCtaHandler");
            c201419hAA00.A01("thread_key_invalid", StrictModeDI.empty);
        } else {
            long j = threadKey.A02;
            if (j > 0) {
                FbUserSession fbUserSessionA02 = C1BN.A02();
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA02, 66124);
                C273418w c273418wA0W = AbstractC93734aB.A0W();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C125315v5 c125315v5 = (C125315v5) AbstractC272018e.A05(67836);
                if (c125315v5.A02(fbUserSessionA02, threadKey)) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if (mobileConfigUnsafeContext.Ac4(36313570534956415L)) {
                        AbstractC272018e.A05(82849);
                        ParticipantInfo participantInfo = message.A0L;
                        if (participantInfo != null && (userKey = participantInfo.A0G) != null) {
                            str3 = userKey.f3830id;
                        }
                        boolean zAreEqual = C24750yX.areEqual(str3, String.valueOf(j));
                        if (this instanceof MissedVideoRtcCtaHandler) {
                            str2 = !zAreEqual ? "outgoing_missed_admin_message" : "incoming_missed_admin_message";
                            if (C21082A5y.A03(fbUserSessionA02, message, null, str2)) {
                                C21082A5y.A02(AbstractC93734aB.A0B(view), threadKey);
                                return;
                            }
                        } else {
                            if (!(this instanceof RtcCallHoursCtaHandler)) {
                                if (!(this instanceof MissedAudioRtcCtaHandler)) {
                                    str2 = "admin_message";
                                }
                            }
                            if (C21082A5y.A03(fbUserSessionA02, message, null, str2)) {
                            }
                        }
                    }
                    if (mobileConfigUnsafeContext.Ac4(36313570534694268L) && mobileConfigUnsafeContext.Ac4(36313570534432123L) && (fragmentActivityA0K = AbstractC165627oS.A0K((context = view.getContext()))) != null) {
                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                        String strA0q = AbstractC165617oR.A0q(threadKey.A05);
                        if (strA0q == null) {
                            throw AnonymousClass001.A0P("viewerUserId should not be null");
                        }
                        String strA0q2 = AbstractC165617oR.A0q(j);
                        if (strA0q2 == null) {
                            throw AnonymousClass001.A0P("otherUserId should not be null");
                        }
                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.confirm_calling");
                        n3iA0D.A02("page_id", strA0q2);
                        n3iA0D.A02("user_id", strA0q);
                        n3iA0D.A01(new C36871Heg(new OPD(c125315v5, message, this, c273418wA0W, view, c273418wA02, fbUserSessionA02, threadKey, strA0q2, strA0q, 1, j)), "on_confirm_callback");
                        C46106LqV c46106LqVA00 = n3iA0D.A00();
                        C24750yX.A0C(context);
                        C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                        C24750yX.A0C(c0x0BH4);
                        c44827L7jA06.A0A(context, c0x0BH4, new MSGBloksBottomSheetBehavior(true, true, true), null, c46106LqVA00, 30, 30);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_record_impression");
                        if (c62112rgA0A.isSampled()) {
                            try {
                                AbstractC76803hP.A0T(c62112rgA0A, strA0q2, "page_id");
                                AbstractC76803hP.A0T(c62112rgA0A, strA0q, "user_id");
                                c62112rgA0A.Beo();
                                return;
                            } catch (NumberFormatException e) {
                                C18960nH.A0N("AbstractRtcCtaHandler", "logCallConfirmImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q2, strA0q, e.getMessage());
                                return;
                            }
                        }
                        return;
                    }
                }
                C273418w.A07(c273418wA0W).A06(new RunnableC21655AVb(view, fbUserSessionA02, c125315v5, message, threadKey, this, (AnonymousClass463) C273418w.A0D(c273418wA02), j));
                return;
            }
            c201419hAA00 = C186968qu.A00();
            c201419hAA00.A01("location", "AbstractRtcCtaHandler");
            c201419hAA00.A01("user_id_invalid", AbstractC10760Rg.A0W("value: ", j));
        }
        c201419hAA00.A00();
    }
}

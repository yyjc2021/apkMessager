package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messenger.notification.engine.MSGOpenPathRenderedNotification;
import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.UserKey;

/* renamed from: X.4bK */
/* loaded from: classes4.dex */
public final class C94384bK {
    public final C273418w A00 = C273518x.A00(66011);
    public final C273418w A01;
    public final C1Ae A02;

    public C94384bK(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00.A00, 82156);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NewMessageNotification A00(MSGOpenPathRenderedNotification mSGOpenPathRenderedNotification) {
        C5Yc c5Yc;
        C0M4 c0m4 = this.A00.A00;
        FbUserSession fbUserSessionA02 = ((C19p) c0m4.get()).A02();
        InterfaceC76673fl interfaceC76673fl = this.A02.A00.A00;
        C24750yX.A0G(fbUserSessionA02, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSessionA02, 98374);
        C0M4 c0m42 = this.A01.A00;
        c0m42.get();
        FbUserSession fbUserSessionA022 = ((C19p) c0m4.get()).A02();
        C24750yX.A0G(fbUserSessionA022, 1);
        ThreadKey threadKeyA00 = C94574bg.A00(fbUserSessionA022, mSGOpenPathRenderedNotification.getThreadKey(), 0L, mSGOpenPathRenderedNotification.getIsGroupThread(), mSGOpenPathRenderedNotification.getIsSecureMessage());
        C5QF c5qf = new C5QF();
        C5QF.A00(c5qf, mSGOpenPathRenderedNotification.getRenderedEngineMessage());
        c5qf.A0V = threadKeyA00;
        c5qf.A1w = AbstractC93754aD.A0s(mSGOpenPathRenderedNotification.getStickerId());
        c5qf.A05 = mSGOpenPathRenderedNotification.getTimestampMs();
        c5qf.A0D(mSGOpenPathRenderedNotification.getMessageId());
        Integer attachmentType = mSGOpenPathRenderedNotification.getAttachmentType();
        if (attachmentType == null) {
            c5Yc = C5Yc.NONE;
        } else {
            int iIntValue = attachmentType.intValue();
            if (iIntValue == 2) {
                c5Yc = C5Yc.PHOTO;
            } else if (iIntValue == 3) {
                c5Yc = C5Yc.ANIMATED_IMAGE;
            } else if (iIntValue == 5) {
                c5Yc = C5Yc.AUDIO;
            } else if (iIntValue == 1) {
                c5Yc = C5Yc.STICKER;
            } else if (iIntValue == 4) {
                c5Yc = C5Yc.VIDEO;
            }
        }
        c5qf.A0C = c5Yc;
        Long unsentTimestampMs = mSGOpenPathRenderedNotification.getUnsentTimestampMs();
        if (mSGOpenPathRenderedNotification.getIsUnsent() && unsentTimestampMs != null) {
            c5qf.A06 = unsentTimestampMs.longValue();
        }
        if (mSGOpenPathRenderedNotification.getSenderId() != null) {
            C79113lz c79113lz = new C79113lz();
            Long senderId = mSGOpenPathRenderedNotification.getSenderId();
            c79113lz.A0A = senderId != null ? new UserKey(EnumC27841Bf.FACEBOOK, senderId.toString()) : null;
            c79113lz.A0G = mSGOpenPathRenderedNotification.getThreadPictureUrl();
            c5qf.A0L = c79113lz.A00();
        }
        Message messageA0g = AbstractC93734aB.A0g(c5qf);
        if (mSGOpenPathRenderedNotification.getIsUnsent()) {
            C90254Jb c90254Jb = (C90254Jb) c29931Lm.get();
            mSGOpenPathRenderedNotification.getNotifType();
            return c90254Jb.A01(messageA0g);
        }
        c0m42.get();
        String mtrId = mSGOpenPathRenderedNotification.getMtrId();
        Long notifType = mSGOpenPathRenderedNotification.getNotifType();
        EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0M;
        String str = messageA0g.A1f;
        ParticipantInfo participantInfo = messageA0g.A0L;
        PushProperty pushProperty = new PushProperty(enumC110885Ia, null, null, null, str, str, null, participantInfo != null ? participantInfo.A0G.f3830id : null, null, null, null, mtrId, notifType != null ? notifType.toString() : null, null, null, messageA0g.hashCode(), 0L, 0L, 0L, false);
        ServerMessageAlertFlags serverMessageAlertFlags = mSGOpenPathRenderedNotification.getIsSilentPush() ? ServerMessageAlertFlags.A05 : ServerMessageAlertFlags.A04;
        C90254Jb c90254Jb2 = (C90254Jb) c29931Lm.get();
        ThreadCustomization threadCustomization = ThreadCustomization.A03;
        Long notifType2 = mSGOpenPathRenderedNotification.getNotifType();
        C24750yX.A0G(serverMessageAlertFlags, 3);
        return c90254Jb2.A03(messageA0g, threadCustomization, serverMessageAlertFlags, pushProperty, notifType2, null, false);
    }
}

package com.facebook.messaging.deletemessage.p040ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.reliability.CancelReason;
import java.util.Map;
import p000X.AbstractC08260Ek;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26305CbE;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C143016mQ;
import p000X.C181048fV;
import p000X.C181058fW;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C22395Akv;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C30392ELa;
import p000X.C34570Gbh;
import p000X.C34820Gfu;
import p000X.ECF;
import p000X.ECG;
import p000X.FKF;
import p000X.G5D;
import p000X.Pj8;

/* loaded from: classes7.dex */
public final class UnsendMessageDialogFragment extends ConfirmActionDialogFragment {
    public FbUserSession A00;
    public Community A01;
    public C181058fW A02;
    public Message A03;
    public ThreadSummary A04;
    public boolean A05;
    public long A06;

    public static final void A06(UnsendMessageDialogFragment unsendMessageDialogFragment, boolean z) {
        Map mapA00;
        Context context = unsendMessageDialogFragment.getContext();
        Community community = unsendMessageDialogFragment.A01;
        Message message = unsendMessageDialogFragment.A03;
        if (community == null || message == null || !ThreadKey.A0a(message.A0V) || context == null) {
            return;
        }
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        ThreadSummary threadSummary = unsendMessageDialogFragment.A04;
        if (threadSummary != null) {
            FbUserSession fbUserSession = unsendMessageDialogFragment.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            mapA00 = AbstractC26305CbE.A00(context, fbUserSession, threadSummary);
        } else {
            mapA00 = null;
        }
        String strValueOf = String.valueOf(unsendMessageDialogFragment.A06);
        String str = community.A0T;
        String str2 = community.A0U;
        ParticipantInfo participantInfo = message.A0L;
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, message.A2F ? Pj8.A01 : null, strValueOf, str, str2, participantInfo != null ? participantInfo.A0G.f3830id : null, null, null, z ? "unsend_message_cancelled" : "unsend_message_confirmed", "thread_view", message.A1f, mapA00));
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        C181058fW c181058fW = this.A02;
        if (c181058fW != null) {
            C181048fV c181048fV = c181058fW.A00;
            AbstractC93744aC.A0O(c181048fV.A0D).flowEndCancel(c181048fV.A01, CancelReason.USER_CANCELLED);
        }
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ThreadKey threadKey;
        int iA02 = C0DX.A02(-1933224958);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-177416112, iA02);
            throw illegalStateExceptionA0O;
        }
        Parcelable parcelable = bundle2.getParcelable("message");
        Parcelable.Creator creator = Message.CREATOR;
        C24750yX.A0D(creator);
        this.A03 = (Message) AbstractC08260Ek.A01(creator, parcelable, Message.class);
        this.A06 = bundle2.getLong(AbstractC93724aA.A00(8));
        this.A05 = bundle2.getBoolean(AbstractC165597oP.A00(573));
        C272118f.A01(68559);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            Message message = this.A03;
            boolean zA00 = C143016mQ.A00(fbUserSession, message != null ? message.A0V : null);
            Resources resourcesA05 = AbstractC93744aC.A05(this);
            G5D g5d = new G5D(resourcesA05.getString(zA00 ? 2132021550 : 2132034942), resourcesA05.getString(zA00 ? 2132021548 : 2132031582));
            g5d.A03 = resourcesA05.getString(zA00 ? 2132021546 : 2132034940);
            g5d.A01 = FKF.DELETE;
            ECF.A1S(this, g5d);
            Message message2 = this.A03;
            if (ThreadKey.A0a(message2 != null ? message2.A0V : null)) {
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    ((C30392ELa) C1C7.A02(null, fbUserSession2, 100309)).A00(this.A06).observe(this, new C34570Gbh(this, 2));
                }
            }
            Message message3 = this.A03;
            if (message3 != null && (threadKey = message3.A0V) != null && ThreadKey.A0a(threadKey)) {
                ECG.A1C(this, AbstractC22359AkK.A0Z().AU7(threadKey), new C22395Akv(this, 36), 14);
            }
            C0DX.A08(-803962675, iA02);
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1555665254);
        C181058fW c181058fW = this.A02;
        if (c181058fW != null) {
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C181048fV c181048fV = c181058fW.A00;
            C34820Gfu c34820Gfu = c181048fV.A03;
            if (c34820Gfu != null) {
                c34820Gfu.DDQ();
                c181048fV.A03 = null;
            }
        }
        super.onStop();
        C0DX.A08(393390955, iA02);
    }
}

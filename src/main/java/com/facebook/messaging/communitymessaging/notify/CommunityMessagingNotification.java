package com.facebook.messaging.communitymessaging.notify;

import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.notify.survey.CommunityMessagingNotificationSurveyData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.ECH;

/* loaded from: classes7.dex */
public abstract class CommunityMessagingNotification extends MessagingNotification implements Parcelable {
    public CommunityMessagingNotificationSurveyData A00;
    public ThreadKey A01;
    public PushProperty A02;
    public Integer A03;
    public String A04;
    public String A05;
    public Map A06;

    @Override // com.facebook.messaging.notify.type.MessagingNotification
    public HashMap A03() {
        HashMap mapA03 = super.A03();
        Map map = this.A06;
        if (map != null) {
            ArrayList arrayListA11 = ECH.A11(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                MessagingNotification.A00(arrayListA11, mapA03, itA12);
            }
        }
        return mapA03;
    }

    public ThreadKey A04() {
        return this instanceof MessengerCommunityChatMentionsAndRepliesNotification ? ((MessengerCommunityChatMentionsAndRepliesNotification) this).A01 : this.A01;
    }

    public Integer A05() {
        return this.A03;
    }

    public String A06() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A02;
    }

    public String A07() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A03;
    }

    public String A08() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A04;
    }

    public String A09() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A05;
    }

    public String A0A() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A06;
    }

    public String A0B() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A08;
    }

    public String A0C() {
        return this.A05;
    }

    public String A0D() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A09;
    }

    public String A0E() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A0A;
    }

    public String A0F() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A0B;
    }

    public String A0G() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A0C;
    }

    public boolean A0H() {
        return ((MessengerCommunityChatMentionsAndRepliesNotification) this).A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

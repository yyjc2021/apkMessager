package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.analytics.threaditemdata.CommunityMessagingThreadItemDataImplementation;
import com.facebook.messaging.draftsnippet.plugins.threaditemdata.DraftTagThreadItemDataImpl;
import com.facebook.messaging.followup.plugins.threaditemdata.followup.InboxFollowUpThreadItemDataImpl;
import com.facebook.messaging.games.plugins.threadlist.threaditemdata.GamesThreadItemDataImpl;
import com.facebook.messaging.newfriendbump.plugins.threaditem.threaditemdata.NewFriendBumpThreadItemData;
import com.facebook.messaging.prefetcher.plugins.prefetchlogging.threaditemdata.InboxPrefetchThreadItemDataImplementation;
import com.facebook.messaging.presence.plugins.core.unifiedpresencedata.UnifiedPresenceDataImplementation;
import com.facebook.messaging.rtc.plugins.inbox.threaditemdata.RtcThreadItemDataImpl;
import com.facebook.messaging.threadlist.unread.plugins.threaditemdata.UnreadCountThreadItemDataImpl;

/* renamed from: X.1jB */
/* loaded from: classes2.dex */
public final class C37241jB {
    public CommunityMessagingThreadItemDataImplementation A00;
    public DraftTagThreadItemDataImpl A01;
    public InboxFollowUpThreadItemDataImpl A02;
    public GamesThreadItemDataImpl A03;
    public NewFriendBumpThreadItemData A04;
    public InboxPrefetchThreadItemDataImplementation A05;
    public UnifiedPresenceDataImplementation A06;
    public RtcThreadItemDataImpl A07;
    public UnreadCountThreadItemDataImpl A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public final Context A0K;
    public final FbUserSession A0L;
    public final C4H2 A0M = C1Y9.A02;
    public final C1YE A0N = C1YE.A01;
    public final EnumC35341fo A0O;

    public C37241jB(Context context, FbUserSession fbUserSession, EnumC35341fo enumC35341fo) {
        this.A0K = context;
        this.A0O = enumC35341fo;
        this.A0L = fbUserSession;
    }
}

package com.facebook.messaging.threadview.messagelist.item.video.view;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.player.RichVideoPlayer;
import p000X.AbstractC272018e;
import p000X.C138276dk;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C6I3;

/* loaded from: classes4.dex */
public final class ThreadViewVideoAttachmentRichPlayer implements CallerContextable {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C138276dk A04;
    public final RichVideoPlayer A05;
    public final boolean A06;
    public final Context A07;

    public ThreadViewVideoAttachmentRichPlayer(Context context, FbUserSession fbUserSession, RichVideoPlayer richVideoPlayer) {
        C24750yX.A0G(richVideoPlayer, 2);
        this.A07 = context;
        this.A05 = richVideoPlayer;
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(67585);
        this.A03 = C273518x.A00(66680);
        this.A01 = C273518x.A00(65727);
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A07(context, 98486)).booleanValue();
        C138276dk c138276dk = new C138276dk(this);
        this.A04 = c138276dk;
        richVideoPlayer.A07 = c138276dk;
        richVideoPlayer.A0O(PlayerOrigin.A0a);
        richVideoPlayer.A0K(C6I3.A0F);
        this.A06 = zBooleanValue;
    }
}

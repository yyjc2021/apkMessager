package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;

/* renamed from: X.HEx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36107HEx implements Runnable {
    public static final String __redex_internal_original_name = "GroupSettingClickListener$onClick$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C32748Fal A03;
    public final /* synthetic */ ListenableFuture A04;

    public RunnableC36107HEx(FbUserSession fbUserSession, C32748Fal c32748Fal, ListenableFuture listenableFuture, int i, int i2) {
        this.A04 = listenableFuture;
        this.A03 = c32748Fal;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        C03R c03r = (C03R) AbstractC85763z2.A00(this.A04);
        boolean zA1V = false;
        if (c03r != null) {
            zA1V = AbstractC165627oS.A1V(AnonymousClass001.A1U(c03r.first) ? 1 : 0);
            str = (String) c03r.second;
        } else {
            str = "";
        }
        C32748Fal c32748Fal = this.A03;
        GCD gcd = c32748Fal.A04;
        ThreadSummary threadSummary = gcd.A01.A04;
        if (threadSummary == null || !ECF.A1b(threadSummary)) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("update_successful", String.valueOf(zA1V));
        int i = this.A01;
        if (i == 0) {
            str2 = "ALL";
        } else if (i == 4) {
            str2 = "NONE";
        } else if (i == 5) {
            str2 = "MENTIONS_AND_REPLIES";
        } else {
            if (i != 6) {
                throw C18O.A0V("Invalid tag: ", i);
            }
            str2 = "SUGGESTED";
        }
        mapA0w.put("new_setting", str2);
        int i2 = this.A00;
        if (i2 == 0) {
            str3 = "ALL";
        } else if (i2 == 4) {
            str3 = "NONE";
        } else if (i2 == 5) {
            str3 = "MENTIONS_AND_REPLIES";
        } else {
            if (i2 != 6) {
                throw C18O.A0V("Invalid tag: ", i2);
            }
            str3 = "SUGGESTED";
        }
        mapA0w.put("old_setting", str3);
        if (str != null && str.length() != 0) {
            mapA0w.put("exception", str);
        }
        ThreadKey threadKeyA00 = gcd.A00();
        F4S f4s = gcd.A01;
        AbstractC22357AkI.A0S(c32748Fal.A01).A03(new CommunityMessagingLoggerModel(null, null, f4s.A07, f4s.A08, C18O.A0g(threadKeyA00), null, "thread_notif_setting", "messenger", "thread_level_notif_setting_change", null, null, mapA0w));
    }
}

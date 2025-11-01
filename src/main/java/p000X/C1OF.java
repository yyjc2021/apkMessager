package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.badging.logging.ThreadReadStats;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

/* renamed from: X.1OF */
/* loaded from: classes2.dex */
public final class C1OF {
    public final Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public C1OF() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(65727);
        this.A02 = new C271818c(98504);
        this.A03 = new C271918d(16778);
    }

    public static Bundle A00(FbTraceNode fbTraceNode, EnumC114065Wr enumC114065Wr, ThreadKey threadKey, long j, long j2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("broadcast_cause", enumC114065Wr);
        if (j >= 0) {
            bundleA0G.putString("sound_trigger_identifier", AbstractC10760Rg.A0t(enumC114065Wr.toString(), threadKey != null ? threadKey.toString() : "<null thread key>", ":", j));
        }
        bundleA0G.putParcelable("fbtrace_node", fbTraceNode);
        bundleA0G.putLong(AbstractC76793hO.A00(218), j2);
        return bundleA0G;
    }

    public static Bundle A01(EnumC114065Wr enumC114065Wr, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("broadcast_cause", enumC114065Wr);
        if (str != null) {
            bundleA0G.putString("sound_trigger_identifier", AbstractC10760Rg.A0Z(enumC114065Wr.toString(), str));
        }
        return bundleA0G;
    }

    public static void A02(Intent intent, C1OF c1of) {
        Context context = c1of.A00;
        C28291Dn.A00(context).A02(intent);
        try {
            ((C2NO) C272118f.A01(16777)).A00(intent, context);
        } catch (Throwable th) {
            C18N.A0I(c1of.A01).softReport("MessagesBroadcaster", "broadcast to other processes failed", th);
        }
    }

    public static void A03(Bundle bundle, FbUserSession fbUserSession, C1OF c1of, String str, String str2, ArrayList arrayList) {
        Intent intent = new Intent();
        intent.setAction(str);
        if (c1of.A05(str, arrayList)) {
            return;
        }
        intent.putParcelableArrayListExtra("multiple_thread_keys", arrayList);
        if (bundle != null) {
            intent.putExtra("broadcast_extras", bundle);
        }
        intent.putExtra("calling_class", str2);
        intent.putExtra("com.facebook.orca.auth.OVERRIDDEN_VIEWER_CONTEXT", C1CL.A02(fbUserSession));
        A02(intent, c1of);
    }

    public static void A04(FbUserSession fbUserSession, C1OF c1of, String str, String str2, ArrayList arrayList) {
        if (c1of.A05(str, arrayList)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putParcelableArrayListExtra("multiple_thread_keys", arrayList);
        intent.putExtra("calling_class", str2);
        intent.putExtra("com.facebook.orca.auth.OVERRIDDEN_VIEWER_CONTEXT", C1CL.A02(fbUserSession));
        A02(intent, c1of);
    }

    private boolean A05(String str, Collection collection) {
        C0NH c0nhA0I;
        StringBuilder sbA0k;
        String str2;
        if (collection.isEmpty()) {
            c0nhA0I = (C0NH) this.A01.get();
            sbA0k = new StringBuilder();
            str2 = "empty threadKeys, action=";
        } else {
            if (!collection.stream().anyMatch(new Predicate() { // from class: X.3lF
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return obj == null;
                }
            })) {
                return false;
            }
            c0nhA0I = C18N.A0I(this.A01);
            sbA0k = AnonymousClass001.A0k();
            str2 = "null threadKeys element, action=";
        }
        sbA0k.append(str2);
        sbA0k.append(str);
        c0nhA0I.DBI("MessagesBroadcaster_NoThreadsUpdated", sbA0k.toString());
        return true;
    }

    public void A06() {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_MONTAGE_BADGE_COUNT_STALE");
        C1BN.A0B();
        A02(intentA08, this);
    }

    @NeverInline
    public void A07(Bundle bundle, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        A03(bundle, fbUserSession, this, "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI", str, AnonymousClass001.A0v(ImmutableList.m411of((Object) threadKey)));
    }

    @NeverInline
    public void A08(Bundle bundle, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        A03(bundle, fbUserSession, this, "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI", str, AnonymousClass001.A0v(ImmutableList.m411of((Object) threadKey)));
    }

    public void A09(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        A0A(fbUserSession, ImmutableList.m411of((Object) threadKey), str);
    }

    public void A0A(FbUserSession fbUserSession, ImmutableList immutableList, String str) {
        A04(fbUserSession, this, "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI", str, new ArrayList(immutableList));
    }

    @NeverInline
    public void A0B(FbUserSession fbUserSession, ImmutableList immutableList, String str) {
        A04(fbUserSession, this, "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI", str, AnonymousClass001.A0v(immutableList));
    }

    @NeverInline
    public void A0C(FbUserSession fbUserSession, ImmutableList immutableList, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("is_unread", true);
        A03(bundleA0G, fbUserSession, this, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI", str, AnonymousClass001.A0v(immutableList));
    }

    public void A0D(ThreadReadStats threadReadStats, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        C117755gG c117755gG = (C117755gG) this.A02.get();
        synchronized (c117755gG) {
            long jNow = ((InterfaceC17960lN) c117755gG.A01.A00.get()).now();
            C117765gH c117765gH = new C117765gH();
            c117765gH.A00 = i2;
            c117765gH.A01 = jNow;
            c117755gG.A00 = c117765gH;
        }
        Intent intent = new Intent("com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED");
        intent.putExtra("EXTRA_BADGE_COUNT_TO_DISPLAY", i);
        intent.putExtra("EXTRA_BADGE_COUNT", i2);
        intent.putExtra("EXTRA_BADGE_COUNT_OPEN", i3);
        intent.putExtra("EXTRA_BADGE_COUNT_E2EE", i4);
        intent.putExtra("EXTRA_BADGE_COUNT_MARKETPLACE", i5);
        intent.putExtra("EXTRA_BADGE_COUNT_STATS", threadReadStats);
        intent.putExtra("badge_count_update_trigger", str);
        intent.putExtra("EXTRA_BADGE_COUNT_GROUP", i6);
        A02(intent, this);
    }

    public void A0E(EnumC28011By enumC28011By) {
        Intent intent = new Intent("com.facebook.orca.ACTION_FOLDER_COUNTS_UPDATED");
        intent.putExtra("folder_name", enumC28011By.toString());
        A02(intent, this);
    }

    public void A0F(Message message, ImmutableList immutableList, String str, String str2, String str3, String str4, boolean z) {
        Intent intentA08 = AnonymousClass001.A08("MONTAGE_MESSAGE_SENT_RESPONSE_GET");
        intentA08.putExtra(AbstractC76793hO.A00(185), message);
        intentA08.putExtra("montage_id", str);
        intentA08.putStringArrayListExtra(AbstractC93724aA.A00(169), AnonymousClass001.A0v(immutableList));
        intentA08.putExtra(AbstractC93724aA.A00(479), str2);
        intentA08.putExtra("story_share_url", str3);
        intentA08.putExtra("story_id", str4);
        intentA08.putExtra("mention_reshare_enabled", z);
        A02(intentA08, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(Message message, String str) {
        boolean z;
        Intent intent = new Intent();
        intent.setAction("com.facebook.orca.ACTION_SEND_FAIL_NO_RETRY_ERROR");
        intent.putExtra("thread_key", message.A0V);
        intent.putExtra("calling_class", str);
        SendError sendErrorA08 = message.A08();
        String str2 = sendErrorA08.A06;
        if (str2 != null) {
            intent.putExtra("error_message", str2);
        }
        intent.putExtra("error_number", sendErrorA08.A00);
        intent.putExtra("message_id", message.A1f);
        intent.putExtra("offline_threading_id", message.A1q);
        String strA00 = ECE.A00(560);
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null) {
            z = sentShareAttachment.A03 != null;
        }
        intent.putExtra(strA00, z);
        A02(intent, this);
    }

    public void A0H(Message message, String str) {
        Intent intent = new Intent();
        intent.setAction("com.facebook.orca.ACTION_MESSAGE_SENT");
        intent.putExtra(AbstractC93724aA.A00(191), message);
        intent.putExtra("calling_class", str);
        A02(intent, this);
    }

    public void A0I(ThreadKey threadKey, ThreadSummary threadSummary, int i) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.ACTION_COMMUNITY_DELTA_UPDATE");
        intentA08.putExtra("thread_summary", threadSummary);
        intentA08.putExtra("thread_key", threadKey);
        intentA08.putExtra("delta_type", i);
        A02(intentA08, this);
    }

    public void A0J(ThreadKey threadKey, ThreadSummary threadSummary, String str) {
        Intent intent = new Intent();
        intent.setAction("com.facebook.orca.ACTION_OPTIMISTIC_GROUP_SYNC_SUCCEEDED");
        intent.putExtra(ECE.A00(190), threadKey);
        intent.putExtra("server_thread_key", threadSummary.A0i);
        intent.putExtra("calling_class", str);
        intent.putExtra("server_thread_summary", threadSummary);
        A02(intent, this);
    }

    public void A0K(ThreadKey threadKey, String str, Collection collection, Collection collection2) {
        Intent intent = new Intent();
        intent.setAction("com.facebook.orca.ACTION_MESSAGES_DELETED_FOR_UI");
        intent.putExtra("thread_key", threadKey);
        intent.putStringArrayListExtra(AbstractC165597oP.A00(23), AbstractC29301Ir.A02(collection));
        intent.putStringArrayListExtra("offline_threading_ids", AbstractC29301Ir.A02(collection2));
        intent.putExtra("calling_class", str);
        A02(intent, this);
    }

    public void A0L(String str) {
        Intent intent = new Intent();
        intent.setAction("com.facebook.orca.ACTION_THREAD_LIST_UPDATED_FOR_UI");
        intent.putExtra("calling_class", str);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A02(intent, this);
    }

    public void A0M(String str, String str2, ArrayList arrayList) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A05("MONTAGE_MESSAGE_UPDATED_FOR_UI", arrayList)) {
            return;
        }
        Intent intentA08 = AnonymousClass001.A08("MONTAGE_MESSAGE_UPDATED_FOR_UI");
        intentA08.putExtra("multiple_thread_keys", arrayList);
        intentA08.putExtra("message_id", str);
        intentA08.putExtra("calling_class", str2);
        A02(intentA08, this);
    }

    public void A0N(boolean z) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C2NQ c2nq = (C2NQ) this.A03.get();
        if (!((C1GO) c2nq.A01.get()).A0J() && !z) {
            c2nq.A03.get();
            if (C82163ra.A00(fbUserSessionA06)) {
                A02(new Intent("com.facebook.orca.ACTION_INBOX_BADGE_COUNT_STALE"), (C1OF) c2nq.A02.get());
                return;
            }
        }
        c2nq.A00.A01(c2nq.A04, "stale_badge_count_key");
    }
}

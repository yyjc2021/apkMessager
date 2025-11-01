package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;

/* renamed from: X.ATd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21605ATd implements Runnable {
    public static final String __redex_internal_original_name = "QuickReplyController$showQuickReply$endAction$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C181748gx A01;
    public final /* synthetic */ C137466cK A02;

    public RunnableC21605ATd(FbUserSession fbUserSession, C181748gx c181748gx, C137466cK c137466cK) {
        this.A01 = c181748gx;
        this.A02 = c137466cK;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c5  */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v10, types: [X.0Lv] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.2rg] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws JSONException {
        String str;
        String str2;
        C62112rg c62112rgA00;
        String strA0g;
        ?? A0t;
        C181748gx c181748gx = this.A01;
        c181748gx.A03 = C273418w.A01(c181748gx.A0P);
        C137466cK c137466cK = this.A02;
        ImmutableList immutableList = c137466cK.A00;
        if (immutableList != null) {
            int size = immutableList.size();
            C24750yX.A0K(Integer.valueOf(size), "null cannot be cast to non-null type kotlin.Int");
            FbUserSession fbUserSession = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            QuickReplyLoggingType quickReplyLoggingType = QuickReplyLoggingType.A04;
            Iterator it = immutableList.iterator();
            while (it.hasNext()) {
                QuickReplyItem quickReplyItem = (QuickReplyItem) it.next();
                arrayListA0t.add(String.valueOf(quickReplyItem.A0A));
                QuickReplyLoggingType quickReplyLoggingType2 = quickReplyItem.A01;
                if (quickReplyLoggingType != quickReplyLoggingType2 && quickReplyLoggingType2 != null) {
                    quickReplyLoggingType = quickReplyLoggingType2;
                }
            }
            C137456cJ c137456cJ = (C137456cJ) AbstractC29061Hl.A06(fbUserSession, 69131);
            C0M4 c0m4 = c181748gx.A0O.A00;
            C208619vi c208619vi = (C208619vi) c0m4.get();
            ThreadKey threadKey = c137456cJ.A01.A01;
            String strA0r = threadKey != null ? AbstractC165617oR.A0r(threadKey.A02) : null;
            boolean z = c181748gx.A0L;
            C1NF c1nf = (C1NF) C273418w.A03(c208619vi.A00);
            C1OD c1od = C1OD.A02;
            ?? A00 = C1NF.A00(c1nf, c1od, "ls_bot_composer_quick_reply_displayed");
            if (A00.isSampled()) {
                ?? c193429At = new C193429At();
                c193429At.A08("item_ids", (arrayListA0t.isEmpty() || !z) ? C17700kr.A00 : arrayListA0t);
                c193429At.A06("num_items", C18N.A0l(size));
                try {
                    A0t = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        try {
                            String string = C18N.A18(C18N.A18(AnonymousClass001.A0h(it2)).getString("quick_reply")).getString(TraceFieldType.ContentType);
                            C24750yX.A0C(string);
                            String upperCase = string.toUpperCase(Locale.ROOT);
                            C24750yX.A0C(upperCase);
                            AnonymousClass001.A1J(A0t, AbstractC202409iu.A00(upperCase));
                        } catch (Exception e) {
                            C78333kU.A00.A05("QuickReplyAnalyticsLogger", "Error in converting payload to LsActionType", e);
                        }
                    }
                } catch (Exception e2) {
                    C78333kU.A00.A05("QuickReplyAnalyticsLogger", "Error casting payload to LsActionType", e2);
                    A0t = C17700kr.A00;
                }
                c193429At.A08("item_types", A0t);
                AbstractC165607oQ.A1I(c193429At, "type", z ? 59 : 58);
                if (strA0r != null) {
                    C193439Au c193439Au = new C193439Au();
                    c193439Au.A07("id", strA0r);
                    A00.A7h(c193439Au, "page");
                    A00.A7h(c193429At, "displayed_quick_reply");
                    A00.Beo();
                }
            }
            if (c181748gx.A0E != null) {
                if (QuickReplyLoggingType.A05 == quickReplyLoggingType) {
                    C208619vi c208619vi2 = (C208619vi) c0m4.get();
                    ThreadKey threadKey2 = c181748gx.A0E;
                    C2M9 c2m9 = null;
                    if (threadKey2 != null) {
                        strA0g = C18O.A0g(threadKey2);
                        c2m9 = threadKey2.A06;
                    } else {
                        strA0g = null;
                    }
                    String strValueOf = String.valueOf(c2m9);
                    ThreadKey threadKey3 = c181748gx.A0E;
                    if (threadKey3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c208619vi2.A00("tray_impression", strA0g, strValueOf, threadKey3.A1T() ? "MI" : threadKey3.A15() ? "ACT" : null);
                } else if (QuickReplyLoggingType.A07 == quickReplyLoggingType) {
                    C208619vi c208619vi3 = (C208619vi) c0m4.get();
                    ThreadKey threadKey4 = c181748gx.A0E;
                    if (immutableList.isEmpty()) {
                        str = "";
                    } else {
                        str = ((QuickReplyItem) immutableList.get(0)).A08;
                        str2 = "";
                        if (str != null) {
                        }
                        c62112rgA00 = C1NF.A00((C1NF) C273418w.A03(c208619vi3.A00), c1od, "msgr_smart_reply_events");
                        if (c62112rgA00.isSampled()) {
                            c62112rgA00.A0F(TraceFieldType.AdhocEventName);
                            c62112rgA00.A6X(C18M.A00(232), Long.valueOf(((InterfaceC17960lN) C272118f.A01(131160)).now()));
                            AbstractC93734aB.A1K(AbstractC203249kR.A00(threadKey4), c62112rgA00);
                            c62112rgA00.A7f("smart_reply_batch_id", str2);
                            c62112rgA00.A7f("model_id", "");
                            long size2 = immutableList.size();
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            Iterator it3 = immutableList.iterator();
                            while (it3.hasNext()) {
                                Double d = ((QuickReplyItem) it3.next()).A07;
                                if (d != null) {
                                    arrayListA0t2.add(d);
                                }
                            }
                            c62112rgA00.A6X("num_candidates", Long.valueOf(size2));
                            c62112rgA00.A7u("model_confidence", arrayListA0t2);
                            c62112rgA00.Beo();
                        }
                    }
                    str2 = str;
                    c62112rgA00 = C1NF.A00((C1NF) C273418w.A03(c208619vi3.A00), c1od, "msgr_smart_reply_events");
                    if (c62112rgA00.isSampled()) {
                    }
                }
            }
            Iterator it4 = immutableList.iterator();
            while (it4.hasNext()) {
                C8Y2 c8y2 = ((QuickReplyItem) it4.next()).A02;
                if (c8y2 == C8Y2.USER_BIRTHDAY || c8y2 == C8Y2.USER_ZIP_CODE || c8y2 == C8Y2.USER_STATE) {
                    AbstractC29061Hl.A06(fbUserSession, 69131);
                    c0m4.get();
                    ThreadKey threadKey5 = c137466cK.A01;
                    if (threadKey5 != null) {
                        String.valueOf(Long.valueOf(threadKey5.A05));
                    }
                }
            }
        }
    }
}

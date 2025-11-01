package com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC29061Hl;
import p000X.C0X0;
import p000X.C177708Wo;
import p000X.C18O;
import p000X.C273418w;
import p000X.C48885Nch;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class AdmodRemoveMessageCtaImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public InterfaceC187048r6 A04;
    public AdminMessageCta A05;
    public ThreadSummary A06;
    public String A07;

    public final void A00(Uri uri) {
        ThreadSummary threadSummary;
        String queryParameter;
        if (uri == null || (threadSummary = this.A06) == null || (queryParameter = uri.getQueryParameter("community_id")) == null) {
            return;
        }
        ThreadKey threadKey = threadSummary.A0g;
        String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
        String queryParameter2 = uri.getQueryParameter("thread_id");
        if (queryParameter2 != null) {
            ThreadKey threadKey2 = threadSummary.A0i;
            String.valueOf(threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null);
            String queryParameter3 = uri.getQueryParameter("removed_msg_sender_id");
            if (queryParameter3 != null) {
                MutableLiveData mutableLiveDataA05 = ((C177708Wo) AbstractC29061Hl.A06(this.A02, 67866)).A05(this.A00, Long.valueOf(threadSummary.A06), C18O.A0c(queryParameter), Long.parseLong(queryParameter3), Long.parseLong(queryParameter2));
                mutableLiveDataA05.observeForever(new C48885Nch(this, mutableLiveDataA05, queryParameter3, 0));
            }
        }
    }
}

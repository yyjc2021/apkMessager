package com.facebook.messaging.groups.plugins.leavegroup.threadsettingsrow;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC272018e;
import p000X.AbstractC44811L6q;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18Q;
import p000X.C2TH;
import p000X.C31759Es8;
import p000X.C31788EtO;
import p000X.C47757Mng;
import p000X.C4F8;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.FND;

/* loaded from: classes9.dex */
public final class ThreadSettingsLeaveGroupRow {
    public static final C4F8 A03 = AbstractC44811L6q.A0O(EnumC34131dQ.A4e);
    public Context A00;
    public ThreadSummary A01;
    public C31759Es8 A02;

    public static final boolean A00(Context context, ThreadSummary threadSummary, Capabilities capabilities, C31759Es8 c31759Es8) {
        String str;
        C18Q.A0W(context, c31759Es8, capabilities);
        boolean zA00 = capabilities.A00(28);
        if (threadSummary == null || !ThreadKey.A0a(threadSummary.A0i)) {
            if (zA00) {
                return true;
            }
            str = "No Leave capability for this thread";
        } else {
            if (zA00) {
                return true;
            }
            str = "Not enabling leave Chat for Community Chats";
        }
        C18960nH.A0G("ThreadSettingsLeaveGroupRow", str);
        return false;
    }

    public final C31788EtO A01() {
        Context context;
        int i;
        C47757Mng c47757Mng = (C47757Mng) AbstractC272018e.A05(131286);
        C4F8 c4f8 = A03;
        ThreadSummary threadSummary = this.A01;
        if (C2TH.A07(threadSummary)) {
            context = c47757Mng.A00;
            i = 2132034402;
        } else {
            boolean zA08 = C2TH.A08(threadSummary);
            context = c47757Mng.A00;
            i = 2132034403;
            if (zA08) {
                i = 2132034401;
            }
        }
        String strA0t = C18N.A0t(context, i);
        return new C31788EtO(FND.A1G, c4f8, ECF.A12(), C0RG.A01, "leave_group_row", strA0t, null, null, false);
    }
}

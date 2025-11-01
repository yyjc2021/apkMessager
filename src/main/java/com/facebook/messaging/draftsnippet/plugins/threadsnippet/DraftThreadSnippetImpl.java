package com.facebook.messaging.draftsnippet.plugins.threadsnippet;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29V;
import p000X.C2PV;
import p000X.C2UI;

/* loaded from: classes2.dex */
public final class DraftThreadSnippetImpl {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public DraftThreadSnippetImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(67904);
    }

    public final C2UI A00(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        C2PV c2pv = (C2PV) this.A02.A00.get();
        FbUserSession fbUserSession = this.A01;
        if (!c2pv.A01(fbUserSession, threadSummary, true)) {
            return null;
        }
        AbstractC272018e.A05(67904);
        MessageDraft messageDraftA00 = C2PV.A00(fbUserSession, threadSummary);
        SpannableString spannableString = new SpannableString(this.A00.getResources().getString(2132034184));
        spannableString.setSpan(new ForegroundColorSpan(C29V.A07.Aw8()), 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) " ").append((CharSequence) new SpannableString(messageDraftA00 != null ? messageDraftA00.A03 : null));
        C24750yX.A0C(spannableStringBuilderAppend);
        return new C2UI(spannableStringBuilderAppend);
    }
}

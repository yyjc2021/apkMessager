package com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.threadsnippet;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import p000X.C24750yX;
import p000X.C2MA;
import p000X.C2UI;

/* loaded from: classes2.dex */
public final class BlockedUserThreadSnippetImplementation {
    public final Context A00;

    public BlockedUserThreadSnippetImplementation(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2UI A00(ThreadSummary threadSummary) throws Resources.NotFoundException {
        boolean z;
        String string;
        String str;
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (ThreadKey.A0a(threadKey) || ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey)) {
            z = true;
        } else {
            z = false;
            if (ThreadKey.A0b(threadKey)) {
            }
        }
        ParticipantInfo participantInfo = threadSummary.A0e;
        if (!z || participantInfo == null || participantInfo.A0F == C2MA.NOT_BLOCKED) {
            return null;
        }
        SecretString secretString = participantInfo.A0A;
        if (secretString == null || (str = secretString.A00) == null || (string = this.A00.getResources().getString(2132019298, str)) == null) {
            string = this.A00.getResources().getString(2132019299);
            C24750yX.A0C(string);
        }
        return new C2UI(string);
    }
}

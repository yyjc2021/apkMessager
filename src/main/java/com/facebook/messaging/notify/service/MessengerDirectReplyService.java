package com.facebook.messaging.notify.service;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC76793hO;
import p000X.C0DX;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34108G5t;
import p000X.L9B;

/* loaded from: classes7.dex */
public final class MessengerDirectReplyService extends L9B {
    public final C273418w A00;
    public final C273418w A01;

    public MessengerDirectReplyService() {
        super("MessengerDirectReplyService");
        this.A00 = C273318u.A00(100569);
        this.A01 = C273318u.A01(this, 100486);
    }

    @Override // p000X.L9B
    public void A03(Intent intent) throws ExecutionException, InterruptedException {
        int i;
        CharSequence charSequence;
        int iA04 = C0DX.A04(-1120866233);
        if (intent == null) {
            i = -309028365;
        } else {
            C273418w.A0G(this.A00);
            String strA00 = AbstractC76793hO.A00(66);
            Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
            if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence(strA00)) == null || charSequence.length() == 0) {
                i = -1355750470;
            } else {
                try {
                    C34108G5t.A00(intent, C18P.A0K(), (C34108G5t) C273418w.A0D(this.A01), charSequence.toString(), "direct_reply_intent", true).get();
                } catch (InterruptedException | ExecutionException unused) {
                }
                i = 450946782;
            }
        }
        C0DX.A0A(i, iA04);
    }
}

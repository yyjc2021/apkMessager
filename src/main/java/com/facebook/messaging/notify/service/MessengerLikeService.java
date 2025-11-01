package com.facebook.messaging.notify.service;

import android.content.Intent;
import java.util.concurrent.ExecutionException;
import p000X.C0DX;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C32946Ffl;
import p000X.L9B;

/* loaded from: classes7.dex */
public final class MessengerLikeService extends L9B {
    public final C273418w A00;

    public MessengerLikeService() {
        super("MessengerLikeService");
        this.A00 = C273318u.A01(this, 100485);
    }

    @Override // p000X.L9B
    public void A03(Intent intent) throws ExecutionException, InterruptedException {
        int i;
        int iA04 = C0DX.A04(795423738);
        if (intent == null) {
            i = -412340483;
        } else {
            try {
                ((C32946Ffl) C273418w.A0D(this.A00)).A00(intent, C18P.A0K()).get();
            } catch (InterruptedException | ExecutionException unused) {
            }
            i = -111360627;
        }
        C0DX.A0A(i, iA04);
    }
}

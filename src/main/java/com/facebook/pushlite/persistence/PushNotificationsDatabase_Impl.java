package com.facebook.pushlite.persistence;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import p000X.AnonymousClass001;
import p000X.C102364qE;
import p000X.C47967MrI;
import p000X.C48055Msp;
import p000X.InterfaceC161297gt;
import p000X.LMM;

/* loaded from: classes9.dex */
public final class PushNotificationsDatabase_Impl extends PushNotificationsDatabase {
    public volatile C48055Msp A00;
    public volatile C47967MrI A01;

    @Override // p000X.C79B
    public C102364qE A02() {
        return new C102364qE(this, new HashMap(0), new HashMap(0), "chat_thread_metadata", "chat_thread_suppressed_notifs");
    }

    @Override // p000X.C79B
    public /* bridge */ /* synthetic */ InterfaceC161297gt A04() {
        return new LMM(this);
    }

    @Override // p000X.C79B
    public ArrayList A07() {
        return AnonymousClass001.A0t();
    }

    @Override // p000X.C79B
    public HashMap A08() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(C48055Msp.class, Collections.emptyList());
        mapA0w.put(C47967MrI.class, Collections.emptyList());
        return mapA0w;
    }
}

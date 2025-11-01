package com.facebook.wearable.common.comms.hera.host.applinks;

import android.content.Context;
import p000X.C056102c;
import p000X.C056302e;
import p000X.C24750yX;
import p000X.InterfaceC056402f;

/* loaded from: classes2.dex */
public final class LinkedAppPrefs {
    public final Context context;
    public final C056302e factory;

    public LinkedAppPrefs(Context context) {
        C24750yX.A0G(context, 1);
        this.context = context;
        this.factory = getPreferencesFactory();
    }

    private final C056302e getPreferencesFactory() {
        return new C056102c(this.context).A00();
    }

    public final InterfaceC056402f get(LinkedAppPrefsStore linkedAppPrefsStore) {
        C24750yX.A0G(linkedAppPrefsStore, 0);
        return get(linkedAppPrefsStore.getValue());
    }

    public final C056302e getFactory() {
        return this.factory;
    }

    public final InterfaceC056402f get(String str) {
        C24750yX.A0G(str, 0);
        return this.factory.A00(str);
    }
}

package com.facebook.multiusermqtt.utils;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.C0M4;
import p000X.C0SN;
import p000X.C26X;
import p000X.C271818c;
import p000X.C272118f;

/* loaded from: classes4.dex */
public final class ClientSubscriptionCollector {
    public final C0M4 A01;
    public final C0M4 A00 = C271818c.A00(32856);
    public final List A02 = new CopyOnWriteArrayList();
    public final Set A03 = new C0SN(0);
    public final Set A04 = new C0SN(0);
    public final Set A05 = new C0SN(0);

    public ClientSubscriptionCollector() {
        this.A01 = ((C26X) C272118f.A01(65983)).A00;
    }
}

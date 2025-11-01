package com.facebook.tigon;

import com.facebook.tigon.iface.HttpPriorityContext;

/* loaded from: classes2.dex */
public interface TigonRequestToken {
    void cancel();

    void changeHttpPriority(int i, boolean z);

    void updateHttpPriorityContext(HttpPriorityContext httpPriorityContext);
}

package com.facebook.messaging.analytics.search.perf.events.common;

import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.C18Q;

/* loaded from: classes2.dex */
public final class SearchResultClick extends SearchPreLoggingEvent {
    public static final List A06 = SearchPreLoggingEvent.A00();
    public final ThreadKey A00;
    public final Boolean A01;
    public final Boolean A02;
    public final Integer A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultClick(ThreadKey threadKey, Boolean bool, Boolean bool2, Integer num, Integer num2, String str, boolean z) {
        super((str == null ? threadKey.A0z() : str).hashCode());
        C18Q.A0W(threadKey, num, num2);
        this.A00 = threadKey;
        this.A03 = num2;
        this.A04 = str;
        this.A02 = bool;
        this.A01 = bool2;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A06;
    }
}

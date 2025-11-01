package com.facebook.messaging.analytics.search.perf.events;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.MessagePkFetchStart;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.OpenMessageServerFetchStart;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.ThreadViewOpener;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorStart;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.VerifyOpenMessageExistsStart;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AnonymousClass001;
import p000X.InterfaceC872644c;

/* loaded from: classes2.dex */
public abstract class SearchPreLoggingEvent implements InterfaceC872644c {
    public final int A00;
    public final long A01;

    @NeverInline
    public SearchPreLoggingEvent(int i) {
        this.A00 = i;
        this.A01 = AwakeTimeSinceBootClock.INSTANCE.now();
    }

    public static List A00() {
        return AbstractC16250gj.A1H("com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent");
    }

    public String A01() {
        return this instanceof VerifyOpenMessageExistsStart ? "verify_open_message_exists_start" : this instanceof VerifyOpenMessageExistsEnd ? "verify_open_message_exists_end" : this instanceof TvLoadingIndicatorStart ? "loading_indicator_start" : this instanceof TvLoadingIndicatorEnd ? "loading_indicator_end" : this instanceof ThreadViewOpener ? "thread_view_opener" : this instanceof OpenMessageServerFetchStart ? "open_message_server_fetch_start" : this instanceof OpenMessageServerFetchEnd ? "open_message_server_fetch_end" : this instanceof MessagePkFetchStart ? "message_pk_fetch_start" : this instanceof MessagePkFetchEnd ? "message_pk_fetch_end" : this instanceof SearchResultClick ? "search_result_cell_tapped" : "navigate_to_thread_view";
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(A01());
        sbA0k.append('_');
        sbA0k.append(this.A00);
        sbA0k.append('_');
        sbA0k.append(this.A01);
        return sbA0k.toString();
    }

    public SearchPreLoggingEvent() {
        this(0);
    }
}

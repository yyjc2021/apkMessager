package com.facebook.xapp.messaging.threadpre.events.events.common;

import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.composer.ComposerOnCreateLayoutStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.ThreadSourceDataProcessingStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListAdaptStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListCombineStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnFragmentCreateStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnPause;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecycle.ThreadViewOnResumeStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadviewlifecyclelistener.ThreadViewLifecycleListenerOnFragmentVisibleStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarCreateViewStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutStart;
import p000X.C140056gy;
import p000X.InterfaceC872644c;

/* loaded from: classes4.dex */
public abstract class PRELoggingEvent implements InterfaceC872644c {
    public long A00 = -1;
    public C140056gy A01;
    public final int A02;

    public PRELoggingEvent(int i) {
        this.A02 = i;
    }

    public String A00() {
        return this instanceof MessageListOnFrameDrawn ? "message_list_frame_drawn" : this instanceof MessagesContainerLayoutCreateStart ? "messages_container_layout_create" : this instanceof MessageListCombineStart ? "message_list_combine" : this instanceof MessageListAdaptStart ? "message_list_adapt" : this instanceof MailboxRequestDataStart ? "mailbox_data_request" : this instanceof ComposerOnCreateLayoutStart ? "composer_on_create_layout" : this instanceof ThreadSourceDataProcessingStart ? "thread_source_data_processing" : this instanceof TitleBarOnCreateLayoutStart ? "title_bar_on_create_layout" : this instanceof ThreadViewLifecycleListenerOnFragmentVisibleStart ? "threadview_lifecycle_listener_on_fragment_visible" : this instanceof ThreadViewOnResumeStart ? "threadview_on_resume" : this instanceof ShowThread ? "show_thread" : this instanceof ThreadViewParallelFetchStart ? "threadview_parallel_fetch" : this instanceof TitleBarCreateViewStart ? "title_bar_create_view" : this instanceof ThreadViewLifecycleListenerOnCreateViewStart ? "threadview_lifecycle_listener_on_create_view" : this instanceof ThreadViewOnFragmentCreateStart ? "threadview_on_fragment_create" : this instanceof ThreadViewOnCreateViewStart ? "threadview_on_create_view" : this instanceof MessagesContainerCreateViewStart ? "messages_container_create_view" : this instanceof MessageListDataFetchStart ? ((MessageListDataFetchStart) this).A00 : this instanceof ComposerCreateViewStart ? "composer_create_view" : this instanceof ThreadViewOnPause ? "threadview_on_pause" : ((this instanceof MessageListOnDataRendered) || (this instanceof MessageListOnDataRenderStart)) ? "message_list_on_data_render" : "thread_item_on_click";
    }

    public String A01() {
        if (this instanceof PRELoggingStartEvent) {
            return "_start";
        }
        if (this instanceof MessageListOnFrameDrawn) {
            return "";
        }
        boolean z = this instanceof ShowThread;
        return "";
    }
}

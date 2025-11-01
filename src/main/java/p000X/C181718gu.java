package p000X;

import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181718gu {
    public final C0X0 A00;
    public final PlatformRefParams A01;
    public final MessagesCollection A02;
    public final ThreadKey A03;
    public final ThreadSummary A04;
    public final NavigationTrigger A05;
    public final MigColorScheme A06;
    public final String A07;

    public C181718gu(C0X0 c0x0, PlatformRefParams platformRefParams, MessagesCollection messagesCollection, ThreadKey threadKey, ThreadSummary threadSummary, NavigationTrigger navigationTrigger, MigColorScheme migColorScheme, String str) {
        this.A03 = threadKey;
        this.A04 = threadSummary;
        this.A02 = messagesCollection;
        this.A05 = navigationTrigger;
        this.A01 = platformRefParams;
        this.A06 = migColorScheme;
        this.A07 = str;
        this.A00 = c0x0;
    }
}

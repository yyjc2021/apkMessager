package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.8rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187338rb implements DefaultLifecycleObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f491$t;
    public final Object A00;

    public C187338rb(Object obj, int i) {
        this.f491$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        switch (this.f491$t) {
            case 0:
                C144576p3 c144576p3 = (C144576p3) this.A00;
                C112095Na c112095Na = (C112095Na) AbstractC29061Hl.A06(c144576p3.A07, 68019);
                MailboxThreadSourceKey mailboxThreadSourceKey = c144576p3.A0G;
                synchronized (c112095Na) {
                    c112095Na.A05.remove(mailboxThreadSourceKey);
                }
                return;
            case 1:
                return;
            default:
                ((InterfaceC164817mo) this.A00).destroy();
                return;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        if (1 - this.f491$t == 0) {
            C185578o2 c185578o2 = (C185578o2) this.A00;
            if (c185578o2.A06) {
                return;
            }
            C78333kU.A00.A03("RtcNotificationController", "onPause in lifecycle observer; update to high priority notification");
            c185578o2.A06 = true;
            c185578o2.A0E.A00 = true;
            AbstractC186988qx abstractC186988qx = c185578o2.A02;
            if (abstractC186988qx != null) {
                C185578o2.A01(abstractC186988qx, c185578o2, false, true);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        if (1 - this.f491$t == 0) {
            C185578o2 c185578o2 = (C185578o2) this.A00;
            if (c185578o2.A06) {
                C78333kU.A00.A03("RtcNotificationController", "onResume in lifecycle observer; update to low priority notification");
                c185578o2.A06 = false;
                c185578o2.A0E.A00 = false;
                AbstractC186988qx abstractC186988qx = c185578o2.A02;
                if (abstractC186988qx != null) {
                    C185578o2.A01(abstractC186988qx, c185578o2, false, true);
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}

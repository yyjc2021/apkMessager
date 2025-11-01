package p000X;

import androidx.lifecycle.Observer;
import com.facebook.messaging.communitymessaging.plugins.threadview.pinnedmessagescountsecondarydata.PinnedMessagesCountSecondaryDataImplementation;
import com.facebook.messaging.events.plugins.threadview.eventssecondarydata.EventsSecondaryData;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import redex.C$StoreFenceHelper;

/* renamed from: X.A8d */
/* loaded from: classes5.dex */
public final class C21096A8d implements Observer {

    /* renamed from: $t */
    public final int f745$t;
    public final Object A00;

    @NeverInline
    public C21096A8d(Object obj, int i) {
        this.f745$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        switch (this.f745$t) {
            case 0:
                BTQ btq = (BTQ) obj;
                C24750yX.A0G(btq, 0);
                if (btq.A02 == C0RG.A0C) {
                    C180548eO c180548eO = ((PinnedMessagesCountSecondaryDataImplementation) this.A00).A02;
                    int size = ((AbstractCollection) btq.A00).size();
                    C177658Wf c177658Wf = new C177658Wf();
                    c177658Wf.A00 = size;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c180548eO.A01(C177658Wf.class, c177658Wf);
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(obj, 0);
                ((EventsSecondaryData) this.A00).A04.A03(obj, "eventsSecondaryData");
                break;
            default:
                C24750yX.A0G(obj, 0);
                ((C2JG) this.A00).A03(obj);
                break;
        }
    }
}

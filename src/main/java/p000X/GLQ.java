package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class GLQ {
    public long A00;
    public EnumC32520FNw A01;
    public C273418w A02;
    public FNA A03;
    public EnumC32502FMu A04;

    public static void A00(C0Ma c0Ma, GLQ glq) {
        c0Ma.A0C("entry_point", glq.A03.name());
        c0Ma.A0C(Property.SYMBOL_Z_ORDER_SOURCE, glq.A04.name());
        c0Ma.A0B("thread_id", Long.valueOf(glq.A00));
        c0Ma.A0C("source_type", glq.A01.name());
        c0Ma.Beo();
    }

    public static final void A01(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0a(threadKey)) {
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), null, C18O.A0g(threadKey), null, AbstractC76793hO.A00(147), "chat_open_member_block_banner", "thread_open", "channel_list", null, null));
        }
    }

    public final void A02() {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A02), C18M.A00(1523)), 85);
        if (C0JZ.A00(c56332fOA0I)) {
            A00(c56332fOA0I, this);
        }
    }

    public final void A03() {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A02), C18M.A00(1527)), 89);
        if (C0JZ.A00(c56332fOA0I)) {
            A00(c56332fOA0I, this);
        }
    }

    public final void A04() {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A02), C18M.A00(1522)), 84);
        if (C0JZ.A00(c56332fOA0I)) {
            A00(c56332fOA0I, this);
        }
    }

    public final void A05() {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A02), C18M.A00(1524)), 87);
        if (C0JZ.A00(c56332fOA0I)) {
            A00(c56332fOA0I, this);
        }
    }
}

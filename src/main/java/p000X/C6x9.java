package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.SetMessageReplySummaryEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6x9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6x9 implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;

    public static InterfaceC21900AcK A00(InterfaceC1518978u interfaceC1518978u, Class cls) {
        return interfaceC1518978u.AWb(AbstractC069308o.A00(new C08O(cls)));
    }

    public static final void A01(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, SetMessageReplySummaryEvent setMessageReplySummaryEvent) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0H(setMessageReplySummaryEvent, 1, interfaceC1518978u);
        InterfaceC164647mX interfaceC164647mX = setMessageReplySummaryEvent.A00;
        C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C69M.A00);
        boolean z = false;
        if (c186248pg != null && c186248pg.A00) {
            z = true;
        }
        C87V c87v = null;
        InterfaceC164647mX interfaceC164647mX2 = null;
        if (!z) {
            c87v = new C87V();
            c87v.A00 = interfaceC164647mX;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC164647mX2 = interfaceC164647mX;
        }
        interfaceC1518978u.Cvj(new C1509170k(c87v, interfaceC164647mX2, null, null, true, z));
        if (z) {
            return;
        }
        C70I c70i = (C70I) A00(interfaceC1518978u, C70I.class);
        if (c70i == null || !c70i.A00) {
            C70D c70d = (C70D) A00(interfaceC1518978u, C70D.class);
            if (c70d == null || !c70d.A03) {
                C70F c70f = (C70F) A00(interfaceC1518978u, C70F.class);
                if (c70f == null || !c70f.A06) {
                    C70E c70e = (C70E) A00(interfaceC1518978u, C70E.class);
                    if (c70e == null || !c70e.A00) {
                        C70H c70h = (C70H) A00(interfaceC1518978u, C70H.class);
                        if (c70h == null || !c70h.A05) {
                            C1509770r c1509770r = (C1509770r) A00(interfaceC1518978u, C1509770r.class);
                            if (c1509770r == null || !c1509770r.A01) {
                                AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class, ClearMessageReplySummaryEvent.class, SetMessageReplySummaryEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MessageReplySummaryPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof SetMessageReplySummaryEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            A01(interfaceC1518978u, c137236bs, (SetMessageReplySummaryEvent) composerEvent);
        } else if ((composerEvent instanceof ClearMessageReplySummaryEvent) || (composerEvent instanceof MessageSentEvent)) {
            if (!this.A01) {
                this.A01 = true;
            }
            C24750yX.A0G(interfaceC1518978u, 0);
            interfaceC1518978u.Cvj(new C1509170k(null, null, null, null, false, false));
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}

package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.731, reason: invalid class name */
/* loaded from: classes4.dex */
public class AnonymousClass731 {
    public final C273418w A00 = C273318u.A00(68582);
    public final Set A01 = AbstractC23750vr.A06("xma_external_link", "xma_web_url", "xma_open_native");

    private final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
            if ((interfaceC1519178w instanceof C130906Du) && this.A01.contains(((C130906Du) interfaceC1519178w).A06)) {
                return true;
            }
            Iterator it = c113955Wf.A0G.iterator();
            while (it.hasNext()) {
                InterfaceC1519178w interfaceC1519178w2 = (InterfaceC1519178w) ((C186418px) it.next()).A00;
                if ((interfaceC1519178w2 instanceof C130906Du) && this.A01.contains(((C130906Du) interfaceC1519178w2).A06)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(InterfaceC164647mX interfaceC164647mX, int i) {
        C142666lp c142666lp;
        ImmutableMultimap immutableMultimap;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!((AbstractC187088rA) interfaceC164647mX).A0F && i <= 0) {
            MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
            if (messageReactionsCount != null) {
                boolean z = messageReactionsCount.A00 > 0;
                C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
                boolean zIsEmpty = (c6ep == null || (immutableMultimap = c6ep.A00) == null) ? true : immutableMultimap.isEmpty();
                if (z || !zIsEmpty || (((interfaceC164647mX instanceof C79K) && ((C79K) interfaceC164647mX).A00 != null) || ((c142666lp = (C142666lp) interfaceC164647mX.B09(C130086Ah.A00)) != null && c142666lp.A00))) {
                    return false;
                }
                if ((interfaceC164647mX instanceof C113955Wf) && A00(interfaceC164647mX)) {
                    this.A00.A00.get();
                    if (!C189338vy.A00()) {
                    }
                    return true;
                }
                if (((interfaceC164647mX instanceof C5W2) && !((C5W2) interfaceC164647mX).A04) || (interfaceC164647mX instanceof C5Wd) || (interfaceC164647mX instanceof C5WZ) || (interfaceC164647mX instanceof C6BT) || (interfaceC164647mX instanceof C113945We) || (((interfaceC164647mX instanceof C113935Wc) && !AbstractC189818ws.A00(((C113935Wc) interfaceC164647mX).A03)) || (interfaceC164647mX instanceof C6EA) || A00(interfaceC164647mX))) {
                    return true;
                }
            }
        }
        return false;
    }
}

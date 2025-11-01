package p000X;

import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.MXm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46945MXm {
    public C48304Myx A00;
    public C60842pM A01;
    public String A02;
    public Executor A03;
    public volatile C47487Miw A04;

    public void A00() {
        C47487Miw c47487MiwA00;
        Exception exc;
        if (this.A04 == null) {
            C48304Myx c48304Myx = this.A00;
            String str = this.A02;
            if (c48304Myx.A00(str) == null) {
                C60842pM c60842pM = this.A01;
                synchronized (c48304Myx) {
                    c47487MiwA00 = c48304Myx.A00(str);
                    if (c47487MiwA00 == null) {
                        if (c48304Myx.A01.containsKey(str)) {
                            throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Can not load module ", str, ", download still pending."));
                        }
                        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(new C2pS(c60842pM, EnumC60882pR.A05), str);
                        try {
                            AnonymousClass517.A00(c60942pYA0N);
                            if (c60942pYA0N.A09() && c60942pYA0N.A04() != null && AbstractC44810L6p.A0U(c60942pYA0N).A04) {
                                c47487MiwA00 = C47487Miw.A00;
                                Map map = c48304Myx.A00;
                                MQE mqe = new MQE();
                                mqe.A00 = c47487MiwA00;
                                mqe.A01 = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                map.put(str, mqe);
                            }
                        } catch (InterruptedException unused) {
                        }
                        MQE mqe2 = (MQE) c48304Myx.A00.get(str);
                        if (mqe2 != null && (exc = mqe2.A01) != null) {
                            throw C18N.A0r(AbstractC10760Rg.A0k("Can not load module ", str, ", download failed before."), exc);
                        }
                        Exception excA03 = c60942pYA0N.A03();
                        if (mqe2 != null) {
                            throw C18N.A0r(AbstractC10760Rg.A0Z("Could not load module ", str), excA03);
                        }
                        throw C18N.A0r(AbstractC10760Rg.A0k("Could not load module ", str, ", download was never requested."), excA03);
                    }
                }
                synchronized (this) {
                    if (this.A04 == null) {
                        this.A04 = c47487MiwA00;
                    }
                }
            }
        }
    }
}

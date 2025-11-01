package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.O0m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49834O0m implements InterfaceC75983eJ {
    public final /* synthetic */ C48304Myx A00;
    public final /* synthetic */ OW9 A01;
    public final /* synthetic */ String A02;

    public C49834O0m(C48304Myx c48304Myx, OW9 ow9, String str) {
        this.A00 = c48304Myx;
        this.A02 = str;
        this.A01 = ow9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r6 == null) goto L10;
     */
    @Override // p000X.InterfaceC75983eJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bwb(C60942pY c60942pY) {
        Exception excA0T;
        C48304Myx c48304Myx = this.A00;
        String str = this.A02;
        OW9 ow9 = this.A01;
        synchronized (c48304Myx) {
            c48304Myx.A01.remove(str);
            C47487Miw c47487MiwA00 = c48304Myx.A00(str);
            if (c47487MiwA00 != null) {
                ow9.onSuccess(c47487MiwA00);
            } else if (c60942pY.A09()) {
                C60962pa c60962paA0U = AbstractC44810L6p.A0U(c60942pY);
                if (c60962paA0U == null) {
                    excA0T = AnonymousClass001.A0T(AbstractC10760Rg.A0k("donwload failed for", str, ". Received null download result"));
                } else {
                    if (!c60962paA0U.A04) {
                        excA0T = AnonymousClass001.A0T(AbstractC10760Rg.A0H(c60962paA0U.A00, "donwload failed for", str, ". Download result code: "));
                    }
                    c47487MiwA00 = new C47487Miw();
                    Map map = c48304Myx.A00;
                    MQE mqe = new MQE();
                    mqe.A00 = c47487MiwA00;
                    mqe.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(str, mqe);
                    ow9.onSuccess(c47487MiwA00);
                }
                Map map2 = c48304Myx.A00;
                MQE mqe2 = new MQE();
                mqe2.A01 = excA0T;
                mqe2.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map2.put(str, mqe2);
                ow9.C4f(excA0T, c60942pY.A04() != null ? AbstractC44810L6p.A0U(c60942pY).A03 : true);
            } else {
                excA0T = c60942pY.A03();
            }
        }
    }
}

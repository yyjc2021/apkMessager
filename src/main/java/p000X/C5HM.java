package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.5HM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5HM implements U8X {
    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        TL3 tl3 = ((C58412TDu) obj).A03;
        if (tl3 != null && tl3.A02) {
            Iterator it = tl3.A00.A00().iterator();
            while (it.hasNext()) {
                TG0 tg0 = (TG0) it.next();
                String str = tg0.A02;
                HashMap map = tl3.A01.A00;
                if (!((TF0) map.get(str)).A02 && !((TF0) map.get(str)).A01) {
                    return tg0;
                }
            }
        }
        return null;
    }
}

package p000X;

import android.graphics.Rect;
import java.util.Iterator;

/* renamed from: X.Trz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59543Trz implements InterfaceC44382Kvk {
    public final /* synthetic */ SKE A00;

    public C59543Trz(SKE ske) {
        this.A00 = ske;
    }

    @Override // p000X.InterfaceC44382Kvk
    public final void Aex(Rect rect) {
        C24750yX.A0G(rect, 0);
        SKE ske = this.A00;
        if (ske.A03()) {
            Iterator it = ske.A0E.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("getScrollAwayDistance");
            }
        }
        rect.setEmpty();
    }
}

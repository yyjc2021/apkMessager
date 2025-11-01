package p000X;

import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K7U implements InterfaceC163527kb {
    public C0Js A00;
    public AbstractC37853Hys A01;
    public IEC A02;
    public C111745Lr A03;
    public C54Z A04;
    public C2FD A05;
    public List A06;
    public boolean A07;

    @Override // p000X.InterfaceC163527kb
    public void Bmk(C54Z c54z, Integer num) {
        List list;
        HWS hws;
        HWU hwu;
        C24750yX.A0G(num, 0);
        if (!this.A07 || (list = this.A06) == null || list.isEmpty()) {
            return;
        }
        if (num == C0RG.A0N && (hws = ((K5N) this.A01).A04) != null && (hwu = hws.A05) != null) {
            Rect bounds = hwu.getBounds();
            bounds.width();
            bounds.height();
        }
        C111815Ly c111815LyA00 = c54z.A00();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C8s(c111815LyA00, num);
        }
    }

    @Override // p000X.InterfaceC163527kb
    public void Bmp(C54Z c54z, Integer num) {
        List list;
        if (!this.A07 || (list = this.A06) == null || list.isEmpty()) {
            return;
        }
        C111815Ly c111815LyA00 = c54z.A00();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            ((InterfaceC44428KwW) it.next()).C90(c111815LyA00, num);
        }
    }
}

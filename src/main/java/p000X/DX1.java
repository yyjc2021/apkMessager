package p000X;

import com.facebook.messaging.msys.thread.composer.plugin.businesstools.event.ActivateBusinessToolsRowSelectorEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* loaded from: classes6.dex */
public final class DX1 implements InterfaceC162977jh {
    public C0K4 A00;
    public boolean A01;

    @Override // p000X.InterfaceC162977jh
    public List CjW(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        C72O c72o;
        C72O c72oAfT = ((C72E) this.A00.getValue()).A00.A00.AfT();
        C72O c72oA00 = C72R.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70F.class), new C2ZU(EnumC34131dQ.A5e), ((C70F) interfaceC1518978u.AW9(C70F.class)).A06);
        C72O c72oA002 = C72T.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70K.class), new C2ZU(EnumC34131dQ.A55), ((C70K) interfaceC1518978u.AW9(C70K.class)).A05, true);
        if (this.A01) {
            c72o = new C72O(null, ActivateBusinessToolsRowSelectorEvent.A00, null, null, new C2ZU(EnumC34131dQ.A1I), 2132020543, -1, ((C72X) interfaceC1518978u.AW9(C72X.class)).A02);
        } else {
            c72o = null;
        }
        return AbstractC93734aB.A1E(new C72O[]{c72oAfT, c72oA00, c72oA002, c72o});
    }
}

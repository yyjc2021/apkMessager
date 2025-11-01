package p000X;

import com.facebook.xapp.messaging.message.multiselect.event.DeleteBulkDeleteMessageEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KI0 implements InterfaceC60126U9q {
    public final /* synthetic */ J7j A00;

    public KI0(J7j j7j) {
        this.A00 = j7j;
    }

    @Override // p000X.InterfaceC60126U9q
    public void Bzs(Exception exc) {
    }

    @Override // p000X.InterfaceC60126U9q
    public void Bzt() {
        J7j j7j = this.A00;
        C4H5 c4h5 = j7j.A06;
        List listA07 = C24750yX.A07(j7j.A08);
        DeleteBulkDeleteMessageEvent deleteBulkDeleteMessageEvent = new DeleteBulkDeleteMessageEvent();
        deleteBulkDeleteMessageEvent.A00 = listA07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(deleteBulkDeleteMessageEvent);
        AbstractC165617oR.A1T(ECH.A0e(j7j.A04), j7j.A09 ? 2132025758 : 2132025974);
    }
}

package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickersResult;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.EFo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30261EFo extends AbstractC45222La6 {
    public final /* synthetic */ C4LH A00;

    public C30261EFo(C4LH c4lh) {
        this.A00 = c4lh;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C4GG c4ggA0e = C18N.A0e(((FetchStickersResult) ECH.A0B(obj).A09()).A00);
        while (c4ggA0e.hasNext()) {
            Sticker sticker = (Sticker) c4ggA0e.next();
            C4LH c4lh = this.A00;
            String str = sticker.A0D;
            List listAWR = c4lh.AWR(str);
            if (listAWR != null) {
                Iterator it = listAWR.iterator();
                while (it.hasNext()) {
                    ((AbstractC62992t9) it.next()).set(sticker);
                }
            }
            c4lh.CoB(str);
        }
        C4LH c4lh2 = this.A00;
        if (!c4lh2.isEmpty()) {
            C18960nH.A0C(C143066mV.class, "did not receive results for stickers: %s", c4lh2.keySet());
        }
        Iterator it2 = c4lh2.values().iterator();
        while (it2.hasNext()) {
            ((AbstractC62992t9) it2.next()).setException(AnonymousClass001.A0T("Failed to fetch sticker"));
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        C18960nH.A05(C143066mV.class, "Error fetching stickers", serviceException);
        Iterator it = this.A00.values().iterator();
        while (it.hasNext()) {
            ((AbstractC62992t9) it.next()).setException(AnonymousClass001.A0T("Failed to fetch sticker"));
        }
    }
}

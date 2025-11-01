package p000X;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;

/* renamed from: X.KHs */
/* loaded from: classes8.dex */
public final class C42700KHs implements InterfaceC30059E6w {
    public Sticker A00;
    public MessengerExternalMediaResource A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42700KHs) {
                C42700KHs c42700KHs = (C42700KHs) obj;
                if (!C24750yX.areEqual(this.A01, c42700KHs.A01) || !C24750yX.areEqual(this.A00, c42700KHs.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A03(this.A01));
    }
}

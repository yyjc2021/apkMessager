package p000X;

import android.os.Bundle;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sn */
/* loaded from: classes5.dex */
public final class C187918sn implements InterfaceC11980Wo {

    /* renamed from: $t */
    public final int f542$t;
    public final Object A00;

    public C187918sn(Object obj, int i) {
        this.f542$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) {
        switch (this.f542$t) {
            case 0:
                C24750yX.A0G(bundle, 1);
                AbstractC165617oR.A1Z((Function1) this.A00, bundle.getBoolean(AbstractC22351AkC.A00(544)));
                break;
            case 1:
                C8G2.A05((C8G2) this.A00, 300000L);
                break;
            case 2:
                C8G2.A04((C8G2) this.A00);
                break;
            case 3:
                C8G2 c8g2 = (C8G2) this.A00;
                C8G2.A02(c8g2);
                C8G2.A03(c8g2);
                break;
            case 4:
                InterfaceC22020AeI interfaceC22020AeI = ((C8G2) this.A00).A0L;
                if (interfaceC22020AeI != null) {
                    interfaceC22020AeI.Bsh();
                    break;
                }
                break;
            default:
                C24750yX.A0G(bundle, 1);
                Sticker sticker = (Sticker) AbstractC08260Ek.A01(Sticker.CREATOR, bundle.getParcelable(AbstractC22351AkC.A00(719)), Sticker.class);
                if (sticker != null) {
                    ((C168257tv) this.A00).A00.ARf(new GeneratedStickerSendEvent(sticker));
                    break;
                }
                break;
        }
    }
}

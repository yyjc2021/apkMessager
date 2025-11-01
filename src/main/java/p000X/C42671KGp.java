package p000X;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;

/* renamed from: X.KGp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42671KGp implements HOP {

    /* renamed from: $t */
    public final int f2419$t;
    public final Object A00;

    public C42671KGp(Object obj, int i) {
        this.f2419$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOP
    public void C7b(Sticker sticker, String str, int i, boolean z) {
        InterfaceC44608KzS interfaceC44608KzS;
        C5VY c5vy;
        switch (this.f2419$t) {
            case 0:
                ((C21380AKg) this.A00).A03.ARf(new GeneratedStickerSendEvent(sticker));
                return;
            case 1:
                AbstractC93754aD.A1K(sticker, str);
                interfaceC44608KzS = ((C39058IfU) this.A00).A07;
                if (interfaceC44608KzS == null) {
                    return;
                }
                break;
            case 2:
                interfaceC44608KzS = ((C42676KGu) this.A00).A00.A06;
                break;
            default:
                AbstractC93754aD.A1K(sticker, str);
                interfaceC44608KzS = ((C39196Iiu) this.A00).A0I;
                if (interfaceC44608KzS != null) {
                    c5vy = C5VY.A0R;
                    interfaceC44608KzS.CWn(sticker, c5vy, Boolean.valueOf(z), str, null, i);
                }
                return;
        }
        c5vy = C5VY.A08;
        interfaceC44608KzS.CWn(sticker, c5vy, Boolean.valueOf(z), str, null, i);
    }
}

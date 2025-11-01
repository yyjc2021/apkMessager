package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KI6 implements HOY {

    /* renamed from: $t */
    public final int f2427$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public KI6(int i, Object obj, Object obj2, Object obj3) {
        this.f2427$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.HOY
    public final void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        if (this.f2427$t != 0) {
            C24750yX.A0G(sticker, 0);
            COR cor = (COR) this.A00;
            C4H5 c4h5 = (C4H5) this.A01;
            InterfaceC30135E9v interfaceC30135E9v = (InterfaceC30135E9v) this.A02;
            SuggestedStickerClickEvent suggestedStickerClickEvent = new SuggestedStickerClickEvent();
            suggestedStickerClickEvent.A00 = sticker;
            suggestedStickerClickEvent.A01 = cor;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(suggestedStickerClickEvent);
            if (interfaceC30135E9v != null) {
                interfaceC30135E9v.AGj();
                return;
            }
            return;
        }
        C40735JQe c40735JQe = (C40735JQe) this.A00;
        C46R c46r = (C46R) this.A01;
        Sticker sticker2 = (Sticker) this.A02;
        int iA03 = c46r.A00.A03();
        if (iA03 >= 0) {
            C37529HsO c37529HsO = c40735JQe.A01;
            CallerContext callerContext = C37529HsO.A0a;
            C40865JVr c40865JVr = c37529HsO.A09;
            if (c40865JVr != null) {
                c40865JVr.A00(sticker2, iA03);
            }
        }
    }
}

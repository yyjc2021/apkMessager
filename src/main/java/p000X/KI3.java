package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import java.util.List;

/* loaded from: classes8.dex */
public final class KI3 implements HOY {
    public final /* synthetic */ GeneratedStickerSearchFragment A00;

    public KI3(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        this.A00 = generatedStickerSearchFragment;
    }

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        String str;
        C24750yX.A0G(sticker, 0);
        AbstractC22363AkO.A1U(context, view, c0x0, interfaceC22548AnS);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
        if (stickerGridView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA0U = stickerGridView.A0U(sticker.A0D);
        if (iA0U >= 0) {
            C273418w.A0G(generatedStickerSearchFragment.A0T);
            if (generatedStickerSearchFragment.A01 == null) {
                str = "fbUserSession";
            } else {
                if (generatedStickerSearchFragment.A0K != null) {
                    ((C208809w7) C273418w.A0D(generatedStickerSearchFragment.A0R)).A00(sticker);
                    StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
                    if (stickerGridView2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C37489Hrk c37489Hrk = stickerGridView2.A05;
                    if (c37489Hrk == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    List list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
                    C24750yX.A0C(list);
                    if (iA0U < list.size()) {
                        ((C40884JWn) list.get(iA0U)).A02 = false;
                        c37489Hrk.A08(iA0U);
                        return;
                    }
                    return;
                }
                str = "promptSessionId";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}

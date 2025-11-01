package p000X;

import com.facebook.stickers.model.StickerPack;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.6mw */
/* loaded from: classes4.dex */
public final class C143326mw implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetDownloadedStickerPacksMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        List list = (List) obj;
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        for (int i = 0; i < list.size(); i++) {
            c77173i9.A0i(((StickerPack) list.get(i)).A0B);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("pack_ids", c77173i9.toString()));
        return new C864740u(C0RG.A01, C18M.A00(2112), "POST", "me/sticker_tray_packs", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}

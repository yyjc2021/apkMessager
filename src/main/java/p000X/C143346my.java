package p000X;

import com.facebook.stickers.model.StickerPack;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.6my */
/* loaded from: classes4.dex */
public final class C143346my implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AddStickerPackMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("pack_id", ((StickerPack) obj).A0B));
        return new C864740u(C0RG.A01, "addStickerPack", "POST", "me/stickerpacks", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}

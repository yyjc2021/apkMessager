package p000X;

import com.facebook.xapp.messaging.composer.sticker.event.UpdateStickerTabData;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VQ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VQ {
    public static final UpdateStickerTabData A00(Integer num, Object obj, String str) {
        AbstractC93754aD.A1K(str, num);
        UpdateStickerTabData updateStickerTabData = new UpdateStickerTabData();
        updateStickerTabData.A02 = str;
        updateStickerTabData.A01 = obj;
        updateStickerTabData.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return updateStickerTabData;
    }
}

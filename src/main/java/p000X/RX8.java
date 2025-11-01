package p000X;

import com.facebook.stickers.model.StickerTag;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX8 implements Comparator {
    public static final RX8 A00 = new RX8();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return ((StickerTag) obj).A00 - ((StickerTag) obj2).A00;
    }
}

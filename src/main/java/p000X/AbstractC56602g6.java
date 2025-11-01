package p000X;

import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.2g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC56602g6 {
    public static final MontageStickerOverlayBounds A00(C86273zy c86273zy, int i) {
        return new MontageStickerOverlayBounds(c86273zy.mResultSet.getDouble(i, 3), c86273zy.mResultSet.getDouble(i, 4), c86273zy.mResultSet.getDouble(i, 5), c86273zy.mResultSet.getDouble(i, 6), c86273zy.mResultSet.getDouble(i, 7));
    }

    public static final String A01(int i) {
        String str = String.format(Locale.US, "%08X", Arrays.copyOf(new Object[]{Integer.valueOf(((i & 255) << 24) | ((i >> 8) & 16777215))}, 1));
        C24750yX.A0C(str);
        return str;
    }
}

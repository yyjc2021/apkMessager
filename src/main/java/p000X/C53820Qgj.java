package p000X;

import com.facebook.inspiration.model.movableoverlay.InspirationStickerParams;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Qgj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53820Qgj {
    public static final /* synthetic */ C53820Qgj A00 = new C53820Qgj();

    public static final boolean A00(InspirationEditingData inspirationEditingData) {
        ImmutableList immutableList = inspirationEditingData.A0U;
        C24750yX.A0C(immutableList);
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            InspirationStickerParams inspirationStickerParamsA0P = AbstractC50866Og1.A0P(it);
            if ((inspirationStickerParamsA0P != null ? inspirationStickerParamsA0P.A01() : null) == PhX.A13) {
                return true;
            }
        }
        return false;
    }
}

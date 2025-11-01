package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* renamed from: X.Qjd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53947Qjd {
    public static final Rect A00(PersistableRect persistableRect) {
        return new Rect((int) persistableRect.A01, (int) persistableRect.A03, (int) persistableRect.A02, (int) persistableRect.A00);
    }

    public static final RectF A01(PersistableRect persistableRect) {
        C24750yX.A0G(persistableRect, 0);
        return new RectF(persistableRect.A01, persistableRect.A03, persistableRect.A02, persistableRect.A00);
    }

    public static final PersistableRect A02(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        float f = rectF.left;
        float f2 = rectF.top;
        return new PersistableRect(rectF.bottom, f, rectF.right, f2);
    }

    public static final boolean A03(PersistableRect persistableRect) {
        return persistableRect.A01 == 0.0f && persistableRect.A02 == 0.0f && persistableRect.A03 == 0.0f && persistableRect.A00 == 0.0f;
    }
}

package p000X;

import android.content.Context;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203109kD {
    public static final void A00(Context context, C8HY c8hy, C8HU c8hu, EffectItem effectItem) {
        EffectItem effectItem2 = c8hu.A05;
        if (effectItem2 != null && effectItem2.A01() == effectItem.A01()) {
            effectItem = C92Q.A04.A01();
        }
        C186998qy c186998qyA00 = C186998qy.A00(effectItem);
        c186998qyA00.A02 = C0RG.A0C;
        c8hy.A01(context, new A26(c186998qyA00));
    }
}

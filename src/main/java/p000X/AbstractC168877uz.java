package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.base.Optional;

/* renamed from: X.7uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC168877uz {
    public static final Drawable A00(Context context) {
        return A01(context, Integer.valueOf(R.attr.selectableItemBackground));
    }

    public static final Drawable A01(Context context, Integer num) {
        Object objMo10or = Optional.fromNullable(num != null ? context.getDrawable(C0DE.A03(context, num.intValue(), C01903.attachments_emoji_selector)) : null).mo10or(context.getDrawable(C01903.attachments_emoji_selector));
        C24750yX.A0C(objMo10or);
        return (Drawable) objMo10or;
    }
}

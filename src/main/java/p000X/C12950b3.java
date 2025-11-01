package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.0b3 */
/* loaded from: classes.dex */
public final class C12950b3 {
    public C09370Kj A00;
    public AbstractC12480a8 A01;

    public final Uri A00(Context context) {
        C24750yX.A0G(context, 0);
        AbstractC12480a8 abstractC12480a8 = this.A01;
        Uri uriBuild = C12190Xj.A01(context).A06(this.A00).buildUpon().appendQueryParameter(MDp.__redex_internal_original_name, String.valueOf(abstractC12480a8.A00.intValue())).build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }

    public final Uri A01(Context context, Intent intent, boolean z) {
        C24750yX.A0G(context, 0);
        Uri uriA00 = A00(context);
        AbstractC12120Xc.A01(intent, new Uri[]{uriA00}, z);
        return uriA00;
    }
}

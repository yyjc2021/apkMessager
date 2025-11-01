package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;

/* renamed from: X.Hey, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36889Hey extends AbstractC22836AsU {
    public C36889Hey(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new C36883Hes(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        ImageView imageView = (ImageView) view;
        C24750yX.A0G(imageView, 0);
        C18P.A1I(c118825ig, htz);
        HTZ htzA08 = htz.A08();
        if (htzA08 == null) {
            return null;
        }
        imageView.setColorFilter(AbstractC36660Hb9.A00(c118825ig, htzA08, 0));
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        ImageView imageView = (ImageView) view;
        C24750yX.A0G(imageView, 0);
        imageView.clearColorFilter();
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new C36883Hes(context);
    }
}

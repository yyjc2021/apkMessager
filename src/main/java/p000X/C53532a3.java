package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import com.facebook.inject.FbInjector;

/* renamed from: X.2a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53532a3 {
    public final Context A00;

    public C53532a3() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public final Drawable A00(int i) throws Resources.NotFoundException {
        boolean zA01 = A01();
        Context context = this.A00;
        if (!zA01) {
            Drawable drawable = context.getResources().getDrawable(i);
            C24750yX.A0F(drawable);
            return drawable;
        }
        C24750yX.A0B(context);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource != null) {
            return new C37051Hhk(context.getResources(), bitmapDecodeResource);
        }
        throw new Resources.NotFoundException(AbstractC10760Rg.A0Z("0x", Integer.toHexString(i)));
    }

    public final boolean A01() {
        Context context = this.A00;
        C24750yX.A0B(context);
        return AbstractC49292Ff.A00(context);
    }
}

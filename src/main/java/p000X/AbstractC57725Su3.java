package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* renamed from: X.Su3 */
/* loaded from: classes11.dex */
public abstract class AbstractC57725Su3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final THC A00(InterfaceC10960Sg interfaceC10960Sg, int i, int i2) {
        S6i s6i;
        int i3;
        int i4;
        Object obj;
        Object obj2;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
        UA1 ua1 = (UA1) TUZ.A04(c11000Sk, T8K.A00);
        interfaceC10960Sg.DCf(154842826);
        C11000Sk.A0p(c11000Sk, false);
        boolean zAEg = interfaceC10960Sg.AEg(ua1) | ((((i2 & 14) ^ 6) > 4 && interfaceC10960Sg.AEe(i)) || (i2 & 6) == 4);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (!zAEg) {
            obj2 = objA0G;
            if (objA0G == C10950Sf.A00) {
                Drawable drawableAPt = ua1.APt(context, i);
                if (drawableAPt == null) {
                    obj = C56434S6h.A00;
                } else if (drawableAPt instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawableAPt).getBitmap();
                    C24750yX.A0C(bitmap);
                    C58655TaS c58655TaS = new C58655TaS();
                    c58655TaS.A00 = bitmap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bitmap.prepareToDraw();
                    long height = (c58655TaS.A00.getHeight() & KeyPairVersion.UINT32MAX) | (c58655TaS.A00.getWidth() << 32);
                    C56432S6f c56432S6f = new C56432S6f();
                    c56432S6f.A05 = c58655TaS;
                    c56432S6f.A03 = height;
                    c56432S6f.A01 = 1;
                    if (((int) (0 >> 32)) < 0 || (i3 = (int) (height >> 32)) < 0 || (i4 = (int) (height & KeyPairVersion.UINT32MAX)) < 0 || i3 > c58655TaS.A00.getWidth() || i4 > c58655TaS.A00.getHeight()) {
                        throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
                    }
                    c56432S6f.A02 = height;
                    c56432S6f.A00 = 1.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    obj = c56432S6f;
                } else {
                    if (drawableAPt instanceof ColorDrawable) {
                        long jA0I = AbstractC56224RyX.A0I(((ColorDrawable) drawableAPt).getColor());
                        long j = TVs.A01;
                        C56431S6e c56431S6e = new C56431S6e();
                        c56431S6e.A01 = jA0I;
                        c56431S6e.A00 = 1.0f;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s6i = c56431S6e;
                    } else {
                        Drawable drawableMutate = drawableAPt.mutate();
                        C24750yX.A0C(drawableMutate);
                        s6i = new S6i(drawableMutate);
                    }
                    obj = s6i;
                }
                C11000Sk.A0n(c11000Sk, obj);
                obj2 = obj;
            }
        }
        return (THC) obj2;
    }
}

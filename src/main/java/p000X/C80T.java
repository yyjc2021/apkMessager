package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.80T */
/* loaded from: classes5.dex */
public abstract class C80T {
    public static /* synthetic */ C80V A00(Drawable drawable, ImageView.ScaleType scaleType, FbUserSession fbUserSession, C41681s6 c41681s6, C89744Gn c89744Gn, C29X c29x, InterfaceC30163EAx interfaceC30163EAx, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        C29X c29xA00 = c29x;
        final InterfaceC30163EAx interfaceC30163EAx2 = interfaceC30163EAx;
        boolean z9 = z8;
        boolean z10 = z7;
        boolean z11 = z5;
        if ((i3 & 512) != 0) {
            z11 = false;
        }
        if ((i3 & 1024) != 0) {
            z6 = false;
        }
        if ((i3 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            z10 = false;
        }
        if ((i3 & 4096) != 0) {
            z9 = false;
        }
        if ((i3 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            scaleType = null;
        }
        if ((i3 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            drawable = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A6g, 0);
        }
        if ((32768 & i3) != 0) {
            C29Y c29y = C29X.A02;
            int i4 = C01882._name_removed__res_0x7f19000d;
            if (z6) {
                i4 = C01882._name_removed__res_0x7f19002c;
            }
            c29xA00 = C80U.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, Double.doubleToRawLongBits(AbstractC165607oQ.A02(EnumC45451zD.A07))), 0, AbstractC165617oR.A08(c41681s6, i4)), C0RG.A1G, Double.doubleToRawLongBits(AbstractC165607oQ.A00()));
        }
        if ((i3 & 65536) != 0) {
            interfaceC30163EAx2 = null;
        }
        AbstractC165617oR.A1X(fbUserSession, 0, c29xA00);
        C80W c80wA05 = C80V.A05(c41681s6);
        c80wA05.A2R(fbUserSession);
        AbstractC49322Fi.A00(c80wA05, c29xA00);
        C80V c80v = c80wA05.A01;
        c80v.A00 = i;
        c80v.A01 = i2;
        c80wA05.A1Q(AbstractC168877uz.A00(C41681s6.A00(c41681s6)));
        c80v.A06 = c89744Gn;
        c80v.A0A = z10;
        c80v.A0B = z9;
        c80v.A03 = drawable;
        c80wA05.A0L();
        c80v.A0E = z;
        c80wA05.A2S(z2);
        c80v.A0G = z3;
        c80v.A09 = z4;
        c80v.A0C = z11;
        c80v.A04 = scaleType;
        c80v.A08 = new Runnable() { // from class: X.80X
            public static final String __redex_internal_original_name = "SendButtonFactory$createComponent$1";

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC30163EAx interfaceC30163EAx3 = interfaceC30163EAx2;
                if (interfaceC30163EAx3 != null) {
                    interfaceC30163EAx3.BhE();
                }
            }
        };
        return c80wA05.A2N();
    }
}

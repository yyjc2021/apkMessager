package p000X;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.84n */
/* loaded from: classes5.dex */
public abstract class AbstractC1726684n {
    public static final AnonymousClass271 A00(Uri uri, InterfaceC60151UAv interfaceC60151UAv, C4ZN c4zn, C1GB c1gb, C41681s6 c41681s6, String str, Map map, Function1 function1, float f, boolean z, boolean z2) {
        C190768yX c190768yXA2N;
        if (interfaceC60151UAv == null) {
            interfaceC60151UAv = new AbstractC36459HTy() { // from class: X.84o
                public final /* synthetic */ String A00;
                public final /* synthetic */ Function1 A01;

                public C1726784o(String str2, Function1 function12) {
                    str = str2;
                    function1 = function12;
                }

                @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
                public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
                    Function1 function12;
                    String str2 = str;
                    if (str2 == null || (function12 = function1) == null) {
                        return;
                    }
                    function12.invoke(str2);
                }
            };
        }
        if (z2) {
            CallerContext.A0D("MigXmaImageMediaSpec", "disable_cdn_rmd_tag");
        } else {
            CallerContext.A0B("MigXmaImageMediaSpec");
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A27("show_image_preview_with_eligible_image_uri");
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(InterfaceC84623wX.A01);
        ((HTF) c53gA00).A0A = c4zn;
        c53eA06.A2R(new C53F(c53gA00));
        c53eA06.A2S(C5LL.A01(uri, map));
        c53eA06.A0q(100.0f);
        c53eA06.A2T(C84Y.A0E);
        c53eA06.A00.A07 = Boolean.valueOf(z);
        c53eA06.A2Q(interfaceC60151UAv);
        if (f == 0.0f) {
            f = 1.0f;
        }
        c53eA06.A2O(f);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(AnonymousClass050.isZeroAlphaLoggingEnabled ? c53eA06.A2N() : c53eA06.A00);
        if (c1gb != null) {
            C190758yW c190758yWA05 = C190768yX.A05(c41681s6);
            PointF pointF = new PointF(0.0f, 0.0f);
            C190768yX c190768yX = c190758yWA05.A00;
            c190768yX.A01 = pointF;
            c190768yX.A00 = new PointF(0.0f, 0.5f);
            c190758yWA05.A2P(new int[]{855638016, 0});
            c190758yWA05.A0R();
            c190758yWA05.A1v(AnonymousClass277.ALL, 0.0f);
            c190768yXA2N = c190758yWA05.A2N();
        } else {
            c190768yXA2N = null;
        }
        anonymousClass273A01.A2P(c190768yXA2N);
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A01.A2P(c1gb);
        return anonymousClass273A01.A00;
    }
}

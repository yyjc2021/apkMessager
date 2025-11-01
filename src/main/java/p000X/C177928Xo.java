package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8Xo */
/* loaded from: classes5.dex */
public final class C177928Xo implements CallerContextable {
    public static final String __redex_internal_original_name = "ImageUriRequestManager";
    public InterfaceC76673fl A00;
    public final InterfaceC50553OYf A02;
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 66026);
    public final C0M4 A01 = new C271818c(16424);

    public C177928Xo(C45U c45u) {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A00 = c45u.BBz();
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(C1Vd.A00(AbstractC177938Xp.A00, (InterfaceC88924Cq) c273418wA00.A00.get(), 36), TimeUnit.HOURS);
        this.A02 = c31701Wa.A02();
    }

    public C2AH A00(FbUserSession fbUserSession, CallerContext callerContext, String str, String str2, int i) {
        String str3;
        if (callerContext == null) {
            str3 = null;
        } else {
            str3 = callerContext.A04;
            if (str3 == null) {
                str3 = XplatRemoteAsset.UNKNOWN;
            }
        }
        CallerContext callerContextA0A = CallerContext.A0A(C177928Xo.class, "download_image_info", str3);
        C64352vo c64352vo = new C64352vo(55);
        c64352vo.A08("fbid", str);
        c64352vo.A09("img_size", i);
        c64352vo.A08("media_type", str2);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A01 = callerContextA0A;
        AbstractC93734aB.A1N(c84793wtA00, 1031146860621337L);
        this.A03.get();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 1031146860621337L);
        return C2AA.A01(new C187318rZ(this, 11), c1obA02.A06(c84793wtA00));
    }
}

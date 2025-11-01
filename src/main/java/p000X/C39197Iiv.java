package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.Iiv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39197Iiv extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A0A(C39197Iiv.class, "messenger_montage_art_prefetch", "art_item_drawee_load");
    public static final String __redex_internal_original_name = "BasketArtItemView";
    public FbDraweeView A00;
    public C273418w A01;
    public J3J A02;

    public final void A0U(FbUserSession fbUserSession, EnumC39817IvO enumC39817IvO) {
        FbDraweeView fbDraweeView;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        J3J j3j = this.A02;
        if (enumC39817IvO == EnumC39817IvO.A02) {
            fbDraweeView = j3j.A00;
            i = 8;
        } else {
            if (enumC39817IvO != EnumC39817IvO.A03 && enumC39817IvO != EnumC39817IvO.A05 && enumC39817IvO != EnumC39817IvO.A04 && enumC39817IvO != EnumC39817IvO.A06) {
                return;
            }
            JVG jvg = (JVG) j3j.A01.get();
            fbDraweeView = j3j.A00;
            jvg.A00(fbDraweeView).A00(0.75f);
            i = 0;
        }
        fbDraweeView.setVisibility(i);
    }
}

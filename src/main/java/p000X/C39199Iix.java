package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.composer.art.circularpicker.IconEmptyView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FacebookProgressCircleViewAnimated;
import com.facebook.widget.FbImageView;

/* renamed from: X.Iix, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39199Iix extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A08 = CallerContext.A0A(C39199Iix.class, "messenger_montage_art_prefetch", "art_item_drawee_load");
    public static final String __redex_internal_original_name = "CircularArtItemView";
    public IconEmptyView A00;
    public boolean A01;
    public final ImageView A02;
    public final C273418w A03;
    public final RunnableC42941KRt A04;
    public final FacebookProgressCircleViewAnimated A05;
    public final FbImageView A06;
    public final FbImageView A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39199Iix(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        this.A03 = C273318u.A00(114818);
        A0T(C01932._name_removed__res_0x7f1e011c);
        setFocusable(true);
        this.A02 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b014d);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b014f);
        this.A06 = fbImageView;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        int iA04 = c45761zkA0O.A04(EnumC34131dQ.A6A);
        Resources resources = getResources();
        fbImageView.setImageDrawable(new C99S(context, fbUserSessionA08, iA04, C01872._name_removed__res_0x7f180003, C01872._name_removed__res_0x7f180048, AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f190043), AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f19000d)));
        FacebookProgressCircleViewAnimated facebookProgressCircleViewAnimated = (FacebookProgressCircleViewAnimated) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b070a);
        this.A05 = facebookProgressCircleViewAnimated;
        this.A07 = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f61);
        this.A04 = new RunnableC42941KRt(this);
        facebookProgressCircleViewAnimated.setVisibility(0);
        AbstractC36435HSq.A1S(this);
    }

    public final void A0U(Uri uri) {
        if (uri == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(uri);
        AbstractC1286864n.A05(this.A02, AbstractC22352AkD.A0G(AbstractC22364AkP.A0F()), interfaceC162197iLA0T, A08);
    }

    public final void A0V(EnumC39817IvO enumC39817IvO) {
        int iA0D = AbstractC36436HSr.A0D(enumC39817IvO, 1);
        if (iA0D == 3) {
            C0M4 c0m4 = this.A03.A00;
            ((JVG) c0m4.get()).A00(this.A02).A00(1.0f);
            ((JVG) c0m4.get()).A00(this.A05).A00(0.0f);
        } else if (iA0D == 2 || iA0D == 1) {
            ((JVG) C273418w.A0D(this.A03)).A00(this.A05).A00(1.0f);
        } else {
            if (iA0D != 0 && iA0D != 4) {
                throw C18N.A16();
            }
            this.A02.setAlpha(0.5f);
            this.A05.setAlpha(0.0f);
        }
    }
}

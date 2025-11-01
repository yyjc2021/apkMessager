package p000X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;

/* renamed from: X.Ije, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39221Ije extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A08(C39221Ije.class, "stickers_in_composer");
    public static final String __redex_internal_original_name = "StickerTagItemView";
    public ImageView A00;
    public C0M4 A01;
    public FbTextView A02;
    public JFL A03;
    public EnumC147146tj A04;

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GradientDrawable A00(FbUserSession fbUserSession, C39221Ije c39221Ije) {
        EnumC147146tj enumC147146tj;
        GradientDrawable gradientDrawable = (GradientDrawable) c39221Ije.getResources().getDrawable(C01903.orca_sticker_tag_item_bubble, c39221Ije.getContext().getTheme()).mutate();
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36311732285411148L)) {
            c39221Ije.A01.get();
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36310757328291158L) || (enumC147146tj = c39221Ije.A04) == EnumC147146tj.A06 || enumC147146tj == EnumC147146tj.A07 || enumC147146tj == EnumC147146tj.A0B) {
                gradientDrawable.setCornerRadius(r4.getDimensionPixelSize(C01882._name_removed__res_0x7f190014));
            }
        }
        return gradientDrawable;
    }
}

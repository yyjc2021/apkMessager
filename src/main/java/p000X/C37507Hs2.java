package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.stickers.model.StickerTag;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hs2 */
/* loaded from: classes8.dex */
public final class C37507Hs2 extends C4K7 {
    public int A00;
    public MigColorScheme A01;
    public C40732JQb A02;
    public ImmutableList A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        StickerTag stickerTag;
        int iA03;
        C24750yX.A0G(c44c, 0);
        View view = c44c.A0I;
        C24750yX.A0B(view);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(view);
        if (!(view instanceof C39221Ije)) {
            if (view instanceof LithoView) {
                LithoView lithoView = (LithoView) view;
                Context contextA0B = AbstractC93734aB.A0B(lithoView);
                C480129k c480129kA05 = C29h.A05(AbstractC22352AkD.A0L(contextA0B));
                c480129kA05.A2P(fbUserSessionA0H);
                c480129kA05.A0a(56.0f);
                C18O.A13(c480129kA05, EnumC45451zD.A05, AnonymousClass277.RIGHT);
                c480129kA05.A1t(AnonymousClass277.LEFT, 0.0f);
                c480129kA05.A2Q(new C42603KDx(this, 2));
                c480129kA05.A01.A0A = contextA0B.getString(this.A00);
                MigColorScheme migColorScheme = this.A01;
                C24750yX.A0G(migColorScheme, 0);
                c480129kA05.A2R(new C479829g(migColorScheme));
                lithoView.A10(c480129kA05.A2N());
                return;
            }
            return;
        }
        if (1 > i || i >= this.A03.size() || (stickerTag = (StickerTag) this.A03.get(i - 1)) == null) {
            return;
        }
        C39221Ije c39221Ije = (C39221Ije) view;
        Object color = stickerTag.A01;
        try {
            color = Color.parseColor(AbstractC10760Rg.A0Z("#", color));
            iA03 = color;
        } catch (IllegalArgumentException e) {
            C18960nH.A0H(C39221Ije.__redex_internal_original_name, StringFormatUtil.formatStrLocaleSafe("Invalid color code: %s", color), e);
            iA03 = AbstractC22353AkE.A03(c39221Ije.getContext(), EnumC41571rt.A15);
        }
        GradientDrawable gradientDrawableA00 = C39221Ije.A00(fbUserSessionA0H, c39221Ije);
        gradientDrawableA00.setColor(iA03);
        GradientDrawable gradientDrawableA002 = C39221Ije.A00(fbUserSessionA0H, c39221Ije);
        gradientDrawableA002.setColor(C0BV.A00(iA03, 0.75f));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableA002);
        stateListDrawable.addState(new int[0], gradientDrawableA00);
        c39221Ije.setBackground(stateListDrawable);
        Resources resources = c39221Ije.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190058);
        int iA0A = AbstractC36436HSr.A0A(resources);
        c39221Ije.A00.setVisibility(8);
        c39221Ije.A02.setPadding(iA0A, dimensionPixelSize, iA0A, dimensionPixelSize);
        Context context = c39221Ije.getContext();
        c39221Ije.A02.setText(D28.A00(context, stickerTag.A02) != null ? D28.A00(context, stickerTag.A02) : AbstractC29281Ij.A04(stickerTag.A03));
        K0A.A02(view, this, stickerTag, 76);
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        KeyEvent.Callback callbackA0k;
        C24750yX.A0G(viewGroup, 0);
        if (i == 1) {
            callbackA0k = AbstractC36437HSs.A0k(viewGroup);
        } else {
            CallerContext callerContext = C39221Ije.A05;
            Context context = viewGroup.getContext();
            EnumC147146tj enumC147146tj = EnumC147146tj.A06;
            C39221Ije c39221Ije = new C39221Ije(context);
            c39221Ije.A01 = C271918d.A00(69152);
            c39221Ije.A03 = (JFL) AbstractC272018e.A05(115528);
            c39221Ije.setGravity(16);
            c39221Ije.A0E(C01932._name_removed__res_0x7f1e05bd);
            c39221Ije.A04 = enumC147146tj;
            c39221Ije.A02 = (FbTextView) c39221Ije.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b1580);
            c39221Ije.A00 = AbstractC36436HSr.A0Q(c39221Ije, com.facebook.orca.R.id._name_removed__res_0x7f0b1581);
            c39221Ije.setGravity(16);
            callbackA0k = c39221Ije;
        }
        return new C37570Ht4((View) callbackA0k);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size() + 1;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return i == 0 ? 1 : 0;
    }
}

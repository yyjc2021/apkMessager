package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextAdItemView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import java.util.List;

/* renamed from: X.Hrt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37498Hrt extends C4K7 {
    public FbUserSession A00;
    public List A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006e  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        boolean z;
        C38105I7u c38105I7u = (C38105I7u) this.A01.get(i);
        C37600HtZ c37600HtZ = (C37600HtZ) c44c;
        MessengerAdContextAdItemView messengerAdContextAdItemView = c37600HtZ.A01;
        FbUserSession fbUserSession = this.A00;
        boolean z2 = this.A02;
        Context context = messengerAdContextAdItemView.getContext();
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        float fA02 = AbstractC36435HSq.A02(context, 12.0f);
        float fA022 = AbstractC36435HSq.A02(context, 1.0f);
        gradientDrawableA0c.setCornerRadius(fA02);
        gradientDrawableA0c.setStroke((int) fA022, migColorScheme.Aw9());
        messengerAdContextAdItemView.setBackground(gradientDrawableA0c);
        messengerAdContextAdItemView.A01 = c38105I7u.A0w().A0t(2140787348);
        if (TextUtils.isEmpty(c38105I7u.A0w().A0q())) {
            if (!z2) {
                messengerAdContextAdItemView.A04.setVisibility(8);
                if (TextUtils.isEmpty(c38105I7u.A0w().A0q())) {
                }
            }
        } else {
            BetterTextView betterTextView = messengerAdContextAdItemView.A04;
            betterTextView.setText(c38105I7u.A0w().A0q());
            AbstractC22355AkG.A16(betterTextView, migColorScheme);
            AbstractC36437HSs.A1I(betterTextView, 0);
            if (!z2) {
                z = TextUtils.isEmpty(c38105I7u.A0w().A0q()) ? false : true;
            }
        }
        String strA0v = c38105I7u.A0w().A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(248), 1939875509);
        if (strA0v == null) {
            messengerAdContextAdItemView.setVisibility(8);
        } else if (strA0v.equals("PHOTO")) {
            messengerAdContextAdItemView.A03.setVisibility(8);
            if (!TextUtils.isEmpty(messengerAdContextAdItemView.A01)) {
                FbDraweeView fbDraweeView = messengerAdContextAdItemView.A02;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(messengerAdContextAdItemView.A01);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                fbDraweeView.A08(uriA04, MessengerAdContextAdItemView.A05);
                Resources resources = fbDraweeView.getResources();
                int iA0J = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f19002f);
                int i2 = iA0J;
                if (z) {
                    i2 = 0;
                }
                fbDraweeView.setPadding(iA0J, iA0J, iA0J, i2);
                float dimension = resources.getDimension(C01882._name_removed__res_0x7f19001b);
                float f = z ? 0.0f : dimension;
                C127185yz c127185yz = new C127185yz();
                c127185yz.A01(dimension, dimension, f, f);
                fbDraweeView.A0C(c127185yz);
                fbDraweeView.setVisibility(0);
                AbstractC36437HSs.A1I(fbDraweeView, 0);
            }
        } else if (strA0v.equals("VIDEO")) {
            messengerAdContextAdItemView.A02.setVisibility(8);
            messengerAdContextAdItemView.A03.setVisibility(0);
            if (c38105I7u.A0w().A0t(1151387487) != null) {
                String strA0t = c38105I7u.A0w().A0t(1151387487);
                if (!TextUtils.isEmpty(strA0t)) {
                    JLQ jlq = messengerAdContextAdItemView.A00;
                    JRW jrw = new JRW(fbUserSession, messengerAdContextAdItemView, strA0t);
                    K8H k8h = new K8H();
                    C24750yX.A0G(strA0t, 0);
                    k8h.A01.A06("id", strA0t);
                    AbstractC36439HSu.A0b(jlq.A00).A08(new C37820Hy2(jrw, jlq, 3), "MessengerAdContextVideoDetailFetcher", new CallableC36777Hd7(2, jlq, fbUserSession, k8h));
                }
            }
        }
        if (getItemCount() > 1) {
            CardView cardView = c37600HtZ.A00;
            cardView.setLayoutParams(new FrameLayout.LayoutParams(AbstractC36435HSq.A0J(AbstractC36437HSs.A0S(cardView), C01882._name_removed__res_0x7f19002e), -2));
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        return new C37600HtZ(ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0054), this);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        List list = this.A01;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}

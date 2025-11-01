package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomRelativeLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37506Hs1 extends C4K7 {
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public ImmutableList A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0196  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        TextView textView;
        Resources resources;
        int i2;
        String string;
        ImageView imageView;
        String strA01;
        TextView textView2;
        Resources resources2;
        int i3;
        String str;
        Preconditions.checkNotNull(this.A03);
        if (c44c instanceof C37577HtB) {
            NearbyPlace nearbyPlace = (NearbyPlace) this.A03.get(i);
            CustomRelativeLayout customRelativeLayout = ((C37577HtB) c44c).A00;
            if (!(customRelativeLayout instanceof C38769IYg)) {
                C39230Ik0 c39230Ik0 = (C39230Ik0) customRelativeLayout;
                TextView textView3 = c39230Ik0.A04;
                String strA0k = nearbyPlace.A07;
                textView3.setText(strA0k);
                if (c39230Ik0.A03 != null) {
                    int iIntValue = AbstractC18400mB.A00.A00().intValue();
                    String strA0t = "";
                    Double d = nearbyPlace.A00;
                    if (iIntValue != 1) {
                        strA01 = d != null ? AbstractC41088Jbx.A00(d.doubleValue()) : null;
                        textView2 = c39230Ik0.A03;
                        if (!TextUtils.isEmpty(strA01)) {
                            resources2 = c39230Ik0.getResources();
                            i3 = 2132030477;
                            strA0t = AbstractC165617oR.A0t(resources2, nearbyPlace.A05, strA01, i3);
                        }
                        str = nearbyPlace.A05;
                        if (!TextUtils.isEmpty(str)) {
                            strA0t = str;
                        }
                    } else {
                        strA01 = d != null ? AbstractC41088Jbx.A01(d.doubleValue()) : "";
                        textView2 = c39230Ik0.A03;
                        if (!TextUtils.isEmpty(strA01)) {
                            resources2 = c39230Ik0.getResources();
                            i3 = 2132030478;
                            strA0t = AbstractC165617oR.A0t(resources2, nearbyPlace.A05, strA01, i3);
                        }
                        str = nearbyPlace.A05;
                        if (!TextUtils.isEmpty(str)) {
                        }
                    }
                    textView2.setText(strA0t);
                }
                String str2 = nearbyPlace.A05;
                if (TextUtils.isEmpty(str2)) {
                    c39230Ik0.A04.setGravity(16);
                }
                if (str2 != null) {
                    strA0k = AbstractC10760Rg.A0k(strA0k, " ", str2);
                }
                c39230Ik0.setContentDescription(AbstractC93744aC.A0l(c39230Ik0.getResources(), strA0k, 2132018049));
                c39230Ik0.A01.setImageResource(Q10.A00(nearbyPlace.A03, false, false));
                AbstractC36439HSu.A1A(c39230Ik0);
                boolean z = nearbyPlace.A0B;
                int i4 = 8;
                if (z) {
                    ImageView imageView2 = c39230Ik0.A02;
                    C0M4 c0m4 = c39230Ik0.A06;
                    C06D.A02(c0m4);
                    imageView2.setImageResource(AbstractC36435HSq.A0q(c0m4).A00());
                    Context context = c39230Ik0.A02.getContext();
                    c39230Ik0.A02.setColorFilter(C0DE.A01(context, R.attr._name_removed__res_0x7f040a24, context.getColor(C01872._name_removed__res_0x7f1802be)));
                    View.OnClickListener onClickListener = c39230Ik0.A00;
                    if (onClickListener != null) {
                        c39230Ik0.A02.setOnClickListener(onClickListener);
                        imageView = c39230Ik0.A02;
                        i4 = 0;
                    } else {
                        imageView = c39230Ik0.A02;
                    }
                }
                imageView.setVisibility(i4);
                return;
            }
            AbstractC39231Ik1 abstractC39231Ik1 = (AbstractC39231Ik1) customRelativeLayout;
            FbDraweeView fbDraweeView = abstractC39231Ik1.A03;
            Drawable drawable = AbstractC39231Ik1.A05;
            Drawable drawable2 = drawable;
            if (drawable == null) {
                ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
                shapeDrawableA0G.setColorFilter(abstractC39231Ik1.getContext().getColor(C01872._name_removed__res_0x7f1802b6), PorterDuff.Mode.SRC);
                Drawable drawableA01 = abstractC39231Ik1.A04.A01(C01892.msgr_ic_location_pin, -1);
                Preconditions.checkNotNull(drawableA01);
                ((BitmapDrawable) drawableA01).setGravity(17);
                LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(shapeDrawableA0G, drawableA01);
                int dimensionPixelSize = abstractC39231Ik1.getResources().getDimensionPixelSize(2132344911);
                layerDrawableA0F.setLayerInset(1, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                AbstractC39231Ik1.A05 = layerDrawableA0F;
                drawable2 = layerDrawableA0F;
            }
            fbDraweeView.setImageDrawable(drawable2);
            textView = abstractC39231Ik1.A02;
            string = AbstractC93744aC.A0l(abstractC39231Ik1.getResources(), nearbyPlace.A07, 2132035066);
        } else {
            if (!(c44c instanceof C37576HtA)) {
                return;
            }
            NearbyPlace nearbyPlace2 = (NearbyPlace) this.A03.get(i);
            if (!nearbyPlace2.A0C) {
                return;
            }
            textView = ((C37576HtA) c44c).A00;
            Context context2 = textView.getContext();
            String str3 = nearbyPlace2.A07;
            if ("nearby_place_title".equals(str3)) {
                resources = context2.getResources();
                i2 = 2132029017;
            } else {
                if (!"recent_searche_title".equals(str3)) {
                    return;
                }
                resources = context2.getResources();
                i2 = 2132031464;
            }
            string = resources.getString(i2);
        }
        textView.setText(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C37576HtA c37576HtA;
        C38769IYg c38769IYg;
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (i == 0) {
            C39230Ik0 c39230Ik0 = new C39230Ik0(context);
            c39230Ik0.A05 = AbstractC22352AkD.A0J(c39230Ik0.getContext(), 66203);
            c39230Ik0.A06 = AbstractC36436HSr.A0a();
            c39230Ik0.A0D(C01932._name_removed__res_0x7f1e0050);
            c39230Ik0.setBackgroundResource(C01903.orca_neue_list_selector_background);
            int iA0E = AbstractC36438HSt.A0E(c39230Ik0);
            c39230Ik0.setPadding(iA0E, iA0E, iA0E, 0);
            TextView textViewA08 = ECG.A08(c39230Ik0, R.id._name_removed__res_0x7f0b0f56);
            c39230Ik0.A04 = textViewA08;
            AbstractC22355AkG.A16(textViewA08, ECF.A0v(c39230Ik0.A05));
            TextView textViewA0D = ECF.A0D(c39230Ik0, R.id._name_removed__res_0x7f0b0f54);
            c39230Ik0.A03 = textViewA0D;
            if (textViewA0D != null) {
                ECG.A1B(textViewA0D, ECF.A0v(c39230Ik0.A05));
            }
            c39230Ik0.A01 = AbstractC36436HSr.A0Q(c39230Ik0, R.id._name_removed__res_0x7f0b0fc7);
            c39230Ik0.A02 = AbstractC36436HSr.A0Q(c39230Ik0, R.id._name_removed__res_0x7f0b0fc8);
            c39230Ik0.setOnClickListener(this.A01);
            c39230Ik0.A00 = this.A00;
            C18P.A11(c39230Ik0, (MigColorScheme) AbstractC22352AkD.A0J(context, 66203).get());
            c38769IYg = c39230Ik0;
        } else {
            if (i == 1) {
                View viewA0C = ECF.A0C(layoutInflaterFrom, viewGroup, C01932._name_removed__res_0x7f1e052c);
                C37576HtA c37576HtA2 = new C37576HtA(viewA0C);
                c37576HtA2.A00 = (TextView) viewA0C;
                c37576HtA = c37576HtA2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37576HtA;
            }
            if (i != 2) {
                throw AnonymousClass001.A0P("NearbyPlaceViewHolder.onCreateViewHolder called with invalid viewType");
            }
            C38769IYg c38769IYg2 = new C38769IYg(context);
            ((AbstractC39231Ik1) c38769IYg2).A04 = (C45801zo) C272118f.A01(67699);
            c38769IYg2.A0D(C01932._name_removed__res_0x7f1e052a);
            c38769IYg2.setBackgroundResource(C01903.orca_neue_list_selector_background);
            int iA0E2 = AbstractC36438HSt.A0E(c38769IYg2);
            c38769IYg2.setPadding(iA0E2, iA0E2, iA0E2, 0);
            ((AbstractC39231Ik1) c38769IYg2).A03 = AbstractC36436HSr.A0S(c38769IYg2, R.id._name_removed__res_0x7f0b0f57);
            ((AbstractC39231Ik1) c38769IYg2).A02 = ECG.A08(c38769IYg2, R.id._name_removed__res_0x7f0b0f56);
            ((AbstractC39231Ik1) c38769IYg2).A00 = ECF.A0D(c38769IYg2, R.id._name_removed__res_0x7f0b0f54);
            ((AbstractC39231Ik1) c38769IYg2).A01 = ECF.A0D(c38769IYg2, R.id._name_removed__res_0x7f0b0f55);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38769IYg2.setOnClickListener(this.A01);
            c38769IYg = c38769IYg2;
        }
        C37577HtB c37577HtB = new C37577HtB(c38769IYg);
        c37577HtB.A00 = c38769IYg;
        c37576HtA = c37577HtB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37576HtA;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        Preconditions.checkNotNull(this.A03);
        return this.A03.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Preconditions.checkNotNull(this.A03);
        if (((NearbyPlace) this.A03.get(i)).A0C) {
            return 1;
        }
        Preconditions.checkNotNull(this.A03);
        return ((NearbyPlace) this.A03.get(i)).A09 ? 2 : 0;
    }
}

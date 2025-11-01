package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.composer.art.view.ArtItemView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.FbImageView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hrm */
/* loaded from: classes8.dex */
public final class C37491Hrm extends AbstractC56454S8e implements CallerContextable {
    public static final AbstractC57285SkJ A06 = new C37484Hrc(1);
    public static final String __redex_internal_original_name = "BottomSheetStickerAdapter";
    public JN6 A00;
    public ArtPickerSection A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public final C273418w A04;
    public final Context A05;

    public C37491Hrm() {
        super(A06);
        this.A04 = AbstractC165607oQ.A0M();
        this.A05 = FbInjector.A00();
        this.A03 = C18N.A0c();
        this.A02 = C18N.A0c();
    }

    public static final void A00(C37491Hrm c37491Hrm) {
        ArtPickerSection artPickerSection = c37491Hrm.A01;
        ImmutableList immutableListM410of = artPickerSection != null ? artPickerSection.A01 : ImmutableList.m410of();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(immutableListM410of);
        builderA0x.addAll(c37491Hrm.A02);
        builderA0x.addAll(c37491Hrm.A03);
        ((AbstractC56454S8e) c37491Hrm).A00.A00(null, C1C4.A01(builderA0x));
    }

    public ArtItem A0J(int i) {
        if (this.A01 == null || i < 0) {
            return null;
        }
        TS8 ts8 = ((AbstractC56454S8e) this).A00;
        if (ts8.A02.get(i) instanceof ArtItem) {
            return (ArtItem) ts8.A02.get(i);
        }
        throw C18N.A0k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        Uri uri;
        String strA0k;
        View view;
        IYu iYu;
        C24750yX.A0G(c44c, 0);
        int itemViewType = getItemViewType(i);
        ArtItem artItemA0J = A0J(i);
        if (artItemA0J != null) {
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    View view2 = c44c.A0I;
                    C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.view.ArtItemView");
                    Context context = this.A05;
                    C24750yX.A0B(context);
                    ((ArtItemView) view2).A0U(C1BN.A08(AbstractC272018e.A07(context, 65552)), artItemA0J, C0RG.A01);
                    return;
                }
                if (itemViewType == 2) {
                    View view3 = c44c.A0I;
                    C24750yX.A0K(view3, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.interactivesticker.InteractiveStickerItemView");
                    IYu iYu2 = (IYu) view3;
                    iYu2.A0G(AbstractC165617oR.A0D(this.A04), artItemA0J);
                    iYu = iYu2;
                } else {
                    if (itemViewType != 3) {
                        View view4 = c44c.A0I;
                        C24750yX.A0K(view4, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.interactivesticker.CollectionStickerIconItemView");
                        C39212IjI c39212IjI = (C39212IjI) view4;
                        C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A04);
                        C24750yX.A0G(c45761zkA0D, 1);
                        if (artItemA0J.A00 != FLH.A01) {
                            FbImageView fbImageView = c39212IjI.A00;
                            if (fbImageView != null) {
                                fbImageView.setImageDrawable(null);
                                strA0k = ECG.A0v(c39212IjI.getContext(), 2132027143);
                                C24750yX.A0C(strA0k);
                                view = c39212IjI;
                            }
                            C24750yX.A0O("imageView");
                            throw C0RU.createAndThrow();
                        }
                        FbImageView fbImageView2 = c39212IjI.A00;
                        if (fbImageView2 != null) {
                            fbImageView2.setColorFilter(c39212IjI.getContext().getColor(C01872._name_removed__res_0x7f180003));
                            FbImageView fbImageView3 = c39212IjI.A00;
                            if (fbImageView3 != null) {
                                AbstractC36436HSr.A1F(fbImageView3, AnonymousClass701.A00().migIconName, c45761zkA0D);
                                FbImageView fbImageView4 = c39212IjI.A00;
                                if (fbImageView4 != null) {
                                    GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
                                    gradientDrawableA09.setColors(new int[]{C39212IjI.A02, C39212IjI.A01});
                                    fbImageView4.setBackground(gradientDrawableA09);
                                    strA0k = ECG.A0v(c39212IjI.getContext(), 2132027143);
                                    C24750yX.A0C(strA0k);
                                    view = c39212IjI;
                                }
                            }
                        }
                        C24750yX.A0O("imageView");
                        throw C0RU.createAndThrow();
                    }
                    View view5 = c44c.A0I;
                    C24750yX.A0K(view5, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.interactivesticker.SmartStickerIconItemView");
                    IYv iYv = (IYv) view5;
                    iYv.A0G(AbstractC165617oR.A0D(this.A04), artItemA0J);
                    iYu = iYv;
                }
                iYu.setScale(1.0f);
                return;
            }
            C40763JRi c40763JRi = artItemA0J.A02;
            if (c40763JRi == null || (uri = c40763JRi.A00) == null) {
                return;
            }
            View view6 = c44c.A0I;
            C24750yX.A0K(view6, ECE.A00(0));
            strA0k = c40763JRi.A02;
            if (strA0k == null || strA0k.length() == 0) {
                strA0k = AbstractC93744aC.A0k(this.A05.getResources(), 2132027324);
            }
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            ((HTF) c53gA0E).A07 = C8AF.A01(view6.getWidth(), view6.getHeight());
            c53gA0E.A0J = true;
            AbstractC1286864n.A05(view6, AbstractC22352AkD.A0G(c53gA0E), interfaceC162197iLA01, CallerContext.A06(C37491Hrm.class));
            view = view6;
            view.setContentDescription(strA0k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.IjI, android.view.View, com.facebook.widget.CustomLinearLayout] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.IjL] */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        ImageView imageView;
        ?? iYu;
        C24750yX.A0G(viewGroup, 0);
        Context context = this.A05;
        C24750yX.A0B(context);
        AbstractC93754aD.A13(context);
        int width = ((viewGroup.getWidth() - (AbstractC81593qX.A04(C18N.A0F(context), C18N.A08(AbstractC93744aC.A0L(AbstractC1277960g.A00), 36605014126632385L)) * 3)) - (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014) * 2)) / 4;
        if (i == 0) {
            imageView = new ImageView(viewGroup.getContext());
        } else {
            if (i == 1) {
                ArtItemView artItemView = new ArtItemView(AbstractC93734aB.A0B(viewGroup));
                AbstractC36440HSv.A0y(artItemView, -1, width);
                EPC epc = new EPC(artItemView);
                artItemView.setOnClickListener(new ViewOnClickListenerC42228Jzl(epc, this));
                artItemView.setBackgroundResource(0);
                return epc;
            }
            if (i == 2) {
                iYu = new IYu(AbstractC93734aB.A0B(viewGroup));
            } else if (i == 3) {
                iYu = new IYv(AbstractC93734aB.A0B(viewGroup));
            } else {
                if (i != 4) {
                    throw AbstractC10760Rg.A03("Unknown viewtype: ", i);
                }
                int i2 = C39212IjI.A01;
                ?? c39212IjI = new C39212IjI(AbstractC93734aB.A0B(viewGroup));
                c39212IjI.A0E(C01932._name_removed__res_0x7f1e00bc);
                c39212IjI.A00 = (FbImageView) AbstractC07540Bh.A02(c39212IjI, R.id._name_removed__res_0x7f0b049b);
                AbstractC36435HSq.A1S(AbstractC07540Bh.A02(c39212IjI, R.id._name_removed__res_0x7f0b049a));
                imageView = c39212IjI;
            }
            iYu.setScale(1.0f);
            imageView = iYu;
        }
        AbstractC36440HSv.A0y(imageView, -1, width);
        EPC epc2 = new EPC(imageView);
        imageView.setOnClickListener(new ViewOnClickListenerC42228Jzl(epc2, this));
        return epc2;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        ArtItem artItemA0J = A0J(i);
        if (artItemA0J == null) {
            throw AnonymousClass001.A0P("getItemViewType should not be called without items set or on invalid position indices");
        }
        EnumC39878IwN enumC39878IwN = artItemA0J.A03;
        if (enumC39878IwN != null) {
            return enumC39878IwN == EnumC39878IwN.LOCATION ? 3 : 1;
        }
        if (artItemA0J.A01 != null) {
            return 2;
        }
        return artItemA0J.A00 != null ? 4 : 0;
    }
}

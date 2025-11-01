package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Lzr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C46421Lzr extends LT0 implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A08(C46421Lzr.class, "quick_promotion_interstitial");
    public static final String __redex_internal_original_name = "QuickPromotionFooterFragment";
    public ImageView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public FbUserSession A04;
    public InterfaceC44586Kz6 A05;
    public FbDraweeView A06;
    public QuickPromotionDefinition.Creative A07;
    public final NjJ A09 = (NjJ) C272118f.A01(131908);
    public final C45801zo A08 = (C45801zo) C272118f.A01(67699);

    @Override // p000X.LT0, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = C18P.A0L(this);
        QuickPromotionDefinition.Creative creative = super.A02;
        if (creative == null) {
            throw C18N.A0j();
        }
        this.A07 = creative;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        QuickPromotionDefinition.Creative creative;
        String str;
        int iA02 = C0DX.A02(-869525552);
        super.onActivityCreated(bundle);
        View view = this.mView;
        if (view != null) {
            view.setOnTouchListener(ViewOnTouchListenerC48828Nbf.A00);
        }
        TextView textView = this.A03;
        if (textView == null) {
            C24750yX.A0O("title");
        } else {
            QuickPromotionDefinition.Creative creative2 = this.A07;
            if (creative2 != null) {
                textView.setText(creative2.title);
                QuickPromotionDefinition.Creative creative3 = this.A07;
                if (creative3 != null) {
                    String str2 = creative3.content;
                    String str3 = "content";
                    if (str2 == null || str2.length() == 0) {
                        TextView textView2 = this.A01;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                            TextView textView3 = this.A03;
                            if (textView3 != null) {
                                textView3.setSingleLine(false);
                                TextView textView4 = this.A03;
                                if (textView4 != null) {
                                    textView4.setMaxLines(2);
                                    creative = this.A07;
                                    if (creative == null) {
                                        C24750yX.A0O("_quickPromotionCreative");
                                    } else {
                                        QuickPromotionDefinition.Action action = creative.primaryAction;
                                        if (action == null) {
                                            C0NH c0nhA0O = C18P.A0O();
                                            QuickPromotionDefinition quickPromotionDefinition = super.A03;
                                            c0nhA0O.DBI(__redex_internal_original_name, AbstractC10760Rg.A0Z("Unexpected null primaryAction for qp ", quickPromotionDefinition != null ? quickPromotionDefinition._promotionId : null));
                                        }
                                        TextView textView5 = this.A02;
                                        if (textView5 == null) {
                                            C24750yX.A0O("primaryActionButton");
                                        } else {
                                            if (action == null || (str = action.title) == null) {
                                                str = "";
                                            }
                                            textView5.setText(str);
                                            TextView textView6 = this.A02;
                                            if (textView6 != null) {
                                                ViewOnClickListenerC48815NbS.A01(textView6, this, 47);
                                                QuickPromotionDefinition.Creative creative4 = this.A07;
                                                if (creative4 != null) {
                                                    if (creative4.dismissAction != null) {
                                                        ImageView imageView = this.A00;
                                                        if (imageView != null) {
                                                            imageView.setImageDrawable(this.A08.A01(C01892.qp_dialog_card_x, AbstractC22353AkE.A03(getContext(), EnumC41571rt.A1A)));
                                                            ImageView imageView2 = this.A00;
                                                            if (imageView2 != null) {
                                                                imageView2.setVisibility(0);
                                                                ImageView imageView3 = this.A00;
                                                                if (imageView3 != null) {
                                                                    ViewOnClickListenerC48815NbS.A01(imageView3, this, 48);
                                                                }
                                                            }
                                                        }
                                                        C24750yX.A0O("dismissActionButton");
                                                    }
                                                    if (this.A04 == null) {
                                                        str3 = "fbUserSession";
                                                    } else {
                                                        FbDraweeView fbDraweeView = this.A06;
                                                        str3 = "imageView";
                                                        if (fbDraweeView != null) {
                                                            QuickPromotionDefinition.Creative creative5 = this.A07;
                                                            if (creative5 != null) {
                                                                CallerContext callerContext = A0A;
                                                                InterfaceC44586Kz6 interfaceC44586Kz6 = this.A05;
                                                                if (interfaceC44586Kz6 == null) {
                                                                    str3 = "controllerListener";
                                                                } else {
                                                                    C2CD c2cdA00 = NjJ.A00(creative5, C0RG.A00);
                                                                    if (c2cdA00 != null) {
                                                                        fbDraweeView.A09(callerContext, interfaceC44586Kz6, c2cdA00);
                                                                        QuickPromotionDefinition.Creative creative6 = this.A07;
                                                                        if (creative6 != null) {
                                                                            FbDraweeView fbDraweeView2 = this.A06;
                                                                            if (fbDraweeView2 != null) {
                                                                                N6L.A01(fbDraweeView2, creative6);
                                                                                FbDraweeView fbDraweeView3 = this.A06;
                                                                                if (fbDraweeView3 != null) {
                                                                                    fbDraweeView3.setVisibility(0);
                                                                                    C0DX.A08(-1689355256, iA02);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        FbDraweeView fbDraweeView4 = this.A06;
                                                                        if (fbDraweeView4 != null) {
                                                                            fbDraweeView4.setVisibility(8);
                                                                            C0DX.A08(-1689355256, iA02);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C24750yX.A0O("_quickPromotionCreative");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O("title");
                        }
                        C24750yX.A0O(str3);
                    } else {
                        TextView textView7 = this.A01;
                        if (textView7 != null) {
                            textView7.setText(str2);
                            creative = this.A07;
                            if (creative == null) {
                            }
                        }
                        C24750yX.A0O(str3);
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EnumC46613MHv enumC46613MHv;
        String str;
        int iA02 = C0DX.A02(2010441320);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(this instanceof C46419Lzp ? C01932._name_removed__res_0x7f1e0694 : C01932._name_removed__res_0x7f1e0690, viewGroup, false);
        this.A03 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b1707);
        this.A01 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b0588);
        this.A02 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b1202);
        this.A00 = (ImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b06dd);
        FbDraweeView fbDraweeView = (FbDraweeView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0a1d);
        this.A06 = fbDraweeView;
        if (fbDraweeView == null) {
            str = "imageView";
        } else {
            CallerContext callerContext = NjJ.A02;
            this.A05 = new Hz9(3);
            Bundle bundle2 = this.mArguments;
            if (bundle2 == null || (enumC46613MHv = (EnumC46613MHv) bundle2.getSerializable("ACTION_BUTTON_THEME_ARG")) == null) {
                enumC46613MHv = EnumC46613MHv.A02;
            }
            TextView textView = this.A02;
            str = "primaryActionButton";
            if (textView != null) {
                textView.setBackgroundResource(enumC46613MHv.backgroundResId);
                TextView textView2 = this.A02;
                if (textView2 != null) {
                    AbstractC36439HSu.A0z(requireContext(), textView2, enumC46613MHv.textColorResId);
                    C0DX.A08(339610982, iA02);
                    return viewInflate;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

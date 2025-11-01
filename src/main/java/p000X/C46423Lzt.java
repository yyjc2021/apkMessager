package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Lzt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46423Lzt extends LT0 implements CallerContextable {
    public static final CallerContext A0J = CallerContext.A08(C46423Lzt.class, "quick_promotion_interstitial");
    public static final String __redex_internal_original_name = "QuickPromotionInterstitialFragment";
    public LinearLayout A00;
    public FacepileView A01;
    public QuickPromotionDefinition.Creative A02;
    public View A03;
    public Button A04;
    public Button A05;
    public ImageButton A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public FbUserSession A0B;
    public InterfaceC44586Kz6 A0C;
    public FbDraweeView A0D;
    public boolean A0E;
    public final ViewTreeObserver.OnGlobalLayoutListener A0I = new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(this, 5);
    public final C273418w A0G = C273518x.A00(131908);
    public final C0K4 A0H = AnonymousClass016.A01(new C22464Am4(this, 44));
    public final C273418w A0F = C273518x.A00(67673);

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C46423Lzt c46423Lzt) {
        LinearLayout linearLayout = c46423Lzt.A00;
        if (linearLayout != null) {
            linearLayout.setOrientation(1);
            LinearLayout linearLayout2 = c46423Lzt.A00;
            if (linearLayout2 != null) {
                Button button = c46423Lzt.A04;
                String str = "primaryButton";
                if (button != null) {
                    linearLayout2.removeView(button);
                    LinearLayout linearLayout3 = c46423Lzt.A00;
                    if (linearLayout3 != null) {
                        Button button2 = c46423Lzt.A04;
                        if (button2 != null) {
                            linearLayout3.addView(button2, 0);
                            Button button3 = c46423Lzt.A04;
                            if (button3 != null) {
                                ViewGroup.LayoutParams layoutParams = button3.getLayoutParams();
                                String strA00 = AbstractC165597oP.A00(9);
                                C24750yX.A0K(layoutParams, strA00);
                                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                                layoutParams2.gravity = 5;
                                Button button4 = c46423Lzt.A04;
                                if (button4 != null) {
                                    button4.setLayoutParams(layoutParams2);
                                    Button button5 = c46423Lzt.A05;
                                    str = "secondaryButton";
                                    if (button5 != null) {
                                        ViewGroup.LayoutParams layoutParams3 = button5.getLayoutParams();
                                        C24750yX.A0K(layoutParams3, strA00);
                                        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                                        layoutParams4.gravity = 5;
                                        ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = 0;
                                        Button button6 = c46423Lzt.A05;
                                        if (button6 != null) {
                                            button6.setLayoutParams(layoutParams4);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("buttonLayout");
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O("buttonLayout");
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final boolean A04(C46423Lzt c46423Lzt) {
        String str;
        Button button = c46423Lzt.A04;
        if (button == null) {
            str = "primaryButton";
        } else {
            if (button.getLayout().getLineCount() > 1) {
                return true;
            }
            Button button2 = c46423Lzt.A05;
            if (button2 != null) {
                return button2.getLayout().getLineCount() > 1;
            }
            str = "secondaryButton";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT0, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A0B = C18P.A0L(this);
        QuickPromotionDefinition.Creative creative = super.A02;
        if (creative == null) {
            throw C18N.A0j();
        }
        this.A02 = creative;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        InterfaceC44586Kz6 interfaceC44586Kz6;
        QuickPromotionDefinition.Creative creative;
        String str;
        String str2;
        boolean z;
        QuickPromotionDefinition quickPromotionDefinition;
        QuickPromotionDefinition.Creative creative2;
        ImmutableList<String> immutableList;
        FacepileView facepileView;
        ImmutableSet immutableSet;
        String str3;
        Resources resourcesA05;
        int i;
        InterfaceC84623wX interfaceC84623wX;
        QuickPromotionDefinition.Creative creative3;
        FbDraweeView fbDraweeView;
        int iA02 = C0DX.A02(-1084165735);
        super.onActivityCreated(bundle);
        TextView textView = this.A0A;
        if (textView == null) {
            C24750yX.A0O("title");
        } else {
            QuickPromotionDefinition.Creative creative4 = this.A02;
            if (creative4 != null) {
                textView.setText(creative4.title);
                QuickPromotionDefinition.Creative creative5 = this.A02;
                if (creative5 != null) {
                    String str4 = creative5.content;
                    String str5 = "content";
                    if (str4 == null || str4.length() == 0) {
                        TextView textView2 = this.A07;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                            interfaceC44586Kz6 = this.A0C;
                            if (interfaceC44586Kz6 == null) {
                                C0M4 c0m4 = this.A0G.A00;
                                c0m4.get();
                                if (this.A0B == null) {
                                    str3 = "fbUserSession";
                                } else {
                                    FbDraweeView fbDraweeView2 = this.A0D;
                                    str3 = "imageView";
                                    if (fbDraweeView2 != null) {
                                        QuickPromotionDefinition.Creative creative6 = this.A02;
                                        if (creative6 != null) {
                                            CallerContext callerContext = A0J;
                                            Integer num = C0RG.A00;
                                            C2CD c2cdA00 = NjJ.A00(creative6, num);
                                            if (c2cdA00 != null) {
                                                fbDraweeView2.A09(callerContext, interfaceC44586Kz6, c2cdA00);
                                                QuickPromotionDefinition.Creative creative7 = this.A02;
                                                if (creative7 != null) {
                                                    FbDraweeView fbDraweeView3 = this.A0D;
                                                    if (fbDraweeView3 != null) {
                                                        N6L.A01(fbDraweeView3, creative7);
                                                        QuickPromotionDefinition.Creative creative8 = this.A02;
                                                        if (creative8 != null) {
                                                            QuickPromotionDefinition.TemplateType templateType = creative8.template;
                                                            QuickPromotionDefinition.TemplateType templateType2 = QuickPromotionDefinition.TemplateType.A0d;
                                                            FbDraweeView fbDraweeView4 = this.A0D;
                                                            if (templateType2 == templateType) {
                                                                if (fbDraweeView4 != null) {
                                                                    interfaceC84623wX = InterfaceC84623wX.A01;
                                                                    fbDraweeView4.A0B(interfaceC84623wX);
                                                                    creative3 = this.A02;
                                                                    if (creative3 != null) {
                                                                        QuickPromotionDefinition.ImageParameters imageParametersA00 = N6L.A00(creative3, num);
                                                                        if (imageParametersA00 != null) {
                                                                            NjJ njJ = (NjJ) c0m4.get();
                                                                            QuickPromotionDefinition.Creative creative9 = this.A02;
                                                                            if (creative9 != null) {
                                                                                int iA01 = njJ.A01(creative9, imageParametersA00);
                                                                                FbDraweeView fbDraweeView5 = this.A0D;
                                                                                if (fbDraweeView5 != null) {
                                                                                    ViewGroup.LayoutParams layoutParams = fbDraweeView5.getLayoutParams();
                                                                                    layoutParams.width = iA01;
                                                                                    layoutParams.height = iA01;
                                                                                    FbDraweeView fbDraweeView6 = this.A0D;
                                                                                    if (fbDraweeView6 != null) {
                                                                                        fbDraweeView6.setLayoutParams(layoutParams);
                                                                                        if (this.A0E) {
                                                                                            TextView textView3 = this.A07;
                                                                                            if (textView3 != null) {
                                                                                                textView3.setMaxLines(AbstractC93744aC.A05(this).getInteger(R.integer._name_removed__res_0x7f0c002e));
                                                                                            }
                                                                                        }
                                                                                        fbDraweeView = this.A0D;
                                                                                        if (fbDraweeView != null) {
                                                                                            fbDraweeView.setVisibility(0);
                                                                                            creative = this.A02;
                                                                                            if (creative != null) {
                                                                                                QuickPromotionDefinition.Action action = creative.primaryAction;
                                                                                                if (action == null) {
                                                                                                    C0NH c0nhA0O = C18P.A0O();
                                                                                                    QuickPromotionDefinition quickPromotionDefinition2 = super.A03;
                                                                                                    c0nhA0O.DBI(__redex_internal_original_name, AbstractC10760Rg.A0Z("Unexpected null primaryAction for qp ", quickPromotionDefinition2 != null ? quickPromotionDefinition2._promotionId : null));
                                                                                                }
                                                                                                Button button = this.A04;
                                                                                                str5 = "primaryButton";
                                                                                                if (button != null) {
                                                                                                    if (action == null || (str = action.title) == null) {
                                                                                                        str = "";
                                                                                                    }
                                                                                                    button.setText(str);
                                                                                                    Button button2 = this.A04;
                                                                                                    if (button2 != null) {
                                                                                                        ViewOnClickListenerC48815NbS.A01(button2, this, 49);
                                                                                                        QuickPromotionDefinition.Creative creative10 = this.A02;
                                                                                                        if (creative10 != null) {
                                                                                                            QuickPromotionDefinition.Action action2 = creative10.secondaryAction;
                                                                                                            if (action2 != null) {
                                                                                                                str2 = action2.title;
                                                                                                                if (str2 != null) {
                                                                                                                    z = false;
                                                                                                                    if (str2.length() == 0) {
                                                                                                                    }
                                                                                                                    str5 = "secondaryButton";
                                                                                                                    Button button3 = this.A05;
                                                                                                                    if (z) {
                                                                                                                        if (button3 != null) {
                                                                                                                            button3.setText(str2);
                                                                                                                            Button button4 = this.A05;
                                                                                                                            if (button4 != null) {
                                                                                                                                ViewOnClickListenerC48815NbS.A01(button4, this, 50);
                                                                                                                                Button button5 = this.A05;
                                                                                                                                if (button5 != null) {
                                                                                                                                    button5.setVisibility(0);
                                                                                                                                    quickPromotionDefinition = super.A03;
                                                                                                                                    str5 = "xOutButton";
                                                                                                                                    if (!((quickPromotionDefinition != null || (immutableSet = quickPromotionDefinition.A01) == null) ? false : immutableSet.contains(QuickPromotionDefinition.Attribute.A04))) {
                                                                                                                                        QuickPromotionDefinition.Creative creative11 = this.A02;
                                                                                                                                        if (creative11 != null) {
                                                                                                                                            if (creative11.dismissAction != null || z) {
                                                                                                                                                ImageButton imageButton = this.A06;
                                                                                                                                                if (imageButton != null) {
                                                                                                                                                    ViewOnClickListenerC48815NbS.A01(imageButton, this, 51);
                                                                                                                                                    ImageButton imageButton2 = this.A06;
                                                                                                                                                    if (imageButton2 != null) {
                                                                                                                                                        imageButton2.setVisibility(0);
                                                                                                                                                        creative2 = this.A02;
                                                                                                                                                        if (creative2 != null) {
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        ImageButton imageButton3 = this.A06;
                                                                                                                                        if (imageButton3 != null) {
                                                                                                                                            imageButton3.setVisibility(8);
                                                                                                                                            creative2 = this.A02;
                                                                                                                                            if (creative2 != null) {
                                                                                                                                                QuickPromotionDefinition.SocialContext socialContext = creative2.socialContext;
                                                                                                                                                if (socialContext != null) {
                                                                                                                                                    String str6 = socialContext.text;
                                                                                                                                                    str5 = "socialContextTextView";
                                                                                                                                                    if (str6 == null || str6.length() == 0) {
                                                                                                                                                        TextView textView4 = this.A09;
                                                                                                                                                        if (textView4 != null) {
                                                                                                                                                            textView4.setVisibility(8);
                                                                                                                                                            immutableList = socialContext.friendIds;
                                                                                                                                                            if (immutableList != null && !immutableList.isEmpty()) {
                                                                                                                                                                facepileView = this.A01;
                                                                                                                                                                str5 = "facepileView";
                                                                                                                                                                if (facepileView != null) {
                                                                                                                                                                    facepileView.A08(null);
                                                                                                                                                                    FacepileView facepileView2 = this.A01;
                                                                                                                                                                    if (facepileView2 != null) {
                                                                                                                                                                        facepileView2.setVisibility(4);
                                                                                                                                                                        C0K4 c0k4 = this.A0H;
                                                                                                                                                                        ((C34699Gdr) c0k4.getValue()).Cwp(new C42358K4m(this, 0));
                                                                                                                                                                        C34699Gdr c34699Gdr = (C34699Gdr) c0k4.getValue();
                                                                                                                                                                        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c34699Gdr.A06.get()).submit(new HGI(16, c34699Gdr, immutableList, C1BN.A06(C18Q.A09())));
                                                                                                                                                                        ED5 ed5 = new ED5(c34699Gdr, 12);
                                                                                                                                                                        C1E6.A0C(c34699Gdr.A05, ed5, listenableFutureSubmit);
                                                                                                                                                                        c34699Gdr.A00 = new C475727j(ed5, listenableFutureSubmit);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        TextView textView5 = this.A09;
                                                                                                                                                        if (textView5 != null) {
                                                                                                                                                            textView5.setText(str6);
                                                                                                                                                            TextView textView6 = this.A09;
                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                textView6.setVisibility(0);
                                                                                                                                                                immutableList = socialContext.friendIds;
                                                                                                                                                                if (immutableList != null) {
                                                                                                                                                                    facepileView = this.A01;
                                                                                                                                                                    str5 = "facepileView";
                                                                                                                                                                    if (facepileView != null) {
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                TextView textView7 = this.A08;
                                                                                                                                                if (textView7 != null) {
                                                                                                                                                    QuickPromotionDefinition.Creative creative12 = this.A02;
                                                                                                                                                    if (creative12 != null) {
                                                                                                                                                        String str7 = creative12.footer;
                                                                                                                                                        if (str7 == null || str7.length() == 0) {
                                                                                                                                                            textView7.setVisibility(8);
                                                                                                                                                        } else {
                                                                                                                                                            textView7.setText(str7);
                                                                                                                                                            Drawable drawable = requireContext().getDrawable(C01903.fbui_divider_horizontal);
                                                                                                                                                            if (drawable != null) {
                                                                                                                                                                drawable.setBounds(0, 0, AbstractC93744aC.A05(this).getDimensionPixelSize(2132344937), drawable.getIntrinsicHeight());
                                                                                                                                                            }
                                                                                                                                                            TextView textView8 = this.A08;
                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                textView8.setCompoundDrawables(null, drawable, null, null);
                                                                                                                                                            }
                                                                                                                                                            TextView textView9 = this.A08;
                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                textView9.setVisibility(0);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                C0DX.A08(1277040916, iA02);
                                                                                                                                                return;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else if (button3 != null) {
                                                                                                                        button3.setVisibility(8);
                                                                                                                        View view = this.A03;
                                                                                                                        if (view != null) {
                                                                                                                            view.setVisibility(8);
                                                                                                                        }
                                                                                                                        quickPromotionDefinition = super.A03;
                                                                                                                        if (quickPromotionDefinition != null) {
                                                                                                                            str5 = "xOutButton";
                                                                                                                            if (!((quickPromotionDefinition != null || (immutableSet = quickPromotionDefinition.A01) == null) ? false : immutableSet.contains(QuickPromotionDefinition.Attribute.A04))) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                str2 = null;
                                                                                                            }
                                                                                                            z = true;
                                                                                                            str5 = "secondaryButton";
                                                                                                            Button button32 = this.A05;
                                                                                                            if (z) {
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (this.A0E) {
                                                                            }
                                                                            fbDraweeView = this.A0D;
                                                                            if (fbDraweeView != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else if (fbDraweeView4 != null) {
                                                                interfaceC84623wX = InterfaceC84623wX.A02;
                                                                fbDraweeView4.A0B(interfaceC84623wX);
                                                                creative3 = this.A02;
                                                                if (creative3 != null) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (this.A0E) {
                                                    QuickPromotionDefinition.Creative creative13 = this.A02;
                                                    if (creative13 != null) {
                                                        QuickPromotionDefinition.SocialContext socialContext2 = creative13.socialContext;
                                                        TextView textView10 = this.A0A;
                                                        if (socialContext2 == null) {
                                                            if (textView10 != null) {
                                                                resourcesA05 = AbstractC93744aC.A05(this);
                                                                i = R.integer._name_removed__res_0x7f0c0032;
                                                                textView10.setMaxLines(resourcesA05.getInteger(i));
                                                            }
                                                            C24750yX.A0O("title");
                                                        } else {
                                                            if (textView10 != null) {
                                                                resourcesA05 = AbstractC93744aC.A05(this);
                                                                i = R.integer._name_removed__res_0x7f0c0031;
                                                                textView10.setMaxLines(resourcesA05.getInteger(i));
                                                            }
                                                            C24750yX.A0O("title");
                                                        }
                                                    }
                                                }
                                                TextView textView11 = this.A07;
                                                if (textView11 != null) {
                                                    textView11.setMovementMethod(ScrollingMovementMethod.getInstance());
                                                    FbDraweeView fbDraweeView7 = this.A0D;
                                                    if (fbDraweeView7 != null) {
                                                        fbDraweeView7.setVisibility(8);
                                                        creative = this.A02;
                                                        if (creative != null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O("creative");
                                    }
                                }
                                C24750yX.A0O(str3);
                            } else {
                                creative = this.A02;
                                if (creative != null) {
                                }
                                C24750yX.A0O("creative");
                            }
                        }
                        C24750yX.A0O(str5);
                    } else {
                        TextView textView12 = this.A07;
                        if (textView12 != null) {
                            textView12.setText(str4);
                            interfaceC44586Kz6 = this.A0C;
                            if (interfaceC44586Kz6 == null) {
                            }
                        }
                        C24750yX.A0O(str5);
                    }
                } else {
                    C24750yX.A0O("creative");
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        String str;
        int i2;
        int iA02 = C0DX.A02(1771202351);
        C24750yX.A0G(layoutInflater, 0);
        QuickPromotionDefinition.Creative creative = this.A02;
        if (creative == null) {
            str = "creative";
        } else {
            QuickPromotionDefinition.TemplateType templateType = creative.template;
            switch (templateType.ordinal()) {
                case 6:
                case 13:
                    i = C01932._name_removed__res_0x7f1e068e;
                    this.A0E = true;
                    break;
                case 7:
                    i = C01932._name_removed__res_0x7f1e068d;
                    this.A0E = false;
                    break;
                case 8:
                    i = C01932._name_removed__res_0x7f1e068f;
                    this.A0E = true;
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                default:
                    i = C01932._name_removed__res_0x7f1e0691;
                    this.A0E = true;
                    break;
                case 14:
                    i = C01932._name_removed__res_0x7f1e0692;
                    this.A0E = true;
                    break;
            }
            View viewInflate = layoutInflater.inflate(i, viewGroup, false);
            this.A04 = (Button) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0326);
            this.A05 = (Button) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0328);
            this.A06 = (ImageButton) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b032c);
            this.A0A = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b1707);
            this.A07 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b0588);
            TextView textViewA08 = ECG.A08(viewInflate, R.id._name_removed__res_0x7f0b14e8);
            this.A09 = textViewA08;
            if (textViewA08 != null) {
                textViewA08.setVisibility(8);
                FacepileView facepileView = (FacepileView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0806);
                this.A01 = facepileView;
                str = "facepileView";
                if (facepileView != null) {
                    facepileView.setVisibility(8);
                    LinearLayout linearLayout = (LinearLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b035f);
                    this.A00 = linearLayout;
                    if (linearLayout != null) {
                        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.A0I);
                        if (QuickPromotionDefinition.TemplateType.A0d == templateType) {
                            this.A0D = (FbDraweeView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0e3d);
                            FacepileView facepileView2 = this.A01;
                            if (facepileView2 != null) {
                                if (!facepileView2.A0E) {
                                    facepileView2.A0E = true;
                                    C53G c53g = facepileView2.A0B;
                                    ((HTF) c53g).A05 = C53V.A05;
                                    facepileView2.A0B = c53g;
                                    facepileView2.requestLayout();
                                    facepileView2.invalidate();
                                }
                            }
                        } else {
                            this.A0D = (FbDraweeView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1265);
                        }
                        this.A0C = new Hz9(4);
                        if (QuickPromotionDefinition.TemplateType.A0I == templateType) {
                            View viewA02 = AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b03fa);
                            if (viewInflate != null) {
                                QuickPromotionDefinition.Creative creative2 = this.A02;
                                if (creative2 != null) {
                                    ImmutableMap<String, String> immutableMap = creative2.templateParameters;
                                    if (immutableMap != null) {
                                        String strA00 = AbstractC93724aA.A00(70);
                                        if (immutableMap.containsKey(strA00)) {
                                            QuickPromotionDefinition.Creative creative3 = this.A02;
                                            if (creative3 != null) {
                                                Object obj = creative3.templateParameters.get(strA00);
                                                if (C24750yX.areEqual(obj, "yellow")) {
                                                    Drawable background = viewA02.getBackground();
                                                    String strA002 = AbstractC36434HSp.A00(1);
                                                    C24750yX.A0K(background, strA002);
                                                    Drawable drawableMutate = background.mutate();
                                                    C24750yX.A0K(drawableMutate, strA002);
                                                    ((GradientDrawable) drawableMutate).setColor(requireContext().getColor(C01872._name_removed__res_0x7f18008d));
                                                    i2 = 0;
                                                } else {
                                                    C24750yX.areEqual(obj, "clear");
                                                    i2 = 8;
                                                }
                                                viewA02.setVisibility(i2);
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("creative");
                            }
                        }
                        this.A03 = AbstractC07540Bh.A01(viewInflate, R.id._name_removed__res_0x7f0b031a);
                        this.A08 = (TextView) AbstractC07540Bh.A01(viewInflate, R.id._name_removed__res_0x7f0b08d2);
                        C34911ev c34911ev = (C34911ev) C273418w.A0D(this.A0F);
                        C24750yX.A0F(viewInflate);
                        c34911ev.A01(viewInflate, this, "quick_promotion_interstitial");
                        C0DX.A08(-279881723, iA02);
                        return viewInflate;
                    }
                    str = "buttonLayout";
                }
                throw C0RU.createAndThrow();
            }
            str = "socialContextTextView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1632116900);
        super.onDestroy();
        this.A0C = null;
        ((C34699Gdr) this.A0H.getValue()).AEA();
        C0DX.A08(-1805542415, iA02);
    }
}

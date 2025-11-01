package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Lzq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46420Lzq extends LT0 implements CallerContextable {
    public static final String __redex_internal_original_name = "MDSQuickPromotionInterstitialFragment";
    public C0M4 A00;
    public QuickPromotionDefinition A01;
    public Context A02;

    @Override // p000X.LT0, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = requireContext();
        QuickPromotionDefinition quickPromotionDefinition = this.A03;
        if (quickPromotionDefinition == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = quickPromotionDefinition;
        this.A00 = C273318u.A01(requireContext(), 66203);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(598011756);
        C24750yX.A0G(layoutInflater, 0);
        LithoView lithoView = new LithoView(layoutInflater.getContext());
        C0DX.A08(-431581921, iA02);
        return lithoView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ImmutableList immutableListBuild;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) view;
        C41681s6 c41681s6 = lithoView.A0A;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        try {
            QuickPromotionDefinition quickPromotionDefinition = this.A01;
            if (quickPromotionDefinition != null) {
                QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.A05().imageParams;
                if (imageParameters == null || imageParameters.uri == null) {
                    fragmentActivityRequireActivity.finish();
                    return;
                }
                QuickPromotionDefinition quickPromotionDefinition2 = this.A01;
                if (quickPromotionDefinition2 != null) {
                    QuickPromotionDefinition.ImageParameters imageParameters2 = quickPromotionDefinition2.A05().imageParams;
                    CAa cAa = new CAa(null, null, null, imageParameters2 != null ? imageParameters2.uri : null);
                    LFS lfs = new LFS(this, 9);
                    QuickPromotionDefinition quickPromotionDefinition3 = this.A01;
                    if (quickPromotionDefinition3 != null) {
                        String str = quickPromotionDefinition3.title;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = quickPromotionDefinition3.content;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = "";
                        if (quickPromotionDefinition3.primaryAction != null) {
                            throw AnonymousClass001.A0R("title");
                        }
                        QuickPromotionDefinition.Action action = quickPromotionDefinition3.secondaryAction;
                        String str4 = (action == null || (str3 = action.title) != null) ? str3 : "";
                        ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList = quickPromotionDefinition3.bulletList;
                        if (immutableList == null || immutableList.isEmpty()) {
                            immutableListBuild = null;
                        } else {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            QuickPromotionDefinition quickPromotionDefinition4 = this.A01;
                            if (quickPromotionDefinition4 != null) {
                                ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList2 = quickPromotionDefinition4.bulletList;
                                C24750yX.A0F(immutableList2);
                                int size = immutableList2.size();
                                for (int i = 0; i < size; i++) {
                                    QuickPromotionDefinition quickPromotionDefinition5 = this.A01;
                                    if (quickPromotionDefinition5 != null) {
                                        ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList3 = quickPromotionDefinition5.bulletList;
                                        C24750yX.A0F(immutableList3);
                                        QuickPromotionDefinition.ImageParameters imageParameters3 = immutableList3.get(i).icon;
                                        String str5 = imageParameters3 != null ? imageParameters3.uri : null;
                                        QuickPromotionDefinition quickPromotionDefinition6 = this.A01;
                                        if (quickPromotionDefinition6 != null) {
                                            ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList4 = quickPromotionDefinition6.bulletList;
                                            C24750yX.A0F(immutableList4);
                                            QuickPromotionDefinition.ImageParameters imageParameters4 = immutableList4.get(i).dark_icon;
                                            String str6 = imageParameters4 != null ? imageParameters4.uri : null;
                                            if (str5 != null && str6 != null) {
                                                C33291be c33291be = new C33291be();
                                                c33291be.A01 = str5;
                                                c33291be.A00 = str6;
                                                C33331bj c33331bjA00 = c33291be.A00();
                                                QuickPromotionDefinition quickPromotionDefinition7 = this.A01;
                                                if (quickPromotionDefinition7 != null) {
                                                    ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList5 = quickPromotionDefinition7.bulletList;
                                                    C24750yX.A0F(immutableList5);
                                                    String str7 = immutableList5.get(i).title;
                                                    QuickPromotionDefinition quickPromotionDefinition8 = this.A01;
                                                    if (quickPromotionDefinition8 != null) {
                                                        ImmutableList<QuickPromotionDefinition.BulletListItem> immutableList6 = quickPromotionDefinition8.bulletList;
                                                        C24750yX.A0F(immutableList6);
                                                        String str8 = immutableList6.get(i).subtitle;
                                                        C0M4 c0m4 = this.A00;
                                                        C24750yX.A0F(c0m4);
                                                        builder.add((Object) new BSR(null, C29V.A09, C29T.A0D, str7, str8, (String) ECF.A0v(c0m4).CsK(c33331bjA00)));
                                                    }
                                                }
                                            }
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    }
                                }
                                immutableListBuild = builder.build();
                            }
                        }
                        BW5 bw5 = new BW5(new BT7(ViewOnClickListenerC48818NbV.A00(this, 96), str4.length() != 0 ? ViewOnClickListenerC48818NbV.A00(this, 97) : null, "", str4), cAa, str2, null, str, immutableListBuild, true, true);
                        C0M4 c0m42 = this.A00;
                        C24750yX.A0F(c0m42);
                        Object obj = c0m42.get();
                        C24750yX.A0C(obj);
                        C25014Bp5 c25014Bp5 = new C25014Bp5(null, CJ9.A02, bw5, null, (MigColorScheme) obj, false);
                        C0M4 c0m43 = this.A00;
                        C24750yX.A0F(c0m43);
                        C18P.A11(lithoView, ECF.A0v(c0m43));
                        C24750yX.A0F(c41681s6);
                        C0M4 c0m44 = this.A00;
                        C24750yX.A0F(c0m44);
                        Object obj2 = c0m44.get();
                        C24750yX.A0C(obj2);
                        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                        c93934aXA05.A2T((MigColorScheme) obj2);
                        c93934aXA05.A2V(lfs);
                        c93934aXA05.A2a(false);
                        C93914aV c93914aVA2N = c93934aXA05.A2N();
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2P(c93914aVA2N);
                        c26uA01.A2P(c25014Bp5);
                        lithoView.A11(c26uA01.A00);
                        return;
                    }
                }
            }
            C24750yX.A0O("_quickPromotionDefinition");
        } catch (IllegalArgumentException e) {
            C18960nH.A0J(__redex_internal_original_name, "Exception when parsing client side params", e);
            fragmentActivityRequireActivity.finish();
        }
    }
}

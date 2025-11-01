package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterButton;

/* renamed from: X.Iax */
/* loaded from: classes8.dex */
public final class C38839Iax extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "GroupShareStyleRenderer";
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        C273418w.A0G(this.A02);
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C39223Ijg c39223Ijg = new C39223Ijg(context);
        c39223Ijg.A06 = (C5LB) AbstractC272018e.A05(49277);
        c39223Ijg.A04 = C273318u.A00(100122);
        c39223Ijg.A05 = C273518x.A00(3);
        c39223Ijg.A0E(C01932._name_removed__res_0x7f1e0276);
        c39223Ijg.A03 = AbstractC36436HSr.A0S(c39223Ijg, R.id._name_removed__res_0x7f0b099d);
        c39223Ijg.A01 = ECG.A08(c39223Ijg, R.id._name_removed__res_0x7f0b099f);
        c39223Ijg.A00 = ECG.A08(c39223Ijg, R.id._name_removed__res_0x7f0b0993);
        c39223Ijg.A02 = ECG.A08(c39223Ijg, R.id._name_removed__res_0x7f0b0995);
        c39223Ijg.A07 = (BetterButton) AbstractC07540Bh.A02(c39223Ijg, R.id._name_removed__res_0x7f0b0057);
        c39223Ijg.setOrientation(1);
        c39223Ijg.setBackgroundResource(android.R.color.white);
        c39223Ijg.setMinimumWidth(C01882._name_removed__res_0x7f1900b7);
        return new C38824Iai(c39223Ijg);
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        String strA0n;
        String strA0m;
        TextView textView;
        String str;
        TextView textView2;
        I8V i8vBHs;
        Enum enumA0h;
        String strA0l;
        TextView textView3;
        String string;
        I8V i8vBHs2;
        Resources resources;
        int i;
        BetterButton betterButton;
        String str2;
        String str3;
        BetterButton betterButton2;
        String strA0k;
        int i2;
        HT4 ht4A0J;
        String strA0q;
        I8V i8vBHs3;
        String strA0k2;
        Object[] objArrA1Z;
        I8V i8vBHs4;
        HT4 ht4A0J2;
        HT4 ht4A0Q;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, jo0);
        C24750yX.A0G(interfaceC22304AjR, 2);
        C273418w.A0G(this.A02);
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.groups.xmashare.GroupAttachmentView");
        C39223Ijg c39223Ijg = (C39223Ijg) view;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        String string2 = null;
        if (c118265hNBG0 != null && (i8vBHs4 = c118265hNBG0.BHs()) != null) {
            HT4 ht4A0J3 = C18N.A0J(i8vBHs4, C58462jc.class, 178851754, 601782663);
            if (ht4A0J3 != null && (ht4A0J2 = C18N.A0J(ht4A0J3, C58462jc.class, 106642994, 888413356)) != null && (ht4A0Q = ECF.A0Q(ht4A0J2, C58462jc.class, -574947120)) != null) {
                strA0n = ht4A0Q.A0n();
            }
            String str4 = "coverPhoto";
            if (strA0n == null) {
                FbDraweeView fbDraweeView = c39223Ijg.A03;
                if (fbDraweeView != null) {
                    fbDraweeView.A03(1.9f);
                    FbDraweeView fbDraweeView2 = c39223Ijg.A03;
                    if (fbDraweeView2 != null) {
                        fbDraweeView2.setVisibility(0);
                        FbDraweeView fbDraweeView3 = c39223Ijg.A03;
                        if (fbDraweeView3 != null) {
                            fbDraweeView3.A08(C0C4.A04(strA0n), C39223Ijg.A08);
                            String string3 = null;
                            if (c118265hNBG0 != null || (i8vBHs3 = c118265hNBG0.BHs()) == null) {
                                strA0m = null;
                            } else {
                                HT4 ht4 = (HT4) i8vBHs3.A0W(C38026I4t.class, 856305789, 69076575, -1756769590);
                                EnumC39962Ixj enumC39962Ixj = ht4 != null ? (EnumC39962Ixj) ht4.A0h(EnumC39962Ixj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 66080167) : null;
                                int iOrdinal = enumC39962Ixj == null ? -1 : enumC39962Ixj.ordinal();
                                int iA01 = 0;
                                if (iOrdinal != -1) {
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        TreeJNI treeJNIA0L = ht4.A0L(493691089, C38024I4r.class, 1223931847);
                                        if (treeJNIA0L != null) {
                                            iA01 = AbstractC22354AkF.A01(treeJNIA0L);
                                        }
                                    } else {
                                        TreeJNI treeJNIA0L2 = ht4.A0L(1776946735, C38025I4s.class, 430338210);
                                        if (treeJNIA0L2 != null) {
                                            iA01 = AbstractC22354AkF.A01(treeJNIA0L2);
                                        }
                                    }
                                }
                                TreeJNI treeJNIA0L3 = i8vBHs3.A0L(-1420507592, C58462jc.class, 1403766506);
                                Integer numValueOf = treeJNIA0L3 != null ? Integer.valueOf(AbstractC22354AkF.A01(treeJNIA0L3)) : null;
                                if (iA01 <= 0 || numValueOf == null) {
                                    strA0m = i8vBHs3.A0m();
                                } else {
                                    TextView textView4 = c39223Ijg.A00;
                                    str = "groupInfo";
                                    if (textView4 != null) {
                                        textView4.setVisibility(0);
                                        int iIntValue = numValueOf.intValue();
                                        TextView textView5 = c39223Ijg.A00;
                                        if (iIntValue > 0) {
                                            if (textView5 != null) {
                                                strA0k2 = AbstractC93744aC.A0k(c39223Ijg.getResources(), 2132023356);
                                                objArrA1Z = AnonymousClass001.A1a(numValueOf, iA01);
                                                textView5.setText(StringLocaleUtil.A00(strA0k2, objArrA1Z));
                                                if (c118265hNBG0 == null || (strA0q = c118265hNBG0.A0q()) == null || strA0q.length() == 0) {
                                                    textView2 = c39223Ijg.A01;
                                                    if (textView2 != null) {
                                                        textView2.setVisibility(8);
                                                        if (c118265hNBG0 == null) {
                                                            i8vBHs = null;
                                                        } else {
                                                            i8vBHs = c118265hNBG0.BHs();
                                                            if (i8vBHs == null) {
                                                                enumA0h = i8vBHs.A0h(EnumC40003IyS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1534755209);
                                                                HT4 ht4A0J4 = C18N.A0J(i8vBHs, C58462jc.class, -534224892, 1507963560);
                                                                if (ht4A0J4 != null && (ht4A0J = C18N.A0J(ht4A0J4, C58462jc.class, 1960030857, 1228998642)) != null) {
                                                                    strA0l = ht4A0J.A0l();
                                                                }
                                                                if (strA0l == null) {
                                                                    TextView textView6 = c39223Ijg.A02;
                                                                    if (textView6 != null) {
                                                                        textView6.setVisibility(0);
                                                                        textView3 = c39223Ijg.A02;
                                                                        if (textView3 != null) {
                                                                            Resources resources2 = c39223Ijg.getResources();
                                                                            String strA0k3 = AbstractC93744aC.A0k(resources2, 2132023309);
                                                                            Enum enumA0h2 = i8vBHs.A0h(EnumC32486FMe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1941332754);
                                                                            if (enumA0h2 == EnumC32486FMe.OPEN) {
                                                                                i2 = 2132023392;
                                                                            } else if (enumA0h2 == EnumC32486FMe.CLOSED) {
                                                                                i2 = 2132023391;
                                                                            } else if (enumA0h2 == EnumC32486FMe.SECRET) {
                                                                                i2 = 2132023393;
                                                                            } else {
                                                                                strA0k = "";
                                                                                string = StringLocaleUtil.A00(strA0k3, strA0l, strA0k);
                                                                                textView3.setText(string);
                                                                                i8vBHs2 = c118265hNBG0 == null ? c118265hNBG0.BHs() : null;
                                                                                str4 = "actionButton";
                                                                                if (i8vBHs2 != null) {
                                                                                    str2 = C39223Ijg.A09;
                                                                                    str3 = "storyAttachment or storyAttachment.getTarget() returned null.";
                                                                                } else {
                                                                                    EnumC40003IyS enumC40003IyS = (EnumC40003IyS) i8vBHs2.A0h(EnumC40003IyS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1534755209);
                                                                                    if (enumC40003IyS == null) {
                                                                                        str2 = C39223Ijg.A09;
                                                                                        str3 = "fragment.getViewerJoinState() returned null.";
                                                                                    } else {
                                                                                        BetterButton betterButton3 = c39223Ijg.A07;
                                                                                        if (betterButton3 != null) {
                                                                                            betterButton3.setVisibility(0);
                                                                                            BetterButton betterButton4 = c39223Ijg.A07;
                                                                                            if (betterButton4 != null) {
                                                                                                betterButton4.setEnabled(zA0Q);
                                                                                                int iOrdinal2 = enumC40003IyS.ordinal();
                                                                                                if (iOrdinal2 == 2) {
                                                                                                    resources = c39223Ijg.getResources();
                                                                                                    string3 = resources.getString(2132023351);
                                                                                                    i = 2132023418;
                                                                                                } else if (iOrdinal2 != 3) {
                                                                                                    if (iOrdinal2 == 5) {
                                                                                                        Resources resources3 = c39223Ijg.getResources();
                                                                                                        string3 = resources3.getString(2132023406);
                                                                                                        string2 = resources3.getString(2132023406);
                                                                                                        BetterButton betterButton5 = c39223Ijg.A07;
                                                                                                        if (betterButton5 != null) {
                                                                                                            betterButton5.setEnabled(false);
                                                                                                        }
                                                                                                    } else if (iOrdinal2 == 4) {
                                                                                                        resources = c39223Ijg.getResources();
                                                                                                        i = 2132023418;
                                                                                                        string3 = resources.getString(2132023418);
                                                                                                    }
                                                                                                    betterButton = c39223Ijg.A07;
                                                                                                    if (betterButton != null) {
                                                                                                        betterButton.setText(string3);
                                                                                                        String strA0m2 = i8vBHs2.A0m();
                                                                                                        BetterButton betterButton6 = c39223Ijg.A07;
                                                                                                        if (betterButton6 != null) {
                                                                                                            betterButton6.setOnClickListener(new K00(enumC40003IyS, fbUserSession, c39223Ijg, c118265hNBG0, string2, strA0m2, string3));
                                                                                                            if (c118265hNBG0 == null) {
                                                                                                                c39223Ijg.setOnClickListener(new K08(3, c118265hNBG0, c39223Ijg, fbUserSession));
                                                                                                                return;
                                                                                                            }
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    resources = c39223Ijg.getResources();
                                                                                                    string3 = resources.getString(2132023351);
                                                                                                    i = 2132023406;
                                                                                                }
                                                                                                string2 = resources.getString(i);
                                                                                                betterButton = c39223Ijg.A07;
                                                                                                if (betterButton != null) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C18960nH.A0E(str2, str3);
                                                                                betterButton2 = c39223Ijg.A07;
                                                                                if (betterButton2 != null) {
                                                                                    betterButton2.setVisibility(8);
                                                                                    if (c118265hNBG0 == null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            strA0k = AbstractC93744aC.A0k(resources2, i2);
                                                                            string = StringLocaleUtil.A00(strA0k3, strA0l, strA0k);
                                                                            textView3.setText(string);
                                                                            if (c118265hNBG0 == null) {
                                                                            }
                                                                            str4 = "actionButton";
                                                                            if (i8vBHs2 != null) {
                                                                            }
                                                                            C18960nH.A0E(str2, str3);
                                                                            betterButton2 = c39223Ijg.A07;
                                                                            if (betterButton2 != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                    C24750yX.A0O("inviteInfo");
                                                                } else {
                                                                    EnumC40003IyS enumC40003IyS2 = EnumC40003IyS.MEMBER;
                                                                    TextView textView7 = c39223Ijg.A02;
                                                                    if (enumA0h == enumC40003IyS2) {
                                                                        if (textView7 != null) {
                                                                            textView7.setVisibility(0);
                                                                            textView3 = c39223Ijg.A02;
                                                                            if (textView3 != null) {
                                                                                string = c39223Ijg.getResources().getString(2132023274);
                                                                                textView3.setText(string);
                                                                                if (c118265hNBG0 == null) {
                                                                                }
                                                                                str4 = "actionButton";
                                                                                if (i8vBHs2 != null) {
                                                                                }
                                                                                C18960nH.A0E(str2, str3);
                                                                                betterButton2 = c39223Ijg.A07;
                                                                                if (betterButton2 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (textView7 != null) {
                                                                        textView7.setVisibility(8);
                                                                        if (c118265hNBG0 == null) {
                                                                        }
                                                                        str4 = "actionButton";
                                                                        if (i8vBHs2 != null) {
                                                                        }
                                                                        C18960nH.A0E(str2, str3);
                                                                        betterButton2 = c39223Ijg.A07;
                                                                        if (betterButton2 != null) {
                                                                        }
                                                                    }
                                                                    C24750yX.A0O("inviteInfo");
                                                                }
                                                            }
                                                            strA0l = null;
                                                            if (strA0l == null) {
                                                            }
                                                        }
                                                        enumA0h = null;
                                                        strA0l = null;
                                                        if (strA0l == null) {
                                                        }
                                                    }
                                                    C24750yX.A0O("groupTitle");
                                                } else {
                                                    TextView textView8 = c39223Ijg.A01;
                                                    if (textView8 != null) {
                                                        textView8.setVisibility(0);
                                                        TextView textView9 = c39223Ijg.A01;
                                                        if (textView9 != null) {
                                                            textView9.setText(strA0q);
                                                            i8vBHs = c118265hNBG0.BHs();
                                                            if (i8vBHs == null) {
                                                                enumA0h = null;
                                                            }
                                                            strA0l = null;
                                                            if (strA0l == null) {
                                                            }
                                                        }
                                                    }
                                                    C24750yX.A0O("groupTitle");
                                                }
                                            }
                                        } else if (textView5 != null) {
                                            strA0k2 = AbstractC93744aC.A0k(c39223Ijg.getResources(), 2132023357);
                                            objArrA1Z = AnonymousClass001.A1Z(iA01);
                                            textView5.setText(StringLocaleUtil.A00(strA0k2, objArrA1Z));
                                            if (c118265hNBG0 == null) {
                                                textView2 = c39223Ijg.A01;
                                                if (textView2 != null) {
                                                }
                                                C24750yX.A0O("groupTitle");
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str);
                                }
                            }
                            C18960nH.A0P(C39223Ijg.A09, "Invalid arguments for bindGroupInfo in group xmashare groupId: %s", strA0m);
                            textView = c39223Ijg.A00;
                            if (textView != null) {
                                str = "groupInfo";
                                C24750yX.A0O(str);
                            } else {
                                textView.setVisibility(8);
                                if (c118265hNBG0 == null) {
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str4);
            } else {
                FbDraweeView fbDraweeView4 = c39223Ijg.A03;
                if (fbDraweeView4 != null) {
                    fbDraweeView4.setVisibility(8);
                    String string32 = null;
                    if (c118265hNBG0 != null) {
                        strA0m = null;
                        C18960nH.A0P(C39223Ijg.A09, "Invalid arguments for bindGroupInfo in group xmashare groupId: %s", strA0m);
                        textView = c39223Ijg.A00;
                        if (textView != null) {
                        }
                    }
                }
                C24750yX.A0O(str4);
            }
            throw C0RU.createAndThrow();
        }
        C18960nH.A0E(C39223Ijg.A09, "bindImage, storyAttachment or storyAttachment.getTarget() is null.");
        strA0n = null;
        String str42 = "coverPhoto";
        if (strA0n == null) {
        }
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPaymentInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IkL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39245IkL extends HTS implements InterfaceC164317lx {
    public InterfaceC187048r6 A00;
    public C41659JlI A01;
    public C48663NFh A02;
    public C6UO A03;
    public C40863JVp A04;
    public J7Q A05;
    public C41711JmG A06;
    public InterfaceC44560Kyg A07;
    public RoundedCornersFrameLayout A08;
    public BetterTextView A09;

    public static final void A00(C39245IkL c39245IkL) {
        InterfaceC44560Kyg interfaceC44560Kyg;
        InterfaceC187048r6 interfaceC187048r6 = c39245IkL.A00;
        if (interfaceC187048r6 == null || (interfaceC44560Kyg = c39245IkL.A07) == null) {
            return;
        }
        interfaceC44560Kyg.D5X(interfaceC187048r6.AcU(EnumC84603wV.A02, C0RG.A00));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0153  */
    @Override // p000X.InterfaceC164317lx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AC1(C181488gO c181488gO) throws Resources.NotFoundException {
        RoundedCornersFrameLayout roundedCornersFrameLayout;
        C40972Ja1 c40972Ja1A01;
        C48663NFh c48663NFh;
        MFC mfc;
        String str;
        String str2;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        HT4 ht4A0J;
        String strA0v;
        String strA0k;
        String strA0v2;
        HT4 ht4A0J2;
        ImmutableList immutableList;
        C24750yX.A0G(c181488gO, 0);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        Message message = c181488gO.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        String str3 = null;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
            if (genericAdminMessageInfo != null) {
                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                if (genericAdminMessageExtensibleData == null || genericAdminMessageInfo.A09 != ECE.A00(7)) {
                    str3 = genericAdminMessageInfo.A09;
                    if (str3 == ECE.A00(25)) {
                    }
                } else {
                    GroupPaymentInfoProperties groupPaymentInfoProperties = (GroupPaymentInfoProperties) genericAdminMessageExtensibleData;
                    if (groupPaymentInfoProperties == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41659JlI c41659JlI = this.A01;
                    if (c41659JlI == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    BetterTextView betterTextView = this.A09;
                    if (betterTextView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    RoundedCornersFrameLayout roundedCornersFrameLayout2 = this.A08;
                    if (roundedCornersFrameLayout2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    InterfaceC187048r6 interfaceC187048r6 = this.A00;
                    String str4 = groupPaymentInfoProperties.A04;
                    C24750yX.A0B(str4);
                    c41659JlI.A01(roundedCornersFrameLayout2, interfaceC187048r6, message, betterTextView, str4);
                    c40972Ja1A01 = this.A06.A01(this.A00, message);
                    boolean z = groupPaymentInfoProperties.A0A;
                    RoundedCornersFrameLayout roundedCornersFrameLayout3 = this.A08;
                    if (z) {
                        if (roundedCornersFrameLayout3 != null) {
                            roundedCornersFrameLayout3.setVisibility(0);
                        }
                        J7Q j7q = this.A05;
                        if (j7q == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        InterfaceC44560Kyg interfaceC44560Kyg = this.A07;
                        if (interfaceC44560Kyg == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        j7q.A00(fbUserSessionA0H, null, c40972Ja1A01, interfaceC44560Kyg);
                        N2Z n2zA00 = this.A04.A00(c40972Ja1A01);
                        C6UO c6uo = this.A03;
                        MZp mZpA00 = NEc.A00(n2zA00, "init");
                        mZpA00.A09(groupPaymentInfoProperties.A08);
                        c6uo.A05(LBI.RECEIVE, mZpA00);
                        c48663NFh = this.A02;
                        mfc = MFC.A06;
                        str = LBG.A0M.analyticsModule;
                        str2 = groupPaymentInfoProperties.A06;
                        c48663NFh.A01(c40972Ja1A01.A04, mfc, str, str2);
                    } else {
                        AbstractC93754aD.A17(roundedCornersFrameLayout3);
                    }
                }
            } else if (str3 == ECE.A00(25)) {
                C41659JlI c41659JlI2 = this.A01;
                if (c41659JlI2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                BetterTextView betterTextView2 = this.A09;
                if (betterTextView2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                RoundedCornersFrameLayout roundedCornersFrameLayout4 = this.A08;
                if (roundedCornersFrameLayout4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC187048r6 interfaceC187048r62 = this.A00;
                String str5 = message.A0F().A00;
                if (str5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c41659JlI2.A01(roundedCornersFrameLayout4, interfaceC187048r62, message, betterTextView2, str5);
                roundedCornersFrameLayout = this.A08;
                if (roundedCornersFrameLayout != null) {
                    roundedCornersFrameLayout.setVisibility(8);
                }
            }
        } else {
            c40972Ja1A01 = this.A06.A02(this.A00, message);
            if (c40972Ja1A01.A0B != null || i8vBHs.getBooleanValue(-42667926) || ((immutableList = c40972Ja1A01.A0D) != null && AbstractC165607oQ.A1b(immutableList))) {
                RoundedCornersFrameLayout roundedCornersFrameLayout5 = this.A08;
                if (roundedCornersFrameLayout5 != null) {
                    roundedCornersFrameLayout5.setVisibility(0);
                }
                C41659JlI c41659JlI3 = this.A01;
                if (c41659JlI3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                BetterTextView betterTextView3 = this.A09;
                if (betterTextView3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                View view = this.A08;
                C24750yX.A0F(view);
                InterfaceC187048r6 interfaceC187048r63 = this.A00;
                C24750yX.A0G(view, 1);
                HT4 ht4A0J3 = C18N.A0J(i8vBHs, C58462jc.class, 779040376, -1150380081);
                if (AbstractC29281Ij.A0A((ht4A0J3 == null || (ht4A0J2 = C18N.A0J(ht4A0J3, C58462jc.class, -542699657, 1243290012)) == null) ? null : ht4A0J2.A0k())) {
                    String strA0t = i8vBHs.A0t(-577939665);
                    if (strA0t == null || i8vBHs.getBooleanValue(-42667926)) {
                        betterTextView3.setVisibility(8);
                        int iA03 = AbstractC165627oS.A03(betterTextView3.getContext());
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(view);
                        marginLayoutParamsA0V.setMargins(iA03, 0, iA03, 0);
                        view.setLayoutParams(marginLayoutParamsA0V);
                    } else {
                        c41659JlI3.A01(view, interfaceC187048r63, message, betterTextView3, strA0t);
                    }
                } else {
                    if (ht4A0J3 == null || (ht4A0J = C18N.A0J(ht4A0J3, C58462jc.class, -542699657, 1243290012)) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    HT4 ht4A0J4 = C18N.A0J(ht4A0J, I8B.class, -1422950858, 1156700751);
                    if (ht4A0J4 == null || (strA0v2 = ht4A0J4.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(22), 109780401)) == null) {
                        strA0v = null;
                        strA0k = ht4A0J.A0k();
                        if (strA0k != null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0v3 = ht4A0J.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723);
                        Context context = betterTextView3.getContext();
                        AbstractC33465Fq4.A00(context, strA0v3);
                        C41659JlI.A00(view, interfaceC187048r63, message, c41659JlI3, betterTextView3, Integer.valueOf(AbstractC33465Fq4.A00(context, strA0v)), strA0k, ht4A0J4 != null ? ht4A0J4.A0q() : null, ht4A0J.A0t(1332813845));
                    } else {
                        int iHashCode = strA0v2.hashCode();
                        if (iHashCode == -1986416409) {
                            if (strA0v2.equals("NORMAL")) {
                                strA0v = ht4A0J.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723);
                            }
                            strA0k = ht4A0J.A0k();
                            if (strA0k != null) {
                            }
                        } else if (iHashCode != 403216866) {
                            if (iHashCode == 759959187 && strA0v2.equals("DESCRUCTIVE")) {
                                strA0v = "RED";
                            }
                            strA0k = ht4A0J.A0k();
                            if (strA0k != null) {
                            }
                        } else {
                            if (strA0v2.equals("PRIMARY")) {
                                strA0v = "BLUE";
                            }
                            strA0k = ht4A0J.A0k();
                            if (strA0k != null) {
                            }
                        }
                    }
                }
                J7Q j7q2 = this.A05;
                if (j7q2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC44560Kyg interfaceC44560Kyg2 = this.A07;
                C24750yX.A0F(interfaceC44560Kyg2);
                j7q2.A00(fbUserSessionA0H, null, c40972Ja1A01, interfaceC44560Kyg2);
                this.A03.A05(LBI.RECEIVE, NEc.A00(this.A04.A00(c40972Ja1A01), "init"));
                c48663NFh = this.A02;
                mfc = MFC.A09;
                str = LBG.A0M.analyticsModule;
                str2 = c40972Ja1A01.A0H;
                c48663NFh.A01(c40972Ja1A01.A04, mfc, str, str2);
            } else {
                roundedCornersFrameLayout = this.A08;
                C24750yX.A0F(roundedCornersFrameLayout);
                roundedCornersFrameLayout.setVisibility(8);
            }
        }
        A00(this);
    }

    @Override // p000X.InterfaceC164317lx
    public void D0n(C6TN c6tn) {
        C24750yX.A0G(c6tn, 0);
        C41659JlI c41659JlI = this.A01;
        if (c41659JlI == null) {
            throw AnonymousClass001.A0O();
        }
        c41659JlI.A00 = c6tn;
    }

    @Override // p000X.InterfaceC164317lx
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        this.A00 = interfaceC187048r6;
        A00(this);
    }
}

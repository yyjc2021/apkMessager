package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleMediaView;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleThemeView;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;

/* renamed from: X.Iju, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39228Iju extends CustomLinearLayout implements InterfaceC44560Kyg, CallerContextable {
    public static final String __redex_internal_original_name = "P2pPaymentBubbleViewV1";
    public ViewGroup A00;
    public ViewGroup A01;
    public ViewGroup A02;
    public C1D3 A03;
    public C0M4 A04;
    public PaymentBubbleMediaView A05;
    public PaymentBubbleThemeView A06;
    public DollarIconEditText A07;
    public BetterTextView A08;
    public BetterTextView A09;
    public BetterTextView A0A;
    public BetterTextView A0B;
    public BetterTextView A0C;

    /* JADX WARN: Removed duplicated region for block: B:103:0x0303  */
    @Override // p000X.InterfaceC44560Kyg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ABc(C118265hN c118265hN, C40968JZx c40968JZx, InterfaceC44561Kyh interfaceC44561Kyh) {
        K0A k0a;
        boolean z;
        int i;
        int color;
        int iHashCode;
        C39240IkD c39240IkD;
        int iA00;
        int iHashCode2;
        View view;
        TreeJNI treeJNIA0L;
        if (interfaceC44561Kyh != null) {
            k0a = new K0A(interfaceC44561Kyh, this, 63);
            this.A01.setOnClickListener(k0a);
        } else {
            k0a = null;
        }
        C45908LmE c45908LmE = c40968JZx.A04;
        PaymentBubbleThemeView paymentBubbleThemeView = this.A06;
        if (c45908LmE != null) {
            paymentBubbleThemeView.setVisibility(0);
            this.A06.A0F(c45908LmE);
            z = false;
        } else {
            paymentBubbleThemeView.setVisibility(8);
            z = true;
        }
        C58462jc c58462jc = c40968JZx.A01;
        PaymentBubbleMediaView paymentBubbleMediaView = this.A05;
        if (c58462jc != null) {
            paymentBubbleMediaView.setVisibility(0);
            this.A05.A0F(c58462jc);
            this.A06.setVisibility(8);
            z = false;
        } else {
            paymentBubbleMediaView.setVisibility(8);
        }
        ImmutableList immutableList = c40968JZx.A06;
        if (immutableList != null) {
            ImmutableList immutableList2 = c40968JZx.A05;
            if (!immutableList2.isEmpty() || (immutableList.size() == 1 && "NATIVE_TEMPLATE".equals(AbstractC165607oQ.A0G(immutableList, 0).A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleComponentType", 1370341692)))) {
                z = false;
            }
            this.A02.setVisibility(0);
            this.A00.setVisibility(8);
            Context context = getContext();
            AbstractC93744aC.A17(context);
            this.A02.removeAllViews();
            C40283J8d c40283J8d = c40968JZx.A02;
            ViewGroup viewGroup = this.A02;
            AbstractC165617oR.A11(viewGroup, c40283J8d != null ? c40283J8d.A01 : viewGroup.getContext().getColor(C01872._name_removed__res_0x7f180003));
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C38021I4o c38021I4o = (C38021I4o) it.next();
                String strA0v = c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleComponentType", 1370341692);
                if (strA0v != null) {
                    if (strA0v.equals("TEXT")) {
                        ViewGroup viewGroup2 = this.A02;
                        if (c40283J8d != null) {
                            String strA0v2 = c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723);
                            iA00 = (strA0v2 == null || (iHashCode2 = strA0v2.hashCode()) == 63281119 || iHashCode2 != 963677704 || !strA0v2.equals(ECE.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1))) ? c40283J8d.A03 : c40283J8d.A04;
                            c39240IkD = new C39240IkD(context);
                        } else {
                            c39240IkD = new C39240IkD(context);
                            iA00 = AbstractC33465Fq4.A00(context, c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723));
                        }
                        C39240IkD.A00(c38021I4o, c39240IkD, iA00);
                        viewGroup2.addView(c39240IkD);
                    } else if (strA0v.equals("AMOUNT")) {
                        HT4 ht4A0J = C18N.A0J(c38021I4o, C58462jc.class, -1413853096, -1016043196);
                        if (ht4A0J != null) {
                            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05d7, this.A02, false);
                            Parcelable.Creator creator = CurrencyAmount.CREATOR;
                            String strA0t = ht4A0J.A0t(575402001);
                            CurrencyAmount currencyAmount = new CurrencyAmount(strA0t, new BigDecimal(ht4A0J.A0t(-1413853096)));
                            DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b032d);
                            dollarIconEditText.A04(strA0t);
                            dollarIconEditText.A03(currencyAmount.A03(C0RG.A0N, this.A03.A04()));
                            dollarIconEditText.setColor(c40283J8d != null ? c40283J8d.A02 : AbstractC33465Fq4.A00(context, c38021I4o.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleTextColor", 94842723)));
                            K0A.A02(dollarIconEditText, interfaceC44561Kyh, this, 64);
                            view = viewInflate;
                            this.A02.addView(view);
                        }
                    } else if (strA0v.equals("IMAGE")) {
                        HT4 ht4 = (HT4) c38021I4o.A0W(I6E.class, 1640021813, 659802460, -1710738071);
                        if (ht4 != null && ht4.A0R(I6D.class, 1485908799) != null) {
                            FbDraweeView fbDraweeView = (FbDraweeView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05d8, this.A02, false);
                            fbDraweeView.A08(Uri.parse(ECF.A0Q(ht4, I6D.class, 1485908799).A0n()), AbstractC93744aC.A0C(this));
                            fbDraweeView.A03((float) ht4.getDoubleValue(-115006108));
                            fbDraweeView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            view = fbDraweeView;
                            this.A02.addView(view);
                        }
                    } else if (strA0v.equals("NATIVE_TEMPLATE") && (treeJNIA0L = c38021I4o.A0L(-2041474690, I8U.class, -1682063580)) != null) {
                        LithoView lithoView = new LithoView(context);
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                        C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6A0L);
                        c38393IJqA05.A2P((InterfaceC44641L0b) AbstractC41082Jbr.A00(treeJNIA0L, C124755u4.class, -534778733));
                        C38677IUs c38677IUsA2N = c38393IJqA05.A2N();
                        ComponentTree componentTree = lithoView.A00;
                        if (componentTree == null) {
                            AbstractC165627oS.A1J(ComponentTree.A01(c38677IUsA2N, c41681s6A0L), lithoView, false);
                            view = lithoView;
                        } else {
                            componentTree.A0L(c38677IUsA2N);
                            view = lithoView;
                        }
                        this.A02.addView(view);
                    }
                }
            }
            if (!immutableList2.isEmpty()) {
                ViewGroup viewGroup3 = (ViewGroup) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05d5, this.A02, false);
                this.A02.addView(viewGroup3);
                for (I8B i8b : AbstractC29301Ir.A05(immutableList2)) {
                    CurrencyAmount currencyAmountA00 = c40968JZx.A00();
                    TextView textView = (TextView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05d6, viewGroup3, false);
                    if (c40283J8d != null) {
                        color = c40283J8d.A02;
                    } else {
                        String strA0v3 = i8b.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(22), 109780401);
                        if (strA0v3 == null || (iHashCode = strA0v3.hashCode()) == -1986416409 || iHashCode != 403216866) {
                            i = C01872._name_removed__res_0x7f1800da;
                            color = context.getColor(i);
                        } else {
                            boolean zEquals = strA0v3.equals("PRIMARY");
                            i = C01872._name_removed__res_0x7f180001;
                            if (!zEquals) {
                            }
                            color = context.getColor(i);
                        }
                    }
                    textView.setTextColor(color);
                    AbstractC36435HSq.A1S(textView);
                    textView.setText(i8b.A0q());
                    textView.setOnClickListener(new ViewOnClickListenerC42241Jzy(10, i8b, interfaceC44561Kyh, currencyAmountA00, this));
                    viewGroup3.addView(textView);
                    if (AbstractC44809L6o.A00(247).equals(i8b.AXD())) {
                        C35291fi c35291fi = (C35291fi) this.A04.get();
                        if (C37650HuP.A00 == null) {
                            synchronized (C37650HuP.class) {
                                if (C37650HuP.A00 == null) {
                                    C37650HuP.A00 = new C37650HuP(c35291fi);
                                }
                            }
                        }
                        AbstractC62122ri abstractC62122riA3q = C37650HuP.A00.A00.A3q("mfs_p2p_see_claim_money");
                        if (abstractC62122riA3q.A0C()) {
                            abstractC62122riA3q.A03();
                        }
                    }
                }
            }
            z = false;
        } else {
            this.A00.setVisibility(0);
            this.A02.setVisibility(8);
            C40283J8d c40283J8d2 = c40968JZx.A02;
            ViewGroup viewGroup4 = this.A01;
            AbstractC165617oR.A11(viewGroup4, c40283J8d2 != null ? c40283J8d2.A01 : viewGroup4.getContext().getColor(C01872._name_removed__res_0x7f180003));
            String str = c40968JZx.A0C;
            z = str == null && c40968JZx.A0D == null;
            DollarIconEditText dollarIconEditText2 = this.A07;
            CurrencyAmount currencyAmountA002 = c40968JZx.A00();
            dollarIconEditText2.A04(currencyAmountA002.A00);
            this.A07.A03(currencyAmountA002.A03(C0RG.A0N, this.A03.A04()));
            DollarIconEditText dollarIconEditText3 = this.A07;
            dollarIconEditText3.setColor(C41962JsX.A00(dollarIconEditText3.getContext()));
            this.A07.setOnClickListener(k0a);
            FacepileView facepileView = (FacepileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0806);
            facepileView.A06(c40968JZx.A07);
            int iIntValue = c40968JZx.A09.intValue();
            if (facepileView.A01 != iIntValue) {
                facepileView.A01 = iIntValue;
                facepileView.requestLayout();
                facepileView.invalidate();
            }
            this.A08.setText(c40968JZx.A0A);
            this.A0B.setText(c40968JZx.A0E);
            this.A0C.setVisibility(8);
            BetterTextView betterTextView = this.A09;
            if (str != null) {
                betterTextView.setVisibility(0);
                this.A09.setText(str);
            } else {
                betterTextView.setVisibility(8);
            }
            String str2 = c40968JZx.A0D;
            BetterTextView betterTextView2 = this.A0A;
            if (str2 != null) {
                betterTextView2.setVisibility(0);
                this.A0A.setText(str2);
            } else {
                betterTextView2.setVisibility(8);
            }
            K0A.A02(this.A09, interfaceC44561Kyh, this, 65);
            K0A.A02(this.A0A, interfaceC44561Kyh, this, 66);
        }
        if (z) {
            int iA0J = AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f190009);
            ViewGroup viewGroup5 = this.A01;
            viewGroup5.setPadding(viewGroup5.getPaddingLeft(), this.A01.getPaddingTop(), this.A01.getPaddingRight(), iA0J);
        } else {
            ViewGroup viewGroup6 = this.A01;
            viewGroup6.setPadding(viewGroup6.getPaddingLeft(), this.A01.getPaddingTop(), this.A01.getPaddingRight(), 0);
        }
        int iA0J2 = z ? AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f190009) : 0;
        ViewGroup viewGroup7 = this.A01;
        viewGroup7.setPadding(viewGroup7.getPaddingLeft(), iA0J2, this.A01.getPaddingRight(), this.A01.getPaddingBottom());
    }

    @Override // p000X.InterfaceC44560Kyg
    public void ABd(C40968JZx c40968JZx, InterfaceC44561Kyh interfaceC44561Kyh) {
        ABc(null, c40968JZx, interfaceC44561Kyh);
    }

    @Override // p000X.InterfaceC44560Kyg
    public void D5X(int i) {
        this.A09.setTextColor(i);
        this.A0A.setTextColor(i);
        this.A07.setColor(i);
    }
}

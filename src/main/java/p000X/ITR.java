package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44094Kqz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39915Iwy A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C41627Jki A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C57162hE A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Object A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public ITR() {
        super("FDSTextInputImpl");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        boolean z = ((C38718IWh) AbstractC165617oR.A0K(c41681s6)).A02;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "FloatingLabelTransitionKey");
        AnonymousClass488 anonymousClass488 = C2IU.A08;
        AnonymousClass488 anonymousClass4882 = C2IU.A07;
        AnonymousClass488 anonymousClass4883 = C2IU.A06;
        AnonymousClass488 anonymousClass4884 = C2IU.A01;
        c51932RwA00.A06(anonymousClass488, anonymousClass4882, anonymousClass4883, anonymousClass4884, C2IU.A03);
        AbstractC165607oQ.A1R(c51932RwA00, JCN.A00(z ? C0RG.A0N : C0RG.A0Y));
        int iA00 = JCN.A00(z ? C0RG.A0N : C0RG.A0Y);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "TextInputTransitionKey");
        AbstractC22352AkD.A1L(c51932RwA002);
        AbstractC165607oQ.A1R(c51932RwA002, JCN.A00(z ? C0RG.A01 : C0RG.A0C));
        C179638cR c179638cR = new C179638cR(c51932RwA002, iA00);
        C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv, "ContainerTransitionKey");
        c51932RwA003.A03(anonymousClass4884);
        AbstractC165607oQ.A1R(c51932RwA003, JCN.A00(z ? C0RG.A0N : C0RG.A0Y));
        return new C123295rH(c51932RwA00, c179638cR, c51932RwA003);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0055  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        switch (c89744Gn.A01) {
            case -1974694341:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                boolean z = ((C123565ri) obj).A01;
                C24750yX.A0G(c41681s6, 0);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22361AkM.A0H(1, z), "updateState:FDSTextInputImpl.toggleFocus");
                    return null;
                }
                return null;
            case -1351902487:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                Object[] objArr = c89744Gn.A03;
                C57162hE c57162hE = (C57162hE) objArr[0];
                Object obj2 = objArr[1];
                C18O.A1L(c41681s62, 0, obj2);
                if (obj2 != EnumC39915Iwy.A02) {
                    C169037vG.A0A(c41681s62, c57162hE);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -402357605:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                Object[] objArr2 = c89744Gn.A03;
                CharSequence charSequence = (CharSequence) objArr2[0];
                CharSequence charSequence2 = (CharSequence) objArr2[1];
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                AbstractC22361AkM.A0y(3, view, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                accessibilityNodeInfo.setHintText(charSequence);
                accessibilityNodeInfo.setTooltipText(charSequence2);
                return null;
            case -58611833:
                C24750yX.A0G(c89744Gn.A00.A00, 0);
                return null;
            case 378110312:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                EditText editText = c27484Cvt.A00;
                String str = c27484Cvt.A01;
                boolean z2 = ((C38718IWh) AbstractC165617oR.A0K(c41681s63)).A01;
                if (str != null) {
                    boolean z3 = str.length() == 0;
                    if (z2 != z3) {
                        boolean z4 = str == null || str.length() == 0;
                        if (c41681s63.A02 != null) {
                            c41681s63.A0S(AbstractC22361AkM.A0H(0, z4), "updateState:FDSTextInputImpl.toggleEmptyState");
                        }
                    }
                    C1GB c1gb = c41681s63.A02;
                    if (c1gb != null && (c89744Gn2 = ((ITR) c1gb).A04) != null) {
                        C27484Cvt c27484Cvt2 = new C27484Cvt();
                        c27484Cvt2.A00 = editText;
                        c27484Cvt2.A01 = str;
                        c89744Gn2.A00(c27484Cvt2);
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x01e7, code lost:
    
        if (r0 != null) goto L210;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0574  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String string;
        Resources resources;
        int i;
        boolean z;
        String string2;
        boolean z2;
        int i2;
        String strLocaleSafe;
        List list;
        TextUtils.TruncateAt truncateAt;
        SY2 sy2;
        EnumC41571rt enumC41571rt;
        float f;
        float f2;
        float f3;
        IGZ igz;
        AbstractC88894Cm abstractC88894CmA0S;
        AbstractC88894Cm abstractC88894CmA0w;
        int i3;
        String strLocaleSafe2;
        CharSequence charSequence;
        C38718IWh c38718IWh = (C38718IWh) AbstractC165617oR.A0K(c41681s6);
        C40334JAd c40334JAd = this.A00;
        C41627Jki c41627Jki = this.A03;
        InterfaceC44094Kqz interfaceC44094Kqz = this.A01;
        EnumC39915Iwy enumC39915Iwy = this.A02;
        AbstractC88894Cm abstractC88894CmACd = null;
        CharSequence charSequence2 = this.A07;
        CharSequence charSequence3 = this.A08;
        CharSequence charSequence4 = this.A06;
        CharSequence charSequence5 = this.A09;
        Object obj = this.A0A;
        boolean z3 = this.A0B;
        String strA0O = c41681s6.A0O();
        C40334JAd c40334JAd2 = this.A00;
        CharSequence charSequence6 = this.A08;
        J8N j8n = new J8N();
        j8n.A02 = strA0O;
        j8n.A00 = c40334JAd2;
        j8n.A01 = charSequence6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListA0O = (ColorStateList) c41681s6.A0N(j8n, strA0O, 0);
        if (colorStateListA0O == null) {
            C40334JAd c40334JAd3 = this.A00;
            CharSequence charSequence7 = this.A08;
            C24750yX.A0G(c40334JAd3, 0);
            if (charSequence7 == null) {
                colorStateListA0O = ColorStateList.valueOf(0);
                C24750yX.A0C(colorStateListA0O);
            } else {
                colorStateListA0O = AbstractC36438HSt.A0O(new int[][]{AbstractC36435HSq.A1a(R.attr.state_focused), AbstractC36435HSq.A1a(-16842908)}, c40334JAd3.A00(EnumC41571rt.A1D), 0);
            }
            c41681s6.A0U(j8n, colorStateListA0O, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C40334JAd c40334JAd4 = this.A00;
        J8D j8d = new J8D();
        j8d.A01 = strA0O2;
        j8d.A00 = c40334JAd4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListA0O2 = (ColorStateList) c41681s6.A0N(j8d, strA0O2, 1);
        if (colorStateListA0O2 == null) {
            C40334JAd c40334JAd5 = this.A00;
            C24750yX.A0G(c40334JAd5, 0);
            int[][] iArr = {AbstractC36435HSq.A1a(R.attr.state_enabled), AbstractC36435HSq.A1a(-16842910)};
            EnumC41571rt enumC41571rt2 = EnumC41571rt.A1X;
            colorStateListA0O2 = AbstractC36438HSt.A0O(iArr, c40334JAd5.A00(enumC41571rt2), c40334JAd5.A00(enumC41571rt2));
            c41681s6.A0U(j8d, colorStateListA0O2, strA0O2, 1);
        }
        boolean z4 = c38718IWh.A01;
        boolean z5 = c38718IWh.A02;
        C57162hE c57162hE = c38718IWh.A00;
        C24750yX.A0G(c40334JAd, 1);
        AbstractC93764aE.A0k(2, c41627Jki, interfaceC44094Kqz, enumC39915Iwy);
        Context context = c41681s6.A0C;
        Typeface typefaceA01 = C43911wQ.A01(context, AbstractC41982JtD.A04(C41966Jsb.A02(c41681s6), EnumC40022Iym.A04));
        EnumC40084Izy enumC40084Izy = EnumC40084Izy.A03;
        if (interfaceC44094Kqz == enumC40084Izy) {
            resources = context.getResources();
            i = 2132022723;
        } else {
            if (interfaceC44094Kqz != EnumC40084Izy.A04) {
                string = null;
                if (z5) {
                    z = z4 ? false : true;
                }
                C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
                c169057vIA05.A1m(c57162hE);
                c169057vIA05.A2C("TextInputTransitionKey");
                c169057vIA05.A01.A0D = null;
                c169057vIA05.A1Q(null);
                c169057vIA05.A1b(c41681s6.A0A(ITR.class, "FDSTextInputImpl"));
                c169057vIA05.A2W(c41681s6.A07(ITR.class, "FDSTextInputImpl"));
                c169057vIA05.A01.A0L = c41681s6.A0E(ITR.class, "FDSTextInputImpl", -58611833);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                c169057vIA05.A1t(anonymousClass277, z ? 16 : 0);
                C169037vG c169037vG = c169057vIA05.A01;
                c169037vG.A0Z = null;
                c169037vG.A0S = null;
                if (charSequence4 != null || (string2 = charSequence4.toString()) == null) {
                    string2 = "";
                }
                c169057vIA05.A2Y(string2);
                c169057vIA05.A2P(r17.A00(c41681s6));
                c169057vIA05.A2T(colorStateListA0O2);
                int i4 = c41627Jki.A00;
                C169037vG c169037vG2 = c169057vIA05.A01;
                c169037vG2.A04 = i4;
                c169057vIA05.A2R(c41627Jki.A01);
                c169037vG2.A06 = c41627Jki.A02;
                c169037vG2.A02 = 0;
                c169037vG2.A0i = false;
                if (c41627Jki.A06) {
                    z2 = enumC39915Iwy != EnumC39915Iwy.A02;
                }
                c169037vG2.A0h = z2;
                c169037vG2.A01 = 48;
                AbstractC36436HSr.A1P(c169057vIA05, c41681s6, ITR.class, "FDSTextInputImpl", new Object[]{c57162hE, enumC39915Iwy});
                c169057vIA05.A2S(colorStateListA0O);
                c169057vIA05.A27(obj);
                c169057vIA05.A2X(string);
                c169057vIA05.A28(enumC39915Iwy.accessibilityRole);
                c169057vIA05.A2a(c41627Jki.A05);
                c169057vIA05.A2M(z3);
                StringBuilder sbA02 = AbstractC49542Gf.A02(charSequence2, charSequence3);
                if (interfaceC44094Kqz != enumC40084Izy) {
                    i2 = 2132022723;
                } else {
                    if (interfaceC44094Kqz != EnumC40084Izy.A04) {
                        strLocaleSafe = null;
                        c169057vIA05.A1h(c41681s6.A0G(ITR.class, "FDSTextInputImpl", new Object[]{sbA02, AbstractC49542Gf.A02(strLocaleSafe, charSequence5)}, -402357605));
                        c169057vIA05.A2A(null);
                        if (EndToEnd.isRunningEndToEndTest()) {
                            c169057vIA05.A01.A00 = C01903.text_input_transparent_cursor;
                        }
                        C24750yX.A0C(context);
                        if (!C466423l.A00(context)) {
                            if (charSequence2 != null) {
                                charSequence = charSequence2;
                                if (charSequence3 != null) {
                                }
                                c169057vIA05.A2X(charSequence);
                            }
                            charSequence = charSequence3;
                            c169057vIA05.A2X(charSequence);
                        }
                        list = c41627Jki.A04;
                        if (list != null) {
                            c169057vIA05.A2Z(list);
                        }
                        c169057vIA05.A2V((AbstractC152337Aq) C272118f.A01(66291));
                        truncateAt = c41627Jki.A03;
                        if (truncateAt != null) {
                            c169057vIA05.A01.A0E = truncateAt;
                        }
                        if (typefaceA01 != null) {
                            c169057vIA05.A01.A0C = typefaceA01;
                            AbstractC41836JqG.A00(typefaceA01, c169057vIA05, c41681s6.A0E.A02(r17.A00(c41681s6)), 0, 0);
                        }
                        sy2 = enumC39915Iwy.iconName;
                        if (sy2 == null) {
                            sy2 = ((EnumC40084Izy) interfaceC44094Kqz).iconName;
                        }
                        enumC41571rt = ((EnumC40084Izy) interfaceC44094Kqz).iconColor;
                        AbstractC88894Cm abstractC88894Cm = null;
                        if (enumC41571rt != null && sy2 != null) {
                            I1X i1x = new I1X(c41681s6);
                            i1x.A0s(sy2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            abstractC88894CmA0w = i1x.A0w(EnumC40079Izt.SIZE_20, c40334JAd, enumC41571rt);
                            if (abstractC88894CmA0w != null) {
                                abstractC88894CmA0w.A0G();
                                abstractC88894CmA0w.A0w(12.0f);
                                if (interfaceC44094Kqz == enumC40084Izy || interfaceC44094Kqz == EnumC40084Izy.A04) {
                                    if (charSequence2 == null) {
                                        i3 = 2132022724;
                                        if (interfaceC44094Kqz == enumC40084Izy) {
                                            i3 = 2132022723;
                                        }
                                    } else {
                                        i3 = 2132022722;
                                        if (interfaceC44094Kqz == enumC40084Izy) {
                                            i3 = 2132022721;
                                        }
                                    }
                                    strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe(ECG.A0v(context, i3), charSequence2);
                                } else {
                                    strLocaleSafe2 = null;
                                }
                                abstractC88894CmA0w.A2L(AbstractC49542Gf.A02(strLocaleSafe2, charSequence5));
                                abstractC88894Cm = abstractC88894CmA0w;
                            }
                        }
                        f = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00;
                        I1O i1o = new I1O(c41681s6);
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2C("ContainerTransitionKey");
                        C2G8 c2g8A01 = AnonymousClass205.A01(((AbstractC88894Cm) anonymousClass273A01).A00.A0J());
                        c2g8A01.A04 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                        c2g8A01.A0M = true;
                        anonymousClass273A01.A10(12.0f);
                        anonymousClass273A01.A1F(C0CS.A00(context, 60.0f + (2.0f * (c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G).A00 + c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00))));
                        C36995Hgk c36995HgkA09 = c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G);
                        C36995Hgk c36995HgkA092 = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        float fA06 = c40334JAd.A04.A06(EnumC40026Iyq.A0n, c41681s6);
                        f2 = c36995HgkA09.A00;
                        if (f2 != 0.0f) {
                            float fA02 = AbstractC36435HSq.A02(context, f2);
                            EnumC41571rt enumC41571rt3 = (EnumC41571rt) c36995HgkA09.A01;
                            C24750yX.A0G(enumC41571rt3, 0);
                            if (interfaceC44094Kqz == enumC40084Izy) {
                                enumC41571rt3 = EnumC41571rt.A0z;
                            }
                            int iA00 = c40334JAd.A00(enumC41571rt3);
                            arrayListA0t.add(0, Float.valueOf(fA02));
                            arrayListA0t2.add(0, Integer.valueOf(iA00));
                        }
                        f3 = c36995HgkA092.A00;
                        if (f3 != 0.0f) {
                            float fA022 = AbstractC36435HSq.A02(context, f3);
                            EnumC41571rt enumC41571rt4 = (EnumC41571rt) c36995HgkA092.A01;
                            C24750yX.A0G(enumC41571rt4, 1);
                            if (interfaceC44094Kqz == enumC40084Izy && z5) {
                                enumC41571rt4 = EnumC41571rt.A10;
                            }
                            int iA002 = c40334JAd.A00(enumC41571rt4);
                            arrayListA0t.add(0, Float.valueOf(fA022));
                            arrayListA0t2.add(0, Integer.valueOf(iA002));
                        }
                        int iA01 = z3 ? c40334JAd.A01(c40334JAd.A01) : c40334JAd.A00(EnumC41571rt.A0K);
                        float[] fArrA01 = QTZ.A01(arrayListA0t);
                        int[] iArrA04 = C1TD.A04(arrayListA0t2);
                        C24750yX.A0C(iArrA04);
                        C37129Hj0 c37129Hj0 = new C37129Hj0();
                        c37129Hj0.A05 = fArrA01;
                        c37129Hj0.A06 = iArrA04;
                        c37129Hj0.A01 = iA01;
                        c37129Hj0.A00 = fA06;
                        Paint paintA0U = AbstractC36435HSq.A0U();
                        c37129Hj0.A03 = paintA0U;
                        c37129Hj0.A02 = fArrA01.length;
                        Paint.Style style = Paint.Style.FILL;
                        paintA0U.setStyle(style);
                        paintA0U.setAntiAlias(true);
                        Paint paintA0U2 = AbstractC36435HSq.A0U();
                        c37129Hj0.A04 = paintA0U2;
                        paintA0U2.setStyle(style);
                        paintA0U2.setAntiAlias(true);
                        paintA0U2.setColor(iA01);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass273A01.A1Q(c37129Hj0);
                        anonymousClass273A01.A0W(1.0f);
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A0Y(1.0f);
                        c26uA01.A2S(!z ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START);
                        if (typefaceA01 != null) {
                            EnumC41571rt enumC41571rt5 = (interfaceC44094Kqz == enumC40084Izy || !z5) ? EnumC41571rt.A20 : EnumC41571rt.A2L;
                            if (charSequence2 == null) {
                                igz = null;
                            } else {
                                IV5 iv5 = new IV5();
                                igz = new IGZ(iv5, c41681s6, 0, 0);
                                igz.A03 = new String[]{"label", "newLabelState", "textColor", "typeface"};
                                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                                igz.A02 = bitSetA1D;
                                igz.A00 = iv5;
                                igz.A01 = c41681s6;
                                bitSetA1D.clear();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                iv5.A02 = charSequence2;
                                bitSetA1D.set(0);
                                int iA003 = c40334JAd.A00(enumC41571rt5);
                                IV5 iv52 = igz.A00;
                                iv52.A00 = iA003;
                                BitSet bitSet = igz.A02;
                                bitSet.set(2);
                                iv52.A03 = z;
                                bitSet.set(1);
                                iv52.A01 = typefaceA01;
                                bitSet.set(3);
                                igz.A1o(C28u.STRETCH);
                                igz.A2C("FloatingLabelTransitionKey");
                                igz.A0Z(0.0f);
                                igz.A1B(2);
                                if (z) {
                                    AbstractC41836JqG.A00(typefaceA01, igz, C0CS.A02(context, EnumC40022Iym.A0O.A00(c41681s6)), C0CS.A00(context, 15.0f + c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00), C0CS.A00(context, 8.0f));
                                }
                            }
                        } else {
                            igz = null;
                        }
                        c26uA01.A2O(igz);
                        c169057vIA05.A25(!z ? C2GD.ABSOLUTE : C2GD.RELATIVE);
                        c169057vIA05.A0U(z ? 1.0f : 0.01f);
                        c169057vIA05.A1v(AnonymousClass277.ALL, 0.0f);
                        c26uA01.A2O(c169057vIA05);
                        anonymousClass273A01.A2O(c26uA01);
                        anonymousClass273A01.A2O(abstractC88894Cm);
                        ((AbstractC37926I0w) i1o).A04 = anonymousClass273A01;
                        i1o.A06 = c41681s6.A0F(ITR.class, "FDSTextInputImpl", new Object[]{c57162hE, enumC39915Iwy});
                        i1o.A08 = null;
                        C37911I0e c37911I0e = new C37911I0e(EnumC39897Iwg.A06, c41681s6);
                        c37911I0e.A02 = EnumC39736Iu5.A03;
                        c37911I0e.A0S(c40334JAd.A04.A05(r22));
                        i1o.A0s(c37911I0e);
                        i1o.A07 = null;
                        abstractC88894CmA0S = i1o.A0S(c40334JAd);
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A0Y(1.0f);
                        if (abstractC88894CmA0S != null) {
                            abstractC88894CmA0S.A2H(false);
                        } else {
                            abstractC88894CmA0S = null;
                        }
                        c26uA012.A2O(abstractC88894CmA0S);
                        if (charSequence5 != null && charSequence5.length() != 0) {
                            I14 i14 = new I14(c41681s6);
                            i14.A06 = charSequence5;
                            AbstractC42040JuP.A0K(EnumC41571rt.A20, i14, AbstractC42040JuP.A09(i14, EnumC40022Iym.A0O));
                            i14.A0s(AnonymousClass277.TOP, 12.0f - f);
                            i14.A0s(AnonymousClass277.START, f);
                            i14.A0s(AnonymousClass277.END, f);
                            i14.A0s(anonymousClass277, 8.0f);
                            AbstractC37931I1b.A02(i14).A1B(2);
                            abstractC88894CmACd = i14.ACd(c40334JAd);
                        }
                        c26uA012.A2O(abstractC88894CmACd);
                        c26uA012.A1B(2);
                        return c26uA012.A00;
                    }
                    i2 = 2132022724;
                }
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(ECG.A0v(context, i2), (Object) null);
                c169057vIA05.A1h(c41681s6.A0G(ITR.class, "FDSTextInputImpl", new Object[]{sbA02, AbstractC49542Gf.A02(strLocaleSafe, charSequence5)}, -402357605));
                c169057vIA05.A2A(null);
                if (EndToEnd.isRunningEndToEndTest()) {
                }
                C24750yX.A0C(context);
                if (!C466423l.A00(context)) {
                }
                list = c41627Jki.A04;
                if (list != null) {
                }
                c169057vIA05.A2V((AbstractC152337Aq) C272118f.A01(66291));
                truncateAt = c41627Jki.A03;
                if (truncateAt != null) {
                }
                if (typefaceA01 != null) {
                }
                sy2 = enumC39915Iwy.iconName;
                if (sy2 == null) {
                }
                enumC41571rt = ((EnumC40084Izy) interfaceC44094Kqz).iconColor;
                AbstractC88894Cm abstractC88894Cm2 = null;
                if (enumC41571rt != null) {
                    I1X i1x2 = new I1X(c41681s6);
                    i1x2.A0s(sy2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC88894CmA0w = i1x2.A0w(EnumC40079Izt.SIZE_20, c40334JAd, enumC41571rt);
                    if (abstractC88894CmA0w != null) {
                    }
                }
                f = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00;
                I1O i1o2 = new I1O(c41681s6);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A2C("ContainerTransitionKey");
                C2G8 c2g8A012 = AnonymousClass205.A01(((AbstractC88894Cm) anonymousClass273A012).A00.A0J());
                c2g8A012.A04 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                c2g8A012.A0M = true;
                anonymousClass273A012.A10(12.0f);
                anonymousClass273A012.A1F(C0CS.A00(context, 60.0f + (2.0f * (c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G).A00 + c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00))));
                C36995Hgk c36995HgkA093 = c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G);
                C36995Hgk c36995HgkA0922 = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                float fA062 = c40334JAd.A04.A06(EnumC40026Iyq.A0n, c41681s6);
                f2 = c36995HgkA093.A00;
                if (f2 != 0.0f) {
                }
                f3 = c36995HgkA0922.A00;
                if (f3 != 0.0f) {
                }
                if (z3) {
                }
                float[] fArrA012 = QTZ.A01(arrayListA0t3);
                int[] iArrA042 = C1TD.A04(arrayListA0t22);
                C24750yX.A0C(iArrA042);
                C37129Hj0 c37129Hj02 = new C37129Hj0();
                c37129Hj02.A05 = fArrA012;
                c37129Hj02.A06 = iArrA042;
                c37129Hj02.A01 = iA01;
                c37129Hj02.A00 = fA062;
                Paint paintA0U3 = AbstractC36435HSq.A0U();
                c37129Hj02.A03 = paintA0U3;
                c37129Hj02.A02 = fArrA012.length;
                Paint.Style style2 = Paint.Style.FILL;
                paintA0U3.setStyle(style2);
                paintA0U3.setAntiAlias(true);
                Paint paintA0U22 = AbstractC36435HSq.A0U();
                c37129Hj02.A04 = paintA0U22;
                paintA0U22.setStyle(style2);
                paintA0U22.setAntiAlias(true);
                paintA0U22.setColor(iA01);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A012.A1Q(c37129Hj02);
                anonymousClass273A012.A0W(1.0f);
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                c26uA013.A0Y(1.0f);
                c26uA013.A2S(!z ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START);
                if (typefaceA01 != null) {
                }
                c26uA013.A2O(igz);
                c169057vIA05.A25(!z ? C2GD.ABSOLUTE : C2GD.RELATIVE);
                c169057vIA05.A0U(z ? 1.0f : 0.01f);
                c169057vIA05.A1v(AnonymousClass277.ALL, 0.0f);
                c26uA013.A2O(c169057vIA05);
                anonymousClass273A012.A2O(c26uA013);
                anonymousClass273A012.A2O(abstractC88894Cm2);
                ((AbstractC37926I0w) i1o2).A04 = anonymousClass273A012;
                i1o2.A06 = c41681s6.A0F(ITR.class, "FDSTextInputImpl", new Object[]{c57162hE, enumC39915Iwy});
                i1o2.A08 = null;
                C37911I0e c37911I0e2 = new C37911I0e(EnumC39897Iwg.A06, c41681s6);
                c37911I0e2.A02 = EnumC39736Iu5.A03;
                c37911I0e2.A0S(c40334JAd.A04.A05(r22));
                i1o2.A0s(c37911I0e2);
                i1o2.A07 = null;
                abstractC88894CmA0S = i1o2.A0S(c40334JAd);
                C26u c26uA0122 = C26D.A01(c41681s6, null, 0);
                c26uA0122.A0Y(1.0f);
                if (abstractC88894CmA0S != null) {
                }
                c26uA0122.A2O(abstractC88894CmA0S);
                if (charSequence5 != null) {
                    I14 i142 = new I14(c41681s6);
                    i142.A06 = charSequence5;
                    AbstractC42040JuP.A0K(EnumC41571rt.A20, i142, AbstractC42040JuP.A09(i142, EnumC40022Iym.A0O));
                    i142.A0s(AnonymousClass277.TOP, 12.0f - f);
                    i142.A0s(AnonymousClass277.START, f);
                    i142.A0s(AnonymousClass277.END, f);
                    i142.A0s(anonymousClass277, 8.0f);
                    AbstractC37931I1b.A02(i142).A1B(2);
                    abstractC88894CmACd = i142.ACd(c40334JAd);
                }
                c26uA0122.A2O(abstractC88894CmACd);
                c26uA0122.A1B(2);
                return c26uA0122.A00;
            }
            resources = context.getResources();
            i = 2132022724;
        }
        string = resources.getString(i);
        if (z5) {
        }
        C169057vI c169057vIA052 = C169037vG.A05(c41681s6, 0);
        c169057vIA052.A1m(c57162hE);
        c169057vIA052.A2C("TextInputTransitionKey");
        c169057vIA052.A01.A0D = null;
        c169057vIA052.A1Q(null);
        c169057vIA052.A1b(c41681s6.A0A(ITR.class, "FDSTextInputImpl"));
        c169057vIA052.A2W(c41681s6.A07(ITR.class, "FDSTextInputImpl"));
        c169057vIA052.A01.A0L = c41681s6.A0E(ITR.class, "FDSTextInputImpl", -58611833);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c169057vIA052.A1t(anonymousClass2772, z ? 16 : 0);
        C169037vG c169037vG3 = c169057vIA052.A01;
        c169037vG3.A0Z = null;
        c169037vG3.A0S = null;
        if (charSequence4 != null) {
            string2 = "";
        }
        c169057vIA052.A2Y(string2);
        c169057vIA052.A2P(r17.A00(c41681s6));
        c169057vIA052.A2T(colorStateListA0O2);
        int i42 = c41627Jki.A00;
        C169037vG c169037vG22 = c169057vIA052.A01;
        c169037vG22.A04 = i42;
        c169057vIA052.A2R(c41627Jki.A01);
        c169037vG22.A06 = c41627Jki.A02;
        c169037vG22.A02 = 0;
        c169037vG22.A0i = false;
        if (c41627Jki.A06) {
        }
        c169037vG22.A0h = z2;
        c169037vG22.A01 = 48;
        AbstractC36436HSr.A1P(c169057vIA052, c41681s6, ITR.class, "FDSTextInputImpl", new Object[]{c57162hE, enumC39915Iwy});
        c169057vIA052.A2S(colorStateListA0O);
        c169057vIA052.A27(obj);
        c169057vIA052.A2X(string);
        c169057vIA052.A28(enumC39915Iwy.accessibilityRole);
        c169057vIA052.A2a(c41627Jki.A05);
        c169057vIA052.A2M(z3);
        StringBuilder sbA022 = AbstractC49542Gf.A02(charSequence2, charSequence3);
        if (interfaceC44094Kqz != enumC40084Izy) {
        }
        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(ECG.A0v(context, i2), (Object) null);
        c169057vIA052.A1h(c41681s6.A0G(ITR.class, "FDSTextInputImpl", new Object[]{sbA022, AbstractC49542Gf.A02(strLocaleSafe, charSequence5)}, -402357605));
        c169057vIA052.A2A(null);
        if (EndToEnd.isRunningEndToEndTest()) {
        }
        C24750yX.A0C(context);
        if (!C466423l.A00(context)) {
        }
        list = c41627Jki.A04;
        if (list != null) {
        }
        c169057vIA052.A2V((AbstractC152337Aq) C272118f.A01(66291));
        truncateAt = c41627Jki.A03;
        if (truncateAt != null) {
        }
        if (typefaceA01 != null) {
        }
        sy2 = enumC39915Iwy.iconName;
        if (sy2 == null) {
        }
        enumC41571rt = ((EnumC40084Izy) interfaceC44094Kqz).iconColor;
        AbstractC88894Cm abstractC88894Cm22 = null;
        if (enumC41571rt != null) {
        }
        f = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00;
        I1O i1o22 = new I1O(c41681s6);
        AnonymousClass273 anonymousClass273A0122 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A0122.A2C("ContainerTransitionKey");
        C2G8 c2g8A0122 = AnonymousClass205.A01(((AbstractC88894Cm) anonymousClass273A0122).A00.A0J());
        c2g8A0122.A04 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
        c2g8A0122.A0M = true;
        anonymousClass273A0122.A10(12.0f);
        anonymousClass273A0122.A1F(C0CS.A00(context, 60.0f + (2.0f * (c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G).A00 + c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O).A00))));
        C36995Hgk c36995HgkA0932 = c40334JAd.A04.A09(z5 ? C0RG.A0u : C0RG.A1G);
        C36995Hgk c36995HgkA09222 = c40334JAd.A04.A09(z5 ? C0RG.A15 : C0RG.A1O);
        ArrayList arrayListA0t32 = AnonymousClass001.A0t();
        ArrayList arrayListA0t222 = AnonymousClass001.A0t();
        float fA0622 = c40334JAd.A04.A06(EnumC40026Iyq.A0n, c41681s6);
        f2 = c36995HgkA0932.A00;
        if (f2 != 0.0f) {
        }
        f3 = c36995HgkA09222.A00;
        if (f3 != 0.0f) {
        }
        if (z3) {
        }
        float[] fArrA0122 = QTZ.A01(arrayListA0t32);
        int[] iArrA0422 = C1TD.A04(arrayListA0t222);
        C24750yX.A0C(iArrA0422);
        C37129Hj0 c37129Hj022 = new C37129Hj0();
        c37129Hj022.A05 = fArrA0122;
        c37129Hj022.A06 = iArrA0422;
        c37129Hj022.A01 = iA01;
        c37129Hj022.A00 = fA0622;
        Paint paintA0U32 = AbstractC36435HSq.A0U();
        c37129Hj022.A03 = paintA0U32;
        c37129Hj022.A02 = fArrA0122.length;
        Paint.Style style22 = Paint.Style.FILL;
        paintA0U32.setStyle(style22);
        paintA0U32.setAntiAlias(true);
        Paint paintA0U222 = AbstractC36435HSq.A0U();
        c37129Hj022.A04 = paintA0U222;
        paintA0U222.setStyle(style22);
        paintA0U222.setAntiAlias(true);
        paintA0U222.setColor(iA01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A0122.A1Q(c37129Hj022);
        anonymousClass273A0122.A0W(1.0f);
        C26u c26uA0132 = C26D.A01(c41681s6, null, 0);
        c26uA0132.A0Y(1.0f);
        c26uA0132.A2S(!z ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START);
        if (typefaceA01 != null) {
        }
        c26uA0132.A2O(igz);
        c169057vIA052.A25(!z ? C2GD.ABSOLUTE : C2GD.RELATIVE);
        c169057vIA052.A0U(z ? 1.0f : 0.01f);
        c169057vIA052.A1v(AnonymousClass277.ALL, 0.0f);
        c26uA0132.A2O(c169057vIA052);
        anonymousClass273A0122.A2O(c26uA0132);
        anonymousClass273A0122.A2O(abstractC88894Cm22);
        ((AbstractC37926I0w) i1o22).A04 = anonymousClass273A0122;
        i1o22.A06 = c41681s6.A0F(ITR.class, "FDSTextInputImpl", new Object[]{c57162hE, enumC39915Iwy});
        i1o22.A08 = null;
        C37911I0e c37911I0e22 = new C37911I0e(EnumC39897Iwg.A06, c41681s6);
        c37911I0e22.A02 = EnumC39736Iu5.A03;
        c37911I0e22.A0S(c40334JAd.A04.A05(r22));
        i1o22.A0s(c37911I0e22);
        i1o22.A07 = null;
        abstractC88894CmA0S = i1o22.A0S(c40334JAd);
        C26u c26uA01222 = C26D.A01(c41681s6, null, 0);
        c26uA01222.A0Y(1.0f);
        if (abstractC88894CmA0S != null) {
        }
        c26uA01222.A2O(abstractC88894CmA0S);
        if (charSequence5 != null) {
        }
        c26uA01222.A2O(abstractC88894CmACd);
        c26uA01222.A1B(2);
        return c26uA01222.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38718IWh();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0011  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        C38718IWh c38718IWh = (C38718IWh) abstractC64162vT;
        CharSequence charSequence = this.A06;
        C57162hE c57162hE = this.A05;
        if (charSequence != null) {
            z = charSequence.equals("");
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (c57162hE == null) {
            c57162hE = new C57162hE();
        }
        c38718IWh.A01 = boolValueOf.booleanValue();
        c38718IWh.A00 = c57162hE;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null, Boolean.valueOf(this.A0B), null, this.A06, null, this.A07, this.A08, null, null, this.A01, this.A09, this.A05, this.A03, null, this.A02, this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}

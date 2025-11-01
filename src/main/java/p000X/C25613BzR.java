package p000X;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25613BzR extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27644CzF A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25613BzR() {
        super("ThemeCustomizationPickerCustomThemeSection");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0250 A[PHI: r18
      0x0250: PHI (r18v1 android.net.Uri) = (r18v0 android.net.Uri), (r18v0 android.net.Uri), (r18v8 android.net.Uri) binds: [B:110:0x024a, B:111:0x024c, B:72:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0203  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        int i;
        Integer num;
        Uri uri;
        ShapeDrawable shapeDrawable;
        boolean z;
        boolean z2;
        C1GE c1ge;
        Class<C25613BzR> cls;
        String str;
        int i2;
        int iIntValue;
        int iIntValue2;
        String string;
        switch (c89744Gn.A01) {
            case -1301844214:
                C4AQ c4aq = c89744Gn.A00.A01;
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c89744Gn.A03[0];
                C25613BzR c25613BzR = (C25613BzR) c4aq;
                CXl cXl = c25613BzR.A03;
                C27644CzF c27644CzF = c25613BzR.A02;
                C24750yX.A0G(cXl, 1);
                if (threadThemeInfo != null) {
                    String strBLV = threadThemeInfo.BLV();
                    C24750yX.A0C(strBLV);
                    Integer[] numArrA00 = C0RG.A00(9);
                    int length = numArrA00.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            Integer num2 = numArrA00[i3];
                            if (!C24750yX.areEqual(AnonymousClass856.A00(num2), strBLV)) {
                                i3++;
                            } else if (num2 != null && ((iIntValue = num2.intValue()) == 7 || iIntValue == 8)) {
                                if (c27644CzF != null) {
                                    c27644CzF.A04(cXl, threadThemeInfo, num2, true);
                                    return null;
                                }
                            }
                        }
                    }
                    if (c27644CzF != null) {
                        c27644CzF.A02();
                        return null;
                    }
                }
                return null;
            case -235350043:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) c89744Gn.A03[0];
                C25613BzR c25613BzR2 = (C25613BzR) c4aq2;
                CXl cXl2 = c25613BzR2.A03;
                C27644CzF c27644CzF2 = c25613BzR2.A02;
                ThreadKey threadKey = c25613BzR2.A01;
                boolean z3 = c25613BzR2.A09;
                String str2 = c25613BzR2.A06;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(cXl2, 1);
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                if (z3) {
                    AbstractC272018e.A05(69529);
                    Long lValueOf = threadThemeInfo2 != null ? Long.valueOf(threadThemeInfo2.A0S) : null;
                    C24750yX.A0G(fbUserSessionA09, 0);
                    if (lValueOf == null || (string = lValueOf.toString()) == null) {
                        string = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    D0J.A00(fbUserSessionA09, "branded_chat_theme_picker", "click", "theme", str2, C18O.A0x("theme", string));
                }
                if (threadThemeInfo2 != null) {
                    String strBLV2 = threadThemeInfo2.BLV();
                    C24750yX.A0C(strBLV2);
                    Integer[] numArrA002 = C0RG.A00(9);
                    int length2 = numArrA002.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            Integer num3 = numArrA002[i4];
                            if (!C24750yX.areEqual(AnonymousClass856.A00(num3), strBLV2)) {
                                i4++;
                            } else if (num3 != null && ((iIntValue2 = num3.intValue()) == 7 || iIntValue2 == 8)) {
                                if (c27644CzF2 != null) {
                                    c27644CzF2.A04(cXl2, threadThemeInfo2, num3, false);
                                    return null;
                                }
                            }
                        }
                    }
                    cXl2.A00(fbUserSessionA09, threadKey, threadThemeInfo2);
                    return null;
                }
                return null;
            case 1463818325:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C44101wk c44101wk = (C44101wk) c1gf2.A00;
                BTI bti = (BTI) ((C2QO) obj).A01;
                C25613BzR c25613BzR3 = (C25613BzR) c4aq3;
                C27772D3i c27772D3i = c25613BzR3.A00;
                ThreadThemeInfo threadThemeInfo3 = c25613BzR3.A04;
                boolean z4 = c25613BzR3.A08;
                boolean z5 = c25613BzR3.A07;
                C24750yX.A0G(c44101wk, 0);
                C18O.A1N(c27772D3i, 1, bti);
                Number number = (Number) bti.A01;
                ThreadThemeInfo threadThemeInfo4 = (ThreadThemeInfo) bti.A00;
                int iIntValue3 = number.intValue();
                if (iIntValue3 == 1) {
                    i = 2132021281;
                } else {
                    if (iIntValue3 != 2) {
                        if (threadThemeInfo4 == null || (strA0P = threadThemeInfo4.A0f) == null) {
                            i = 2132021249;
                        }
                        num = C0RG.A00;
                        Object[] objArr = null;
                        if (number == num || threadThemeInfo4 == null) {
                            uri = null;
                            if (number == num || threadThemeInfo4 == null) {
                                shapeDrawable = null;
                            }
                            z = false;
                            if (number != num) {
                                z2 = false;
                            } else {
                                z2 = true;
                                if (!C24750yX.areEqual(threadThemeInfo4 != null ? Long.valueOf(threadThemeInfo4.A0S) : null, threadThemeInfo3 != null ? Long.valueOf(threadThemeInfo3.A0S) : null)) {
                                }
                            }
                            Drawable drawable = iIntValue3 != 1 ? iIntValue3 != 2 ? null : c27772D3i.A0S : c27772D3i.A0P;
                            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                            anonymousClass273A01.A2S(EnumC49622Gn.SPACE_EVENLY);
                            if (threadThemeInfo4 != null && threadThemeInfo4.A0V != null) {
                                z = true;
                            }
                            C24750yX.A0G(strA0P, 2);
                            C25188Brt c25188Brt = new C25188Brt();
                            c25188Brt.A03 = c27772D3i;
                            c25188Brt.A04 = strA0P;
                            c25188Brt.A02 = uri;
                            c25188Brt.A01 = shapeDrawable;
                            c25188Brt.A08 = z2;
                            c25188Brt.A06 = z;
                            c25188Brt.A07 = z4;
                            c25188Brt.A00 = drawable;
                            c25188Brt.A05 = z5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            anonymousClass273A01.A2P(c25188Brt);
                            if (number == C0RG.A01) {
                                c1ge = C1GE.A03;
                                cls = C25613BzR.class;
                                str = "ThemeCustomizationPickerCustomThemeSection";
                                i2 = 1979409932;
                            } else if (number == C0RG.A0C) {
                                c1ge = C1GE.A03;
                                cls = C25613BzR.class;
                                str = "ThemeCustomizationPickerCustomThemeSection";
                                i2 = 1641944213;
                            } else {
                                objArr = new Object[]{threadThemeInfo4};
                                c1ge = C1GE.A03;
                                cls = C25613BzR.class;
                                str = "ThemeCustomizationPickerCustomThemeSection";
                                i2 = -235350043;
                                if (z2) {
                                    i2 = -1301844214;
                                }
                            }
                            anonymousClass273A01.A1a(AbstractC90174Ip.A05(c1ge, c44101wk, cls, str, objArr, i2));
                            return AbstractC22354AkF.A0d(anonymousClass273A01.A00, c2q5A0X);
                        }
                        uri = threadThemeInfo4.A0Y;
                        if (threadThemeInfo4.A0Y == null) {
                            D4D d4d = D4D.A01;
                            int[] iArrA00 = AbstractC69073Ef.A00(threadThemeInfo4);
                            Resources resourcesA09 = AbstractC165607oQ.A09(c44101wk);
                            int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f1900f8);
                            resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19002d);
                            int length3 = iArrA00.length;
                            Preconditions.checkArgument(!AnonymousClass001.A1O(length3));
                            if (length3 > 1) {
                                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArrA00);
                                gradientDrawable.setShape(0);
                                gradientDrawable.setSize(dimensionPixelSize, dimensionPixelSize);
                                gradientDrawable.setGradientType(0);
                                shapeDrawable = gradientDrawable;
                            } else {
                                int i5 = iArrA00[0];
                                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RectShape());
                                shapeDrawable2.setPadding(D4D.A00);
                                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, shapeDrawable2, i5);
                                shapeDrawable = shapeDrawable2;
                            }
                        }
                        z = false;
                        if (number != num) {
                        }
                        if (iIntValue3 != 1) {
                        }
                        C2Q5 c2q5A0X2 = AbstractC22352AkD.A0X();
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c44101wk, null);
                        anonymousClass273A012.A2S(EnumC49622Gn.SPACE_EVENLY);
                        if (threadThemeInfo4 != null) {
                            z = true;
                        }
                        C24750yX.A0G(strA0P, 2);
                        C25188Brt c25188Brt2 = new C25188Brt();
                        c25188Brt2.A03 = c27772D3i;
                        c25188Brt2.A04 = strA0P;
                        c25188Brt2.A02 = uri;
                        c25188Brt2.A01 = shapeDrawable;
                        c25188Brt2.A08 = z2;
                        c25188Brt2.A06 = z;
                        c25188Brt2.A07 = z4;
                        c25188Brt2.A00 = drawable;
                        c25188Brt2.A05 = z5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass273A012.A2P(c25188Brt2);
                        if (number == C0RG.A01) {
                        }
                        anonymousClass273A012.A1a(AbstractC90174Ip.A05(c1ge, c44101wk, cls, str, objArr, i2));
                        return AbstractC22354AkF.A0d(anonymousClass273A012.A00, c2q5A0X2);
                    }
                    i = 2132034017;
                }
                String strA0P = c44101wk.A0P(i);
                num = C0RG.A00;
                Object[] objArr2 = null;
                if (number == num) {
                    uri = null;
                    if (number == num) {
                    }
                    shapeDrawable = null;
                }
                z = false;
                if (number != num) {
                }
                if (iIntValue3 != 1) {
                }
                C2Q5 c2q5A0X22 = AbstractC22352AkD.A0X();
                AnonymousClass273 anonymousClass273A0122 = AbstractC474926y.A01(c44101wk, null);
                anonymousClass273A0122.A2S(EnumC49622Gn.SPACE_EVENLY);
                if (threadThemeInfo4 != null) {
                }
                C24750yX.A0G(strA0P, 2);
                C25188Brt c25188Brt22 = new C25188Brt();
                c25188Brt22.A03 = c27772D3i;
                c25188Brt22.A04 = strA0P;
                c25188Brt22.A02 = uri;
                c25188Brt22.A01 = shapeDrawable;
                c25188Brt22.A08 = z2;
                c25188Brt22.A06 = z;
                c25188Brt22.A07 = z4;
                c25188Brt22.A00 = drawable;
                c25188Brt22.A05 = z5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A0122.A2P(c25188Brt22);
                if (number == C0RG.A01) {
                }
                anonymousClass273A0122.A1a(AbstractC90174Ip.A05(c1ge, c44101wk, cls, str, objArr2, i2));
                return AbstractC22354AkF.A0d(anonymousClass273A0122.A00, c2q5A0X22);
            case 1641944213:
                C25613BzR c25613BzR4 = (C25613BzR) c89744Gn.A00.A01;
                C27644CzF c27644CzF3 = c25613BzR4.A02;
                CXl cXl3 = c25613BzR4.A03;
                C24750yX.A0G(cXl3, 2);
                if (c27644CzF3 != null) {
                    c27644CzF3.A03(cXl3);
                    return null;
                }
                return null;
            case 1979409932:
                C27644CzF c27644CzF4 = ((C25613BzR) c89744Gn.A00.A01).A02;
                if (c27644CzF4 != null) {
                    c27644CzF4.A01();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A05;
        C24750yX.A0I(c44101wk, immutableList);
        return AbstractC22362AkN.A0h(AbstractC22352AkD.A0W(), c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C25613BzR.class, "ThemeCustomizationPickerCustomThemeSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25613BzR c25613BzR = (C25613BzR) abstractC874845h;
                String str = this.A06;
                String str2 = c25613BzR.A06;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                ThreadThemeInfo threadThemeInfo = this.A04;
                ThreadThemeInfo threadThemeInfo2 = c25613BzR.A04;
                if (threadThemeInfo != null) {
                    if (!threadThemeInfo.equals(threadThemeInfo2)) {
                        return false;
                    }
                } else if (threadThemeInfo2 != null) {
                    return false;
                }
                C27644CzF c27644CzF = this.A02;
                C27644CzF c27644CzF2 = c25613BzR.A02;
                if (c27644CzF != null) {
                    if (!c27644CzF.equals(c27644CzF2)) {
                        return false;
                    }
                } else if (c27644CzF2 != null) {
                    return false;
                }
                if (this.A07 == c25613BzR.A07 && this.A08 == c25613BzR.A08 && this.A09 == c25613BzR.A09) {
                    C27772D3i c27772D3i = this.A00;
                    C27772D3i c27772D3i2 = c25613BzR.A00;
                    if (c27772D3i != null) {
                        if (!c27772D3i.equals(c27772D3i2)) {
                            return false;
                        }
                    } else if (c27772D3i2 != null) {
                        return false;
                    }
                    CXl cXl = this.A03;
                    CXl cXl2 = c25613BzR.A03;
                    if (cXl != null) {
                        if (!cXl.equals(cXl2)) {
                            return false;
                        }
                    } else if (cXl2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A05;
                    ImmutableList immutableList2 = c25613BzR.A05;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A01;
                    ThreadKey threadKey2 = c25613BzR.A01;
                    if (threadKey != null) {
                        if (!threadKey.equals(threadKey2)) {
                            return false;
                        }
                    } else if (threadKey2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

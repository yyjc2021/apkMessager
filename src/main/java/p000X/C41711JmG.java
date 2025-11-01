package p000X;

import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPaymentInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JmG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41711JmG {
    public final JQS A01 = (JQS) AbstractC272018e.A07(FbInjector.A00(), 115119);
    public final NEc A00 = (NEc) C272118f.A01(132108);

    public static C40283J8d A00(InterfaceC187048r6 interfaceC187048r6) {
        if (interfaceC187048r6 == null || interfaceC187048r6.B0P() == null || !C0BV.A01(interfaceC187048r6.B0P().BHB())) {
            return null;
        }
        int iB7S = interfaceC187048r6.B0P().B7S();
        int iAeB = interfaceC187048r6.B0P().AeB();
        int iB7S2 = interfaceC187048r6.B0P().B7S();
        int iB7S3 = interfaceC187048r6.B0P().B7S();
        int iBCT = interfaceC187048r6.B0P().BCT();
        C40283J8d c40283J8d = new C40283J8d();
        c40283J8d.A00 = iB7S;
        c40283J8d.A01 = iAeB;
        c40283J8d.A02 = iB7S2;
        c40283J8d.A03 = iB7S3;
        c40283J8d.A04 = iBCT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40283J8d;
    }

    public C40972Ja1 A01(InterfaceC187048r6 interfaceC187048r6, Message message) {
        C40834JUl c40834JUl;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        CurrencyAmount currencyAmount;
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null || (genericAdminMessageExtensibleData = genericAdminMessageInfo.A03) == null) {
            c40834JUl = new C40834JUl();
        } else {
            GroupPaymentInfoProperties groupPaymentInfoProperties = (GroupPaymentInfoProperties) genericAdminMessageExtensibleData;
            c40834JUl = new C40834JUl();
            c40834JUl.A0J = groupPaymentInfoProperties.A06;
            C45909LmF c45909LmF = groupPaymentInfoProperties.A02;
            if (c45909LmF == null) {
                currencyAmount = null;
            } else {
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                currencyAmount = new CurrencyAmount(c45909LmF.A0t(575402001), c45909LmF.getIntValue(-565489467));
            }
            c40834JUl.A05 = currencyAmount;
            JQS jqs = this.A01;
            C58462jc c58462jc = groupPaymentInfoProperties.A01;
            c40834JUl.A0C = c58462jc == null ? null : ECI.A0f((C48332Ba) jqs.A01.get(), c58462jc.A0m());
            c40834JUl.A0L = groupPaymentInfoProperties.A07;
            ImmutableList immutableListA00 = JQS.A00(groupPaymentInfoProperties.A03);
            c40834JUl.A0G = immutableListA00;
            C2N6.A07(immutableListA00, "individualRequests");
            c40834JUl.A01 = groupPaymentInfoProperties.A00;
            c40834JUl.A0I = AbstractC165617oR.A0j(message.A0V);
            c40834JUl.A0M = message.A1q;
            c40834JUl.A07 = A00(interfaceC187048r6);
        }
        return new C40972Ja1(c40834JUl);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40972Ja1 A02(InterfaceC187048r6 interfaceC187048r6, Message message) {
        C40834JUl c40834JUl;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        HT4 ht4;
        String strA0m;
        HT4 ht4A0J;
        CurrencyAmount currencyAmount;
        I6E i6e;
        ImmutableList immutableListBuild;
        Uri uriA04;
        String strA0t;
        HT4 ht4A0J2;
        Tree result;
        TreeBuilderJNI treeBuilderJNI;
        TreeBuilderJNI treeBuilderJNI2;
        Tree result2;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            c40834JUl = new C40834JUl();
        } else {
            HT4 ht4A0J3 = C18N.A0J(i8vBHs, C58462jc.class, 779040376, -1150380081);
            if (ht4A0J3 == null) {
                ht4 = null;
                ImmutableList.Builder builder = ImmutableList.builder();
                if (ht4 != null) {
                    C4GG c4ggA0T = AbstractC36440HSv.A0T(ht4, C38021I4o.class, -447446250, -572350219);
                    while (c4ggA0T.hasNext()) {
                        TreeJNI treeJNI = (TreeJNI) c4ggA0T.next();
                        if (treeJNI == null) {
                            result = null;
                        } else if (treeJNI.isValidGraphServicesJNIModel()) {
                            result = treeJNI.reinterpret(C38021I4o.class, -572350219);
                        } else {
                            String typeName = treeJNI.getTypeName();
                            if (typeName != null && (treeJNI instanceof Tree) && treeJNI.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, -572350219, treeJNI)) != null) {
                                result = treeBuilderJNI.getResult(C38021I4o.class, -572350219);
                            }
                        }
                        builder.add((Object) result);
                    }
                }
                c40834JUl = new C40834JUl();
                strA0m = i8vBHs.A0m();
                if (strA0m == null) {
                    strA0m = i8vBHs.A0t(1612888564);
                }
                c40834JUl.A0J = strA0m;
                ht4A0J = C18N.A0J(i8vBHs, C45909LmF.class, -1413853096, -1710392982);
                if (ht4A0J == null) {
                    currencyAmount = null;
                } else {
                    Parcelable.Creator creator = CurrencyAmount.CREATOR;
                    currencyAmount = new CurrencyAmount(ht4A0J.A0t(575402001), Long.parseLong(ht4A0J.A0t(1776758148)));
                }
                c40834JUl.A05 = currencyAmount;
                JQS jqs = this.A01;
                C58462jc c58462jcA0K = C18N.A0K(i8vBHs, 693933948, 684260477);
                c40834JUl.A0C = c58462jcA0K == null ? null : ECI.A0f((C48332Ba) jqs.A01.get(), c58462jcA0K.A0m());
                C58462jc c58462jcA0K2 = C18N.A0K(i8vBHs, 693933935, 684260477);
                c40834JUl.A0B = c58462jcA0K2 == null ? null : ECI.A0f((C48332Ba) jqs.A01.get(), c58462jcA0K2.A0m());
                c40834JUl.A0L = i8vBHs.A0t(1708924178);
                C45908LmE c45908LmEBAQ = i8vBHs.BAQ();
                i6e = null;
                c40834JUl.A09 = c45908LmEBAQ == null ? null : C45908LmE.A00(c45908LmEBAQ);
                ImmutableList immutableListA0c = i8vBHs.A0c(1290401053, C58462jc.class, 1129561912);
                c40834JUl.A03 = immutableListA0c.isEmpty() ? null : C58462jc.A04((C58462jc) C18N.A0p(immutableListA0c));
                ImmutableList immutableListA00 = JQS.A00(i8vBHs.A0c(-19805526, C38102I7r.class, -228116867));
                c40834JUl.A0G = immutableListA00;
                C2N6.A07(immutableListA00, "individualRequests");
                c40834JUl.A01 = i8vBHs.BAP();
                HT4 ht4A0J4 = C18N.A0J(i8vBHs, C58462jc.class, -905962955, -1753023504);
                c40834JUl.A0D = ht4A0J4 == null ? null : ECI.A0f((C48332Ba) jqs.A01.get(), ht4A0J4.A0m());
                HT4 ht4A0J5 = C18N.A0J(i8vBHs, C58462jc.class, 64273241, -1361159115);
                c40834JUl.A0A = ht4A0J5 == null ? null : ECI.A0f((C48332Ba) jqs.A01.get(), ht4A0J5.A0m());
                c40834JUl.A02 = (EnumC56804SWm) i8vBHs.A0h(EnumC56804SWm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1605199558);
                String str = "";
                if (ht4A0J3 != null) {
                    String strA0t2 = ht4A0J3.A0t(1231640094);
                    if (!TextUtils.isEmpty(strA0t2)) {
                        str = strA0t2;
                        break;
                    }
                    ImmutableList immutableListA0c2 = ht4A0J3.A0c(-447446250, C38021I4o.class, -572350219);
                    if (!immutableListA0c2.isEmpty()) {
                        C4GG it = immutableListA0c2.iterator();
                        while (it.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it);
                            if ("TEXT".equals(ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLP2PBubbleComponentType", 1370341692))) {
                                strA0t2 = ht4A0V.A0k();
                                str = strA0t2;
                                break;
                            }
                        }
                    }
                }
                c40834JUl.A0K = str;
                HT4 ht4A0J6 = C18N.A0J(i8vBHs, C58462jc.class, 1601200328, -1327077282);
                c40834JUl.A0N = ht4A0J6 == null ? null : ht4A0J6.A0t(-818097916);
                if (ht4 == null) {
                    immutableListBuild = ImmutableList.m410of();
                } else {
                    ImmutableList immutableListA0c3 = ht4.A0c(-1161803523, I8B.class, 1156700751);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG it2 = immutableListA0c3.iterator();
                    while (it2.hasNext()) {
                        builder2.add((Object) I8B.A00((I8B) it2.next()));
                    }
                    immutableListBuild = builder2.build();
                }
                c40834JUl.A0E = immutableListBuild;
                c40834JUl.A0F = ht4 == null ? null : builder.build();
                c40834JUl.A04 = ht4 == null ? null : I8B.A00((I8B) ht4.A0L(-503080909, I8B.class, 1156700751));
                c40834JUl.A0I = AbstractC165617oR.A0j(message.A0V);
                c40834JUl.A0M = message.A1q;
                c40834JUl.A06 = this.A00.A01(ht4 == null ? null : ht4.A0t(1985161049));
                c40834JUl.A07 = A00(interfaceC187048r6);
                if (ht4 != null && (ht4A0J2 = C18N.A0J(ht4, C58462jc.class, -1332194002, 891002820)) != null) {
                    i6e = (I6E) ht4A0J2.A0K(1640021813, I6E.class, -1710738071);
                }
                c40834JUl.A08 = i6e;
                Boolean boolValueOf = Boolean.valueOf(i8vBHs.getBooleanValue(1562185374));
                c40834JUl.A0H = boolValueOf;
                C2N6.A07(boolValueOf, "shouldHideDetails");
                uriA04 = null;
                if (ht4 != null && (strA0t = ht4.A0t(243764417)) != null) {
                    try {
                        uriA04 = C0C4.A04(strA0t);
                    } catch (Exception e) {
                        AbstractC19000nL.A04("P2pPaymentBubbleDataModelHelper", "Failed to parse favicon URI", e);
                    }
                }
                c40834JUl.A00 = uriA04;
            } else {
                if (ht4A0J3.isValidGraphServicesJNIModel()) {
                    result2 = ht4A0J3.reinterpret(C58462jc.class, -1150380081);
                } else {
                    if ((ht4A0J3 instanceof Tree) && ht4A0J3.isValidGraphServicesJNIModel() && (treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("P2PBubbleView", C64Z.class, -1150380081, ht4A0J3)) != null) {
                        result2 = treeBuilderJNI2.getResult(C58462jc.class, -1150380081);
                    }
                    ht4 = null;
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    if (ht4 != null) {
                    }
                    c40834JUl = new C40834JUl();
                    strA0m = i8vBHs.A0m();
                    if (strA0m == null) {
                    }
                    c40834JUl.A0J = strA0m;
                    ht4A0J = C18N.A0J(i8vBHs, C45909LmF.class, -1413853096, -1710392982);
                    if (ht4A0J == null) {
                    }
                    c40834JUl.A05 = currencyAmount;
                    JQS jqs2 = this.A01;
                    C58462jc c58462jcA0K3 = C18N.A0K(i8vBHs, 693933948, 684260477);
                    c40834JUl.A0C = c58462jcA0K3 == null ? null : ECI.A0f((C48332Ba) jqs2.A01.get(), c58462jcA0K3.A0m());
                    C58462jc c58462jcA0K22 = C18N.A0K(i8vBHs, 693933935, 684260477);
                    c40834JUl.A0B = c58462jcA0K22 == null ? null : ECI.A0f((C48332Ba) jqs2.A01.get(), c58462jcA0K22.A0m());
                    c40834JUl.A0L = i8vBHs.A0t(1708924178);
                    C45908LmE c45908LmEBAQ2 = i8vBHs.BAQ();
                    i6e = null;
                    c40834JUl.A09 = c45908LmEBAQ2 == null ? null : C45908LmE.A00(c45908LmEBAQ2);
                    ImmutableList immutableListA0c4 = i8vBHs.A0c(1290401053, C58462jc.class, 1129561912);
                    c40834JUl.A03 = immutableListA0c4.isEmpty() ? null : C58462jc.A04((C58462jc) C18N.A0p(immutableListA0c4));
                    ImmutableList immutableListA002 = JQS.A00(i8vBHs.A0c(-19805526, C38102I7r.class, -228116867));
                    c40834JUl.A0G = immutableListA002;
                    C2N6.A07(immutableListA002, "individualRequests");
                    c40834JUl.A01 = i8vBHs.BAP();
                    HT4 ht4A0J42 = C18N.A0J(i8vBHs, C58462jc.class, -905962955, -1753023504);
                    c40834JUl.A0D = ht4A0J42 == null ? null : ECI.A0f((C48332Ba) jqs2.A01.get(), ht4A0J42.A0m());
                    HT4 ht4A0J52 = C18N.A0J(i8vBHs, C58462jc.class, 64273241, -1361159115);
                    c40834JUl.A0A = ht4A0J52 == null ? null : ECI.A0f((C48332Ba) jqs2.A01.get(), ht4A0J52.A0m());
                    c40834JUl.A02 = (EnumC56804SWm) i8vBHs.A0h(EnumC56804SWm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1605199558);
                    String str2 = "";
                    if (ht4A0J3 != null) {
                    }
                    c40834JUl.A0K = str2;
                    HT4 ht4A0J62 = C18N.A0J(i8vBHs, C58462jc.class, 1601200328, -1327077282);
                    c40834JUl.A0N = ht4A0J62 == null ? null : ht4A0J62.A0t(-818097916);
                    if (ht4 == null) {
                    }
                    c40834JUl.A0E = immutableListBuild;
                    c40834JUl.A0F = ht4 == null ? null : builder3.build();
                    c40834JUl.A04 = ht4 == null ? null : I8B.A00((I8B) ht4.A0L(-503080909, I8B.class, 1156700751));
                    c40834JUl.A0I = AbstractC165617oR.A0j(message.A0V);
                    c40834JUl.A0M = message.A1q;
                    c40834JUl.A06 = this.A00.A01(ht4 == null ? null : ht4.A0t(1985161049));
                    c40834JUl.A07 = A00(interfaceC187048r6);
                    if (ht4 != null) {
                        i6e = (I6E) ht4A0J2.A0K(1640021813, I6E.class, -1710738071);
                    }
                    c40834JUl.A08 = i6e;
                    Boolean boolValueOf2 = Boolean.valueOf(i8vBHs.getBooleanValue(1562185374));
                    c40834JUl.A0H = boolValueOf2;
                    C2N6.A07(boolValueOf2, "shouldHideDetails");
                    uriA04 = null;
                    if (ht4 != null) {
                        uriA04 = C0C4.A04(strA0t);
                    }
                    c40834JUl.A00 = uriA04;
                }
                ht4 = (HT4) result2;
                ImmutableList.Builder builder32 = ImmutableList.builder();
                if (ht4 != null) {
                }
                c40834JUl = new C40834JUl();
                strA0m = i8vBHs.A0m();
                if (strA0m == null) {
                }
                c40834JUl.A0J = strA0m;
                ht4A0J = C18N.A0J(i8vBHs, C45909LmF.class, -1413853096, -1710392982);
                if (ht4A0J == null) {
                }
                c40834JUl.A05 = currencyAmount;
                JQS jqs22 = this.A01;
                C58462jc c58462jcA0K32 = C18N.A0K(i8vBHs, 693933948, 684260477);
                c40834JUl.A0C = c58462jcA0K32 == null ? null : ECI.A0f((C48332Ba) jqs22.A01.get(), c58462jcA0K32.A0m());
                C58462jc c58462jcA0K222 = C18N.A0K(i8vBHs, 693933935, 684260477);
                c40834JUl.A0B = c58462jcA0K222 == null ? null : ECI.A0f((C48332Ba) jqs22.A01.get(), c58462jcA0K222.A0m());
                c40834JUl.A0L = i8vBHs.A0t(1708924178);
                C45908LmE c45908LmEBAQ22 = i8vBHs.BAQ();
                i6e = null;
                c40834JUl.A09 = c45908LmEBAQ22 == null ? null : C45908LmE.A00(c45908LmEBAQ22);
                ImmutableList immutableListA0c42 = i8vBHs.A0c(1290401053, C58462jc.class, 1129561912);
                c40834JUl.A03 = immutableListA0c42.isEmpty() ? null : C58462jc.A04((C58462jc) C18N.A0p(immutableListA0c42));
                ImmutableList immutableListA0022 = JQS.A00(i8vBHs.A0c(-19805526, C38102I7r.class, -228116867));
                c40834JUl.A0G = immutableListA0022;
                C2N6.A07(immutableListA0022, "individualRequests");
                c40834JUl.A01 = i8vBHs.BAP();
                HT4 ht4A0J422 = C18N.A0J(i8vBHs, C58462jc.class, -905962955, -1753023504);
                c40834JUl.A0D = ht4A0J422 == null ? null : ECI.A0f((C48332Ba) jqs22.A01.get(), ht4A0J422.A0m());
                HT4 ht4A0J522 = C18N.A0J(i8vBHs, C58462jc.class, 64273241, -1361159115);
                c40834JUl.A0A = ht4A0J522 == null ? null : ECI.A0f((C48332Ba) jqs22.A01.get(), ht4A0J522.A0m());
                c40834JUl.A02 = (EnumC56804SWm) i8vBHs.A0h(EnumC56804SWm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1605199558);
                String str22 = "";
                if (ht4A0J3 != null) {
                }
                c40834JUl.A0K = str22;
                HT4 ht4A0J622 = C18N.A0J(i8vBHs, C58462jc.class, 1601200328, -1327077282);
                c40834JUl.A0N = ht4A0J622 == null ? null : ht4A0J622.A0t(-818097916);
                if (ht4 == null) {
                }
                c40834JUl.A0E = immutableListBuild;
                c40834JUl.A0F = ht4 == null ? null : builder32.build();
                c40834JUl.A04 = ht4 == null ? null : I8B.A00((I8B) ht4.A0L(-503080909, I8B.class, 1156700751));
                c40834JUl.A0I = AbstractC165617oR.A0j(message.A0V);
                c40834JUl.A0M = message.A1q;
                c40834JUl.A06 = this.A00.A01(ht4 == null ? null : ht4.A0t(1985161049));
                c40834JUl.A07 = A00(interfaceC187048r6);
                if (ht4 != null) {
                }
                c40834JUl.A08 = i6e;
                Boolean boolValueOf22 = Boolean.valueOf(i8vBHs.getBooleanValue(1562185374));
                c40834JUl.A0H = boolValueOf22;
                C2N6.A07(boolValueOf22, "shouldHideDetails");
                uriA04 = null;
                if (ht4 != null) {
                }
                c40834JUl.A00 = uriA04;
            }
        }
        return new C40972Ja1(c40834JUl);
    }
}

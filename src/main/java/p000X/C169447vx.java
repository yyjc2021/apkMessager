package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.dma.initparams.metadataprovider.model.DmaConsentMetadata;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7vx */
/* loaded from: classes5.dex */
public final class C169447vx {
    public static final C169447vx A03 = new C169447vx();
    public static final C273418w A01 = C273518x.A00(16759);
    public static final C273418w A00 = C273518x.A00(66287);
    public static final C273418w A02 = C273318u.A00(132786);

    public static final boolean A00(C169447vx c169447vx, ThreadKey threadKey, HeterogeneousMap heterogeneousMap, String str, boolean z) {
        DmaConsentMetadata dmaConsentMetadata;
        long j;
        AnonymousClass289 anonymousClass289 = DmaConsentMetadata.A04;
        DmaConsentMetadata dmaConsentMetadata2 = (DmaConsentMetadata) heterogeneousMap.A00(anonymousClass289);
        boolean z2 = true;
        if ((dmaConsentMetadata2 != null && dmaConsentMetadata2.A00) || ((dmaConsentMetadata = (DmaConsentMetadata) heterogeneousMap.A00(anonymousClass289)) != null && dmaConsentMetadata.A01)) {
            return false;
        }
        if (c169447vx.A04(str) != null && !c169447vx.A03(z)) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (!(z ? C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36320429595246937L) : C18N.A1X(interfaceC90164IoA08, 36320429595246937L))) {
            }
            return z2;
        }
        if (((InterfaceC77103i2) ((C2A7) A01.A00.get()).A01.get()).BcV(str) && A02(str) && A02(str)) {
            z2 = false;
            if (!c169447vx.A03(z)) {
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                if (!threadKey.A15()) {
                    j = threadKey.A1T() ? 36320429594788178L : 36320429594722641L;
                }
                return z ? C18N.A1V(C1DO.A0A, interfaceC90164IoA082, j) : ((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j);
            }
            return z2;
        }
        return false;
    }

    public static final boolean A01(C169447vx c169447vx, ThreadSummary threadSummary, C181488gO c181488gO, boolean z) {
        SecretString secretString;
        String str;
        String str2 = threadSummary.A1r;
        if (AbstractC125395vI.A01(threadSummary, str2) || AbstractC125395vI.A03(threadSummary, str2) || (secretString = c181488gO.A0A) == null || (str = secretString.A00) == null) {
            return false;
        }
        if (c169447vx.A04(str) != null && !c169447vx.A03(z)) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (z ? C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36320429595246937L) : C18N.A1X(interfaceC90164IoA08, 36320429595246937L)) {
                return true;
            }
        }
        C2A7 c2a7 = (C2A7) A01.A00.get();
        Message message = c181488gO.A03;
        if (message.A04() != C2A9.A0N) {
            return false;
        }
        if (!((InterfaceC77103i2) c2a7.A01.get()).BcV(message.A0F().A00) || C2A7.A0I(message) || !A02(str) || c169447vx.A03(z)) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        return z ? ((MobileConfigUnsafeContext) interfaceC90164IoA082).AcD(C1DO.A0A, 36320429594657104L) : ((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(36320429594657104L);
    }

    public static final boolean A02(String str) {
        if (str.length() != 0) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            if (mobileConfigUnsafeContext.Ac4(72339472742417867L)) {
                return true;
            }
            if (mobileConfigUnsafeContext.Ac4(72339472742548941L)) {
                String strBGD = mobileConfigUnsafeContext.BGD(72902422695641170L);
                C24750yX.A0C(strBGD);
                return C18O.A0w(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).contains(str);
            }
            if (mobileConfigUnsafeContext.Ac4(72339472742483404L)) {
                C24750yX.A0C(mobileConfigUnsafeContext.BGD(72902422695772244L));
                return !AbstractC18130li.A0N(r1, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0).contains(str);
            }
        }
        return false;
    }

    private final boolean A03(boolean z) {
        A02.A00.get();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!z) {
            return ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36317474656105027L);
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36317474656105027L);
    }

    public final Integer A04(String str) {
        Emoji emoji;
        if (str.length() != 0) {
            List listA0N = AbstractC18130li.A0N(str, new String[]{"\n"}, 0);
            if (listA0N.size() == 3) {
                C0M4 c0m4 = A00.A00;
                List listAlg = ((InterfaceC77103i2) c0m4.get()).Alg((String) listA0N.get(0));
                if (!listAlg.isEmpty() && (emoji = (Emoji) AbstractC12100Xa.A0U(listAlg)) != null && A02(emoji.A00())) {
                    List listAlg2 = ((InterfaceC77103i2) c0m4.get()).Alg((String) listA0N.get(1));
                    List listAlg3 = ((InterfaceC77103i2) c0m4.get()).Alg((String) listA0N.get(2));
                    if (listAlg.size() == listAlg2.size() && listAlg.size() == listAlg3.size()) {
                        Iterator it = listAlg.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!C24750yX.areEqual(it.next(), emoji)) {
                                    break;
                                }
                            } else if (listAlg.equals(listAlg3) && C24750yX.areEqual(AbstractC12100Xa.A0U(listAlg2), emoji) && C24750yX.areEqual(AbstractC12100Xa.A0W(listAlg2), emoji) && listAlg2.size() >= 3) {
                                List listSubList = listAlg2.subList(1, listAlg2.size() - 1);
                                if (listSubList.size() >= 1) {
                                    Iterator it2 = listSubList.iterator();
                                    int iCodePointAt = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (!AbstractC18130li.A0V(((Emoji) it2.next()).A00(), "\ufe0f\u20e3", false)) {
                                                break;
                                            }
                                            iCodePointAt = (iCodePointAt * 10) + (r2.codePointAt(0) - 48);
                                        } else if (iCodePointAt <= 999 && iCodePointAt >= 0) {
                                            return Integer.valueOf(iCodePointAt);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final String A05(int i, String str) {
        C24750yX.A0G(str, 1);
        if (i > 999) {
            i = 999;
        } else if (i < 0) {
            i = 0;
        }
        String strValueOf = String.valueOf(i);
        int length = strValueOf.length();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i2 = length + 2;
        sbA0k.append(AbstractC18140lj.A0X(str, i2));
        sbA0k.append('\n');
        sbA0k.append(str);
        String strA0b = "";
        for (int i3 = 0; i3 < length; i3++) {
            strA0b = AbstractC10760Rg.A0b(strA0b, "\ufe0f\u20e3", strValueOf.charAt(i3));
        }
        sbA0k.append(strA0b);
        sbA0k.append(str);
        sbA0k.append('\n');
        return AnonymousClass001.A0e(AbstractC18140lj.A0X(str, i2), sbA0k);
    }

    public final String A06(String str) {
        if (str.length() == 0) {
            return null;
        }
        if (((InterfaceC77103i2) ((C2A7) C273418w.A0D(A01)).A01.get()).BcV(str)) {
            return str;
        }
        List listA0w = C18O.A0w(str, "\n", 0);
        if (listA0w.size() != 3) {
            return null;
        }
        List listAlg = AbstractC165627oS.A0y(A00).Alg(C18N.A0w(listA0w, 0));
        if (listAlg.isEmpty()) {
            return null;
        }
        return ((Emoji) AbstractC12100Xa.A0U(listAlg)).A00();
    }

    public final void A07(FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, MigColorScheme migColorScheme) {
        boolean zA03;
        boolean zA02;
        C24750yX.A0G(fbUserSession, 2);
        if (interfaceC141096ir != null) {
            ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
            boolean zA01 = false;
            if (!C18N.A1X(C1CO.A08(), 36313544765742400L) || threadSummary == null) {
                zA03 = false;
                if (threadSummary == null) {
                    zA02 = false;
                }
                interfaceC141096ir.AGV(EDJ.A01(new GamesDiscoveryExtensionParams(threadKey, zA01, zA02, zA03), new ExtensionIconModel(EnumC34141dR.A1h, migColorScheme.Axd())));
            }
            zA01 = AbstractC125395vI.A01(threadSummary, ((FbUserSessionImpl) fbUserSession).A00);
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            zA02 = AbstractC125395vI.A02(threadSummary, str);
            zA03 = AbstractC125395vI.A03(threadSummary, str);
            interfaceC141096ir.AGV(EDJ.A01(new GamesDiscoveryExtensionParams(threadKey, zA01, zA02, zA03), new ExtensionIconModel(EnumC34141dR.A1h, migColorScheme.Axd())));
        }
    }

    public final boolean A08(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str, 1);
        return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36320429595115863L) && A04(str) != null;
    }

    public final boolean A09(FbUserSession fbUserSession, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 0);
        if (!z && z2) {
            InterfaceC90164Io interfaceC90164IoA09 = C273418w.A09(A02);
            C1DO c1do = C1DO.A0A;
            if (!C18N.A1V(c1do, interfaceC90164IoA09, 36317474656105027L)) {
                return C18N.A1V(c1do, C1CO.A08(), z3 ? 36320429595181400L : 36320429595115863L);
            }
        }
        return false;
    }
}

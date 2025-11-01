package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TraceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.4wV */
/* loaded from: classes4.dex */
public final class C105114wV {
    public static C105114wV A01;
    public static C105104wU A02;
    public final C2Ws A00;

    @NeverInline
    public C105114wV(C105104wU c105104wU, C2Ws c2Ws) {
        A02 = c105104wU;
        this.A00 = c2Ws;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(int i, int i2) {
        int iAxI;
        long j;
        int iAxI2;
        long j2;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (i != 0) {
            if (i == 1) {
                j2 = 36597820056146040L;
            } else if (i == 3) {
                j2 = 36594525818980638L;
            } else if (i == 4) {
                j2 = 36597820056277114L;
            } else if (i == 13) {
                j2 = 36597820056604798L;
            } else if (i == 15) {
                j2 = 36597820056473724L;
            } else if (i == 19) {
                iAxI = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36316345081736240L);
            } else if (i == 45) {
                j2 = 36597820061126821L;
            } else if (i == 46) {
                j2 = 36597820061192358L;
            } else if (i != 60) {
                iAxI = 0;
                iAxI = 0;
                if (i != 61) {
                    switch (i) {
                        case 318:
                            j2 = 36597820059357339L;
                            break;
                        case 319:
                            j2 = 36597820059291802L;
                            break;
                        case 320:
                            j2 = 36597820060799138L;
                            break;
                        default:
                            C18960nH.A0E("OneTraceIdSampleRate", "No sample rate defined for trace type");
                            break;
                    }
                }
            } else {
                j2 = 36594525819636002L;
            }
            iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(j2);
        } else {
            iAxI = 1;
        }
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        if (i == 1) {
            j = 36597820056211577L;
        } else if (i == 13) {
            j = 36597820056670335L;
        } else if (i == 15) {
            j = 36597820056539261L;
        } else if (i == 3) {
            j = 36597820057653386L;
        } else if (i == 4) {
            j = 36597820056342651L;
        } else if (i == 45) {
            j = 36597820061061284L;
        } else if (i == 46) {
            j = 36597820061257895L;
        } else if (i == 60) {
            j = 36597820057718923L;
        } else {
            if (i != 61) {
                switch (i) {
                    case 318:
                        j = 36597820059422876L;
                        break;
                    case 319:
                        j = 36597820059226265L;
                        break;
                    case 320:
                        j = 36597820060864675L;
                        break;
                    default:
                        iAxI2 = 0;
                        break;
                }
                TraceLogger.addConfig(i, iAxI, iAxI2, i2);
            }
            j = 36597820057784460L;
        }
        iAxI2 = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA082).AxI(j);
        TraceLogger.addConfig(i, iAxI, iAxI2, i2);
    }

    public void A01(String str, List list, int i) {
        String str2;
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative;
        if (i == 1) {
            str2 = "FBLegacyBroker";
            privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, str2);
        } else {
            if (i != 10 && i != 13 && i != 15 && i != 17) {
                if (i != 237 && i != 3 && i != 4) {
                    if (i != 45) {
                        if (i != 46 && i != 60 && i != 61) {
                            switch (i) {
                                case 318:
                                case 319:
                                case 320:
                                    PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
                                    privacyContextNewPrivacyContextWithTransportKeyNative = C3FN.A00;
                                    break;
                                default:
                                    throw AnonymousClass001.A0q("no privacy context defined for trace type");
                            }
                        }
                    }
                }
                str2 = "FBLegacyBroker";
                privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, str2);
            }
            str2 = "AdvancedCrypto";
            privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, str2);
        }
        TraceLogger.log(privacyContextNewPrivacyContextWithTransportKeyNative, i, null, 80, str, null, 0, list);
    }

    public void A02(String str, List list, int i, int i2, int i3) {
        C24750yX.A0G(str, 4);
        TraceLogger.log(null, i, null, i2, str, null, i3, list);
    }
}

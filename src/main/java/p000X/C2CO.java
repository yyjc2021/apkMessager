package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2CO */
/* loaded from: classes2.dex */
public final class C2CO {
    public final C2CL A00;
    public final C78203kD A01;
    public final C2CP A02;
    public final C78213kE A03;
    public final C78223kF A04;

    public C2CO(C2CL c2cl) {
        C24750yX.A0G(c2cl, 1);
        this.A00 = c2cl;
        this.A02 = c2cl.A0n ? new C2CP(c2cl) : null;
        this.A01 = c2cl.A0h ? new C78203kD(c2cl) : null;
        this.A03 = c2cl.A0Y ? new C78213kE(c2cl) : null;
        this.A04 = c2cl.A0e ? new C78223kF(c2cl) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Uri A00(Uri uri, C70183Jr c70183Jr, C2CO c2co) {
        Integer numValueOf;
        C68723Ct c68723Ct;
        Object objA05;
        String strA0Z;
        boolean zContains;
        String str;
        C2CP c2cp;
        boolean z;
        C78223kF c78223kF = c2co.A04;
        if (c78223kF != null) {
            synchronized (c78223kF) {
                z = !c78223kF.A01.contains(uri);
            }
            if (z) {
                C2CP c2cp2 = c2co.A02;
                if (c2cp2 == null) {
                    C78213kE c78213kE = c2co.A03;
                    if (c78213kE != null) {
                        C2CL c2cl = c2co.A00;
                        if (c2cl.A0t && c70183Jr.A00 == null) {
                            String str2 = c70183Jr.A01;
                            Iterator<String> it = uri.getPathSegments().iterator();
                            boolean zAreEqual = false;
                            while (true) {
                                str = null;
                                if (!it.hasNext()) {
                                    break;
                                }
                                String strA0h = AnonymousClass001.A0h(it);
                                if (zAreEqual) {
                                    C24750yX.A0F(strA0h);
                                    C24750yX.A0G(strA0h, 0);
                                    if (strA0h.length() == 0) {
                                        throw new NoSuchElementException(AnonymousClass000.A00(34));
                                    }
                                    if (strA0h.charAt(0) == 't') {
                                        str = strA0h;
                                    }
                                } else {
                                    zAreEqual = C24750yX.areEqual(strA0h, "v");
                                }
                            }
                            C24750yX.A0G(str2, 1);
                            c70183Jr = new C70183Jr();
                            c70183Jr.A01 = str2;
                            c70183Jr.A00 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        Map map = c78213kE.A02;
                        synchronized (map) {
                            Object linkedHashSet = map.get(uri);
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet();
                                map.put(uri, linkedHashSet);
                            }
                            ((Set) linkedHashSet).add(c70183Jr);
                        }
                        Map map2 = c78213kE.A01;
                        synchronized (map2) {
                            Map mapA12 = C18N.A12(c70183Jr, map2);
                            C2CL c2cl2 = c78213kE.A00;
                            if (c2cl2.A0U) {
                                EventBuilder eventBuilderMarkEventBuilder = ((QuickPerformanceLogger) C272118f.A01(16494)).markEventBuilder(940244993, "prefetch");
                                eventBuilderMarkEventBuilder.annotate("prefetcher_key", c70183Jr.toString());
                                eventBuilderMarkEventBuilder.annotate("predictions_size", mapA12 != null ? mapA12.size() : 0);
                                if (c2cl2.A0S) {
                                    eventBuilderMarkEventBuilder.annotate(TraceFieldType.Uri, C0CU.A00(uri).toString());
                                }
                                if (c2cl2.A0T) {
                                    eventBuilderMarkEventBuilder.annotate("predictions", String.valueOf(mapA12));
                                }
                                eventBuilderMarkEventBuilder.report();
                            }
                            Set setKeySet = mapA12 != null ? mapA12.keySet() : null;
                            numValueOf = Integer.valueOf(setKeySet != null ? setKeySet.size() : 0);
                            c68723Ct = setKeySet != null ? (C68723Ct) AbstractC12100Xa.A0O(setKeySet) : null;
                        }
                        int iIntValue = numValueOf.intValue();
                        if (c2cl.A0k) {
                            C78203kD c78203kD = c2co.A01;
                            if (c78203kD != null) {
                                synchronized (c78203kD) {
                                    zContains = c78203kD.A01.contains(uri);
                                }
                            } else {
                                zContains = false;
                            }
                            if (zContains) {
                                return uri;
                            }
                        }
                        if (!c2cl.A0l) {
                            if (iIntValue != 1) {
                                C78203kD c78203kD2 = c2co.A01;
                                if (c78203kD2 != 0) {
                                    synchronized (c78203kD2) {
                                        if (iIntValue < 0) {
                                            throw AbstractC10760Rg.A03("Invalid prediction size: ", iIntValue);
                                        }
                                        if (iIntValue == 0) {
                                            if (c78203kD2.A00.A0j) {
                                                c78203kD2.A01.add(uri);
                                                c2cp = c78203kD2;
                                            } else {
                                                uri = null;
                                                c2cp = c78203kD2;
                                            }
                                        } else if (c78203kD2.A00.A0i) {
                                            c78203kD2.A01.add(uri);
                                            c2cp = c78203kD2;
                                        }
                                    }
                                }
                            } else if (c68723Ct != null) {
                                InterfaceC876446e interfaceC876446e = C2CW.A00;
                                if (interfaceC876446e instanceof C2CU) {
                                    C2CU c2cu = (C2CU) interfaceC876446e;
                                    C2CL c2cl3 = c2cu.A00;
                                    if (c2cl3.A0P || c2cl3.A0O) {
                                        if (uri.getQueryParameter("ctp") == null) {
                                            strA0Z = "No ctp found";
                                        } else {
                                            String queryParameter = uri.getQueryParameter("cstp");
                                            if (queryParameter == null) {
                                                strA0Z = "No cstp found";
                                            } else {
                                                AnonymousClass431 anonymousClass431A02 = C2CU.A02(queryParameter, C3G2.A01);
                                                if (anonymousClass431A02 == null) {
                                                    strA0Z = AbstractC10760Rg.A0Z("No valid max dimens found: ", queryParameter);
                                                } else {
                                                    int iMax = Math.max(anonymousClass431A02.A01, anonymousClass431A02.A00);
                                                    int i = c68723Ct.A00;
                                                    Integer num = C0RG.A00;
                                                    objA05 = C2CU.A05(uri, i >= iMax ? new AnonymousClass383(anonymousClass431A02, num, Integer.valueOf(i)) : new AnonymousClass384(num, i), c2cu, false);
                                                }
                                            }
                                        }
                                        objA05 = C2CV.A00(null, strA0Z);
                                    } else {
                                        objA05 = new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", "SmartFetchUriModifier.Prediction"));
                                    }
                                    if (objA05 instanceof AnonymousClass434) {
                                        return ((AnonymousClass434) objA05).A00;
                                    }
                                }
                            }
                        }
                    }
                    return uri;
                }
                synchronized (c2cp2) {
                    c2cp2.A00.add(uri);
                    c2cp = c2cp2;
                }
                return uri;
            }
        }
        return null;
    }

    public final void A01(Uri uri) {
        C78223kF c78223kF = this.A04;
        if (c78223kF != null) {
            synchronized (c78223kF) {
                if (c78223kF.A00.A0f) {
                    c78223kF.A01.remove(uri);
                }
            }
        }
    }

    public final void A02(Uri uri, int i) {
        Set set;
        C78213kE c78213kE = this.A03;
        if (c78213kE != null) {
            Map map = c78213kE.A02;
            synchronized (map) {
                set = (Set) map.remove(uri);
            }
            C68723Ct c68723Ct = new C68723Ct();
            c68723Ct.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (set != null) {
                for (Object obj : set) {
                    Map map2 = c78213kE.A01;
                    synchronized (map2) {
                        Object objA10 = map2.get(obj);
                        if (objA10 == null) {
                            objA10 = C18N.A10();
                            map2.put(obj, objA10);
                        }
                        Map map3 = (Map) objA10;
                        Integer num = (Integer) map3.get(c68723Ct);
                        C18N.A1N(c68723Ct, map3, (num != null ? num.intValue() : 0) + 1);
                        C2CL c2cl = c78213kE.A00;
                        if (c2cl.A0V) {
                            EventBuilder eventBuilderMarkEventBuilder = ((QuickPerformanceLogger) C272118f.A01(16494)).markEventBuilder(940244993, "view");
                            eventBuilderMarkEventBuilder.annotate("prefetcher_key", obj.toString());
                            eventBuilderMarkEventBuilder.annotate("predictions_size", map3.size());
                            if (c2cl.A0S) {
                                eventBuilderMarkEventBuilder.annotate(TraceFieldType.Uri, C0CU.A00(uri).toString());
                            }
                            if (c2cl.A0T) {
                                eventBuilderMarkEventBuilder.annotate("predictions", String.valueOf(map3));
                            }
                            eventBuilderMarkEventBuilder.report();
                        }
                    }
                }
            }
        }
    }

    public final boolean A03(Uri uri, Object obj) {
        if (this.A00.A0N) {
            String scheme = uri.getScheme();
            if ((C24750yX.areEqual(scheme, "https") || C24750yX.areEqual(scheme, "http")) && (obj instanceof CallerContext)) {
                CallerContext callerContext = (CallerContext) obj;
                if (!C24750yX.areEqual(callerContext.A0G(), "BloksImageComponent") && !AbstractC18130li.A0V(String.valueOf(callerContext.A01), "OnBoundsDefined", false)) {
                    return true;
                }
            }
        }
        return false;
    }
}

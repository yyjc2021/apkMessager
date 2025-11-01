package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.customthreads.plugins.core.theme.threadthemeinfo.ThreadThemeInfoData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnDataLoadedStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnRecentDataLoadedEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.secondarydataload.SecondaryDataLoadOnRecentDataLoadedStart;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayloadMap;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8ec */
/* loaded from: classes5.dex */
public final class C180658ec {
    public final /* synthetic */ C60O A00;

    public C180658ec(C60O c60o) {
        this.A00 = c60o;
    }

    public void A00(ServiceException serviceException, String str, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        C60O c60o = this.A00;
        c60o.A01 = serviceException;
        C1277760e c1277760e = c60o.A08;
        if (c1277760e != null) {
            C34231dc c34231dc = c1277760e.A00;
            if (c34231dc.A0H != null) {
                if (!Platform.stringIsNullOrEmpty(str)) {
                    C6SR.A0g(c34231dc.A0b);
                }
                C6SR c6sr = c34231dc.A0b;
                c6sr.A3B.get();
                new Bundle();
                C135996Ze c135996Ze = c6sr.A0t;
                if (c135996Ze != null) {
                    C136036Zi c136036Zi = c135996Ze.A0B;
                    if (c136036Zi.A09) {
                        c136036Zi.A09 = false;
                        C136036Zi.A01(c136036Zi);
                    } else {
                        C136016Zg c136016Zg = c135996Ze.A0C;
                        if (c136016Zg.A07) {
                            c136016Zg.A07 = false;
                            C136016Zg.A01(c136016Zg);
                            c6sr.A2d.get();
                            C158017b4.A01(c6sr.A0y, 0);
                        } else {
                            UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                            if (unopenedContentPillController != null && unopenedContentPillController.messageLoadRequested) {
                                unopenedContentPillController.unopenedMessageLoadCompleted();
                            }
                        }
                    }
                }
                c34231dc.A1J.A0a(c34231dc.A0H, "thread_data_load_failed");
                c34231dc.A0F.A07(C18M.A00(394), true);
                if (z) {
                    if (z3) {
                        C34231dc.A09(serviceException, c34231dc, false);
                    }
                    C6SR c6sr2 = c34231dc.A0b;
                    if (z2) {
                        C6SR.A0R(C182448iI.A09, c6sr2);
                    } else {
                        C6SR.A0Q(C182448iI.A07, c6sr2);
                    }
                    c6sr2.A1W = true;
                    return;
                }
                C60O c60o2 = c34231dc.A0R;
                Preconditions.checkNotNull(c60o2);
                if (c60o2.A08().A03 == null || c34231dc.A0R.A08().A01 == null) {
                    String strA00 = ((C125875wA) c34231dc.A18.get()).A00(serviceException, false, true);
                    C6SR c6sr3 = c34231dc.A0b;
                    c6sr3.A1L.setVisibility(0);
                    c6sr3.A1L.A0F(strA00);
                    c6sr3.A3S.CZk(strA00);
                } else {
                    C34231dc.A0M(c34231dc, "thread_load_failed");
                }
                if (z3) {
                    C34231dc.A09(serviceException, c34231dc, true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x0192 A[Catch: all -> 0x0250, TRY_LEAVE, TryCatch #1 {all -> 0x0250, blocks: (B:147:0x0125, B:149:0x0129, B:168:0x017e, B:170:0x0186, B:165:0x0171, B:198:0x020a, B:199:0x020d, B:171:0x018c, B:173:0x0192, B:189:0x01ed, B:191:0x01f5, B:195:0x01ff, B:150:0x0133, B:152:0x013b, B:158:0x0153, B:160:0x0167, B:159:0x0165, B:153:0x0140, B:155:0x0148, B:156:0x014d, B:162:0x016b, B:163:0x016f, B:174:0x019a, B:176:0x019f, B:177:0x01a1, B:179:0x01aa, B:180:0x01ae, B:184:0x01d2, B:186:0x01e2, B:187:0x01e4, B:188:0x01e8, B:193:0x01fd), top: B:213:0x0125, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C60P c60p) {
        long j;
        int i;
        boolean zBooleanValue;
        Object obj;
        C60O c60o = this.A00;
        if (c60o.A05 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("mSecondaryLoaders cannot be null in PrimaryDataSource onNewResult. mLastLoadedThreadKey=");
            sb.append(c60o.A02);
            sb.append(", ThreadData.threadKey=");
            ThreadSummary threadSummary = c60p.A02;
            sb.append(threadSummary != null ? threadSummary.A0i : null);
            sb.append(", mLastLoadedThreadKey==ThreadData.threadKey=");
            sb.append(C24750yX.areEqual(c60o.A02, threadSummary != null ? threadSummary.A0i : null));
            throw new IllegalStateException(sb.toString());
        }
        if (c60o.A01 == null && c60p.equals(c60o.A04)) {
            C0M4 c0m4 = c60o.A0Q.A00;
            C94784cC c94784cC = (C94784cC) c0m4.get();
            FbUserSession fbUserSession = c60o.A0G;
            ThreadSummary threadSummary2 = c60p.A02;
            if (threadSummary2 != null) {
                ThreadKey threadKey = threadSummary2.A0i;
                c94784cC.A04(fbUserSession, "secondary_data_load_on_data_loaded_same_start", C18O.A03(threadKey));
                ((C1NX) C273418w.A0D(c60o.A0M)).A00("secondary_data_load_on_data_loaded_same_start");
                C25W.A01(null, new SecondaryDataLoadOnRecentDataLoadedStart(C18O.A03(threadKey)));
            }
            InterfaceC22169Agx interfaceC22169Agx = c60o.A05;
            if (interfaceC22169Agx == null) {
                throw new IllegalStateException("Required value was null.");
            }
            interfaceC22169Agx.CMQ(c60p);
            C94784cC c94784cC2 = (C94784cC) c0m4.get();
            if (threadSummary2 == null) {
                return;
            }
            ThreadKey threadKey2 = threadSummary2.A0i;
            c94784cC2.A04(fbUserSession, "secondary_data_load_on_data_loaded_same_end", C18O.A03(threadKey2));
            ((C1NX) C273418w.A0D(c60o.A0M)).A00("secondary_data_load_on_data_loaded_same_end");
            C25W.A01(null, new SecondaryDataLoadOnRecentDataLoadedEnd(C18O.A03(threadKey2)));
            return;
        }
        c60o.A04 = c60p;
        c60o.A01 = null;
        C60S c60s = c60o.A0U.A00;
        c60s.A01 = false;
        ThreadSummary threadSummary3 = c60p.A02;
        if (threadSummary3 != null) {
            C94784cC c94784cC3 = (C94784cC) c60o.A0Q.A00.get();
            FbUserSession fbUserSession2 = c60o.A0G;
            ThreadKey threadKey3 = threadSummary3.A0i;
            c94784cC3.A03(fbUserSession2, C0RG.A0C, threadKey3.A0z().hashCode());
            C25W.A01(null, new SecondaryDataLoadOnDataLoadedStart(threadKey3.A0z().hashCode()));
        }
        C0M4 c0m42 = c60o.A0M.A00;
        ((C1NX) c0m42.get()).A00("secondary_data_load_on_data_loaded_start");
        InterfaceC22169Agx interfaceC22169Agx2 = c60o.A05;
        if (interfaceC22169Agx2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        interfaceC22169Agx2.CMQ(c60p);
        C180638eX c180638eX = c60o.A07;
        if (c180638eX == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C180628eW c180628eW = c180638eX.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c180628eW.A06;
        c1ye.A05("messaging.threadview.data.secondarytransform.SecondaryDataTransformInterfaceSpec", "addSecondaryData");
        try {
            if (c180628eW.A01 != null) {
                if (c180628eW.A01 != C1Y5.A03) {
                }
                if (threadSummary3 != null) {
                }
                ((C1NX) c0m42.get()).A00("secondary_data_load_on_data_loaded_end");
                c60s.A01 = true;
                C60O.A04(c60o, c60p);
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.customthreads.core.theme.threadthemeinfo.ThreadThemeInfoData");
            try {
                try {
                    Boolean boolBZU = c180628eW.A04.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        Boolean boolA00 = AbstractC182628ie.A00(i2);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182628ie.A01(c1ye, atomicInteger, i2);
                    }
                    if (zBooleanValue) {
                        c180628eW.A00 = new ThreadThemeInfoData(c180628eW.A02, c180628eW.A03, c180628eW.A05, c180628eW.A07);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c180628eW.A01 = obj;
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, -1763805368);
                    }
                    if (c180628eW.A01 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.customthreads.core.theme.threadthemeinfo.ThreadThemeInfoData", "addSecondaryData");
                        try {
                            try {
                                ThreadThemeInfoData threadThemeInfoData = c180628eW.A00;
                                ThreadThemeInfo threadThemeInfoA00 = null;
                                ThreadViewColorScheme threadViewColorSchemeA00 = ((C181208fs) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_colorscheme_ThreadViewColorSchemeInterfaceSpec", "All", new Object[]{threadThemeInfoData.A01, threadThemeInfoData.A00, threadThemeInfoData.A03, threadSummary3 != null ? threadSummary3.Afc() : null, new ThreadThemePayloadMap(threadSummary3 != null ? threadSummary3.A1J : null), threadThemeInfoData.A04})).A00();
                                C60O.A06(c60o, ThreadViewColorScheme.class, threadViewColorSchemeA00, null);
                                if (threadSummary3 != null) {
                                    threadThemeInfoData.A02.A00.get();
                                    CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary3.Afc();
                                    C24750yX.A0C(compositeThreadThemeInfoAfc);
                                    threadThemeInfoA00 = C113965Wh.A00(threadViewColorSchemeA00 != null ? threadViewColorSchemeA00.A0E : null, compositeThreadThemeInfoAfc);
                                }
                                C60O.A06(c60o, ThreadThemeInfo.class, threadThemeInfoA00, null);
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (threadSummary3 != null) {
                        C94784cC c94784cC4 = (C94784cC) c60o.A0Q.A00.get();
                        FbUserSession fbUserSession3 = c60o.A0G;
                        ThreadKey threadKey4 = threadSummary3.A0i;
                        c94784cC4.A02(fbUserSession3, C0RG.A0C, threadKey4.A0z().hashCode());
                        C25W.A01(null, new SecondaryDataLoadOnDataLoadedEnd(threadKey4.A0z().hashCode()));
                    }
                    ((C1NX) c0m42.get()).A00("secondary_data_load_on_data_loaded_end");
                    c60s.A01 = true;
                    C60O.A04(c60o, c60p);
                    return;
                } catch (Exception e2) {
                    c180628eW.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    public void A02(ListenableFuture listenableFuture, boolean z, boolean z2) {
        C1277760e c1277760e = this.A00.A08;
        if (c1277760e != null) {
            C34231dc c34231dc = c1277760e.A00;
            ((C30041Ly) c34231dc.A16.get()).A01(listenableFuture);
            C136856bD c136856bD = c34231dc.A0Z;
            if (c136856bD != null) {
                c136856bD.A00();
            }
            if (z) {
                C6SR c6sr = c34231dc.A0b;
                if (z2) {
                    C6SR.A0R(C182448iI.A05, c6sr);
                } else {
                    C6SR.A0Q(C182448iI.A04, c6sr);
                }
            }
        }
    }
}

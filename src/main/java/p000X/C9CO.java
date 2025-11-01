package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.9CO */
/* loaded from: classes5.dex */
public final class C9CO extends C45I {

    /* renamed from: $t */
    public final int f663$t;
    public final Object A00;
    public final Object A01;

    public C9CO(Object obj, Object obj2, int i) {
        this.f663$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object obj2;
        C141526ji c141526ji;
        Object obj3;
        switch (this.f663$t) {
            case 0:
                ProactiveWarningInfo proactiveWarningInfo = (ProactiveWarningInfo) obj;
                C82g c82g = (C82g) this.A00;
                C82h c82h = (C82h) this.A01;
                if (proactiveWarningInfo == null) {
                    C82g.A01(c82g, c82h);
                    C82g.A00(c82g, -1, false);
                    synchronized (c82g) {
                        C141526ji c141526ji2 = c82g.A0B;
                        if (c141526ji2 != null) {
                            synchronized (c141526ji2) {
                                try {
                                    if (C141526ji.A00(c141526ji2)) {
                                        C141516jh c141516jh = c141526ji2.A06;
                                        InterfaceC140006gt interfaceC140006gt = c141516jh.A00;
                                        if (interfaceC140006gt != null) {
                                            interfaceC140006gt.Bij();
                                        }
                                        c141516jh.A00 = null;
                                        C141506jg.A00(c141526ji2.A07, c141526ji2.A04);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    return;
                }
                int i = proactiveWarningInfo.A00;
                if ((i == 1 || i == 3) && c82h.A02 == EnumC113315Th.A0H) {
                    C82g.A01(c82g, c82h);
                    C82g.A03(c82g, new C82h(c82h.A00, c82h.A01, EnumC113315Th.A0I), false);
                    return;
                }
                synchronized (c82g) {
                    if (c82h.A02 != EnumC113315Th.A0I && (c141526ji = c82g.A0B) != null) {
                        synchronized (c141526ji) {
                            try {
                                if (C141526ji.A00(c141526ji) && !c141526ji.A01) {
                                    C141516jh c141516jh2 = c141526ji.A06;
                                    int iOrdinal = C82e.A03.stepType.ordinal();
                                    InterfaceC140006gt interfaceC140006gt2 = c141516jh2.A00;
                                    if (iOrdinal == 0) {
                                        if (interfaceC140006gt2 != null) {
                                            interfaceC140006gt2.CkP("COMPOSER_BLOCK_QUERY");
                                        }
                                    } else if (interfaceC140006gt2 != null) {
                                        interfaceC140006gt2.DD6("COMPOSER_BLOCK_QUERY");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                ThreadKey threadKey = c82h.A01.A0i;
                C24750yX.A0C(threadKey);
                FbUserSession fbUserSession = c82g.A00;
                C32927FfI c32927FfI = (C32927FfI) C273418w.A0D(c82g.A05);
                String str = proactiveWarningInfo.A03;
                if (str != null && str.length() != 0) {
                    ImmutableList immutableListM412of = ImmutableList.m412of((Object) C18N.A0a(str), (Object) AbstractC93744aC.A0P(threadKey.A02));
                    C24750yX.A0C(immutableListM412of);
                    c32927FfI.A00(fbUserSession, null, immutableListM412of, R.attr.enableTextStylingShortcuts);
                }
                C82g.A01(c82g, c82h);
                C476427v c476427v = (C476427v) C273418w.A0D(c82g.A04);
                DIC dic = new DIC();
                dic.A00 = proactiveWarningInfo;
                dic.A01 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c476427v.A03(dic);
                C82g.A00(c82g, i, true);
                return;
            case 1:
                OperationResult operationResult = (OperationResult) obj;
                C24750yX.A0G(operationResult, 0);
                FetchStickersResult fetchStickersResult = (FetchStickersResult) operationResult.A09();
                C4G2 c4g2 = ((C125375vG) this.A01).A00;
                if (c4g2 != null) {
                    Object obj4 = this.A00;
                    ImmutableList immutableList = fetchStickersResult.A00;
                    C24750yX.A0G(immutableList, 1);
                    J2M j2m = new J2M();
                    j2m.A00 = immutableList;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4g2.CCl(obj4, j2m);
                    return;
                }
                return;
            case 2:
                final OperationResult operationResult2 = (OperationResult) obj;
                N0N n0n = (N0N) this.A00;
                n0n.A00 = null;
                if (operationResult2 != null) {
                    Executor executorA14 = C18N.A14(n0n.A03);
                    final InterfaceC50482OUt interfaceC50482OUt = (InterfaceC50482OUt) this.A01;
                    executorA14.execute(new Runnable() { // from class: X.OCI
                        public static final String __redex_internal_original_name = "RecentStickerUtil$2$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC50482OUt interfaceC50482OUt2 = interfaceC50482OUt;
                            FetchRecentStickersResult fetchRecentStickersResult = (FetchRecentStickersResult) operationResult2.A0A();
                            if (fetchRecentStickersResult != null) {
                                interfaceC50482OUt2.COL(fetchRecentStickersResult.A00);
                            }
                        }
                    });
                    return;
                }
                return;
            case 3:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) this.A00;
                synchronized (zeroCmsUtil.A0E) {
                    zeroCmsUtil.A00 = null;
                    if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                        C194619Gb c194619Gb = (C194619Gb) obj2;
                        if (((C194609Ga) c194619Gb.A0O(C194609Ga.class, -167028600)) != null && ((C9GZ) ((C194609Ga) c194619Gb.A0O(C194609Ga.class, -167028600)).A0L(1655870916, C9GZ.class, 1832862310)) != null) {
                            C9GZ c9gz = (C9GZ) ((C194609Ga) c194619Gb.A0O(C194609Ga.class, -167028600)).A0L(1655870916, C9GZ.class, 1832862310);
                            zeroCmsUtil.A01 = ((C36881iW) zeroCmsUtil.A0D.get()).A06();
                            zeroCmsUtil.A04 = ((C1D8) zeroCmsUtil.A07.get()).A00().toString();
                            zeroCmsUtil.A02 = c9gz.A0t(309141118);
                            C7MU c7muListIterator = AbstractC165607oQ.A0x(c9gz, C9GY.class, -46661021, 495184308).listIterator();
                            HashMap mapA0w = AnonymousClass001.A0w();
                            while (c7muListIterator.hasNext()) {
                                C9GY c9gy = (C9GY) c7muListIterator.next();
                                if (c9gy != null && c9gy.A0t(-1003310003) != null && c9gy.A0t(951530617) != null) {
                                    mapA0w.put(c9gy.A0t(-1003310003), c9gy.A0t(951530617));
                                }
                            }
                            ZeroCmsUtil.A01(zeroCmsUtil, mapA0w);
                            try {
                                Map map = zeroCmsUtil.A05;
                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                                }
                                String string = jSONObjectA15.toString();
                                C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
                                C48c c48cA0V = C18P.A0V(zeroCmsUtil.A09);
                                c48cA0V.CkF((C28051Cd) c28991He.A0f.getValue(), zeroCmsUtil.A01);
                                c48cA0V.CkF((C28051Cd) c28991He.A0i.getValue(), zeroCmsUtil.A04);
                                c48cA0V.CkF((C28051Cd) c28991He.A0g.getValue(), zeroCmsUtil.A02);
                                c48cA0V.CkF((C28051Cd) c28991He.A0h.getValue(), string);
                                c48cA0V.commit();
                            } catch (JSONException e) {
                                C18N.A0I(zeroCmsUtil.A08).softReport("ZeroCmsUtil", "Error while serializing cms data", e);
                            }
                        }
                    }
                    C18N.A0I(zeroCmsUtil.A08).DBI("ZeroCmsUtil", "zero cms result is null");
                }
                return;
            default:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj3 = abstractC1519679d2.A03) == null) {
                    C18N.A0I(((C55U) this.A00).A00).DBI("ZeroBalanceUtils", "zero balance configs result is null");
                    return;
                }
                C55U c55u = (C55U) this.A00;
                HT4 ht4 = (HT4) obj3;
                if (ht4.A0O(C31623Epm.class, -219852917) != null && AbstractC165607oQ.A0F(ht4, C31623Epm.class, -219852917).A0L(-1253235398, C31622Epl.class, -921267183) != null) {
                    HT4 ht4A0J = C18N.A0J(AbstractC165607oQ.A0F(ht4, C31623Epm.class, -219852917), C31622Epl.class, -1253235398, -921267183);
                    ZeroBalanceConfigs zeroBalanceConfigs = new ZeroBalanceConfigs();
                    if (ht4A0J != null) {
                        zeroBalanceConfigs.mTitle = ht4A0J.A0q();
                        zeroBalanceConfigs.mDialogMessage = ht4A0J.A0t(570874896);
                        zeroBalanceConfigs.mConfirmButton = ht4A0J.A0t(668214673);
                        zeroBalanceConfigs.mSuccessMessage = ht4A0J.A0t(-1447218229);
                        zeroBalanceConfigs.mFailureMessage = ht4A0J.A0t(-1898336686);
                        zeroBalanceConfigs.mZbPingURL = ht4A0J.A0t(1694440537);
                        zeroBalanceConfigs.mUseLogo = ht4A0J.getBooleanValue(-283306653);
                        zeroBalanceConfigs.mZbDialogInterval = ht4A0J.getIntValue(-1609720123);
                        zeroBalanceConfigs.mZbDisableInterval = ht4A0J.getIntValue(1261453427);
                        zeroBalanceConfigs.mZbOptoutInterval = ht4A0J.getIntValue(1500581298);
                        zeroBalanceConfigs.mZbTimedFreeFBInterval = ht4A0J.getIntValue(-63267811);
                        zeroBalanceConfigs.mNotificationTitle = ht4A0J.A0t(-1484951036);
                        zeroBalanceConfigs.mNotificationContent = ht4A0J.A0t(1149978917);
                        zeroBalanceConfigs.mShowNotification = ht4A0J.getBooleanValue(2045156077);
                        zeroBalanceConfigs.mZbPingFreePixel = ht4A0J.A0t(-332810039);
                        zeroBalanceConfigs.mEncryptedUid = ht4A0J.A0t(-161305771);
                        zeroBalanceConfigs.mCarrierSignalPing = ht4A0J.A0t(-1817887262);
                        zeroBalanceConfigs.mPortalUrl = ht4A0J.A0t(269182748);
                        zeroBalanceConfigs.mPortalLandingUrl = ht4A0J.A0t(1354756084);
                        zeroBalanceConfigs.mPortalHost = ht4A0J.A0t(-245659237);
                        zeroBalanceConfigs.mZbTimeoutExternalUrl = ht4A0J.A0t(-989875760);
                        zeroBalanceConfigs.mZbRedirectExternalUrl = ht4A0J.A0t(-1823894361);
                    }
                    try {
                        String strA0T = C37991kY.A00().A0T(zeroBalanceConfigs);
                        C48c c48cA0V2 = C18P.A0V(c55u.A01);
                        c48cA0V2.CkF((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0a.getValue(), strA0T);
                        c48cA0V2.commit();
                    } catch (AbstractC79203mA e2) {
                        C18N.A0I(c55u.A00).softReport("ZeroBalanceUtils", "Error while serializing zero balance configs", e2);
                    }
                }
                C55U.A00(c55u);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f663$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C82g c82g = (C82g) this.A00;
                C82h c82h = (C82h) this.A01;
                th.getMessage();
                C09U c09uA00 = C09T.A00(th.getStackTrace());
                while (true) {
                    if (c09uA00.hasNext()) {
                        StackTraceElement stackTraceElement = (StackTraceElement) c09uA00.next();
                        String className = stackTraceElement.getClassName();
                        C24750yX.A0C(className);
                        if (AbstractC18130li.A0V(className, "ProactiveWarningLoader", false)) {
                            stackTraceElement.toString();
                        }
                    }
                }
                D9C d9c = (D9C) C273418w.A0D(c82g.A07);
                FbUserSession fbUserSession = c82g.A00;
                ThreadSummary threadSummary = c82h.A01;
                C24750yX.A0G(fbUserSession, 0);
                if (C18N.A1X(C273418w.A09(d9c.A03), 36317659339567876L) && threadSummary != null) {
                    ThreadKey threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    String strA0g = ThreadKey.A0q(threadKey) ? C18O.A0g(threadKey) : null;
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1344));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5N(ECE.A00(70), Boolean.valueOf(D9C.A00(d9c).A01(fbUserSession, String.valueOf(threadKey.A05))));
                        AbstractC165637oT.A19(c62112rgA0A, threadKey);
                        c62112rgA0A.A7f("thread_type", D9C.A02(fbUserSession, d9c, threadSummary));
                        if (strA0g != null) {
                            c62112rgA0A.A7f("other_user_id", strA0g);
                            c62112rgA0A.A5N(AbstractC22351AkC.A00(66), Boolean.valueOf(D9C.A00(d9c).A01(fbUserSession, strA0g)));
                        }
                        c62112rgA0A.Beo();
                    }
                }
                C82g.A01(c82g, c82h);
                C82g.A00(c82g, -1, false);
                return;
            case 1:
                C24750yX.A0G(th, 0);
                C4G2 c4g2 = ((C125375vG) this.A01).A00;
                if (c4g2 != null) {
                    c4g2.CCM(this.A00, th);
                    return;
                }
                return;
            case 2:
                ((N0N) this.A00).A00 = null;
                C18960nH.A0I("RecentStickerUtil", "Failed to delete recent sticker", th);
                return;
            case 3:
                ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) this.A00;
                synchronized (zeroCmsUtil.A0E) {
                    zeroCmsUtil.A00 = null;
                }
                return;
            default:
                C55U c55u = (C55U) this.A00;
                C18N.A0I(c55u.A00).softReport("ZeroBalanceUtils", "zero balance configs fetch failed", th);
                C55U.A00(c55u);
                return;
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (this.f663$t == 0) {
            C82g c82g = (C82g) this.A00;
            C82g.A01(c82g, (C82h) this.A01);
            C82g.A00(c82g, -1, false);
        }
    }

    public C9CO(FbUserSession fbUserSession, C55U c55u) {
        this.f663$t = 4;
        this.A00 = c55u;
        this.A01 = fbUserSession;
    }
}

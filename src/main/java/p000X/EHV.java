package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;

/* loaded from: classes7.dex */
public final class EHV implements HN9 {
    public final /* synthetic */ EHU A00;

    public EHV(EHU ehu) {
        this.A00 = ehu;
    }

    @Override // p000X.HN9
    public void CFd(MontageViewerPageFragmentModel montageViewerPageFragmentModel, MontageViewerPageFragmentModel montageViewerPageFragmentModel2) throws Throwable {
        int i;
        LithoView lithoView;
        boolean zA0Q = C24750yX.A0Q(0, montageViewerPageFragmentModel, montageViewerPageFragmentModel2);
        EHU ehu = this.A00;
        C02M.A05("MontageViewerPageController.onMontageViewerWarningScreenVisibilityChanged", 268288437);
        try {
            if (montageViewerPageFragmentModel.A0D) {
                if (!montageViewerPageFragmentModel2.A0D) {
                    EGJ egj = ehu.A0E;
                    if (egj.A0T != null) {
                        EGJ.A0l(egj);
                        EGJ.A0n(egj);
                    }
                    egj.A1i(false);
                    if (!egj.A1j()) {
                        egj.A1a();
                    }
                }
            } else if (montageViewerPageFragmentModel2.A0D) {
                EGJ egj2 = ehu.A0E;
                egj2.A1i(zA0Q);
                if (!egj2.A1j()) {
                    egj2.A0p.A03();
                }
            }
            C02M.A00(-1932666721);
            C02M.A05("MontageViewerPageController.onIntegrityDialogShowingChanged", -1711029135);
            try {
                if (montageViewerPageFragmentModel.A05) {
                    if (!montageViewerPageFragmentModel2.A05) {
                        ehu.A0E.A1c();
                    }
                } else if (montageViewerPageFragmentModel2.A05) {
                    ehu.A0E.A1b();
                }
                C02M.A00(-507857137);
                C02M.A05("MontageViewerPageController.onSyntheticContentTooltipShowingChanged", -1476522310);
                try {
                    if (montageViewerPageFragmentModel.A0A) {
                        if (!montageViewerPageFragmentModel2.A0A) {
                            ehu.A0E.A1c();
                        }
                    } else if (montageViewerPageFragmentModel2.A0A) {
                        ehu.A0E.A1b();
                    }
                    C02M.A00(1001624787);
                    C02M.A05("MontageViewerPageController.dispatchIsActiveBucketChanged", 1929810093);
                    try {
                        if (montageViewerPageFragmentModel.A03) {
                            if (!montageViewerPageFragmentModel2.A03) {
                                C4GG c4ggA0e = C18N.A0e(ehu.A03);
                                while (c4ggA0e.hasNext()) {
                                    AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                                    if (abstractC30302EHh instanceof C30304EHj) {
                                        C30304EHj c30304EHj = (C30304EHj) abstractC30302EHh;
                                        C273418w.A0G(c30304EHj.A07);
                                        if (C18N.A1V(C1DO.A0A, C1CO.A05(c30304EHj.A05), 72341328167508750L) && (lithoView = (LithoView) ((AbstractC30302EHh) c30304EHj).A00) != null) {
                                            lithoView.A10(null);
                                        }
                                    } else if (abstractC30302EHh instanceof C30301EHg) {
                                        ((C30301EHg) abstractC30302EHh).A00 = false;
                                    }
                                }
                            }
                        } else if (montageViewerPageFragmentModel2.A03) {
                            C4GG c4ggA0e2 = C18N.A0e(ehu.A03);
                            while (c4ggA0e2.hasNext()) {
                                AbstractC30302EHh abstractC30302EHh2 = (AbstractC30302EHh) c4ggA0e2.next();
                                if ((abstractC30302EHh2 instanceof C30301EHg) && abstractC30302EHh2.A01 != null && abstractC30302EHh2.A02 != null) {
                                    abstractC30302EHh2.A04();
                                }
                            }
                        }
                        C02M.A00(357994012);
                        C02M.A05("MontageViewerPageController.onTextExpandedChanged", -1602919052);
                        try {
                            if (montageViewerPageFragmentModel.A0B) {
                                if (!montageViewerPageFragmentModel2.A0B) {
                                    ehu.A0E.A1c();
                                }
                            } else if (montageViewerPageFragmentModel2.A0B) {
                                ehu.A0E.A1b();
                            }
                            C02M.A00(1978674382);
                            C02M.A05("MontageViewerPageController.onIsSelectedMediaLoadedChanged", -795558615);
                            try {
                                EGJ egj3 = ehu.A0E;
                                if (egj3.A1k() && !montageViewerPageFragmentModel.A09 && montageViewerPageFragmentModel2.A09) {
                                    if (AbstractC30282EGl.A01(egj3)) {
                                        egj3.By3();
                                    }
                                    egj3.A1c();
                                }
                                C02M.A00(1223998534);
                                C02M.A05("MontageViewerPageController.onReplyComposerVisibilityChanged", -204680030);
                                try {
                                    boolean z = montageViewerPageFragmentModel.A07;
                                    boolean z2 = montageViewerPageFragmentModel2.A07;
                                    if (z != z2) {
                                        if (z2) {
                                            egj3.A1b();
                                        } else {
                                            egj3.A1c();
                                        }
                                    }
                                    C02M.A00(1943327424);
                                } catch (Throwable th) {
                                    th = th;
                                    i = 601583403;
                                    C02M.A00(i);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i = -1884346321;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i = -85546270;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i = 1377358549;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i = -2055463288;
                }
            } catch (Throwable th6) {
                th = th6;
                i = -699067906;
            }
        } catch (Throwable th7) {
            th = th7;
            i = 839015293;
        }
    }
}

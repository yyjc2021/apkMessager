package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.N3v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48412N3v {
    public WeakReference A01;
    public WeakReference A02;
    public WeakReference A03;
    public WeakReference A04;
    public WeakReference A05;
    public WeakReference A06;
    public WeakReference A07;
    public WeakReference A08;
    public WeakReference A09;
    public WeakReference A0A;
    public WeakReference A0B;
    public WeakReference A0C;
    public WeakReference A0D;
    public WeakReference A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public final C273418w A0I = C273318u.A00(65552);
    public InterfaceC44532KyE A00 = new Nz8(C1BN.A08(AbstractC272018e.A05(65552)), this);

    public final QuicksilverWebviewService A00() {
        WeakReference weakReference = this.A0D;
        if (weakReference != null) {
            return (QuicksilverWebviewService) weakReference.get();
        }
        return null;
    }

    public final void A01() {
        A02();
        C1BN.A09();
        N6M.A01("Exception when trying to close overlay dialog activity", this.A06);
        N6M.A01("Exception when trying to close overlay dialog activity", this.A04);
        N6M.A01("Exception when trying to close overlay dialog activity", this.A05);
        A03();
        N6M.A01("Exception when trying to close overlay dialog activity", this.A08);
        A05();
        N6M.A01("Exception when trying to close overlay dialog activity", this.A0C);
        N6M.A01("Exception when trying to close overlay dialog activity", this.A07);
        A04();
        WeakReference weakReference = this.A0D;
        if (weakReference != null) {
            weakReference.clear();
            this.A0D = null;
        }
        this.A0F = false;
        this.A0G = false;
    }

    public final void A02() {
        QuicksilverWebviewService quicksilverWebviewService;
        WeakReference weakReference = this.A0D;
        if (weakReference != null && (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) != null) {
            quicksilverWebviewService.A05 = null;
        }
        N6M.A01("Exception when trying to close overlay activity", this.A0E);
    }

    public final void A03() {
        QuicksilverWebviewService quicksilverWebviewService;
        WeakReference weakReference = this.A0D;
        if (weakReference != null && (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) != null) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A0I);
            C48322MzG c48322MzG = (C48322MzG) C273418w.A0D(quicksilverWebviewService.A0z);
            if (c48322MzG != null) {
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 1);
                MRN mrn = new MRN();
                mrn.A01 = num;
                mrn.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48322MzG.A00(mrn, num);
            }
        }
        N6M.A01("Exception when trying to close overlay dialog activity", this.A09);
    }

    public final void A04() {
        QuicksilverWebviewService quicksilverWebviewService;
        WeakReference weakReference = this.A0D;
        if (weakReference != null && (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) != null) {
            quicksilverWebviewService.A06 = null;
        }
        N6M.A01("Exception when trying to close overlay dialog activity", this.A0A);
    }

    public final void A05() {
        C48322MzG c48322MzG;
        N6M.A01("Exception when trying to close overlay dialog activity", this.A0B);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A0I);
        QuicksilverWebviewService quicksilverWebviewServiceA00 = A00();
        if (quicksilverWebviewServiceA00 == null || (c48322MzG = (C48322MzG) C273418w.A0D(quicksilverWebviewServiceA00.A0z)) == null) {
            return;
        }
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 1);
        MRN mrn = new MRN();
        mrn.A01 = num;
        mrn.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48322MzG.A00(mrn, C0RG.A01);
    }

    public final void A06() {
        QuicksilverWebviewService quicksilverWebviewService;
        try {
            WeakReference weakReference = this.A0D;
            if (weakReference != null && (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) != null) {
                quicksilverWebviewService.CvA(MJD.A0R);
            }
            A02();
        } catch (Exception e) {
            C18960nH.A0H("QuicksilverOverlayViewManager", "error in tryShutdownSeparateProcessPlayer", e);
        }
    }
}

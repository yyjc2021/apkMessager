package p000X;

import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.OxO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51671OxO extends R5S implements InterfaceC56147Rwm {
    public InterfaceC56033Ruf A00;
    public final QEJ A01;
    public final C8F9 A02;
    public final Object A03;
    public volatile InterfaceC55902Rs4 A04;
    public volatile Integer A05;

    public C51671OxO(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A03 = AnonymousClass001.A0S();
        this.A02 = AbstractC50863Ofy.A0U();
        this.A05 = C0RG.A00;
        this.A01 = new QEJ(this);
    }

    public static void A00(C51671OxO c51671OxO) {
        List list = c51671OxO.A02.A00;
        if (0 < list.size()) {
            list.get(0);
            throw AnonymousClass001.A0R("onVideoCaptureError");
        }
    }

    @Override // p000X.InterfaceC56147Rwm
    public void CwN() {
        C53735QZy c53735QZy = new C53735QZy();
        c53735QZy.A02(AbstractC53883Qhv.A0N, false);
        this.A00.BkU(new P3R(1), c53735QZy.A01());
    }

    @Override // p000X.InterfaceC56147Rwm
    public void DCt(InterfaceC55902Rs4 interfaceC55902Rs4, File file) {
        if (file == null) {
            throw AnonymousClass001.A0T("Both outputFile and outputFileDescriptor cannot be null, one must contain a valid value");
        }
        if (!R5S.A09(this, InterfaceC56061Rv9.A06, false) && this.A00.BaH()) {
            C54138Qq1.A05(interfaceC55902Rs4, AnonymousClass001.A0P("Cannot start video recording while camera is paused."));
            return;
        }
        synchronized (this.A03) {
            Integer num = this.A05;
            Integer num2 = C0RG.A01;
            if (num == num2) {
                C54138Qq1.A05(interfaceC55902Rs4, AnonymousClass001.A0P("Cannot start video recording. Another recording already in progress"));
            } else {
                QSw.A00(InterfaceC56103Rvt.A02(super.A00, InterfaceC56158Rwx.A00), "OpticVideoCaptureCoordinator", AbstractC165607oQ.A06(this));
                C51795P3a c51795P3a = new C51795P3a(this, 8);
                this.A05 = num2;
                this.A04 = interfaceC55902Rs4;
                List list = this.A02.A00;
                if (0 < list.size()) {
                    list.get(0);
                    throw AnonymousClass001.A0R("onVideoCaptureStarted");
                }
                this.A00.DCy(c51795P3a, file);
            }
        }
    }

    @Override // p000X.InterfaceC56147Rwm
    public void DDT() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.A03) {
            if (this.A05 == C0RG.A01) {
                this.A00.DDS(new P3T(countDownLatch, this, 1), false);
            }
        }
    }
}

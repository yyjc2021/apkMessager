package p000X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;
import java.io.IOException;

/* renamed from: X.OxK */
/* loaded from: classes10.dex */
public final class C51667OxK extends R5S implements L6J {
    public int A00;
    public L6K A01;
    public InterfaceC56151Rwq A02;
    public InterfaceC56152Rwr A03;
    public final InterfaceC56158Rwx A04;
    public final InterfaceC55688Rmp A05;
    public final InterfaceC56157Rww A06;
    public final Object A07;
    public volatile QHE A08;
    public volatile boolean A09;

    public C51667OxK(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A09 = true;
        this.A07 = AnonymousClass001.A0S();
        Q6E q6e = InterfaceC56157Rww.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = super.A00;
        this.A06 = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(q6e);
        Q6E q6e2 = InterfaceC56158Rwx.A00;
        this.A04 = interfaceC56103Rvt2.BVy(q6e2) ? InterfaceC56103Rvt.A02(interfaceC56103Rvt2, q6e2) : null;
        this.A05 = new C54463R6w(this, 0);
    }

    public static final void A00(Bitmap bitmap, InterfaceC55791Rph interfaceC55791Rph, C52437PnJ c52437PnJ, InterfaceC55792Rpi interfaceC55792Rpi, C51667OxK c51667OxK, File file) {
        if (Thread.currentThread() == AbstractC36437HSs.A15()) {
            throw AnonymousClass001.A0T("Method handlePreviewPhotoTaken must be invoked on a background thread");
        }
        if (file == null || interfaceC55792Rpi == null) {
            A01(c51667OxK);
            C54138Qq1.A01(bitmap, interfaceC55791Rph, c52437PnJ, null);
        } else {
            IOException iOExceptionA02 = AbstractC53946Qjc.A02(bitmap, file);
            A01(c51667OxK);
            C54138Qq1.A01(bitmap, interfaceC55791Rph, c52437PnJ, null);
            C54138Qq1.A04(interfaceC55792Rpi, file, iOExceptionA02);
        }
    }

    public static final void A01(C51667OxK c51667OxK) {
        synchronized (c51667OxK.A07) {
            c51667OxK.A08 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0125  */
    @Override // p000X.L6J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DEc(JU6 ju6, InterfaceC55791Rph interfaceC55791Rph, InterfaceC55792Rpi interfaceC55792Rpi) {
        boolean z;
        Integer num;
        L6K l6k;
        boolean z2;
        int width;
        View view;
        View viewB7A;
        InterfaceC55995Rtw interfaceC55995Rtw;
        if (!(interfaceC55791Rph instanceof InterfaceC56117RwH) && !(interfaceC55791Rph instanceof R2P) && !(interfaceC55791Rph instanceof R2O)) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(interfaceC55791Rph, "Photo callback type not supported: ", AnonymousClass001.A0k()));
        }
        if (interfaceC55792Rpi != null && !(interfaceC55792Rpi instanceof L0I) && !(interfaceC55792Rpi instanceof C49178Nid)) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(interfaceC55792Rpi, "Photo file callback type not supported: ", AnonymousClass001.A0k()));
        }
        InterfaceC56152Rwr interfaceC56152Rwr = this.A03;
        int height = 0;
        if (interfaceC56152Rwr != null) {
            z = interfaceC56152Rwr.BRu();
        }
        Boolean bool = true;
        boolean z3 = !C24750yX.areEqual(ju6.A02, bool) && (bool.equals(ju6.A01) || !(z || (interfaceC55995Rtw = this.A01) == null || !R5S.A09((R5S) interfaceC55995Rtw, InterfaceC56061Rv9.A09, bool)));
        InterfaceC56158Rwx interfaceC56158Rwx = this.A04;
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A02(interfaceC56158Rwx, z3 ? C0RG.A0C : C0RG.A00, "PhotoCaptureControllerImpl", hashCode());
        }
        boolean zA09 = R5S.A09(this, InterfaceC56061Rv9.A05, false);
        if (!this.A09 || zA09) {
            synchronized (this.A07) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.A08 != null) {
                    QHE qhe = this.A08;
                    C24750yX.A0F(qhe);
                    num = jElapsedRealtime - qhe.A00 < 1000 ? C0RG.A01 : C0RG.A0C;
                } else {
                    this.A08 = new QHE();
                    QHE qhe2 = this.A08;
                    C24750yX.A0F(qhe2);
                    qhe2.A01 = interfaceC55791Rph;
                    QHE qhe3 = this.A08;
                    C24750yX.A0F(qhe3);
                    qhe3.A00 = jElapsedRealtime;
                    num = C0RG.A00;
                }
            }
            if (num != C0RG.A01) {
                if (num != C0RG.A0C) {
                    File file = ju6.A00;
                    if (file != null && interfaceC55792Rpi == null) {
                        throw AnonymousClass001.A0T("Photo file was requested but file callback not provided.");
                    }
                    SystemClock.elapsedRealtime();
                    boolean z4 = ju6.A05;
                    boolean z5 = ju6.A07;
                    boolean z6 = ju6.A06;
                    Boolean bool2 = ju6.A03;
                    if ((bool2 == null || !bool2.booleanValue()) && (l6k = this.A01) != null) {
                        z2 = ((AbstractC51679OxY) l6k).A00 == 1;
                    }
                    Boolean bool3 = ju6.A04;
                    boolean zBooleanValue = bool3 != null ? bool3.booleanValue() : true;
                    C53719QZa c53719QZa = new C53719QZa();
                    c53719QZa.A01(C53719QZa.A04, Boolean.valueOf(!z6));
                    c53719QZa.A01(C53719QZa.A07, Boolean.valueOf(z5));
                    c53719QZa.A01(C53719QZa.A06, false);
                    InterfaceC56151Rwq interfaceC56151Rwq = this.A02;
                    if (interfaceC56151Rwq == null || (viewB7A = interfaceC56151Rwq.B7A()) == null) {
                        width = 0;
                    } else {
                        width = viewB7A.getWidth();
                        height = viewB7A.getHeight();
                    }
                    C53992Qki c53992Qki = new C53992Qki(width, height);
                    if (!z3) {
                        if (interfaceC55791Rph instanceof R2O) {
                            throw AnonymousClass001.A0T("Jpeg callback not supported for preview capture.");
                        }
                        InterfaceC56151Rwq interfaceC56151Rwq2 = this.A02;
                        if (interfaceC56151Rwq2 != null) {
                            interfaceC56151Rwq2.B6w(new R2P(ju6, interfaceC55791Rph, interfaceC55792Rpi, this, file));
                            return;
                        }
                        return;
                    }
                    R8B r8b = new R8B(interfaceC55791Rph, interfaceC55792Rpi, this, c53992Qki, file, z4, z2, z5, zBooleanValue);
                    L6K l6k2 = this.A01;
                    if (l6k2 != null) {
                        C51678OxX c51678OxX = (C51678OxX) l6k2;
                        R88 r88 = new R88(r8b, c51678OxX, 1);
                        if (((AbstractC51679OxY) c51678OxX).A00 == 1) {
                            QZf qZfA00 = C51678OxX.A00(c51678OxX);
                            if (qZfA00.A00 == 1 && (view = qZfA00.A01) != null && (view.getContext() instanceof Activity)) {
                                C51678OxX.A00(c51678OxX).A01(new C53458QIe(c51678OxX, r88, c53719QZa), 2000L);
                                return;
                            }
                        }
                        c51678OxX.A0i.DEf(r88, c53719QZa);
                        return;
                    }
                    return;
                }
                C54138Qq1.A03(interfaceC55791Rph, AnonymousClass001.A0P("Another photo capture in progress."));
            }
        } else {
            C54138Qq1.A03(interfaceC55791Rph, AnonymousClass001.A0P("Cannot take photo while camera is paused."));
        }
        if (interfaceC56158Rwx != null) {
            AbstractC21080A2f.A00(C51784P2p.A01("validateReadyToTakePhoto failed"), interfaceC56158Rwx, null, "PhotoCaptureControllerImpl", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, hashCode());
        }
    }
}

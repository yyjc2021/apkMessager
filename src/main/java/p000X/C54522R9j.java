package p000X;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import redex.C$StoreFenceHelper;

/* renamed from: X.R9j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54522R9j implements InterfaceC56095Rvk {
    public C50968Oho A00;
    public C50918Oh0 A01;
    public InterfaceC56174RxE A02;
    public SurfaceHolderCallbackC54152QxE A03;

    @Override // p000X.InterfaceC56095Rvk
    public /* synthetic */ void A9M(C133586Pj c133586Pj) {
    }

    @Override // p000X.InterfaceC56095Rvk
    public View ALO(Context context, ViewGroup viewGroup, C50905Ogl c50905Ogl, InterfaceC55869RrO interfaceC55869RrO) {
        InterfaceC56174RxE interfaceC56174RxE = this.A02;
        if (interfaceC56174RxE != null) {
            interfaceC56174RxE.Ce9();
        }
        C50968Oho c50968Oho = this.A00;
        SurfaceView smw = c50968Oho.A0J ? new SMW(context) : new C46450M1y(context);
        smw.setZOrderOnTop(c50968Oho.A0L);
        SurfaceHolderCallbackC54152QxE surfaceHolderCallbackC54152QxE = new SurfaceHolderCallbackC54152QxE();
        surfaceHolderCallbackC54152QxE.A01 = interfaceC55869RrO;
        surfaceHolderCallbackC54152QxE.A02 = c50968Oho;
        surfaceHolderCallbackC54152QxE.A03 = interfaceC56174RxE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = surfaceHolderCallbackC54152QxE;
        smw.getHolder().addCallback(surfaceHolderCallbackC54152QxE);
        if (c50968Oho.A0a) {
            smw.getHolder().setFormat(-1);
        }
        return smw;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50968Oho Afk() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56095Rvk
    public Surface Aqd() {
        SurfaceHolderCallbackC54152QxE surfaceHolderCallbackC54152QxE = this.A03;
        if (surfaceHolderCallbackC54152QxE != null) {
            return surfaceHolderCallbackC54152QxE.A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50918Oh0 Aqe() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56095Rvk
    public /* synthetic */ C53680QWn B6K() {
        return C53680QWn.A03;
    }

    @Override // p000X.InterfaceC56095Rvk
    public /* synthetic */ InterfaceC55543RkC BHI() {
        return null;
    }

    @Override // p000X.InterfaceC56095Rvk
    public boolean BXk() {
        return false;
    }

    @Override // p000X.InterfaceC56095Rvk
    public void C0E() {
        InterfaceC56174RxE interfaceC56174RxE = this.A02;
        if (interfaceC56174RxE != null) {
            interfaceC56174RxE.CeG();
        }
    }

    @Override // p000X.InterfaceC56095Rvk
    public /* synthetic */ void COs() {
    }

    @Override // p000X.InterfaceC56095Rvk
    public void Cdp(int i, int i2) {
    }
}

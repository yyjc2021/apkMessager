package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.onecamera.outputcontrollers.camera.basic.BasicCameraOutputController;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes10.dex */
public final class R4G implements InterfaceC22250AiV {
    public int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final InterfaceC22092Afa A03;
    public final QRk A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0K4 A07;

    public R4G(Context context, FbUserSession fbUserSession, InterfaceC22092Afa interfaceC22092Afa, int i) {
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A03 = interfaceC22092Afa;
        this.A00 = i;
        this.A07 = AnonymousClass016.A00(C0RG.A00, new C55321RfK(this, 43));
        this.A04 = new QRk();
        this.A06 = C273318u.A01(context, 16419);
        this.A05 = C273318u.A01(context, 66508);
    }

    public static final void A00(R4G r4g) {
        if (AbstractC50864Ofz.A05(r4g.A01) == 0) {
            ((C52886Pv8) r4g.A07.getValue()).A00.disconnect();
            ((InterfaceC22260Aig) r4g.A05.get()).onStop();
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
    }

    @Override // p000X.InterfaceC22250AiV
    public Integer Adc() {
        InterfaceC56169Rx8 interfaceC56169Rx8A01 = ((C52886Pv8) this.A07.getValue()).A01(InterfaceC56165Rx4.A00);
        C24750yX.A0C(interfaceC56169Rx8A01);
        C54043Qmt c54043Qmt = ((BasicCameraOutputController) ((InterfaceC56165Rx4) interfaceC56169Rx8A01)).A00;
        if (c54043Qmt != null) {
            return c54043Qmt.A0O.Ada() == 1 ? C0RG.A01 : C0RG.A0C;
        }
        throw AnonymousClass001.A0T("Camera has been released, cannot get current camera facing");
    }

    @Override // p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return (InterfaceC22260Aig) this.A05.get();
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        InterfaceC56148Rwn interfaceC56148Rwn = ((P3I) ((InterfaceC56164Rx3) ((C52886Pv8) this.A07.getValue()).A01(InterfaceC56164Rx3.A00))).A00;
        if (interfaceC56148Rwn == null) {
            return null;
        }
        QRD qrd = ((P2N) interfaceC56148Rwn).A04;
        if (qrd != null) {
            return qrd.A04;
        }
        C24750yX.A0O("arEngineHelper");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22250AiV
    public boolean Bch() {
        C272118f.A01(66143);
        return false;
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
        C18N.A14(this.A06).execute(new RQV(this, c201209gf));
    }

    @Override // p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        InterfaceC56165Rx4 interfaceC56165Rx4 = (InterfaceC56165Rx4) ((C52886Pv8) this.A07.getValue()).A01(InterfaceC56165Rx4.A00);
        P3R p3r = new P3R(0);
        C54043Qmt c54043Qmt = ((BasicCameraOutputController) interfaceC56165Rx4).A00;
        if (c54043Qmt != null) {
            c54043Qmt.A09(p3r);
        }
        return new C1FJ("Camera swapped");
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
        QRk qRk = this.A04;
        qRk.A03("countUpdateConnectedParticipantCount");
        qRk.A01(i);
        int i2 = this.A00;
        this.A00 = i;
        if (i2 < 2) {
            if (i < 2) {
                return;
            }
        } else if (i >= 2) {
            return;
        }
        qRk.A03("countOnParticipantTransition");
        C18N.A14(this.A06).execute(new RMM(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void destroy() {
        C18N.A14(this.A06).execute(new RMJ(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void start() {
        C18N.A14(this.A06).execute(new RMK(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void stop() {
        C18N.A14(this.A06).execute(new RML(this));
    }
}

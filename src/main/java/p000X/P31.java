package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class P31 extends R6L implements InterfaceC56155Rwu, InterfaceC55822RqI {
    public float A00;
    public int A01;
    public InterfaceC55631Rlt A02;
    public C53716QYx A03;
    public QFP A04;
    public QPm A05;
    public boolean A06;
    public boolean A07;
    public long A08;
    public Handler A09;
    public QGG A0A;
    public Runnable A0B;

    private final void A00(Runnable runnable) {
        Runnable runnable2;
        Handler handler = this.A09;
        if (handler != null && !C24750yX.areEqual(handler.getLooper(), Looper.myLooper())) {
            if (System.currentTimeMillis() - this.A08 > 15 && (runnable2 = this.A0B) != null) {
                handler.removeCallbacks(runnable2);
            }
            this.A08 = System.currentTimeMillis();
            this.A0B = runnable;
        }
        A01(runnable);
    }

    private final void A01(Runnable runnable) {
        Handler handler = this.A09;
        if (handler == null || C24750yX.areEqual(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public void A5j(MediaEffect mediaEffect, String str, String str2) {
        C24750yX.A0G(str, 1);
        A01(new RunnableC54953RUg(this, mediaEffect, str, str2));
    }

    @Override // p000X.InterfaceC56155Rwu
    public void A7o(String str, int i) {
        A01(new RTU(this, str, i));
    }

    @Override // p000X.R6L, p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        C24750yX.A0G(qjH, 0);
        super.BTP(qjH);
        C53716QYx c53716QYx = this.A03;
        AbstractC56314S0i.A02("[IgluFilterRenderer#pre-init]", new Object[0]);
        c53716QYx.A06 = qjH;
        c53716QYx.A03.BTP(qjH);
        AbstractC50863Ofy.A1Q("[IgluFilterRenderer#init]");
        this.A09 = qjH.A00;
    }

    @Override // p000X.InterfaceC56155Rwu
    public boolean BYO() {
        return true;
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        A00(new RunnableC54861RQm(this, interfaceC55820RqG));
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        A00(new RunnableC54862RQn(this, interfaceC55820RqG));
    }

    @Override // p000X.InterfaceC56155Rwu
    public void CoX(MediaEffect mediaEffect, String str, String str2) {
        A01(new RunnableC54954RUh(this, mediaEffect, str, str2));
    }

    @Override // p000X.InterfaceC56155Rwu
    public void Cpg(String str) {
        A01(new RunnableC54863RQo(this, str));
    }

    @Override // p000X.InterfaceC56155Rwu
    public void Cya(int i) {
        this.A01 = i;
    }

    @Override // p000X.InterfaceC56155Rwu
    public void D20(QGF qgf) {
    }

    @Override // p000X.InterfaceC56155Rwu
    public void D27(QGG qgg) {
        this.A0A = qgg;
    }

    @Override // p000X.InterfaceC56155Rwu
    public void DHx(MediaEffect mediaEffect, String str, String str2) {
        C18P.A1I(str, str2);
        A01(new RunnableC54955RUi(this, mediaEffect, str, str2));
    }

    @Override // p000X.InterfaceC56155Rwu
    public void reset() {
        this.A05 = new QPm(this.A02, super.A01, this.A03.A03, this.A04, this.A06);
    }
}

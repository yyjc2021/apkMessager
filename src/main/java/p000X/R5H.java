package p000X;

import android.content.Context;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.common.dextricks.Constants;
import com.facebook.inject.FbInjector;
import java.io.FileDescriptor;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R5H implements InterfaceC56007RuB {
    public final InterfaceC165147nR A00;
    public final Context A01;
    public final Handler A02;
    public final InterfaceC55596RlJ A03;
    public final C54212QyQ A04;

    public R5H() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A02 = AnonymousClass001.A09();
        C54234Qym c54234Qym = new C54234Qym();
        C54233Qyl c54233Qyl = new C54233Qyl();
        c54233Qyl.A00 = contextA00.getApplicationContext();
        c54233Qyl.A01 = c54234Qym;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c54233Qyl;
        C54212QyQ c54212QyQ = new C54212QyQ();
        this.A04 = c54212QyQ;
        RE5 re5 = new RE5(0);
        C56264RzG c56264RzG = new C56264RzG(contextA00, 7);
        C51154Ol6 c51154Ol6 = new C51154Ol6(0);
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        C132346Kn c132346Kn = C132346Kn.A02;
        C116795eF c116795eF = C116795eF.A03;
        C132556Li c132556Li = C132556Li.A01;
        InterfaceC132566Lj interfaceC132566Lj = InterfaceC132566Lj.A00;
        InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
        C54290Qzk c54290Qzk = new C54290Qzk(contextA00);
        c54290Qzk.A00 = c54233Qyl;
        C52632Pqe c52632Pqe = c54290Qzk.A01;
        if (c54233Qyl != c52632Pqe.A00) {
            c52632Pqe.A00 = c54233Qyl;
            c52632Pqe.A03.clear();
            c52632Pqe.A02.clear();
        }
        RE8 re8 = new RE8(c54290Qzk, 0);
        AbstractC40221pF abstractC40221pF = C6LD.A08;
        R05 r05 = new R05();
        C6LA c6la = C6LA.A0H;
        C56264RzG c56264RzG2 = new C56264RzG(new C6LD(contextA00, new C6LA(new C6LC(contextA00)), r05), 8);
        C54257QzB c54257QzB = new C54257QzB();
        c54257QzB.A00 = contextA00;
        c54257QzB.A01 = c54212QyQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = new C132586Ll(contextA00, looperMyLooper, null, c132346Kn, interfaceC111315Jt, interfaceC132566Lj, c132556Li, c116795eF, c51154Ol6, c56264RzG, re5, re8, new C56264RzG(c54257QzB, 1), c56264RzG2, "", 0, 0, 0L, false, false, true);
    }

    @Override // p000X.InterfaceC56007RuB
    public PlaybackParams B63() {
        PlaybackParams playbackParams = new PlaybackParams();
        C132586Ll c132586Ll = (C132586Ll) this.A00;
        C132586Ll.A0E(c132586Ll);
        PlaybackParams speed = playbackParams.setSpeed(c132586Ll.A0G.A04.A01);
        C24750yX.A0C(speed);
        return speed;
    }

    @Override // p000X.InterfaceC56007RuB
    public void CiR() {
        this.A02.post(new RMZ(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void CyF(FileDescriptor fileDescriptor) {
    }

    @Override // p000X.InterfaceC56007RuB
    public void D0h(QP2 qp2) {
        this.A02.post(new RunnableC54849RQa(qp2, this));
        this.A04.A00 = qp2;
    }

    @Override // p000X.InterfaceC56007RuB
    public void D2w(PlaybackParams playbackParams) {
        this.A02.post(new RunnableC54850RQb(playbackParams, this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void D5y(Uri uri) {
        InterfaceC55596RlJ interfaceC55596RlJ = this.A03;
        C6N3 c6n3 = C6N3.A00;
        C132986Mz c132986Mz = new C132986Mz(-1);
        try {
            final InterfaceC56065RvF interfaceC56065RvF = (InterfaceC56065RvF) AbstractC50864Ofz.A0u(Class.forName("androidx.media3.extractor.DefaultExtractorsFactory").asSubclass(InterfaceC56065RvF.class));
            InterfaceC161767he interfaceC161767he = new InterfaceC161767he() { // from class: X.Qzl
                @Override // p000X.InterfaceC161767he
                public final C133146Np ALV() {
                    return new C133146Np(interfaceC56065RvF);
                }
            };
            C6LX c6lx = new C6LX();
            c6lx.A01 = uri;
            c6lx.A09 = null;
            c6lx.A08 = null;
            this.A02.post(new RunnableC54851RQc(new C6N0(c6lx.A00(), interfaceC55596RlJ, c6n3, interfaceC161767he, c132986Mz, null, Constants.LOAD_RESULT_NEED_REOPTIMIZATION), this));
        } catch (ClassNotFoundException e) {
            throw C18N.A0r("Error instantiating DefaultExtractorsFactory", e);
        } catch (IllegalAccessException e2) {
            throw C18N.A0r("Error instantiating DefaultExtractorsFactory", e2);
        } catch (InstantiationException e3) {
            throw C18N.A0r("Error instantiating DefaultExtractorsFactory", e3);
        } catch (NoSuchMethodException e4) {
            throw C18N.A0r("Error instantiating DefaultExtractorsFactory", e4);
        } catch (InvocationTargetException e5) {
            throw C18N.A0r("Error instantiating DefaultExtractorsFactory", e5);
        }
    }

    @Override // p000X.InterfaceC56007RuB
    public int getCurrentPosition() {
        return (int) this.A00.Aho();
    }

    @Override // p000X.InterfaceC56007RuB
    public int getDuration() {
        return (int) this.A00.Aki();
    }

    @Override // p000X.InterfaceC56007RuB
    public boolean isPlaying() {
        return this.A02.post(new RMX(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void pause() {
        this.A02.post(new RMY(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void release() {
        this.A02.post(new RunnableC54756RMa(this));
    }

    @Override // p000X.InterfaceC56007RuB
    public void seekTo(int i) {
        this.A02.post(new RQZ(this, i));
    }

    @Override // p000X.InterfaceC56007RuB
    public void start() {
        this.A02.post(new RunnableC54757RMb(this));
    }
}

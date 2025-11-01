package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R97 implements InterfaceC56030Ruc, InterfaceC55706Rn7 {
    public static final HandlerThread A05 = AbstractC93744aC.A08("GrootVideoPlayerThread", -2);
    public View A00;
    public C131986Jb A01;
    public final InterfaceC22337Ajy A02;
    public final boolean A03;
    public final ViewOnAttachStateChangeListenerC54165QxU A04;

    public R97(Context context, ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU, EnumC25903CJb enumC25903CJb, Float f, boolean z) {
        InterfaceC56095Rvk interfaceC56095RvkA00;
        this.A04 = viewOnAttachStateChangeListenerC54165QxU;
        this.A03 = z;
        C50968Oho c50968Oho = new C50968Oho(false);
        int iOrdinal = enumC25903CJb.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            i = 2;
            if (iOrdinal != 1) {
                i = 3;
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
            }
        }
        c50968Oho.A05 = Integer.valueOf(i);
        c50968Oho.A04 = f != null ? Double.valueOf(f.floatValue()) : null;
        c50968Oho.A08 = true;
        c50968Oho.A0N = true;
        c50968Oho.A0S = true;
        c50968Oho.A0C = true;
        c50968Oho.A0D = true;
        c50968Oho.A0U = false;
        if (Build.VERSION.SDK_INT >= 29) {
            interfaceC56095RvkA00 = QAV.A00(c50968Oho);
        } else {
            InterfaceC55870RrP[] interfaceC55870RrPArr = (InterfaceC55870RrP[]) Arrays.copyOf(new InterfaceC55870RrP[]{null, null}, 2);
            C24750yX.A0G(interfaceC55870RrPArr, 1);
            C54525R9m c54525R9m = new C54525R9m();
            c54525R9m.A00 = interfaceC55870RrPArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C54522R9j c54522R9j = new C54522R9j();
            c54522R9j.A00 = c50968Oho;
            c54522R9j.A02 = c54525R9m;
            c54522R9j.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC56095RvkA00 = c54522R9j;
        }
        AnonymousClass890 anonymousClass890 = new AnonymousClass890();
        anonymousClass890.A06 = false;
        anonymousClass890.A03 = true;
        HandlerThread handlerThread = A05;
        if (!handlerThread.isAlive()) {
            handlerThread.start();
        }
        Looper looper = handlerThread.getLooper();
        C24750yX.A0G(interfaceC56095RvkA00, 0);
        if (looper == null) {
            looper = AbstractC50863Ofy.A0L(AbstractC93744aC.A08("HeroPlayerInternalThread", -2));
            C24750yX.A0C(looper);
        }
        R9E r9e = new R9E();
        R94 r94 = new R94();
        R95 r95 = new R95();
        Handler handlerA09 = AnonymousClass001.A09();
        R93 r93 = new R93();
        Object systemService = context.getSystemService("audio");
        C24750yX.A0K(systemService, AbstractC93724aA.A00(45));
        C82513sD c82513sD = new C82513sD((AudioManager) systemService);
        InterfaceC56087Rvc interfaceC56087Rvc = InterfaceC56087Rvc.A01;
        InterfaceC56079RvU interfaceC56079RvU = InterfaceC56079RvU.A01;
        R9C r9c = new R9C();
        InterfaceC22269Aip interfaceC22269Aip = C189118vc.A00;
        QQM qqm = C53670QWa.A04;
        if (!qqm.A02()) {
            qqm.A01(context, new QXF(null, null, null, HeroPlayerSetting.A01, new C54516R9d(), AnonymousClass001.A0w(), null, null, true));
        }
        final C53670QWa c53670QWaA00 = qqm.A00();
        this.A02 = new C50905Ogl(context, handlerA09, looper, c82513sD, interfaceC56079RvU, interfaceC22269Aip, anonymousClass890, r93, r94, r95, this, interfaceC56087Rvc, null, r9c, r9e, new C6JN(new InterfaceC162877jX() { // from class: X.R9P
            @Override // p000X.InterfaceC162877jX
            public /* bridge */ /* synthetic */ C115635cD AW8() {
                return C53670QWa.A00(c53670QWaA00);
            }
        }), qqm.A00().A00.A03, interfaceC56095RvkA00, null);
        View view = this.A00;
        if (view != null) {
            view.getHeight();
        }
        View view2 = this.A00;
        if (view2 != null) {
            view2.getWidth();
        }
    }

    @Override // p000X.InterfaceC55706Rn7
    public C115415bo Ax4() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void BqD(C6J6 c6j6, int i) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Bz2(List list) {
        Function1 function1;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C206429qi) it.next()).A00);
        }
        if (arrayListA1R.isEmpty() || (function1 = viewOnAttachStateChangeListenerC54165QxU.A05) == null) {
            return;
        }
        function1.invoke(C18O.A0j("\n", arrayListA1R, null));
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Bzd(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C1t(C6PD c6pd, List list, boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C29() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C3a(C53860QhX c53860QhX, String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C6w(String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void C9G() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CKZ(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp) {
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        ViewOnAttachStateChangeListenerC54165QxU.A01(viewOnAttachStateChangeListenerC54165QxU, C0RG.A15);
        viewOnAttachStateChangeListenerC54165QxU.A0L.A00();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CM4(String str) {
        ViewOnAttachStateChangeListenerC54165QxU.A01(this.A04, C0RG.A01);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CSl() {
        ViewOnAttachStateChangeListenerC54165QxU.A01(this.A04, C0RG.A0N);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CVr() {
        ViewOnAttachStateChangeListenerC54165QxU.A01(this.A04, C0RG.A0u);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CWz() {
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
        ViewOnAttachStateChangeListenerC54165QxU.A01(viewOnAttachStateChangeListenerC54165QxU, (r97 == null || !r97.A02.isPlaying()) ? C0RG.A0Y : C0RG.A0C);
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYX(String str) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYe() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CYt() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CaF(List list) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cb3(List list) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CdL() {
        this.A04.A0L.A00();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void CdU() {
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        R97 r97 = viewOnAttachStateChangeListenerC54165QxU.A02;
        if (r97 == null || r97.A02.AxW()) {
            return;
        }
        ViewOnAttachStateChangeListenerC54165QxU.A01(viewOnAttachStateChangeListenerC54165QxU, C0RG.A0j);
        viewOnAttachStateChangeListenerC54165QxU.A0L.A00();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdg(long j, boolean z) {
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        ViewOnAttachStateChangeListenerC54165QxU.A01(viewOnAttachStateChangeListenerC54165QxU, C0RG.A0Y);
        viewOnAttachStateChangeListenerC54165QxU.A0L.A00();
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdi() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdl() {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdq(int i, int i2, float f) {
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cdx(C6JP c6jp, String str, String str2, boolean z) {
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = this.A04;
        ViewOnAttachStateChangeListenerC54165QxU.A01(viewOnAttachStateChangeListenerC54165QxU, C0RG.A0C);
        if (viewOnAttachStateChangeListenerC54165QxU.A06 != null) {
            C52777PtD c52777PtD = viewOnAttachStateChangeListenerC54165QxU.A0L;
            if (c52777PtD.A04) {
                return;
            }
            c52777PtD.A04 = true;
            c52777PtD.A01.post(c52777PtD.A02);
        }
    }

    @Override // p000X.InterfaceC56030Ruc
    public void Cei(C53860QhX c53860QhX) {
    }
}

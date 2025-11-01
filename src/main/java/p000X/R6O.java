package p000X;

import android.os.Looper;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.onecamera.components.mediagraph.iglu.nativegraph.IgluFilterNativeGraph;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class R6O implements InterfaceC56154Rwt {
    public InterfaceC55992Rtt A00;
    public QjH A01;
    public R65 A02;
    public R69 A03;
    public final QYK A04;

    public R6O(QYK qyk) {
        this.A04 = qyk == null ? QYK.A01 : qyk;
    }

    public R69 A03() {
        if (this.A03 == null) {
            this.A03 = new R69(this.A04);
            AnonymousClass066.A00(this.A01);
            R69 r69 = this.A03;
            InterfaceC55992Rtt interfaceC55992Rtt = this.A00;
            AnonymousClass066.A00(interfaceC55992Rtt);
            r69.AAP(interfaceC55992Rtt);
        }
        return this.A03;
    }

    public void A04() {
        if (this instanceof C51785P2q) {
            C51785P2q c51785P2q = (C51785P2q) this;
            R6I r6i = c51785P2q.A01;
            if (r6i != null) {
                r6i.AO1();
                c51785P2q.A01 = null;
            }
            R6I r6i2 = c51785P2q.A02;
            if (r6i2 != null) {
                r6i2.AO1();
                c51785P2q.A02 = null;
                return;
            }
            return;
        }
        if (this instanceof C51786P2r) {
            C51786P2r c51786P2r = (C51786P2r) this;
            synchronized (this) {
                RWK rwk = c51786P2r.A00;
                if (rwk != null) {
                    C51047Oj9 c51047Oj9 = rwk.A02;
                    if (c51047Oj9 != null) {
                        c51047Oj9.A02();
                        rwk.A02 = null;
                    }
                    c51786P2r.A00 = null;
                }
                R6I r6i3 = c51786P2r.A01;
                if (r6i3 != null) {
                    r6i3.AO1();
                    c51786P2r.A01 = null;
                }
                c51786P2r.A03 = null;
            }
        }
        C51787P2s c51787P2s = (C51787P2s) this;
        synchronized (this) {
            C54444R6c c54444R6c = c51787P2s.A05;
            if (c54444R6c != null) {
                c54444R6c.AO1();
                c51787P2s.A05 = null;
            }
            C54444R6c c54444R6c2 = c51787P2s.A06;
            if (c54444R6c2 != null) {
                c54444R6c2.AO1();
                c51787P2s.A06 = null;
            }
            HashSet hashSet = c51787P2s.A08;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C53437QHg c53437QHg = (C53437QHg) it.next();
                if (c53437QHg != null) {
                    FilterManagerImpl filterManagerImpl = c53437QHg.A00;
                    if (filterManagerImpl != null) {
                        filterManagerImpl.release();
                        c53437QHg.A00 = null;
                    }
                    c53437QHg.A01 = null;
                }
            }
            hashSet.clear();
            SimpleTextureLoader simpleTextureLoader = c51787P2s.A01;
            if (simpleTextureLoader != null) {
                simpleTextureLoader.detach();
            }
            IgluFilterNativeGraph igluFilterNativeGraph = c51787P2s.A04;
            if (igluFilterNativeGraph != null) {
                igluFilterNativeGraph.detach();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05() {
        boolean z;
        QYK qyk;
        PhV phV;
        if (Looper.myLooper() != null) {
            z = Looper.myLooper().getThread() == AbstractC36437HSs.A15();
        }
        if (z) {
            qyk = this.A04;
            phV = PhV.A01;
        } else if (this.A01 == null) {
            qyk = this.A04;
            phV = PhV.A05;
        } else {
            if (this.A00 != null) {
                return true;
            }
            qyk = this.A04;
            phV = PhV.A08;
        }
        qyk.A00(phV);
        return false;
    }

    @Override // p000X.InterfaceC55910RsC
    public final void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        InterfaceC55992Rtt interfaceC55992Rtt2 = this.A00;
        if (interfaceC55992Rtt2 != null && interfaceC55992Rtt2 != interfaceC55992Rtt) {
            this.A04.A00(PhV.A02);
        }
        this.A00 = interfaceC55992Rtt;
    }

    @Override // p000X.InterfaceC55910RsC
    public final void AO1() {
        A04();
        this.A00 = null;
        R69 r69 = this.A03;
        if (r69 != null) {
            r69.AO1();
            this.A03 = null;
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public final void BTP(QjH qjH) {
        QjH qjH2 = this.A01;
        if (qjH2 != null && qjH2 != qjH) {
            this.A04.A00(PhV.A04);
        }
        this.A01 = qjH;
    }

    @Override // p000X.InterfaceC55910RsC
    public final void release() {
        this.A01 = null;
    }
}

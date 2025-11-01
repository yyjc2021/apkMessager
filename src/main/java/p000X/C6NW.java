package p000X;

import android.util.Pair;
import androidx.media3.common.Timeline;
import java.io.IOException;
import java.util.List;

/* renamed from: X.6NW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NW implements InterfaceC164757mi, InterfaceC55929Rsf {
    public final C6NB A00;
    public final /* synthetic */ C6MC A01;

    public C6NW(C6NB c6nb, C6MC c6mc) {
        this.A01 = c6mc;
        this.A00 = c6nb;
    }

    private Pair A00(C132726Lz c132726Lz, int i) {
        C132726Lz c132726LzA01 = null;
        if (c132726Lz != null) {
            C6NB c6nb = this.A00;
            int i2 = 0;
            while (true) {
                List list = c6nb.A04;
                if (i2 >= list.size()) {
                    return null;
                }
                if (((C1520779o) list.get(i2)).A03 == c132726Lz.A03) {
                    Object obj = c132726Lz.A04;
                    Object obj2 = c6nb.A03;
                    Timeline timeline = Timeline.A00;
                    c132726LzA01 = c132726Lz.A01(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
        }
        return Pair.create(Integer.valueOf(i + this.A00.A00), c132726LzA01);
    }

    @Override // p000X.InterfaceC164757mi
    public void C1q(final C6O3 c6o3, C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            InterfaceC165097nK interfaceC165097nK = this.A01.A03;
            ((C6LR) interfaceC165097nK).A00.post(new Runnable() { // from class: X.6PA
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O3 c6o32 = c6o3;
                    c6nw.A01.A05.C1q(c6o32, (C132726Lz) pair.second, ((Number) pair.first).intValue());
                }
            });
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2B(C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RPQ
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda10";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    c6nw.A01.A05.C2B((C132726Lz) pair.second, AbstractC50864Ofz.A07(pair));
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2C(C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RPR
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda6";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    c6nw.A01.A05.C2C((C132726Lz) pair.second, AbstractC50864Ofz.A07(pair));
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2D(C132726Lz c132726Lz, int i, final int i2) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RSp
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda9";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    int i3 = i2;
                    c6nw.A01.A05.C2D((C132726Lz) pair.second, AbstractC50864Ofz.A07(pair), i3);
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2E(C132726Lz c132726Lz, final Exception exc, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RSo
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    Exception exc2 = exc;
                    c6nw.A01.A05.C2E((C132726Lz) pair.second, exc2, AbstractC50864Ofz.A07(pair));
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC55929Rsf
    public void C2G(C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RPS
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda7";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    c6nw.A01.A05.C2G((C132726Lz) pair.second, AbstractC50864Ofz.A07(pair));
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CC1(final C6O1 c6o1, final C6O3 c6o3, C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            InterfaceC165097nK interfaceC165097nK = this.A01.A03;
            ((C6LR) interfaceC165097nK).A00.post(new Runnable() { // from class: X.6Pt
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda1";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    c6nw.A01.A05.CC1(c6o12, c6o32, (C132726Lz) pair.second, AnonymousClass001.A01(pair.first));
                }
            });
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CC7(final C6O1 c6o1, final C6O3 c6o3, C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            InterfaceC165097nK interfaceC165097nK = this.A01.A03;
            ((C6LR) interfaceC165097nK).A00.post(new Runnable() { // from class: X.6kl
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    c6nw.A01.A05.CC7(c6o12, c6o32, (C132726Lz) pair.second, ((Number) pair.first).intValue());
                }
            });
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CCD(final C6O1 c6o1, final C6O3 c6o3, C132726Lz c132726Lz, final IOException iOException, int i, final boolean z) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RVV
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda11";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    IOException iOException2 = iOException;
                    boolean z2 = z;
                    c6nw.A01.A05.CCD(c6o12, c6o32, (C132726Lz) pair.second, iOException2, AbstractC50864Ofz.A07(pair), z2);
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC164757mi
    public void CCe(final C6O1 c6o1, final C6O3 c6o3, C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RUV
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O1 c6o12 = c6o1;
                    C6O3 c6o32 = c6o3;
                    c6nw.A01.A05.CCe(c6o12, c6o32, (C132726Lz) pair.second, AbstractC50864Ofz.A07(pair));
                }
            }, this.A01.A03);
        }
    }

    @Override // p000X.InterfaceC164757mi
    public /* synthetic */ void CCf(C6O1 c6o1, C6O3 c6o3, C132726Lz c132726Lz, int i, int i2) {
    }

    @Override // p000X.InterfaceC164757mi
    public void Ccm(final C6O3 c6o3, C132726Lz c132726Lz, int i) {
        final Pair pairA00 = A00(c132726Lz, i);
        if (pairA00 != null) {
            AbstractC93734aB.A1W(new Runnable() { // from class: X.RSn
                public static final String __redex_internal_original_name = "MediaSourceList$ForwardingEventListener$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C6NW c6nw = this;
                    Pair pair = pairA00;
                    C6O3 c6o32 = c6o3;
                    InterfaceC165137nQ interfaceC165137nQ = c6nw.A01.A05;
                    int iA07 = AbstractC50864Ofz.A07(pair);
                    Object obj = pair.second;
                    AbstractC116205dI.A01(obj);
                    interfaceC165137nQ.Ccm(c6o32, (C132726Lz) obj, iA07);
                }
            }, this.A01.A03);
        }
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.6ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141526ji {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final long A04;
    public final FbUserSession A05;
    public final C141516jh A06;
    public final /* synthetic */ C141506jg A07;

    public C141526ji(FbUserSession fbUserSession, C141506jg c141506jg, C141516jh c141516jh, long j) {
        C24750yX.A0G(c141516jh, 4);
        this.A07 = c141506jg;
        this.A05 = fbUserSession;
        this.A04 = j;
        this.A06 = c141516jh;
    }

    public static final boolean A00(C141526ji c141526ji) {
        C141506jg c141506jg = c141526ji.A07;
        long j = c141526ji.A04;
        Map map = c141506jg.A00;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j));
            if (weakReference == null) {
                return false;
            }
            return C24750yX.areEqual(weakReference.get(), c141526ji);
        }
    }

    public final void A01() {
        synchronized (this) {
            if (A00(this)) {
                C141516jh c141516jh = this.A06;
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                InterfaceC140006gt interfaceC140006gt = c141516jh.A00;
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.Bdj(num.intValue() != 0 ? "THREAD_LEFT" : "NOTICE_DISMISSED_BY_USER");
                }
                C141506jg.A00(this.A07, this.A04);
            }
        }
    }

    @NeverInline
    public final void A02() {
        InterfaceC140006gt interfaceC140006gt;
        synchronized (this) {
            if (A00(this) && !this.A02) {
                this.A02 = true;
                C141516jh c141516jh = this.A06;
                if (C82e.A04.stepType != C82f.A02 && (interfaceC140006gt = c141516jh.A00) != null) {
                    interfaceC140006gt.DD5("DATA_MODEL_PROCESSED");
                }
            }
        }
    }

    public final void A03() {
        synchronized (this) {
            if (A00(this)) {
                C141516jh c141516jh = this.A06;
                InterfaceC140006gt interfaceC140006gt = c141516jh.A00;
                if (interfaceC140006gt != null) {
                    interfaceC140006gt.Bij();
                }
                c141516jh.A00 = null;
                C141506jg.A00(this.A07, this.A04);
            }
        }
    }

    public final void A04() {
        synchronized (this) {
            if (A00(this) && !this.A03) {
                this.A03 = true;
                C141516jh c141516jh = this.A06;
                c141516jh.A02.A00.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317659339764485L)) {
                    c141516jh.A00 = ((C125205uu) c141516jh.A03.A00.get()).A02(321003808);
                }
                c141516jh.A01(C82e.A02);
                c141516jh.A01(C82e.A03);
                c141516jh.A01(C82e.A04);
            }
        }
    }

    public final void A05(boolean z) {
        synchronized (this) {
            if (A00(this)) {
                if (z) {
                    C141516jh c141516jh = this.A06;
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    InterfaceC140006gt interfaceC140006gt = c141516jh.A00;
                    if (interfaceC140006gt != null) {
                        interfaceC140006gt.Bdj(num.intValue() != 0 ? "THREAD_LEFT" : "NOTICE_DISMISSED_BY_USER");
                    }
                } else {
                    C141516jh c141516jh2 = this.A06;
                    InterfaceC140006gt interfaceC140006gt2 = c141516jh2.A00;
                    if (interfaceC140006gt2 != null) {
                        interfaceC140006gt2.Bij();
                    }
                    c141516jh2.A00 = null;
                }
                C141506jg.A00(this.A07, this.A04);
            }
        }
    }
}

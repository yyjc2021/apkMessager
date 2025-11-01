package p000X;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;

/* renamed from: X.3TR */
/* loaded from: classes2.dex */
public final class C3TR implements C4HM {
    public C4D9 A00;
    public C70703Nc A01;
    public C70713Nd A02;
    public Callable A03;
    public volatile InterfaceC88944Cu A04;
    public volatile C91764Qe A05;

    public C91764Qe A00() {
        if (this.A05 == null) {
            synchronized (this) {
                if (this.A05 == null) {
                    try {
                        C91764Qe c91764Qe = (C91764Qe) this.A03.call();
                        Preconditions.checkNotNull(c91764Qe);
                        this.A05 = c91764Qe;
                        C4D9 c4d9 = this.A00;
                        if (c4d9 != null) {
                            this.A05.A01(c4d9);
                        }
                        InterfaceC88944Cu interfaceC88944Cu = this.A04;
                        if (interfaceC88944Cu != null) {
                            this.A05.A0J = interfaceC88944Cu;
                        }
                    } catch (Exception e) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
            }
        }
        return this.A05;
    }

    @Override // p000X.C4HM
    public InterfaceC89204Dz Afp() {
        return A00();
    }

    @Override // p000X.C4HM
    public C4DO B5c() {
        return this.A02;
    }

    @Override // p000X.C4HM
    public C4LX B5d() {
        return this.A01;
    }
}

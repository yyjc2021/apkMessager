package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gri, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35418Gri implements InterfaceC36409HRj {
    public long A00;
    public boolean A01;
    public final InterfaceC43091uq A02;
    public final InterfaceC43091uq A03;
    public final boolean A04;
    public final int A05;
    public final FbUserSession A06;
    public final ThreadSummary A07;
    public final C41331rM A08;
    public final String A09;

    public C35418Gri(FbUserSession fbUserSession, ThreadSummary threadSummary, C41331rM c41331rM, String str, int i, boolean z) {
        this.A06 = fbUserSession;
        this.A07 = threadSummary;
        this.A09 = str;
        this.A08 = c41331rM;
        this.A04 = z;
        this.A05 = i;
        Integer num = C0RG.A00;
        this.A03 = AbstractC43111us.A00(num, 0);
        this.A02 = AbstractC43111us.A00(num, 0);
        this.A01 = true;
        this.A00 = Long.MAX_VALUE;
    }

    @Override // p000X.InterfaceC36409HRj
    public void AFt() {
    }

    @Override // p000X.InterfaceC36409HRj
    public boolean Ar5() {
        return this.A01;
    }

    @Override // p000X.InterfaceC36409HRj
    public InterfaceC43091uq Azr() {
        return this.A02;
    }

    @Override // p000X.InterfaceC36409HRj
    public InterfaceC43091uq Azu() {
        return this.A03;
    }

    @Override // p000X.InterfaceC36409HRj
    public void BeA() {
        if (this.A05 != 2) {
            this.A08.A0E(this.A06, new GnF(this), this.A09, Long.MAX_VALUE);
            return;
        }
        ThreadSummary threadSummary = this.A07;
        if (threadSummary != null) {
            this.A08.A0D(this.A06, threadSummary, new GnI(this, 3), this.A09, this.A00, this.A04, false);
        }
    }

    @Override // p000X.InterfaceC36409HRj
    public void BeH() {
        if (!this.A01 || this.A00 == Long.MAX_VALUE) {
            return;
        }
        BeA();
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Grj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35419Grj implements InterfaceC36409HRj {
    public String A00;
    public boolean A01;
    public final InterfaceC43091uq A02;
    public final InterfaceC43091uq A03;
    public final int A04;
    public final FbUserSession A05;
    public final ThreadSummary A06;
    public final C41331rM A07;
    public final Long A08;
    public final String A09;

    public C35419Grj(FbUserSession fbUserSession, ThreadSummary threadSummary, C41331rM c41331rM, Long l, String str, int i) {
        AbstractC93764aE.A0k(1, fbUserSession, str, c41331rM);
        this.A05 = fbUserSession;
        this.A06 = threadSummary;
        this.A09 = str;
        this.A07 = c41331rM;
        this.A08 = l;
        this.A04 = i;
        Integer num = C0RG.A00;
        this.A03 = AbstractC43111us.A00(num, 0);
        this.A02 = AbstractC43111us.A00(num, 0);
        this.A01 = true;
    }

    @Override // p000X.InterfaceC36409HRj
    public void AFt() {
        this.A07.A01 = null;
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
        ThreadSummary threadSummary;
        if (this.A04 != 2) {
            this.A07.A0F(this.A05, new GnH(this), this.A09);
            return;
        }
        Long l = this.A08;
        if (l == null || (threadSummary = this.A06) == null) {
            return;
        }
        this.A07.A0C(this.A05, threadSummary, new GnI(this, 4), this.A09, l.longValue());
    }

    @Override // p000X.InterfaceC36409HRj
    public void BeH() {
        if (this.A01) {
            this.A07.A0G(this.A05, this.A08, this.A09, String.valueOf(this.A00), this.A04);
        }
    }
}

package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.5qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123125qv extends C0JW implements UBS {
    public long A00;
    public C23951BSo A01;
    public ThreadSummary A02;
    public C31777EtC A03;
    public Long A04;

    public C123125qv(C23951BSo c23951BSo, ThreadSummary threadSummary, C31777EtC c31777EtC, Long l, long j) {
        this.A00 = j;
        this.A04 = l;
        this.A02 = threadSummary;
        this.A01 = c23951BSo;
        this.A03 = c31777EtC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.UBS
    public /* bridge */ /* synthetic */ InterfaceC60148UAs B8T() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C123125qv) {
                C123125qv c123125qv = (C123125qv) obj;
                if (this.A00 != c123125qv.A00 || !C24750yX.areEqual(this.A04, c123125qv.A04) || !C24750yX.areEqual(this.A02, c123125qv.A02) || !C24750yX.areEqual(this.A01, c123125qv.A01) || !C24750yX.areEqual(this.A03, c123125qv.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, ((C18O.A00(this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31)));
    }
}

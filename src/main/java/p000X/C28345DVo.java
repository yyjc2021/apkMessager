package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.DVo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28345DVo implements C8US, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f1367$t;
    public final Object A00;

    public C28345DVo(Object obj, int i) {
        this.f1367$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C8US
    public final void BUh(C80023nd c80023nd) {
        Cn3 cn3;
        if (this.f1367$t != 0) {
            C24750yX.A0G(c80023nd, 0);
            D3V.A00((D3V) this.A00, c80023nd);
            return;
        }
        C5Y c5y = (C5Y) this.A00;
        if (c5y.A0U().isPresent()) {
            C28201DPz c28201DPz = (C28201DPz) c5y.A0U().get();
            cn3 = new Cn3();
            C2N6.A06(c28201DPz);
            if (c28201DPz == null) {
                throw AnonymousClass001.A0R("mPendingParticipants");
            }
            cn3.A00 = c28201DPz.A00;
        } else {
            cn3 = new Cn3();
        }
        ImmutableList immutableListA00 = C5Y.A00(c5y);
        cn3.A00 = immutableListA00;
        C2N6.A07(immutableListA00, "pendingParticipants");
        C28201DPz c28201DPz2 = new C28201DPz();
        ImmutableList immutableList = cn3.A00;
        C2N6.A07(immutableList, "pendingParticipants");
        c28201DPz2.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5y.A0a(c28201DPz2);
    }
}

package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.KDe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42584KDe implements HNQ {
    public final /* synthetic */ C7TC A00;

    public C42584KDe(C7TC c7tc) {
        this.A00 = c7tc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HNQ
    public final void CFD(Message message) {
        C40629JLx c40629JLx;
        C7TC c7tc = this.A00;
        int size = c7tc.A05.size();
        for (int i = 0; i < size; i++) {
            if (C24750yX.areEqual(((C40221J5k) c7tc.A05.get(i)).A04, message.A1f)) {
                AnonymousClass001.A1J(c7tc.A06, i);
                if (c7tc.A00 == i && (c40629JLx = c7tc.A03.A00.A0I) != null) {
                    c40629JLx.A00.A0z();
                }
            }
        }
    }
}

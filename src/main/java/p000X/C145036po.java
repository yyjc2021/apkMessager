package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145036po extends LiveData {
    public C61622qr A00;
    public Integer A01;
    public final LiveData A02;
    public final Observer A03;
    public final Observer A04;
    public final /* synthetic */ C43421vW A05;

    public C145036po(FbUserSession fbUserSession, C43421vW c43421vW, ThreadKey threadKey) {
        this.A05 = c43421vW;
        final int i = 1;
        this.A04 = new Observer(this, i) { // from class: X.2uy

            /* renamed from: $t */
            public final int f252$t;
            public final Object A00;

            {
                this.f252$t = i;
                this.A00 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[PHI: r3 r4 r6
              0x0048: PHI (r3v2 X.2qr) = (r3v1 X.2qr), (r3v3 X.2qr) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
              0x0048: PHI (r4v2 X.6po) = (r4v1 X.6po), (r4v5 X.6po) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
              0x0048: PHI (r6v2 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v3 java.lang.Integer) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                C61622qr c61622qr;
                C145036po c145036po;
                C61622qr c61622qr2;
                Integer num;
                if (this.f252$t != 0) {
                    num = (Integer) obj;
                    c145036po = (C145036po) this.A00;
                    if (C24750yX.areEqual(c145036po.A01, num)) {
                        return;
                    }
                    c145036po.A01 = num;
                    if (num == null) {
                        c61622qr2 = c145036po.A00;
                    } else {
                        c61622qr = c145036po.A00;
                        c61622qr2 = null;
                        if (c61622qr != null) {
                            c61622qr2 = new C61622qr(3, num, c61622qr.A00);
                        }
                    }
                } else {
                    c61622qr = (C61622qr) obj;
                    c145036po = (C145036po) this.A00;
                    c61622qr2 = c61622qr;
                    if (C24750yX.areEqual(c145036po.A00, c61622qr)) {
                        return;
                    }
                    c145036po.A00 = c61622qr;
                    num = c145036po.A01;
                    if (c61622qr == null) {
                        c145036po.postValue(num != null ? new C61622qr(3, num, null) : null);
                        return;
                    } else if (num != null) {
                    }
                }
                c145036po.postValue(c61622qr2);
            }
        };
        final int i2 = 0;
        this.A03 = new Observer(this, i2) { // from class: X.2uy

            /* renamed from: $t */
            public final int f252$t;
            public final Object A00;

            {
                this.f252$t = i2;
                this.A00 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[PHI: r3 r4 r6
              0x0048: PHI (r3v2 X.2qr) = (r3v1 X.2qr), (r3v3 X.2qr) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
              0x0048: PHI (r4v2 X.6po) = (r4v1 X.6po), (r4v5 X.6po) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]
              0x0048: PHI (r6v2 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v3 java.lang.Integer) binds: [B:22:0x0046, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                C61622qr c61622qr;
                C145036po c145036po;
                C61622qr c61622qr2;
                Integer num;
                if (this.f252$t != 0) {
                    num = (Integer) obj;
                    c145036po = (C145036po) this.A00;
                    if (C24750yX.areEqual(c145036po.A01, num)) {
                        return;
                    }
                    c145036po.A01 = num;
                    if (num == null) {
                        c61622qr2 = c145036po.A00;
                    } else {
                        c61622qr = c145036po.A00;
                        c61622qr2 = null;
                        if (c61622qr != null) {
                            c61622qr2 = new C61622qr(3, num, c61622qr.A00);
                        }
                    }
                } else {
                    c61622qr = (C61622qr) obj;
                    c145036po = (C145036po) this.A00;
                    c61622qr2 = c61622qr;
                    if (C24750yX.areEqual(c145036po.A00, c61622qr)) {
                        return;
                    }
                    c145036po.A00 = c61622qr;
                    num = c145036po.A01;
                    if (c61622qr == null) {
                        c145036po.postValue(num != null ? new C61622qr(3, num, null) : null);
                        return;
                    } else if (num != null) {
                    }
                }
                c145036po.postValue(c61622qr2);
            }
        };
        this.A02 = C43421vW.A00(fbUserSession, c43421vW, threadKey);
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        ((LiveData) this.A05.A01.getValue()).observeForever(this.A04);
        this.A02.observeForever(this.A03);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        ((LiveData) this.A05.A01.getValue()).removeObserver(this.A04);
        this.A02.removeObserver(this.A03);
    }
}

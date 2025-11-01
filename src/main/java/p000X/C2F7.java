package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.2F7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2F7 {
    public InterfaceC88784By A00;
    public InterfaceC88784By A01;
    public final Context A02;
    public final C4GP A03;
    public final C2F5 A04;
    public final C0K4 A05;
    public final String A06;

    public C2F7(Context context, C4GP c4gp, C2F5 c2f5) {
        C24750yX.A0G(c2f5, 2);
        C24750yX.A0G(c4gp, 3);
        this.A06 = DGWRegionHintManager.SERVICE_KEY_MSYS;
        this.A04 = c2f5;
        this.A03 = c4gp;
        this.A02 = context;
        C2F8.A0L.add(DGWRegionHintManager.SERVICE_KEY_MSYS);
        this.A05 = AnonymousClass016.A00(C0RG.A0C, new C2r6(this, 28));
    }

    public InterfaceC88784By A00(C89894Hg c89894Hg, C2F9 c2f9, InterfaceC90594Kq interfaceC90594Kq, C2CD c2cd) {
        C50582Ks c50582Ks;
        if (!C24750yX.areEqual(this.A06, c2cd.A05.getScheme())) {
            return null;
        }
        synchronized (this) {
            if (this.A01 == null) {
                C50502Kj c50502KjA0C = c2f9.A0C((C4GP) this.A05.getValue());
                if (C2B6.A00().Bc3()) {
                    C2B6.A03("EncryptedMediaProducerSequenceFactory#getBitmapCacheGetToDecodeSequence");
                    try {
                        C66N c66n = new C66N(c89894Hg.A00(c50502KjA0C), this.A04);
                        InterfaceC88864Cj interfaceC88864Cj = c89894Hg.A08;
                        C4KP c4kp = c89894Hg.A07;
                        c50582Ks = new C50582Ks(c4kp, interfaceC88864Cj, c89894Hg.A0C(new C50552Ko(c4kp, c89894Hg.A0A, new C50542Kn(c4kp, interfaceC88864Cj, c66n)), interfaceC90594Kq));
                        C2B6.A02();
                    } catch (Throwable th) {
                        C2B6.A02();
                        throw th;
                    }
                } else {
                    C66N c66n2 = new C66N(c89894Hg.A00(c50502KjA0C), this.A04);
                    InterfaceC88864Cj interfaceC88864Cj2 = c89894Hg.A08;
                    C4KP c4kp2 = c89894Hg.A07;
                    c50582Ks = new C50582Ks(c4kp2, interfaceC88864Cj2, c89894Hg.A0C(new C50552Ko(c4kp2, c89894Hg.A0A, new C50542Kn(c4kp2, interfaceC88864Cj2, c66n2)), interfaceC90594Kq));
                }
                this.A01 = c50582Ks;
            }
        }
        InterfaceC88784By interfaceC88784By = this.A01;
        if (interfaceC88784By != null) {
            return interfaceC88784By;
        }
        C24750yX.A0O("encryptedMediaNetworkFetchSequence");
        throw C0RU.createAndThrow();
    }

    public InterfaceC88784By A01(C89894Hg c89894Hg, C2F9 c2f9, InterfaceC90594Kq interfaceC90594Kq, C2CD c2cd) {
        Uri uri = c2cd.A05;
        uri.getScheme();
        if (!C24750yX.areEqual(this.A06, uri.getScheme())) {
            return null;
        }
        synchronized (this) {
            if (this.A00 == null) {
                InterfaceC88784By interfaceC88784ByA0C = c89894Hg.A0C(c2f9.A0C((C4GP) this.A05.getValue()), interfaceC90594Kq);
                C71613Qw c71613Qw = new C71613Qw();
                c71613Qw.A00 = interfaceC88784ByA0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = c71613Qw;
            }
        }
        InterfaceC88784By interfaceC88784By = this.A00;
        if (interfaceC88784By != null) {
            return interfaceC88784By;
        }
        C24750yX.A0O("encryptedMediaEncodedSequence");
        throw C0RU.createAndThrow();
    }

    public C2F7() {
    }
}

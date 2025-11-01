package p000X;

import android.app.Application;
import com.facebook.endtoend.EndToEnd;

/* renamed from: X.17d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269417d implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f43$t;
    public final Object A00;
    public final Object A01;

    public C269417d(Application application, C23030uQ c23030uQ, int i) {
        this.f43$t = i;
        switch (i) {
            case 0:
            case 1:
            case 6:
            case 7:
            case 9:
            case 10:
                this.A00 = application;
                this.A01 = c23030uQ;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            default:
                this.A00 = application;
                this.A01 = c23030uQ;
                break;
        }
    }

    @Override // p000X.InterfaceC20940qo
    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
        long j;
        int i;
        int i2;
        long j2;
        switch (this.f43$t) {
            case 0:
                return new C054300s((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 1:
                return new C060103z((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 2:
                return new C23130ua((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 3:
                return new C23110uY((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 4:
                return new C23120uZ((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 5:
                return new C23100uX((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 6:
                return new C23160ud((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 7:
                return new C23150uc((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 8:
                C0v3 c0v3A05 = c21070r1.A0B;
                if (c0v3A05 == null) {
                    c0v3A05 = c21070r1.A05();
                }
                C19740oc c19740ocA04 = c21070r1.A09;
                if (c19740ocA04 == null) {
                    c19740ocA04 = c21070r1.A04();
                }
                if (EndToEnd.A05()) {
                    j = 12000;
                    i2 = Integer.MAX_VALUE;
                    i = 1;
                    j2 = 1;
                } else {
                    j = 120000;
                    i = 50;
                    i2 = 10;
                    j2 = 1000;
                }
                return new C059503r(c19740ocA04, new C059403q(i, i2, j, j2), (C22020se) this.A01, c0v3A05, (C24300xX) this.A00);
            case 9:
                return new C00M((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            case 10:
                return new C23180uf((Application) this.A00, (C23030uQ) this.A01, (C23050uS) c21070r1.A06().get());
            default:
                return null;
        }
    }

    public C269417d(C22020se c22020se, C24300xX c24300xX) {
        this.f43$t = 8;
        this.A00 = c24300xX;
        this.A01 = c22020se;
    }
}

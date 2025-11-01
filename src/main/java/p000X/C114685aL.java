package p000X;

import android.content.Context;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5aL */
/* loaded from: classes4.dex */
public final class C114685aL {
    public Future A00;
    public boolean A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C114695aM A04;
    public final AtomicInteger A05;
    public final Context A06;
    public final Context A07;

    public C114685aL() {
        Context contextA0D = C18N.A0D();
        this.A06 = contextA0D;
        this.A03 = C273518x.A00(16422);
        Context contextA0D2 = C18N.A0D();
        this.A07 = contextA0D2;
        this.A02 = C27791Ba.A00(contextA0D2, 131211);
        this.A05 = new AtomicInteger(0);
        C22605AoO c22605AoO = new C22605AoO(this, 48);
        C114695aM c114695aM = new C114695aM(AnonymousClass001.A09());
        c114695aM.A00 = contextA0D;
        c114695aM.A01 = c22605AoO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c114695aM;
    }
}

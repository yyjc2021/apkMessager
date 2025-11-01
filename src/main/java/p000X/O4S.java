package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4S implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2992$t;
    public final Object A00;
    public final Object A01;

    public O4S(Object obj, Object obj2, int i) {
        this.f2992$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC878647k
    public final ListenableFuture A8o(Object obj) {
        switch (this.f2992$t) {
            case 0:
                C32189F4o c32189F4o = (C32189F4o) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04((String) obj);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    return ((C6UY) c32189F4o.A01.get()).A01(fbUserSession, new C1521379v(false, uriA04));
                }
                C2N6.A07(uriA04, "url");
                throw C0RU.createAndThrow();
            case 1:
                Boolean bool = (Boolean) obj;
                return (bool == null || !bool.booleanValue()) ? C1E6.A09(bool) : ((N3y) this.A01).A08();
            default:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null || !bool2.booleanValue()) {
                    return null;
                }
                MY2 my2 = ((NxS) this.A00).A09;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ImmutableList immutableList = my2.A05;
                if (!immutableList.isEmpty()) {
                    ListenableFuture listenableFutureA09 = ((N3y) C18N.A0p(immutableList)).A09(fbUserSession2, "SEND");
                    for (int i = 1; i < immutableList.size(); i++) {
                        listenableFutureA09 = ECI.A0n(my2.A02, new O4T(fbUserSession2, (N3y) immutableList.get(i), my2, 6), listenableFutureA09);
                    }
                    return C2AA.A01(new KJ7(my2, 7), listenableFutureA09);
                }
                P2pPaymentData p2pPaymentData = my2.A04;
                P2pPaymentConfig p2pPaymentConfig = my2.A03;
                MG4 mg4 = MG4.SUCCESS;
                MSh mSh = new MSh();
                mSh.A02 = p2pPaymentData;
                mSh.A01 = p2pPaymentConfig;
                mSh.A00 = mg4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C1FJ(mSh);
        }
    }
}

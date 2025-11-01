package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.concurrent.ExecutionException;

/* renamed from: X.2h2 */
/* loaded from: classes2.dex */
public final class C57082h2 {
    public ImmutableList A00;
    public final C473726k A01;
    public final C273418w A02 = C273518x.A00(16424);
    public final C273418w A03;
    public final C273418w A04;
    public final C1Ae A05;

    public C57082h2(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 16740);
        this.A04 = C273318u.A03(interfaceC76673fl, 82799);
        this.A01 = (C473726k) C272118f.A01(16744);
    }

    public static final ImmutableList A00(FbUserSession fbUserSession, C57082h2 c57082h2, Collection collection) {
        C273418w.A07(c57082h2.A02).A00();
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C473126d c473126dA00 = ((C472926b) C273418w.A0D(c57082h2.A03)).A00("room audience");
        c473126dA00.A06 = collection;
        c473126dA00.A05 = C26W.A00;
        c473126dA00.A0H = true;
        try {
            builder.addAll(c57082h2.A01.A02(fbUserSession, c473126dA00));
            return C1C4.A01(builder);
        } finally {
        }
    }

    public final ImmutableList A01(FbUserSession fbUserSession, Collection collection) {
        C24750yX.A0I(fbUserSession, collection);
        C273418w.A07(this.A02).A00();
        ImmutableList immutableListA00 = A00(fbUserSession, this, collection);
        if (!AbstractC68803Dd.A00(immutableListA00, collection).isEmpty()) {
            try {
                ImmutableList immutableListA002 = ((C22491AmV) C273418w.A0D(this.A04)).A00(fbUserSession, AbstractC68803Dd.A00(immutableListA00, collection));
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(immutableListA00);
                ImmutableList immutableListA02 = C1C4.A02(builder, immutableListA002);
                C24750yX.A0F(immutableListA02);
                return immutableListA02;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return immutableListA00;
    }
}

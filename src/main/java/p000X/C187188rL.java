package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.8rL */
/* loaded from: classes5.dex */
public final class C187188rL implements InterfaceC75783dc {

    /* renamed from: $t */
    public final int f477$t;
    public final Object A00;
    public final Object A01;

    public C187188rL(InterfaceC75783dc interfaceC75783dc, C2BK c2bk, int i) {
        this.f477$t = i;
        if (i != 0) {
            this.A00 = interfaceC75783dc;
            this.A01 = c2bk;
        } else {
            this.A01 = c2bk;
            this.A00 = interfaceC75783dc;
        }
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        ListenableFuture listenableFutureATJ;
        C26G c26g;
        C22395Akv c22395Akv;
        int i;
        if (this.f477$t != 0) {
            C24750yX.A0G(immutableList, 0);
            listenableFutureATJ = ((InterfaceC75783dc) this.A00).ATJ(immutableList);
            c26g = C26G.A01;
            c22395Akv = new C22395Akv(this.A01, 22);
            i = 4;
        } else {
            C24750yX.A0G(immutableList, 0);
            ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableList.size());
            C48332Ba c48332Ba = (C48332Ba) AbstractC29061Hl.A06(((C2BK) this.A01).A00, 65744);
            C4GG c4ggA0e = C18N.A0e(immutableList);
            int i2 = 0;
            ImmutableList.Builder builder = null;
            while (c4ggA0e.hasNext()) {
                UserKey userKey = (UserKey) c4ggA0e.next();
                User userA00 = c48332Ba.A00(userKey);
                if (userA00 != null) {
                    builderBuilderWithExpectedSize.add((Object) userA00);
                    i2++;
                } else {
                    if (builder == null) {
                        builder = ImmutableList.builder();
                    }
                    builder.add((Object) userKey);
                }
            }
            if (builder == null) {
                return C1E6.A09(builderBuilderWithExpectedSize.build());
            }
            InterfaceC75783dc interfaceC75783dc = (InterfaceC75783dc) this.A00;
            if (i2 == 0) {
                return interfaceC75783dc.ATJ(immutableList);
            }
            listenableFutureATJ = interfaceC75783dc.ATJ(C1C4.A01(builder));
            c26g = C26G.A01;
            c22395Akv = new C22395Akv(builderBuilderWithExpectedSize, 21);
            i = 3;
        }
        return C2AA.A02(new C187268rU(c22395Akv, i), listenableFutureATJ, c26g);
    }
}

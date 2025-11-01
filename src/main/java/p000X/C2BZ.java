package p000X;

import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.2BZ */
/* loaded from: classes2.dex */
public final class C2BZ implements InterfaceC75783dc {
    public final InterfaceC75783dc A00;
    public final InterfaceC75783dc A01;

    public C2BZ(InterfaceC75783dc interfaceC75783dc, InterfaceC75783dc interfaceC75783dc2) {
        this.A00 = interfaceC75783dc;
        this.A01 = interfaceC75783dc2;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        InterfaceC75783dc interfaceC75783dc;
        C24750yX.A0G(immutableList, 0);
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((UserKey) it.next()).type == EnumC27841Bf.FACEBOOK) {
                i2++;
            } else {
                i++;
            }
        }
        if (i == 0) {
            interfaceC75783dc = this.A00;
        } else {
            if (i2 != 0) {
                ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(i2);
                ImmutableList.Builder builderBuilderWithExpectedSize2 = ImmutableList.builderWithExpectedSize(i);
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    UserKey userKey = (UserKey) c4ggA0e.next();
                    if (userKey.type == EnumC27841Bf.FACEBOOK) {
                        builderBuilderWithExpectedSize.add((Object) userKey);
                    } else {
                        builderBuilderWithExpectedSize2.add((Object) userKey);
                    }
                }
                ListenableFuture listenableFutureATJ = this.A00.ATJ(C1C4.A01(builderBuilderWithExpectedSize));
                ListenableFuture listenableFutureATJ2 = this.A01.ATJ(C1C4.A01(builderBuilderWithExpectedSize2));
                C24750yX.A0I(listenableFutureATJ, listenableFutureATJ2);
                return C1E6.A05(listenableFutureATJ, listenableFutureATJ2).A01(new C90V(listenableFutureATJ, listenableFutureATJ2, 3), C26G.A01);
            }
            interfaceC75783dc = this.A01;
        }
        return interfaceC75783dc.ATJ(immutableList);
    }
}

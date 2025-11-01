package p000X;

import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2BY */
/* loaded from: classes2.dex */
public final class C2BY implements InterfaceC75783dc {
    public final /* synthetic */ InterfaceC75783dc A00;
    public final /* synthetic */ Function1 A01;

    public C2BY(InterfaceC75783dc interfaceC75783dc, Function1 function1) {
        this.A01 = function1;
        this.A00 = interfaceC75783dc;
    }

    @Override // p000X.InterfaceC75783dc
    public ListenableFuture ATJ(ImmutableList immutableList) {
        String str;
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            return C1E6.A09(ImmutableList.m410of());
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            UserKey userKey = (UserKey) it.next();
            if (userKey.type == EnumC27841Bf.FACEBOOK) {
                try {
                    String str2 = userKey.f3830id;
                    C24750yX.A0C(str2);
                    builder.add((Object) Long.valueOf(Long.parseLong(str2)));
                } catch (NullPointerException unused) {
                    str = "Malformed ID detected, cannot be null";
                } catch (NumberFormatException unused2) {
                    str = "Malformed ID detected, cannot be converted to long";
                }
            } else {
                str = "FetchStrategyMsysDb doesn't (yet) support non-facebook user keys";
            }
            C18960nH.A0G("FetchStrategyMsysNetwork", str);
        }
        Function1 function1 = this.A01;
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        ListenableFuture listenableFuture = (ListenableFuture) function1.invoke(immutableListBuild);
        InterfaceC75783dc interfaceC75783dc = this.A00;
        return C24750yX.areEqual(interfaceC75783dc, C2BX.A00) ? listenableFuture : C2AA.A00(new C63752ui(new C61882rI(3, interfaceC75783dc, immutableList), 1), listenableFuture, C26G.A01);
    }
}

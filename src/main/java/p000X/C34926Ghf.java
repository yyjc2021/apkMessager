package p000X;

import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghf */
/* loaded from: classes7.dex */
public final class C34926Ghf implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RemoveMemberMethod";
    public final InterfaceC12750aj A00 = EGU.A00(this, 20);
    public final GFn A01 = (GFn) C272118f.A01(99905);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        RemoveMemberParams removeMemberParams = (RemoveMemberParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("id", AbstractC10760Rg.A0W("t_", removeMemberParams.A00.A0w())));
        ImmutableList immutableList = removeMemberParams.A02;
        if (immutableList.size() != 1 || !Objects.equal(((UserFbidIdentifier) immutableList.get(0)).A00, this.A00.get())) {
            ImmutableList immutableList2 = removeMemberParams.A02;
            C77173i9 c77173i9A0i = ECG.A0i();
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                c77173i9A0i.A0i(((UserFbidIdentifier) it.next()).A00);
            }
            arrayListA0t.add(new BasicNameValuePair("to", c77173i9A0i.toString()));
        }
        return new C864740u(C0RG.A00, "removeMembers", "DELETE", "/participants", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}

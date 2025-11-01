package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gjy */
/* loaded from: classes7.dex */
public final class C35067Gjy implements U9U {

    /* renamed from: $t */
    public final int f1849$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C35067Gjy(Object obj, Object obj2, int i) {
        this.f1849$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        switch (this.f1849$t) {
            case 0:
                C18P.A12(C18N.A0I(((EVq) this.A00).A0Q), "msgr_create_group_fragment", "Failed to fetch user from UserCache.");
                break;
            case 1:
                EVq eVq = (EVq) this.A00;
                C18P.A12(C18N.A0I(eVq.A0Q), "msgr_create_group_fragment", "Failed to fetch user from UserCache.");
                EVq.A06(eVq, (User) this.A01);
                break;
            default:
                C18960nH.A0F(EGJ.__redex_internal_original_name, "fetching user for updating user name view failed");
                ((EGJ) this.A00).A0D.setText("");
                ((Runnable) this.A01).run();
                break;
        }
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f1849$t) {
            case 0:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection != null && !immutableCollection.isEmpty()) {
                    C4GG it = immutableCollection.iterator();
                    while (it.hasNext()) {
                        ((ImmutableList.Builder) this.A01).add(it.next());
                    }
                    break;
                }
                break;
            case 1:
                EVq eVq = (EVq) this.A00;
                eVq.A0O.get();
                boolean zA00 = C136906bI.A00(eVq.getChildFragmentManager(), new C35002Giu(this, 0), (User) obj);
                User user = (User) this.A01;
                if (!zA00) {
                    EVq.A06(eVq, user);
                    break;
                } else {
                    EVq.A09(eVq, user, false);
                    break;
                }
            default:
                ((EGJ) this.A00).A0D.setText(AbstractC22353AkE.A0z((User) obj));
                ((Runnable) this.A01).run();
                break;
        }
    }
}

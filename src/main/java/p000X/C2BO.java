package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2BO */
/* loaded from: classes2.dex */
public final class C2BO {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final WeakReference A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;

    public C2BO(FbUserSession fbUserSession, WeakReference weakReference) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = weakReference;
        Object obj = weakReference.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = (Context) obj;
        this.A05 = C273318u.A01(context, 68349);
        this.A06 = C273318u.A01(context, 99186);
        this.A02 = C273318u.A01(context, 98313);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 16671);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 65744);
    }

    public static final String A00(ThreadKey threadKey) {
        if (threadKey == null) {
            return "";
        }
        return AbstractC1721982k.A00(threadKey.A15() ? C0RG.A0C : C0RG.A00);
    }

    public static final boolean A01(User user) {
        return user.A22 || user.A0r.A00(68);
    }

    public static final boolean A02(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C18N.A0Z(it).A0C()) {
                    return true;
                }
            }
            return false;
        }
    }

    public final C51b A03(ThreadKey threadKey) {
        if (threadKey == null) {
            return null;
        }
        if (!threadKey.A1F()) {
            return C51b.A0F;
        }
        User userA02 = ((C1072752b) this.A03.get()).A02(threadKey);
        if (userA02 != null) {
            return C51b.A00.A03(userA02);
        }
        return null;
    }

    public final C51b A04(ThreadSummary threadSummary) {
        Long lValueOf;
        User user;
        if (threadSummary == null) {
            return null;
        }
        ThreadKey threadKey = threadSummary.A0g;
        if (threadKey == null || (lValueOf = Long.valueOf(threadKey.A0w())) == null || !C1289065j.A01(lValueOf, threadSummary.A06)) {
            return C51b.A05;
        }
        ThreadKey threadKey2 = threadSummary.A0i;
        if (!threadKey2.A1F() && !threadKey2.A13()) {
            return C1070551c.A01(threadSummary);
        }
        ImmutableList immutableListA01 = C1072752b.A01((C1072752b) this.A03.get(), threadSummary, true);
        C24750yX.A0C(immutableListA01);
        if (immutableListA01.isEmpty() || (user = (User) C18N.A0p(immutableListA01)) == null) {
            return null;
        }
        return C51b.A00.A03(user);
    }

    public final ImmutableList A05(ThreadSummary threadSummary) {
        ImmutableList immutableListA00 = threadSummary != null ? C1072752b.A00((C1072752b) this.A03.get(), threadSummary, false) : ImmutableList.m410of();
        C24750yX.A0C(immutableListA00);
        return immutableListA00;
    }

    public final ImmutableList A06(Collection collection) {
        AbstractCollection abstractCollectionA0t;
        if (collection == null || collection.isEmpty()) {
            List listA01 = C30391Nn.A01((C30391Nn) this.A05.get());
            abstractCollectionA0t = AnonymousClass001.A0t();
            Iterator it = listA01.iterator();
            while (it.hasNext()) {
                String str = C18N.A0Z(it).A17;
                if (str != null) {
                    abstractCollectionA0t.add(str);
                }
            }
        } else {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            builder.addAll(collection);
            C30391Nn c30391Nn = (C30391Nn) this.A05.get();
            C24750yX.A0C(builder.build());
            User userA00 = C30391Nn.A00(c30391Nn, C0RG.A00);
            if (userA00 != null) {
                builder.add((Object) userA00);
            }
            abstractCollectionA0t = new C36721iF(new Function() { // from class: X.3Uy
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ Object apply(Object obj) {
                    User user = (User) obj;
                    String str2 = user != null ? user.A17 : null;
                    C24750yX.A0K(str2, "null cannot be cast to non-null type kotlin.String");
                    return str2;
                }
            }, builder.build());
        }
        return C18N.A0d(abstractCollectionA0t);
    }

    public final boolean A07(ThreadKey threadKey) {
        ThreadSummary threadSummaryBJ9;
        if (threadKey != null) {
            if (ThreadKey.A0q(threadKey)) {
                User userA00 = ((C48332Ba) this.A07.get()).A00(C18N.A0a(String.valueOf(threadKey.A02)));
                if (userA00 != null && userA00.A0C()) {
                    return true;
                }
            } else if ((ThreadKey.A0m(threadKey) || ThreadKey.A0b(threadKey)) && (threadSummaryBJ9 = C36611i3.A00((C36611i3) this.A01.get(), threadKey).BJ9(threadKey)) != null) {
                ImmutableList immutableListA01 = C1072752b.A01((C1072752b) this.A03.get(), threadSummaryBJ9, false);
                C24750yX.A0C(immutableListA01);
                C4GG c4ggA0e = C18N.A0e(immutableListA01);
                while (c4ggA0e.hasNext()) {
                    if (C18N.A0Z(c4ggA0e).A0C()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean A08(List list) {
        C24750yX.A0G(list, 0);
        if (A02(list)) {
            return false;
        }
        int size = list.size();
        this.A06.get();
        return size >= C18N.A08(C1CO.A0A(this.A00), 36594238056302686L);
    }

    public final boolean A09(List list) {
        C24750yX.A0G(list, 0);
        if (!A02(list)) {
            return false;
        }
        int size = list.size();
        this.A06.get();
        return size >= C18N.A08(C1CO.A0A(this.A00), 36594238056302686L);
    }
}

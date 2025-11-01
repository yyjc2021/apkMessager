package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.2Ba */
/* loaded from: classes2.dex */
public final class C48332Ba {
    public final C48352Bc A02;
    public final C48342Bb A01 = (C48342Bb) C272118f.A01(66196);
    public final ConcurrentMap A00 = new ConcurrentHashMap();

    public C48332Ba(FbUserSession fbUserSession) {
        this.A02 = (C48352Bc) C1C7.A04(fbUserSession, 68478);
    }

    public User A00(UserKey userKey) {
        if (userKey == null) {
            return null;
        }
        return (User) this.A00.get(userKey);
    }

    public ImmutableList A01(ImmutableList immutableList) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            User userA00 = A00((UserKey) it.next());
            if (userA00 != null) {
                builder.add((Object) userA00);
            }
        }
        return builder.build();
    }

    public synchronized void A02(ImmutableList immutableList, String[] strArr) {
        C1CS c1cs;
        String str;
        String str2;
        Preconditions.checkNotNull(immutableList);
        if (!immutableList.isEmpty()) {
            ImmutableSet immutableSetA09 = ImmutableSet.A09(strArr);
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                User user = (User) it.next();
                User userA00 = A00(user.A0n);
                if (userA00 != null) {
                    C1CP c1cp = new C1CP();
                    c1cp.A02(userA00);
                    if (immutableSetA09.contains("profile_pic_square")) {
                        c1cp.A0h = user.A04();
                    }
                    if (immutableSetA09.contains("aloha_proxy_users_owned")) {
                        c1cp.A0m = user.A0w;
                    }
                    if (immutableSetA09.contains("name")) {
                        c1cp.A0S = user.A0a;
                    }
                    if (immutableSetA09.contains("display_name")) {
                        c1cp.A0v = user.A0a.displayName;
                    }
                    if (immutableSetA09.contains("is_ig_creator_account")) {
                        c1cp.A25 = user.A24;
                    }
                    if (immutableSetA09.contains("is_ig_business_account")) {
                        c1cp.A24 = user.A23;
                    }
                    if (immutableSetA09.contains("first_name") && (str2 = user.A0a.firstName) != null) {
                        c1cp.A0w = str2;
                    }
                    if (immutableSetA09.contains("last_name") && (str = user.A0a.lastName) != null) {
                        c1cp.A0y = str;
                    }
                    if (immutableSetA09.contains("restriction_type") && (c1cs = user.A0s) != null) {
                        c1cp.A0j = c1cs;
                    }
                    if (immutableSetA09.contains("requires_multiway")) {
                        c1cp.A2Q = user.A2K;
                    }
                    if (immutableSetA09.contains("is_blocked_by_viewer")) {
                        c1cp.A1q = user.A1v;
                    }
                    if (immutableSetA09.contains("is_message_blocked_by_viewer")) {
                        c1cp.A2A = user.A28;
                    }
                    if (immutableSetA09.contains("capabilities")) {
                        c1cp.A0E = user.A0N;
                    }
                    if (immutableSetA09.contains("capabilities2")) {
                        c1cp.A0F = user.A0O;
                    }
                    if (immutableSetA09.contains("work_user_foreign_entity_info")) {
                        c1cp.A0f = user.A0p;
                    }
                    if (immutableSetA09.contains("work_user_info")) {
                        c1cp.A0g = user.A0q;
                    }
                    if (immutableSetA09.contains("is_work_user")) {
                        c1cp.A1e = user.A1l;
                    }
                    if (immutableSetA09.contains("fb_unblocked_since_timestamp_seconds")) {
                        c1cp.A0I = user.A0Q;
                    }
                    if (immutableSetA09.contains("messaging_actor_type")) {
                        c1cp.A00(user.A0X);
                    }
                    user = new User(c1cp);
                }
                builder.add((Object) user);
            }
            A04(builder.build(), true);
        }
    }

    public synchronized void A03(Collection collection) {
        A04(collection, false);
    }

    public synchronized void A04(Collection collection, boolean z) {
        C1CR c1cr;
        C1CS c1cs;
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            ConcurrentMap concurrentMap = this.A00;
            UserKey userKey = user.A0n;
            User user2 = (User) concurrentMap.get(userKey);
            if (z || user2 == null || user2.A00 < user.A00) {
                C1CS c1cs2 = null;
                if (user2 != null) {
                    C1CR c1cr2 = user.A0X;
                    C1CR c1cr3 = C1CR.A0D;
                    if (c1cr2 != c1cr3 || (c1cr = user2.A0X) == c1cr3) {
                        c1cr = null;
                    } else {
                        C18960nH.A0P("UserCache", "Trying to override %s Messaging Actor Type with UNSET type", c1cr);
                    }
                    C1CS c1cs3 = user.A0s;
                    C1CS c1cs4 = C1CS.A05;
                    if (c1cs3 == c1cs4 && (c1cs = user2.A0s) != c1cs4) {
                        C18960nH.A0G("UserCache", "Trying to override RestrictionType with null value");
                        c1cs2 = c1cs;
                    }
                    if (c1cr != null || c1cs2 != null) {
                        C1CP c1cp = new C1CP();
                        c1cp.A02(user);
                        if (c1cr != null) {
                            c1cp.A0P = c1cr;
                        }
                        if (c1cs2 != null) {
                            c1cp.A0j = c1cs2;
                        }
                        user = new User(c1cp);
                    }
                }
                concurrentMap.put(userKey, user);
                arrayList.add(user);
            }
        }
        C48352Bc c48352Bc = this.A02;
        if (arrayList instanceof Collection ? !arrayList.isEmpty() : arrayList.iterator().hasNext()) {
            synchronized (c48352Bc) {
                c48352Bc.A02.poll();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList arrayList2 = (ArrayList) c48352Bc.A01.get(((User) it2.next()).A0n);
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        Iterator itA0z = C18N.A0z(arrayList2);
                        if (itA0z.hasNext()) {
                            C24750yX.A0C(itA0z.next());
                            throw AnonymousClass001.A0R("isCancelled");
                        }
                    }
                }
                Iterator it3 = c48352Bc.A00.iterator();
                if (it3.hasNext()) {
                    it3.next();
                    throw AnonymousClass001.A0R("isCancelled");
                }
                c48352Bc.A03.poll();
            }
        }
    }
}

package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.2t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62932t1 implements C4LW {

    /* renamed from: $t */
    public final int f213$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C62932t1(Object obj, Object obj2, int i) {
        this.f213$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f213$t) {
            case 0:
                ((InterfaceC50456OTm) this.A00).BUl(th);
                return;
            case 1:
                final InterfaceC75793dd interfaceC75793dd = (InterfaceC75793dd) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                    interfaceC75793dd.CQL(null);
                    return;
                } else {
                    new Handler(mainLooper).post(new Runnable() { // from class: X.6iq
                        public static final String __redex_internal_original_name = "OpFetchUserByKeyBuilder$callbackOrNull$1$onFailure$$inlined$onMainThread$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC75793dd.CQL(null);
                        }
                    });
                    return;
                }
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(C122295pL.A03, "Error fetching text styles for canvas", th);
                return;
            case 3:
                return;
            case 4:
                ((AbstractC62992t9) this.A00).set(C18N.A0g());
                return;
            default:
                C24750yX.A0G(th, 0);
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A01;
                DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "sendAdditionalContacts() - Failed to send additional contacts", th);
                synchronized (defaultPresenceManager) {
                    defaultPresenceManager.A08 = false;
                    if (defaultPresenceManager.A07) {
                        defaultPresenceManager.A07 = false;
                        defaultPresenceManager.A0X();
                    }
                }
                return;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C672832z c672832z;
        List list;
        switch (this.f213$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    ((InterfaceC162207iM) this.A01).BUf(abstractC1519679d);
                    return;
                } else {
                    ((InterfaceC50456OTm) this.A00).BUl(AnonymousClass001.A0P(AbstractC44809L6o.A00(233)));
                    return;
                }
            case 1:
                final User user = (User) obj;
                final InterfaceC75793dd interfaceC75793dd = (InterfaceC75793dd) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                    interfaceC75793dd.CQL(user);
                    return;
                } else {
                    new Handler(mainLooper).post(new Runnable() { // from class: X.2xR
                        public static final String __redex_internal_original_name = "OpFetchUserByKeyBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC75793dd.CQL(user);
                        }
                    });
                    return;
                }
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null) {
                    Object obj2 = abstractC1519679d2.A03;
                    HT4 ht4 = (HT4) obj2;
                    if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 1971377287, 389269243)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -687893452, 1849361483)) == null) {
                        return;
                    }
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageFontQueryInterfaces.FetchMontageFontQuery");
                    C4GG c4ggA0e = C18N.A0e(ht4A0J2.A0a(-1562879574, C58462jc.class));
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0J3 = C18N.A0J((HT4) c4ggA0e.next(), C58462jc.class, 3148879, -780036501);
                        if (ht4A0J3 != null) {
                            C122295pL c122295pL = (C122295pL) this.A01;
                            C122315pN c122315pN = (C122315pN) C273418w.A0D(c122295pL.A00);
                            FbUserSession fbUserSession = (FbUserSession) this.A00;
                            String strA0l = ht4A0J3.A0l();
                            if (strA0l == null) {
                                strA0l = "";
                            }
                            String strA0t = ht4A0J3.A0t(351608024);
                            if (strA0t == null) {
                                strA0t = "";
                            }
                            String strA0o = ht4A0J3.A0o();
                            C273418w.A0J(c122295pL.A01, c122295pL.A02, c122315pN.A00(fbUserSession, new FontAsset(strA0l, strA0t, strA0o != null ? strA0o : "")));
                        }
                    }
                    return;
                }
                return;
            case 3:
                ECS ecs = (ECS) obj;
                C24750yX.A0G(ecs, 0);
                int iA04 = C18N.A04(ecs);
                for (int i = 0; i < iA04; i++) {
                    long j = ecs.mResultSet.getLong(i, 0);
                    ArrayList arrayListA1E = AbstractC16250gj.A1E(new C194999Ho(ecs.mResultSet.getNullableInteger(i, 7), ecs.mResultSet.getInteger(i, 2)));
                    Map map = ((C2AT) this.A01).A0M;
                    Long lValueOf = Long.valueOf(j);
                    if (map.containsKey(lValueOf) && (c672832z = (C672832z) map.get(lValueOf)) != null && (list = c672832z.A00) != null) {
                        arrayListA1E.addAll(list);
                    }
                    C672832z c672832z2 = new C672832z();
                    c672832z2.A00 = arrayListA1E;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(lValueOf, c672832z2);
                }
                C2AT c2at = (C2AT) this.A01;
                C69623Gq c69623Gq = c2at.A01;
                if (c69623Gq != null) {
                    List list2 = (List) this.A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj3 : list2) {
                        ThreadKey threadKey = (ThreadKey) obj3;
                        Map map2 = c2at.A0M;
                        C24750yX.A0F(threadKey);
                        if (map2.containsKey(Long.valueOf(C2AT.A00(threadKey)))) {
                            arrayListA0t.add(obj3);
                        }
                    }
                    c69623Gq.A00.A01.CFT("rich_context_metadata_loader", arrayListA0t);
                    return;
                }
                return;
            case 4:
                Map map3 = (Map) obj;
                if (map3 != null && !map3.isEmpty()) {
                    Map map4 = ((C2AT) this.A01).A0J;
                    C24750yX.A0G(map4, 1);
                    ArrayList arrayListA0u = AnonymousClass001.A0u(map3.size());
                    Iterator itA12 = AnonymousClass001.A12(map3);
                    while (itA12.hasNext()) {
                        Map.Entry entry = (Map.Entry) itA12.next();
                        if (((Number) entry.getValue()).floatValue() >= 0.0f) {
                            map4.put(entry.getKey(), entry.getValue());
                        }
                        arrayListA0u.add(C0Es.A00);
                    }
                }
                ((AbstractC62992t9) this.A00).set(AnonymousClass001.A0K());
                return;
            default:
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A01;
                DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "sendAdditionalContacts() - Succeeded to send additional contacts", new Object[0]);
                synchronized (defaultPresenceManager) {
                    defaultPresenceManager.A08 = false;
                    if (defaultPresenceManager.A07) {
                        defaultPresenceManager.A07 = false;
                        defaultPresenceManager.A0X();
                    }
                }
                return;
        }
    }
}

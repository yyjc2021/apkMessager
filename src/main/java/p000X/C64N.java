package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.64N */
/* loaded from: classes4.dex */
public final class C64N {
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A09;
    public final C0M4 A0A;
    public Integer A00 = C0RG.A00;
    public final Map A07 = new C06A(0);
    public final Map A05 = new C06A(0);
    public final Map A08 = new C06A(0);
    public final Map A06 = new C06A(0);
    public final C273418w A0B = C273318u.A00(100788);
    public final C273418w A04 = C273518x.A00(131160);

    public C64N(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        this.A03 = C27791Ba.A00(contextA00, 68048);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 100787);
        this.A0A = C273318u.A00(100789);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 98343);
    }

    public static final MontageBucketPreview A00(C64N c64n, UserKey userKey) {
        MontageBucketPreview montageBucketPreview;
        if (!((C57792iM) c64n.A02.get()).A04(userKey.f3830id)) {
            H98 h98A00 = A02(c64n).A00();
            try {
                C32746Faj c32746Faj = (C32746Faj) c64n.A08.get(userKey);
                if (c32746Faj != null && (montageBucketPreview = c32746Faj.A02) != null) {
                    if (!((C6GH) c64n.A03.get()).A0I(montageBucketPreview.A04)) {
                        if (h98A00 != null) {
                            h98A00.close();
                        }
                        return montageBucketPreview;
                    }
                }
                if (h98A00 != null) {
                    h98A00.close();
                    return null;
                }
            } finally {
            }
        }
        return null;
    }

    public static H99 A01(C64N c64n) {
        GA8 ga8A02 = A02(c64n);
        ga8A02.A01.writeLock().lock();
        return ga8A02.A00;
    }

    public static final GA8 A02(C64N c64n) {
        return (GA8) C273418w.A0D(c64n.A0B);
    }

    public final Message A03(String str) {
        C24750yX.A0G(str, 0);
        H98 h98A00 = A02(this).A00();
        try {
            Message message = (Message) this.A06.get(str);
            if (message == null) {
                message = null;
            }
            if (h98A00 != null) {
                h98A00.close();
            }
            if (message == null || ((C6GH) this.A03.get()).A0G(message)) {
                return null;
            }
            return message;
        } finally {
        }
    }

    public final MontageBucketInfo A04(UserKey userKey) {
        MontageBucketPreview montageBucketPreview;
        C24750yX.A0G(userKey, 0);
        MontageBucketInfo montageBucketInfo = null;
        if (!((C57792iM) this.A02.get()).A04(userKey.f3830id)) {
            H98 h98A00 = A02(this).A00();
            try {
                C32746Faj c32746Faj = (C32746Faj) this.A08.get(userKey);
                if (c32746Faj != null && (montageBucketPreview = c32746Faj.A02) != null && !((C6GH) this.A03.get()).A0I(montageBucketPreview.A04)) {
                    montageBucketInfo = c32746Faj.A01;
                }
                if (h98A00 != null) {
                    h98A00.close();
                    return montageBucketInfo;
                }
            } finally {
            }
        }
        return montageBucketInfo;
    }

    public final C32746Faj A05(long j) {
        H98 h98A00 = A02(this).A00();
        try {
            C32746Faj c32746Faj = (C32746Faj) this.A07.get(Long.valueOf(j));
            if (h98A00 != null) {
                h98A00.close();
            }
            return c32746Faj;
        } finally {
        }
    }

    public final ImmutableList A06(List list) {
        H98 h98A00 = A02(this).A00();
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long j = Long.parseLong(AnonymousClass001.A0h(it));
                h98A00 = A02(this).A00();
                try {
                    C32746Faj c32746Faj = (C32746Faj) this.A07.get(Long.valueOf(j));
                    MontageBucketInfo montageBucketInfo = c32746Faj != null ? c32746Faj.A01 : null;
                    if (h98A00 != null) {
                        h98A00.close();
                    }
                    if (montageBucketInfo != null) {
                        builder.add((Object) montageBucketInfo);
                    }
                } finally {
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            if (h98A00 != null) {
                h98A00.close();
            }
            return immutableListA01;
        } finally {
        }
    }

    public final void A07(long j) {
        H99 h99A01 = A01(this);
        try {
            Map map = this.A07;
            Long lValueOf = Long.valueOf(j);
            C32746Faj c32746Faj = (C32746Faj) map.get(lValueOf);
            map.remove(lValueOf);
            this.A05.remove(lValueOf);
            if (c32746Faj != null) {
                Map map2 = this.A08;
                UserKey userKey = c32746Faj.A03;
                map2.remove(userKey);
                ((C32862Fda) this.A09.get()).A00(userKey);
            }
            if (h99A01 != null) {
                h99A01.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(h99A01, th);
                throw th2;
            }
        }
    }

    public final void A08(Message message, String str) {
        if (message == null || !((C6GH) this.A03.get()).A0G(message)) {
            H99 h99A01 = A01(this);
            try {
                if (message == null) {
                    this.A06.remove(str);
                } else {
                    this.A06.put(str, message);
                    this.A0A.get();
                    Context contextA00 = FbInjector.A00();
                    FbUserSession fbUserSession = this.A01;
                    C24750yX.A0G(contextA00, 1);
                    C7So c7So = new C7So();
                    c7So.A01 = contextA00;
                    c7So.A02 = fbUserSession;
                    String name = C7So.class.getName();
                    C24750yX.A0C(name);
                    c7So.A0A = name;
                    c7So.A03 = (C4C8) AbstractC272018e.A05(16425);
                    c7So.A04 = AbstractC93734aB.A0d();
                    c7So.A05 = C273518x.A00(67668);
                    c7So.A09 = new HAG(c7So);
                    c7So.A08 = (C6GH) C28231Dh.A01(contextA00, 68048);
                    c7So.A07 = (C34161G9y) C1C7.A05(fbUserSession, 69243);
                    c7So.A06 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    long jA06 = ((C6GH) this.A03.get()).A06(message);
                    long j = c7So.A00;
                    if ((j > jA06 || j <= C273418w.A00(c7So.A04)) && jA06 > C273418w.A00(c7So.A04)) {
                        c7So.A00 = jA06;
                        C4C8 c4c8 = c7So.A03;
                        Runnable runnable = c7So.A09;
                        c4c8.CoO(runnable);
                        long j2 = c7So.A00;
                        if (j2 != 0) {
                            c4c8.Cht(runnable, j2 - C273418w.A00(c7So.A04));
                        }
                    }
                }
                if (h99A01 != null) {
                    h99A01.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(h99A01, th);
                    throw th2;
                }
            }
        }
    }

    public final void A09(C32746Faj c32746Faj) {
        H99 h99A01 = A01(this);
        try {
            ImmutableList immutableListA01 = AbstractC30354EJm.A01(c32746Faj.A01.A02);
            C24750yX.A0C(immutableListA01);
            h99A01 = A01(this);
            try {
                Iterator<E> it = immutableListA01.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    String str = messageA0h.A1f;
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (!this.A06.containsKey(str)) {
                        A08(messageA0h, str);
                    }
                }
                if (h99A01 != null) {
                    h99A01.close();
                }
                Map map = this.A07;
                Long lValueOf = Long.valueOf(c32746Faj.A00);
                map.put(lValueOf, c32746Faj);
                Map map2 = this.A08;
                UserKey userKey = c32746Faj.A03;
                map2.put(userKey, c32746Faj);
                this.A05.put(lValueOf, userKey.f3830id);
                ((C32862Fda) this.A09.get()).A00(userKey);
                if (h99A01 != null) {
                    h99A01.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
            }
        }
    }
}

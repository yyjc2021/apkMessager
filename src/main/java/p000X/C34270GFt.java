package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.GFt */
/* loaded from: classes7.dex */
public final class C34270GFt {
    /* JADX WARN: Removed duplicated region for block: B:179:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final GIZ A00(Context context, FbUserSession fbUserSession, G6C g6c, ImmutableList immutableList, String str, String str2, Set set, boolean z) {
        String str3;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        boolean zA00;
        C24750yX.A0G(fbUserSession, 1);
        if (immutableList == null || immutableList.isEmpty()) {
            return new GIZ(str2);
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        AbstractC272018e.A05(99304);
        GKP gkp = new GKP(fbUserSession, context);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            HPQ hpq = (HPQ) c4ggA0e.next();
            if (hpq instanceof GsP) {
                zA00 = ((GsP) hpq).A06.A0B();
            } else if (hpq instanceof GsO) {
                ThreadSummary threadSummary = ((GsO) hpq).A02;
                C24750yX.A0C(threadSummary);
                zA00 = GKP.A00(threadSummary, gkp);
            } else {
                builder.add((Object) hpq);
            }
            if (!zA00) {
                builder.add((Object) hpq);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        if (((C34421dv) GHP.A01.get()).A02()) {
            ImmutableList.Builder builder2 = ImmutableList.builder();
            C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
            while (c4ggA0e2.hasNext()) {
                HPQ hpq2 = (HPQ) c4ggA0e2.next();
                if (hpq2 instanceof GsP) {
                    GsP gsP = (GsP) hpq2;
                    if (!gsP.A06.A07) {
                        builder2.add((Object) hpq2);
                        threadKey2 = gsP.A02;
                        hashSetA0x.add(C18O.A0g(threadKey2));
                    }
                } else if (hpq2 instanceof GsO) {
                    GsO gsO = (GsO) hpq2;
                    ImmutableList immutableList2 = gsO.A02.A1B;
                    C24750yX.A0C(immutableList2);
                    if (!(immutableList2 instanceof Collection) || !immutableList2.isEmpty()) {
                        Iterator<E> it = immutableList2.iterator();
                        while (it.hasNext()) {
                            if (AbstractC93734aB.A0j(it).A05.A0Q) {
                                break;
                            }
                        }
                    }
                    builder2.add((Object) hpq2);
                    threadKey2 = gsO.A02.A0i;
                    hashSetA0x.add(C18O.A0g(threadKey2));
                } else {
                    builder2.add((Object) hpq2);
                }
            }
            immutableListA01 = C1C4.A01(builder2);
        }
        if (!z) {
            ImmutableList.Builder builder3 = ImmutableList.builder();
            C4GG c4ggA0e3 = C18N.A0e(immutableListA01);
            while (c4ggA0e3.hasNext()) {
                HPQ hpq3 = (HPQ) c4ggA0e3.next();
                if (hpq3 instanceof GsP) {
                    GsP gsP2 = (GsP) hpq3;
                    if (!gsP2.A06.A0r.A00(76)) {
                        builder3.add((Object) hpq3);
                        threadKey = gsP2.A02;
                        hashSetA0x.add(C18O.A0g(threadKey));
                    }
                } else if (hpq3 instanceof GsO) {
                    GsO gsO2 = (GsO) hpq3;
                    if (gsO2.A02.A1Z == null) {
                        builder3.add((Object) hpq3);
                        threadKey = gsO2.A02.A0i;
                        hashSetA0x.add(C18O.A0g(threadKey));
                    }
                } else {
                    builder3.add((Object) hpq3);
                }
            }
            immutableListA01 = C1C4.A01(builder3);
            set = hashSetA0x;
        }
        if (set.isEmpty()) {
            C34416GQh c34416GQh = g6c.A0G;
            str3 = (c34416GQh.A0E || c34416GQh.A0C) ? null : "CREATE_GROUP";
        }
        return new GIZ(str == null ? null : new C35445GsN(str, str3, str2), immutableListA01, str2);
    }
}

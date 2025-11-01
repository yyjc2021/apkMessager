package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.2Or */
/* loaded from: classes2.dex */
public final class C51272Or {
    public final C0M4 A01;
    public final FbUserSession A02;
    public final Comparator A04 = new C63172tS(this, 2);
    public final C0M4 A03 = new C271818c(66953);
    public UserKey A00 = null;

    public C51272Or(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        Integer num = C1C7.A00;
        this.A01 = new C29931Lm(fbUserSession, 16774);
    }

    public ImmutableList A00(ImmutableList immutableList) {
        Long lAvK;
        int i;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C46M c46m = (C46M) C272118f.A01(65608);
        if (c46m.BZJ()) {
            UserKey userKey = this.A00;
            if (userKey == null) {
                userKey = (UserKey) AbstractC272018e.A05(66272);
                this.A00 = userKey;
            }
            if (userKey != null) {
                ArrayList arrayList = new ArrayList();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    UserKey userKey2 = (UserKey) it.next();
                    if (!userKey.equals(userKey2) && (lAvK = c46m.AvK(userKey2)) != null) {
                        long jNow = interfaceC17960lN.now() - lAvK.longValue();
                        if (((DefaultPresenceManager) c46m).B6u(userKey2, -1).A06 != C0RG.A00) {
                            if (jNow / 1000 >= 60) {
                                C26z c26z = (C26z) this.A03.get();
                                C24750yX.A0G(this.A02, 0);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312612752987486L)) {
                                    C273418w.A0G(c26z.A00);
                                    i = 60;
                                } else {
                                    long jAxU = ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36591957426241839L);
                                    i = 60;
                                    int i2 = (int) jAxU;
                                    if (i2 == jAxU) {
                                        i = i2;
                                    }
                                }
                                if (jNow <= i * 60000) {
                                    arrayList.add(new Pair(userKey2, Long.valueOf(jNow)));
                                }
                            }
                        }
                    }
                }
                Collections.sort(arrayList, this.A04);
                ImmutableList.Builder builder = new ImmutableList.Builder();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    builder.add(((Pair) it2.next()).first);
                }
                return builder.build();
            }
        }
        return ImmutableList.m410of();
    }
}

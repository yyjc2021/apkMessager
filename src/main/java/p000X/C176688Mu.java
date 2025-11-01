package p000X;

import android.text.TextUtils;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Iterator;

/* renamed from: X.8Mu */
/* loaded from: classes5.dex */
public final class C176688Mu {
    public final C176528Md A00 = (C176528Md) AbstractC272018e.A05(66434);

    public C64352vo A00(Integer num, String str, int i) {
        C64352vo c64352vo;
        if (num == C0RG.A01) {
            Preconditions.checkNotNull(str);
            c64352vo = new C64352vo(11);
            c64352vo.A07("limit", Integer.valueOf(i));
            if (!TextUtils.isEmpty(str)) {
                c64352vo.A08("after", str);
            }
        } else if (TextUtils.isEmpty(str)) {
            c64352vo = new C64352vo(12);
            c64352vo.A07("limit", Integer.valueOf(i));
        } else {
            c64352vo = new C64352vo(13);
            c64352vo.A07("limit", Integer.valueOf(i));
            c64352vo.A08("after", str);
        }
        C176528Md c176528Md = this.A00;
        c64352vo.A06("fetch_user_avatar", C18N.A0g());
        AbstractC93744aC.A17(FbInjector.A00());
        C8Me c8Me = c176528Md.A00;
        ImmutableList immutableListAsList = c8Me.A00;
        if (immutableListAsList == null) {
            C1F6 c1f6 = new C1F6();
            Iterator it = c8Me.A01.iterator();
            while (it.hasNext()) {
                it.next();
                C4GG it2 = new SingletonImmutableSet(C26W.A0I).iterator();
                while (it2.hasNext()) {
                    C26W c26w = (C26W) it2.next();
                    if (c26w == C26W.A0H) {
                        C18960nH.A02(C8Me.class, "Requesting UNMATCHED profile types not allowed");
                    } else {
                        c1f6.A08(c26w.graphQlParamValue);
                    }
                }
            }
            immutableListAsList = c1f6.build().asList();
            c8Me.A00 = immutableListAsList;
        }
        c64352vo.A05(immutableListAsList, "profile_types");
        c176528Md.A00(c64352vo);
        c176528Md.A01(c64352vo);
        c176528Md.A02(c64352vo);
        return c64352vo;
    }
}

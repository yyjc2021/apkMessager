package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableMap;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.MoP, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47796MoP {
    public ImmutableMap A00;

    public static final C47796MoP A00(Object obj) {
        C47796MoP c47796MoP = new C47796MoP();
        Set<MVA> setA0B = AbstractC272018e.A0B((Context) obj, 366);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (MVA mva : setA0B) {
            builderA0O.put(mva.A05, mva);
        }
        c47796MoP.A00 = builderA0O.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47796MoP;
    }
}

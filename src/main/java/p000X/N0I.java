package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0I {
    public Context A00;
    public HTL A01;
    public ImmutableMap A02;
    public Map A03;

    public static final N0I A00(Object obj) {
        Context context = (Context) obj;
        N0I n0i = new N0I();
        n0i.A03 = AnonymousClass001.A0w();
        n0i.A00 = context;
        n0i.A01 = AbstractC36435HSq.A0s(645);
        Set<AbstractC48107Mtr> setA0B = AbstractC272018e.A0B(context, 351);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (AbstractC48107Mtr abstractC48107Mtr : setA0B) {
            builderA0O.put(abstractC48107Mtr.A02, abstractC48107Mtr);
        }
        n0i.A02 = builderA0O.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n0i;
    }

    /* JADX WARN: Finally extract failed */
    public MY2 A01(MGg mGg) {
        Map map = this.A03;
        if (map.containsKey(mGg)) {
            return (MY2) map.get(mGg);
        }
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
        HTL htl = this.A01;
        MGg mGg2 = mGg;
        ImmutableMap immutableMap = this.A02;
        if (!immutableMap.containsKey(mGg)) {
            mGg2 = MGg.A02;
        }
        ImmutableList immutableList = ((AbstractC48107Mtr) immutableMap.get(mGg2)).A03;
        AbstractC272018e.A0F(htl);
        try {
            MY2 my2 = new MY2();
            my2.A02 = ECK.A0N();
            my2.A01 = fbUserSessionA0N;
            my2.A05 = immutableList;
            my2.A00 = AbstractC36435HSq.A0f();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            map.put(mGg, my2);
            return my2;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}

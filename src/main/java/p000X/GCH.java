package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.search.repository.local.persistance.SearchDatabase;
import com.facebook.messaging.search.repository.local.persistance.SearchDatabase_Impl;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GCH {
    public FbUserSession A00;
    public SearchDatabase A01;

    public static final SearchDatabase A00(Context context, GCH gch) {
        SearchDatabase searchDatabase = gch.A01;
        if (searchDatabase == null) {
            C102094pi c102094piA00 = AbstractC102074pg.A00(context, SearchDatabase.class, AbstractC10760Rg.A0Z("search_database_", ((FbUserSessionImpl) gch.A00).A02));
            c102094piA00.A06 = false;
            c102094piA00.A05 = true;
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            c102094piA00.A01 = num;
            searchDatabase = (SearchDatabase) c102094piA00.A01();
        }
        gch.A01 = searchDatabase;
        return searchDatabase;
    }

    public final C32671FVa A01(Context context) {
        C32671FVa c32671FVa;
        SearchDatabase_Impl searchDatabase_Impl = (SearchDatabase_Impl) A00(context, this);
        if (searchDatabase_Impl.A00 != null) {
            return searchDatabase_Impl.A00;
        }
        synchronized (searchDatabase_Impl) {
            if (searchDatabase_Impl.A00 == null) {
                C32671FVa c32671FVa2 = new C32671FVa();
                c32671FVa2.A01 = searchDatabase_Impl;
                c32671FVa2.A00 = new EPG(c32671FVa2, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                searchDatabase_Impl.A00 = c32671FVa2;
            }
            c32671FVa = searchDatabase_Impl.A00;
        }
        return c32671FVa;
    }

    public final FY1 A02(Context context) {
        FY1 fy1;
        SearchDatabase_Impl searchDatabase_Impl = (SearchDatabase_Impl) A00(context, this);
        if (searchDatabase_Impl.A02 != null) {
            return searchDatabase_Impl.A02;
        }
        synchronized (searchDatabase_Impl) {
            if (searchDatabase_Impl.A02 == null) {
                FY1 fy12 = new FY1();
                fy12.A02 = new C33905Fxu();
                fy12.A01 = searchDatabase_Impl;
                fy12.A00 = new EPG(fy12, 2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                searchDatabase_Impl.A02 = fy12;
            }
            fy1 = searchDatabase_Impl.A02;
        }
        return fy1;
    }
}

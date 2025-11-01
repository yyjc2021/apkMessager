package p000X;

import android.content.Context;
import android.view.WindowManager;
import com.facebook.inject.FbInjector;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGv extends AbstractC878046y {
    public static final C58399TDb A00() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        C24750yX.A0G(contextA00, 1);
        WindowManager windowManager = (WindowManager) C28231Dh.A01(contextA00, 131208);
        C24750yX.A0G(windowManager, 2);
        C58399TDb c58399TDb = new C58399TDb();
        c58399TDb.A05 = new CopyOnWriteArraySet();
        c58399TDb.A02 = new S3T(contextA00, c58399TDb);
        c58399TDb.A03 = new S3U(contextA00, c58399TDb);
        c58399TDb.A01 = windowManager;
        c58399TDb.A00 = AbstractC36435HSq.A0Y();
        c58399TDb.A04 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58399TDb;
    }
}

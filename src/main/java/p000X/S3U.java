package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class S3U extends View {
    public final /* synthetic */ C58399TDb A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S3U(Context context, C58399TDb c58399TDb) {
        super(context);
        this.A00 = c58399TDb;
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        C24750yX.A0G(rect, 0);
        C58399TDb c58399TDb = this.A00;
        synchronized (c58399TDb.A04) {
            Rect rect2 = c58399TDb.A00;
            rect2.top = rect.top;
            rect2.bottom = rect.bottom;
        }
        Iterator it = c58399TDb.A05.iterator();
        while (it.hasNext()) {
            C56319S0n.A0a(((C58330TAe) it.next()).A00);
        }
        return true;
    }
}

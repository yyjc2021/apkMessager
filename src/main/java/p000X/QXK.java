package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QXK {
    public static final Intent A09 = new Intent("android.intent.action.SEND").setType("text/plain");
    public static final Set A0A = AnonymousClass001.A0y(new String[]{"com.android.mms", "com.google.android.apps.messaging", "com.google.android.gm", "com.microsoft.office.outlook", "com.samsung.android.messaging"});
    public Context A00;
    public Uri A01;
    public GridLayoutManager A02;
    public RecyclerView A03;
    public DialogC39082Ift A04;
    public C0M4 A05;
    public QFB A06;
    public String A07;
    public String A08;

    public static void A00(QXK qxk) {
        if (qxk.A03 == null) {
            Context context = qxk.A00;
            qxk.A03 = new RecyclerView(context, null);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 3);
            qxk.A02 = gridLayoutManager;
            qxk.A03.A1G(gridLayoutManager);
            qxk.A02.A0j();
        }
    }
}

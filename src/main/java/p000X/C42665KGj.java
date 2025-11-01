package p000X;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KGj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42665KGj implements InterfaceC09600Lq {
    public Function2 A00;

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return AbstractC16250gj.A1D(new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), new IntentFilter("com.meta.ai.notify.ACTION_DOWNLOAD_COMPLETE"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA0Q = C24750yX.A0Q(0, context, intent);
        if (intent.hasExtra("download_success")) {
            this.A00.invoke(Boolean.valueOf(intent.getBooleanExtra("download_success", false)), null);
            return;
        }
        Object systemService = context.getSystemService("download");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        long longExtra = intent.getLongExtra("extra_download_id", 0L);
        DownloadManager.Query query = new DownloadManager.Query();
        long[] jArr = new long[iA0Q];
        jArr[0] = longExtra;
        Cursor cursorQuery = ((DownloadManager) systemService).query(query.setFilterById(jArr));
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i == 8) {
                        this.A00.invoke(Boolean.valueOf((boolean) iA0Q), cursorQuery.getString(cursorQuery.getColumnIndex("local_uri")));
                    } else if (i == 16) {
                        this.A00.invoke(false, null);
                    }
                }
                cursorQuery.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(cursorQuery, th);
                    throw th2;
                }
            }
        }
    }
}

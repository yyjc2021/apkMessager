package p000X;

import java.io.File;
import java.util.HashMap;

/* renamed from: X.Psb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52741Psb {
    public QK8 A00;

    public final void A00(File file, String str) {
        C24750yX.A0G(file, 0);
        QK8 qk8 = this.A00;
        if (file.delete()) {
            C52755Psq c52755Psq = qk8.A03;
            String strA0s = AbstractC50863Ofy.A0s(file);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("backup_file_deleted_name", strA0s);
            mapA0w.put("backup_file_deleted_reason", str);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.putAll(c52755Psq.A01);
            mapA0w2.putAll(mapA0w);
            c52755Psq.A00.logEvent("media_upload_backup_delete", mapA0w2);
        }
    }
}

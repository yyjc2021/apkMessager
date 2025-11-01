package p000X;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RV8 implements Runnable {
    public static final String __redex_internal_original_name = "BackupManager$backupFileAsync$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ QK8 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RV8(Context context, QK8 qk8, String str, String str2) {
        this.A01 = qk8;
        this.A00 = context;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File fileA0G;
        QK8 qk8 = this.A01;
        Context context = this.A00;
        if (AbstractC54086QoK.A00() >= qk8.A02 * 1048576) {
            File fileBOp = AbstractC28831Gk.A00(context).BOp(null, 2089923266);
            if (!fileBOp.exists() && !fileBOp.mkdirs()) {
                qk8.A03.A00(AnonymousClass001.A0H("create backup directory failed"));
                return;
            }
            if (!fileBOp.exists() || !fileBOp.isDirectory() || !fileBOp.canRead() || !fileBOp.canWrite()) {
                qk8.A03.A00(AnonymousClass001.A0H(C18N.A0x(Locale.ROOT, "backup directory illegal state: exists=%b, isDirectory=%b, canRead=%b, canWrite=%b", Arrays.copyOf(new Object[]{Boolean.valueOf(fileBOp.exists()), Boolean.valueOf(fileBOp.isDirectory()), Boolean.valueOf(fileBOp.canRead()), Boolean.valueOf(fileBOp.canWrite())}, 4))));
                return;
            }
            String str = this.A02;
            File fileA0G2 = AnonymousClass001.A0G(str);
            File fileA00 = AbstractC53233Q8g.A00(context, this.A03, str);
            if (AbstractC54086QoK.A0B(fileA00) && fileA00.length() == fileA0G2.length()) {
                return;
            }
            long jA00 = AbstractC54086QoK.A00();
            double d = qk8.A01;
            double d2 = qk8.A00 * jA00;
            if (d > d2) {
                d = d2;
            }
            if (fileA0G2.length() < ((long) d) * 1048576) {
                AbstractC44812L6r.A1T(fileA00);
                try {
                    fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(fileA00.getAbsolutePath(), ".pmt"));
                } catch (IOException e) {
                    e = e;
                }
                if (!fileA0G.createNewFile()) {
                    e = null;
                    qk8.A03.A00(new IOException("create backup file failed", e));
                    return;
                }
                AbstractC54086QoK.A07(fileA0G2, fileA0G);
                fileA0G.renameTo(fileA00);
                C52755Psq c52755Psq = qk8.A03;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.putAll(c52755Psq.A01);
                c52755Psq.A00.logEvent("media_upload_backup_create", mapA0w);
            }
        }
    }
}

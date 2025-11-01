package p000X;

import android.content.Context;
import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;

/* renamed from: X.1sN */
/* loaded from: classes2.dex */
public final class C41831sN {
    public Boolean A00;
    public InterfaceC76673fl A01;
    public final C0M4 A02;
    public final File A03;
    public final Runnable A04;
    public final Runnable A05;

    public C41831sN(C45U c45u) {
        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
        this.A00 = null;
        this.A03 = new File(context.getCacheDir(), "fb_dialtone_signal");
        this.A02 = new C271818c(16414);
        this.A04 = new Runnable() { // from class: X.1sO
            public static final String __redex_internal_original_name = "DialtoneAsyncSignalFile$1";

            public RunnableC41841sO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C41831sN c41831sN = this.A00;
                File[] fileArrListFiles = c41831sN.A03.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        file.delete();
                    }
                }
                C41831sN.A00(c41831sN);
            }
        };
        this.A05 = new Runnable() { // from class: X.1sP
            public static final String __redex_internal_original_name = "DialtoneAsyncSignalFile$2";

            public RunnableC41851sP() {
            }

            @Override // java.lang.Runnable
            public void run() {
                File file;
                boolean zMkdirs;
                C41831sN c41831sN = this.A00;
                try {
                    try {
                        file = c41831sN.A03;
                    } catch (IOException e) {
                        Log.w("DialtoneSignalFile", "Dialtone signal file could not be created", e);
                    }
                    if (file.exists()) {
                        if (file.isDirectory() && file.canRead()) {
                            zMkdirs = file.canWrite();
                        }
                    }
                    zMkdirs = file.mkdirs();
                    if (zMkdirs) {
                        AnonymousClass001.A0F(file, "enable_dialtone_mode").createNewFile();
                    }
                } finally {
                    C41831sN.A00(c41831sN);
                }
            }
        };
        this.A01 = c45u.BBz();
    }

    @NeverInline
    public static void A00(C41831sN c41831sN) {
        c41831sN.A00 = Boolean.valueOf(new File(c41831sN.A03, "enable_dialtone_mode").exists());
    }

    @NeverInline
    public void A01() {
        this.A00 = AnonymousClass001.A0K();
        C18N.A14(this.A02).execute(this.A05);
    }

    public boolean A02() {
        if (this.A00 == null) {
            A00(this);
        }
        Boolean bool = this.A00;
        if (bool != null) {
            return bool.booleanValue();
        }
        AnonymousClass066.A00(bool);
        throw C0RU.createAndThrow();
    }
}

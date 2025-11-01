package p000X;

import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.3W1 */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3W1 implements Runnable {
    public static final String __redex_internal_original_name = "zzm";
    public /* synthetic */ C72493Uu A00;
    public /* synthetic */ List A01;
    public /* synthetic */ List A02;

    @Override // java.lang.Runnable
    public final void run() {
        C72493Uu c72493Uu = this.A00;
        List<File> list = this.A01;
        List list2 = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (File file : list) {
            String strA00 = C3Em.A00(file);
            Uri uriFromFile = Uri.fromFile(file);
            Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
            intentA08.setDataAndType(uriFromFile, c72493Uu.A00.getContentResolver().getType(uriFromFile));
            intentA08.addFlags(1);
            intentA08.putExtra("module_name", strA00.split("\\.config\\.", 2)[0]);
            intentA08.putExtra("split_id", strA00);
            arrayListA0t.add(intentA08);
            arrayListA0t2.add(C3Em.A00(file).split("\\.config\\.", 2)[0]);
        }
        C3LD c3ld = (C3LD) c72493Uu.A0E.get();
        if (c3ld != null) {
            long j = ((C37H) c3ld).A04;
            Executor executor = c72493Uu.A0C;
            C3W5 c3w5 = new C3W5();
            c3w5.A01 = c72493Uu;
            c3w5.A00 = j;
            c3w5.A02 = arrayListA0t;
            c3w5.A03 = arrayListA0t2;
            c3w5.A04 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            executor.execute(c3w5);
        }
    }
}

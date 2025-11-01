package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JWY {
    public JTU A00;
    public File A01;
    public Context A02;

    public JWY(Context context, JTU jtu) {
        this.A00 = jtu;
        this.A02 = AbstractC22353AkE.A08(context);
        JTU jtu2 = this.A00;
        File fileA00 = C0RC.A00(jtu2.A03);
        C24750yX.A0C(fileA00);
        Iterator it = jtu2.A04.iterator();
        while (it.hasNext()) {
            fileA00 = new File(fileA00, AnonymousClass001.A0h(it));
        }
        fileA00.mkdirs();
        this.A01 = fileA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C4CW A00(String str, String str2) {
        C197779Uv c197779Uv;
        C24750yX.A0G(str, 0);
        File file = new File(this.A01, str);
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", str);
            contentValues.put("_display_name", str);
            if (str2 != null && str2.length() != 0) {
                contentValues.put("mime_type", str2);
            }
            String strA00 = AbstractC93724aA.A00(1539);
            JTU jtu = this.A00;
            StringBuilder sb = new StringBuilder(jtu.A03);
            Iterator it = jtu.A04.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                sb.append(File.separator);
                sb.append(strA0h);
            }
            contentValues.put(strA00, C24750yX.A03(sb));
            Context context = this.A02;
            Uri uriInsert = context.getContentResolver().insert(jtu.A01, contentValues);
            C42679KGx c42679KGx = new C42679KGx();
            c42679KGx.A01 = context;
            c42679KGx.A00 = contentValues;
            c42679KGx.A02 = uriInsert;
            c197779Uv = c42679KGx;
        } else {
            Context context2 = this.A02;
            boolean z = this.A00.A00;
            C197779Uv c197779Uv2 = new C197779Uv(file.getPath());
            c197779Uv2.applicationContext = context2;
            c197779Uv2.shouldBroadcastOnCommit = z;
            c197779Uv = c197779Uv2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197779Uv;
    }
}

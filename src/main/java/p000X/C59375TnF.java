package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LogPrinter;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.TnF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59375TnF implements InterfaceC60134U9y {
    public static final Uri A01;
    public final LogPrinter A00 = new LogPrinter(4, "GA/LogCatTransport");

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(TraceFieldType.Uri);
        builder.authority("local");
        A01 = builder.build();
    }

    @Override // p000X.InterfaceC60134U9y
    public final Uri DNg() {
        return A01;
    }

    @Override // p000X.InterfaceC60134U9y
    public final void DNn(C58539TMk c58539TMk) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(c58539TMk.A08.values());
        Collections.sort(arrayListA0v, new C59750Twl());
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int size = arrayListA0v.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA0v.get(i);
            i++;
            String string = obj.toString();
            if (!TextUtils.isEmpty(string)) {
                if (sbA0k.length() != 0) {
                    AnonymousClass001.A1G(sbA0k);
                }
                sbA0k.append(string);
            }
        }
        this.A00.println(sbA0k.toString());
    }
}

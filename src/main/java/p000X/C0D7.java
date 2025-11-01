package p000X;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0D7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0D7 {
    public final List A00;

    public void A00(Intent intent, String str, String str2, String str3) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((C0D7) it.next()).A00(intent, str, str2, str3);
        }
    }

    public C0D7(int i) {
    }

    public C0D7() {
        this.A00 = Collections.synchronizedList(new ArrayList());
    }
}

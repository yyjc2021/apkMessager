package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.GzW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35703GzW implements InterfaceC09450Kv {
    public C48202Ak A00;
    public Fi6 A01;

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        String str;
        int iA00 = C0D8.A00(-1703159106);
        C24750yX.A0I(context, intent);
        this.A00 = (C48202Ak) AbstractC272018e.A07(context, 67037);
        this.A01 = (Fi6) AbstractC272018e.A05(100510);
        C48202Ak c48202Ak = this.A00;
        if (c48202Ak != null) {
            if (c48202Ak.A01()) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                    i = -28086115;
                } else if (this.A01 == null) {
                    str = "bubblesShortcutsCleaner";
                } else {
                    if (!parcelableArrayListExtra.isEmpty() && !C118905io.A02(context).isEmpty()) {
                        ArrayList arrayListA0u = AnonymousClass001.A0u(parcelableArrayListExtra.size());
                        Iterator it = parcelableArrayListExtra.iterator();
                        while (it.hasNext()) {
                            ThreadKey threadKeyA0m = ECF.A0m(it);
                            C24750yX.A0G(threadKeyA0m, 0);
                            arrayListA0u.add(AbstractC10760Rg.A0Z("thread_shortcut_", threadKeyA0m.A0z()));
                        }
                        C118905io.A07(context, arrayListA0u);
                    }
                    i = -1456503010;
                }
            } else {
                i = -1140855310;
            }
            C0D8.A01(i, iA00);
            return;
        }
        str = "bubblesGating";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.content.Context;
import java.util.Set;

/* renamed from: X.2p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60682p4 {
    public final Context A00;

    public C60682p4(Context context) {
        this.A00 = context;
    }

    public final Set A00() {
        Set<String> setA0x;
        synchronized (C60682p4.class) {
            try {
                setA0x = this.A00.getSharedPreferences("playcore_split_install_internal", 0).getStringSet("modules_to_uninstall_if_emulated", AnonymousClass001.A0x());
            } catch (Exception unused) {
                setA0x = AnonymousClass001.A0x();
            }
            if (setA0x == null) {
                setA0x = AnonymousClass001.A0x();
            }
        }
        return setA0x;
    }
}

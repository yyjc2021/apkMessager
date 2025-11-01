package p000X;

import android.content.Intent;
import android.os.SystemClock;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fod, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33384Fod {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent A00(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, int i, boolean z, boolean z2, boolean z3) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.stella.ipc.messenger.ACTION_CALL_STATE");
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = 3;
                    if (i == 3) {
                        i2 = 0;
                    }
                } else {
                    i2 = 2;
                }
            } else if (z3) {
            }
        }
        intentA08.putStringArrayListExtra("caller_names", AnonymousClass001.A0v(immutableList));
        intentA08.putStringArrayListExtra("caller_ids", AnonymousClass001.A0v(immutableList2));
        intentA08.putExtra("messenger_thread_id", str);
        intentA08.putExtra("messenger_is_group", z);
        if (str2 != null && str2.length() != 0) {
            intentA08.putExtra("thread_name", str2);
        }
        intentA08.putExtra("messenger_should_announce_call", false);
        intentA08.putExtra("messenger_call_type", z2 ? 1 : 0);
        intentA08.putExtra("messenger_call_state", i2);
        intentA08.putExtra("messenger_call_direction", z3 ? 1 : 0);
        intentA08.putExtra(AbstractC93724aA.A00(451), SystemClock.elapsedRealtime());
        return intentA08;
    }
}

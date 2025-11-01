package p000X;

import android.text.TextUtils;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.23y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C467723y extends C3CU {
    public static ImmutableSet A00;

    @Override // p000X.C3CU
    public boolean A00(AnonymousClass258 anonymousClass258) {
        if (A00 == null) {
            return true;
        }
        String str = anonymousClass258.A01.A04;
        if (TextUtils.isEmpty(str) || !A00.contains(str)) {
            return true;
        }
        anonymousClass258.A00.cancel(false);
        return false;
    }
}

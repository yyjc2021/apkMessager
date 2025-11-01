package p000X;

import android.os.Parcelable;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1NY, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1NY {
    @NeverInline
    public static Parcelable A00(C1NL c1nl, String str) {
        Parcelable parcelable = c1nl.A00.getParcelable(str);
        if (parcelable != null) {
            return parcelable;
        }
        Preconditions.checkNotNull(parcelable);
        throw C0RU.createAndThrow();
    }
}

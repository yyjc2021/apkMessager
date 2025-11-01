package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;

/* renamed from: X.39k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C682939k extends Exception {
    public final ImmutableList mFailureCauses;

    @NeverInline
    public C682939k(Collection collection) {
        this(StringFormatUtil.formatStrLocaleSafe("Operation failed with %d exceptions. Setting cause to first exception", Integer.valueOf(collection.size())), collection);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C682939k(String str, Collection collection) {
        Throwable th;
        if (collection.isEmpty()) {
            th = null;
        } else {
            th = (Throwable) collection.iterator().next();
        }
        super(str, th);
        this.mFailureCauses = ImmutableList.copyOf(collection);
    }
}

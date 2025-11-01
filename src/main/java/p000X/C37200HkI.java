package p000X;

import android.util.Property;
import android.widget.ProgressBar;

/* renamed from: X.HkI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37200HkI extends Property {
    public C37200HkI() {
        super(Integer.class, "ProgressProperty");
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return Integer.valueOf(((ProgressBar) obj).getProgress());
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        ((ProgressBar) obj).setProgress(AnonymousClass001.A01(obj2));
    }
}

package p000X;

import android.util.Property;
import android.view.View;

/* renamed from: X.HkJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37201HkJ extends Property {
    public C37201HkJ() {
        super(Float.class, "RotationProperty");
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return Float.valueOf(((View) obj).getRotation());
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        ((View) obj).setRotation(C18N.A00(obj2));
    }
}

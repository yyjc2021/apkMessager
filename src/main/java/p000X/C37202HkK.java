package p000X;

import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.HkK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37202HkK extends Property {
    public C37202HkK() {
        super(Integer.class, "SizeProperty");
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return Integer.valueOf(((View) obj).getLayoutParams().width);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        View view = (View) obj;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iIntValue = ((Number) obj2).intValue();
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
    }
}

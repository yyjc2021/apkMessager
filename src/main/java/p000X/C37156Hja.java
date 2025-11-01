package p000X;

import android.text.Editable;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hja, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37156Hja extends Editable.Factory {
    public static Class A00;
    public static final Object A01 = AnonymousClass001.A0S();
    public static volatile Editable.Factory A02;

    public C37156Hja() {
        try {
            A00 = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C18O.A0Q(this));
        } catch (Throwable unused) {
        }
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = A00;
        if (cls == null) {
            return super.newEditable(charSequence);
        }
        HU9 hu9 = new HU9(charSequence);
        hu9.A01 = AnonymousClass001.A0t();
        hu9.A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return hu9;
    }
}

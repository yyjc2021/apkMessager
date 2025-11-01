package p000X;

import android.content.Context;

/* renamed from: X.1b6, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1b6 implements C4F4 {
    public static final C1b6 A00 = new C1b6();

    @Override // p000X.C4F4
    public String ASy(Object obj) {
        Context context = (Context) obj;
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }
}

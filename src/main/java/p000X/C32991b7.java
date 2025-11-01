package p000X;

import android.content.Context;

/* renamed from: X.1b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32991b7 implements C4F4 {
    public static final C32991b7 A00 = new C32991b7();

    @Override // p000X.C4F4
    public String ASy(Object obj) {
        Context context = (Context) obj;
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? installerPackageName.replace(' ', '_').replace('/', '_') : "";
    }
}

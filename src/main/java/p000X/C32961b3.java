package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* renamed from: X.1b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C32961b3 implements C4F4 {
    public static final C32961b3 A00 = new C32961b3();

    @Override // p000X.C4F4
    public String ASy(Object obj) {
        ApplicationInfo applicationInfo = ((Context) obj).getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }
}

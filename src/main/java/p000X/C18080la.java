package p000X;

import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.0la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18080la implements InterfaceC18240lt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC18240lt
    public void AAL(Context context, String str, String str2) {
        ?? EmptyList = Collections.emptyList();
        try {
            Bundle bundle = ((PackageItemInfo) AbstractC08370Ex.A00(context, str, 128)).metaData;
            if (bundle != null && bundle.size() > 0) {
                EmptyList = AnonymousClass001.A0t();
                Iterator itA0z = AnonymousClass001.A0z(bundle);
                while (itA0z.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0z);
                    if (strA0h.contains(".fbpermission.")) {
                        EmptyList.add(strA0h);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            EmptyList = Collections.emptyList();
        }
        if (!EmptyList.contains(str2)) {
            throw new C0FW(AbstractC10760Rg.A12("Caller '", str, "' has not declared the FbPermission: '", str2, "' in its AndroidManifest.xml"));
        }
    }
}

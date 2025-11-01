package p000X;

import android.content.pm.PackageManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60052o0 {
    public final PackageManager A00;
    public final C60062o1 A01 = new C60062o1();

    public C60052o0(PackageManager packageManager) {
        this.A00 = packageManager;
    }

    public static HashSet A00(C60142o9 c60142o9) {
        EnumC60132o8 enumC60132o8;
        HashSet hashSet = new HashSet();
        if (!c60142o9.A05) {
            hashSet.add(EnumC83293td.INSTALLER_DISABLED);
        }
        Set set = c60142o9.A04;
        if (set.isEmpty()) {
            hashSet.add(EnumC83293td.INSTALLER_NO_PRIVILEGES);
        }
        HashSet hashSet2 = new HashSet();
        int iOrdinal = c60142o9.A02.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            hashSet2.addAll(!set.contains(EnumC60132o8.INSTALL) ? Collections.singleton(EnumC83293td.INSTALLER_MISSING_PRIVILEGE) : Collections.emptySet());
            enumC60132o8 = EnumC60132o8.INSTALL_PACKAGE_UPDATES;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 4) {
                    hashSet2.add(EnumC83293td.INSTALLER_BAD_SIGNATURE);
                }
                hashSet.addAll(hashSet2);
                return hashSet;
            }
            hashSet2.addAll(!set.contains(EnumC60132o8.INSTALL_PACKAGE_UPDATES) ? Collections.singleton(EnumC83293td.INSTALLER_MISSING_PRIVILEGE) : Collections.emptySet());
            enumC60132o8 = EnumC60132o8.INSTALL;
        }
        hashSet2.addAll(set.contains(enumC60132o8) ? Collections.singleton(EnumC83293td.INSTALLER_INVALID_PRIVILEGE) : Collections.emptySet());
        hashSet.addAll(hashSet2);
        return hashSet;
    }
}

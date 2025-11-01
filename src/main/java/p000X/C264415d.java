package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.ArrayList;

/* renamed from: X.15d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C264415d implements InterfaceC264315c {
    public FbnsServiceDelegate A00;

    @Override // p000X.InterfaceC264315c
    public Bundle AP9(Context context, Bundle bundle) throws PackageManager.NameNotFoundException {
        Bundle bundle2 = new Bundle();
        ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
        ArrayList<String> arrayListA0t2 = AnonymousClass001.A0t();
        C0G4.A01(context, arrayListA0t, arrayListA0t2);
        bundle2.putStringArrayList("valid_compatible_apps", arrayListA0t);
        bundle2.putStringArrayList("enabled_compatible_apps", arrayListA0t2);
        ArrayList<String> arrayListA0t3 = AnonymousClass001.A0t();
        this.A00.A0r(arrayListA0t3);
        bundle2.putStringArrayList("registered_apps", arrayListA0t3);
        return bundle2;
    }

    @Override // p000X.InterfaceC264315c
    public void APD(Context context, Bundle bundle) {
        C18960nH.A0E("AppsStatisticsFetcher", "not implemented for AppsStatisticsFetcher");
        throw AnonymousClass001.A0L("not implemented for AppsStatisticsFetcher");
    }
}

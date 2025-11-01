package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.LinkedHashMap;

/* renamed from: X.30o */
/* loaded from: classes2.dex */
public final class C668330o extends L7A {
    public C668330o() {
        super(C271818c.A00(9), C271818c.A00(16684));
    }

    public static final C668330o A00() {
        return new C668330o();
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        DeviceBasedLoginSessionPersister deviceBasedLoginSessionPersister = (DeviceBasedLoginSessionPersister) obj;
        String stringExtra = intent.getStringExtra("arg_uid");
        if (stringExtra != null && DeviceBasedLoginSessionPersister.A01(deviceBasedLoginSessionPersister, stringExtra)) {
            NFx nFx = (NFx) deviceBasedLoginSessionPersister.A01.get();
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(FalcoACSProvider.TAG, String.valueOf("DeviceBasedLoginSessionPersister"));
            linkedHashMapA10.put("errorMessage", "onAuthTokenExceptionBroadcast");
            NFx.A00(null, nFx, C0RG.A04, stringExtra, linkedHashMapA10);
        }
        deviceBasedLoginSessionPersister.A04(stringExtra);
    }
}

package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.D3k */
/* loaded from: classes6.dex */
public final class C27774D3k {
    @NeverInline
    public static final C08 A00(C2ON c2on, CKX ckx, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("entry_point_resolver", new AiBotPickerEntryPointResolver(c2on, ckx));
        bundleA0G.putBoolean("arg_should_redirect_to_creation", z);
        C08 c08 = new C08();
        c08.setArguments(bundleA0G);
        return c08;
    }

    public final void A01(C2ON c2on, CKX ckx, Function2 function2, boolean z) {
        C08 c08A00 = A00(c2on, ckx, z);
        AiHomeDrawerFolderKey aiHomeDrawerFolderKey = new AiHomeDrawerFolderKey(EnumC28011By.A08);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        function2.invoke(new BRJ(null, CKX.A0I, null, aiHomeDrawerFolderKey, C35811gf.A02(), null, "", null), c08A00);
    }
}

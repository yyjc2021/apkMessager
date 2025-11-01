package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashSet;

/* loaded from: classes7.dex */
public abstract class GGH {
    public static final BlockUserFragment A00(ThreadSummary threadSummary, FNA fna, MigColorScheme migColorScheme, User user) {
        Bundle bundleA0G = C18N.A0G();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        UserKey userKey = user.A0n;
        C2N6.A07(userKey, "userKey");
        Name name = user.A0a;
        String strA03 = name.A03();
        C2N6.A07(strA03, "userName");
        String strA00 = name.A00();
        C2N6.A07(strA00, "userDisplayOrFullName");
        bundleA0G.putParcelable("saved_presenter_state", new BlockUserPersistingState(null, threadSummary, fna, null, userKey, null, strA00, strA03, AbstractC93764aE.A0e("entryPoint", hashSetA0x, hashSetA0x), true, false, false));
        bundleA0G.putParcelable("color_scheme", migColorScheme);
        BlockUserFragment blockUserFragment = new BlockUserFragment();
        blockUserFragment.setArguments(bundleA0G);
        return blockUserFragment;
    }

    public static final BlockUserFragment A01(FNA fna, EnumC32502FMu enumC32502FMu, User user) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(fna, 1);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        UserKey userKey = user.A0n;
        C2N6.A07(userKey, "userKey");
        Name name = user.A0a;
        String strA03 = name.A03();
        C2N6.A07(strA03, "userName");
        String strA00 = name.A00();
        C2N6.A07(strA00, "userDisplayOrFullName");
        bundleA0C.putParcelable("saved_presenter_state", new BlockUserPersistingState(null, null, fna, enumC32502FMu, userKey, null, strA00, strA03, AbstractC22362AkN.A13(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC93764aE.A0e("entryPoint", hashSetA0x, hashSetA0x)), true, false, false));
        BlockUserFragment blockUserFragment = new BlockUserFragment();
        blockUserFragment.setArguments(bundleA0C);
        return blockUserFragment;
    }
}

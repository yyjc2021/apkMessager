package p000X;

import com.facebook.messaging.communitymessaging.events.extension.LegacyCommunityEventExtensionParams;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CbS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26319CbS {
    public static final ExtensionParams A00(Pi7 pi7, ThreadKey threadKey, MigColorScheme migColorScheme, long j) {
        EnumC32538FOo enumC32538FOo = EnumC32538FOo.A0C;
        LegacyCommunityEventExtensionParams legacyCommunityEventExtensionParams = new LegacyCommunityEventExtensionParams();
        legacyCommunityEventExtensionParams.A00 = j;
        legacyCommunityEventExtensionParams.A02 = threadKey;
        legacyCommunityEventExtensionParams.A01 = pi7;
        legacyCommunityEventExtensionParams.A05 = null;
        legacyCommunityEventExtensionParams.A03 = null;
        legacyCommunityEventExtensionParams.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return EDJ.A03(legacyCommunityEventExtensionParams, new ExtensionIconModel(EnumC34141dR.A0h, migColorScheme.B1d()), enumC32538FOo, 2132021186);
    }
}

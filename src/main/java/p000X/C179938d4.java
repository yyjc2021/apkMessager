package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8d4 */
/* loaded from: classes5.dex */
public final class C179938d4 {
    public final C179948d5 A00;

    public C179938d4(C179948d5 c179948d5) {
        this.A00 = c179948d5;
    }

    public static C179938d4 A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136746b2 c136746b2, C136756b3 c136756b3, ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme, InterfaceC165107nL interfaceC165107nL, Capabilities capabilities, String str) {
        return new C179938d4((C179948d5) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_entrypoint_ComposerEntryPointInterfaceSpec", str, new Object[]{context, fbUserSession, abstractC90674Kz, ebb, enumC179928d3, threadKey, threadSummary, capabilities, c136746b2, c0x0, c136756b3, composerInitParamsSpec$ComposerLaunchSource, interfaceC165107nL, migColorScheme}));
    }
}

package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger;
import com.facebook.messaging.data.repository.error.plugins.errordisplay.threadsettingslifecycle.ThreadSettingsErrorDisplay;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersresult.AddMembersResultImplementation;
import com.facebook.messaging.messagepermissions.plugins.logging.MessagePermissionsLifecycleLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.errorhandler.plugins.errorhandler.threadsettingerrorhandler.ThreadSettingErrorHandlerImplementation;
import com.facebook.messaging.msys.thread.plugins.threadsettingslifecycle.threadsession.TamThreadSessionManager;
import com.facebook.messaging.publicchats.plugins.logging.threadsettingslifecycle.ChannelsThreadSettingsLoggerImplementation;
import com.facebook.messaging.util.launchtimeline.plugins.threadsetting.profileaccessfb4atime.ProfileAccessFB4ATimeImplementation;
import com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.threadsettingslifecycle.IgnoreMessagesThreadSettingsLifecycle;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G67 {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C4H2 A03;
    public BusinessMessagingThreadSettingsLogger A04;
    public ThreadSettingsErrorDisplay A05;
    public AddMembersResultImplementation A06;
    public MessagePermissionsLifecycleLogger A07;
    public ThreadKey A08;
    public ThreadSettingErrorHandlerImplementation A09;
    public TamThreadSessionManager A0A;
    public C1YE A0B;
    public ChannelsThreadSettingsLoggerImplementation A0C;
    public HPU A0D;
    public ProfileAccessFB4ATimeImplementation A0E;
    public IgnoreMessagesThreadSettingsLifecycle A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;

    public static boolean A00(G67 g67) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (g67.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g67.A0B;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.considerationlogger.threadsettings.BusinessMessagingThreadSettingsLogger");
            try {
                try {
                    C4H2 c4h2 = g67.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.plugins.considerationlogger.BusinessBmcconsiderationgrowthConsiderationloggerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC113055Ru.A00 != i || (bool = AbstractC113055Ru.A01) == null) ? AbstractC113055Ru.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = g67.A00;
                        FbUserSession fbUserSession = g67.A02;
                        C24750yX.A0H(context, 1, fbUserSession);
                        BusinessMessagingThreadSettingsLogger businessMessagingThreadSettingsLogger = new BusinessMessagingThreadSettingsLogger();
                        businessMessagingThreadSettingsLogger.A00 = context;
                        businessMessagingThreadSettingsLogger.A01 = fbUserSession;
                        businessMessagingThreadSettingsLogger.A02 = C273518x.A00(67840);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        g67.A04 = businessMessagingThreadSettingsLogger;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    g67.A0O = obj;
                } catch (Exception e) {
                    g67.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return g67.A0O != C1Y5.A03;
    }
}

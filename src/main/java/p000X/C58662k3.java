package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.omnistore.MqttProtocolProvider;
import com.facebook.omnistore.OmnistoreCollections;
import com.facebook.omnistore.OmnistoreCustomLogger;
import com.facebook.omnistore.OmnistoreDatabaseCreator;
import com.facebook.omnistore.OmnistoreErrorReporter;
import com.facebook.omnistore.OmnistoreSettings;
import com.facebook.omnistore.OmnistoreXAnalyticsOpener;
import com.facebook.omnistore.sqlite.AndroidSqliteOmnistoreDatabaseCreator;
import com.facebook.omnistore.util.DeviceIdUtil;
import com.facebook.tigon.iface.TigonServiceHolder;
import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.2k3 */
/* loaded from: classes2.dex */
public final class C58662k3 {
    public final C58672k4 A00;
    public final AndroidAsyncExecutorFactory A01;
    public final OmnistoreCustomLogger A02;
    public final OmnistoreErrorReporter A03;
    public final C58692k7 A04;
    public final C58682k5 A05;
    public final InterfaceC873644t A06;
    public final InterfaceC12750aj A07;
    public final InterfaceC12750aj A08;

    public C58662k3() {
        this.A00 = (C58672k4) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16846);
        this.A05 = (C58682k5) C272118f.A01(16847);
        this.A03 = (OmnistoreErrorReporter) C272118f.A01(65921);
        this.A06 = (InterfaceC873644t) AbstractC272018e.A05(66224);
        this.A04 = (C58692k7) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16848);
        this.A02 = (OmnistoreCustomLogger) AbstractC272018e.A05(65920);
        this.A08 = new C62302s0(this, 29);
        this.A01 = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
        this.A07 = new C62302s0(this, 30);
    }

    public C58782kV A00(MqttProtocolProvider mqttProtocolProvider) {
        Class<C3EP> cls;
        Object[] objArr;
        String str;
        C58672k4 c58672k4 = this.A00;
        Context context = c58672k4.A01;
        File databasePath = context.getDatabasePath(AbstractC10760Rg.A0Z(C58672k4.A00(c58672k4), ".db"));
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        OmnistoreSettings omnistoreSettings = new OmnistoreSettings();
        omnistoreSettings.deleteDbOnOpenError = true;
        omnistoreSettings.enableReportChangedBlob = false;
        omnistoreSettings.enableFlatbufferRuntimeVerifier = true;
        omnistoreSettings.deleteObjectsBeforeResnapshot = false;
        omnistoreSettings.enableSelfCheck = true;
        omnistoreSettings.enableDatabaseHealthTracker = true;
        omnistoreSettings.deleteDbIfDbIsCorrupt = true;
        omnistoreSettings.deleteDbIfDbHealthTrackerIsCorrupt = false;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        omnistoreSettings.shouldSkipConnectForPreviousSession = mobileConfigUnsafeContext.Ac4(2342154367836163096L);
        omnistoreSettings.enableServerSideUnsubscribe = false;
        omnistoreSettings.enableIrisAckOptimization = true;
        omnistoreSettings.sendCollectionWithConnectSubscription = true;
        omnistoreSettings.enableApiEventLogger = mobileConfigUnsafeContext.Ac4(36310748738946388L);
        omnistoreSettings.dbVacuumInterval = mobileConfigUnsafeContext.AxI(36592223715852919L);
        omnistoreSettings.minDeleteDBSizeMB = mobileConfigUnsafeContext.AxI(36592223715918456L);
        if (databasePath.exists()) {
            if (!databasePath.isFile()) {
                cls = C3EP.class;
                objArr = new Object[]{databasePath.getAbsolutePath()};
                str = "Omnistore database file %s exists but is not a regular file";
            } else if (!databasePath.canWrite()) {
                cls = C3EP.class;
                objArr = new Object[]{databasePath.getAbsolutePath()};
                str = "Don't have write access to Omnistore database file %s";
            }
            C18960nH.A0B(cls, str, objArr);
        } else {
            File parentFile = databasePath.getParentFile();
            if (parentFile == null) {
                cls = C3EP.class;
                objArr = new Object[]{databasePath};
                str = "The provided database file path (%s) does not seem to have a parent directory";
            } else if (!parentFile.exists()) {
                cls = C3EP.class;
                objArr = new Object[]{parentFile};
                str = "Parent directory of Omnistore database file (%s) does not exist";
            } else if (!parentFile.canWrite()) {
                cls = C3EP.class;
                objArr = new Object[]{parentFile};
                str = "Don't have write access to Omnistore database file directory %s";
            }
            C18960nH.A0B(cls, str, objArr);
        }
        File[] fileArrListFiles = databasePath.getParentFile().listFiles(new FilenameFilter() { // from class: X.2kU
            public final /* synthetic */ File A00;

            public C58772kU(File databasePath2) {
                file = databasePath2;
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.startsWith(file.getName());
            }
        });
        databasePath2.getAbsolutePath();
        databasePath2.exists();
        databasePath2.getUsableSpace();
        databasePath2.getTotalSpace();
        for (File file : fileArrListFiles) {
            file.getName();
            file.length();
            file.canRead();
            file.canWrite();
        }
        C58782kV c58782kV = new C58782kV();
        c58782kV.A01 = new OmnistoreCollections();
        OmnistoreDatabaseCreator omnistoreDatabaseCreatorMakeDatabaseCreator = AndroidSqliteOmnistoreDatabaseCreator.makeDatabaseCreator(this.A04);
        String deviceId = DeviceIdUtil.getDeviceId(context, Long.valueOf(Long.parseLong("256002347743983")));
        if (deviceId == null) {
            deviceId = "";
        }
        c58782kV.A00 = OmnistoreXAnalyticsOpener.open(omnistoreDatabaseCreatorMakeDatabaseCreator, deviceId, mqttProtocolProvider, this.A03, this.A06.BP9(), omnistoreSettings, (TigonServiceHolder) this.A08.get(), ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AqX().toString(), this.A01, (String) this.A07.get(), c58782kV.A01.getFrontend(), this.A02);
        return c58782kV;
    }
}

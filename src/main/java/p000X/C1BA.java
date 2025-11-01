package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUpdateConfigsCallback;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1BA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1BA extends AbstractC874345c {
    public InterfaceC12750aj A00;
    public final int A03;
    public final C4K6 A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final Set A0A = new HashSet();
    public final Set A09 = new HashSet();
    public final Set A08 = new HashSet();
    public C1BK A02 = null;
    public long[][] A01 = null;

    public C1BA(C4K6 c4k6, File file, String str, String str2, int i) {
        this.A05 = C1BB.A01(file);
        this.A07 = str;
        this.A03 = i;
        this.A04 = c4k6;
        this.A06 = str2;
    }

    public String A00() {
        int i = this.A03;
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return this.A04.BBu(i);
        }
        throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("getGeneratedSchemaHash: %d is not a MobileConfigUnitType", Integer.valueOf(i)));
    }

    @Override // p000X.InterfaceC90144Im
    public void clearOverrides() {
    }

    @Override // p000X.InterfaceC90144Im
    public void deleteOldUserData(int i) {
    }

    @Override // p000X.InterfaceC90144Im
    public String getConsistencyLoggingFlagsJSON() {
        return "Internal error: MobileConfig manager not yet initialized";
    }

    @Override // p000X.InterfaceC90144Im
    public String getDataDirPath() {
        return "";
    }

    @Override // p000X.InterfaceC90144Im
    public String getFrameworkStatus() {
        return "UNINITIALIZED";
    }

    @Override // p000X.InterfaceC90144Im
    public long getLastNormalUpdateTimestamp() {
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1BK] */
    @Override // p000X.InterfaceC90144Im
    public AbstractC68683Cp getLatestHandle() throws NumberFormatException, IOException {
        String str;
        Object[] objArr;
        String str2;
        if (this.A02 == null) {
            String strA0Z = this.A05;
            int i = this.A03;
            String str3 = this.A07;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.A06;
            if (!strA0Z.endsWith("/")) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, "/");
            }
            File[] fileArrListFiles = new File(AbstractC10760Rg.A0Z(strA0Z, C1BB.A00(i, str3, str4))).listFiles(new FilenameFilter() { // from class: X.1BF
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str5) {
                    return str5.endsWith(".mctable");
                }
            });
            final String canonicalPath = "";
            if (fileArrListFiles != null) {
                int i2 = -1;
                for (File file : fileArrListFiles) {
                    try {
                        int i3 = Integer.parseInt(file.getName().substring(0, r1.length() - 8));
                        if (i3 > i2) {
                            try {
                                canonicalPath = file.getCanonicalPath();
                                i2 = i3;
                            } catch (IOException e) {
                                e = e;
                                str = "MobileConfigFilesOnDiskUtils";
                                objArr = new Object[]{file, e};
                                str2 = "In  findLatestFlatbufferUnderDir, fail to get canonical path for %s: %s";
                                C18960nH.A0L(str, str2, e, objArr);
                            }
                        }
                    } catch (NumberFormatException e2) {
                        e = e2;
                        str = "MobileConfigFilesOnDiskUtils";
                        objArr = new Object[]{file};
                        str2 = "Unexpected mctable file: %s";
                    }
                }
            }
            if (!canonicalPath.isEmpty()) {
                this.A02 = new C4Ee(canonicalPath) { // from class: X.1BK
                    public final String A00;

                    {
                        this.A00 = canonicalPath;
                    }

                    @Override // p000X.AbstractC68683Cp
                    public String getFilename() {
                        return this.A00;
                    }

                    @Override // p000X.AbstractC68683Cp
                    public ByteBuffer getJavaByteBuffer() {
                        return C4Ee.A00(this.A00);
                    }
                };
            }
        }
        return this.A02;
    }

    @Override // p000X.InterfaceC90144Im
    public InterfaceC09560Li getOrCreateOverridesTable() {
        File file = new File(AbstractC10760Rg.A0Z(this.A05, "mc_overrides.json"));
        C1B4 c1b4A01 = C1B4.A01(file);
        if (this.A00 != null && file.exists()) {
            int i = this.A03;
            c1b4A01.A04(this.A00, this.A01, i);
        }
        return c1b4A01;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isConsistencyLoggingNeeded(MF6 mf6) {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isFetchNeeded() {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean isValid() {
        return true;
    }

    @Override // p000X.InterfaceC90144Im
    public void logAccessWithoutExposure(String str, String str2) {
        this.A08.add(new C28571Fh(str, 0L, "", str2));
    }

    @Override // p000X.InterfaceC90144Im
    public void logConfigs(String str, MF6 mf6, Map map) {
    }

    @Override // p000X.InterfaceC90144Im
    public void logExposure(String str, long j, String str2, String str3) {
        this.A09.add(new C28571Fh(str, j, str2, str3));
    }

    @Override // p000X.InterfaceC90144Im
    public void logStorageConsistency() {
    }

    @Override // p000X.InterfaceC90144Im
    public String syncFetchReason() {
        return this.A01 != null ? "MobileConfigJavaManager: Using translation table." : "MobileConfigJavaManager: No sync fetch was needed";
    }

    @Override // p000X.InterfaceC90144Im
    public boolean tryUpdateConfigsSynchronously(int i) {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateConfigs(C94744c8 c94744c8) {
        MobileConfigUpdateConfigsCallback mobileConfigUpdateConfigsCallback = c94744c8.A01;
        if (mobileConfigUpdateConfigsCallback != null) {
            mobileConfigUpdateConfigsCallback.onNetworkComplete(false);
        }
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigs() {
        return false;
    }

    @Override // p000X.InterfaceC90144Im
    public boolean updateEmergencyPushConfigsSynchronously(int i) {
        return false;
    }
}

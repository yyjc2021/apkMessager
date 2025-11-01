package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.p123io.Files;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;

/* renamed from: X.3rZ */
/* loaded from: classes3.dex */
public final class C82153rZ implements InterfaceC24740yW, C46a {
    public final Context A00;
    public final C0M4 A03;
    public final C0M4 A02 = C273518x.A00(131091);
    public final C0M4 A01 = new C271818c(65727);

    public C82153rZ() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = new C271918d(65856);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        String strBGV;
        boolean z;
        C01X c01x;
        File cacheDir;
        File file;
        Context context = this.A00;
        if (!TextUtils.isEmpty("com.facebook.loom.config.file")) {
            String strA02 = AbstractC12590aM.A02("com.facebook.loom.config.file");
            if (!TextUtils.isEmpty(strA02)) {
                try {
                    cacheDir = context.getCacheDir();
                    file = new File(cacheDir, strA02);
                } catch (IOException unused) {
                }
                if (file.exists()) {
                    File parentFile = file.getParentFile();
                    Preconditions.checkNotNull(parentFile);
                    if (parentFile.getCanonicalPath().equals(cacheDir.getCanonicalPath())) {
                        try {
                            strBGV = Files.A00(file, Charsets.UTF_8);
                        } catch (IOException e) {
                            C18960nH.A0K("Prflo/OverrideCnfigRdr", "Failed to read Profilo config from file %s", e, file.getName());
                            strBGV = null;
                        }
                    } else {
                        strBGV = null;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(strBGV)) {
            strBGV = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A02.get())).BGV(C1DO.A07, "", 36877164729336610L);
            z = false;
        } else {
            z = true;
        }
        if (TextUtils.isEmpty(strBGV)) {
            ((AbstractC24970zY) this.A03.get()).A05("ProfiloConfigUpdater", "Config update ignored (MC default value)");
        } else if (C01l.A06()) {
            String strA0Z = strBGV.length() <= 256 ? strBGV : AbstractC10760Rg.A0Z(strBGV.substring(0, 256), "...");
            if (z) {
                ((AbstractC24970zY) this.A03.get()).A04(strA0Z, "ProfiloConfigUpdater", "Using override config. JSON = %s");
                c01x = new C01X(context);
                c01x.A03 = strBGV;
                c01x.A02 = C0RG.A0C;
                c01x.A00 = null;
                c01x.A02 = C0RG.A0N;
            } else {
                c01x = new C01X(context);
                c01x.A03 = strBGV;
                c01x.A02 = C0RG.A0C;
                c01x.A00 = this;
            }
            ((AbstractC24970zY) this.A03.get()).A04(strA0Z, "ProfiloConfigUpdater", "Config update applied. JSON = %s");
            C01l.A00().A09(c01x);
            return true;
        }
        return false;
    }

    @NeverInline
    public boolean A01() {
        ((AbstractC24970zY) this.A03.get()).A05("ProfiloConfigUpdater", "Config update after cold start");
        return A00();
    }

    @Override // p000X.C46a
    public int Afn() {
        return 29651;
    }

    @Override // p000X.C46a
    public synchronized void Bwy(int i) {
        ((AbstractC24970zY) this.A03.get()).A05("ProfiloConfigUpdater", "Config update trigger from MC");
        A00();
    }

    @Override // p000X.InterfaceC24740yW
    public void Bx3(boolean z) {
        if (z) {
            return;
        }
        C18N.A0I(this.A01).DBI("ProfiloConfigUpdater", "Could not remove init file based config");
    }

    @Override // p000X.InterfaceC24740yW
    public void Bx4(boolean z) {
        if (z) {
            return;
        }
        C18N.A0I(this.A01).DBI("ProfiloConfigUpdater", "Could not read config file");
    }

    @Override // p000X.InterfaceC24740yW
    public void Bx5() {
        ((C0NH) this.A01.get()).DBI("ProfiloConfigUpdater", "Failure in parsing json (v2) from MobileConfig.");
    }

    @Override // p000X.InterfaceC24740yW
    public void Bx7(boolean z) {
        if (z) {
            return;
        }
        C18N.A0I(this.A01).DBI("ProfiloConfigUpdater", "Could not write init file based config");
    }
}

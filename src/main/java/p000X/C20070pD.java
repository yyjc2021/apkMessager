package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20070pD implements InterfaceC13230bV {
    public Context A00;
    public File A01;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A05;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IOException {
        File fileA00;
        Context context = this.A00;
        File file = new File(context.getApplicationInfo().dataDir, "core");
        if (file.exists() && file.length() != 0) {
            File fileA0G = AnonymousClass001.A0G(BuildConstants.A03() ? "/system/bin/app_process64" : "/system/bin/app_process32");
            if (!fileA0G.exists()) {
                fileA0G = AnonymousClass001.A0G("/system/bin/app_process");
            }
            if (fileA0G.exists() && (fileA00 = C00N.A00(context, this.A01.getName())) != null && Math.abs(file.lastModified() - fileA00.lastModified()) <= 60000) {
                File file2 = new File(context.getApplicationInfo().dataDir, "core_done");
                if (!file2.exists() || file2.lastModified() <= System.currentTimeMillis() - 86400000) {
                    c19700oY.A0B(C19690oW.A04, enumC20320pd, file);
                    c19700oY.A0B(C19690oW.A03, enumC20320pd, fileA0G);
                    file2.delete();
                    try {
                        file2.createNewFile();
                        return;
                    } catch (IOException e) {
                        AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A05), e, null);
                        return;
                    }
                }
            }
        }
        File fileA002 = C00N.A00(this.A00, this.A01.getName());
        if (fileA002 != null) {
            File fileA0F = AnonymousClass001.A0F(fileA002.getParentFile(), AbstractC10760Rg.A0k(fileA002.getName().split("_")[0], "_", "extra-maps.fatdmp"));
            if (fileA0F.exists()) {
                c19700oY.A0B(C19690oW.A05, enumC20320pd, fileA0F);
            }
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}

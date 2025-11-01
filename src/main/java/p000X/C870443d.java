package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.profilo.provider.stacktrace.ArtCompatibility;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.43d */
/* loaded from: classes3.dex */
public final class C870443d implements C45X {
    public InterfaceC76673fl A00;

    @Override // p000X.C45X
    public String BEC() {
        return "ArtProfilerUpgradeListener";
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-144997729);
        Context context = (Context) AbstractC272018e.A09(this.A00, 66026);
        AtomicReference atomicReference = ArtCompatibility.sIsCompatible;
        File file = new File(context.getFilesDir(), AbstractC10760Rg.A0Z("ProfiloArtUnwindcCompat_", Build.VERSION.RELEASE));
        if (file.exists() && !file.delete()) {
            file.deleteOnExit();
        }
        ArtCompatibility.isCompatible(context);
        C0DX.A09(934217774, iA03);
    }
}

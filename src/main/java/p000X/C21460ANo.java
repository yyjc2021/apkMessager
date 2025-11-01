package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.ANo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21460ANo implements InterfaceC22350AkB {
    public static final Set A01 = C18N.A13("XMA_OPEN_NATIVE");
    public final Context A00;

    @NeverInline
    public C21460ANo(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) throws PackageManager.NameNotFoundException {
        int i;
        Intent intentA08;
        C24750yX.A0G(c130906Du, 2);
        if (!C24750yX.areEqual(c130906Du.A06, "XMA_OPEN_NATIVE")) {
            return false;
        }
        Uri uri = c130906Du.A00;
        if (AbstractC18140lj.A0d(String.valueOf(uri), "tel:", false)) {
            if (uri == null) {
                return false;
            }
            intentA08 = AnonymousClass001.A08(ECE.A00(4));
            intentA08.setData(uri);
            i = 268435456;
        } else {
            if (!AbstractC18140lj.A0d(String.valueOf(uri), AbstractC93724aA.A00(1197), false) || uri == null) {
                return false;
            }
            boolean z = false;
            try {
                this.A00.getPackageManager().getPackageInfo("com.whatsapp", 0);
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            i = 268435456;
            intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
            if (z) {
                intentA08.setData(uri);
                intentA08.setPackage("com.whatsapp");
                intentA08.setFlags(268435456);
                return AbstractC10200Or.A08(this.A00, intentA08);
            }
            intentA08.setData(uri);
        }
        intentA08.setFlags(i);
        return AbstractC10200Or.A0B(this.A00, intentA08);
    }
}

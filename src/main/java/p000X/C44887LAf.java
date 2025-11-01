package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.runtimepermissions.RequestPermissionsActivity;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.LAf */
/* loaded from: classes9.dex */
public final class C44887LAf implements InterfaceC165107nL {
    public InterfaceC44533KyF A00;
    public final Context A01;
    public final Fragment A02;
    public final L77 A04 = (L77) C272118f.A01(65777);
    public final C0M4 A03 = AbstractC36439HSu.A0Q();

    @NeverInline
    public C44887LAf(Context context, Fragment fragment) {
        this.A01 = context;
        this.A02 = fragment;
    }

    public static void A00(Intent intent, C44887LAf c44887LAf) {
        AbstractMap abstractMap = (AbstractMap) intent.getSerializableExtra(AbstractC36434HSp.A00(106));
        Iterator it = abstractMap.values().iterator();
        boolean zA1O = true;
        while (it.hasNext()) {
            zA1O &= AnonymousClass001.A1O(C18P.A08(it));
        }
        if (zA1O) {
            c44887LAf.A00.onPermissionsGranted();
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(abstractMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (AnonymousClass001.A01(entryA13.getValue()) == 1) {
                arrayListA0t.add(entryA13.getKey());
            } else if (AnonymousClass001.A01(entryA13.getValue()) == 2) {
                arrayListA0t2.add(entryA13.getKey());
            }
        }
        c44887LAf.A00.onPermissionsNotGranted(AnonymousClass001.A1b(arrayListA0t), AnonymousClass001.A1b(arrayListA0t2));
    }

    @Override // p000X.InterfaceC165107nL
    public void AHd(InterfaceC44533KyF interfaceC44533KyF, String str) {
        AHe(InterfaceC165107nL.A00, interfaceC44533KyF, new String[]{str});
    }

    @Override // p000X.InterfaceC165107nL
    public void AHe(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        if (this.A04.A09(strArr)) {
            interfaceC44533KyF.onPermissionsGranted();
            return;
        }
        this.A00 = interfaceC44533KyF;
        Fragment fragment = this.A02;
        if (fragment instanceof C62082rd) {
            ((C62082rd) fragment).A1T(new C45182LWc(this, 4));
        } else if (fragment instanceof AbstractC48312Ay) {
            ((AbstractC48312Ay) fragment).A1K(new C46442M1g(this, 3));
        }
        Intent intentA0E = C18N.A0E(this.A01, RequestPermissionsActivity.class);
        intentA0E.putExtra("extra_permissions", strArr);
        intentA0E.putExtra("extra_permissions_request_config", requestPermissionsConfig);
        AbstractC44812L6r.A0o(this.A03).A0D(intentA0E, fragment, 1337);
    }

    @Override // p000X.InterfaceC165107nL
    public void AHf(InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        AHe(InterfaceC165107nL.A00, interfaceC44533KyF, strArr);
    }

    @Override // p000X.InterfaceC165107nL
    public boolean BRh(String str) {
        return this.A04.A08(str);
    }

    @Override // p000X.InterfaceC165107nL
    public boolean BRi(String[] strArr) {
        return this.A04.A09(strArr);
    }
}

package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public final class LLO extends Fragment implements OYH {
    public static final WeakHashMap A01 = new WeakHashMap();
    public static final String __redex_internal_original_name = "zzd";
    public final N3X A00 = new N3X();

    @Override // p000X.OYH
    public final void A5U(AbstractC48406N3h abstractC48406N3h, String str) {
        this.A00.A03(abstractC48406N3h, str);
    }

    @Override // p000X.OYH
    public final AbstractC48406N3h AdR(Class cls, String str) {
        return (AbstractC48406N3h) cls.cast(this.A00.A02.get(str));
    }

    @Override // p000X.OYH
    public final Activity Aw4() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator itA0u = C18O.A0u(this.A00.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A06(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.A00.A00(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-544826621);
        super.onCreate(bundle);
        this.A00.A01(bundle);
        C0DX.A08(-958236405, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int iA02 = C0DX.A02(1576057034);
        super.onDestroy();
        N3X n3x = this.A00;
        n3x.A00 = 5;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            itA0u.next();
        }
        C0DX.A08(-1150198533, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int iA02 = C0DX.A02(-1059664708);
        super.onResume();
        N3X n3x = this.A00;
        n3x.A00 = 3;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A02();
        }
        C0DX.A08(2018005250, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        this.A00.A02(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        int iA02 = C0DX.A02(1474959548);
        super.onStart();
        N3X n3x = this.A00;
        n3x.A00 = 2;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A03();
        }
        C0DX.A08(1912662489, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        int iA02 = C0DX.A02(-949417288);
        super.onStop();
        N3X n3x = this.A00;
        n3x.A00 = 4;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A04();
        }
        C0DX.A08(2003769891, iA02);
    }
}

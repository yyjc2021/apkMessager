package p000X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.LGn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class FragmentC44987LGn extends Fragment implements OYH {
    public static final WeakHashMap A01 = new WeakHashMap();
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

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator itA0u = C18O.A0u(this.A00.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A06(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.A00.A00(i, i2, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.A00.A01(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        N3X n3x = this.A00;
        n3x.A00 = 5;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            itA0u.next();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        N3X n3x = this.A00;
        n3x.A00 = 3;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A02();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.A00.A02(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        N3X n3x = this.A00;
        n3x.A00 = 2;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A03();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        N3X n3x = this.A00;
        n3x.A00 = 4;
        Iterator itA0u = C18O.A0u(n3x.A02);
        while (itA0u.hasNext()) {
            ((AbstractC48406N3h) itA0u.next()).A04();
        }
    }
}

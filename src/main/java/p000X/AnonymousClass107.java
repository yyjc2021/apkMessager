package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.107, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass107 extends C10E {
    public List A00;

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (((C10E) it.next()).A0A(activity, intent, i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (((C10E) it.next()).A0D(intent, fragment, i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        C10E.A07(context, intent);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (((C10E) it.next()).A0B(context, intent)) {
                return true;
            }
        }
        return false;
    }
}

package p000X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.quicksilver.QuicksilverActivity;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.HYm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36559HYm {
    public final C0M4 A00 = AbstractC36436HSr.A0Y();

    @NeverInline
    public C36559HYm() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(Activity activity, String str, String str2, String str3) {
        String string;
        List<Fragment> listA0B;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), "runtime_permission_request");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("dialog", str2);
            c62112rgA0A.A7f("permission", str3);
            if (activity == null) {
                string = "";
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AnonymousClass001.A0X(activity));
                if ((activity instanceof FragmentActivity) && (listA0B = ((FragmentActivity) activity).BH4().A0U.A0B()) != null) {
                    for (Fragment fragment : listA0B) {
                        if (fragment != 0 && fragment.isVisible() && (!(fragment instanceof InterfaceC55672eG) || (fragment = ((QuicksilverActivity) ((InterfaceC55672eG) fragment)).A01) != 0)) {
                            sbA0k.append(":");
                            sbA0k.append(AnonymousClass001.A0X(fragment));
                        }
                    }
                }
                string = sbA0k.toString();
            }
            c62112rgA0A.A7f("surface", string);
            c62112rgA0A.Beo();
        }
    }
}

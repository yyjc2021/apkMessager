package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.4nR */
/* loaded from: classes4.dex */
public final class C100884nR {
    public final InterfaceC17960lN A00;
    public final FbSharedPreferences A01;
    public final WeakHashMap A02;

    @NeverInline
    public C100884nR() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        this.A01 = fbSharedPreferences;
        this.A02 = new WeakHashMap();
        this.A00 = interfaceC17960lN;
    }

    public static C28051Cd A00(String str, String str2) {
        C4JC c4jcA06 = AbstractC124845uE.A01.A06(Uri.encode(str));
        if (str2 != null) {
            c4jcA06 = c4jcA06.A06(AbstractC10760Rg.A0Z("/", Uri.encode(str2)));
        }
        return (C28051Cd) c4jcA06.A06("/count");
    }

    public static C28051Cd A01(String str, String str2) {
        C4JC c4jcA06 = AbstractC124845uE.A01.A06(Uri.encode(str));
        if (str2 != null) {
            c4jcA06 = c4jcA06.A06(AbstractC10760Rg.A0Z("/", Uri.encode(str2)));
        }
        return (C28051Cd) c4jcA06.A06("/timestamp");
    }

    public static void A02(C100884nR c100884nR) {
        Iterator it = c100884nR.A02.keySet().iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onUiCounterChanged");
        }
    }

    @NeverInline
    public int A03(String str, String str2) {
        return this.A01.Atr(A00(str, str2), 0);
    }

    @NeverInline
    public long A04(String str, String str2) {
        return this.A01.AxM(A01(str, str2), 0L);
    }

    public void A05(String str, String str2) {
        C48c c48cEdit = this.A01.edit();
        c48cEdit.Co4(A00(str, str2));
        c48cEdit.Co4(A01(str, str2));
        c48cEdit.commit();
        A02(this);
    }

    @NeverInline
    public void A06(String str, String str2) {
        int iA03 = A03(str, str2);
        C48c c48cEdit = this.A01.edit();
        c48cEdit.Ck8(A00(str, str2), iA03 + 1);
        c48cEdit.CkB(A01(str, str2), this.A00.now());
        c48cEdit.commit();
        A02(this);
    }
}

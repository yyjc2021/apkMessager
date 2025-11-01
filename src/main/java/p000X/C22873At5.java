package p000X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.At5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22873At5 {
    public static final ViewGroup.MarginLayoutParams A0B;
    public AnonymousClass673 A00;
    public final C36821Hdp A01;
    public final C22872At4 A02;
    public final C27051Co2 A03;
    public final C118825ig A04;
    public final HTZ A05;
    public volatile C43621vt A06;
    public volatile AbstractC36968HgI A07;
    public volatile C22992Av3 A08;
    public volatile Integer A09;
    public volatile List A0A;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.setMargins(0, 0, 0, 0);
        A0B = marginLayoutParams;
    }

    @NeverInline
    public C22873At5(C22872At4 c22872At4, C27051Co2 c27051Co2, C118825ig c118825ig, HTZ htz, int i) {
        this.A02 = c22872At4;
        this.A03 = c27051Co2;
        this.A05 = htz;
        this.A04 = c118825ig;
        this.A01 = new C36821Hdp(c118825ig, htz, i);
    }

    @NeverInline
    public static void A00(C22873At5 c22873At5, int i, int i2, boolean z) {
        if (!C2IO.A03()) {
            throw AnonymousClass001.A0T("Cannot doScrollBy off the main thread!");
        }
        C22872At4 c22872At4 = c22873At5.A02;
        RecyclerView recyclerView = c22872At4.A07;
        if (recyclerView == null) {
            c22872At4.A01 = i;
            c22872At4.A02 = i2;
            c22872At4.A0B = z;
        } else if (z) {
            recyclerView.A13(i, i2);
        } else {
            recyclerView.scrollBy(i, i2);
        }
    }

    public void A01(int i, boolean z) {
        if (!C2IO.A03()) {
            throw AnonymousClass001.A0T("Cannot doScrollTo off the main thread!");
        }
        C22872At4 c22872At4 = this.A02;
        RecyclerView recyclerView = c22872At4.A07;
        if (recyclerView == null) {
            c22872At4.A00 = i;
            c22872At4.A0A = z;
            return;
        }
        if (z) {
            recyclerView.A0z(i);
            return;
        }
        recyclerView.A0w(i);
        HTZ htz = this.A05;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(51);
        InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(97);
        if (interfaceC44543KyPAnO == null && interfaceC44543KyPAnO2 == null) {
            return;
        }
        C23210Az2.A00(this.A04, htz, i, false);
    }
}

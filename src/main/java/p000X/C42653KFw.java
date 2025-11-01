package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.meta.metaai.aistudio.immersivethread.view.NetworkImageView;
import com.meta.metaai.aistudio.immersivethread.view.StackedImageView;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KFw */
/* loaded from: classes8.dex */
public final class C42653KFw implements InterfaceC90334Jk {
    public final /* synthetic */ C38593IRk A00;

    public C42653KFw(C38593IRk c38593IRk) {
        this.A00 = c38593IRk;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C37307Hn3 c37307Hn3 = new C37307Hn3(context, null, 0);
        c37307Hn3.A03 = JGZ.A00(context);
        c37307Hn3.A0B = C43877Kmn.A00;
        c37307Hn3.A09 = C43553KhK.A00;
        c37307Hn3.A08 = C43552KhJ.A00;
        c37307Hn3.A0C = C43878Kmo.A00;
        c37307Hn3.A0A = C43876Kmm.A00;
        c37307Hn3.A00 = AnonymousClass001.A09();
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0382, (ViewGroup) c37307Hn3, true);
        StackedImageView stackedImageView = (StackedImageView) AbstractC36436HSr.A0M(c37307Hn3, R.id._name_removed__res_0x7f0b151a);
        Iterator it = stackedImageView.A01.A02.iterator();
        while (it.hasNext()) {
            ((NetworkImageView) it.next()).A04 = true;
        }
        stackedImageView.A02.A04 = true;
        c37307Hn3.A06 = stackedImageView;
        c37307Hn3.A01 = (FrameLayout) c37307Hn3.requireViewById(R.id._name_removed__res_0x7f0b1838);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C38593IRk c38593IRk = this.A00;
        Function1 function1 = c38593IRk.A05;
        C24750yX.A0G(function1, 0);
        c37307Hn3.A0B = function1;
        Function0 function0 = c38593IRk.A04;
        C24750yX.A0G(function0, 0);
        c37307Hn3.A09 = function0;
        return c37307Hn3;
    }
}

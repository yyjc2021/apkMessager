package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import java.util.Queue;

/* loaded from: classes8.dex */
public final class JUP {
    public Context A00;
    public Context A01;
    public View A02;
    public C41880Jr0 A03;
    public NPR A04;
    public JOR A05;
    public User A06;
    public Runnable A07;
    public Queue A08;

    public static final void A00(J3Z j3z, JUP jup) throws Resources.NotFoundException {
        View view = jup.A02;
        if (view != null) {
            View view2 = j3z.A01;
            int i = j3z.A00;
            AbstractC165647oU.A0w(view2);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(view2);
            jup.A03.A03(view2, new C42634KFd(view, jup, i), viewGroup.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190002));
        }
    }
}

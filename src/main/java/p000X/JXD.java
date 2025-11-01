package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes8.dex */
public final class JXD {
    public int A00;
    public View A01;
    public C113595Um A02;
    public JW9 A03;
    public EnumC131556Ha A04;
    public ReboundHorizontalScrollView A05;
    public ImmutableList A06;
    public boolean A07;
    public static final C865641e A09 = C865641e.A03(0.0d, 60.0d);
    public static final String[] A08 = {"TEXT", "ROLL_CALL", "NORMAL", "VIDEO", "BOOMERANG", "SELFIE"};

    public void A00(FbUserSession fbUserSession) {
        if (this.A07 || this.A06.size() < 1) {
            return;
        }
        this.A07 = true;
        this.A05 = (ReboundHorizontalScrollView) AbstractC07540Bh.A02(this.A01, R.id._name_removed__res_0x7f0b0e9a);
        Context context = this.A01.getContext();
        int iA0J = (AbstractC36435HSq.A0J(context.getResources(), C01882._name_removed__res_0x7f190002) * 2) + (AbstractC36435HSq.A0J(context.getResources(), 2132344837) * 4);
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.A02.A07() - iA0J;
            this.A05.setLayoutParams(layoutParams);
        }
        ReboundHorizontalScrollView reboundHorizontalScrollView = this.A05;
        C865641e c865641e = A09;
        C24750yX.A0G(c865641e, 0);
        reboundHorizontalScrollView.A05 = c865641e;
        ReboundHorizontalScrollView reboundHorizontalScrollView2 = this.A05;
        C38785IZh c38785IZh = new C38785IZh(this);
        List list = reboundHorizontalScrollView2.A0H;
        if (!list.contains(c38785IZh)) {
            list.add(c38785IZh);
        }
        this.A05.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(fbUserSession, this, 1));
        LayoutInflater layoutInflaterA06 = ECH.A06(this.A01);
        this.A05.removeAllViews();
        C4GG it = this.A06.iterator();
        while (it.hasNext()) {
            EnumC131556Ha enumC131556Ha = (EnumC131556Ha) it.next();
            TextView textView = (TextView) layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e0480, (ViewGroup) this.A05, false);
            textView.setText(AbstractC36437HSs.A0S(this.A01).getText(enumC131556Ha.displayTextId));
            this.A05.addView(textView);
        }
    }
}

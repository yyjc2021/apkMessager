package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.OzJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51723OzJ extends AbstractC51015OiZ {
    public List A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C51549OvF c51549OvF = (C51549OvF) c44c;
        C24750yX.A0G(c51549OvF, 0);
        List list = this.A00;
        C9HX c9hx = (C9HX) list.get(i % list.size());
        boolean z = this.A03;
        C24750yX.A0G(c9hx, 0);
        c51549OvF.A04 = c9hx;
        c51549OvF.A01.setText(c9hx.A0B);
        Integer num = z ? C0RG.A0c : C0RG.A0X;
        TextView textView = c51549OvF.A01;
        C24750yX.A0B(textView);
        AbstractC210139zO.A01(textView, C0RG.A0Y, num, false);
        HWK hwk = c51549OvF.A03;
        View view = hwk.A03;
        if (view != null) {
            view.setOnTouchListener(null);
            hwk.A03.removeOnAttachStateChangeListener(hwk.A08);
            C113475Ty c113475Ty = hwk.A05;
            Preconditions.checkNotNull(c113475Ty);
            InterfaceC164477mF interfaceC164477mF = hwk.A06;
            Preconditions.checkNotNull(interfaceC164477mF);
            c113475Ty.A0B(interfaceC164477mF);
            hwk.A02 = null;
            hwk.A06 = null;
            hwk.A05 = null;
            hwk.A01 = null;
            hwk.A00 = 0.0f;
            hwk.A04 = null;
            hwk.A03 = null;
        }
        if (z) {
            hwk.A00(c51549OvF.A0I, new R3w(c51549OvF));
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        List list = C44C.A0J;
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e076f, viewGroup, false);
        C24750yX.A0C(viewInflate);
        HWK hwk = new HWK();
        Function1 function1 = this.A01;
        boolean z = this.A02;
        boolean z2 = this.A04;
        C18O.A1M(fbUserSessionA0G, 1, function1);
        C51549OvF c51549OvF = new C51549OvF(viewInflate);
        c51549OvF.A02 = fbUserSessionA0G;
        c51549OvF.A00 = viewInflate;
        c51549OvF.A03 = hwk;
        c51549OvF.A05 = function1;
        View view = c51549OvF.A0I;
        c51549OvF.A01 = (TextView) view.findViewById(R.id._name_removed__res_0x7f0b1247);
        int i2 = C51335Oqz.A05;
        Context context2 = view.getContext();
        C24750yX.A0C(context2);
        C51335Oqz c51335Oqz = new C51335Oqz();
        c51335Oqz.A02 = true;
        Paint paintA0U = AbstractC36435HSq.A0U();
        if (z2) {
            if (z) {
                i2 = C51335Oqz.A03;
            }
            paintA0U.setColor(i2);
        } else {
            paintA0U.setColor(AbstractC210139zO.A00(context2, C0RG.A01));
            paintA0U.setShadowLayer(z ? 5.7f : 10.4f, 0.0f, 4.0f * C18N.A0F(context2).getDisplayMetrics().density, z ? C51335Oqz.A04 : C51335Oqz.A06);
        }
        paintA0U.setStyle(Paint.Style.FILL);
        paintA0U.setAntiAlias(true);
        c51335Oqz.A00 = paintA0U;
        c51335Oqz.A01 = AbstractC36435HSq.A0W();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        view.setBackground(c51335Oqz);
        if (AbstractC879047q.A01(context2, true)) {
            ViewOnClickListenerC54169QxZ.A00(view, c51549OvF, 8);
        }
        hwk.A00(view, new C54395R3v(c51549OvF));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51549OvF;
    }
}

package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IEb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38268IEb extends K9D implements InterfaceC162227iO {
    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "4320";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return ImmutableList.m411of((Object) new InterstitialTrigger(366, (String) null));
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        if (obj == null || !(obj instanceof View)) {
            return;
        }
        View view = (View) obj;
        C41915Jre c41915JreA00 = C41915Jre.A00(view.getContext());
        c41915JreA00.A05(C0RG.A0N);
        c41915JreA00.A00.A07 = context.getString(2132033364);
        c41915JreA00.A02(CallerContext.A0B("HeadingIndicatorGuideInterstitialController")).A02(view, 0, AbstractC36435HSq.A0J(context.getResources(), C01882._name_removed__res_0x7f19005a));
    }
}

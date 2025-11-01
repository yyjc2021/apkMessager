package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner.UnsendWarningBanner;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;

/* renamed from: X.NbI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48805NbI implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2831$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ViewOnClickListenerC48805NbI(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2831$t = i;
        this.A00 = obj4;
        this.A04 = obj5;
        this.A02 = obj2;
        this.A01 = obj;
        this.A03 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f2831$t != 0) {
            iA05 = C0DX.A05(382321456);
            ((LC1) this.A00).A00();
            UnsendWarningBanner unsendWarningBanner = (UnsendWarningBanner) this.A04;
            unsendWarningBanner.A05.A01();
            MXF mxf = unsendWarningBanner.A04;
            Context context = (Context) this.A01;
            ThreadSummary threadSummary = (ThreadSummary) this.A03;
            mxf.A00(context, threadSummary, C0RG.A00);
            NCJ.A00(unsendWarningBanner.A03, threadSummary, "learn_more_clicked");
            i = -2032694270;
        } else {
            iA05 = C0DX.A05(156145374);
            C49119Ngq c49119Ngq = (C49119Ngq) this.A04;
            OZQ ozq = c49119Ngq.A04;
            if (ozq != null) {
                OZQ.A00(ozq, MJR.A1l);
            }
            InterfaceC50561OYr interfaceC50561OYr = c49119Ngq.A08;
            Intent intent = interfaceC50561OYr.getIntent();
            if (intent == null) {
                i = 103048403;
            } else {
                String stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                if (stringExtra == null || stringExtra.length() <= 0) {
                    stringExtra = ConstantsKt.CAMERA_ID_FRONT;
                }
                List list = (List) this.A03;
                C48210Mvz c48210Mvz = c49119Ngq.A03;
                Integer num = c48210Mvz.A0H;
                List list2 = (List) this.A01;
                List list3 = (List) this.A00;
                InterfaceC44638Kzx interfaceC44638Kzx = (InterfaceC44638Kzx) this.A02;
                C49086NgH c49086NgH = c48210Mvz.A0D;
                Bundle bundleA0G = C18N.A0G();
                C45155LTv c45155LTv = new C45155LTv();
                c45155LTv.A03 = stringExtra;
                c45155LTv.A02 = ozq;
                c45155LTv.A06 = list;
                c45155LTv.A07 = C18O.A1W(num, C0RG.A01);
                c45155LTv.A05 = list2;
                c45155LTv.A04 = list3;
                c45155LTv.A01 = interfaceC44638Kzx;
                c45155LTv.A00 = c49086NgH;
                c45155LTv.setArguments(bundleA0G);
                c45155LTv.A0x(interfaceC50561OYr.getParentFragmentManager(), C45155LTv.__redex_internal_original_name);
                i = -490659871;
            }
        }
        C0DX.A0B(i, iA05);
    }
}

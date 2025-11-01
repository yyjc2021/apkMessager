package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.Month;
import java.util.Calendar;

/* renamed from: X.Jzr */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42234Jzr implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2307$t;
    public final int A00;
    public final Object A01;

    public ViewOnClickListenerC42234Jzr(int i, int i2, Object obj) {
        this.f2307$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int iA05;
        int i;
        switch (this.f2307$t) {
            case 0:
                iA05 = C0DX.A05(1540672002);
                if (this.A00 != -1) {
                    C37767Hx7 c37767Hx7 = (C37767Hx7) this.A01;
                    c37767Hx7.A01.A01(c37767Hx7.A00, -1);
                    C37767Hx7.A01(c37767Hx7);
                    i = 331929497;
                    break;
                } else {
                    i = -1862917326;
                    break;
                }
            case 1:
                iA05 = C0DX.A05(-265208101);
                C37879HzV c37879HzV = (C37879HzV) this.A01;
                CallerContext callerContext = C37879HzV.A07;
                JS2 js2 = c37879HzV.A05;
                C22641Ap3 c22641Ap3 = c37879HzV.A02;
                int i2 = this.A00;
                C24750yX.A0G(c22641Ap3, 0);
                C38992Ie8 c38992Ie8 = js2.A02;
                Sticker sticker = c22641Ap3.A06;
                c38992Ie8.A0K.A08(sticker);
                C40731JQa c40731JQa = c38992Ie8.A0L;
                if (c40731JQa != null) {
                    C24750yX.A0G(sticker, 0);
                    C39062IfY c39062IfY = c40731JQa.A01;
                    c39062IfY.A03.CWn(sticker, C5VY.A0E, false, "", ((C208809w7) C273418w.A0D(c39062IfY.A02)).A00(sticker), i2);
                }
                C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(c38992Ie8.A07);
                EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
                ThreadKey threadKey = js2.A01;
                long jA0w = threadKey.A0w();
                if (C18P.A1Z(c38992Ie8.A0N)) {
                    boolean z = c22641Ap3.A01 != null;
                    c40988JaI.A02(enumC39761IuU, c22641Ap3, i2, jA0w, z, threadKey.A1T());
                    i = 264046235;
                    break;
                }
            default:
                iA05 = C0DX.A05(247383473);
                int i3 = this.A00;
                C39312Imk c39312Imk = ((C37494Hrp) this.A01).A00;
                Month monthA00 = Month.A00(i3, c39312Imk.A07.A03);
                CalendarConstraints calendarConstraints = c39312Imk.A04;
                Month month = calendarConstraints.A05;
                Calendar calendar = monthA00.A06;
                if (calendar.compareTo(month.A06) >= 0) {
                    Month month2 = calendarConstraints.A04;
                    if (calendar.compareTo(month2.A06) > 0) {
                        monthA00 = month2;
                    }
                    month = monthA00;
                }
                c39312Imk.A00(month);
                c39312Imk.A01(C0RG.A00);
                i = -195383731;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}

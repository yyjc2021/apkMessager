package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYR {
    public int A00;
    public Activity A01;
    public DialogInterface.OnShowListener A02;
    public View A03;
    public CallerContext A04;
    public InterfaceC44223Kt5 A05;
    public InterfaceC121625o4 A06;
    public InterfaceC44231KtD A07;
    public EnumC39855Iw0 A08;
    public AbstractC40247J6k A09;
    public C40118J1h A0A;
    public C40600JKr A0B;
    public I0d A0C;
    public C40119J1i A0D;
    public C1GB A0E;
    public C1GB A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final C41922Jrn A0L;
    public final C41681s6 A0M;

    public JYR(C41922Jrn c41922Jrn, C41681s6 c41681s6) {
        this.A0M = c41681s6;
        this.A0L = c41922Jrn;
        int iA00 = JCC.A00(C41681s6.A00(c41681s6), 44.0f);
        this.A08 = EnumC39855Iw0.A03;
        this.A0K = true;
        C42392K5u c42392K5u = new C42392K5u();
        c42392K5u.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c42392K5u;
    }

    public JYR A00(Activity activity) {
        if (activity == null) {
            throw AnonymousClass001.A0L("Activity needed to attach to bottom sheet dialog");
        }
        this.A01 = activity;
        return this;
    }

    public final JB9 A01(CallerContext callerContext) {
        this.A04 = callerContext;
        Activity activity = this.A01;
        if (activity == null) {
            throw AnonymousClass001.A0O();
        }
        C40244J6h c40244J6h = new C40244J6h();
        c40244J6h.A0J = this.A0M;
        c40244J6h.A0G = this.A0L;
        c40244J6h.A04 = callerContext;
        c40244J6h.A0E = this.A0C;
        c40244J6h.A0H = this.A0E;
        c40244J6h.A03 = this.A03;
        c40244J6h.A0D = this.A0B;
        c40244J6h.A0I = this.A0F;
        c40244J6h.A0C = this.A0A;
        c40244J6h.A01 = 0;
        c40244J6h.A09 = this.A07;
        c40244J6h.A0A = null;
        c40244J6h.A0N = false;
        c40244J6h.A0L = this.A0H;
        c40244J6h.A0M = false;
        c40244J6h.A00 = this.A00;
        c40244J6h.A05 = this.A05;
        c40244J6h.A06 = this.A06;
        c40244J6h.A02 = this.A02;
        c40244J6h.A08 = null;
        c40244J6h.A07 = new C37888Hze(c40244J6h, this);
        c40244J6h.A0K = this.A0G;
        c40244J6h.A0O = this.A0I;
        c40244J6h.A0P = false;
        c40244J6h.A0B = this.A08;
        c40244J6h.A0R = this.A0K;
        c40244J6h.A0Q = this.A0J;
        c40244J6h.A0F = this.A0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JB9 jb9 = new JB9();
        jb9.A00 = activity;
        jb9.A02 = c40244J6h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jb9;
    }
}

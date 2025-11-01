package p000X;

import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INR extends C1H4 {
    public C29X A00;
    public C40343JAm A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C38545IPm c38545IPm;
        C24750yX.A0G(c479229a, 0);
        ImagineVideoViewModel imagineVideoViewModel = this.A02;
        if (((C42034JuE) AbstractC51082Nu.A00(c479229a, imagineVideoViewModel.A0Q)).A0g) {
            Function0 function0 = this.A04;
            Function0 function02 = this.A05;
            Function0 function03 = this.A03;
            C29Y c29y = C29X.A02;
            AbstractC93764aE.A0k(2, c29y, function0, function02);
            C24750yX.A0G(function03, 5);
            C38475IMu c38475IMu = new C38475IMu();
            c38475IMu.A01 = imagineVideoViewModel;
            c38475IMu.A00 = c29y;
            c38475IMu.A03 = function0;
            c38475IMu.A04 = function02;
            c38475IMu.A02 = function03;
            c38545IPm = c38475IMu;
        } else if (this.A06) {
            C40343JAm c40343JAm = this.A01;
            Function0 function04 = this.A04;
            Function0 function05 = this.A05;
            Function0 function06 = this.A03;
            C29X c29x = this.A00;
            AbstractC22363AkO.A1V(c40343JAm, function04, function05, function06, c29x);
            INC inc = new INC();
            inc.A02 = imagineVideoViewModel;
            inc.A01 = c40343JAm;
            inc.A04 = function04;
            inc.A05 = function05;
            inc.A03 = function06;
            inc.A00 = c29x;
            c38545IPm = inc;
        } else {
            C40343JAm c40343JAm2 = this.A01;
            Function0 function07 = this.A04;
            Function0 function08 = this.A05;
            Function0 function09 = this.A03;
            C29X c29x2 = this.A00;
            AbstractC22363AkO.A1V(c40343JAm2, function07, function08, function09, c29x2);
            C38545IPm c38545IPm2 = new C38545IPm();
            c38545IPm2.A02 = imagineVideoViewModel;
            c38545IPm2.A01 = c40343JAm2;
            c38545IPm2.A04 = function07;
            c38545IPm2.A05 = function08;
            c38545IPm2.A03 = function09;
            c38545IPm2.A00 = c29x2;
            c38545IPm = c38545IPm2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38545IPm;
    }
}

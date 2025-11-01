package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ML, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ML extends C1H4 {
    public double A00;
    public Uri A01;
    public FbUserSession A02;
    public BTS A03;
    public String A04;
    public String A05;
    public Function0 A06;
    public Function1 A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        BTS bts = this.A03;
        if (bts != null && AbstractC165627oS.A1Y((C2JG) bts.A01)) {
            C2IO.A01(new RunnableC21499APb(this));
        }
        Uri uri = this.A01;
        String str = this.A05;
        C24750yX.A0G(str, 1);
        C6J1 c6j1 = new C6J1();
        RectF rectF = VideoDataSource.A0D;
        C45V c45v = new C45V();
        c45v.A03 = uri;
        c6j1.A0Z = new VideoDataSource(c45v);
        c6j1.A0s = str;
        c6j1.A27 = true;
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        FbUserSession fbUserSession = this.A02;
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = this.A00;
        C6J9 c6j9A01 = c6j8.A01();
        C41681s6 c41681s6 = c479229a.A06;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(C28231Dh.A01(C41681s6.A00(c41681s6), 98663));
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22370AkW(this, 20));
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(fbUserSession);
        C9V4 c9v4 = new C9V4();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c88zA05.A2T(c9v4);
        c88zA05.A1k(c49332FjA0b);
        c88zA05.A2S(DB4.A01);
        c88zA05.A2W(true);
        c88zA05.A2V(true);
        boolean z = this.A08;
        C88Y c88y = c88zA05.A01;
        c88y.A0O = z;
        c88y.A02 = AbstractC480329m.A01(c479229a).A06(R.integer._name_removed__res_0x7f0c0021);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9A01);
        c88zA05.A2P((float) c6j9A01.A00);
        c88y.A0U = false;
        AbstractC165617oR.A1L(c88zA05, new C22370AkW(this, 18));
        c88zA05.A1g(AbstractC165607oQ.A0b(new C22370AkW(this, 19)));
        c88zA05.A2L(this.A04);
        c88y.A0M = immutableListA0y;
        return c88zA05.A2N();
    }
}

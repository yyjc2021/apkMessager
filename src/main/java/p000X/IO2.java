package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class IO2 extends C1H4 {
    public float A00;
    public int A01;
    public Uri A02;
    public Uri A03;
    public Uri A04;
    public FbUserSession A05;
    public AbstractC1521779z A06;
    public C77173i9 A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C6I3 c6i3 = C6I3.A0F;
        RectF rectF = VideoDataSource.A0D;
        C45V c45v = new C45V();
        c45v.A03 = this.A04;
        c45v.A02 = this.A03;
        c45v.A01 = this.A02;
        c45v.A07 = this.A08;
        c45v.A04 = C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        C6J1 c6j1 = new C6J1();
        c6j1.A26 = true;
        c6j1.A0Z = videoDataSource;
        c6j1.A1W = true;
        c6j1.A0v = this.A0C;
        c6j1.A27 = this.A0D;
        c6j1.A0N = this.A01;
        c6j1.A03(this.A0B);
        C77173i9 c77173i9 = this.A07;
        if (c77173i9 != null) {
            c6j1.A0c = c77173i9;
        }
        C6J8 c6j8A0k = AbstractC36436HSr.A0k(this.A05, new VideoPlayerParams(c6j1));
        c6j8A0k.A00 = this.A00;
        CallerContext callerContext = JID.A00;
        c6j8A0k.A02(callerContext);
        C6J9 c6j9A01 = c6j8A0k.A01();
        AbstractC188128tk c9v5 = new AbstractC188128tk() { // from class: X.9V5
        };
        boolean z = this.A0C;
        EnumC105054wK enumC105054wK = EnumC105054wK.A09;
        c9v5.A04(enumC105054wK, z);
        c9v5.A03(enumC105054wK, this.A0E);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        ArrayList arrayListA0v = AnonymousClass001.A0v(C24750yX.A07(((C32653FTn) AbstractC165607oQ.A13(context, 98795)).A00.get()));
        if (this.A0F) {
            arrayListA0v.add(AbstractC165607oQ.A13(context, 98320));
        }
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(this.A05);
        c88zA05.A2T(c9v5);
        c88zA05.A2S(C7Zh.A00(this.A09, this.A0A));
        c88zA05.A2R(c6i3);
        c88zA05.A2U(c6j9A01);
        c88zA05.A2P(this.A00);
        C88Y c88y = c88zA05.A01;
        c88y.A0M = arrayListA0v;
        c88y.A05 = callerContext;
        c88zA05.A1k(z ? AbstractC165607oQ.A0b(new C43772Kku(17, this, c479229a)) : null);
        AbstractC1521779z abstractC1521779z = this.A06;
        if (abstractC1521779z != null) {
            c88y.A0J = ImmutableList.m411of((Object) abstractC1521779z);
        }
        return c88zA05.A2N();
    }
}

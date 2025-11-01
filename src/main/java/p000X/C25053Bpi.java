package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25053Bpi extends C1H4 {
    public final C4H5 A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final Emoji A04;
    public final Function0 A05;
    public final boolean A06;

    @NeverInline
    public C25053Bpi(FbUserSession fbUserSession, Emoji emoji, C4H5 c4h5, Function0 function0, int i, int i2, boolean z) {
        AbstractC165637oT.A1P(fbUserSession, emoji, c4h5);
        this.A03 = fbUserSession;
        this.A04 = emoji;
        this.A01 = i;
        this.A00 = c4h5;
        this.A06 = z;
        this.A02 = i2;
        this.A05 = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C9MB c9mb;
        C24750yX.A0G(c479229a, 0);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        Emoji emoji = this.A04;
        if (interfaceC77103i2A0x.BRp(emoji)) {
            FbUserSession fbUserSession = this.A03;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22611AoV(this, 46));
            Function0 function0 = this.A05;
            int i = this.A01;
            boolean z = this.A06;
            int i2 = this.A02;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A01(c479229a));
            Integer numValueOf = Integer.valueOf(i);
            C18P.A1J(emoji, fbUserSession);
            C25087BqG c25087BqG = new C25087BqG();
            c25087BqG.A05 = emoji;
            c25087BqG.A04 = interfaceC77103i2A0x;
            c25087BqG.A01 = fbUserSession;
            c25087BqG.A08 = z;
            c25087BqG.A00 = i2;
            c25087BqG.A06 = numValueOf;
            c25087BqG.A07 = function0;
            c25087BqG.A02 = c49332FjA0b;
            c25087BqG.A03 = c29xA00;
            c9mb = c25087BqG;
        } else {
            FbUserSession fbUserSession2 = this.A03;
            C49332Fj c49332FjA0b2 = AbstractC165607oQ.A0b(new C22611AoV(this, 47));
            Function0 function02 = this.A05;
            int i3 = this.A01;
            boolean z2 = this.A06;
            C29Y c29y2 = C29X.A02;
            C29X c29xA002 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A01(c479229a));
            Integer numValueOf2 = Integer.valueOf(i3);
            C18P.A1I(fbUserSession2, emoji);
            C9MB c9mb2 = new C9MB();
            c9mb2.A00 = fbUserSession2;
            c9mb2.A04 = emoji;
            c9mb2.A03 = interfaceC77103i2A0x;
            c9mb2.A07 = z2;
            c9mb2.A05 = numValueOf2;
            c9mb2.A06 = function02;
            c9mb2.A01 = c49332FjA0b2;
            c9mb2.A02 = c29xA002;
            c9mb = c9mb2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mb;
    }
}

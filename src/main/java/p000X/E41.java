package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E41 extends C0RQ implements Function2 {
    public final /* synthetic */ int $itemHeightDp = 153;
    public final /* synthetic */ long $itemWidth;
    public final /* synthetic */ C24635Biy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E41(C24635Biy c24635Biy, long j) {
        super(2);
        this.this$0 = c24635Biy;
        this.$itemWidth = j;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C23741BJy c23741BJy = (C23741BJy) obj2;
        C24750yX.A0G(c23741BJy, 1);
        long j = C25060Bpp.A07;
        C24635Biy c24635Biy = this.this$0;
        FbUserSession fbUserSession = c24635Biy.A00;
        long j2 = this.$itemWidth;
        long jA05 = AbstractC22352AkD.A05(this.$itemHeightDp);
        MigColorScheme migColorScheme = c24635Biy.A01;
        Function1 function1 = c24635Biy.A05;
        Function1 function12 = c24635Biy.A04;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93764aE.A14(migColorScheme, function1, function12);
        C25060Bpp c25060Bpp = new C25060Bpp();
        c25060Bpp.A02 = fbUserSession;
        c25060Bpp.A03 = c23741BJy;
        c25060Bpp.A01 = j2;
        c25060Bpp.A00 = jA05;
        c25060Bpp.A04 = migColorScheme;
        c25060Bpp.A06 = function1;
        c25060Bpp.A05 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25060Bpp;
    }
}

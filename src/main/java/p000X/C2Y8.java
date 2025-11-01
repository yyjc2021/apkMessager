package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Y8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Y8 extends C1H4 {
    public static final int A09 = EnumC45451zD.A03.A00();
    public final C0X0 A00;
    public final FbUserSession A01;
    public final C29X A02;
    public final InterfaceC88804Cb A03;
    public final C4AX A04;
    public final C2Y4 A05;
    public final C29B A06;
    public final MigColorScheme A07;
    public final C3d3 A08;

    public C2Y8(C0X0 c0x0, FbUserSession fbUserSession, C29X c29x, InterfaceC88804Cb interfaceC88804Cb, C4AX c4ax, C2Y4 c2y4, C29B c29b, MigColorScheme migColorScheme, C3d3 c3d3) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c4ax, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(c0x0, 5);
        C24750yX.A0G(interfaceC88804Cb, 6);
        C24750yX.A0G(c3d3, 7);
        C24750yX.A0G(c2y4, 8);
        this.A01 = fbUserSession;
        this.A06 = c29b;
        this.A04 = c4ax;
        this.A07 = migColorScheme;
        this.A00 = c0x0;
        this.A03 = interfaceC88804Cb;
        this.A08 = c3d3;
        this.A05 = c2y4;
        this.A02 = c29x;
    }

    public static final C2ZP A05(FbUserSession fbUserSession, C4AX c4ax, C29B c29b, MigColorScheme migColorScheme) {
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1));
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(c4ax, 4);
        C2ZP c2zp = new C2ZP();
        c2zp.A00 = fbUserSession;
        c2zp.A03 = c29b;
        c2zp.A04 = migColorScheme;
        c2zp.A02 = c4ax;
        c2zp.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2zp;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45121yX c45121yXA00 = C2Y9.A00(ThreadSummary.class);
        C29B c29b = this.A06;
        ThreadSummary threadSummary = c29b.A01;
        C03R[] c03rArr = {new C03R(c45121yXA00, threadSummary), new C03R(C2Y9.A00(C29B.class), c29b)};
        FbUserSession fbUserSession = this.A01;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29x = new C29X(null, new C61692qy(num, false, 2));
        Integer num2 = C0RG.A01;
        C29X c29x2 = new C29X(new C29X(c29x, new C61672qw(num2, 1.0f, 1)), new C61692qy(C0RG.A08, "thread_list_item", 2));
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA00 = new C29X(new C29X(c29x2, new C61682qx(C0RG.A1G, 0, Double.doubleToRawLongBits(enumC45451zD.A00()))), new C61682qx(C0RG.A02, 0, C2PO.A03(c29b) ? Double.doubleToRawLongBits(14.0d) : Double.doubleToRawLongBits(EnumC45451zD.A03.A00()))).A00(this.A02);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C29X c29x3 = new C29X(new C29X(null, new C61682qx(C0RG.A0F, 0, Double.doubleToRawLongBits(enumC45451zD.A00()))), new C61672qw(num, 0.0f, 1));
        C41681s6 c41681s62 = c2h4.A00;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        C41681s6 c41681s63 = c2h42.A00;
        C2Y4 c2y4 = this.A05;
        C3d3 c3d3 = this.A08;
        C2GO c2goA00 = C2GL.A00(c41681s63);
        c2goA00.A2P(((C2YB) c2y4.A07.getValue()).Cpm(c41681s63, c3d3, null));
        c2goA00.A0Z(0.0f);
        c2h42.A00(c2goA00.A2N());
        c2h4.A00(C2H5.A0H(c41681s62, c2h42, c29x3, null, null, null, null, null, false));
        ThreadKey threadKey = threadSummary.A0i;
        Long lValueOf = null;
        if (threadKey != null && threadKey.A1F()) {
            lValueOf = Long.valueOf(threadKey.A02);
        }
        C1GB c1gbA00 = C2YR.A00(c41681s62, (C2YN) c2y4.A09.getValue(), c29b.A06, new C2YQ(c29b.A00.isSet(), String.valueOf(lValueOf)));
        if (c1gbA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c2h4.A00(c1gbA00);
        C29X c29x4 = new C29X(new C29X(null, new C61682qx(C0RG.A0H, 0, Double.doubleToRawLongBits(enumC45451zD.A00()))), new C61672qw(num2, 1.0f, 1));
        C2H4 c2h43 = new C2H4(c41681s62, new ArrayList());
        C41681s6 c41681s64 = c2h43.A00;
        MigColorScheme migColorScheme = this.A07;
        C4AX c4ax = this.A04;
        C0X0 c0x0 = this.A00;
        InterfaceC88804Cb interfaceC88804Cb = this.A03;
        ImmutableList.Builder builder = ImmutableList.builder();
        C29X c29x5 = new C29X(null, new C61672qw(num2, 1.0f, 1));
        C2H4 c2h44 = new C2H4(c41681s64, new ArrayList());
        C52992Xz c52992Xz = (C52992Xz) c3d3;
        c2h44.A00(C2YR.A00(c41681s64, (C2YN) c2y4.A0A.getValue(), c52992Xz.A02, c3d3));
        c2h44.A00(C2YR.A00(c41681s64, (C2YN) c2y4.A0B.getValue(), c52992Xz.A03, c3d3));
        builder.add((Object) C2H5.A0H(c41681s64, c2h44, c29x5, null, null, null, null, null, false));
        EnumC35341fo enumC35341fo = c29b.A02;
        C272118f.A01(68545);
        C24750yX.A0C(threadKey);
        C24750yX.A0G(fbUserSession, 1);
        C1GB c1gbBIv = ((C2ZM) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_calltoaction_ThreadListCallToActionInterfaceSpec", (((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, threadKey.A15() ? 72339764802620241L : 72339764802423631L) && enumC35341fo == EnumC35341fo.A0A) ? AbstractC35361fq.A00(enumC35341fo).threadTimestampRegistry : "All", new Object[]{c41681s64.A0C, fbUserSession, c29b, c0x0, interfaceC88804Cb})).A00.BIv(c41681s64, migColorScheme);
        if (c1gbBIv == null) {
            c1gbBIv = A05(fbUserSession, c4ax, c29b, migColorScheme);
        }
        builder.add((Object) c1gbBIv);
        C1GB c1gbCpm = ((C2YB) c2y4.A08.getValue()).Cpm(c41681s64, c3d3, c3d3);
        if (c1gbCpm != null) {
            C2GO c2goA002 = C2GL.A00(c41681s64);
            c2goA002.A2P(c1gbCpm);
            c2goA002.A0Z(0.0f);
            builder.add((Object) c2goA002.A2N());
        }
        C2GK c2gkA05 = C2GI.A05(c41681s64);
        c2gkA05.A2Q(builder.build());
        c2gkA05.A2O(A09);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2gkA05.A0D();
        }
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        c2h43.A00(c2gi);
        c2h4.A00(C2H5.A0H(c41681s62, c2h43, c29x4, null, null, null, null, null, false));
        return new C2YA(new C53272Zd(fbUserSession, C2H5.A0g(c41681s6, c2h4, c29xA00, null, null, c28u, null, null, false)), null, c03rArr);
    }
}

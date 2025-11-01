package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8Wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177668Wg extends C1H4 {
    public final EnumC177648We A00;
    public final Integer A01;
    public final Long A02;
    public final String A03;
    public final Function1 A04;
    public final long A05;
    public final FbUserSession A06;
    public final MigColorScheme A07;
    public final ThreadThemeInfo A08;

    public C177668Wg(FbUserSession fbUserSession, EnumC177648We enumC177648We, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, Integer num, Long l, String str, Function1 function1, long j) {
        C24750yX.A0G(migColorScheme, 6);
        C24750yX.A0G(function1, 9);
        this.A06 = fbUserSession;
        this.A05 = j;
        this.A03 = str;
        this.A02 = l;
        this.A01 = num;
        this.A07 = migColorScheme;
        this.A08 = threadThemeInfo;
        this.A00 = enumC177648We;
        this.A04 = function1;
    }

    public static final String A05(InterfaceC881248q interfaceC881248q, int i) {
        return C0RB.A00(C18N.A0F(interfaceC881248q.AgU().A0C), Integer.valueOf(i), null, true, true, false);
    }

    private final String A06(InterfaceC881248q interfaceC881248q, C1925195w c1925195w) {
        int i;
        int iIntValue;
        int iOrdinal = c1925195w.A01.ordinal();
        if (iOrdinal == 2) {
            Long l = this.A02;
            if (l != null) {
                Integer num = this.A01;
                if (num == null || (iIntValue = num.intValue()) <= 1) {
                    long jLongValue = l.longValue();
                    if (jLongValue == 1) {
                        return AbstractC480029j.A08(interfaceC881248q, 2132034220);
                    }
                    i = 2132034218;
                    iIntValue = (int) jLongValue;
                } else {
                    long jLongValue2 = l.longValue();
                    if (jLongValue2 != 1) {
                        return AbstractC480029j.A0A(interfaceC881248q, new Object[]{A05(interfaceC881248q, (int) jLongValue2), A05(interfaceC881248q, iIntValue)}, 2132034217);
                    }
                    i = 2132034219;
                }
                return AbstractC480029j.A09(interfaceC881248q, A05(interfaceC881248q, iIntValue), i);
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            if (c1925195w.A00 % 2 == 0) {
                return AbstractC480029j.A08(interfaceC881248q, 2132033895);
            }
        }
        return this.A03;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C95G.A00);
        Long lValueOf = Long.valueOf(this.A05);
        Handler handler = (Handler) C2J4.A00(c479229a, C95H.A00, new Object[]{lValueOf});
        Runnable runnable = (Runnable) C2J4.A00(c479229a, new C186568qF(c2jgA00, 38), new Object[]{lValueOf});
        C2JI.A00(c479229a, new C186768qa(1, handler, this, runnable, c2jgA00), new Object[]{this.A00});
        C2JI.A00(c479229a, new C186768qa(2, handler, this, runnable, c2jgA00), new Object[]{lValueOf});
        String strA06 = A06(c479229a, (C1925195w) c2jgA00.A00());
        if (((C1925195w) c2jgA00.A00()).A00 <= 0 || C24750yX.areEqual(strA06, ((C1925195w) c2jgA00.A00()).A02) || ((C1925195w) c2jgA00.A00()).A01 == EnumC177648We.A04) {
            c123295rH = null;
        } else {
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0V("subtitle_", (((C1925195w) c2jgA00.A00()).A00 + 1) % 2));
            AnonymousClass488 anonymousClass488 = C2IU.A00;
            c51932RwA00.A03(anonymousClass488);
            c51932RwA00.A02(0.0f);
            AbstractC165607oQ.A1R(c51932RwA00, 400);
            AnonymousClass488 anonymousClass4882 = C2IU.A08;
            c51932RwA00.A03(anonymousClass4882);
            Integer num = C0RG.A0N;
            c51932RwA00.A05(new C125505vU(num, -40.0f));
            AbstractC165607oQ.A1R(c51932RwA00, 400);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0V("subtitle_", ((C1925195w) c2jgA00.A00()).A00 % 2));
            c51932RwA002.A03(anonymousClass488);
            c51932RwA002.A01(0.0f);
            AbstractC165607oQ.A1R(c51932RwA002, MapboxConstants.ANIMATION_DURATION);
            c51932RwA002.A03(anonymousClass4882);
            c51932RwA002.A04(new C125505vU(num, 40.0f));
            AbstractC165607oQ.A1R(c51932RwA002, 400);
            c51932RwA002.A05 = new C21286AFp(handler, c2jgA00, this, runnable, strA06);
            c123295rH = new C123295rH(new C51932Rw[]{c51932RwA00, c51932RwA002}, 200);
        }
        C2S1.A00(c479229a, c123295rH);
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A01;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61672qw(num2, 1.0f, 1)), new C61672qw(C0RG.A0C, 1.0f, 1)), new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(1.0d))), new C50192Ix(C0RG.A00, new C186758qZ(1, this, runnable, handler, c2jgA00))), new C50192Ix(num2, new C186668qQ(10, handler, runnable)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        FbUserSession fbUserSession = this.A06;
        String strA062 = A06(c2h4, (C1925195w) c2jgA00.A00());
        c2h4.A00(new C180538eN(fbUserSession, new C29X(null, new C123305rI(c2h4.A00, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0V("subtitle_", ((C1925195w) c2jgA00.A00()).A00 % 2))), this.A07, this.A08, strA062));
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25125Bqs extends C1H4 {
    public EnumC25981CMb A00;
    public FbUserSession A01;
    public C27483Cvs A02;
    public EnumC46568MFv A03;
    public C45907LmD A04;
    public String A05;
    public String A06;
    public Map A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public boolean A0C;

    private final GamingLoginNativeToSProfileCardComponent A05(FbUserSession fbUserSession, EnumC46568MFv enumC46568MFv, boolean z, boolean z2) {
        C45592LgX c45592LgXA0z;
        if (enumC46568MFv == EnumC46568MFv.A04 && ((c45592LgXA0z = this.A04.A0z()) == null || c45592LgXA0z.A0t(1331805594) == null)) {
            return null;
        }
        EnumC25981CMb enumC25981CMb = this.A00;
        Function1 function1 = this.A0B;
        EnumC46568MFv enumC46568MFv2 = this.A03;
        Function1 function12 = this.A0A;
        C45907LmD c45907LmD = this.A04;
        Map map = this.A07;
        String str = this.A06;
        String str2 = this.A05;
        Function1 function13 = this.A09;
        Function1 function14 = this.A08;
        C27483Cvs c27483Cvs = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(enumC25981CMb, function1, enumC46568MFv2, function12, c45907LmD);
        C24750yX.A0G(map, 11);
        AbstractC165617oR.A1X(function13, 14, function14);
        C24750yX.A0G(c27483Cvs, 16);
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = new GamingLoginNativeToSProfileCardComponent();
        gamingLoginNativeToSProfileCardComponent.A01 = fbUserSession;
        gamingLoginNativeToSProfileCardComponent.A00 = enumC25981CMb;
        gamingLoginNativeToSProfileCardComponent.A0D = function1;
        gamingLoginNativeToSProfileCardComponent.A05 = enumC46568MFv2;
        gamingLoginNativeToSProfileCardComponent.A0C = function12;
        gamingLoginNativeToSProfileCardComponent.A06 = c45907LmD;
        gamingLoginNativeToSProfileCardComponent.A04 = enumC46568MFv;
        gamingLoginNativeToSProfileCardComponent.A0F = z;
        gamingLoginNativeToSProfileCardComponent.A0E = z2;
        gamingLoginNativeToSProfileCardComponent.A09 = map;
        gamingLoginNativeToSProfileCardComponent.A08 = str;
        gamingLoginNativeToSProfileCardComponent.A07 = str2;
        gamingLoginNativeToSProfileCardComponent.A0B = function13;
        gamingLoginNativeToSProfileCardComponent.A0A = function14;
        gamingLoginNativeToSProfileCardComponent.A03 = c27483Cvs;
        gamingLoginNativeToSProfileCardComponent.A02 = CallerContext.A0B(AbstractC93734aB.A1G(GamingLoginNativeToSProfileCardComponent.class).toString());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gamingLoginNativeToSProfileCardComponent;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c A[PHI: r2
      0x004c: PHI (r2v1 boolean) = (r2v0 boolean), (r2v6 boolean) binds: [B:7:0x001c, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r2
      0x001e: PHI (r2v6 boolean) = (r2v0 boolean), (r2v7 boolean) binds: [B:7:0x001c, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean z3 = this.A0C;
        if (!z3) {
            z = true;
            if (!C18N.A1X(interfaceC90164IoA08, 36311964216397976L)) {
                z = false;
                if (!z3) {
                    z2 = C18N.A1X(interfaceC90164IoA08, 36311964216594585L);
                }
            }
        }
        EnumC46568MFv enumC46568MFv = EnumC46568MFv.A04;
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponentA05 = A05(fbUserSession, enumC46568MFv, z, z2);
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponentA052 = A05(fbUserSession, EnumC46568MFv.A02, z, z2);
        if (z) {
            EnumC46568MFv enumC46568MFv2 = this.A03;
            C41681s6 c41681s6 = c479229a.A06;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            return enumC46568MFv2 == enumC46568MFv ? AbstractC22355AkG.A0K(gamingLoginNativeToSProfileCardComponentA05, c41681s6, new C2H4(c41681s6, arrayListA0t)) : AbstractC22355AkG.A0K(gamingLoginNativeToSProfileCardComponentA052, c41681s6, new C2H4(c41681s6, arrayListA0t));
        }
        EnumC25981CMb enumC25981CMb = this.A00;
        EnumC25981CMb enumC25981CMb2 = EnumC25981CMb.PORTRAIT;
        C29Y c29y = C29X.A02;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0D, 0, AbstractC165617oR.A05());
        if (enumC25981CMb == enumC25981CMb2) {
            C29X c29xA0d = AbstractC165607oQ.A0d(null, c61682qxA0s);
            C41681s6 c41681s62 = c479229a.A06;
            return AbstractC165607oQ.A0Y(gamingLoginNativeToSProfileCardComponentA052, c41681s62, AbstractC22360AkL.A0O(gamingLoginNativeToSProfileCardComponentA05, c41681s62), c29xA0d);
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, c61682qxA0s);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(gamingLoginNativeToSProfileCardComponentA05, c41681s63);
        AbstractC22355AkG.A1K(c2h4A0O.A00, c2h4A0O, AbstractC22361AkM.A0J(null, 5.0d, 0));
        return AbstractC165607oQ.A0c(gamingLoginNativeToSProfileCardComponentA052, c41681s63, c2h4A0O, c29xA0d2);
    }
}

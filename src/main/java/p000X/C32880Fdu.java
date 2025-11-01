package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;

/* renamed from: X.Fdu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32880Fdu {
    public Context A00;
    public C48J A01;
    public FvL A02;

    public InterfaceC163557ke A00(FbUserSession fbUserSession, InterfaceC36422HSc interfaceC36422HSc, User user, String str, boolean z, boolean z2) {
        C46M c46m;
        Long lAvK;
        String strA0Z = str;
        ImmutableList immutableListM411of = z2 ? ImmutableList.m411of((Object) AbstractC26529CfD.A00(new GwJ(this, interfaceC36422HSc, user, z), (MigColorScheme) AbstractC272018e.A07(this.A00, 66203), "", 0, z)) : ImmutableList.m410of();
        C33951Fyk c33951Fyk = (C33951Fyk) C272118f.A01(99548);
        Resources resources = FbInjector.A00().getResources();
        Name name = user.A0a;
        String strA00 = name.A00();
        C1083956z c1083956zA01 = z ? AbstractC1083856y.A01(strA00, -16743169) : AbstractC1083856y.A00(strA00);
        C24750yX.A0G(fbUserSession, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedListA11 = C18N.A11();
        UserKey userKey = user.A0n;
        long jA06 = AbstractC165607oQ.A06(userKey);
        C273418w.A0G(c33951Fyk.A00);
        InterfaceC78183kB interfaceC78183kBA0Q = ((C36571hz) C1C7.A02(null, fbUserSession, 16670)).A0Q(user);
        C24750yX.A0C(interfaceC78183kBA0Q);
        new C109745Cr(interfaceC78183kBA0Q, null);
        AbstractC1083856y.A00(name.A00());
        C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
        EnumC51172Oe enumC51172OeA03 = ((C51282Os) C1C7.A04(fbUserSession, 16785)).A03(user, 60, true);
        InterfaceC78183kB interfaceC78183kBA0S = c36571hz.A0S(user, enumC51172OeA03);
        C53612aB c53612aB = null;
        if (enumC51172OeA03 == EnumC51172Oe.A0a && (lAvK = (c46m = (C46M) C272118f.A01(65608)).AvK(userKey)) != null) {
            FbInjector.A00().getResources();
            C53612aB c53612aB2 = C53612aB.A0C;
            C53622aC c53622aC = new C53622aC();
            c53622aC.A06 = -15526382;
            c53622aC.A02 = -2490420;
            c53622aC.A09 = c46m.AvL(lAvK);
            c53622aC.A00 = -328966;
            c53612aB = new C53612aB(c53622aC);
        }
        C109745Cr c109745Cr = new C109745Cr(interfaceC78183kBA0S, c53612aB);
        String str2 = user.A1S;
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(strA0Z);
        boolean z3 = !zStringIsNullOrEmpty;
        C24750yX.A0G(resources, 0);
        String strA002 = AbstractC30432EMv.A00(resources, z3 ? "" : null, str2, true);
        if (zStringIsNullOrEmpty) {
            strA0Z = strA002;
        } else if (!Platform.stringIsNullOrEmpty(strA002)) {
            strA0Z = AbstractC10760Rg.A0Z(strA002, strA0Z);
        }
        AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(strA0Z);
        linkedListA11.add(C57A.A09.A00(new C35585Gum(1, this, user, interfaceC36422HSc, !z), null));
        builder.addAll(immutableListM411of);
        return C5CK.A00(c1083956zA01, anonymousClass571A00, c109745Cr, c5cf, builder, null, linkedListA11, jA06);
    }
}

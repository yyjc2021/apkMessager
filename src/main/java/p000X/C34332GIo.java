package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.GIo */
/* loaded from: classes7.dex */
public final class C34332GIo {
    public final C273418w A03 = C273318u.A00(100693);
    public final C273418w A01 = C273518x.A00(68228);
    public final C273418w A00 = C273518x.A00(68049);
    public final C273418w A02 = C273518x.A00(67655);
    public final C27506CwL A04 = (C27506CwL) AbstractC272018e.A05(83105);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC163557ke A00(Context context, FbUserSession fbUserSession, C33703Fu8 c33703Fu8, C34332GIo c34332GIo, MessengerAccountInfo messengerAccountInfo, MigColorScheme migColorScheme, Map map, boolean z) {
        boolean z2;
        InterfaceC163557ke interfaceC163557keA00;
        InterfaceC162277iT interfaceC162277iTA00;
        String str;
        C24750yX.A0G(messengerAccountInfo, 2);
        if (messengerAccountInfo.A0A == null) {
            throw AnonymousClass001.A0P("Account id can not be null");
        }
        C273418w.A0D(c34332GIo.A03);
        String str2 = messengerAccountInfo.A0A;
        if (str2 == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        String strA10 = ECI.A10(messengerAccountInfo.A05, str2);
        String strA03 = ((C34414GQf) C273418w.A0D(c34332GIo.A03)).A03(context, fbUserSession, messengerAccountInfo, map);
        C273418w.A0D(c34332GIo.A03);
        String str3 = ((FbUserSessionImpl) fbUserSession).A00;
        boolean zAreEqual = C24750yX.areEqual(str3, messengerAccountInfo.A0A);
        InterfaceC165347no interfaceC165347noA02 = ((C34414GQf) C273418w.A0D(c34332GIo.A03)).A02(context, fbUserSession, messengerAccountInfo, migColorScheme, map);
        C273418w.A0D(c34332GIo.A03);
        C51332Ox c51332OxA00 = C34414GQf.A00(fbUserSession, messengerAccountInfo);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A08 = c51332OxA00;
        c1083656wA0W.A08(strA10);
        if (strA03 == null) {
            strA03 = "";
        }
        c1083656wA0W.A07(strA03);
        c1083656wA0W.A06(interfaceC165347noA02 != null ? ImmutableList.m411of((Object) interfaceC165347noA02) : ImmutableList.m410of());
        C273418w.A0G(c34332GIo.A00);
        if (C34831en.A00()) {
            c1083656wA0W.A01();
        }
        if (z) {
            c1083656wA0W.A02(new C57A(null, new Gv2(messengerAccountInfo, c33703Fu8, 2), null, null, null, "android.widget.Button", 0, false, false));
            interfaceC163557keA00 = c1083656wA0W.A00();
        } else {
            Integer num = C0RG.A00;
            LightColorScheme.A00();
            LinkedList linkedListA11 = C18N.A11();
            LinkedList linkedListA112 = C18N.A11();
            LinkedList linkedListA113 = C18N.A11();
            InterfaceC163557ke interfaceC163557keA002 = c1083656wA0W.A00();
            C27506CwL c27506CwL = c34332GIo.A04;
            Integer num2 = C0RG.A01;
            Gv3 gv3 = zAreEqual ? null : new Gv3(1, messengerAccountInfo, c33703Fu8, c34332GIo);
            boolean z3 = messengerAccountInfo.A0D || !((str = messengerAccountInfo.A0A) == null || AbstractC272018e.A05(98345) == null || !C24750yX.areEqual(str, ((ViewerContext) AbstractC272018e.A05(98345)).mUserId));
            if (messengerAccountInfo.A0E) {
                z2 = true;
                if (!z3 && !z2 && !messengerAccountInfo.A0C) {
                    C34414GQf c34414GQf = (C34414GQf) C273418w.A0D(c34332GIo.A03);
                    if (C24750yX.areEqual(str3, messengerAccountInfo.A0A)) {
                        interfaceC162277iTA00 = AnonymousClass579.A00(new Gw6(1, c33703Fu8, c34414GQf, messengerAccountInfo), migColorScheme, num, context.getString(2132029800));
                        C24750yX.A0F(interfaceC162277iTA00);
                    } else {
                        interfaceC162277iTA00 = DAC.A02(EnumC34141dR.A1w, C2JK.SIZE_32, new Gw6(0, c33703Fu8, c34414GQf, messengerAccountInfo), migColorScheme, context.getString(2132029816));
                    }
                    linkedListA112.add(interfaceC162277iTA00);
                }
                interfaceC163557keA00 = AbstractC26535CfJ.A00(interfaceC163557keA002, gv3, c27506CwL, migColorScheme, num2, linkedListA113, linkedListA11, linkedListA112);
            } else {
                if (messengerAccountInfo.A0A != null) {
                    C273418w.A0D(c34332GIo.A03);
                    if (!C24750yX.areEqual(str3, messengerAccountInfo.A0A) || !(!C24750yX.areEqual(r8, AbstractC272018e.A05(66266)))) {
                    }
                    if (!z3) {
                        C34414GQf c34414GQf2 = (C34414GQf) C273418w.A0D(c34332GIo.A03);
                        if (C24750yX.areEqual(str3, messengerAccountInfo.A0A)) {
                        }
                        linkedListA112.add(interfaceC162277iTA00);
                    }
                    interfaceC163557keA00 = AbstractC26535CfJ.A00(interfaceC163557keA002, gv3, c27506CwL, migColorScheme, num2, linkedListA113, linkedListA11, linkedListA112);
                }
                z2 = false;
                if (!z3) {
                }
                interfaceC163557keA00 = AbstractC26535CfJ.A00(interfaceC163557keA002, gv3, c27506CwL, migColorScheme, num2, linkedListA113, linkedListA11, linkedListA112);
            }
        }
        C24750yX.A0C(interfaceC163557keA00);
        return interfaceC163557keA00;
    }
}

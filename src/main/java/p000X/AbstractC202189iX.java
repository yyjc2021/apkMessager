package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.feedback.aibuttonrail.AIButtonRailDecorator;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.9iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202189iX {
    public static AIButtonRailDecorator A00(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C134776Tz c134776Tz, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO, Capabilities capabilities) {
        AbstractC93764aE.A0k(1, c181488gO, capabilities, c0x0);
        C18O.A1P(interfaceC187048r6, 6, interfaceC165037nE);
        C24750yX.A0G(fbUserSession, 8);
        AIButtonRailDecorator aIButtonRailDecorator = new AIButtonRailDecorator();
        aIButtonRailDecorator.A07 = c181488gO;
        aIButtonRailDecorator.A05 = c134776Tz;
        aIButtonRailDecorator.A08 = capabilities;
        aIButtonRailDecorator.A00 = c0x0;
        aIButtonRailDecorator.A04 = interfaceC141096ir;
        aIButtonRailDecorator.A03 = interfaceC187048r6;
        aIButtonRailDecorator.A06 = interfaceC165037nE;
        aIButtonRailDecorator.A01 = fbUserSession;
        aIButtonRailDecorator.A02 = C273318u.A00(69311);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aIButtonRailDecorator;
    }
}

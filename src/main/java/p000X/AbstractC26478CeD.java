package p000X;

import android.os.Bundle;
import com.facebook.messaging.publicchats.broadcastchats.plugins.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation;
import com.facebook.messaging.publicchats.plugins.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation;
import com.facebook.proxygen.TraceFieldType;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.CeD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26478CeD {
    public static void A00(C26728Cib c26728Cib) {
        C27766D3b c27766D3b = c26728Cib.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27766D3b.A04;
        c1ye.A05("messaging.publicchats.creation.navigation.DiscoverablePublicChatCreationNavigationInterfaceSpec", "maybeNavigateToNux");
        try {
            try {
                try {
                    if (!C27766D3b.A01(c27766D3b)) {
                        if (C27766D3b.A00(c27766D3b)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.broadcastchats.creation.navigation.implementation.DiscoverablePublicBroadcastChatCreationNavigation", "maybeNavigateToNux");
                            DiscoverablePublicBroadcastChatCreationNavigation discoverablePublicBroadcastChatCreationNavigation = c27766D3b.A05;
                            if (((CYL) C273318u.A05(discoverablePublicBroadcastChatCreationNavigation.A00, 82535)).A01()) {
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC22359AkK.A0e().A00), ECE.A00(31));
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A0H(AbstractC165597oP.A00(16));
                                    c62112rgA0A.A0G(TraceFieldType.AdhocEventName);
                                    c62112rgA0A.A5q(CO7.A0G, AbstractC93724aA.A00(16));
                                    c62112rgA0A.A0I(ECE.A00(76));
                                    c62112rgA0A.A0G(ECE.A00(87));
                                    c62112rgA0A.Beo();
                                }
                                int i = B4C.A06;
                                InterfaceC875145m interfaceC875145m = discoverablePublicBroadcastChatCreationNavigation.A02;
                                CJW cjw = discoverablePublicBroadcastChatCreationNavigation.A03;
                                C18P.A1I(interfaceC875145m, cjw);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putSerializable("arg_entrypoint", cjw);
                                B4C b4c = new B4C();
                                b4c.setArguments(bundleA0G);
                                AbstractC22352AkD.A18(b4c, interfaceC875145m, "DISCOVERABLE_PUBLIC_BROADCAST_CHAT_CREATION_NUX_FRAGMENT");
                            } else {
                                CJW cjw2 = discoverablePublicBroadcastChatCreationNavigation.A03;
                                EnumC34121dP enumC34121dP = cjw2 == CJW.A02 ? EnumC34121dP.A03 : EnumC34121dP.A02;
                                int i2 = B4Y.A0O;
                                AbstractC26477CeC.A00(discoverablePublicBroadcastChatCreationNavigation.A02, cjw2, enumC34121dP, true);
                            }
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.publicchats.creation.navigation.implementation.DiscoverablePublicChatCreationNavigation", "maybeNavigateToNux");
                    DiscoverablePublicChatCreationNavigation discoverablePublicChatCreationNavigation = c27766D3b.A07;
                    AbstractC272018e.A05(164098);
                    EnumC34121dP enumC34121dP2 = EnumC34121dP.A02;
                    int i3 = B4Y.A0O;
                    AbstractC26477CeC.A00(discoverablePublicChatCreationNavigation.A02, discoverablePublicChatCreationNavigation.A03, enumC34121dP2, false);
                    C18P.A18(c1ye);
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}

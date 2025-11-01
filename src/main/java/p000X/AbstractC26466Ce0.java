package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.activeaudiochannelmetadataprovider.ActiveAudioChannelMetadataProviderImplementation;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.div3invitemetadataprovider.DIv3InviteMetadataProviderImplementation;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.memberstatusmetadataprovider.MemberStatusMetadataProviderImplementation;
import com.facebook.messaging.communitymessaging.drawer.plugins.drawerfoldermetadataprovider.mutedcommunitymetadataprovider.MutedCommunityMetadataProviderImplementation;
import com.facebook.messaging.navigation.home.drawer.plugins.drawerfoldermetadataprovider.badgecountmetadataprovider.BadgeCountMetadataProviderImplementation;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ce0 */
/* loaded from: classes6.dex */
public abstract class AbstractC26466Ce0 {
    public static final HeterogeneousMap A00(Context context, FbUserSession fbUserSession, C33901cz c33901cz, int i) {
        C18P.A1J(fbUserSession, c33901cz);
        C26725CiY c26725CiY = (C26725CiY) C1Y5.A00("com_facebook_messaging_navigation_home_drawer_plugins_interfaces_drawerfoldermetadataprovider_DrawerFolderMetadataProviderInterfaceSpec", "All", new Object[]{context, fbUserSession});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        C27861DAv c27861DAv = c26725CiY.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27861DAv.A05;
        String strA00 = C18M.A00(1360);
        c1ye.A05("messaging.navigation.home.drawer.drawerfoldermetadataprovider.DrawerFolderMetadataProviderInterfaceSpec", strA00);
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(C27861DAv.A00(c27861DAv));
            try {
                if (C27861DAv.A06(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.navigation.home.drawer.drawerfoldermetadataprovider.badgecountmetadataprovider.BadgeCountMetadataProviderImplementation", strA00);
                    try {
                        DPI dpi = BadgeCountMetadataProviderImplementation.A00;
                        C24750yX.A0K(dpi, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                        arrayListA0u.add(dpi);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C27861DAv.A01(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.activeaudiochannelmetadataprovider.ActiveAudioChannelMetadataProviderImplementation", strA00);
                    DPE dpe = ActiveAudioChannelMetadataProviderImplementation.A00;
                    C24750yX.A0K(dpe, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                    arrayListA0u.add(dpe);
                    C18P.A18(c1ye);
                }
                if (C27861DAv.A05(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.mutedcommunitymetadataprovider.MutedCommunityMetadataProviderImplementation", strA00);
                    DPH dph = MutedCommunityMetadataProviderImplementation.A00;
                    C24750yX.A0K(dph, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                    arrayListA0u.add(dph);
                    C18P.A18(c1ye);
                }
                if (C27861DAv.A03(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.div3invitemetadataprovider.DIv3InviteMetadataProviderImplementation", strA00);
                    DPF dpf = DIv3InviteMetadataProviderImplementation.A00;
                    C24750yX.A0K(dpf, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                    arrayListA0u.add(dpf);
                    C18P.A18(c1ye);
                }
                if (C27861DAv.A02(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.custombadgetextmetadataprovider.CustomBadgeTextMetadataProviderImplementation", strA00);
                    DPD dpd = (DPD) c27861DAv.A04.A02.getValue();
                    C24750yX.A0K(dpd, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                    arrayListA0u.add(dpd);
                    C18P.A18(c1ye);
                }
                if (C27861DAv.A04(c27861DAv)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.drawer.drawerfoldermetadataprovider.memberstatusmetadataprovider.MemberStatusMetadataProviderImplementation", strA00);
                    DPG dpg = MemberStatusMetadataProviderImplementation.A00;
                    C24750yX.A0K(dpg, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadataProvider<out com.facebook.messaging.navigation.home.drawer.model.DrawerFolderMetadata>");
                    arrayListA0u.add(dpg);
                }
                while (arrayListA0u.size() < C27861DAv.A00(c27861DAv)) {
                    arrayListA0u.add(null);
                }
                c1ye.A00();
                Iterator it = arrayListA0u.iterator();
                while (it.hasNext()) {
                    InterfaceC30116E9c interfaceC30116E9c = (InterfaceC30116E9c) it.next();
                    C24750yX.A0F(interfaceC30116E9c);
                    c35821ggA00.A02(interfaceC30116E9c.Auy(), interfaceC30116E9c.B0F(c33901cz, i));
                }
                return c35821ggA00.A00();
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}

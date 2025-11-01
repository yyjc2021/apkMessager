package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.aicreationfolder.AiCreationDrawerFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.aihomefolder.AiHomeDrawerFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.cmcustombadgedrawerfolder.CmCustomBadgeDrawerFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.communitycreationfolder.CommunityCreationFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.fbshortcutsdrawerfolder.FacebookShortcutsDrawerFolderClickHandler;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.impl.newnuxclickhandler.CommunityChatsFolderNuxClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.opendrawerfolder.OpenDrawerFolderImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.settingsdrawerfolder.SettingsFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.suggestedcommunitydrawerfolder.SuggestedCommunityDrawerFolderclickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.takendowncommunityfolder.TakenDownCommunityClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.traveldrawerfolder.TravelFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.unengagedcommunitydrawerfolder.UnengagedCommunityDrawerFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.unjoinedcommunitydrawerfolder.UnjoinedCommunityDrawerFolderClickHandlerImplementation;
import com.facebook.messaging.navigation.plugins.qrcodefolder.clickhandler.QrCodeFolderClickHandlerImplementation;
import com.facebook.messaging.professionalmode.adscreation.plugins.plugins.entrypoint.menusettings.AdsCreationDrawerFolderClickHandler;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GPz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34409GPz {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public InterfaceC875145m A04;
    public C33843Fwl A05;
    public AiCreationDrawerFolderClickHandlerImplementation A06;
    public AiHomeDrawerFolderClickHandlerImplementation A07;
    public CmCustomBadgeDrawerFolderClickHandlerImplementation A08;
    public CommunityCreationFolderClickHandlerImplementation A09;
    public FacebookShortcutsDrawerFolderClickHandler A0A;
    public CommunityChatsFolderNuxClickHandlerImplementation A0B;
    public OpenDrawerFolderImplementation A0C;
    public SettingsFolderClickHandlerImplementation A0D;
    public SuggestedCommunityDrawerFolderclickHandlerImplementation A0E;
    public TakenDownCommunityClickHandlerImplementation A0F;
    public TravelFolderClickHandlerImplementation A0G;
    public UnengagedCommunityDrawerFolderClickHandlerImplementation A0H;
    public UnjoinedCommunityDrawerFolderClickHandlerImplementation A0I;
    public QrCodeFolderClickHandlerImplementation A0J;
    public C1YE A0K;
    public AdsCreationDrawerFolderClickHandler A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;

    public static boolean A00(C34409GPz c34409GPz) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34409GPz.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34409GPz.A0K;
            c1ye.A02("messaging.navigation.drawerfolderclickhandler.cmcustombadgedrawerfolder.CmCustomBadgeDrawerFolderClickHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = c34409GPz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.NavigationDrawerfolderclickhandlerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33597FsF.A00 != i || (bool = AbstractC33597FsF.A01) == null) ? AbstractC33597FsF.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34409GPz.A00;
                        FbUserSession fbUserSession = c34409GPz.A02;
                        C33843Fwl c33843Fwl = c34409GPz.A05;
                        AbstractC93764aE.A0j(1, context, fbUserSession, c33843Fwl);
                        CmCustomBadgeDrawerFolderClickHandlerImplementation cmCustomBadgeDrawerFolderClickHandlerImplementation = new CmCustomBadgeDrawerFolderClickHandlerImplementation();
                        cmCustomBadgeDrawerFolderClickHandlerImplementation.A00 = context;
                        cmCustomBadgeDrawerFolderClickHandlerImplementation.A01 = fbUserSession;
                        cmCustomBadgeDrawerFolderClickHandlerImplementation.A02 = c33843Fwl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34409GPz.A08 = cmCustomBadgeDrawerFolderClickHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34409GPz.A0Y = obj;
                } catch (Exception e) {
                    c34409GPz.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34409GPz.A0Y != C1Y5.A03;
    }

    public static boolean A01(C34409GPz c34409GPz) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34409GPz.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34409GPz.A0K;
            c1ye.A02("messaging.navigation.drawerfolderclickhandler.impl.newnuxclickhandler.CommunityChatsFolderNuxClickHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = c34409GPz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.NavigationDrawerfolderclickhandlerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33597FsF.A00 != i || (bool = AbstractC33597FsF.A01) == null) ? AbstractC33597FsF.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34409GPz.A02;
                        C24750yX.A0G(fbUserSession, 1);
                        CommunityChatsFolderNuxClickHandlerImplementation communityChatsFolderNuxClickHandlerImplementation = new CommunityChatsFolderNuxClickHandlerImplementation();
                        communityChatsFolderNuxClickHandlerImplementation.A00 = fbUserSession;
                        communityChatsFolderNuxClickHandlerImplementation.A01 = AbstractC29061Hl.A02(fbUserSession, 82692);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34409GPz.A0B = communityChatsFolderNuxClickHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34409GPz.A0Z = obj;
                } catch (Exception e) {
                    c34409GPz.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34409GPz.A0Z != C1Y5.A03;
    }

    public static boolean A02(C34409GPz c34409GPz) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34409GPz.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34409GPz.A0K;
            c1ye.A02("messaging.navigation.drawerfolderclickhandler.unengagedcommunitydrawerfolder.UnengagedCommunityDrawerFolderClickHandlerImplementation");
            try {
                try {
                    C4H2 c4h2 = c34409GPz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.drawerfolderclickhandler.NavigationDrawerfolderclickhandlerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33597FsF.A00 != i || (bool = AbstractC33597FsF.A01) == null) ? AbstractC33597FsF.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34409GPz.A00;
                        FbUserSession fbUserSession = c34409GPz.A02;
                        C24750yX.A0H(context, 1, fbUserSession);
                        UnengagedCommunityDrawerFolderClickHandlerImplementation unengagedCommunityDrawerFolderClickHandlerImplementation = new UnengagedCommunityDrawerFolderClickHandlerImplementation();
                        unengagedCommunityDrawerFolderClickHandlerImplementation.A00 = context;
                        unengagedCommunityDrawerFolderClickHandlerImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34409GPz.A0H = unengagedCommunityDrawerFolderClickHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34409GPz.A0a = obj;
                } catch (Exception e) {
                    c34409GPz.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34409GPz.A0a != C1Y5.A03;
    }
}

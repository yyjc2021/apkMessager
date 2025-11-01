package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.ctmfolder.virtualfolderwebhandler.BusinessInboxFromAdsVirtualFolderWebHandlerImplementation;
import com.facebook.messaging.nativepagereply.plugins.followup.virtualfolderwebhandler.BusinessInboxFollowUpVirtualFolderWebHandlerImplementation;
import com.facebook.messaging.nativepagereply.plugins.readbutunresponded.virtualfolderwebhandler.ReadButUnrespondedVirtualFolderWebHandlerImplementation;
import com.facebook.messaging.virtualfolders.plugins.groups.webservicehandler.GroupsVirtualFolderWebHandlerImplementation;
import com.facebook.workchat.virtualfolders.plugins.unread.webservicehandler.UnreadVirtualFolderWebHandlerImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GRy */
/* loaded from: classes7.dex */
public final class C34438GRy {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public BusinessInboxFromAdsVirtualFolderWebHandlerImplementation A03;
    public BusinessInboxFollowUpVirtualFolderWebHandlerImplementation A04;
    public ReadButUnrespondedVirtualFolderWebHandlerImplementation A05;
    public C1YE A06;
    public C34443GSd A07;
    public GroupsVirtualFolderWebHandlerImplementation A08;
    public UnreadVirtualFolderWebHandlerImplementation A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;

    public static boolean A00(C34438GRy c34438GRy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34438GRy.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34438GRy.A06;
            c1ye.A02(C18M.A00(1591));
            try {
                try {
                    C4H2 c4h2 = c34438GRy.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.ctmfolder.NativepagereplyCtmfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33591Fs9.A00 != i || (bool = AbstractC33591Fs9.A01) == null) ? AbstractC33591Fs9.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34438GRy.A00;
                        C34443GSd c34443GSd = c34438GRy.A07;
                        FbUserSession fbUserSession = c34438GRy.A01;
                        AbstractC93764aE.A0j(1, context, c34443GSd, fbUserSession);
                        BusinessInboxFromAdsVirtualFolderWebHandlerImplementation businessInboxFromAdsVirtualFolderWebHandlerImplementation = new BusinessInboxFromAdsVirtualFolderWebHandlerImplementation();
                        businessInboxFromAdsVirtualFolderWebHandlerImplementation.A00 = context;
                        businessInboxFromAdsVirtualFolderWebHandlerImplementation.A02 = c34443GSd;
                        businessInboxFromAdsVirtualFolderWebHandlerImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34438GRy.A03 = businessInboxFromAdsVirtualFolderWebHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34438GRy.A0A = obj;
                } catch (Exception e) {
                    c34438GRy.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34438GRy.A0A != C1Y5.A03;
    }

    public static boolean A01(C34438GRy c34438GRy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34438GRy.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34438GRy.A06;
            c1ye.A02(C18M.A00(1592));
            try {
                try {
                    C4H2 c4h2 = c34438GRy.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.followup.NativepagereplyFollowupKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33592FsA.A00 != i || (bool = AbstractC33592FsA.A01) == null) ? AbstractC33592FsA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34438GRy.A00;
                        C34443GSd c34443GSd = c34438GRy.A07;
                        FbUserSession fbUserSession = c34438GRy.A01;
                        AbstractC93764aE.A0j(1, context, c34443GSd, fbUserSession);
                        BusinessInboxFollowUpVirtualFolderWebHandlerImplementation businessInboxFollowUpVirtualFolderWebHandlerImplementation = new BusinessInboxFollowUpVirtualFolderWebHandlerImplementation();
                        businessInboxFollowUpVirtualFolderWebHandlerImplementation.A00 = context;
                        businessInboxFollowUpVirtualFolderWebHandlerImplementation.A02 = c34443GSd;
                        businessInboxFollowUpVirtualFolderWebHandlerImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34438GRy.A04 = businessInboxFollowUpVirtualFolderWebHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34438GRy.A0B = obj;
                } catch (Exception e) {
                    c34438GRy.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34438GRy.A0B != C1Y5.A03;
    }

    public static boolean A02(C34438GRy c34438GRy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34438GRy.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34438GRy.A06;
            c1ye.A02(C18M.A00(1593));
            try {
                try {
                    C4H2 c4h2 = c34438GRy.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.readbutunresponded.NativepagereplyReadbutunrespondedKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33594FsC.A00 != i || (bool = AbstractC33594FsC.A01) == null) ? AbstractC33594FsC.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c34438GRy.A00;
                        C34443GSd c34443GSd = c34438GRy.A07;
                        FbUserSession fbUserSession = c34438GRy.A01;
                        AbstractC93764aE.A0j(1, context, c34443GSd, fbUserSession);
                        ReadButUnrespondedVirtualFolderWebHandlerImplementation readButUnrespondedVirtualFolderWebHandlerImplementation = new ReadButUnrespondedVirtualFolderWebHandlerImplementation();
                        readButUnrespondedVirtualFolderWebHandlerImplementation.A00 = context;
                        readButUnrespondedVirtualFolderWebHandlerImplementation.A02 = c34443GSd;
                        readButUnrespondedVirtualFolderWebHandlerImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34438GRy.A05 = readButUnrespondedVirtualFolderWebHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34438GRy.A0C = obj;
                } catch (Exception e) {
                    c34438GRy.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34438GRy.A0C != C1Y5.A03;
    }

    public static boolean A03(C34438GRy c34438GRy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34438GRy.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34438GRy.A06;
            c1ye.A02(C18M.A00(1596));
            try {
                try {
                    C4H2 c4h2 = c34438GRy.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.virtualfolders.plugins.groups.VirtualfoldersGroupsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33618Fsd.A00 != i || (bool = AbstractC33618Fsd.A01) == null) ? AbstractC33618Fsd.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34438GRy.A01;
                        C34443GSd c34443GSd = c34438GRy.A07;
                        C24750yX.A0H(fbUserSession, 1, c34443GSd);
                        GroupsVirtualFolderWebHandlerImplementation groupsVirtualFolderWebHandlerImplementation = new GroupsVirtualFolderWebHandlerImplementation();
                        groupsVirtualFolderWebHandlerImplementation.A00 = fbUserSession;
                        groupsVirtualFolderWebHandlerImplementation.A01 = c34443GSd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34438GRy.A08 = groupsVirtualFolderWebHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34438GRy.A0D = obj;
                } catch (Exception e) {
                    c34438GRy.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34438GRy.A0D != C1Y5.A03;
    }

    public static boolean A04(C34438GRy c34438GRy) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c34438GRy.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34438GRy.A06;
            c1ye.A02(C18M.A00(2244));
            try {
                try {
                    C4H2 c4h2 = c34438GRy.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.workchat.virtualfolders.plugins.unread.VirtualfoldersUnreadKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33626Fsl.A00 != i || (bool = AbstractC33626Fsl.A01) == null) ? AbstractC33626Fsl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c34438GRy.A01;
                        C34443GSd c34443GSd = c34438GRy.A07;
                        C24750yX.A0H(fbUserSession, 1, c34443GSd);
                        UnreadVirtualFolderWebHandlerImplementation unreadVirtualFolderWebHandlerImplementation = new UnreadVirtualFolderWebHandlerImplementation();
                        unreadVirtualFolderWebHandlerImplementation.A00 = fbUserSession;
                        unreadVirtualFolderWebHandlerImplementation.A01 = c34443GSd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34438GRy.A09 = unreadVirtualFolderWebHandlerImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c34438GRy.A0E = obj;
                } catch (Exception e) {
                    c34438GRy.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c34438GRy.A0E != C1Y5.A03;
    }
}

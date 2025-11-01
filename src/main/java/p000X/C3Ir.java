package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedfoldersemptystate.ArchivedFolderEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistemptystate.ChannelListAdmodsEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageemptystate.managechannelemptystate.ManageChannelEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.folderemptystate.CommunitiesFolderEmptyStateImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ir */
/* loaded from: classes2.dex */
public final class C3Ir {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C4H2 A03;
    public InterfaceC875145m A04;
    public C61622qr A05;
    public ArchivedFolderEmptyStateImplementation A06;
    public ChannelListAdmodsEmptyStateImplementation A07;
    public ManageChannelEmptyStateImplementation A08;
    public CommunitiesFolderEmptyStateImplementation A09;
    public C1YE A0A;
    public Long A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0085 A[Catch: Exception -> 0x008a, all -> 0x0090, TryCatch #1 {Exception -> 0x008a, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:55:0x0034, B:57:0x0046, B:59:0x004c, B:61:0x0057, B:63:0x0068, B:65:0x0087, B:64:0x0085, B:50:0x0021, B:52:0x0029, B:53:0x002e), top: B:77:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C3Ir c3Ir) {
        boolean zBooleanValue;
        Object obj;
        ParcelableSecondaryData parcelableSecondaryData;
        CommunityExtraData communityExtraData;
        Boolean boolBZU;
        if (c3Ir.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c3Ir.A0A;
            c1ye.A02("messaging.communitymessaging.channellist.channellistemptystate.ChannelListAdmodsEmptyStateImplementation");
            try {
                try {
                    C4H2 c4h2 = c3Ir.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2ZO.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        C61622qr c61622qr = c3Ir.A05;
                        Context context = c3Ir.A00;
                        FbUserSession fbUserSession = c3Ir.A02;
                        C24750yX.A0H(c61622qr, 0, fbUserSession);
                        if (((EnumC28011By) c61622qr.A01) != EnumC28011By.A0E || (parcelableSecondaryData = (ParcelableSecondaryData) c61622qr.A00) == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null) {
                            obj = C1Y5.A03;
                            c3Ir.A0H = obj;
                        } else {
                            if (((C52712Wn) C1C7.A01(null, null, fbUserSession, 67855)).A00(0, communityExtraData.A00)) {
                                InterfaceC875145m interfaceC875145m = c3Ir.A04;
                                Long l = c3Ir.A0B;
                                C18O.A1L(context, 1, interfaceC875145m);
                                ChannelListAdmodsEmptyStateImplementation channelListAdmodsEmptyStateImplementation = new ChannelListAdmodsEmptyStateImplementation();
                                channelListAdmodsEmptyStateImplementation.A00 = context;
                                channelListAdmodsEmptyStateImplementation.A03 = c61622qr;
                                channelListAdmodsEmptyStateImplementation.A02 = interfaceC875145m;
                                channelListAdmodsEmptyStateImplementation.A04 = l;
                                channelListAdmodsEmptyStateImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c3Ir.A07 = channelListAdmodsEmptyStateImplementation;
                                obj = C1Y5.A02;
                            }
                            c3Ir.A0H = obj;
                        }
                    }
                } catch (Exception e) {
                    c3Ir.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c3Ir.A0H != C1Y5.A03;
    }
}

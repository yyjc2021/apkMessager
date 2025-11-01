package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.hoistedthreads.BroadcastFlowHoistedThreadsSectionLoader;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.FoI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33363FoI {
    public static BroadcastFlowHoistedThreadsSectionLoader A00(Context context, FbUserSession fbUserSession, EnumC32463FLf enumC32463FLf, InterfaceC36313HNo interfaceC36313HNo, InterfaceC36404HRe interfaceC36404HRe, GC2 gc2, ImmutableList.Builder builder, String str, Set set) {
        C24750yX.A0G(interfaceC36313HNo, 1);
        AbstractC22363AkO.A1V(interfaceC36404HRe, set, builder, gc2, context);
        C18O.A1Q(fbUserSession, 7, str);
        BroadcastFlowHoistedThreadsSectionLoader broadcastFlowHoistedThreadsSectionLoader = new BroadcastFlowHoistedThreadsSectionLoader();
        broadcastFlowHoistedThreadsSectionLoader.A03 = interfaceC36313HNo;
        broadcastFlowHoistedThreadsSectionLoader.A04 = interfaceC36404HRe;
        broadcastFlowHoistedThreadsSectionLoader.A08 = set;
        broadcastFlowHoistedThreadsSectionLoader.A06 = builder;
        broadcastFlowHoistedThreadsSectionLoader.A05 = gc2;
        broadcastFlowHoistedThreadsSectionLoader.A00 = context;
        broadcastFlowHoistedThreadsSectionLoader.A01 = fbUserSession;
        broadcastFlowHoistedThreadsSectionLoader.A02 = enumC32463FLf;
        broadcastFlowHoistedThreadsSectionLoader.A07 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return broadcastFlowHoistedThreadsSectionLoader;
    }
}

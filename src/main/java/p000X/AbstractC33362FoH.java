package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.FoH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33362FoH {
    public static BroadcastFlowBlendedSectionLoader A00(Context context, FbUserSession fbUserSession, InterfaceC36404HRe interfaceC36404HRe, GC2 gc2, ImmutableList.Builder builder, String str, Set set, boolean z) {
        AbstractC22363AkO.A1U(interfaceC36404HRe, fbUserSession, set, builder);
        AbstractC22361AkM.A0z(5, gc2, str, context);
        BroadcastFlowBlendedSectionLoader broadcastFlowBlendedSectionLoader = new BroadcastFlowBlendedSectionLoader();
        broadcastFlowBlendedSectionLoader.A06 = interfaceC36404HRe;
        broadcastFlowBlendedSectionLoader.A01 = fbUserSession;
        broadcastFlowBlendedSectionLoader.A0B = set;
        broadcastFlowBlendedSectionLoader.A09 = builder;
        broadcastFlowBlendedSectionLoader.A08 = gc2;
        broadcastFlowBlendedSectionLoader.A0C = z;
        broadcastFlowBlendedSectionLoader.A00 = context;
        broadcastFlowBlendedSectionLoader.A03 = (C31351Sk) C272118f.A01(68201);
        AbstractC272018e.A05(99337);
        broadcastFlowBlendedSectionLoader.A07 = C34269GFs.A00(context, fbUserSession, str);
        broadcastFlowBlendedSectionLoader.A0A = C18N.A1X(C1CO.A0A(fbUserSession), 36323002278956747L) ? null : context.getString(2132033663);
        broadcastFlowBlendedSectionLoader.A02 = C273518x.A00(99835);
        broadcastFlowBlendedSectionLoader.A04 = (C33931FyK) C272118f.A01(99316);
        broadcastFlowBlendedSectionLoader.A05 = (C32143Ezj) C272118f.A01(99348);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return broadcastFlowBlendedSectionLoader;
    }
}

package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Gyt */
/* loaded from: classes7.dex */
public final class C35695Gyt implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f1998$t;
    public final Object A00;

    public C35695Gyt(Object obj, int i) {
        this.f1998$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        InterfaceC36308HNj interfaceC36308HNj;
        switch (this.f1998$t) {
            case 0:
                F4O f4o = (F4O) this.A00;
                CallerContext callerContext = F4O.A14;
                if (f4o.A0I) {
                    return;
                }
                C273418w.A07(f4o.A0V).A06(new H9S(f4o));
                return;
            case 1:
                C32149Ezp.A00((C32149Ezp) this.A00);
                return;
            case 2:
                interfaceC36308HNj = (InterfaceC36308HNj) this.A00;
                break;
            case 3:
                C24750yX.A0G(fbSharedPreferences, 0);
                CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = (CommunityMessagingFolderSubheaderImplementation) this.A00;
                if (fbSharedPreferences.Ac7(communityMessagingFolderSubheaderImplementation.A09, false)) {
                    return;
                }
                C34491e2 c34491e2 = communityMessagingFolderSubheaderImplementation.A06.A00;
                C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, true);
                return;
            case 4:
                C32150Ezq c32150Ezq = (C32150Ezq) this.A00;
                c32150Ezq.A05(new C42271tO(c32150Ezq.A08(), "RED_WITH_TEXT"));
                return;
            case 5:
                ReqContext reqContextA04 = C03H.A04(EOA.__redex_internal_original_name, 0);
                EOA eoa = (EOA) this.A00;
                try {
                    eoa.setSummary(eoa.A00.A02() ? 2132030805 : 2132030803);
                    C33741Fuq c33741Fuq = eoa.A02;
                    if (c33741Fuq != null) {
                        c33741Fuq.A00.A1d();
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(reqContextA04, th);
                        throw th2;
                    }
                }
            default:
                interfaceC36308HNj = ((EWZ) this.A00).A0B;
                break;
        }
        interfaceC36308HNj.DJE();
    }
}

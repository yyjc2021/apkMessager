package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA1 {
    public final TE1 A00;

    public TA1(C0X0 c0x0, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, FbUserSession fbUserSession, C41681s6 c41681s6, C120855mo c120855mo, C22485AmP c22485AmP, BRW brw, C22711AqC c22711AqC, C22487AmR c22487AmR, EAE eae, C23916BQt c23916BQt, MigColorScheme migColorScheme, InterfaceC36356HPh interfaceC36356HPh, ImmutableList immutableList, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TE1 te1 = new TE1();
        te1.A05 = C1Y9.A02;
        te1.A00 = -1;
        te1.A0D = C1YE.A01;
        te1.A06 = c41681s6;
        te1.A0F = migColorScheme;
        te1.A0B = c22487AmR;
        te1.A0H = immutableList;
        te1.A0C = eae;
        te1.A0G = interfaceC36356HPh;
        te1.A0A = c22711AqC;
        te1.A09 = brw;
        te1.A08 = c22485AmP;
        te1.A07 = c120855mo;
        te1.A04 = fbUserSession;
        te1.A03 = mutableLiveData;
        te1.A02 = mutableLiveData2;
        te1.A0E = c23916BQt;
        te1.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = te1;
    }
}

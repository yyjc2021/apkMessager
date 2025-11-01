package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import java.util.ArrayList;

/* renamed from: X.Csz */
/* loaded from: classes6.dex */
public final class C27340Csz {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public InterfaceC880948m A05;
    public C0WC A06;

    public static final Object A00(C27340Csz c27340Csz, InterfaceC09350Kg interfaceC09350Kg) {
        C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(c27340Csz.A03);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (MsgrQuicksnapArchive msgrQuicksnapArchive : c27287Cs1.A01.values()) {
            AbstractC22358AkJ.A1W(msgrQuicksnapArchive.A05, msgrQuicksnapArchive, arrayListA0t, c27287Cs1.A02);
        }
        c27287Cs1.A00 = c27287Cs1.A01;
        Object objEmit = c27340Csz.A06.emit(C22559Ane.A00(arrayListA0t, 10), interfaceC09350Kg);
        return objEmit != C0AY.A02 ? C0Es.A00 : objEmit;
    }
}

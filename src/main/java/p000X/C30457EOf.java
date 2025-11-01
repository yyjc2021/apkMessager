package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30457EOf extends MediatorLiveData {
    public LiveData A00;
    public LiveData A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C32819Fcg A05;
    public LG8 A06;
    public C0K4 A07;
    public boolean A08;

    public static final void A00(FbUserSession fbUserSession, C30457EOf c30457EOf) {
        C31753Es0 c31753Es0;
        C26146CUb c26146CUb;
        C26146CUb c26146CUb2 = (C26146CUb) c30457EOf.A01.getValue();
        if (c26146CUb2 != null && C24750yX.areEqual(c26146CUb2.A04, "SUCCESS") && (!c30457EOf.A05.A08.A01.A1K() || ((c26146CUb = (C26146CUb) c30457EOf.A01.getValue()) != null && c26146CUb.A00 != null))) {
            ThreadSummary threadSummary = c26146CUb2.A00;
            User user = c26146CUb2.A01;
            ImmutableList immutableList = c26146CUb2.A03;
            C5TE c5te = (C5TE) C273418w.A0D(c30457EOf.A04);
            C32819Fcg c32819Fcg = c30457EOf.A05;
            Context context = c32819Fcg.A00;
            FbUserSession fbUserSession2 = c32819Fcg.A03;
            ThreadKey threadKey = c32819Fcg.A08.A01;
            C33901cz c33901cz = C33901cz.A01;
            Capabilities capabilitiesA01 = c5te.A01(context, fbUserSession2, threadKey, threadSummary, user, c33901cz);
            C31759Es8 c31759Es8 = C31759Es8.A02;
            LiveData liveData = c30457EOf.A00;
            C5O9 c5o9 = liveData != null ? (C5O9) liveData.getValue() : null;
            C31759Es8 c31759Es82 = new C31759Es8();
            c31759Es82.A00 = c5o9;
            c31759Es82.A01 = Capabilities.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C33901cz c33901cz2 = (C33901cz) c30457EOf.A06.getValue();
            if (c33901cz2 == null) {
                c33901cz2 = c33901cz;
            }
            C31753Es0 c31753Es02 = C31753Es0.A07;
            C24750yX.A0F(c33901cz2);
            AbstractC22360AkL.A1O(immutableList, capabilitiesA01);
            c31753Es0 = new C31753Es0();
            c31753Es0.A00 = threadSummary;
            c31753Es0.A01 = user;
            c31753Es0.A06 = immutableList;
            c31753Es0.A02 = capabilitiesA01;
            c31753Es0.A04 = c33901cz2;
            c31753Es0.A05 = c31759Es82;
            c31753Es0.A03 = capabilitiesA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22360AkL.A1B(c30457EOf.A03, fbUserSession);
            if (C18N.A1X(C1CO.A08(), 36319132513352656L) && C24750yX.areEqual(c30457EOf.getValue(), c31753Es0)) {
                return;
            }
        } else if (c30457EOf.getValue() == null) {
            return;
        } else {
            c31753Es0 = C31753Es0.A07;
        }
        c30457EOf.setValue(c31753Es0);
    }
}

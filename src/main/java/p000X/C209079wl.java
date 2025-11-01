package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209079wl {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;
    public final FbUserSession A04;

    public C209079wl(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66074);
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65781);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A00(C80113nm c80113nm, CallParticipant callParticipant) {
        boolean z;
        boolean z2;
        int i;
        boolean zA0V = C24750yX.A0V(callParticipant, c80113nm);
        if (AnonymousClass001.A1P(callParticipant.state, 7) && ((C8MN) C273418w.A0D(this.A02)).A06()) {
            C200919g4 c200919g4 = (C200919g4) C273418w.A0D(this.A01);
            String str = callParticipant.userId;
            C24750yX.A0B(str);
            z = true;
            if (!c200919g4.A00(str)) {
            }
        } else {
            z = false;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (C18N.A1X(C1CO.A03(), 72342857175868626L) && ((i = callParticipant.state) == 11 || i == 9)) {
            String strA0t = C18N.A0t(this.A03, 2132032318);
            C90W c90w = new C90W(21, callParticipant, this);
            CTY cty = new CTY();
            cty.A00 = strA0t;
            cty.A02 = zA0V;
            cty.A01 = c90w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(cty);
        }
        if (z) {
            ParticipantMediaState participantMediaState = callParticipant.mediaState;
            C24750yX.A0B(participantMediaState);
            boolean z3 = !AbstractC185628o9.A00(participantMediaState);
            String strA0t2 = C18N.A0t(this.A03, 2132032329);
            C22431AlV c22431AlV = new C22431AlV(15, callParticipant, this, z3);
            CTY cty2 = new CTY();
            cty2.A00 = strA0t2;
            cty2.A02 = !z3;
            cty2.A01 = c22431AlV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(cty2);
        }
        Object objA00 = AbstractC165607oQ.A0u(c80113nm).A00(C189528wK.class);
        if (objA00 == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zContains = ((C189528wK) objA00).A02.contains(callParticipant.userId);
        String strA0t3 = C18N.A0t(this.A03, zContains ? 2132023847 : 2132023846);
        if (!zContains) {
            ParticipantMediaState participantMediaState2 = callParticipant.mediaState;
            C24750yX.A0B(participantMediaState2);
            z2 = AbstractC185628o9.A01(participantMediaState2);
        }
        C22431AlV c22431AlV2 = new C22431AlV(16, callParticipant, c80113nm, zContains);
        CTY cty3 = new CTY();
        cty3.A00 = strA0t3;
        cty3.A02 = z2;
        cty3.A01 = c22431AlV2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(cty3);
        return arrayListA0t;
    }
}

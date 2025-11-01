package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class F0g extends EDI {
    public C1Ae A00;
    public C135286Vy A01;
    public FRXParams A02;
    public C32881Fdv A03;
    public C34122G7y A04;
    public ThreadSummary A05;
    public String A06;
    public String A07;
    public ArrayList A08;

    public static final void A00(FbUserSession fbUserSession, F0g f0g, boolean z) {
        FRXParams fRXParams = f0g.A02;
        if (fRXParams == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadSummary threadSummary = f0g.A05;
        C32881Fdv c32881Fdv = f0g.A03;
        ThreadKey threadKey = fRXParams.A04;
        String str = f0g.A07;
        ArrayList arrayList = f0g.A08;
        if (str == null || threadKey == null || c32881Fdv == null || threadSummary == null || arrayList == null) {
            return;
        }
        MessagesCollection messagesCollectionA00 = c32881Fdv.A00();
        ImmutableList immutableList = c32881Fdv.A00.A01;
        C24750yX.A0C(immutableList);
        if (((EDI) f0g).A00 != null) {
            ((ReviewSelectedMessagesFragment) f0g.A04()).A1T(messagesCollectionA00, threadSummary, true);
        }
        C35160Gla c35160Gla = new C35160Gla(f0g, messagesCollectionA00, threadSummary);
        InterfaceC76673fl interfaceC76673fl = f0g.A00.A00.A00;
        HTL htl = (HTL) AbstractC272018e.A09(interfaceC76673fl, 592);
        Context contextA09 = ECI.A09(interfaceC76673fl);
        UserKey userKey = fRXParams.A08;
        GIU.A01(fbUserSession, c35160Gla, htl.A0W(contextA09, fRXParams, userKey != null ? userKey.f3830id : null), threadKey, C18N.A0d(arrayList), str, GIU.A00(immutableList));
        if (z) {
            return;
        }
        C135286Vy c135286Vy = f0g.A01;
        ThreadKey threadKey2 = fRXParams.A04;
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        C24750yX.A0C(enumC113335Tj);
        String str2 = f0g.A06;
        int size = messagesCollectionA00.A01.size();
        EnumC113315Th enumC113315Th = fRXParams.A09;
        C24750yX.A0C(enumC113315Th);
        c135286Vy.A09(fbUserSession, enumC113335Tj, threadKey2, enumC113315Th, str2, size);
    }

    public void A06(FbUserSession fbUserSession) {
        if (super.A00 != null) {
            AbstractC22352AkD.A1Q(A04());
        }
        FRXParams fRXParams = this.A02;
        if (fRXParams != null) {
            C135286Vy c135286Vy = this.A01;
            ThreadKey threadKey = fRXParams.A04;
            EnumC113335Tj enumC113335Tj = fRXParams.A00;
            C24750yX.A0C(enumC113335Tj);
            String str = this.A06;
            EnumC113315Th enumC113315Th = fRXParams.A09;
            C24750yX.A0C(enumC113315Th);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_preview_report_closed");
            if (!c62112rgA0A.isSampled() || threadKey == null) {
                return;
            }
            C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
            AbstractC34432GRn.A03(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
            C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th, str);
        }
    }
}

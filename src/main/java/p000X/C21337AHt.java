package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.audio.event.RequestCancelRecording;
import com.facebook.xapp.messaging.composer.edit.event.SetMessageEditEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AHt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21337AHt implements InterfaceC22127AgD {
    public FbUserSession A00;
    public C4H5 A01;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        C186288pk c186288pkA0U;
        CharSequence charSequence;
        C5W2 c5w2;
        CharSequence charSequence2;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        C4H5 c4h5 = this.A01;
        AbstractC165607oQ.A1U(C9ZB.A0S, c4h5, interfaceC164647mXA0f);
        C1298569k c1298569k = C1298569k.A00;
        C186288pk c186288pkA0U2 = AbstractC165607oQ.A0U(interfaceC164647mXA0f, c1298569k);
        if (c186288pkA0U2 == null || (charSequence2 = (CharSequence) c186288pkA0U2.A00) == null) {
            z = true;
        } else {
            z = false;
            if (charSequence2.length() == 0) {
            }
        }
        if ((interfaceC164647mXA0f instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mXA0f) != null) {
            charSequence = c5w2.A03;
        } else if (z || (c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mXA0f, c1298569k)) == null || (charSequence = (CharSequence) c186288pkA0U.A00) == null) {
            return;
        }
        if (charSequence.length() != 0) {
            c4h5.ARf(RequestCancelRecording.A03);
            c4h5.ARf(ClearMessageReplySummaryEvent.A03);
            String string = charSequence.toString();
            C24750yX.A0G(string, 1);
            SetMessageEditEvent setMessageEditEvent = new SetMessageEditEvent();
            setMessageEditEvent.A00 = interfaceC164647mXA0f;
            setMessageEditEvent.A01 = string;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(setMessageEditEvent);
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}

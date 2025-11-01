package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140376hY extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0C;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C26767CjE A03;
    public ThreadKey A04;
    public InterfaceC161587hM A05;
    public AnonymousClass289 A06;
    public C0K4 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0C = new AnonymousClass289(InterfaceC161587hM.class, "HighlightsSettingDataSource");
    }

    public static final void A00(C140376hY c140376hY, InterfaceC161587hM interfaceC161587hM) {
        if (interfaceC161587hM != null) {
            C140226hG c140226hG = (C140226hG) C273418w.A0D(c140376hY.A02);
            long j = c140376hY.A04.A04;
            C187738sR c187738sR = new C187738sR(interfaceC161587hM, c140376hY, 1);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140226hG.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187738sR);
            if (interfaceExecutorC879147rARm.CtE(new Rz1(c140226hG, mailboxFutureImplA06, 10, j))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A06;
    }
}

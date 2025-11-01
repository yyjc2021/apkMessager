package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.EzT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32129EzT extends AbstractC32132EzW {
    public C118805ie A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C112715Pz A06;
    public final String A07;
    public final Map A08;
    public final C1737989p A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32129EzT(Context context, FbUserSession fbUserSession, C1737989p c1737989p, String str) {
        super(c1737989p, str, ((FbUserSessionImpl) fbUserSession).A02);
        C24750yX.A0J(fbUserSession, context);
        this.A07 = str;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A09 = c1737989p;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 99126);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 65708);
        this.A06 = AbstractC22359AkK.A0r(fbUserSession);
        this.A03 = AbstractC93734aB.A0d();
        this.A08 = C18N.A10();
    }

    public static final void A00(InterfaceC36417HRx interfaceC36417HRx, C32129EzT c32129EzT, C31057EgM c31057EgM) {
        String strA0t;
        String strA0c;
        String strA0t2 = c31057EgM.A0t(1379332622);
        if (strA0t2 == null || (strA0t = c31057EgM.A0t(-1418507264)) == null) {
            return;
        }
        long jA07 = 1000 * ECF.A07(c31057EgM, 709285912);
        String strA0t3 = c31057EgM.A0t(1661853540);
        if (strA0t3 == null || (strA0c = AnonymousClass001.A0c(strA0t3, c32129EzT.A08)) == null) {
            return;
        }
        ((C56585SIz) C273418w.A0D(c32129EzT.A04)).A00(strA0t, strA0c).addResultCallback(new C35647Gww(interfaceC36417HRx, c32129EzT, strA0t2, 0, jA07));
    }

    public static final void A01(C32129EzT c32129EzT, String str, String str2, long j) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        Double dA0j = AbstractC18190lo.A0j(C18N.A0w(listA0w, 0));
        Double dA0j2 = AbstractC18190lo.A0j(C18N.A0w(listA0w, 1));
        TDX tdx = new TDX();
        tdx.A00 = j;
        tdx.A01 = new Location(AnonymousClass001.A0x(), dA0j != null ? dA0j.doubleValue() : 0.0d, dA0j2 != null ? dA0j2.doubleValue() : 0.0d, -1, -1L);
        tdx.A04 = str2;
        C2N6.A07(str2, "userId");
        c32129EzT.A09.DJp(new C34584Gbv(c32129EzT, 1), new LiveLocationSharer(tdx), ((EUE) c32129EzT).A00);
    }

    public static final void A02(C32129EzT c32129EzT, Function0 function0) {
        c32129EzT.A08.clear();
        long jA00 = C273418w.A00(c32129EzT.A03);
        ThreadKey threadKeyA01 = C8A2.A01(c32129EzT.A07);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c32129EzT.A05);
        EDK edkA01 = EDK.A01(function0, c32129EzT, 25);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edkA01);
        if (interfaceExecutorC879147rARm.CtE(new C59011Tgi(4, threadKeyA01.A0x(), jA00 - 3600000, mailboxFeatureA0Z, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.EGB
    public /* bridge */ /* synthetic */ void A06(HRT hrt) {
        C118805ie c118805ie = this.A00;
        if (c118805ie != null) {
            c118805ie.A00();
            this.A00 = null;
        }
    }

    @Override // p000X.AbstractC32132EzW
    public void A07(InterfaceC36417HRx interfaceC36417HRx) {
        C24750yX.A0G(interfaceC36417HRx, 0);
        super.A07(interfaceC36417HRx);
        A02(this, HJQ.A00);
        String str = this.A07;
        ThreadKey threadKeyA01 = C8A2.A01(str);
        SettableFuture settableFutureA0f = C18N.A0f();
        C112715Pz c112715Pz = this.A06;
        c112715Pz.A00(new ECr(settableFutureA0f, 37), threadKeyA01.A0x());
        EDM edmA00 = EDM.A00(this, 25);
        C4aJ c4aJ = C4aJ.A00;
        C1E6.A0E(edmA00, settableFutureA0f, c4aJ);
        if (this.A00 == null) {
            ThreadKey threadKeyA012 = C8A2.A01(str);
            SettableFuture settableFutureA0f2 = C18N.A0f();
            c112715Pz.A00(new ECr(settableFutureA0f2, 37), threadKeyA012.A0x());
            ED8.A03(settableFutureA0f2, this, interfaceC36417HRx, c4aJ, 26);
        }
    }
}

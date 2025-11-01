package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7ys */
/* loaded from: classes5.dex */
public final class C171167ys extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0G;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final ThreadKey A0B;
    public final InterfaceC22035AeX A0C;
    public final InterfaceC162937jd A0D;
    public final String A0E;
    public final AnonymousClass289 A0F;
    public final C273418w A04 = C273518x.A00(68484);
    public final C273418w A08 = AbstractC165607oQ.A0N();
    public final C273418w A09 = C273518x.A00(65894);
    public final C273418w A0A = AbstractC165607oQ.A0K();

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0G = new AnonymousClass289(InterfaceC161587hM.class, "SecretConversationOpenThreadBannerDataSource");
    }

    public C171167ys(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = context;
        this.A0B = threadKey;
        this.A01 = fbUserSession;
        this.A05 = C273318u.A01(context, 67786);
        this.A03 = C273318u.A01(context, 66203);
        this.A07 = C273318u.A01(context, 66826);
        C273418w c273418wA00 = C273518x.A00(16709);
        this.A02 = c273418wA00;
        this.A06 = AbstractC165607oQ.A0M();
        this.A0C = new AIH(this, 1);
        this.A0D = new AIK(this, 1);
        this.A0F = A0G;
        String strA01 = AbstractC65092x8.A01(context, (C45661za) C273418w.A0D(c273418wA00));
        C24750yX.A0C(strA01);
        this.A0E = strA01;
    }

    public static final C28061Ce A00(C171167ys c171167ys) {
        C28061Ce c28061Ce = C64I.A03;
        String strA03 = C24750yX.A03(c171167ys.A0B);
        C28061Ce c28061CeA06 = C64I.A03.A06("/v2/");
        String strEncode = Uri.encode(strA03);
        C24750yX.A0C(strEncode);
        return c28061CeA06.A06(strEncode);
    }

    public static final boolean A01(ThreadSummary threadSummary) {
        Capabilities capabilities;
        if (!threadSummary.A2M && !threadSummary.A2L) {
            ThreadKey threadKey = threadSummary.A0i;
            if (!threadKey.A19() && !threadKey.A1C() && (capabilities = threadSummary.A13) != null && capabilities.A00(260)) {
                return true;
            }
        }
        return false;
    }

    public final void A0C() {
        C139736gO c139736gO = (C139736gO) C273418w.A0D(this.A05);
        ThreadKey threadKey = this.A0B;
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
            if (C0JZ.A00(c56332fOA04)) {
                AbstractC165637oT.A17(c56332fOA04, threadKey, "secret_conversation_open_thread_banner_dismissed_event");
                c56332fOA04.A0C(TraceFieldType.TransportType, strA00);
                c56332fOA04.A0C("thread_type", threadKey.A06.toString());
                c56332fOA04.Beo();
            }
        }
    }

    public final void A0D() {
        C0M4 c0m4 = this.A04.A00;
        ((C64I) c0m4.get()).A01(A00(this), ((C64I) c0m4.get()).A00(A00(this)) + 1);
        C139736gO c139736gO = (C139736gO) C273418w.A0D(this.A05);
        ThreadKey threadKey = this.A0B;
        String strA00 = AbstractC139746gP.A00(threadKey);
        if (strA00 != null) {
            C56332fO c56332fOA04 = C56332fO.A04(C139736gO.A00(c139736gO));
            if (C0JZ.A00(c56332fOA04)) {
                AbstractC165637oT.A17(c56332fOA04, threadKey, "secret_conversation_pre_cutover_thread_banner_impression_event");
                c56332fOA04.A0C(TraceFieldType.TransportType, strA00);
                c56332fOA04.A0C("thread_type", threadKey.A06.toString());
                c56332fOA04.Beo();
            }
        }
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i == 1 || ((C64I) C273418w.A0D(this.A04)).A00(A00(this)) >= 1) {
            return;
        }
        C273418w.A0E(this.A0A).execute(new AQU(this));
    }
}

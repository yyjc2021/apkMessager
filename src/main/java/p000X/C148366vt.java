package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.LoggingOption;

/* renamed from: X.6vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148366vt implements InterfaceC164347m0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C113775Vj A04;
    public final InterfaceC36410HRk A05;
    public final Context A06;
    public final FbUserSession A07;

    public C148366vt(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC36410HRk interfaceC36410HRk) {
        C24750yX.A0G(c113775Vj, 3);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A04 = c113775Vj;
        this.A05 = interfaceC36410HRk;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A03 = C273518x.A00(32774);
        this.A02 = C273518x.A00(68564);
        this.A00 = C273318u.A01(context, 68563);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkFileAttachmentMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C39289IlN;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        long jA00;
        Long lA0g;
        C24750yX.A0G(threadKey, 0);
        C18P.A1J(interfaceC164647mX, fbUserSession);
        C39289IlN c39289IlN = (C39289IlN) interfaceC164647mX;
        String str3 = c39289IlN.A0A;
        if (str3 == null || (lA0g = AbstractC18180ln.A0g(str3)) == null) {
            C273418w.A0G(this.A03);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        String str4 = c39289IlN.A09;
        if (str4 != null) {
            this.A04.A02(this.A06, threadKey, Long.valueOf(jA00), str4, false);
        }
        int iHashCode = String.valueOf(jA00).hashCode();
        InterfaceC36410HRk interfaceC36410HRk = this.A05;
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
        }
        C273418w.A0G(this.A00);
        LoggingOption loggingOptionA01 = C112735Qb.A01(c51r != null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(this.A04.A00(threadKey, false)), Long.valueOf(jA00), ((AbstractC187088rA) interfaceC164647mX).A09, str2, str);
        C877146l c877146l = (C877146l) C273418w.A0D(this.A01);
        String strA00 = C112785Qg.A00(this.A02, threadKey);
        String str5 = c39289IlN.A02;
        String path = c39289IlN.A00.getPath();
        String str6 = c39289IlN.A03;
        if (str6 == null) {
            str6 = "";
        }
        c877146l.A0R(loggingOptionA01, null, C18O.A0c(((FbUserSessionImpl) fbUserSession).A02), strA00, "", str5, path, str6).A00(new C95S(iHashCode, 1, this));
    }
}

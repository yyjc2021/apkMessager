package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$drawable.C01903;
import com.facebookpay.logging.LoggingContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dx7 */
/* loaded from: classes6.dex */
public final class C29714Dx7 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1532$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29714Dx7(int i, long j, Object obj, Object obj2) {
        super(1);
        this.f1532$t = i;
        this.A00 = j;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0202 A[PHI: r12
      0x0202: PHI (r12v6 java.lang.Object) = (r12v15 java.lang.Object), (r12v16 java.lang.Object), (r12v17 java.lang.Object) binds: [B:98:0x01d6, B:90:0x0139, B:92:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context;
        FragmentActivity fragmentActivityRequireActivity;
        C39671Isz c39671Isz;
        int i;
        Object bvg;
        Object next;
        Object obj2 = obj;
        Object obj3 = obj2;
        switch (this.f1532$t) {
            case 0:
                Map mapA0y = AbstractC22355AkG.A0y(obj2);
                mapA0y.put("event", "InvalidSizeConstraints");
                mapA0y.put("originalConstraints", String.valueOf(((C42500K9y) this.A02).A0S));
                mapA0y.put("newConstraints", C49502Gb.A04(this.A00));
                mapA0y.put("component", String.valueOf(((C1GB) this.A01).getSimpleName()));
                return C0Es.A00;
            case 1:
                InteropAppRepository interopAppRepository = (InteropAppRepository) this.A01;
                long j = this.A00;
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                C24750yX.A0G(interopAppRepository, 1);
                C23142Axt c23142Axt = new C23142Axt();
                c23142Axt.A03 = interopAppRepository;
                c23142Axt.A00 = j;
                c23142Axt.A04 = threadSummary;
                if (threadSummary != null) {
                    BR7 br7 = null;
                    if (threadSummary.A0i.A1N()) {
                        Iterator<E> it = threadSummary.A1B.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((ThreadParticipant) next).A05.A0M != null) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        ThreadParticipant threadParticipant = (ThreadParticipant) next;
                        if (threadParticipant != null) {
                            ParticipantInfo participantInfo = threadParticipant.A05;
                            int i2 = participantInfo.A02;
                            String str = participantInfo.A0M;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = participantInfo.A0L;
                            br7 = new BR7(str, str2 != null ? str2 : "", i2, true);
                        }
                    }
                    bvg = new BVG(br7, C18N.A0c());
                } else {
                    bvg = C23142Axt.A0A;
                }
                C0VW c0vwA00 = AbstractC07270Ab.A00(bvg);
                c23142Axt.A07 = c0vwA00;
                c23142Axt.A09 = AbstractC22352AkD.A0z(c0vwA00);
                C0VW c0vwA002 = AbstractC07270Ab.A00(C28092DLm.A00);
                c23142Axt.A06 = c0vwA002;
                c23142Axt.A08 = AbstractC22352AkD.A0z(c0vwA002);
                c23142Axt.A02 = AbstractC22354AkF.A0B();
                c23142Axt.A01 = C273518x.A00(68564);
                c23142Axt.A05 = AnonymousClass001.A0t();
                C29054DmG.A04(c23142Axt, null, ViewModelKt.getViewModelScope(c23142Axt), 28);
                C29054DmG.A04(c23142Axt, null, ViewModelKt.getViewModelScope(c23142Axt), 29);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23142Axt;
            case 2:
                C27794D4n c27794D4n = C27765D3a.A0A;
                long j2 = this.A00;
                C51S c51s = (C51S) AbstractC165617oR.A0o(this.A02);
                Function1 function1 = (Function1) this.A01;
                C18P.A1J(c51s, function1);
                Object objA02 = obj2;
                if (obj == null) {
                    objA02 = c51s.A02(j2);
                }
                function1.invoke(objA02);
                return C0Es.A00;
            case 3:
                if (obj == null) {
                    ThreadKey threadKeyA02 = ((C51S) AbstractC165617oR.A0o(this.A02)).A02(this.A00);
                    obj3 = threadKeyA02;
                    if (threadKeyA02 != null) {
                        AbstractC22352AkD.A1V(this.A01, obj3);
                    }
                }
                return C0Es.A00;
            case 4:
                String str3 = (String) obj2;
                C24750yX.A0G(str3, 0);
                context = (Context) this.A01;
                DWQ dwq = (DWQ) this.A02;
                fragmentActivityRequireActivity = dwq.A01.requireActivity();
                FbUserSession fbUserSession = dwq.A00;
                String strValueOf = String.valueOf(this.A00);
                boolean zA16 = dwq.A02.A16();
                i = 1;
                c39671Isz = new C39671Isz(fbUserSession, null, new C40982JaC(CKR.A02, new C41779JnP(0.0f, 1983, true, false), strValueOf, null, null, str3, null, 257403, false, zA16));
                AbstractC26618Cgi.A00(context, fragmentActivityRequireActivity, new C28555Dcj(i), c39671Isz);
                return C0Es.A00;
            case 5:
                String str4 = (String) obj2;
                C24750yX.A0G(str4, 0);
                context = (Context) this.A01;
                AnonymousClass849 anonymousClass849 = (AnonymousClass849) this.A02;
                fragmentActivityRequireActivity = anonymousClass849.A01.requireActivity();
                c39671Isz = new C39671Isz(anonymousClass849.A00, null, new C40982JaC(CKR.A0A, new C41779JnP(0.0f, 1983, true, false), String.valueOf(this.A00), null, null, str4, null, 519547, false, false));
                i = 2;
                AbstractC26618Cgi.A00(context, fragmentActivityRequireActivity, new C28555Dcj(i), c39671Isz);
                return C0Es.A00;
            case 6:
                BTN btn = (BTN) obj2;
                C24750yX.A0G(btn, 0);
                boolean z = btn.A01;
                obj3 = btn;
                if (z) {
                    AEH aeh = (AEH) this.A02;
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(aeh.A01);
                    long j3 = this.A00;
                    AF0 af0 = new AF0(2, j3, this.A01, aeh);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, af0);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C28276DSw(29, j3, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                }
                return C0Es.A00;
            case 7:
            case 8:
            case 9:
            default:
                C56332fO c56332fO = (C56332fO) obj2;
                B2H b2h = new B2H();
                b2h.A06("product_id", Long.valueOf(((LoggingContext) this.A02).A00));
                b2h.A06("paypal_billing_agreement_id", Long.valueOf(this.A00));
                c56332fO.A09(b2h, "event_payload");
                Map map = (Map) this.A01;
                if (map != null) {
                    c56332fO.A0G(map);
                }
                return c56332fO;
            case 10:
                C24750yX.A0G(obj2, 0);
                C479229a c479229a = (C479229a) this.A01;
                long j4 = this.A00;
                C38502INv c38502INv = (C38502INv) this.A02;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V, C01903.meta_ai_long_press_tooltip_arrow);
                C29Y c29y = C29X.A02;
                long jA05 = AbstractC22356AkH.A05();
                Integer num = C0RG.A00;
                AbstractC22363AkO.A0w(drawableA07, c2h4A0V.A00, c2h4A0V, AbstractC22362AkN.A0Y(AbstractC165637oT.A0J(C61682qx.A00(null, num, 0, jA05), 7.0d, 0), AbstractC22354AkF.A0o(0, j4), 0, C2H6.A03(AbstractC22356AkH.A07(), -1)), 0);
                String str5 = c38502INv.A02;
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2R;
                EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
                C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, jA05), 0, AbstractC165627oS.A0G()), num, AbstractC165607oQ.A0f(AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A41, null)), 2), C0RG.A0N, 2, true);
                int iA05 = AbstractC165637oT.A05(c2h4A0V, 16.0d);
                return AbstractC165617oR.A0H(new IQY(null, C61692qy.A01(c29xA0R, C0RG.A05, new C37262Hm3(iA05, iA05, iA05, iA05), 2), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str5, null, null, null, 0, 0, false), c41681s6, c2h4A0V);
        }
    }
}

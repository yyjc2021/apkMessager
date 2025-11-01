package p000X;

import com.facebook.messaging.msys.thread.aibot.threadsurfing.contextmenu.AiBotThreadSurfingContextMenuFragment;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AuB */
/* loaded from: classes6.dex */
public final class C22939AuB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1028$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22939AuB(AbstractC65232xP abstractC65232xP, String str, String str2, int i) {
        super(0);
        this.f1028$t = i;
        this.A00 = abstractC65232xP;
        if (7 - i != 0) {
            this.A02 = str;
            this.A01 = str2;
        } else {
            this.A01 = str;
            this.A02 = str2;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        UserFlowLogger userFlowLoggerA0O;
        long j;
        switch (this.f1028$t) {
            case 0:
                C47901MqB c47901MqB = ((C45170LUm) this.A00).A00;
                String str = this.A02;
                String str2 = this.A01;
                C24750yX.A0I(str, str2);
                C47901MqB.A00(c47901MqB);
                C62112rg c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_fetch_paypallogin_success");
                if (c62112rgA0A.isSampled()) {
                    B2J b2j = new B2J();
                    Long lA0g = AbstractC18180ln.A0g(str2);
                    if (lA0g != null) {
                        b2j.A06("ad_id", lA0g);
                    }
                    b2j.A07(AnonymousClass000.A00(131), str);
                    AbstractC93734aB.A1L(c62112rgA0A, c47901MqB.A01);
                    AbstractC22363AkO.A15(EnumC56835SXy.A0M, b2j, c62112rgA0A);
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case 1:
                C137756cn c137756cn = (C137756cn) this.A00;
                String strA0N = AbstractC10760Rg.A0N(this.A01, '@');
                Integer num = C0RG.A0j;
                String str3 = this.A02;
                C137606cY c137606cY = c137756cn.A01;
                String str4 = c137606cY.A06.A01().A00;
                Preconditions.checkNotNull(str4);
                int iA0D = c137606cY.A0D(str4);
                boolean zA0H = c137606cY.A0H(num, strA0N, ConstantsKt.CAMERA_ID_FRONT, iA0D, c137606cY.A0C(iA0D, strA0N, str3, str4));
                String strA0N2 = AbstractC10760Rg.A0N(str3, '/');
                Integer num2 = C0RG.A0u;
                if (zA0H) {
                    int selectionStart = c137606cY.A06.A02.getSelectionStart();
                    c137606cY.A0F(strA0N2, ConstantsKt.CAMERA_ID_FRONT, selectionStart, selectionStart, num2);
                } else {
                    c137756cn.A02(strA0N2, num2);
                }
                ((C136726b0) c137606cY.A08).A00.A1h();
                break;
            case 2:
                C1T0 c1t0 = (C1T0) this.A00;
                C1T0.A00(c1t0).markerPoint(729359070, AbstractC10760Rg.A0i("connection_", "_end", c1t0.A00));
                if (c1t0.A00 == 1) {
                    C1T0.A00(c1t0).markerAnnotate(729359070, "first_disconnect_reason", this.A02);
                    C1T0.A00(c1t0).markerAnnotate(729359070, "first_connect_failed_reason", this.A01);
                    break;
                }
                break;
            case 3:
                AbstractC63262tc abstractC63262tc = (AbstractC63262tc) this.A00;
                if (!abstractC63262tc.A04.isMarkerOn(729361873, 3)) {
                    AbstractC63262tc.A00(abstractC63262tc, this.A01, this.A02, 3);
                    break;
                }
                break;
            case 4:
                AiBotThreadSurfingContextMenuFragment aiBotThreadSurfingContextMenuFragment = (AiBotThreadSurfingContextMenuFragment) this.A00;
                String str5 = this.A02;
                String str6 = this.A01;
                C26949CmD c26949CmD = aiBotThreadSurfingContextMenuFragment.A00;
                if (c26949CmD != null) {
                    C24750yX.A0G(str5, 0);
                    C137236bs c137236bs = c26949CmD.A00;
                    C113905Vz c113905Vz = new C113905Vz();
                    c113905Vz.A02 = str5;
                    AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz, C0RG.A0Y, str6);
                    AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A0B), null));
                }
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(aiBotThreadSurfingContextMenuFragment.A03);
                Object value = aiBotThreadSurfingContextMenuFragment.A05.getValue();
                String string = aiBotThreadSurfingContextMenuFragment.requireArguments().getString("AiBotThreadSurfingContextMenuFragment.arg_thread_id");
                Integer numA0h = AbstractC22356AkH.A0h(aiBotThreadSurfingContextMenuFragment.requireArguments(), "AiBotThreadSurfingContextMenuFragment.arg_entity_index");
                String string2 = aiBotThreadSurfingContextMenuFragment.requireArguments().getString("AiBotThreadSurfingContextMenuFragment.arg_entity_name");
                Boolean boolA0K = AnonymousClass001.A0K();
                String string3 = aiBotThreadSurfingContextMenuFragment.requireArguments().getString("AiBotThreadSurfingContextMenuFragment.arg_bot_response_id");
                C24750yX.A0G(value, 0);
                C2J8.A04(null, null, EnumC77263iL.A01, null, C2J8.A01(boolA0K, numA0h, string2, str5), c2j8A0d, null, "contextual_menu", null, null, string, string3, null, null, 0, 8, Integer.MIN_VALUE);
                aiBotThreadSurfingContextMenuFragment.A0z();
                break;
            case 5:
                C1XT c1xtA00 = SecureMessageOverWAPushNotificationHandlerImplementation.A00((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00);
                String str7 = this.A01;
                String str8 = this.A02;
                C1XD c1xd = c1xtA00.A00.A06;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C59114TiR(c1xd, mailboxFutureImplA04, str7, str8, 0));
                break;
            case 6:
                C27760D2v c27760D2v = (C27760D2v) this.A00;
                userFlowLoggerA0O = AbstractC93744aC.A0O(c27760D2v.A01);
                j = c27760D2v.A00;
                userFlowLoggerA0O.flowMarkPoint(j, this.A02, this.A01);
                break;
            case 7:
                AbstractC65232xP abstractC65232xP = (AbstractC65232xP) this.A00;
                abstractC65232xP.A01.flowAnnotate(abstractC65232xP.A00, this.A01, this.A02);
                break;
            case 8:
                AbstractC65232xP abstractC65232xP2 = (AbstractC65232xP) this.A00;
                abstractC65232xP2.A01.flowEndFail(abstractC65232xP2.A00, this.A02, this.A01);
                abstractC65232xP2.A00 = 0L;
                break;
            default:
                AbstractC65232xP abstractC65232xP3 = (AbstractC65232xP) this.A00;
                userFlowLoggerA0O = abstractC65232xP3.A01;
                j = abstractC65232xP3.A00;
                userFlowLoggerA0O.flowMarkPoint(j, this.A02, this.A01);
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22939AuB(Object obj, String str, String str2, int i) {
        super(0);
        this.f1028$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }
}

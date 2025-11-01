package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rY */
/* loaded from: classes5.dex */
public final class C187308rY extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f488$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C187308rY(Object obj, int i) {
        Class cls;
        String strA00;
        int i2;
        int i3;
        String strA002;
        this.f488$t = i;
        switch (i) {
            case 0:
                cls = C74Q.class;
                strA00 = "insertThreadSession(J)V";
                i2 = 0;
                i3 = 1;
                strA002 = "insertThreadSession";
                break;
            case 1:
                cls = C74Q.class;
                strA00 = "threadSessionDeactivate(J)V";
                i2 = 0;
                i3 = 1;
                strA002 = "threadSessionDeactivate";
                break;
            case 2:
                cls = C74Q.class;
                strA00 = "criticalPathAwareSubmitWithDedupOption(J)V";
                i2 = 0;
                i3 = 1;
                strA002 = "criticalPathAwareSubmitWithDedupOption";
                break;
            case 3:
                cls = C176128Kb.class;
                strA00 = "getRoundedCornerRadius(I)I";
                i2 = 0;
                i3 = 1;
                strA002 = "getRoundedCornerRadius";
                break;
            case 4:
                cls = C8SP.class;
                strA00 = "onCallRemovedImpl(Lcom/facebook/rsys/callmanager/gen/Call;)V";
                i2 = 0;
                i3 = 1;
                strA002 = "onCallRemovedImpl";
                break;
            case 5:
                cls = MsgrCallControlsView.class;
                strA00 = "onButtonLongPressedInternal(Landroid/view/View;)Z";
                i2 = 0;
                i3 = 1;
                strA002 = "onButtonLongPressedInternal";
                break;
            case 6:
                cls = S3V.class;
                strA00 = AbstractC56223RyW.A00(4);
                i2 = 0;
                i3 = 1;
                strA002 = AbstractC36434HSp.A00(8);
                break;
            case 7:
                cls = S3S.class;
                strA00 = AbstractC56223RyW.A00(4);
                i2 = 0;
                i3 = 1;
                strA002 = AbstractC36434HSp.A00(8);
                break;
            case 8:
                cls = C78M.class;
                strA00 = "enableAiLookupRender(Lcom/facebook/xapp/messaging/threadview/renderer/config/builder/impl/SurfaceRenderingConfigBuilder;Lcom/facebook/xapp/messaging/capability/vector/Capabilities;)Z";
                i3 = 1;
                strA002 = "enableAiLookupRender";
                i2 = i3;
                break;
            default:
                cls = C78M.class;
                strA00 = "enableAiTaskRender(Lcom/facebook/xapp/messaging/threadview/renderer/config/builder/impl/SurfaceRenderingConfigBuilder;Lcom/facebook/xapp/messaging/capability/vector/Capabilities;)Z";
                i3 = 1;
                strA002 = "enableAiTaskRender";
                i2 = i3;
                break;
        }
        super(i3, obj, cls, strA002, strA00, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA01;
        boolean z;
        switch (this.f488$t) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                C74Q c74q = (C74Q) this.receiver;
                String string = AbstractC066106z.A00().toString();
                C24750yX.A0C(string);
                c74q.A00 = string;
                ((C37781kC) c74q.A04.A00.get()).A0O(C78Q.A00, string, jLongValue);
                return C0Es.A00;
            case 1:
                long jLongValue2 = ((Number) obj).longValue();
                C74Q c74q2 = (C74Q) this.receiver;
                MailboxFeature mailboxFeature = (MailboxFeature) c74q2.A04.A00.get();
                String str = c74q2.A00;
                C1720981n c1720981n = new MailboxCallback() { // from class: X.81n
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                    }
                };
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                int iA00 = AbstractC1070851f.A00("runTamClientThreadSessionDeactivate", "direct_db_procedures");
                c1070751e.A00 = iA00;
                c1070751e.D4A(c1720981n);
                boolean zCtE = interfaceExecutorC879147rARm.CtE(new C56317S0l(c1070751e, mailboxFeature, str, iA00, 2, jLongValue2));
                if (!zCtE) {
                    c1070751e.cancel(false);
                }
                AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                return C0Es.A00;
            case 2:
                final long jLongValue3 = ((Number) obj).longValue();
                final C74Q c74q3 = (C74Q) this.receiver;
                C1I7 c1i7 = (C1I7) C273318u.A05(c74q3.A01, 67032);
                C1IT c1it = (C1IT) c74q3.A02.A00.get();
                c1i7.A01 = new Runnable() { // from class: X.7sN
                    public static final String __redex_internal_original_name = "TamThreadSessionEventHandler$criticalPathAwareSubmitWithDedupOption$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C74Q c74q4 = c74q3;
                        C37781kC c37781kC = (C37781kC) c74q4.A04.A00.get();
                        long j = jLongValue3;
                        c37781kC.A0N(C167727t0.A00, c74q4.A00, j);
                    }
                };
                c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1i7.A03("UpdateThreadSessionId");
                c1it.A03(c1i7.A01(), "KeepExisting");
                return C0Es.A00;
            case 3:
                return Integer.valueOf(C176128Kb.A01((C176128Kb) this.receiver, AnonymousClass001.A01(obj)));
            case 4:
                Call call = (Call) obj;
                C24750yX.A0G(call, 0);
                C8SP.A03((C8SP) this.receiver, call);
                return C0Es.A00;
            case 5:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                MsgrCallControlsView msgrCallControlsView = (MsgrCallControlsView) this.receiver;
                int iIndexOfChild = msgrCallControlsView.indexOfChild(view);
                if (iIndexOfChild >= 0) {
                    Object obj2 = ((BTS) msgrCallControlsView.A00.A02.get(iIndexOfChild)).A00;
                    C24750yX.A0G(obj2, 0);
                    C176178Kg c176178Kg = (C176178Kg) msgrCallControlsView.A07.getValue();
                    if (obj2.equals(AbstractC165607oQ.A0j(c176178Kg.A0a).B1S())) {
                        C8BY c8byA0v = AbstractC165627oS.A0v(c176178Kg.A07);
                        if (C273418w.A0K(c8byA0v.A0t)) {
                            C0M4 c0m4 = c8byA0v.A0q.A00;
                            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                            C28051Cd c28051Cd = AbstractC103204s7.A00;
                            boolean zAc7 = fbSharedPreferencesA0R.Ac7(c28051Cd, false);
                            C18P.A14(c0m4, c28051Cd, !zAc7);
                            String string2 = c8byA0v.A0M.getString(zAc7 ? 2132024274 : 2132024275);
                            C24750yX.A0F(string2);
                            ((C133746Pz) c8byA0v.A0b.get()).A01(new C152387Av(string2));
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                boolean zA1U = AnonymousClass001.A1U(obj);
                S3V s3v = (S3V) this.receiver;
                if (zA1U) {
                    S3V.A00(s3v);
                } else {
                    C56351S2g c56351S2g = s3v.A00;
                    c56351S2g.A07.clear();
                    c56351S2g.A03.removeFrameCallback(c56351S2g.A02);
                    c56351S2g.A00 = 0L;
                }
                return C0Es.A00;
            case 7:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                S3S s3s = (S3S) this.receiver;
                Runnable runnable = s3s.A06;
                if (zA1U2) {
                    s3s.removeCallbacks(runnable);
                    if (!s3s.A07.isEmpty()) {
                        s3s.postOnAnimation(runnable);
                    }
                } else {
                    s3s.removeCallbacks(runnable);
                }
                return C0Es.A00;
            case 8:
                Capabilities capabilities = (Capabilities) obj;
                C24750yX.A0G(capabilities, 0);
                FbUserSession fbUserSessionA00 = C186848qi.A00((C186848qi) this.receiver);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA00, 82407);
                if (((C6CC) C272118f.A01(67919)).A03(fbUserSessionA00, capabilities)) {
                    zA01 = ((C113205Sr) C273418w.A0D(c273418wA02)).A01();
                    z = true;
                    if (!zA01) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                Capabilities capabilities2 = (Capabilities) obj;
                C24750yX.A0G(capabilities2, 0);
                C140626hx c140626hx = (C140626hx) this.receiver;
                FbUserSession fbUserSessionA002 = C186848qi.A00(c140626hx);
                if (((C113205Sr) AbstractC29061Hl.A06(fbUserSessionA002, 82407)).A01()) {
                    zA01 = ((C78O) C272118f.A01(67766)).A01(fbUserSessionA002, c140626hx.BIw(), capabilities2);
                    z = true;
                    if (!zA01) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
        }
    }
}

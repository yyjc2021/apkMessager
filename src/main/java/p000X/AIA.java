package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.faq.creation.BusinessInboxFAQCreationActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ActivateSavedRepliesEvent;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class AIA implements InterfaceC22127AgD {

    /* renamed from: $t */
    public final int f809$t;
    public final Object A00;

    public AIA(Object obj, int i) {
        this.f809$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x012b  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C070909i c070909iA0M;
        Context context;
        Intent intentPutExtra;
        C5W2 c5w2;
        ImmutableList immutableList;
        C5W2 c5w22;
        C7pV c7pV;
        String str;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        Integer num;
        C6Ed c6Ed;
        Photo photoA08;
        String str2;
        switch (this.f809$t) {
            case 0:
                AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
                UserKey userKey = AbstractC165607oQ.A0w(interfaceC21908AcS).A05.A03;
                if (userKey != null) {
                    AbstractC26282Car.A00(C41681s6.A00(c41681s6), ((ACY) this.A00).A01, userKey, C0RG.A00);
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(interfaceC21908AcS, 2);
                C21197ACb c21197ACb = (C21197ACb) this.A00;
                ((GE2) C273418w.A0D(c21197ACb.A03)).A02();
                C48c c48cEdit = C18P.A0W().edit();
                C28051Cd c28051Cd = C23A.A0F;
                C24750yX.A0D(c28051Cd);
                C18N.A1I(c48cEdit, c28051Cd, true);
                C179398by c179398by = (C179398by) AbstractC29061Hl.A06(c21197ACb.A01, 66612);
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = c179398by.A00().A01;
                if (automatedResponseCustomQuestionSettingModel == null || !automatedResponseCustomQuestionSettingModel.A02) {
                    c070909iA0M = C18O.A0M();
                    context = c21197ACb.A00;
                    intentPutExtra = new Intent(context, (Class<?>) BusinessInboxFAQSettingActivity.class).putExtra(ECE.A00(12), "message_action");
                } else {
                    ((C32987Fgk) AbstractC29061Hl.A06(c179398by.A00, 100674)).A01("message_action");
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c179398by.A00().A00;
                    int size = (automatedResponseCustomQuestionListModel == null || (immutableList = automatedResponseCustomQuestionListModel.A00) == null) ? 0 : immutableList.size();
                    c070909iA0M = C18O.A0M();
                    context = c21197ACb.A00;
                    Intent intentPutExtra2 = new Intent(context, (Class<?>) BusinessInboxFAQCreationActivity.class).putExtra(ECE.A00(511), "add").putExtra(ECE.A00(12), "message_action");
                    String str3 = null;
                    if ((interfaceC164647mX instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mX) != null) {
                        str3 = c5w2.A03;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    intentPutExtra = intentPutExtra2.putExtra(ECE.A00(510), AbstractC33211Fln.A00(str3, size));
                }
                c070909iA0M.A0B(context, intentPutExtra);
                return;
            case 2:
                AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
                C21198ACc c21198ACc = (C21198ACc) this.A00;
                C0X0 c0x0BjJ = c21198ACc.A06.BjJ();
                if (c0x0BjJ != null) {
                    Context context2 = c41681s6.A0C;
                    FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context2);
                    A0R a0r = (A0R) C273418w.A0D(c21198ACc.A01);
                    ThreadKey threadKey2 = c21198ACc.A03;
                    Long lA0j = AbstractC165617oR.A0j(threadKey2);
                    C2M9 c2m9 = threadKey2.A06;
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0r.A00), "messaging_ai_agent_interactions");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A07(c62112rgA0A, "view_name", 25);
                        c62112rgA0A.A0F("action_type");
                        c62112rgA0A.A7f("selected_item", "meta_ai_intent_detection_imagine_long_press");
                        AbstractC93734aB.A1K(c2m9 != null ? A0R.A00(c2m9) : null, c62112rgA0A);
                        AbstractC165617oR.A13(c62112rgA0A, lA0j != null ? lA0j.toString() : null);
                    }
                    Object objA13 = AbstractC165607oQ.A13(context2, 82658);
                    C22398Aky c22398Aky = new C22398Aky(23, interfaceC21908AcS, this);
                    C22534AnD c22534AnD = new C22534AnD(13, objA13, c41681s6, c22398Aky, c21198ACc, c0x0BjJ);
                    C272118f.A01(67762);
                    if (C18N.A1X(C1CO.A0A(fbUserSessionA0G), 36321052387656931L)) {
                        c22398Aky.invoke();
                        return;
                    } else {
                        c22534AnD.invoke();
                        return;
                    }
                }
                return;
            case 3:
                AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
                ACZ acz = (ACZ) this.A00;
                Context contextA00 = C41681s6.A00(c41681s6);
                C186288pk c186288pkA0U = AbstractC165607oQ.A0U(((C131016Ek) interfaceC21908AcS).A00, C69U.A00);
                if (c186288pkA0U != null) {
                    C186318pn c186318pn = (C186318pn) AbstractC12100Xa.A0V((List) c186288pkA0U.A00);
                    InterfaceC21909AcT interfaceC21909AcT = c186318pn != null ? (InterfaceC21909AcT) c186318pn.A01 : null;
                    if (!(interfaceC21909AcT instanceof C7pV) || (c7pV = (C7pV) interfaceC21909AcT) == null || (str = c7pV.A01) == null) {
                        return;
                    }
                    try {
                        Uri uriA04 = C0C4.A04(str);
                        if (uriA04 != null) {
                            AbstractC165627oS.A0c().A01(contextA00, uriA04, acz.A00);
                            return;
                        }
                        return;
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        return;
                    }
                }
                return;
            case 4:
                InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
                if (!(interfaceC164647mXA0f instanceof C5W2) || (c5w22 = (C5W2) interfaceC164647mXA0f) == null) {
                    return;
                }
                String str4 = c5w22.A03;
                C21196ACa c21196ACa = (C21196ACa) this.A00;
                c21196ACa.A03.ARf(ActivateSavedRepliesEvent.A00);
                ((ScheduledExecutorService) C272118f.A01(16426)).schedule(new RunnableC21570ARu(c21196ACa, str4), 500L, TimeUnit.MILLISECONDS);
                return;
            case 5:
                AbstractC93754aD.A1K(c41681s6, interfaceC21908AcS);
                C21199ACd c21199ACd = (C21199ACd) this.A00;
                C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                C131006Ej c131006Ej = c131016Ek.A01;
                C130986Ec c130986Ec = (C130986Ec) c131006Ej.A01.A00(C130986Ec.A01);
                if (c131006Ej.A06) {
                    if (((c130986Ec == null || (c6Ed = c130986Ec.A00) == null) ? null : c6Ed.A00) == C0RG.A0C) {
                        C273418w.A0G(c21199ACd.A06);
                        fbUserSession = c21199ACd.A01;
                        threadKey = c21199ACd.A08;
                        num = C0RG.A0N;
                    }
                } else {
                    C273418w.A0G(c21199ACd.A06);
                    fbUserSession = c21199ACd.A01;
                    threadKey = c21199ACd.A08;
                    num = C0RG.A01;
                }
                A2F.A00(fbUserSession, threadKey, num);
                AbstractC165607oQ.A1U(C9ZB.A0p, c21199ACd.A0B, c131016Ek.A00);
                C209009wY c209009wY = (C209009wY) AbstractC272018e.A05(69475);
                if (c209009wY.A00(c21199ACd.A0C.BjJ(), fbUserSession, threadKey, new C207649tL(c41681s6, c21199ACd, c209009wY, interfaceC21908AcS))) {
                    return;
                }
                C21199ACd.A00(c41681s6, c21199ACd, interfaceC21908AcS);
                return;
            default:
                C24750yX.A0G(c41681s6, 0);
                C18Q.A0W(c6ba, interfaceC21908AcS, c209489xe);
                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                C9II c9ii = (C9II) interfaceC164647mX2.B09(AMA.A00);
                if (c9ii != null) {
                    C272118f.A01(69123);
                    AIC aic = (AIC) this.A00;
                    FbUserSession fbUserSession2 = aic.A00;
                    ThreadKey threadKey3 = aic.A01;
                    boolean z = interfaceC164647mX2 instanceof C5W2;
                    String str5 = null;
                    C22369AkV.A08(Long.valueOf(threadKey3.A04), C05A.A03(AbstractC93754aD.A1b("Message Type", z ? "Text" : interfaceC164647mX2 instanceof C113955Wf ? "Link" : "Photo")), 224, 117, 2);
                    if (interfaceC164647mX2 instanceof C5WZ) {
                        photoA08 = ((C5WZ) interfaceC164647mX2).A08();
                        if (photoA08 != null) {
                            str5 = photoA08.A0G;
                        }
                    } else if (interfaceC164647mX2 instanceof C113955Wf) {
                        InterfaceC22064Af0 interfaceC22064Af0 = ((C113955Wf) interfaceC164647mX2).A06;
                        if (interfaceC22064Af0 instanceof C139886ge) {
                            photoA08 = ((C139886ge) interfaceC22064Af0).A00;
                            str5 = photoA08.A0G;
                        }
                    }
                    if (z) {
                        str2 = ((C5W2) interfaceC164647mX2).A03;
                    } else {
                        str2 = "";
                        if (interfaceC164647mX2 instanceof C113955Wf) {
                            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX2;
                            if (c113955Wf.A06 instanceof C139886ge) {
                                str2 = c113955Wf.A0C;
                            }
                        }
                    }
                    Context contextA002 = C41681s6.A00(c41681s6);
                    String str6 = c9ii.A03;
                    String str7 = c9ii.A01;
                    Long l = c9ii.A00;
                    int iLongValue = l != null ? (int) l.longValue() : 0;
                    String str8 = c9ii.A04;
                    String strA0g = C18O.A0g(threadKey3);
                    Integer num2 = C0RG.A01;
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX2;
                    C5W0 c5w0 = abstractC187088rA.A05;
                    GFU.A00(contextA002, EnumC52224Pgn.TEXT, fbUserSession2, num2, str6, str7, str8, strA0g, str2, c5w0.A07, c5w0.A09, abstractC187088rA.A08, str5, iLongValue);
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}

package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.spammitigation.SpamMustacheTextImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlU */
/* loaded from: classes6.dex */
public final class C22430AlU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f904$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22430AlU(int i, Object obj, boolean z) {
        super(0);
        this.f904$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    public static Object A00(C22430AlU c22430AlU) {
        Object value;
        KLF klf;
        C41957JsS c41957JsS = (C41957JsS) c22430AlU.A00;
        boolean z = c22430AlU.A01;
        KLF klf2 = null;
        KLF klf3 = (KLF) (z ? c41957JsS.A06.getValue() : null);
        if (z) {
            C40350JAt c40350JAt = c41957JsS.A02;
            value = ((c40350JAt == null || !c40350JAt.A07) ? c41957JsS.A0I : c41957JsS.A0G).getValue();
        } else {
            value = null;
        }
        KLF klf4 = (KLF) value;
        JZS jzs = c41957JsS.A03;
        if (jzs != null) {
            String strA0R = AbstractC10760Rg.A0R("#{1,", '}', jzs.A00);
            Integer num = C0RG.A05;
            Pattern patternCompile = Pattern.compile(AbstractC10760Rg.A0k("(^", strA0R, C18M.A00(314)), 8);
            C24750yX.A0C(patternCompile);
            klf = new KLF(new KL9(jzs, c41957JsS, strA0R), new KLX(strA0R), num, patternCompile, false, false, true, false);
        } else {
            klf = null;
        }
        J9M j9m = c41957JsS.A04;
        if (j9m != null) {
            Integer num2 = C0RG.A07;
            Pattern patternCompile2 = Pattern.compile("(^.*$)", 8);
            C24750yX.A0C(patternCompile2);
            klf2 = new KLF(new KL8(j9m, c41957JsS, 1), KLF.A08, num2, patternCompile2, false, false, false, true);
        }
        return AbstractC22359AkK.A13(new KLF[]{klf3, klf4, klf, null, klf2});
    }

    public static Object A01(C22430AlU c22430AlU) {
        C272118f.A01(67762);
        C140626hx c140626hx = (C140626hx) c22430AlU.A00;
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        boolean z = c22430AlU.A01;
        if (z && C34781ei.A0Y(c140626hx.Ao4())) {
            migColorSchemeAf6 = (MigColorScheme) C273318u.A05(c149256xQ.AZ5(), 66204);
        }
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c149256xQ.Af7();
        C145406qe c145406qe = (C145406qe) AbstractC272018e.A05(67608);
        boolean zA1C = c140626hx.BIw().A1C();
        C144716pH c144716pH = c149256xQ.A06;
        EA0 ea0 = c149256xQ.A0B;
        FbUserSession fbUserSessionAo4 = c149256xQ.Ao4();
        ThreadKey threadKeyBIw = c149256xQ.BIw();
        C24750yX.A0I(fbUserSessionAo4, threadKeyBIw);
        C85A c85a = new C85A(ea0, (ThreadKey.A0o(threadKeyBIw) && C18N.A1X(C1CO.A08(), 36311105222544133L)) ? 41 : 6);
        boolean zA01 = ((AMW) c140626hx.A08()).A01();
        return new C85B(fbUserSessionAo4, threadKeyBIw, c144716pH, ((AMW) c140626hx.A08()).A01() ? EnumC53302Zg.CIRCULAR : EnumC53302Zg.ROUND_RECT, migColorSchemeAf6, c149256xQ.Adn(), c140626hx.Amx(), c85a, interfaceC22348Ak9Af7, c149256xQ.Ar1(), c145406qe, (float) ((MobileConfigUnsafeContext) C1CO.A0B(fbUserSessionAo4, 0)).AkJ(37165477295096473L), ((AMW) c140626hx.A08()).A00(), 201, z, zA1C, false, zA01, z);
    }

    public static Object A02(C22430AlU c22430AlU) {
        C149256xQ c149256xQ = (C149256xQ) c22430AlU.A00;
        ThreadKey threadKeyBIw = c149256xQ.BIw();
        ACY acy = new ACY(threadKeyBIw);
        FbUserSession fbUserSessionAo4 = c149256xQ.Ao4();
        MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
        View view = c149256xQ.Ao0().mView;
        InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.Ar1();
        C4H5 c4h5Adn = c149256xQ.Adn();
        C21199ACd c21199ACd = new C21199ACd(view, fbUserSessionAo4, threadKeyBIw, migColorSchemeAf6, c4h5Adn, interfaceC90084IgAr1);
        Context contextAZ5 = c149256xQ.AZ5();
        return AbstractC16250gj.A1H(acy, c21199ACd, new C21198ACc(contextAZ5, threadKeyBIw, c4h5Adn, interfaceC90084IgAr1, c22430AlU.A01), new ACZ(fbUserSessionAo4), new C21196ACa(fbUserSessionAo4, c4h5Adn), new C21197ACb(fbUserSessionAo4, contextAZ5));
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x03d3  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        View viewA04;
        ThreadSummary threadSummary;
        C181048fV c181048fV;
        Message message;
        long jGenerateNewFlowId;
        C0X0 c0x0;
        boolean z;
        ThreadKey threadKey;
        EnumC28011By enumC28011By;
        Long lValueOf;
        String strA0g;
        String str;
        ThreadKey threadKey2;
        ParticipantInfo participantInfo;
        String str2;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA00;
        String str3;
        boolean zA05;
        boolean z2;
        C2JG c2jg;
        int i2;
        int i3;
        switch (this.f904$t) {
            case 0:
                if (this.A01) {
                    throw AnonymousClass001.A0R("invoke");
                }
                return C0Es.A00;
            case 1:
                ((C48602Cc) this.A00).A0Q = this.A01;
                return C0Es.A00;
            case 2:
                F4O f4o = (F4O) this.A00;
                f4o.A0G = this.A01;
                F4O.A0C(f4o);
                return C0Es.A00;
            case 3:
                if (!this.A01) {
                    Fragment fragment = (Fragment) this.A00;
                    C29037Dlz.A01(fragment, AbstractC22355AkG.A0D(fragment), 20);
                }
                return C0Es.A00;
            case 4:
                C6Z c6z = (C6Z) this.A00;
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(c6z.A05);
                AbstractC42681u7.A02(null, null, new C29016DlC(viewModelA0J, String.valueOf(c6z.A00), null, 1, this.A01), ViewModelKt.getViewModelScope(viewModelA0J), 3);
                return C0Es.A00;
            case 5:
                Function1 function1 = ((C24469BgI) this.A00).A04;
                if (function1 != null) {
                    AbstractC165617oR.A1Z(function1, !this.A01);
                }
                i3 = 10;
                return AbstractC165627oS.A0S(i3);
            case 6:
                C1T1 c1t1 = (C1T1) this.A00;
                i = 1;
                if (C1T1.A05(c1t1, 1)) {
                    quickPerformanceLoggerA00 = C1T1.A00(c1t1);
                    str3 = "fallback_to_work_manager";
                    quickPerformanceLoggerA00.markerAnnotate(729351308, i, str3, this.A01);
                }
                return C0Es.A00;
            case 7:
                C1T1 c1t12 = (C1T1) this.A00;
                i = 1;
                if (C1T1.A05(c1t12, 1)) {
                    quickPerformanceLoggerA00 = C1T1.A00(c1t12);
                    str3 = "service_start_foreground";
                    quickPerformanceLoggerA00.markerAnnotate(729351308, i, str3, this.A01);
                }
                return C0Es.A00;
            case 8:
                C1T1 c1t13 = (C1T1) this.A00;
                i = 1;
                if (C1T1.A05(c1t13, 1)) {
                    quickPerformanceLoggerA00 = C1T1.A00(c1t13);
                    str3 = "use_app_choreographer_for_fg_service";
                    quickPerformanceLoggerA00.markerAnnotate(729351308, i, str3, this.A01);
                }
                return C0Es.A00;
            case 9:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                int i4 = abstractC22375Akb.A03;
                if (i4 <= 5) {
                    abstractC22375Akb.A0D.markerAnnotate(729355407, AbstractC10760Rg.A0V("mws_send_message_result_", i4), this.A01);
                }
                return C0Es.A00;
            case 10:
                return this.A01 ? EnumC34141dR.A2e : EnumC34141dR.A2m;
            case 11:
                boolean z3 = this.A01;
                C26881Cl5 c26881Cl5 = ((C24367Bee) this.A00).A02;
                if (z3) {
                    C6N c6n = c26881Cl5.A00;
                    CXh cXh = c6n.A01;
                    if (cXh != null) {
                        C27643CzE c27643CzE = (C27643CzE) C273418w.A0D(cXh.A04);
                        EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0Y;
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27643CzE.A06);
                        long j = c27643CzE.A01;
                        String string = enumC25999CMt.toString();
                        AbstractC22359AkK.A1R(userFlowLoggerA0O, string, j);
                        AbstractC93744aC.A0O(c27643CzE.A06).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
                        ((C27643CzE) C273418w.A0D(cXh.A04)).A03("OPT_OUT_ALERT_SHOWN");
                        if (c6n.A02 != null) {
                            C23061AwO c23061AwOA01 = C23061AwO.A01(c6n);
                            c23061AwOA01.A0M(2132022203);
                            c23061AwOA01.A05(2132022202);
                            Resources resourcesA05 = AbstractC93744aC.A05(c6n);
                            C24750yX.A0C(resourcesA05);
                            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c6n);
                            C0DK c0dk = new C0DK(resourcesA05);
                            c0dk.A05(new ForegroundColorSpan(migColorSchemeA0k.Amk()), 33);
                            c0dk.A02(2132022200);
                            c0dk.A01();
                            DDF.A01(c23061AwOA01, c0dk.A00(), c6n, 93);
                            DDF.A02(c23061AwOA01, c6n, 94, 2132022201);
                            return C0Es.A00;
                        }
                        str2 = "migAlertDialogBuilderFactory";
                    } else {
                        str2 = "viewData";
                    }
                } else {
                    CXh cXh2 = c26881Cl5.A00.A01;
                    if (cXh2 != null) {
                        C27643CzE c27643CzE2 = (C27643CzE) C273418w.A0D(cXh2.A04);
                        EnumC25999CMt enumC25999CMt2 = EnumC25999CMt.A0Y;
                        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(c27643CzE2.A06);
                        long j2 = c27643CzE2.A00;
                        String string2 = enumC25999CMt2.toString();
                        AbstractC22355AkG.A1T(userFlowLoggerA0O2, string2, j2, false);
                        AbstractC93744aC.A0O(c27643CzE2.A06).flowAnnotateWithCrucialData(j2, "ENTRY_POINT", string2);
                        ((C27643CzE) C273418w.A0D(cXh2.A04)).A02("OPT_IN_START");
                        AbstractC22357AkI.A0G(cXh2.A07).A01(cXh2.A02, C3y.A00);
                        C22B c22b = AbstractC22358AkJ.A0M(cXh2.A05).A00;
                        C22I c22iA00 = C22I.A00();
                        if (c22b.A03.A00()) {
                            C24750yX.A0F(c22b.A04.A00(C22388Ako.A00(c22iA00, 2), 2, false));
                        } else {
                            C18960nH.A0E("EncryptedBackupsManagerApi", "api disabled by GK");
                            C22B.A04(c22iA00);
                        }
                        C27991DHn.A00(c22iA00, cXh2, 24);
                        return C0Es.A00;
                    }
                    str2 = "viewData";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 12:
                C196369Nf c196369Nf = (C196369Nf) this.A00;
                zA05 = C196369Nf.A05(c196369Nf, c196369Nf.A06, this.A01);
                return Boolean.valueOf(zA05);
            case 13:
                return A02(this);
            case 14:
                AbstractC165637oT.A0n().A03(((C191188zH) AbstractC165627oS.A0m(((C176148Kd) this.A00).A09)).A01, this.A01 ? "GROUP_QUICK_REPLY_BOTTOM_SHEET_DISMISS" : "QUICK_REPLY_BOTTOM_SHEET_DISMISS");
                return C0Es.A00;
            case 15:
                if (!this.A01) {
                    return null;
                }
                AbstractC22352AkD.A1T(this.A00);
                return null;
            case 16:
                C27859DAp c27859DAp = ((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A0C;
                boolean z4 = this.A01;
                if (!c27859DAp.A0L) {
                    if (z4) {
                        c27859DAp.A0E(null, new C22395Akv(c27859DAp, 24));
                    } else {
                        C27859DAp.A03(c27859DAp, -1L);
                    }
                }
                return C0Es.A00;
            case 17:
                boolean z5 = this.A01;
                SpamMustacheTextImplementation spamMustacheTextImplementation = (SpamMustacheTextImplementation) this.A00;
                if (z5) {
                    C181488gO c181488gO = spamMustacheTextImplementation.A08;
                    threadSummary = c181488gO.A05;
                    if (threadSummary != null) {
                        c181048fV = (C181048fV) C273418w.A0D(spamMustacheTextImplementation.A05);
                        message = c181488gO.A03;
                        C24750yX.A0B(message);
                        jGenerateNewFlowId = AbstractC93744aC.A0O(spamMustacheTextImplementation.A06).generateNewFlowId(57147393);
                        c0x0 = spamMustacheTextImplementation.A01;
                        C273418w c273418wA02 = AbstractC29061Hl.A02(spamMustacheTextImplementation.A02, 16774);
                        ThreadSummary threadSummary2 = c181488gO.A05;
                        z = false;
                        if (threadSummary2 != null && (participantInfo = message.A0L) != null) {
                            C273418w.A0G(c273418wA02);
                            if (C2NJ.A04(threadSummary2, participantInfo.A0G) != null) {
                                z = true;
                            }
                        }
                        c181048fV.A03(c0x0, message, threadSummary, jGenerateNewFlowId, z);
                    }
                } else {
                    C34119G7u c34119G7u = (C34119G7u) C273418w.A0D(spamMustacheTextImplementation.A03);
                    FbUserSession fbUserSession = spamMustacheTextImplementation.A02;
                    Context context = spamMustacheTextImplementation.A00;
                    MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(spamMustacheTextImplementation.A07);
                    C181488gO c181488gO2 = spamMustacheTextImplementation.A08;
                    ThreadSummary threadSummary3 = c181488gO2.A05;
                    String strA0g2 = null;
                    if (threadSummary3 != null) {
                        enumC28011By = threadSummary3.A0c;
                        lValueOf = Long.valueOf(threadSummary3.A06);
                    } else {
                        enumC28011By = null;
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strValueOf = String.valueOf(lValueOf.longValue());
                    if (threadSummary3 == null || (threadKey2 = threadSummary3.A0g) == null) {
                        strA0g = null;
                        if (threadSummary3 != null) {
                        }
                        String strValueOf2 = String.valueOf(strA0g2);
                        str = c181488gO2.A03.A1f;
                        if (str != null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34119G7u.A00(context, fbUserSession, enumC28011By, migColorSchemeA0m, strValueOf, strA0g, strValueOf2, str);
                    } else {
                        strA0g = C18O.A0g(threadKey2);
                    }
                    ThreadKey threadKey3 = threadSummary3.A0i;
                    if (threadKey3 != null) {
                        strA0g2 = C18O.A0g(threadKey3);
                    }
                    String strValueOf22 = String.valueOf(strA0g2);
                    str = c181488gO2.A03.A1f;
                    if (str != null) {
                    }
                }
                return C0Es.A00;
            case 18:
                boolean z6 = this.A01;
                PostSendFrictionMustacheTextImplementation postSendFrictionMustacheTextImplementation = (PostSendFrictionMustacheTextImplementation) this.A00;
                if (z6) {
                    C9h9 c9h9 = (C9h9) AbstractC165627oS.A12(postSendFrictionMustacheTextImplementation.A00, 66931);
                    C0X0 c0x02 = postSendFrictionMustacheTextImplementation.A01;
                    C181488gO c181488gO3 = postSendFrictionMustacheTextImplementation.A04;
                    ThreadSummary threadSummary4 = c181488gO3.A05;
                    c9h9.A00(c0x02, (threadSummary4 == null || (threadKey = threadSummary4.A0i) == null) ? null : C18O.A0g(threadKey), c181488gO3.A03.A1f);
                } else {
                    C181488gO c181488gO4 = postSendFrictionMustacheTextImplementation.A04;
                    threadSummary = c181488gO4.A05;
                    if (threadSummary != null) {
                        c181048fV = (C181048fV) C273318u.A05(postSendFrictionMustacheTextImplementation.A00, 114934);
                        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
                        message = c181488gO4.A03;
                        C24750yX.A0B(message);
                        jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147393);
                        c0x0 = postSendFrictionMustacheTextImplementation.A01;
                        z = false;
                        c181048fV.A03(c0x0, message, threadSummary, jGenerateNewFlowId, z);
                    }
                }
                return C0Es.A00;
            case 19:
                AbstractC165627oS.A0N().A07(new RunnableC28765DgQ((MusicData) this.A00, this.A01), 100L);
                i3 = 25;
                return AbstractC165627oS.A0S(i3);
            case 20:
                boolean z7 = this.A01;
                C25145BrC c25145BrC = (C25145BrC) this.A00;
                EB2 eb2 = c25145BrC.A0C;
                if (z7) {
                    eb2.CGZ();
                } else {
                    eb2.CGW();
                }
                C81433qH c81433qH = c25145BrC.A09;
                BS3 bs3 = c25145BrC.A0A;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z8 = bs3.A0A;
                Note note = c25145BrC.A07;
                c81433qH.A0E(EnumC81693qi.A1O, enumC131656Hr, C2KO.A04, enumC56827SXp, C2KS.A06, bs3.A01(), bs3.A00, note.A05, BS3.A00(bs3), note.A07, z8, bs3.A09, false);
                return C0Es.A00;
            case 21:
                return new ANQ((C166317pp) this.A00, this.A01);
            case 22:
                C140626hx c140626hx = (C140626hx) this.A00;
                AbstractC90674Kz abstractC90674KzBJK = c140626hx.BJK();
                InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
                C0K4 c0k4AzG = c140626hx.AzG();
                return new ANU(abstractC90674KzBJK, interfaceC875945wAmx, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, this.A01);
            case 23:
                return new ANM(((C140626hx) this.A00).BJK(), this.A01);
            case 24:
                return C186848qi.A01(EnumC149266xR.A0p, new C167347sK(), new C22430AlU(23, this.A00, this.A01));
            case 25:
                return A01(this);
            case 26:
                z2 = this.A01;
                c2jg = (C2JG) this.A00;
                i2 = 0;
                return new C28457Db5(c2jg, i2, z2);
            case 27:
                z2 = this.A01;
                c2jg = (C2JG) this.A00;
                i2 = 1;
                return new C28457Db5(c2jg, i2, z2);
            case 28:
                boolean z9 = ((AbstractC187088rA) ((C9OL) this.A00).A03).A0F;
                zA05 = this.A01;
                if (z9) {
                    zA05 = zA05 && C18N.A1X(C1CO.A08(), 36323023756545793L);
                }
                return Boolean.valueOf(zA05);
            case 29:
                InterfaceC44640Kzz interfaceC44640Kzz = ((C38467IMm) this.A00).A01;
                if (interfaceC44640Kzz != null) {
                    interfaceC44640Kzz.CFL(this.A01);
                }
                return AbstractC22352AkD.A0K(new C43742KkQ(2));
            case 30:
                return A00(this);
            case 31:
                if (!this.A01) {
                    return null;
                }
                ((IQS) this.A00).A01.A03();
                return null;
            case 32:
                if (this.A01 || (viewA04 = ((C479229a) this.A00).A06.A04(AbstractC36434HSp.A00(193))) == null) {
                    return null;
                }
                viewA04.clearFocus();
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                zA05 = true;
                if (this.A01 && AbstractC18130li.A0Q(((C38498INr) this.A00).A02.A01())) {
                }
                return Boolean.valueOf(zA05);
            case 34:
                if (this.A01) {
                    ((C2JG) this.A00).A05(E3S.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this.A01) {
                    throw AnonymousClass001.A0R("step");
                }
                return Boolean.valueOf(zA05);
            default:
                return new K5P(AbstractC40516JHj.A00(AbstractC22353AkE.A0A(this.A00)), this.A01);
        }
    }
}

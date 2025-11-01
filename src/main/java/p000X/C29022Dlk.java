package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29022Dlk extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1442$t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29022Dlk(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1442$t = i;
        this.A01 = aiBotCreationViewModel;
        switch (i) {
            case 1:
            case 2:
                this.A02 = str;
                this.A03 = str2;
                break;
            default:
                this.A03 = str;
                this.A02 = str2;
                break;
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AiBotCreationViewModel aiBotCreationViewModel;
        String str;
        String str2;
        int i;
        Object obj2;
        String str3;
        String str4;
        int i2;
        switch (this.f1442$t) {
            case 0:
                obj2 = this.A01;
                str3 = this.A03;
                str4 = this.A02;
                i2 = 0;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 1:
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                str = this.A02;
                str2 = this.A03;
                i = 1;
                break;
            case 2:
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                str = this.A02;
                str2 = this.A03;
                i = 2;
                break;
            case 3:
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                str = this.A03;
                str2 = this.A02;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                str3 = this.A03;
                str4 = this.A02;
                i2 = 4;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A01;
                str4 = this.A02;
                str3 = this.A03;
                i2 = 5;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 6:
                obj2 = this.A01;
                str3 = this.A03;
                str4 = this.A02;
                i2 = 6;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 7:
                obj2 = this.A01;
                str4 = this.A02;
                str3 = this.A03;
                i2 = 7;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 8:
                obj2 = this.A01;
                str4 = this.A02;
                str3 = this.A03;
                i2 = 8;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            case 9:
                obj2 = this.A01;
                str4 = this.A02;
                str3 = this.A03;
                i2 = 9;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
            default:
                str3 = this.A03;
                obj2 = this.A01;
                str4 = this.A02;
                i2 = 10;
                return new C29022Dlk(obj2, str3, str4, interfaceC09350Kg, i2);
        }
        return new C29022Dlk(aiBotCreationViewModel, str, str2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29022Dlk) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        Object value2;
        BSa bSa;
        String str;
        C0AY c0ay;
        Object objA01;
        Object value3;
        Object objA00 = obj;
        try {
            switch (this.f1442$t) {
                case 0:
                    c0ay = C0AY.A02;
                    int i = this.A00;
                    if (i != 0) {
                        if (i != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    C23103AxA c23103AxA = (C23103AxA) this.A01;
                    if (c23103AxA.A09) {
                        ParodyRepository parodyRepository = c23103AxA.A03;
                        AbstractC22353AkE.A17(c23103AxA.A00);
                        parodyRepository.A02(c23103AxA.A01, this.A03, C29967E3i.A00(c23103AxA, 26));
                    }
                    ParodyRepository parodyRepository2 = c23103AxA.A03;
                    Context contextA08 = AbstractC22353AkE.A08(c23103AxA.A00);
                    FbUserSession fbUserSession = c23103AxA.A01;
                    String str2 = this.A03;
                    String str3 = this.A02;
                    this.A00 = 1;
                    objA01 = parodyRepository2.A00(contextA08, fbUserSession, str2, str3, this);
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                case 1:
                    c0ay = C0AY.A02;
                    int i2 = this.A00;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            C0AX.A01(objA00);
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A01;
                    C0WC c0wc = aiBotCreationViewModel.A0M;
                    do {
                        value3 = c0wc.getValue();
                    } while (!BSa.A00((BSa) value3, value3, c0wc));
                    C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                    Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                    String str4 = this.A02;
                    String str5 = this.A03;
                    this.A00 = 1;
                    objA00 = c26186CWx.A01.A05(contextA00, c26186CWx.A00, str4, str5, this);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                    C29038Dm0 c29038Dm0 = new C29038Dm0(objA00, this.A01, null, 20);
                    this.A00 = 2;
                    objA01 = AbstractC42681u7.A00(this, abstractC63382trA00, c29038Dm0);
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                case 2:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    C0WC c0wc2 = ((AiBotCreationViewModel) this.A01).A0N;
                    String str6 = this.A02;
                    String str7 = this.A03;
                    do {
                        value2 = c0wc2.getValue();
                        bSa = (BSa) value2;
                        str = str6 == null ? bSa.A00 : str6;
                    } while (!c0wc2.AH4(value2, new BSa(bSa.A01, bSa.A05, str7 == null ? bSa.A07 : str7, str, bSa.A03, bSa.A06, bSa.A04, bSa.A08, bSa.A02, bSa.A09)));
                    return C0Es.A00;
                case 3:
                    int i3 = this.A00;
                    if (i3 == 0) {
                        C0AX.A01(objA00);
                        AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A01;
                        this.A00 = 1;
                        AiBotCreationViewModel.A0A(aiBotCreationViewModel2, true);
                    } else {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                    }
                    C0WC c0wc3 = ((AiBotCreationViewModel) this.A01).A0L;
                    String str8 = this.A03;
                    String str9 = this.A02;
                    do {
                        value = c0wc3.getValue();
                    } while (!c0wc3.AH4(value, BSd.A00(null, null, null, (BSd) value, str8, str9, null, null, null, null, null, null, null, null, 8188)));
                    return C0Es.A00;
                case 4:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    CYX cyx = (CYX) this.A01;
                    ThreadKey threadKeyA00 = cyx.A00(this.A03);
                    if (threadKeyA00 != null) {
                        cyx.A01(((A6P) C273418w.A0D(cyx.A02)).A0J(cyx.A00, threadKeyA00, this.A02));
                    }
                    return C0Es.A00;
                case 5:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    LAD lad = ((C27266Cre) this.A01).A00;
                    String str10 = this.A02;
                    String str11 = this.A03;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new Th8(lad, mailboxFutureImplA042, mailboxFutureImplA04, str10, str11, 0), false);
                    C27266Cre.A00(mailboxFutureImplA042, 10000L);
                    return C0Es.A00;
                case 6:
                    c0ay = C0AY.A02;
                    int i4 = this.A00;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            C0AX.A01(objA00);
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    Object obj2 = this.A01;
                    String str12 = this.A03;
                    this.A00 = 1;
                    objA00 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22550AnU(obj2, str12, null, 31));
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                    C29053DmF c29053DmFA01 = C29053DmF.A01(this.A01, objA00, this.A02, null, 30);
                    this.A00 = 2;
                    objA01 = AbstractC42681u7.A00(this, abstractC63382trA002, c29053DmFA01);
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                case 7:
                    c0ay = C0AY.A02;
                    int i5 = this.A00;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    C23083Awo c23083Awo = (C23083Awo) this.A01;
                    C4MP c4mp = (C4MP) C273418w.A0D(c23083Awo.A01);
                    FbUserSession fbUserSession2 = c23083Awo.A00;
                    AbstractC272018e.A0F(c4mp);
                    C24750yX.A0G(fbUserSession2, 1);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession2, 82734);
                    AbstractC272018e.A0D();
                    String str13 = this.A03;
                    this.A00 = 1;
                    C27788D4f c27788D4f = (C27788D4f) c29931LmA0L.get();
                    CxB cxBA00 = C27788D4f.A00(c27788D4f);
                    C24750yX.A0G(str13, 1);
                    cxBA00.A03.add(str13);
                    objA01 = C27788D4f.A01(c27788D4f, this);
                    if (objA01 != c0ay) {
                        objA01 = C0Es.A00;
                    }
                    if (objA01 != c0ay) {
                        objA01 = C0Es.A00;
                    }
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                case 8:
                    c0ay = C0AY.A02;
                    int i6 = this.A00;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    C23083Awo c23083Awo2 = (C23083Awo) this.A01;
                    C4MP c4mp2 = (C4MP) C273418w.A0D(c23083Awo2.A02);
                    FbUserSession fbUserSession3 = c23083Awo2.A00;
                    AbstractC272018e.A0F(c4mp2);
                    C24750yX.A0G(fbUserSession3, 1);
                    C29931Lm c29931LmA0L2 = AbstractC93734aB.A0L(fbUserSession3, 82734);
                    AbstractC272018e.A0D();
                    String str14 = this.A03;
                    this.A00 = 1;
                    CxB cxBA002 = C27788D4f.A00((C27788D4f) c29931LmA0L2.get());
                    C24750yX.A0G(str14, 1);
                    cxBA002.A04.add(str14);
                    objA01 = C0Es.A00;
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                case 9:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A01;
                    C27600CyN c27600CyN = metaAiRsysSdkRealTimeSession.A04;
                    String str15 = this.A02;
                    String str16 = this.A03;
                    C55323RfW c55323RfW = new C55323RfW(str15, str16, C24750yX.A0Q(0, str15, str16) ? 1 : 0);
                    InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
                    if (interfaceC186928qq != null) {
                        c55323RfW.invoke(interfaceC186928qq);
                    } else {
                        C27600CyN.A00(C78333kU.A00, c27600CyN, c55323RfW, "SendPrompt called before call object is available. Caching the action to execute later");
                    }
                    LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(AbstractC22352AkD.A0k(40), str16));
                    String str17 = metaAiRsysSdkRealTimeSession.A09;
                    C24750yX.A0G(str17, 0);
                    ConnectFunnel.CProxy.annotateMultipleTyped(str17, linkedHashMapA07, null, null);
                    C78333kU.A00.A04("MetaAiRsysSdkRealTimeSession", "Speech prompt sent", null);
                    return C0Es.A00;
                default:
                    c0ay = C0AY.A02;
                    if (this.A00 == 0) {
                        C0AX.A01(objA00);
                        String str18 = this.A03;
                        boolean zAreEqual = C24750yX.areEqual(str18, "RECENTS_SECTION_ID");
                        C37445Hqm c37445Hqm = (C37445Hqm) this.A01;
                        C42021Jtx c42021Jtx = c37445Hqm.A01;
                        if (zAreEqual) {
                            AiStudioHomeParams aiStudioHomeParams = c37445Hqm.A02;
                            EnumC39809IvG enumC39809IvG = aiStudioHomeParams.A05;
                            String str19 = aiStudioHomeParams.A06;
                            String str20 = this.A02;
                            this.A00 = 1;
                            objA01 = C42021Jtx.A01(c42021Jtx, enumC39809IvG, str19, str20, this, false, false);
                        } else {
                            Integer numA0k = AbstractC22352AkD.A0k(10);
                            String str21 = c37445Hqm.A02.A06;
                            String str22 = this.A02;
                            Integer num = C0RG.A00;
                            boolean zA00 = D1I.A00();
                            boolean zA01 = D1I.A01();
                            this.A00 = 2;
                            objA01 = C42021Jtx.A02(c42021Jtx, numA0k, num, str18, str21, str22, this, false, false, zA00, zA01);
                        }
                        if (objA01 == c0ay) {
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29022Dlk(Object obj, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1442$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = str2;
    }
}

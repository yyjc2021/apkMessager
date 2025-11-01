package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestEffect;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.forward.MessageForwardUtil;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.PhotoPromptMetadata;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmE */
/* loaded from: classes6.dex */
public final class C29052DmE extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1472$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29052DmE(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1472$t = i;
        this.A04 = obj;
        this.A07 = str;
        this.A06 = obj2;
        this.A05 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f1472$t) {
            case 0:
                C29052DmE c29052DmE = new C29052DmE(this.A06, this.A01, this.A05, this.A04, this.A07, interfaceC09350Kg, 0);
                c29052DmE.A02 = obj;
                return c29052DmE;
            case 1:
                return new C29052DmE(this.A04, this.A06, this.A05, this.A07, interfaceC09350Kg, 1);
            case 2:
                Context context = (Context) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A06;
                ForwardMessageEvent forwardMessageEvent = (ForwardMessageEvent) this.A05;
                return new C29052DmE(context, fbUserSession, (GDE) this.A03, threadKey, (InterfaceC30102E8o) this.A02, forwardMessageEvent, this.A07, interfaceC09350Kg);
            case 3:
                C29052DmE c29052DmE2 = new C29052DmE(this.A04, this.A06, this.A05, this.A07, interfaceC09350Kg, 3);
                c29052DmE2.A01 = obj;
                return c29052DmE2;
            case 4:
                Object obj2 = this.A06;
                Object obj3 = this.A04;
                return new C29052DmE(obj2, this.A01, this.A05, obj3, this.A07, interfaceC09350Kg, 4);
            default:
                C2SR c2sr = (C2SR) this.A06;
                Context context2 = (Context) this.A04;
                String str = this.A07;
                Runnable runnable = (Runnable) this.A01;
                return new C29052DmE(context2, (ViewGroup) this.A02, (EnumC56827SXp) this.A05, c2sr, runnable, str, interfaceC09350Kg);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29052DmE) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0175 A[PHI: r0
      0x0175: PHI (r0v103 X.03R) = (r0v102 X.03R), (r0v135 X.03R) binds: [B:248:0x016d, B:250:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0213 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x03e9  */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:332:0x0403 -> B:326:0x034b). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        D34 d34;
        ARRequestEffect aRRequestEffect;
        String str;
        Context context;
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener;
        Object objA00;
        Iterator it;
        ArrayList arrayList;
        boolean z;
        C0AY c0ay;
        Function1 function1;
        C155817Qt c155817Qt;
        BTO bto;
        String str2;
        String str3;
        C03R c03rA17;
        int iOrdinal;
        C03R c03rA172;
        Object objA0V;
        List list;
        Note note;
        C2SR c2sr;
        Object objA002 = obj;
        switch (this.f1472$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA002);
                    D34 d342 = D34.$redex_init_class;
                    d34 = (D34) this.A06;
                    C17340kF c17340kF = d34.A00;
                    String str4 = this.A07;
                    aRRequestEffect = (ARRequestEffect) c17340kF.A03(str4);
                    if (aRRequestEffect == null) {
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        CUO cuo = (CUO) C273418w.A0D(d34.A01);
                        this.A02 = d34;
                        this.A03 = str4;
                        this.A00 = 1;
                        C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                        if (str4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterfaceC89604Fx interfaceC89604FxACR = CZo.A00().A01(str4).A00(C209679yO.A00(cuo.A00, (C21267AEw) C273418w.A0D(cuo.A02))).ACR();
                        C273418w.A0G(cuo.A03);
                        ((C5LB) C273418w.A0D(cuo.A04)).A04(new C45184LWe(cuo, c0ppA15, 1), AbstractC93744aC.A0T(fbUserSession, interfaceC89604FxACR), "task key");
                        objA002 = c0ppA15.A00();
                        str = str4;
                        if (objA002 == c0ay2) {
                            return c0ay2;
                        }
                    }
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    InterfaceC55530Rjv interfaceC55530Rjv = (InterfaceC55530Rjv) this.A05;
                    C48168MvA c48168MvA = (C48168MvA) this.A04;
                    NjK njKAlC = ((NiS) AbstractC29061Hl.A06(anonymousClass473, 131779)).AlC();
                    C24750yX.A0C(njKAlC);
                    ARRequestAsset aRRequestAsset = aRRequestEffect.A00;
                    njKAlC.A04(new C54336R1i(aRRequestAsset, interfaceC55530Rjv), c48168MvA, C24750yX.A07(aRRequestAsset));
                    return C0Es.A00;
                }
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                ?? r7 = this.A03;
                d34 = (D34) this.A02;
                C0AX.A01(objA002);
                str = r7;
                aRRequestEffect = (ARRequestEffect) objA002;
                D34 d343 = D34.$redex_init_class;
                d34.A00.A05(str, aRRequestEffect);
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A01;
                InterfaceC55530Rjv interfaceC55530Rjv2 = (InterfaceC55530Rjv) this.A05;
                C48168MvA c48168MvA2 = (C48168MvA) this.A04;
                NjK njKAlC2 = ((NiS) AbstractC29061Hl.A06(anonymousClass4732, 131779)).AlC();
                C24750yX.A0C(njKAlC2);
                ARRequestAsset aRRequestAsset2 = aRRequestEffect.A00;
                njKAlC2.A04(new C54336R1i(aRRequestAsset2, interfaceC55530Rjv2), c48168MvA2, C24750yX.A07(aRRequestAsset2));
                return C0Es.A00;
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA002);
                    context = (Context) this.A04;
                    Uri uri = Uri.parse(this.A07);
                    sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) this.A06;
                    objA00 = AbstractC27673Czi.A00(context, uri, sendToMetaAiActionDrawerListener.A01);
                    if (objA00 == null) {
                        sendToMetaAiActionDrawerListener.A04.invoke();
                        return C0Es.A00;
                    }
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A05;
                    this.A01 = objA00;
                    this.A02 = sendToMetaAiActionDrawerListener;
                    this.A03 = context;
                    this.A00 = 1;
                    objA002 = SendToMetaAiActionDrawerListener.A00(context, sendToMetaAiActionDrawerListener, abstractC187088rA, this);
                    if (objA002 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    context = (Context) this.A03;
                    sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) this.A02;
                    objA00 = this.A01;
                    C0AX.A01(objA002);
                }
                C130776Dg c130776Dg = new C130776Dg();
                c130776Dg.A01(objA00.toString());
                PhotoPromptMetadata photoPromptMetadata = new PhotoPromptMetadata(new Photo(c130776Dg));
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                SendToMetaAiActionDrawerListener.A01(context, sendToMetaAiActionDrawerListener, new OnThreadOpenSendMessageParamsMetadata(null, photoPromptMetadata, null, true, AbstractC22352AkD.A0k(3), null, null, null, (String) objA002, null, "GEN_AI_ASSISTANT", null, null, null, null, null, null, null, null, null, null, null));
                return C0Es.A00;
            case 2:
                C0AY c0ay4 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA002);
                    MessageForwardUtil messageForwardUtil = MessageForwardUtil.A00;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    ThreadKey threadKey = (ThreadKey) this.A06;
                    InterfaceC164647mX interfaceC164647mX = ((ForwardMessageEvent) this.A05).A01;
                    this.A00 = 1;
                    objA002 = MessageForwardUtil.A01(fbUserSession2, messageForwardUtil, threadKey, interfaceC164647mX, this);
                    if (objA002 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                }
                InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) objA002;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                InterfaceC30102E8o interfaceC30102E8o = (InterfaceC30102E8o) this.A02;
                ThreadKey threadKey2 = (ThreadKey) this.A06;
                Message messageA4r = interfaceC30102E8o.A4r(threadKey2, interfaceC164647mX2);
                c03gA0x.element = messageA4r;
                if (messageA4r == null) {
                    C18960nH.A0G("MessageForwardUtil", "No message created to forward");
                } else {
                    AbstractC26206CYn abstractC26206CYn = (AbstractC26206CYn) AbstractC22353AkE.A0u(this.A01, 81933);
                    c03gA0x.element = MessageForwardUtil.A00((Message) c03gA0x.element, interfaceC164647mX2, this.A07);
                    ForwardMessageEvent forwardMessageEvent = (ForwardMessageEvent) this.A05;
                    InterfaceC164647mX interfaceC164647mX3 = forwardMessageEvent.A01;
                    AbstractC93754aD.A1N(threadKey2, interfaceC164647mX3, 1);
                    boolean z2 = ((AbstractC187088rA) interfaceC164647mX3).A0F;
                    if (!z2 && C9z7.A00(interfaceC164647mX3) && !D44.A00.A00(abstractC26206CYn.A00, threadKey2) && C149516xq.A00(abstractC26206CYn.A00)) {
                        Context context2 = (Context) this.A04;
                        abstractC26206CYn.A00(context2, threadKey2, new C22368AkU(31, context2, this.A03, c03gA0x, forwardMessageEvent));
                    } else if (!z2 && C9z7.A00(interfaceC164647mX3) && D44.A00.A00(abstractC26206CYn.A00, threadKey2)) {
                        z = true;
                        if (!C149516xq.A00(abstractC26206CYn.A00)) {
                        }
                        ((GDE) this.A03).A01((Context) this.A04, null, (Message) c03gA0x.element, forwardMessageEvent.A00, z);
                    } else {
                        z = false;
                        ((GDE) this.A03).A01((Context) this.A04, null, (Message) c03gA0x.element, forwardMessageEvent.A00, z);
                    }
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA002);
                    function1 = (Function1) this.A01;
                    C104664vI c104664vI = (C104664vI) this.A06;
                    NGU nguA03 = c104664vI.A03();
                    EnumC46557MFk enumC46557MFk = (EnumC46557MFk) this.A05;
                    String str5 = this.A07;
                    this.A01 = function1;
                    this.A00 = 1;
                    objA002 = C104664vI.A00(nguA03, enumC46557MFk, c104664vI, str5, this);
                    if (objA002 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            str2 = (String) this.A03;
                            c155817Qt = (C155817Qt) this.A02;
                            function1 = (Function1) this.A01;
                            C0AX.A01(objA002);
                            function1.invoke(new BTP((OYk) objA002, c155817Qt, str2));
                            return C0Es.A00;
                        }
                        c155817Qt = (C155817Qt) this.A02;
                        function1 = (Function1) this.A01;
                        C0AX.A01(objA002);
                        bto = (BTO) objA002;
                        if (bto != null || (str2 = bto.A02) == null) {
                            str2 = ((BRR) this.A04).A07;
                        }
                        NGU nguA032 = ((AbstractC22714AqG) this.A06).A03();
                        EnumC46557MFk enumC46557MFk2 = (EnumC46557MFk) this.A05;
                        BT1 bt1 = ((BRR) this.A04).A01;
                        str3 = bt1 == null ? bt1.A00 : null;
                        this.A01 = function1;
                        this.A02 = c155817Qt;
                        this.A03 = str2;
                        this.A00 = 3;
                        C03R c03rA173 = null;
                        Object objA003 = null;
                        if (str3 == null) {
                            if (c03rA173 == null) {
                                Object obj2 = c03rA173.first;
                                BTO bto2 = (BTO) c03rA173.second;
                                C22571Anq c22571Anq = (C22571Anq) bto2.A00;
                                if (c22571Anq == null || (list = (List) c22571Anq.A00) == null) {
                                    objA0V = null;
                                } else {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    for (Object obj3 : list) {
                                        if (C24750yX.areEqual(((BT1) obj3).A01, obj2)) {
                                            arrayListA0t.add(obj3);
                                        }
                                    }
                                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                    Iterator it2 = arrayListA0t.iterator();
                                    while (it2.hasNext()) {
                                        arrayListA1R.add(((BT1) it2.next()).A00);
                                    }
                                    objA0V = AbstractC12100Xa.A0V(arrayListA1R);
                                }
                                c03rA17 = C18N.A17(objA0V, C24750yX.A07(bto2));
                            } else {
                                c03rA17 = C18N.A17(null, C17700kr.A00);
                            }
                            String str6 = (String) c03rA17.first;
                            List list2 = (List) c03rA17.second;
                            iOrdinal = enumC46557MFk2.ordinal();
                            if (iOrdinal != 1) {
                                c03rA172 = C18N.A17(C24750yX.A07(str2), C17700kr.A00);
                            } else {
                                if (iOrdinal != 0) {
                                    throw C18N.A16();
                                }
                                c03rA172 = C18N.A17(C17700kr.A00, C24750yX.A07(str2));
                            }
                            NDJ ndj = new NDJ((List) c03rA172.first, (List) c03rA172.second, list2);
                            C0PP c0ppA152 = AbstractC22357AkI.A15(this);
                            if (nguA032 != null) {
                                c0ppA152.resumeWith(null);
                            } else {
                                nguA032.A02(ndj, new E43(str6, c0ppA152, 4), false);
                            }
                            objA003 = c0ppA152.A00();
                            if (objA003 == c0ay) {
                                return c0ay;
                            }
                            objA002 = objA003;
                        } else {
                            if (bto != null) {
                                c03rA173 = C18N.A17(str3, bto);
                                if (c03rA173 == null) {
                                }
                                String str62 = (String) c03rA17.first;
                                List list22 = (List) c03rA17.second;
                                iOrdinal = enumC46557MFk2.ordinal();
                                if (iOrdinal != 1) {
                                }
                                NDJ ndj2 = new NDJ((List) c03rA172.first, (List) c03rA172.second, list22);
                                C0PP c0ppA1522 = AbstractC22357AkI.A15(this);
                                if (nguA032 != null) {
                                }
                                objA003 = c0ppA1522.A00();
                                if (objA003 == c0ay) {
                                }
                            }
                            objA002 = objA003;
                        }
                        function1.invoke(new BTP((OYk) objA002, c155817Qt, str2));
                        return C0Es.A00;
                    }
                    function1 = (Function1) this.A01;
                    C0AX.A01(objA002);
                }
                C155817Qt c155817Qt2 = (C155817Qt) objA002;
                C104664vI c104664vI2 = (C104664vI) this.A06;
                String str7 = this.A07;
                this.A01 = function1;
                this.A02 = c155817Qt2;
                this.A00 = 2;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                c104664vI2.A03.AiM(new DU9(c42811uKA0w), C24750yX.A07(str7), c155817Qt2.A01);
                Object objA0F = c42811uKA0w.A0F();
                if (objA0F != c0ay) {
                    c155817Qt = c155817Qt2;
                    objA002 = objA0F;
                    bto = (BTO) objA002;
                    if (bto != null) {
                        str2 = ((BRR) this.A04).A07;
                        NGU nguA0322 = ((AbstractC22714AqG) this.A06).A03();
                        EnumC46557MFk enumC46557MFk22 = (EnumC46557MFk) this.A05;
                        BT1 bt12 = ((BRR) this.A04).A01;
                        if (bt12 == null) {
                        }
                        this.A01 = function1;
                        this.A02 = c155817Qt;
                        this.A03 = str2;
                        this.A00 = 3;
                        C03R c03rA1732 = null;
                        Object objA0032 = null;
                        if (str3 == null) {
                        }
                    }
                    function1.invoke(new BTP((OYk) objA002, c155817Qt, str2));
                    return C0Es.A00;
                }
                return c0ay;
            case 4:
                C0AY c0ay5 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA002);
                    NotesMentionsController notesMentionsController = (NotesMentionsController) this.A06;
                    Context context3 = (Context) this.A04;
                    List list3 = (List) this.A05;
                    this.A00 = 1;
                    objA002 = NotesMentionsController.A00(context3, notesMentionsController, list3, this);
                    if (objA002 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        it = (Iterator) this.A03;
                        ?? r5 = (Iterable) this.A02;
                        C0AX.A01(objA002);
                        ArrayList arrayList2 = r5;
                        ThreadKey threadKey3 = (ThreadKey) objA002;
                        arrayList = arrayList2;
                        if (threadKey3 != null) {
                            InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                            EZQ ezq = new EZQ();
                            ezq.A07("expiration_timestamp_ms", Long.valueOf(interfaceC17960lNA0P.now() + AbstractC22360AkL.A08()));
                            C24750yX.A0G(arrayList2, 0);
                            ezq.A06("mentions", arrayList2);
                            ezq.A03(EnumC170697y2.MENTION, "message_type");
                            ezq.A05("note_type", AbstractC22352AkD.A0k(((NoteTypeEnum) this.A01).value));
                            C5QF c5qf = new C5QF();
                            c5qf.A0V = threadKey3;
                            c5qf.A0A(new SecretString(this.A07));
                            c5qf.A0v = new NoteMetadata(new C190878yk(ezq.A00));
                            Message messageA0g = AbstractC93734aB.A0g(c5qf);
                            C5QQ c5qq = (C5QQ) AbstractC29061Hl.A04((Context) this.A04, ((NotesMentionsController) this.A06).A00, 49653);
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("notes_creation");
                            C5QV c5qv = C5QV.A12;
                            Preconditions.checkNotNull(navigationTriggerA03, "mNavigationTrigger should not be null");
                            CUD cud = new CUD();
                            cud.A03 = "notes_creation";
                            cud.A01 = navigationTriggerA03;
                            cud.A00 = c5qv;
                            cud.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5qq.A0N(c5qv, null, messageA0g, null, navigationTriggerA03, "notes_creation", null, false);
                            arrayList = arrayList2;
                        }
                        if (it.hasNext()) {
                            long jA07 = AnonymousClass001.A07(it.next());
                            NotesMentionsController notesMentionsController2 = (NotesMentionsController) this.A06;
                            Context context4 = (Context) this.A04;
                            this.A02 = arrayList;
                            this.A03 = it;
                            this.A00 = 2;
                            objA002 = NotesMentionsController.A01(context4, notesMentionsController2, this, jA07);
                            arrayList2 = arrayList;
                            if (objA002 == c0ay5) {
                                return c0ay5;
                            }
                            ThreadKey threadKey32 = (ThreadKey) objA002;
                            arrayList = arrayList2;
                            if (threadKey32 != null) {
                            }
                            if (it.hasNext()) {
                            }
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA002);
                }
                Set set = (Set) objA002;
                List<MentionData> list4 = (List) this.A05;
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(list4);
                for (MentionData mentionData : list4) {
                    JSONObject jSONObject = new JSONObject();
                    int i6 = (int) mentionData.A01;
                    if (Integer.valueOf(i6) == null) {
                        try {
                            AbstractC93734aB.A1Z("length", jSONObject);
                        } catch (JSONException unused) {
                        }
                    } else {
                        jSONObject.put("length", i6);
                    }
                    int i7 = mentionData.A00;
                    if (Integer.valueOf(i7) == null) {
                        try {
                            AbstractC93734aB.A1Z("offset", jSONObject);
                        } catch (JSONException unused2) {
                        }
                    } else {
                        jSONObject.put("offset", i7);
                    }
                    arrayListA1R2.add(new C23385B6g(jSONObject));
                }
                it = set.iterator();
                arrayList = arrayListA1R2;
                if (it.hasNext()) {
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA002);
                    EB7 eb7 = (EB7) C273418w.A0D(((C2SR) this.A06).A08);
                    long j = Long.parseLong(this.A07);
                    this.A00 = 1;
                    objA002 = eb7.ATj(this, j);
                    if (objA002 != c0ay) {
                    }
                    return c0ay;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    note = (Note) this.A03;
                    C0AX.A01(objA002);
                    NotePromptResponse notePromptResponse = (NotePromptResponse) objA002;
                    c2sr = (C2SR) this.A06;
                    ((C4C8) C273418w.A0D(c2sr.A06)).CoO((Runnable) this.A01);
                    if (!c2sr.A0B.get()) {
                        if (note != null) {
                            c2sr.A00 = note.A05;
                            c2sr.A01 = (EnumC56827SXp) this.A05;
                            ((C94424bR) C273418w.A0D(c2sr.A09)).A05("Fetched pending Note ID");
                            C68583Bn c68583Bn = c2sr.A02;
                            if (c68583Bn != null) {
                                c2sr.A02(c68583Bn.A00, c68583Bn.A01, c68583Bn.A02, c68583Bn.A03, c68583Bn.A04);
                            }
                        } else if (notePromptResponse != null) {
                            C94424bR c94424bR = (C94424bR) C273418w.A0D(c2sr.A09);
                            FbUserSession fbUserSession3 = c2sr.A04;
                            c94424bR.A05("Fetched pending Prompt Response ID");
                            EnumC56827SXp enumC56827SXp = (EnumC56827SXp) this.A05;
                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00((View) this.A02);
                            if (interfaceC875145mA00.Baj()) {
                                B4R.A0B.A00(interfaceC875145mA00, notePromptResponse, new NoteViewerDataModel(EnumC131656Hr.A0Y, enumC56827SXp, NavigationTrigger.A03(C18M.A00(813)), EnumC51172Oe.A0T, 0, false), AbstractC22355AkG.A1Z(fbUserSession3, notePromptResponse.A02.A06.A17));
                            }
                        } else {
                            C2SR.A00((Context) this.A04, (ViewGroup) this.A02, c2sr);
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                Note note2 = (Note) objA002;
                NotePromptsLoader notePromptsLoader = (NotePromptsLoader) C273418w.A0D(((C2SR) this.A06).A0A);
                String str8 = this.A07;
                this.A03 = note2;
                this.A00 = 2;
                Object objA02 = notePromptsLoader.A02(str8, this);
                if (objA02 != c0ay) {
                    note = note2;
                    objA002 = objA02;
                    NotePromptResponse notePromptResponse2 = (NotePromptResponse) objA002;
                    c2sr = (C2SR) this.A06;
                    ((C4C8) C273418w.A0D(c2sr.A06)).CoO((Runnable) this.A01);
                    if (!c2sr.A0B.get()) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29052DmE(Context context, ViewGroup viewGroup, EnumC56827SXp enumC56827SXp, C2SR c2sr, Runnable runnable, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1472$t = 5;
        this.A06 = c2sr;
        this.A04 = context;
        this.A07 = str;
        this.A01 = runnable;
        this.A05 = enumC56827SXp;
        this.A02 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29052DmE(Object obj, Object obj2, Object obj3, Object obj4, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1472$t = i;
        this.A06 = obj;
        this.A07 = str;
        this.A01 = obj2;
        this.A05 = obj3;
        this.A04 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29052DmE(Context context, FbUserSession fbUserSession, GDE gde, ThreadKey threadKey, InterfaceC30102E8o interfaceC30102E8o, ForwardMessageEvent forwardMessageEvent, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1472$t = 2;
        this.A04 = context;
        this.A01 = fbUserSession;
        this.A06 = threadKey;
        this.A05 = forwardMessageEvent;
        this.A02 = interfaceC30102E8o;
        this.A07 = str;
        this.A03 = gde;
    }
}

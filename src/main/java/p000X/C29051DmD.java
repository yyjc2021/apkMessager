package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.XmaPreviewMetadata;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileNotFoundException;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmD */
/* loaded from: classes6.dex */
public final class C29051DmD extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1471$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29051DmD(Context context, SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener, C113955Wf c113955Wf, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1471$t = 1;
        this.A03 = sendToMetaAiActionDrawerListener;
        this.A04 = context;
        this.A05 = c113955Wf;
        this.A06 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        String str2;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        int i2;
        switch (this.f1471$t) {
            case 0:
                List list = (List) this.A01;
                Context context = (Context) this.A05;
                String str3 = this.A06;
                return new C29051DmD(context, (C36624HaZ) this.A02, (InterfaceC44543KyP) this.A04, str3, list, interfaceC09350Kg);
            case 1:
                return new C29051DmD((Context) this.A04, (SendToMetaAiActionDrawerListener) this.A03, (C113955Wf) this.A05, this.A06, interfaceC09350Kg);
            case 2:
                obj6 = this.A04;
                str2 = this.A06;
                obj7 = this.A05;
                obj8 = this.A03;
                obj9 = this.A01;
                obj10 = this.A02;
                i2 = 2;
                return new C29051DmD(obj9, obj8, obj6, obj7, obj10, str2, interfaceC09350Kg, i2);
            case 3:
                obj2 = this.A03;
                obj3 = this.A04;
                str = this.A06;
                obj4 = this.A01;
                obj5 = this.A05;
                i = 3;
                break;
            case 4:
                obj3 = this.A04;
                obj5 = this.A05;
                str = this.A06;
                obj4 = this.A01;
                obj2 = this.A03;
                i = 4;
                break;
            case 5:
                obj8 = this.A03;
                obj6 = this.A04;
                obj10 = this.A02;
                obj9 = this.A01;
                str2 = this.A06;
                obj7 = this.A05;
                i2 = 5;
                return new C29051DmD(obj9, obj8, obj6, obj7, obj10, str2, interfaceC09350Kg, i2);
            case 6:
                obj9 = this.A01;
                obj8 = this.A03;
                obj6 = this.A04;
                str2 = this.A06;
                obj7 = this.A05;
                obj10 = this.A02;
                i2 = 6;
                return new C29051DmD(obj9, obj8, obj6, obj7, obj10, str2, interfaceC09350Kg, i2);
            case 7:
                obj6 = this.A04;
                obj10 = this.A02;
                obj7 = this.A05;
                str2 = this.A06;
                obj8 = this.A03;
                obj9 = this.A01;
                i2 = 7;
                return new C29051DmD(obj9, obj8, obj6, obj7, obj10, str2, interfaceC09350Kg, i2);
            default:
                obj8 = this.A03;
                str2 = this.A06;
                obj6 = this.A04;
                obj10 = this.A02;
                obj7 = this.A05;
                obj9 = this.A01;
                i2 = 8;
                return new C29051DmD(obj9, obj8, obj6, obj7, obj10, str2, interfaceC09350Kg, i2);
        }
        C29051DmD c29051DmD = new C29051DmD(obj3, obj5, obj4, obj2, str, interfaceC09350Kg, i);
        c29051DmD.A02 = obj;
        return c29051DmD;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29051DmD) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x0182, code lost:
    
        if (r14 == r1) goto L242;
     */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0280 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objA00;
        List list;
        C4BV c4bvA01;
        InterfaceC30044E6h interfaceC30044E6h;
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener;
        Context context;
        Object objA002 = obj;
        switch (this.f1471$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA002);
                    list = (List) this.A01;
                    Object obj2 = this.A05;
                    String str = this.A06;
                    this.A03 = list;
                    this.A00 = 1;
                    objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22550AnU(obj2, str, null, 0));
                    break;
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    list = (List) this.A03;
                    C0AX.A01(objA002);
                }
                list.addAll((Collection) objA002);
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A04;
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A02(this.A01);
                AbstractC36680HbT.A00((C36624HaZ) this.A02, c36443HSz.A01(), interfaceC44543KyP);
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA002);
                    sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) this.A03;
                    context = (Context) this.A04;
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A05;
                    this.A01 = sendToMetaAiActionDrawerListener;
                    this.A02 = context;
                    this.A00 = 1;
                    objA002 = SendToMetaAiActionDrawerListener.A00(context, sendToMetaAiActionDrawerListener, abstractC187088rA, this);
                    if (objA002 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    context = (Context) this.A02;
                    sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) this.A01;
                    C0AX.A01(objA002);
                }
                String str2 = this.A06;
                C24750yX.A0G(str2, 1);
                XmaPreviewMetadata xmaPreviewMetadata = new XmaPreviewMetadata();
                xmaPreviewMetadata.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                SendToMetaAiActionDrawerListener.A01(context, sendToMetaAiActionDrawerListener, new OnThreadOpenSendMessageParamsMetadata(null, null, xmaPreviewMetadata, true, AbstractC22352AkD.A0k(3), null, null, null, (String) objA002, null, "GEN_AI_ASSISTANT", null, null, null, null, null, null, null, null, null, null, null));
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                FbUserSession fbUserSessionA02 = C1BN.A02();
                NNI nni = (NNI) AbstractC165617oR.A0o(this.A05);
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A04;
                nni.A03(abstractC36523HXa.A00, fbUserSessionA02, this.A06, C29979E3u.A00(abstractC36523HXa, this.A01, this.A03, this.A02, 17));
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA002);
                    C4D0 c4d0 = (C4D0) this.A02;
                    C22380Akg c22380Akg = new C22380Akg(this.A01, this.A03, (InterfaceC09350Kg) null, 12);
                    C0AR c0ar = C0AR.A00;
                    Integer num = C0RG.A00;
                    C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c22380Akg, c4d0);
                    c4bvA01 = AbstractC42681u7.A01(num, c0ar, new C22380Akg(this.A05, this.A03, (InterfaceC09350Kg) null, 13), c4d0);
                    this.A02 = c4bvA01;
                    this.A00 = 1;
                    objA002 = c122715q4A01.AAi(this);
                    if (objA002 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            interfaceC30044E6h = (InterfaceC30044E6h) this.A02;
                            C0AX.A01(objA002);
                            InterfaceC30044E6h interfaceC30044E6h2 = (InterfaceC30044E6h) objA002;
                            if (!(interfaceC30044E6h instanceof C23971BVk) && (interfaceC30044E6h2 instanceof C23971BVk)) {
                                ViewModel viewModel = (ViewModel) this.A03;
                                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C43316Kd8(viewModel, this.A04, this.A06, ((C23971BVk) interfaceC30044E6h).A00, ((C23971BVk) interfaceC30044E6h2).A00, null, 0), ViewModelKt.getViewModelScope(viewModel), 2);
                                return C0Es.A00;
                            }
                            AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                            C22494AmY c22494AmY = new C22494AmY(this.A03, null, 46);
                            this.A02 = null;
                            this.A00 = 3;
                            objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22494AmY);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA002);
                        return C0Es.A00;
                    }
                    c4bvA01 = (C4BV) this.A02;
                    C0AX.A01(objA002);
                }
                InterfaceC30044E6h interfaceC30044E6h3 = (InterfaceC30044E6h) objA002;
                this.A02 = interfaceC30044E6h3;
                this.A00 = 2;
                Object objAAi = c4bvA01.AAi(this);
                if (objAAi != c0ay) {
                    interfaceC30044E6h = interfaceC30044E6h3;
                    objA002 = objAAi;
                    InterfaceC30044E6h interfaceC30044E6h22 = (InterfaceC30044E6h) objA002;
                    if (!(interfaceC30044E6h instanceof C23971BVk)) {
                    }
                    AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                    C22494AmY c22494AmY2 = new C22494AmY(this.A03, null, 46);
                    this.A02 = null;
                    this.A00 = 3;
                    objA00 = AbstractC42681u7.A00(this, abstractC63382trA002, c22494AmY2);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                return c0ay;
            case 4:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                C4KY c4ky = (C4KY) this.A02;
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08((Context) this.A04);
                FbUserSession fbUserSession = (FbUserSession) this.A05;
                String str3 = this.A06;
                c95214d3A08.A09(fbUserSession, new C28014DIl(c4ky, 16), new C28018DIp(c4ky, 15), (InterfaceC89604Fx) this.A01, str3, C273418w.A0E(((C27573Cxr) this.A03).A00));
                C22410AlA c22410AlA = new C22410AlA(str3, c95214d3A08, 28);
                this.A00 = 1;
                objA00 = AbstractC85313yE.A00(this, c22410AlA, c4ky);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                Context context2 = (Context) this.A04;
                ImmutableSet immutableSetA08 = ImmutableSet.A08((ImmutableCollection) this.A02);
                C24750yX.A0C(immutableSetA08);
                StringBuilder sb = (StringBuilder) this.A01;
                String string = sb.length() == 0 ? this.A06 : sb.toString();
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) this.A05;
                this.A00 = 1;
                objA00 = AdvancedCryptoThreadOpener.A00(context2, advancedCryptoThreadOpener, enumC28021Bz, immutableSetA08, string, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                Context context3 = (Context) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A03;
                C40962JZr c40962JZr = (C40962JZr) this.A04;
                C37781kC c37781kC = (C37781kC) AbstractC165617oR.A0o(this.A02);
                String str4 = this.A06;
                Number number = (Number) this.A05;
                if (context3 != null && str4 != null && number != null) {
                    int iA04 = AbstractC81593qX.A04(C18N.A0F(context3), 240.0f);
                    float fFloatValue = iA04 / number.floatValue();
                    c37781kC.A0E(null, null, DTX.A00, AbstractC165607oQ.A11(), AbstractC22354AkF.A0s(), Float.valueOf(fFloatValue), Integer.valueOf(iA04), null, AbstractC93724aA.A00(281), context3.getString(2132035603), AbstractC10760Rg.A0Z("fb-messenger://ai_lookup_entity/", AbstractC10760Rg.A0Z("?serialized_unified_response=", URLEncoder.encode(AbstractC41098Jc7.A00(c40962JZr), "UTF-8"))), c40962JZr.A0A, c40962JZr.A03, str4, "image/jpeg", null, 3043, threadKey.A01);
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(C6HV.A17, 3, true), C5VZ.A07, "GooglePhotos");
                try {
                    C0MD c0md = new C0MD();
                    FragmentActivity fragmentActivity = (FragmentActivity) this.A04;
                    C0MD.A05(fragmentActivity, (Uri) this.A02, c0md, null, null);
                    Uri uriFromFile = Uri.fromFile(c0md.A0A());
                    C32994Fgt c32994Fgt = (C32994Fgt) C273318u.A05(fragmentActivity, 100992);
                    C24750yX.A0F(uriFromFile);
                    C5VS c5vsA00 = c32994Fgt.A00(uriFromFile, uriFromFile, this.A06);
                    c5vsA00.A09(mediaResourceSendSource);
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                    C142436lS c142436lS = ((C22572Anr) this.A03).A01;
                    if (c142436lS == null) {
                        C24750yX.A0O("montageEditItemBundleCreator");
                        throw C0RU.createAndThrow();
                    }
                    Bundle bundleA00 = c142436lS.A00(mediaResourceA0p);
                    bundleA00.putSerializable(C18M.A00(19), false);
                    C22572Anr c22572Anr = (C22572Anr) this.A03;
                    C22572Anr.A01(c22572Anr.A0B.A04(fragmentActivity, (ThreadKey) this.A01, c22572Anr.A0C), bundleA00, fragmentActivity, (C22572Anr) this.A03);
                    return C0Es.A00;
                } catch (FileNotFoundException unused) {
                    C78333kU.A00.A04(AbstractC36434HSp.A00(78), "error copying file from thirdparty", null);
                    return C0Es.A00;
                }
            default:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(AbstractC81153pm.A00(new C22410AlA(this.A06, this.A03, 36), C5U8.A00));
                OIB oib = new OIB(1, this.A02, this.A01, this.A04, this.A03, this.A05);
                this.A00 = 1;
                objA00 = interfaceC17500kWA01.collect(oib, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29051DmD(Object obj, Object obj2, Object obj3, Object obj4, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1471$t = i;
        this.A04 = obj;
        this.A05 = obj2;
        this.A06 = str;
        this.A01 = obj3;
        this.A03 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29051DmD(Context context, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1471$t = 0;
        this.A01 = list;
        this.A05 = context;
        this.A06 = str;
        this.A04 = interfaceC44543KyP;
        this.A02 = c36624HaZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29051DmD(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1471$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A06 = str;
        this.A05 = obj4;
        this.A02 = obj5;
    }
}

package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.rsys.state.gen.State;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.EnumMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qW */
/* loaded from: classes5.dex */
public final class C186728qW extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f456$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C186728qW(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f456$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x010a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0292  */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.6xr, X.7mI] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.8mW, android.view.GestureDetector] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC12750aj interfaceC12750aj;
        Boolean bool;
        Message message;
        ThreadKey threadKey;
        C201579hQ c201579hQ;
        Function0 function0;
        State stateA00;
        int i;
        boolean z;
        boolean z2;
        C113955Wf c113955Wf;
        Integer num;
        Integer num2;
        BTI bti;
        switch (this.f456$t) {
            case 0:
                return AbstractC42681u7.A02(null, null, new C22390Akq(this.A00, this.A02, null, 6), (C4D0) this.A01, 3);
            case 1:
                C27075CoS c27075CoS = (C27075CoS) obj;
                C24750yX.A0G(c27075CoS, 0);
                Object obj2 = c27075CoS.A00;
                C24750yX.A0B(obj2);
                C1512972b c1512972b = (C1512972b) this.A02;
                FbUserSession fbUserSession = c1512972b.A00;
                C147186tn c147186tn = c1512972b.A0C;
                boolean z3 = c1512972b.A0D;
                C70H c70h = c1512972b.A09;
                ThreadKey threadKey2 = c1512972b.A01;
                C4H5 c4h5 = (C4H5) this.A00;
                if (!(obj2 instanceof C25843CGl)) {
                    return null;
                }
                InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
                C24750yX.A0C(interfaceC22548AnS);
                return new IR9(null, null, null, null, null, null, fbUserSession, null, threadKey2, null, interfaceC22548AnS, C9Y7.A03, c4h5, null, null, C17700kr.A00, z3, c70h.A07, true);
            case 2:
                C177418Ux c177418Ux = (C177418Ux) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                FbUserSession fbUserSession2 = c177418Ux.A01;
                C181488gO c181488gO = c177418Ux.A02;
                C8V5 c8v5 = (C8V5) this.A00;
                C0X0 c0x0 = c177418Ux.A00;
                if (c0x0 == null || (message = c181488gO.A03) == null || (threadKey = message.A0V) == null || !C2TH.A09(c181488gO.A05)) {
                    C273418w c273418wA00 = C27791Ba.A00(AbstractC480329m.A00(c479229a), 99999);
                    if ((c181488gO.A02 != null || c181488gO.A03()) && c8v5.A00()) {
                        AbstractC272018e.A05(99845);
                        new GBJ(fbUserSession2, AbstractC480329m.A00(c479229a)).A00(AbstractC480329m.A00(c479229a));
                    } else {
                        C138236df c138236df = (C138236df) AbstractC29061Hl.A06(fbUserSession2, 67155);
                        Message message2 = c181488gO.A03;
                        C24750yX.A0B(message2);
                        c138236df.A02(EnumC125845w6.A07, null, message2);
                        C138716ed c138716ed = (C138716ed) AbstractC272018e.A05(68354);
                        InterfaceC22304AjR interfaceC22304AjR = message2.A09;
                        C118265hN c118265hNBG0 = interfaceC22304AjR != null ? interfaceC22304AjR.BG0() : null;
                        if (c138716ed.A02(fbUserSession2, c118265hNBG0)) {
                            CHG chg = MigBottomSheetDialogFragment.A00;
                            AbstractC203359ke.A00(c0x0, c118265hNBG0, message2.A0V, new AEM(fbUserSession2, c273418wA00, c479229a, c177418Ux, c181488gO));
                        } else {
                            ((GDE) C273418w.A0D(c273418wA00)).A02(AbstractC480329m.A00(c479229a), AbstractC157347Zq.A00(fbUserSession2, message2, c181488gO.A05), NavigationTrigger.A00(C51R.A5s, "forward_gutter"), false);
                        }
                    }
                } else {
                    C8YU c8yu = c181488gO.A04;
                    if (!c8yu.A02("public_channels_is_user_subscribed")) {
                        C272118f.A01(68126);
                        AbstractC272018e.A05(68575);
                        C118315hS.A08(1, 9, threadKey.A04);
                        C157627aL.A00(c0x0, threadKey, c8yu.A01("thread_entrypoint", ""));
                    }
                }
                return C0Es.A00;
            case 3:
                C146156s1 c146156s1 = (C146156s1) this.A02;
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                ?? r3 = c146156s1.A03;
                if (r3 instanceof InterfaceC162957jf) {
                    ((InterfaceC162957jf) r3).D6b((View) this.A01);
                }
                r3.onTouchEvent((MotionEvent) this.A00);
                return C0Es.A00;
            case 4:
                C146156s1 c146156s12 = (C146156s1) this.A02;
                C146146rz c146146rz = (C146146rz) this.A00;
                AtomicBoolean atomicBoolean = (AtomicBoolean) ((C2JG) this.A01).A00();
                InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                int iIntValue = c146146rz.A08.intValue();
                if (iIntValue == 1) {
                    C144976pi c144976pi = c146156s12.A0G;
                    InterfaceC22249AiT interfaceC22249AiT = c146156s12.A0O;
                    C24750yX.A0G(interfaceC22249AiT, 0);
                    if (interfaceC22249AiT.Awd().Ar6()) {
                        c144976pi.A00.AFN(false);
                    } else {
                        c146156s12.A04.A05(0, atomicBoolean.get());
                    }
                } else if (iIntValue == 3 && (c201579hQ = c146146rz.A06) != null) {
                    function0 = c201579hQ.A02;
                    function0.invoke();
                }
                return C0Es.A00;
            case 5:
                C149636y2 c149636y2 = (C149636y2) obj;
                C140636i0 c140636i0 = (C140636i0) this.A02;
                InterfaceC12750aj interfaceC12750aj2 = c140636i0.A0w;
                interfaceC12750aj = interfaceC12750aj2;
                if (interfaceC12750aj2 != null) {
                    c149636y2.A0B = interfaceC12750aj2;
                    c149636y2.A03((C149666y5) ((AbstractC22421AlL) c140636i0).A12.getValue());
                    c149636y2.A02(c140636i0.A0d);
                    c149636y2.A01(c140636i0.A07);
                    c149636y2.A04 = ((AbstractC22421AlL) c140636i0).A0k;
                    c149636y2.A02 = c140636i0.A0K();
                    c149636y2.A09 = ((AbstractC22421AlL) c140636i0).A0r;
                    Context context = c140636i0.A02;
                    C0X0 c0x02 = c140636i0.A06;
                    ThreadKey threadKey3 = ((AbstractC22421AlL) c140636i0).A0a;
                    c149636y2.A03 = new C149676y6(context, c0x02, threadKey3);
                    c149636y2.A08 = c140636i0.A0X();
                    c149636y2.A00(((C113775Vj) this.A01).A00(threadKey3, false));
                    boolean z4 = c140636i0.A0z;
                    Boolean boolValueOf = Boolean.valueOf(z4);
                    bool = boolValueOf;
                    if (boolValueOf != null) {
                        c149636y2.A0C = z4;
                        c149636y2.A07 = (C149686y7) this.A00;
                        return new C149696y8(c149636y2);
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(interfaceC12750aj);
                throw C0RU.createAndThrow();
            case 6:
                C149866yP c149866yP = (C149866yP) obj;
                ?? r0 = (C149526xr) this.A00;
                interfaceC12750aj = r0;
                if (r0 != 0) {
                    c149866yP.A04 = r0;
                    C140636i0 c140636i02 = (C140636i0) this.A02;
                    ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                    ?? r2 = c140636i02.A07;
                    bool = r2;
                    if (r2 != 0) {
                        c149866yP.A01 = r2;
                        ThreadKey threadKey4 = ((AbstractC22421AlL) c140636i02).A0a;
                        if (threadKey4 == null) {
                            Preconditions.checkNotNull(threadKey4);
                            throw C0RU.createAndThrow();
                        }
                        c149866yP.A02 = threadKey4;
                        c149866yP.A03 = c140636i02.A0K();
                        int iA00 = ((C113775Vj) this.A01).A00(threadKey4, false);
                        Integer numValueOf = Integer.valueOf(iA00);
                        if (numValueOf == null) {
                            Preconditions.checkNotNull(numValueOf);
                            throw C0RU.createAndThrow();
                        }
                        c149866yP.A00 = iA00;
                        c149866yP.A05 = Long.valueOf(c140636i02.A01);
                        return new C6yQ(c149866yP);
                    }
                    Preconditions.checkNotNull(bool);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(interfaceC12750aj);
                throw C0RU.createAndThrow();
            case 7:
                Handler handler = (Handler) this.A01;
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                handler.postDelayed((Runnable) c1075453g.A00, AbstractC08010Dg.A01.A09(50L, 800L));
                return C0Es.A00;
            case 8:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                if (abstractC186988qx != null && (stateA00 = C8QV.A00(abstractC186988qx)) != null && ((i = stateA00.callState) == 4 || i == 0)) {
                    ((Function0) ((C03G) this.A01).element).invoke();
                    ((Function0) ((C03G) this.A02).element).invoke();
                    function0 = (Function0) ((C03G) this.A00).element;
                    function0.invoke();
                }
                return C0Es.A00;
            case 9:
                C173928Ad c173928Ad = (C173928Ad) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                C167107rj c167107rj = c173928Ad.A04;
                InterfaceC21908AcS interfaceC21908AcS = c173928Ad.A05;
                C6BA c6ba = c173928Ad.A03;
                C173948Af c173948Af = (C173948Af) this.A00;
                EnumMap enumMap = new EnumMap(C9Y6.class);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
                Class<?> cls = interfaceC164647mX.getClass();
                if (!C24750yX.areEqual(cls, C113955Wf.class) || (bti = ((C113955Wf) interfaceC164647mX).A03) == null) {
                    z = false;
                    if (C24750yX.areEqual(cls, C113955Wf.class) || (num2 = ((C113955Wf) interfaceC164647mX).A09) == null) {
                        z2 = false;
                        if (!z && !z2) {
                            if (C24750yX.areEqual(cls, C113955Wf.class) || (num = (c113955Wf = (C113955Wf) interfaceC164647mX).A09) == null || num.intValue() != 12) {
                                if (stickerPackMetadataA0g != null) {
                                    C24750yX.areEqual(stickerPackMetadataA0g.A04, "");
                                }
                                DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(AbstractC480329m.A00(c479229a2), 0);
                                c173948Af.A00 = AbstractC93734aB.A1C(dialogC39082Ift);
                                C41681s6 c41681s6AgU = c479229a2.AgU();
                                LithoView lithoView = new LithoView(c41681s6AgU);
                                lithoView.A10(c167107rj.A01(c41681s6AgU, c6ba, c173948Af, interfaceC21908AcS, enumMap));
                                dialogC39082Ift.setContentView(lithoView);
                                dialogC39082Ift.A05(0.0f);
                                dialogC39082Ift.show();
                            } else {
                                List list = c113955Wf.A0G;
                                if (list.size() == 1) {
                                    InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) ((C186418px) list.get(0)).A00;
                                    if (!C24750yX.areEqual(interfaceC1519178w.getClass(), C130906Du.class) || !"xma_view_messenger_community_event".equals(((C130906Du) interfaceC1519178w).A06)) {
                                    }
                                }
                            }
                        }
                    } else {
                        int iIntValue2 = num2.intValue();
                        z2 = true;
                        if (iIntValue2 != 10) {
                        }
                        if (!z) {
                            if (C24750yX.areEqual(cls, C113955Wf.class)) {
                                if (stickerPackMetadataA0g != null) {
                                }
                                DialogC39082Ift dialogC39082Ift2 = new DialogC39082Ift(AbstractC480329m.A00(c479229a2), 0);
                                c173948Af.A00 = AbstractC93734aB.A1C(dialogC39082Ift2);
                                C41681s6 c41681s6AgU2 = c479229a2.AgU();
                                LithoView lithoView2 = new LithoView(c41681s6AgU2);
                                lithoView2.A10(c167107rj.A01(c41681s6AgU2, c6ba, c173948Af, interfaceC21908AcS, enumMap));
                                dialogC39082Ift2.setContentView(lithoView2);
                                dialogC39082Ift2.A05(0.0f);
                                dialogC39082Ift2.show();
                            }
                        }
                    }
                } else {
                    z = true;
                    if (bti.A01 == null) {
                    }
                    if (C24750yX.areEqual(cls, C113955Wf.class)) {
                        z2 = false;
                        if (!z) {
                        }
                    }
                }
                return C0Es.A00;
            case 10:
                C1508770g c1508770g = (C1508770g) obj;
                C24750yX.A0G(c1508770g, 0);
                AnonymousClass709 anonymousClass709 = AnonymousClass709.A0K;
                EnumC149266xR enumC149266xR = EnumC149266xR.A0C;
                C168167tm c168167tm = new C168167tm();
                C186848qi c186848qi = (C186848qi) this.A02;
                List listA0C = AbstractC061004r.A0C(new C149336xY[]{C186848qi.A01(enumC149266xR, c168167tm, new C187258rT(c186848qi, 8)), C186848qi.A01(EnumC149266xR.A0S, new C149316xW(), new C187438rn(34, this.A00, this.A01))});
                Object objA08 = c186848qi.A00;
                if (objA08 == null) {
                    objA08 = c186848qi.A08();
                }
                c1508770g.A00(anonymousClass709, AbstractC12100Xa.A0e(((InterfaceC22255Aib) objA08).B24(), listA0C));
                return C0Es.A00;
            case 11:
                AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                anonymousClass706.A01(C5W3.A0I, C186848qi.A02(AnonymousClass709.A0n, new C167987tU(), new C187348rc(22, this.A01, this.A00, this.A02)), new InterfaceC22152Agc[0]);
                return C0Es.A00;
            default:
                C1508770g c1508770g2 = (C1508770g) obj;
                C24750yX.A0G(c1508770g2, 0);
                AnonymousClass709 anonymousClass7092 = AnonymousClass709.A0R;
                C186848qi c186848qi2 = (C186848qi) this.A02;
                Object objA082 = c186848qi2.A00;
                if (objA082 == null) {
                    objA082 = c186848qi2.A08();
                }
                c1508770g2.A01(anonymousClass7092, AbstractC061004r.A0C(new InterfaceC165467o1[]{((InterfaceC22255Aib) objA082).AcV(), (InterfaceC165467o1) this.A01, (InterfaceC165467o1) this.A00, C7s9.A0C, C1508970i.A02}));
                return C0Es.A00;
        }
    }
}

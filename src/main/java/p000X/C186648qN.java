package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.AfterThreadViewInitialRenderEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qN */
/* loaded from: classes5.dex */
public final class C186648qN extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f447$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186648qN(Object obj, int i) {
        super(0);
        this.f447$t = i;
        this.A00 = obj;
    }

    public static Object A00(ThreadKey threadKey, C144316oc c144316oc) {
        Object objA03;
        long j;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = c144316oc.A0i;
        if (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0U) {
            return null;
        }
        C144316oc.A02(c144316oc);
        FbUserSession fbUserSession = c144316oc.A0P;
        if (C24750yX.areEqual(C18O.A0g(threadKey), C34781ei.A0E(fbUserSession))) {
            objA03 = C1CO.A08();
            j = 36321052368585827L;
        } else {
            objA03 = C1CO.A03();
            j = 72340662447904447L;
        }
        if (!C18N.A1X(objA03, j)) {
            return null;
        }
        Context context = c144316oc.A0L;
        LifecycleOwner viewLifecycleOwner = c144316oc.A0Q.getViewLifecycleOwner();
        MailboxThreadSourceKey mailboxThreadSourceKey = c144316oc.A0u;
        return AbstractC33121bL.A02(new BSZ(context, c144316oc.A0M, viewLifecycleOwner, fbUserSession, threadViewAiBotParamsMetadata, c144316oc.A0p, c144316oc.A0q, mailboxThreadSourceKey, c144316oc.A0w));
    }

    public static Object A01(C186648qN c186648qN) {
        C8GI c8gi = (C8GI) ((ActiveCallControls) c186648qN.A00).A12.getValue();
        boolean z = !((C189728wg) C273418w.A0D(c8gi.A0Y)).A01(c8gi.A07);
        ((C209419xX) C273418w.A0D(c8gi.A0X)).A02(z, C0RG.A0Y);
        ((C190238xc) C273418w.A0D(c8gi.A0Z)).A03(z);
        C8GI.A08(c8gi).A0A(C0RG.A00);
        C0M4 c0m4 = c8gi.A0b.A00;
        ((InterfaceC22288Aj8) c0m4.get()).Bgi(z);
        ((InterfaceC22288Aj8) c0m4.get()).BfP("TOGGLE_RAISE_HAND");
        return C0Es.A00;
    }

    public static Object A02(C186648qN c186648qN) {
        C146156s1 c146156s1 = (C146156s1) c186648qN.A00;
        InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
        C144816pR c144816pR = c146156s1.A0C;
        C24750yX.A0G(c146156s1.A0O, 0);
        C0X0 c0x0BjJ = c144816pR.A0J.BjJ();
        if (c0x0BjJ != null) {
            C170487xg c170487xg = new C170487xg();
            c144816pR.A0N.A01(null, 4L, 18L);
            Boolean bool = c144816pR.A06;
            Boolean boolA0K = AnonymousClass001.A0K();
            c170487xg.D9Q(c144816pR.A0C, c0x0BjJ, c144816pR.A0D, c144816pR.A0H, EnumC170457xd.A03, c144816pR.A00, C24750yX.areEqual(bool, boolA0K) ? 0L : c144816pR.A02);
            C144816pR.A00(c144816pR, null, null, null, null, boolA0K, null);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04ef  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableList immutableList;
        boolean z;
        boolean z2;
        InterfaceC22146AgW interfaceC22146AgW;
        AwE awE;
        InterfaceC163107ju interfaceC163107ju;
        switch (this.f447$t) {
            case 0:
                return AbstractC29061Hl.A02(((C179908d1) this.A00).A00, 66657);
            case 1:
                return AbstractC29061Hl.A02(((C179908d1) this.A00).A00, 16585);
            case 2:
                return AbstractC29061Hl.A02(((C179908d1) this.A00).A00, 132626);
            case 3:
                return AbstractC29061Hl.A02(((C179908d1) this.A00).A00, 69128);
            case 4:
                C144386ok c144386ok = (C144386ok) this.A00;
                return C7XY.A00(c144386ok.A00, c144386ok.A01, c144386ok.A02, c144386ok.A03, c144386ok.A04, c144386ok.A05, c144386ok.A06);
            case 5:
            case 6:
            default:
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A00)).AcD(C1DO.A0A, 36313789589233353L));
            case 7:
                C146156s1 c146156s1 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                Object obj = c146156s1.A03;
                if (obj instanceof InterfaceC162947je) {
                    Capabilities capabilitiesAe2 = c146156s1.A0O.Ae2();
                    C24750yX.A0C(capabilitiesAe2);
                    ((InterfaceC162947je) obj).CxB(capabilitiesAe2);
                }
                return new C2JO(new C8sD(19));
            case 8:
                return AbstractC40711qG.A00(((C479229a) this.A00).A06.A0C);
            case 9:
                C146156s1 c146156s12 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                return AbstractC29061Hl.A06(c146156s12.A00, 68870);
            case 10:
                ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A00;
                return (threadThemeInfo == null || (immutableList = threadThemeInfo.A0b) == null) ? C17700kr.A00 : immutableList;
            case 11:
                return A02(this);
            case 12:
                C146156s1 c146156s13 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw3 = C146156s1.A0m;
                C144816pR.A00(c146156s13.A0C, null, null, null, null, AnonymousClass001.A0K(), null);
                return C0Es.A00;
            case 13:
                return Boolean.valueOf(!((List) this.A00).isEmpty());
            case 14:
                C146156s1 c146156s14 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw4 = C146156s1.A0m;
                return new C147666uc(c146156s14.A05, c146156s14.A0W, c146156s14.A0V);
            case 15:
                C146156s1 c146156s15 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw5 = C146156s1.A0m;
                C5OA c5oa = c146156s15.A08;
                if (c5oa != null) {
                    return c5oa.A00;
                }
                return null;
            case 16:
                C144316oc c144316oc = (C144316oc) this.A00;
                int i = C144316oc.A18;
                AbstractC142366lK abstractC142366lK = (AbstractC142366lK) c144316oc.A12.getValue();
                if (abstractC142366lK != null && (awE = abstractC142366lK.A05) != null) {
                    AwE.A03(awE, false, false, false);
                }
                return C0Es.A00;
            case 17:
                AbstractC272018e.A05(68550);
                C144316oc c144316oc2 = (C144316oc) this.A00;
                int i2 = C144316oc.A18;
                FbUserSession fbUserSession = c144316oc2.A0P;
                Context context = c144316oc2.A0L;
                ThreadKey threadKey = c144316oc2.A0b;
                if (!c144316oc2.A14) {
                    z = C18N.A1X(C1CO.A08(), 36326163375545308L);
                }
                return C210209zV.A00(context, fbUserSession, (C146096ru) AbstractC29061Hl.A06(fbUserSession, 67751), threadKey, new C205799pX(c144316oc2), z, c144316oc2.A13);
            case 18:
                if (C144316oc.A08((C144316oc) this.A00)) {
                    return AbstractC272018e.A05(68021);
                }
                return null;
            case 19:
                C144316oc c144316oc3 = (C144316oc) this.A00;
                int i3 = C144316oc.A18;
                Context context2 = c144316oc3.A0L;
                C41681s6 c41681s6 = c144316oc3.A0Z;
                C6BA c6ba = c144316oc3.A0l;
                C62082rd c62082rd = c144316oc3.A0Q;
                LifecycleOwner lifecycleOwner = c144316oc3.A0O;
                InterfaceC90084Ig interfaceC90084Ig = c144316oc3.A0w;
                ThreadKey threadKey2 = c144316oc3.A0b;
                MailboxThreadSourceKey mailboxThreadSourceKey = c144316oc3.A0u;
                FbUserSession fbUserSession2 = c144316oc3.A0P;
                final C137236bs c137236bs = c144316oc3.A0o;
                return new C144576p3(context2, c144316oc3.A0N, lifecycleOwner, c144316oc3.A0d, fbUserSession2, c62082rd, c144316oc3.A0R, c41681s6, threadKey2, c144316oc3.A0k, c6ba, c144316oc3.A0q, c144316oc3.A0r, c144316oc3.A0s, c144316oc3.A0t, new C144566p2(new InterfaceC22063Aez(c137236bs) { // from class: X.6p1
                    public final C137236bs A00;

                    {
                        this.A00 = c137236bs;
                    }

                    @Override // p000X.InterfaceC22063Aez
                    public void A86() {
                        AbstractC167517se.A02(this.A00, new AfterThreadViewInitialRenderEvent());
                    }
                }, c144316oc3.A0n), mailboxThreadSourceKey, c144316oc3.A0v, interfaceC90084Ig, (C21450ANe) c144316oc3.A0z.getValue(), c144316oc3.A0c);
            case 20:
                C144316oc c144316oc4 = (C144316oc) this.A00;
                int i4 = C144316oc.A18;
                ThreadKey threadKey3 = c144316oc4.A0b;
                if (threadKey3.A13()) {
                    return A00(threadKey3, c144316oc4);
                }
                return null;
            case 21:
                C140636i0 c140636i0 = (C140636i0) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                AbstractC90674Kz abstractC90674Kz = c140636i0.A08;
                C24750yX.A0G(abstractC90674Kz, 1);
                return abstractC90674Kz.A00(68594);
            case 22:
                final C74R c74r = (C74R) this.A00;
                return new InterfaceC163057jp() { // from class: X.74S
                    @Override // p000X.InterfaceC163057jp
                    public void CFI(ThreadKey threadKey4, InterfaceC164647mX interfaceC164647mX) {
                        c74r.A00.A01.A1Z();
                    }
                };
            case 23:
                return new C77b((C74R) this.A00);
            case 24:
                InterfaceC163977lN interfaceC163977lN = (InterfaceC163977lN) this.A00;
                if ((interfaceC163977lN instanceof InterfaceC163107ju) && (interfaceC163107ju = (InterfaceC163107ju) interfaceC163977lN) != null) {
                    interfaceC163107ju.CrH(2);
                }
                return C0Es.A00;
            case 25:
                Context context3 = ((C144796pP) this.A00).A00;
                ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) C273318u.A05(context3, 66153);
                C135946Yz c135946Yz = new C135946Yz(context3);
                c135946Yz.A00(threadViewColorScheme);
                return c135946Yz;
            case 26:
                return new C6Z0(0.5f, 0.5f, ((C144796pP) this.A00).A00.getResources().getDimensionPixelSize(2132344944) * 0.5f, Float.MAX_VALUE);
            case 27:
                return ((EBO) this.A00).getText().toString();
            case 28:
                return Integer.valueOf(((EBO) this.A00).BCr().A01);
            case 29:
                return Integer.valueOf(((EBO) this.A00).BCr().A00);
            case 30:
                final AnonymousClass723 anonymousClass723 = (AnonymousClass723) this.A00;
                return new AbstractC201279go() { // from class: X.725
                    @Override // p000X.AbstractC201279go
                    public void A00() {
                        anonymousClass723.A00.ARc(new WriteWithAiLoggingEvent(C70z.A0B));
                    }

                    @Override // p000X.AbstractC201279go
                    public boolean A01(AnonymousClass724 anonymousClass724) {
                        C24750yX.A0G(anonymousClass724, 0);
                        AnonymousClass723 anonymousClass7232 = anonymousClass723;
                        if (anonymousClass724 != AnonymousClass724.A05) {
                            return false;
                        }
                        String str = (String) anonymousClass7232.A04.invoke();
                        int iA01 = AnonymousClass001.A01(anonymousClass7232.A03.invoke());
                        int iA012 = AnonymousClass001.A01(anonymousClass7232.A02.invoke());
                        anonymousClass7232.A00.ARc(new WriteWithAiEntryPointEvent(C70z.A0B, C24750yX.A05(str, iA01, iA012), str, iA01, iA012, true));
                        return true;
                    }
                };
            case 31:
                C138826ep c138826ep = C138816eo.A05;
                C138766ei c138766ei = (C138766ei) this.A00;
                return Boolean.valueOf(c138826ep.A01(c138766ei.A00, c138766ei.A01));
            case 32:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C149256xQ c149256xQ = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA.Af7();
                InterfaceC22033AeV interfaceC22033AeV = (InterfaceC22033AeV) c149256xQ.A00().getValue();
                AbstractC272018e.A05(67895);
                return new C173918Ac(interfaceC22349AkA.BIw(), interfaceC22348Ak9Af7, interfaceC22033AeV, new C169497w3(interfaceC22349AkA.AZ5(), interfaceC22349AkA.Ao4(), (InterfaceC22036AeY) c149256xQ.A01().getValue(), interfaceC22348Ak9Af7));
            case 34:
                C272118f.A01(68489);
                C146666sw c146666sw = (C146666sw) C272118f.A01(68494);
                C149256xQ c149256xQ2 = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ2.A0W;
                final ThreadKey threadKeyBIw = interfaceC22349AkA2.BIw();
                boolean zA19 = threadKeyBIw.A19();
                InterfaceC22133AgJ c74h = zA19 ? new C74H(false) : new C87W(false);
                if (threadKeyBIw.A1T()) {
                    FbUserSession fbUserSessionAo4 = interfaceC22349AkA2.Ao4();
                    ThreadSummary threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSessionAo4, 16671)).A05(threadKeyBIw);
                    z2 = threadSummaryA05 == null || ((C2NJ) AbstractC29061Hl.A06(fbUserSessionAo4, 16774)).A0C(threadSummaryA05).booleanValue();
                }
                AbstractC272018e.A05(68014);
                Context contextAZ5 = interfaceC22349AkA2.AZ5();
                C4H5 c4h5Adn = interfaceC22349AkA2.Adn();
                InterfaceC875945w interfaceC875945wAmx = interfaceC22349AkA2.Amx();
                InterfaceC44593KzD interfaceC44593KzD = c149256xQ2.A09;
                C7rK c7rK = new C7rK(interfaceC22349AkA2.Azf());
                AnonymousClass713 anonymousClass713 = (AnonymousClass713) c149256xQ2.AzV().getValue();
                boolean zA1J = threadKeyBIw.A1J();
                if (zA1J) {
                    interfaceC22146AgW = C21404ALk.A00;
                } else {
                    final FbUserSession fbUserSessionAo42 = interfaceC22349AkA2.Ao4();
                    interfaceC22146AgW = new InterfaceC22146AgW(fbUserSessionAo42) { // from class: X.7rM
                        public final C0K4 A00;
                        public final C0K4 A01;

                        {
                            C24750yX.A0G(fbUserSessionAo42, 1);
                            Integer num = C0RG.A01;
                            this.A01 = AnonymousClass016.A00(num, new C186528qB(fbUserSessionAo42, 2));
                            this.A00 = AnonymousClass016.A00(num, new C186528qB(fbUserSessionAo42, 1));
                        }

                        @Override // p000X.InterfaceC22146AgW
                        public InterfaceC22133AgJ AqL() {
                            return (InterfaceC22133AgJ) this.A00.getValue();
                        }

                        @Override // p000X.InterfaceC22146AgW
                        public InterfaceC22133AgJ Awm() {
                            return (InterfaceC22133AgJ) this.A01.getValue();
                        }
                    };
                }
                InterfaceC22146AgW interfaceC22146AgW2 = interfaceC22146AgW;
                C7rP c7rP = (C7rP) AbstractC272018e.A05(68526);
                InterfaceC90084Ig interfaceC90084IgAr1 = interfaceC22349AkA2.Ar1();
                C62082rd c62082rdAo0 = interfaceC22349AkA2.Ao0();
                final FbUserSession fbUserSessionAo43 = interfaceC22349AkA2.Ao4();
                boolean zA00 = C165767og.A00(fbUserSessionAo43, false);
                C74W c74w = new C74W(c74h);
                C24750yX.A0G(fbUserSessionAo43, 1);
                final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionAo43, 68022);
                return new C7rY(contextAZ5, c62082rdAo0, fbUserSessionAo43, threadKeyBIw, c74w, new C7rV(new C22430AlU(13, c149256xQ2, z2)), new C146676sx(c62082rdAo0, fbUserSessionAo43, (C131586Hi) C273418w.A0D(c149256xQ2.A01), new C137236bs(contextAZ5), c4h5Adn, c146666sw), zA1J ? new AIC(fbUserSessionAo43, threadKeyBIw) : new C7rW(threadKeyBIw), c7rP, c4h5Adn, new InterfaceC22133AgJ() { // from class: X.7rQ
                    public final C273418w A00 = C273318u.A00(69095);

                    @Override // p000X.InterfaceC22133AgJ
                    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession3) {
                        return null;
                    }

                    @Override // p000X.InterfaceC22133AgJ
                    public /* bridge */ /* synthetic */ boolean BWl(Object obj2) {
                        boolean zA1S;
                        C186248pg c186248pg;
                        C131036Em c131036Em;
                        boolean z3;
                        C142666lp c142666lp;
                        BTI bti;
                        EnumC113145Sj enumC113145Sj;
                        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj2;
                        C24750yX.A0G(interfaceC164647mX, 0);
                        ThreadKey threadKey4 = threadKeyBIw;
                        if (!threadKey4.A1J() && (((zA1S = threadKey4.A1S()) || threadKey4.A15()) && ((c186248pg = (C186248pg) interfaceC164647mX.B09(C69M.A00)) == null || !c186248pg.A00))) {
                            C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C69U.A00);
                            if (c186288pkA0U != null) {
                                List list = (List) c186288pkA0U.A00;
                                if (!list.isEmpty() && (((C186318pn) list.get(0)).A01 instanceof C7pR)) {
                                    return false;
                                }
                            }
                            if (AbstractC169727wR.A00(interfaceC164647mX) || (!((c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00)) == null || (enumC113145Sj = c131036Em.A01) == null || !EnumC113145Sj.A02.contains(enumC113145Sj)) || AbstractC169577wC.A00(interfaceC164647mX) || AbstractC169577wC.A01(interfaceC164647mX) || AbstractC169707wP.A00(interfaceC164647mX) || (!(!((z3 = interfaceC164647mX instanceof C113955Wf)) || (bti = ((C113955Wf) interfaceC164647mX).A03) == null || bti.A01 == null) || AbstractC174078Aw.A00(interfaceC164647mX) || ((c142666lp = (C142666lp) interfaceC164647mX.B09(C130086Ah.A00)) != null && c142666lp.A00)))) {
                                return false;
                            }
                            if (zA1S && z3) {
                                InterfaceC1519178w interfaceC1519178w = ((C113955Wf) interfaceC164647mX).A04;
                                if (interfaceC1519178w instanceof C130906Du) {
                                    C24750yX.A0K(interfaceC1519178w, AbstractC93724aA.A00(3));
                                    if (C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_live_location_sharing")) {
                                        return false;
                                    }
                                }
                            }
                            if (!AbstractC169757wU.A00(interfaceC164647mX) && ((!(interfaceC164647mX instanceof C6BT) || !C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72341122009078302L)) && !C169567wB.A00.A00(fbUserSessionAo43, interfaceC164647mX) && !(interfaceC164647mX instanceof C142646ln) && !(interfaceC164647mX instanceof C131196Ff) && AbstractC165607oQ.A1Z(interfaceC164647mX) && !C18N.A1X(C273418w.A09(c273418wA02), 36326163374693331L))) {
                                return true;
                            }
                        }
                        return false;
                    }
                }, new C166957rR(fbUserSessionAo43, threadKeyBIw), new InterfaceC22133AgJ(fbUserSessionAo43) { // from class: X.7rS
                    public final FbUserSession A00;
                    public final C273418w A01 = C273318u.A00(69095);

                    {
                        this.A00 = fbUserSessionAo43;
                    }

                    @Override // p000X.InterfaceC22133AgJ
                    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession3) {
                        return null;
                    }

                    @Override // p000X.InterfaceC22133AgJ
                    public /* bridge */ /* synthetic */ boolean BWl(Object obj2) {
                        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj2;
                        C24750yX.A0G(interfaceC164647mX, 0);
                        return (interfaceC164647mX instanceof C6BT) && AbstractC165607oQ.A1Z(interfaceC164647mX) && ((AbstractC187088rA) interfaceC164647mX).B09(C130126Al.A00) == null && C18N.A1X(AbstractC165617oR.A0Q(this.A01), 72341122009012765L);
                    }
                }, (zA1J || zA19 || threadKeyBIw.A1C()) ? C148056vG.A00 : AKA.A00, new C166977rT(), new C166987rU(), interfaceC875945wAmx, interfaceC44593KzD, c7rK, interfaceC22146AgW2, anonymousClass713, interfaceC90084IgAr1, zA00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC22349AkA interfaceC22349AkA3 = ((C149256xQ) this.A00).A0W;
                return new C206649r4(((C1279661a) AbstractC29061Hl.A06(interfaceC22349AkA3.Ao4(), 68556)).Aid(interfaceC22349AkA3.BIw()));
            case 36:
                return new ANS((C206649r4) ((C149256xQ) this.A00).A0F.getValue(), (InterfaceC22189AhI) AbstractC272018e.A05(68603));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new InterfaceC22133AgJ(((C149256xQ) this.A00).A0W.Ao4()) { // from class: X.7oX
                    public final FbUserSession A00;

                    public C165677oX(FbUserSession fbUserSession3) {
                        C24750yX.A0G(fbUserSession3, 1);
                        this.A00 = fbUserSession3;
                    }

                    @Override // p000X.InterfaceC22133AgJ
                    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession3) {
                        return null;
                    }

                    @Override // p000X.InterfaceC22133AgJ
                    public /* bridge */ /* synthetic */ boolean BWl(Object obj2) {
                        C24750yX.A0G((InterfaceC164647mX) obj2, 0);
                        return !C169567wB.A00.A01(this.A00, r3);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C149256xQ c149256xQ3 = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA4 = c149256xQ3.A0W;
                return new C166177pb(interfaceC22349AkA4.Ao4(), c149256xQ3.Af6(), c149256xQ3.A07, interfaceC22349AkA4.AyX(), c149256xQ3.A0N, interfaceC22349AkA4.BDt());
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C3Jk c3Jk = new C3Jk(new C2YD(), C2YE.A00);
                c3Jk.A01(new C187458rp(this.A00, 35));
                return c3Jk.A00();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C150406zI c150406zI = (C150406zI) this.A00;
                final C167397sR c167397sR = new C167397sR(c150406zI.Azf());
                C62082rd c62082rdAo02 = c150406zI.Ao0();
                C24750yX.A0G(c62082rdAo02, 0);
                final C112925Rc c112925Rc = new C112925Rc(c62082rdAo02);
                final ThreadKey threadKeyBIw2 = c150406zI.BIw();
                final HeterogeneousMap heterogeneousMapBIu = c150406zI.BIu();
                final C4H5 c4h5Adn2 = c150406zI.Adn();
                C167657st c167657st = new C167657st(new InterfaceC22181AhA(c112925Rc, threadKeyBIw2, c4h5Adn2, heterogeneousMapBIu, c167397sR) { // from class: X.7ss
                    public final InterfaceC875145m A00;
                    public final ThreadKey A01;
                    public final C4H5 A02;
                    public final HeterogeneousMap A03;
                    public final InterfaceC22181AhA A04;

                    {
                        C24750yX.A0G(threadKeyBIw2, 2);
                        C24750yX.A0G(heterogeneousMapBIu, 3);
                        C24750yX.A0G(c4h5Adn2, 4);
                        this.A00 = c112925Rc;
                        this.A01 = threadKeyBIw2;
                        this.A03 = heterogeneousMapBIu;
                        this.A02 = c4h5Adn2;
                        this.A04 = c167397sR;
                    }

                    @Override // p000X.InterfaceC22181AhA
                    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
                        return 0;
                    }

                    @Override // p000X.InterfaceC22181AhA
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (!(interfaceC164647mX instanceof C5W2)) {
                            return false;
                        }
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0C(contextA00);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        String str = ((C5W2) interfaceC164647mX).A03;
                        C169447vx c169447vx = C169447vx.A03;
                        C24750yX.A0G(fbUserSessionA06, 0);
                        return c169447vx.A04(str) != null || (((InterfaceC77103i2) ((C2A7) C169447vx.A01.A00.get()).A01.get()).BcV(str) && C169447vx.A02(str) && C169447vx.A02(str));
                    }

                    @Override // p000X.InterfaceC22181AhA
                    public void Bud(Context context4, View view, InterfaceC21908AcS interfaceC21908AcS) {
                        C5W0 c5w0;
                        C5W0 c5w02;
                        C24750yX.A0G(context4, 0);
                        C24750yX.A0H(view, 1, interfaceC21908AcS);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (interfaceC164647mX instanceof C5W2) {
                            C5W2 c5w2 = (C5W2) interfaceC164647mX;
                            String str = c5w2.A03;
                            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context4);
                            C169447vx c169447vx = C169447vx.A03;
                            ThreadKey threadKey4 = this.A01;
                            HeterogeneousMap heterogeneousMap = this.A03;
                            String str2 = null;
                            C24750yX.A0G(fbUserSessionA08, 0);
                            if (!C169447vx.A00(c169447vx, threadKey4, heterogeneousMap, str, true)) {
                                InterfaceC22181AhA interfaceC22181AhA = this.A04;
                                if (interfaceC22181AhA.BVO(interfaceC21908AcS)) {
                                    interfaceC22181AhA.Bud(context4, view, interfaceC21908AcS);
                                    return;
                                }
                                return;
                            }
                            String str3 = c5w2.A08;
                            String strA06 = c169447vx.A06(str);
                            if (strA06 != null) {
                                Integer numA04 = c169447vx.A04(str);
                                boolean z3 = numA04 != null;
                                String str4 = null;
                                if (z3 && (str2 = (c5w02 = ((AbstractC187088rA) interfaceC164647mX).A05).A0A) == null) {
                                    str2 = c5w02.A07;
                                    C24750yX.A0C(str2);
                                }
                                if (!c5w2.A0F && (str4 = (c5w0 = ((AbstractC187088rA) interfaceC164647mX).A05).A0A) == null) {
                                    str4 = c5w0.A07;
                                    C24750yX.A0C(str4);
                                }
                                C667330b c667330bA00 = AbstractC68853Di.A00(z3 ? AnonymousClass399.EMOJI_GRID : AnonymousClass399.SINGLE_EMOJI, numA04, strA06, str3, str2, str4, false);
                                c667330bA00.A0Z = this.A02;
                                this.A00.DA5(c667330bA00, AbstractC93724aA.A00(332));
                            }
                        }
                    }
                }, c167397sR);
                C0K4 c0k4AzG = c150406zI.AzG();
                return new C7r6(c167657st, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, false, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                final AnonymousClass713 anonymousClass7132 = (AnonymousClass713) ((C148066vH) this.A00).A02.getValue();
                final AnonymousClass851 anonymousClass851 = (AnonymousClass851) C272118f.A01(67403);
                return new InterfaceC22151Agb(anonymousClass851, anonymousClass7132) { // from class: X.852
                    public final AnonymousClass851 A00;
                    public final AnonymousClass713 A01;

                    {
                        C24750yX.A0G(anonymousClass7132, 1);
                        C24750yX.A0G(anonymousClass851, 2);
                        this.A01 = anonymousClass7132;
                        this.A00 = anonymousClass851;
                    }

                    @Override // p000X.InterfaceC22151Agb
                    public C4ZN AsW(InterfaceC164647mX interfaceC164647mX) {
                        if (this.A01.A02(interfaceC164647mX)) {
                            return this.A00.A00();
                        }
                        return null;
                    }

                    @Override // p000X.InterfaceC22151Agb
                    public boolean D7o(InterfaceC164647mX interfaceC164647mX) {
                        return this.A01.A02(interfaceC164647mX);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C1CO.A08();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C184978mv) this.A00).A00.A00.get())).Ac4(36325330151037199L));
            case 44:
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C174148Bf) this.A00).A00.A00.get())).Ac4(2342161858259401354L));
            case 45:
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C174148Bf) this.A00).A00.A00.get())).Ac4(36318849045510793L));
            case 46:
                AbstractC272018e.A05(147972);
                View view = (View) this.A00;
                return new C176188Kh(view.getContext(), AbstractC175878It.A01(view, "LeaveCallScreenButton"), C8J1.A01(view));
            case 47:
                return new RunnableC21508APk((ActiveCallControls) this.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC175878It.A01((View) this.A00, "ActiveCallControls");
            case 49:
                return A01(this);
        }
    }
}

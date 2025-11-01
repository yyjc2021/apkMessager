package p000X;

import android.content.Context;
import android.text.style.CharacterStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.mapbox.mapboxsdk.C0424R;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8rT */
/* loaded from: classes5.dex */
public final class C187258rT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f483$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C187258rT(Object obj, int i) {
        super(0);
        this.f483$t = i;
        this.A00 = obj;
    }

    public static C86F A00(C187258rT c187258rT) {
        C140626hx c140626hx = (C140626hx) c187258rT.A00;
        C62082rd c62082rdAo0 = c140626hx.Ao0();
        Context contextAZ5 = c140626hx.AZ5();
        ThreadKey threadKeyBIw = c140626hx.BIw();
        MailboxThreadSourceKey mailboxThreadSourceKeyAiY = c140626hx.AiY();
        FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        InterfaceC22278Aiy interfaceC22278AiyAqS = c140626hx.AqS();
        InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
        boolean zBDt = c140626hx.BDt();
        InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        return new C86F(contextAZ5, c62082rdAo0, fbUserSessionAo4, threadKeyBIw, c149256xQ.BJF(), interfaceC875945wAmx, c149256xQ.A0W.Ad1(), mailboxThreadSourceKeyAiY, interfaceC22278AiyAqS, interfaceC22348Ak9Af7, interfaceC147926v3AyX, c149256xQ.A0M, zBDt);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        AnonymousClass709 anonymousClass709;
        int i;
        C86F c86f;
        boolean z;
        AnonymousClass709 anonymousClass7092;
        C168017tX c168017tX;
        Object obj2;
        int i2;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7;
        InterfaceC875945w interfaceC875945wAmx;
        ThreadKey threadKeyBIw;
        InterfaceC22348Ak9 interfaceC22348Ak9;
        AnonymousClass709 anonymousClass7093;
        switch (this.f483$t) {
            case 1:
                return new ANO((InterfaceC22049Ael) AbstractC165607oQ.A14(this.A00));
            case 2:
            case 8:
                C140626hx c140626hx = (C140626hx) this.A00;
                InterfaceC22348Ak9 interfaceC22348Ak9Af72 = c140626hx.Af7();
                C168137tj c168137tj = new C168137tj(((C149256xQ) c140626hx.A07).A0W.AqS(), interfaceC22348Ak9Af72, AbstractC144746pK.A01, 255);
                List listA07 = C24750yX.A07(((InterfaceC22255Aib) c140626hx.A08()).BN3());
                InterfaceC165467o1 interfaceC165467o1AcV = ((InterfaceC22255Aib) c140626hx.A08()).AcV();
                InterfaceC165467o1 interfaceC165467o1Agl = ((InterfaceC22255Aib) c140626hx.A08()).Agl();
                C165947oy c165947oy = C165947oy.A01;
                return new ANZ(interfaceC22348Ak9Af72, c168137tj, listA07, AbstractC16250gj.A1H(interfaceC165467o1AcV, interfaceC165467o1Agl, new C7s9(new C2ZJ(0), new C1509370m(2132344837), new C2ZJ(0), new C2ZJ(0), null, c165947oy, c165947oy, c165947oy, c165947oy, false, false)), 16, c140626hx.BIw().A15());
            case 3:
                interfaceC22348Ak9 = ((C86F) ((C186848qi) this.A00).A07).A0B;
                anonymousClass7093 = AnonymousClass709.A0N;
                return new C21432AMm(anonymousClass7093, interfaceC22348Ak9);
            case 4:
                interfaceC22348Ak9 = ((C86F) ((C186848qi) this.A00).A07).A0B;
                anonymousClass7093 = AnonymousClass709.A0O;
                return new C21432AMm(anonymousClass7093, interfaceC22348Ak9);
            case 5:
                InterfaceC22349AkA interfaceC22349AkA = ((C149256xQ) ((C186848qi) this.A00).A07).A0W;
                return new C9X6(interfaceC22349AkA.Ao4(), new C206909rf(interfaceC22349AkA.BIw(), interfaceC22349AkA.Ar1()));
            case 6:
            case 7:
                return new C1729085o(C186848qi.A00((C186848qi) this.A00), C0RG.A0C);
            case 9:
            case 16:
            case 17:
            case 22:
            case 23:
            case 25:
            case 26:
            case 47:
            default:
                return this.A00;
            case 10:
                return new ANJ((FbUserSession) this.A00);
            case 11:
                C140626hx c140626hx2 = (C140626hx) this.A00;
                interfaceC22348Ak9Af7 = c140626hx2.Af7();
                interfaceC875945wAmx = c140626hx2.Amx();
                threadKeyBIw = c140626hx2.BIw();
                return new C188058tb(threadKeyBIw, interfaceC875945wAmx, interfaceC22348Ak9Af7, z);
            case 12:
                anonymousClass7092 = AnonymousClass709.A0R;
                c168017tX = new C168017tX();
                obj2 = this.A00;
                i2 = 11;
                List listSingletonList = Collections.singletonList(C186848qi.A02(anonymousClass7092, c168017tX, new C187258rT(obj2, i2)));
                C24750yX.A0C(listSingletonList);
                return listSingletonList;
            case 13:
                C140626hx c140626hx3 = (C140626hx) this.A00;
                interfaceC22348Ak9Af7 = c140626hx3.Af7();
                interfaceC875945wAmx = c140626hx3.Amx();
                threadKeyBIw = c140626hx3.BIw();
                ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c140626hx3.BIu().A00(ThreadViewAiBotParamsMetadata.A10);
                boolean z2 = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0P : false;
                return new C188058tb(threadKeyBIw, interfaceC875945wAmx, interfaceC22348Ak9Af7, z2);
            case 14:
                anonymousClass7092 = AnonymousClass709.A0R;
                c168017tX = new C168017tX();
                obj2 = this.A00;
                i2 = 13;
                List listSingletonList2 = Collections.singletonList(C186848qi.A02(anonymousClass7092, c168017tX, new C187258rT(obj2, i2)));
                C24750yX.A0C(listSingletonList2);
                return listSingletonList2;
            case 15:
                C149256xQ c149256xQ = (C149256xQ) ((C186848qi) this.A00).A07;
                return new C21436AMq(c149256xQ.Af6(), c149256xQ.A0W.Amx());
            case 18:
                return ((C86Z) ((C186848qi) this.A00).A08()).A02.getValue();
            case 19:
                return new C21393AKt(A00(this));
            case 20:
                c86f = A00(this);
                z = false;
                return new C86H(c86f, z);
            case 21:
                C140626hx c140626hx4 = (C140626hx) this.A00;
                C62082rd c62082rdAo0 = c140626hx4.Ao0();
                Context contextAZ5 = c140626hx4.AZ5();
                ThreadKey threadKeyBIw2 = c140626hx4.BIw();
                MailboxThreadSourceKey mailboxThreadSourceKeyAiY = c140626hx4.AiY();
                FbUserSession fbUserSessionAo4 = c140626hx4.Ao4();
                InterfaceC22348Ak9 interfaceC22348Ak9Af73 = c140626hx4.Af7();
                C149256xQ c149256xQ2 = (C149256xQ) c140626hx4.A07;
                InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ2.A0W;
                InterfaceC22278Aiy interfaceC22278AiyAqS = interfaceC22349AkA2.AqS();
                InterfaceC147926v3 interfaceC147926v3AyX = interfaceC22349AkA2.AyX();
                boolean zBDt = interfaceC22349AkA2.BDt();
                c86f = new C86F(contextAZ5, c62082rdAo0, fbUserSessionAo4, threadKeyBIw2, c149256xQ2.BJF(), c140626hx4.Amx(), interfaceC22349AkA2.Ad1(), mailboxThreadSourceKeyAiY, interfaceC22278AiyAqS, interfaceC22348Ak9Af73, interfaceC147926v3AyX, c149256xQ2.A0M, zBDt);
                z = true;
                return new C86H(c86f, z);
            case 24:
                InterfaceC22070Af6 interfaceC22070Af6 = ((C186848qi) this.A00).A07;
                C149256xQ c149256xQ3 = (C149256xQ) interfaceC22070Af6;
                MigColorScheme migColorScheme = c149256xQ3.BJF().A0E;
                C24750yX.A0C(migColorScheme);
                return new C165957oz(migColorScheme, null, new C167007rZ(), (InterfaceC22050Aem) c149256xQ3.B8k().getValue(), new C165937ox(EnumC51172Oe.A0T), C17700kr.A00, ((C165777oh) interfaceC22070Af6).A01, false, true);
            case 27:
                C149256xQ c149256xQ4 = (C149256xQ) ((C186848qi) this.A00).A07;
                return new C165957oz(c149256xQ4.Af6(), C165847oo.A00, C148056vG.A00, (InterfaceC22050Aem) c149256xQ4.B8k().getValue(), new C165937ox(EnumC51172Oe.A0T), C17700kr.A00, false, true, true);
            case 28:
                C167007rZ c167007rZ = new C167007rZ();
                C140626hx c140626hx5 = (C140626hx) this.A00;
                C149256xQ c149256xQ5 = (C149256xQ) c140626hx5.A07;
                MigColorScheme migColorSchemeAf6 = c149256xQ5.Af6();
                InterfaceC22348Ak9 interfaceC22348Ak9Af74 = c140626hx5.Af7();
                InterfaceC22349AkA interfaceC22349AkA3 = c149256xQ5.A0W;
                return new ANW(migColorSchemeAf6, c167007rZ, interfaceC22349AkA3.Amx(), interfaceC22349AkA3.AqS(), interfaceC22348Ak9Af74, interfaceC22349AkA3.BIw().A15());
            case 29:
                C86F c86f2 = (C86F) ((C186848qi) this.A00).A07;
                FbUserSession fbUserSession = c86f2.A02;
                InterfaceC22348Ak9 interfaceC22348Ak92 = c86f2.A0B;
                MigColorScheme migColorScheme2 = c86f2.A05.A0E;
                C24750yX.A0C(migColorScheme2);
                InterfaceC21913AcX interfaceC21913AcX = (InterfaceC21913AcX) c86f2.A0H.getValue();
                return new C21439AMt(fbUserSession, new C84O(null, migColorScheme2, C83N.A03, c86f2.A06, null, new AMM(), interfaceC22348Ak92, null, null, C21458ANm.A00, interfaceC21913AcX, c86f2.A0D, null, null, null, AbstractC165607oQ.A11(), false, false, false, false));
            case 30:
                C86F c86f3 = (C86F) ((C186848qi) this.A00).A07;
                InterfaceC22348Ak9 interfaceC22348Ak93 = c86f3.A0B;
                MigColorScheme migColorScheme3 = c86f3.A05.A0E;
                C24750yX.A0C(migColorScheme3);
                C0K4 c0k4 = c86f3.A0H;
                InterfaceC21913AcX interfaceC21913AcX2 = (InterfaceC21913AcX) c0k4.getValue();
                C21458ANm c21458ANm = C21458ANm.A00;
                return new C21438AMs(migColorScheme3, new C84O(null, migColorScheme3, C83N.A02, C96P.A00, null, new AMM(), interfaceC22348Ak93, null, null, c21458ANm, interfaceC21913AcX2, c86f3.A0D, null, null, null, AbstractC165607oQ.A11(), false, false, false, false), (InterfaceC21913AcX) c0k4.getValue());
            case 31:
                C86F c86f4 = (C86F) ((C186848qi) this.A00).A07;
                return new C21442AMw(c86f4.A0A, c86f4.A0B, AbstractC144746pK.A02);
            case 32:
                obj = this.A00;
                anonymousClass709 = AnonymousClass709.A0b;
                i = 31;
                return C186848qi.A02(anonymousClass709, C149366xb.A00, new C187258rT(obj, i));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C86F c86f5 = (C86F) ((C186848qi) this.A00).A07;
                return new AN6(c86f5.A01, c86f5.A07, c86f5.A0B, c86f5.A0D, c86f5.A0I);
            case 34:
                obj = this.A00;
                anonymousClass709 = AnonymousClass709.A0Z;
                i = 33;
                return C186848qi.A02(anonymousClass709, C149366xb.A00, new C187258rT(obj, i));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C87A((AbstractC187958sr) this.A00, null, false);
            case 36:
                return new ANN(((C140626hx) this.A00).Af7());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C140626hx c140626hx6 = (C140626hx) this.A00;
                return new C169287vh(null, new C169237vb(null, null, 1), c140626hx6.Af7(), c140626hx6.A07.Afb(), AnonymousClass277.VERTICAL, false, c140626hx6.BIw().A15(), false, false, false, false, false, false, false, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C86F c86f6 = (C86F) ((C186848qi) this.A00).A07;
                final InterfaceC22348Ak9 interfaceC22348Ak94 = c86f6.A0B;
                final boolean zA15 = c86f6.A04.A15();
                return new InterfaceC22152Agc(interfaceC22348Ak94, zA15) { // from class: X.86k
                    public final AnonymousClass709 A00 = AnonymousClass709.A0f;
                    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A01, C1731286l.A00);
                    public final InterfaceC22183AhC A02;
                    public final boolean A03;

                    {
                        this.A02 = interfaceC22348Ak94;
                        this.A03 = zA15;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i3) {
                        C24750yX.A0G(c44101wk, 0);
                        C24750yX.A0G(c6ba, 1);
                        C24750yX.A0G(interfaceC21908AcS, 2);
                        C24750yX.A0G(list, 4);
                        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                        C5W2 c5w2 = (C5W2) c131016Ek.A00;
                        Context context = c44101wk.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C169337vm c169337vm = (C169337vm) this.A01.getValue();
                        InterfaceC22183AhC interfaceC22183AhC = this.A02;
                        int iAze = interfaceC22183AhC.Aze(context, fbUserSessionA06, c5w2);
                        boolean z3 = this.A03;
                        int iAzb = interfaceC22183AhC.Azb(context, c5w2);
                        return C169337vm.A00(fbUserSessionA06, c44101wk, c6ba, null, c131016Ek.A01.A00, c5w2, c169337vm, null, AnonymousClass277.VERTICAL, null, null, Integer.valueOf(C01882._name_removed__res_0x7f190031), Integer.valueOf(C01882._name_removed__res_0x7f19009a), Integer.valueOf(iAzb), null, 3, iAze, false, z3, false, false, false, false, false, false, false);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CharacterStyle characterStyle = C9X5.A01;
                return new C9X5((AnonymousClass713) ((C149256xQ) ((C186848qi) this.A00).A07).AzV().getValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C21430AMk(((C149256xQ) ((C186848qi) this.A00).A07).Af6());
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A8B.A00(this.A00, 75);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C140626hx c140626hx7 = (C140626hx) this.A00;
                InterfaceC22348Ak9 interfaceC22348Ak9Af75 = c140626hx7.Af7();
                C24750yX.A0G(interfaceC22348Ak9Af75, 0);
                ThreadKey threadKeyBIw3 = c140626hx7.BIw();
                C24750yX.A0G(threadKeyBIw3, 0);
                return new C173908Ab(threadKeyBIw3, interfaceC22348Ak9Af75);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj = this.A00;
                anonymousClass709 = AnonymousClass709.A0i;
                i = 42;
                return C186848qi.A02(anonymousClass709, C149366xb.A00, new C187258rT(obj, i));
            case 44:
                final InterfaceC22348Ak9 interfaceC22348Ak95 = ((C86F) ((C186848qi) this.A00).A07).A0B;
                return new InterfaceC22152Agc(interfaceC22348Ak95) { // from class: X.8wP
                    public final AnonymousClass709 A00 = AnonymousClass709.A0j;
                    public final InterfaceC22290AjA A01;

                    {
                        this.A01 = interfaceC22348Ak95;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC22152Agc
                    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i3) {
                        CharSequence charSequence;
                        int iA04 = AbstractC93754aD.A04(c44101wk, interfaceC21908AcS, 0);
                        C131196Ff c131196Ff = (C131196Ff) ((C131016Ek) interfaceC21908AcS).A00;
                        C130956Dz c130956DzA04 = AbstractC187088rA.A04(c131196Ff);
                        C8AZ c8az = new C8AZ(c44101wk, new C8AY());
                        c8az.A15(0);
                        c8az.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19009a);
                        if (c130956DzA04 == null || (charSequence = c130956DzA04.A00) == null) {
                            charSequence = c131196Ff.A00;
                        }
                        C8AY c8ay = c8az.A01;
                        c8ay.A02 = charSequence;
                        BitSet bitSet = c8az.A02;
                        bitSet.set(0);
                        c8ay.A00 = this.A01.BHM(C41681s6.A00(c44101wk));
                        bitSet.set(1);
                        AbstractC88894Cm.A05(bitSet, c8az.A03, iA04);
                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            c8az.A0D();
                        }
                        return c8ay;
                    }
                };
            case 45:
                obj = this.A00;
                anonymousClass709 = AnonymousClass709.A0j;
                i = 44;
                return C186848qi.A02(anonymousClass709, C149366xb.A00, new C187258rT(obj, i));
            case 46:
                C140626hx c140626hx8 = (C140626hx) this.A00;
                return new C9X4(c140626hx8.Ao4(), c140626hx8.BIw());
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C140626hx c140626hx9 = (C140626hx) this.A00;
                InterfaceC22348Ak9 interfaceC22348Ak9Af76 = c140626hx9.Af7();
                return new ANZ(interfaceC22348Ak9Af76, new C168137tj(c140626hx9.AqS(), interfaceC22348Ak9Af76, AbstractC144746pK.A01, 255), C24750yX.A07(((InterfaceC22255Aib) c140626hx9.A08()).BN3()), null, 56, false);
            case 49:
                return ((InterfaceC22255Aib) ((C186848qi) this.A00).A08()).Agl();
        }
    }
}

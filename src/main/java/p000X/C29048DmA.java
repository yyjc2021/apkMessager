package p000X;

import android.content.Context;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmA */
/* loaded from: classes6.dex */
public final class C29048DmA extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1468$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29048DmA(S77 s77, InterfaceC60160UBq interfaceC60160UBq, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f1468$t = i;
        this.A03 = s77;
        this.A01 = j;
        this.A04 = interfaceC60160UBq;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        S77 s77;
        long j;
        InterfaceC60160UBq interfaceC60160UBq;
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        long j2;
        int i2;
        switch (this.f1468$t) {
            case 0:
                s77 = (S77) this.A03;
                j = this.A01;
                interfaceC60160UBq = (InterfaceC60160UBq) this.A04;
                i = 0;
                break;
            case 1:
                s77 = (S77) this.A03;
                j = this.A01;
                interfaceC60160UBq = (InterfaceC60160UBq) this.A04;
                i = 1;
                break;
            case 2:
                C29048DmA c29048DmA = new C29048DmA((ScrollingLogic) this.A02, interfaceC09350Kg, (C23950we) this.A04, this.A01);
                c29048DmA.A03 = obj;
                return c29048DmA;
            case 3:
                obj2 = this.A03;
                obj3 = this.A04;
                obj4 = this.A02;
                j2 = this.A01;
                i2 = 3;
                return new C29048DmA(obj2, obj4, obj3, interfaceC09350Kg, i2, j2);
            case 4:
                obj3 = this.A04;
                obj4 = this.A02;
                j2 = this.A01;
                obj2 = this.A03;
                i2 = 4;
                return new C29048DmA(obj2, obj4, obj3, interfaceC09350Kg, i2, j2);
            case 5:
                return new C29048DmA((ThreadKey) this.A04, (PeopleSummaryFloatingPillEventHandler) this.A03, interfaceC09350Kg);
            default:
                j2 = this.A01;
                obj2 = this.A03;
                obj4 = this.A02;
                obj3 = this.A04;
                i2 = 6;
                return new C29048DmA(obj2, obj4, obj3, interfaceC09350Kg, i2, j2);
        }
        return new C29048DmA(s77, interfaceC60160UBq, interfaceC09350Kg, i, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29048DmA) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0143, code lost:
    
        if (p000X.AbstractC43451vZ.A01(r18, r1) == r0) goto L144;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0223 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TZ0 tz0;
        C0AY c0ay;
        TZ2 tz2;
        Object objAQJ;
        C0AY c0ay2;
        String str;
        long jAxM;
        String str2;
        JGU jgu;
        Object objA0g;
        Object objA00 = obj;
        switch (this.f1468$t) {
            case 0:
                C0AY c0ay3 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA00);
                    if (S77.A04((S77) this.A03)) {
                        long j = AbstractC26622Cgn.A00;
                        this.A00 = 1;
                        if (AbstractC43451vZ.A01(this, j) == c0ay3) {
                            return c0ay3;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        tz0 = (TZ0) this.A02;
                        C0AX.A01(objA00);
                        ((S77) this.A03).A04 = tz0;
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                }
                long j2 = this.A01;
                tz0 = new TZ0();
                tz0.A00 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC60160UBq interfaceC60160UBq = (InterfaceC60160UBq) this.A04;
                this.A02 = tz0;
                this.A00 = 2;
                if (interfaceC60160UBq.AQJ(tz0, this) == c0ay3) {
                    return c0ay3;
                }
                ((S77) this.A03).A04 = tz0;
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA00);
                    InterfaceC880948m interfaceC880948m = ((S77) this.A03).A08;
                    if (interfaceC880948m != null) {
                        this.A00 = 1;
                        if (AbstractC42901uW.A00(this, interfaceC880948m) == c0ay) {
                            return c0ay;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            tz2 = (TZ2) this.A02;
                            C0AX.A01(objA00);
                            InterfaceC60160UBq interfaceC60160UBq2 = (InterfaceC60160UBq) this.A04;
                            this.A02 = null;
                            this.A00 = 3;
                            objAQJ = interfaceC60160UBq2.AQJ(tz2, this);
                            if (objAQJ == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                }
                long j3 = this.A01;
                TZ0 tz02 = new TZ0();
                tz02.A00 = j3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tz2 = new TZ2();
                tz2.A00 = tz02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC60160UBq interfaceC60160UBq3 = (InterfaceC60160UBq) this.A04;
                this.A02 = tz2;
                this.A00 = 2;
                if (interfaceC60160UBq3.AQJ(tz02, this) == c0ay) {
                    return c0ay;
                }
                InterfaceC60160UBq interfaceC60160UBq22 = (InterfaceC60160UBq) this.A04;
                this.A02 = null;
                this.A00 = 3;
                objAQJ = interfaceC60160UBq22.AQJ(tz2, this);
                if (objAQJ == c0ay) {
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                Object obj2 = this.A03;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.A02;
                float fA01 = scrollingLogic.A01(this.A01);
                C59835TyR c59835TyR = new C59835TyR(1, this.A04, obj2, scrollingLogic);
                this.A00 = 1;
                objAQJ = SuspendAnimationKt.A02(new TYP(null, 1.0f, 1500.0f), this, c59835TyR, 0.0f, fA01, 0.0f);
                if (objAQJ == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C23109AxG c23109AxG = (C23109AxG) this.A03;
                C27840D9e c27840D9e = c23109AxG.A05;
                Context contextA08 = AbstractC22353AkE.A08(c23109AxG.A00);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A04;
                ThreadKey threadKey = (ThreadKey) this.A02;
                long j4 = this.A01;
                C24750yX.A0H(lifecycleOwner, 1, threadKey);
                C22479AmJ c22479AmJ = new C22479AmJ(BTP.A01(AbstractC22356AkH.A13(lifecycleOwner), new C07400Ar(new C29029Dlr(contextA08, c27840D9e, threadKey, null, j4))), 4);
                C29038Dm0 c29038Dm0 = new C29038Dm0(this.A03, null, 37);
                this.A00 = 1;
                objAQJ = C0B1.A00(this, c29038Dm0, c22479AmJ);
                if (objAQJ == c0ay) {
                }
                return C0Es.A00;
            case 4:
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
                NotesMusicGrootComponent$Companion notesMusicGrootComponent$Companion = C9OB.A05;
                String strValueOf = String.valueOf(((MusicData) this.A02).A01);
                int i6 = (int) this.A01;
                PlayerOrigin playerOrigin = ((JAX) this.A03).A04;
                this.A00 = 1;
                objAQJ = notesMusicGrootComponent$Companion.A05(playerOrigin, strValueOf, this, i6);
                if (objAQJ == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay2 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(objA00);
                    PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler = (PeopleSummaryFloatingPillEventHandler) this.A03;
                    ThreadKey threadKey2 = (ThreadKey) this.A04;
                    this.A00 = 1;
                    objA00 = PeopleSummaryFloatingPillEventHandler.A00(threadKey2, peopleSummaryFloatingPillEventHandler, this);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        jAxM = this.A01;
                        str2 = (String) this.A02;
                        C0AX.A01(objA00);
                        jgu = (JGU) objA00;
                        if (!(jgu instanceof C25860CHg)) {
                            objA0g = ((C25860CHg) jgu).A00;
                        } else {
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            objA0g = C18N.A0g();
                        }
                        if (AnonymousClass001.A1U(objA0g)) {
                            str = str2;
                            C144916pb c144916pb = (C144916pb) C273418w.A0D(((PeopleSummaryFloatingPillEventHandler) this.A03).A06);
                            String strA0t = C18N.A0t(((PeopleSummaryFloatingPillEventHandler) this.A03).A02, 2132026670);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A40;
                            PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler2 = (PeopleSummaryFloatingPillEventHandler) this.A03;
                            c144916pb.A04(new BRE(enumC34131dQ, "people_summary_thread", strA0t, new C43363KeB(peopleSummaryFloatingPillEventHandler2, str, jAxM), new C22410AlA(str, peopleSummaryFloatingPillEventHandler2, 33), 70));
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA00);
                }
                str = (String) objA00;
                if (str == null) {
                    C18960nH.A0E("PeopleSummaryFloatingPillEventHandler", "Couldn't retrieve contact id, don't register pill");
                    return C0Es.A00;
                }
                AnonymousClass473 anonymousClass473 = ((PeopleSummaryFloatingPillEventHandler) this.A03).A08.A01;
                String strA0Z = AbstractC10760Rg.A0Z("SUMMARY_LAST_SEEN_TIMESTAMP_KEY_", str);
                AbstractC93754aD.A1N(anonymousClass473, strA0Z, 1);
                jAxM = C18P.A0W().AxM(((C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496)).A00(strA0Z), 0L);
                if (C18N.A1X(AbstractC165617oR.A0Q(((PeopleSummaryFloatingPillEventHandler) this.A03).A05), 2378186471980410842L)) {
                    PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler3 = (PeopleSummaryFloatingPillEventHandler) this.A03;
                    PeopleSummaryRepository peopleSummaryRepository = peopleSummaryFloatingPillEventHandler3.A08;
                    int iA08 = C18N.A08(AbstractC165617oR.A0Q(peopleSummaryFloatingPillEventHandler3.A05), 72624937743353574L);
                    this.A02 = str;
                    this.A01 = jAxM;
                    this.A00 = 2;
                    Object objA002 = peopleSummaryRepository.A00(str, this, iA08, jAxM);
                    if (objA002 != c0ay2) {
                        str2 = str;
                        objA00 = objA002;
                        jgu = (JGU) objA00;
                        if (!(jgu instanceof C25860CHg)) {
                        }
                        if (AnonymousClass001.A1U(objA0g)) {
                        }
                        return C0Es.A00;
                    }
                    return c0ay2;
                }
                C144916pb c144916pb2 = (C144916pb) C273418w.A0D(((PeopleSummaryFloatingPillEventHandler) this.A03).A06);
                String strA0t2 = C18N.A0t(((PeopleSummaryFloatingPillEventHandler) this.A03).A02, 2132026670);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A40;
                PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler22 = (PeopleSummaryFloatingPillEventHandler) this.A03;
                c144916pb2.A04(new BRE(enumC34131dQ2, "people_summary_thread", strA0t2, new C43363KeB(peopleSummaryFloatingPillEventHandler22, str, jAxM), new C22410AlA(str, peopleSummaryFloatingPillEventHandler22, 33), 70));
                return C0Es.A00;
            default:
                c0ay2 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA00);
                    long j5 = this.A01;
                    if (j5 > 0) {
                        C24750yX.A0I(AbstractC36434HSp.A00(221), AbstractC10760Rg.A0X("Cooldown active: scheduling resnapshot in ", j5, "ms"));
                        long j6 = this.A01;
                        this.A00 = 1;
                        break;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                ((MDCoreResnapshotHandler) this.A03).A04.set(false);
                MDCoreResnapshotHandler.A01((MDCoreResnapshotHandler) this.A03, (Integer) this.A04, (Function1) this.A02);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29048DmA(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f1468$t = i;
        this.A01 = j;
        this.A03 = obj;
        this.A02 = obj2;
        this.A04 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29048DmA(ThreadKey threadKey, PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1468$t = 5;
        this.A03 = peopleSummaryFloatingPillEventHandler;
        this.A04 = threadKey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29048DmA(ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, C23950we c23950we, long j) {
        super(2, interfaceC09350Kg);
        this.f1468$t = 2;
        this.A02 = scrollingLogic;
        this.A01 = j;
        this.A04 = c23950we;
    }
}

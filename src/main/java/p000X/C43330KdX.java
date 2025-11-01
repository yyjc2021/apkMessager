package p000X;

import android.app.Activity;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import androidx.core.widget.NestedScrollView;
import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import java.util.concurrent.FutureTask;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdX */
/* loaded from: classes8.dex */
public final class C43330KdX extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2520$t;
    public int A00;
    public long A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43330KdX(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2520$t = i;
        this.A02 = obj;
    }

    public static Object A00(Object obj, C43330KdX c43330KdX) {
        C0AX.A01(obj);
        long j = c43330KdX.A01;
        c43330KdX.A00 = 1;
        return AbstractC43451vZ.A01(c43330KdX, j);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43330KdX c43330KdX;
        long jA07;
        long j;
        Object obj2;
        int i;
        switch (this.f2520$t) {
            case 0:
                obj2 = this.A02;
                j = this.A01;
                i = 0;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 1:
                C43330KdX c43330KdX2 = new C43330KdX(interfaceC09350Kg, this.A01);
                c43330KdX2.A02 = obj;
                return c43330KdX2;
            case 2:
                obj2 = this.A02;
                j = this.A01;
                i = 2;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 3:
                obj2 = this.A02;
                j = this.A01;
                i = 3;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 4:
                c43330KdX = new C43330KdX(this.A02, interfaceC09350Kg, 4);
                jA07 = ((C58570TUn) obj).A00;
                break;
            case 5:
                j = this.A01;
                obj2 = this.A02;
                i = 5;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 6:
                j = this.A01;
                obj2 = this.A02;
                i = 6;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 7:
                j = this.A01;
                obj2 = this.A02;
                i = 7;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 8:
                j = this.A01;
                obj2 = this.A02;
                i = 8;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 9:
                obj2 = this.A02;
                j = this.A01;
                i = 9;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 10:
                j = this.A01;
                obj2 = this.A02;
                i = 10;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 11:
                j = this.A01;
                obj2 = this.A02;
                i = 11;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 12:
                j = this.A01;
                obj2 = this.A02;
                i = 12;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 13:
                j = this.A01;
                obj2 = this.A02;
                i = 13;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 14:
                j = this.A01;
                obj2 = this.A02;
                i = 14;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 15:
                j = this.A01;
                obj2 = this.A02;
                i = 15;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 16:
                j = this.A01;
                obj2 = this.A02;
                i = 16;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 17:
                obj2 = this.A02;
                j = this.A01;
                i = 17;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
            case 18:
                c43330KdX = new C43330KdX(this.A02, interfaceC09350Kg, 18);
                jA07 = AnonymousClass001.A07(obj);
                break;
            default:
                obj2 = this.A02;
                j = this.A01;
                i = 19;
                return new C43330KdX(obj2, interfaceC09350Kg, i, j);
        }
        c43330KdX.A01 = jA07;
        return c43330KdX;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC09350Kg interfaceC09350Kg;
        Object c58570TUn;
        InterfaceC09350Kg interfaceC09350KgCreate;
        switch (this.f2520$t) {
            case 4:
                interfaceC09350Kg = (InterfaceC09350Kg) obj2;
                c58570TUn = new C58570TUn(((C58570TUn) obj).A00);
                interfaceC09350KgCreate = create(c58570TUn, interfaceC09350Kg);
                break;
            case 18:
                interfaceC09350Kg = (InterfaceC09350Kg) obj2;
                c58570TUn = Long.valueOf(AnonymousClass001.A07(obj));
                interfaceC09350KgCreate = create(c58570TUn, interfaceC09350Kg);
                break;
            default:
                interfaceC09350KgCreate = AbstractC22353AkE.A13(obj2, obj, this);
                break;
        }
        return ((C43330KdX) interfaceC09350KgCreate).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:381:0x0368, code lost:
    
        if (r0 == r7) goto L382;
     */
    /* JADX WARN: Removed duplicated region for block: B:351:0x02ab  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA06;
        InterfaceC89104Dm interfaceC89104Dm;
        Object value;
        JZY jzy;
        Object objAAi = obj;
        switch (this.f2520$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objAAi);
                    ScrollingLogic scrollingLogic = ((S4A) this.A02).A07;
                    long j = this.A01;
                    this.A00 = 1;
                    objA06 = scrollingLogic.A06(this, j, false);
                    break;
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi);
                U7K u7k = (U7K) this.A02;
                long j2 = this.A01;
                ScrollingLogic scrollingLogic2 = ((C58586TYi) u7k).A00;
                ScrollingLogic.A00(scrollingLogic2.A05, scrollingLogic2, 1, j2);
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objAAi);
                    ScrollingLogic scrollingLogic3 = ((S4A) this.A02).A07;
                    EnumC39729Ity enumC39729Ity = EnumC39729Ity.A03;
                    C43330KdX c43330KdX = new C43330KdX(null, this.A01);
                    this.A00 = 1;
                    objA06 = scrollingLogic3.A05(enumC39729Ity, this, c43330KdX);
                    break;
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
            case 3:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objAAi);
                    ScrollingLogic scrollingLogic4 = ((S4A) this.A02).A07;
                    long j3 = this.A01;
                    this.A00 = 1;
                    objA06 = scrollingLogic4.A06(this, j3, true);
                    break;
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
            case 4:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return obj;
                }
                C0AX.A01(objAAi);
                long j4 = this.A01;
                ScrollingLogic scrollingLogic5 = ((S4A) this.A02).A07;
                this.A00 = 1;
                Object objA00 = ScrollableKt.A00(scrollingLogic5, this, j4);
                return objA00 != c0ay ? objA00 : c0ay;
            case 5:
                C0AY c0ay2 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objAAi);
                    long j5 = this.A01 - 8;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j5) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i5 != 1) {
                        C0AX.A01(objAAi);
                        interfaceC89104Dm = ((C0002x1c3886a3) this.A02).A01;
                        if (interfaceC89104Dm != null) {
                            interfaceC89104Dm.resumeWith(C0AX.A00(new C59902Tzb(AbstractC10760Rg.A0X(AbstractC93724aA.A00(278), this.A01, " ms"))));
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objAAi);
                }
                this.A00 = 2;
                if (AbstractC43451vZ.A01(this, 8L) == c0ay2) {
                    return c0ay2;
                }
                interfaceC89104Dm = ((C0002x1c3886a3) this.A02).A01;
                if (interfaceC89104Dm != null) {
                }
                return C0Es.A00;
            case 6:
                C0AY c0ay3 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay3) {
                    return c0ay3;
                }
                ((Activity) this.A02).finish();
                return C0Es.A00;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0 && i7 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi);
                do {
                    if (this.A01 <= 0) {
                        return C0Es.A00;
                    }
                    ((C2JG) this.A02).A05(new C29697Dwq(AbstractC066207a.A01((System.currentTimeMillis() - r2) / 10000.0f, 0.0f, 0.99f), 3));
                    this.A00 = 1;
                } while (AbstractC43451vZ.A01(this, 100L) != c0ay4);
                return c0ay4;
            case 8:
                C0AY c0ay5 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay5) {
                    return c0ay5;
                }
                ((C3Cf) this.A02).A01.invoke();
                return C0Es.A00;
            case 9:
                C0AY c0ay6 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objAAi);
                    ECD ecd = ((MessengerMsysBasedMDCoreSyncManagerImpl) this.A02).msysFirstSubscribedAtSeqId;
                    this.A00 = 1;
                    objAAi = ecd.AAi(this);
                    if (objAAi == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                }
                long jA07 = AnonymousClass001.A07(objAAi);
                long j6 = this.A01;
                String tag = ((MessengerMsysBasedMDCoreSyncManagerImpl) this.A02).getTag();
                if (j6 >= jA07) {
                    C24750yX.A0I(tag, AbstractC10760Rg.A0j("MDCore is up-to-date with msys, will start processing deltas. msysSeqId=", " mdCoreSeqId=", jA07, j6));
                    ((MessengerMsysBasedMDCoreSyncManagerImpl) this.A02).deltaQueue.A00();
                } else {
                    C24750yX.A0I(tag, AbstractC10760Rg.A0j("MDCore is not up-to-date with msys, will resnapshot. msysSeqId=", " mdCoreSeqId=", jA07, j6));
                    ((MessengerMsysBasedMDCoreSyncManagerImpl) this.A02).coreSyncEventListener.COJ("MDCore was behind msys's sequence id");
                }
                return C0Es.A00;
            case 10:
                C0AY c0ay7 = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay7) {
                    return c0ay7;
                }
                C55C c55c = (C55C) this.A02;
                C6F9 c6f9 = c55c.A00;
                if (c6f9 != null) {
                    c6f9.stop();
                }
                C6F9 c6f92 = c55c.A00;
                if (c6f92 != null) {
                    c6f92.A01();
                }
                C6F9 c6f93 = ((C55C) this.A02).A00;
                if (c6f93 != null) {
                    c6f93.start();
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay8 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay8) {
                    return c0ay8;
                }
                C23065AwW c23065AwW = (C23065AwW) this.A02;
                float f = NestedScrollView.A0T;
                c23065AwW.A08.post(new KS6(c23065AwW));
                return C0Es.A00;
            case 12:
                C0AY c0ay9 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay9) {
                    return c0ay9;
                }
                AbstractC57882iW abstractC57882iW = (AbstractC57882iW) this.A02;
                if (abstractC57882iW != null) {
                    abstractC57882iW.stop();
                }
                AbstractC57882iW abstractC57882iW2 = (AbstractC57882iW) this.A02;
                if (abstractC57882iW2 != null) {
                    abstractC57882iW2.Cue(0.0f);
                }
                AbstractC57882iW abstractC57882iW3 = (AbstractC57882iW) this.A02;
                if (abstractC57882iW3 != null) {
                    abstractC57882iW3.ChI();
                }
                AbstractC57882iW abstractC57882iW4 = (AbstractC57882iW) this.A02;
                if (abstractC57882iW4 != null) {
                    abstractC57882iW4.A0B(new C38276IEl(1));
                }
                return C0Es.A00;
            case 13:
                C0AY c0ay10 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objAAi);
                    C32866Fde c32866Fde = (C32866Fde) C273418w.A0D(((SearchThreadPkRepository) this.A02).A01);
                    long j7 = this.A01;
                    this.A00 = 1;
                    objAAi = c32866Fde.A00(this, j7, false);
                    if (objAAi == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                }
                SearchThreadPkRepository searchThreadPkRepository = (SearchThreadPkRepository) this.A02;
                long j8 = this.A01;
                if (objAAi != null) {
                    searchThreadPkRepository.A02.put(Long.valueOf(j8), objAAi);
                }
                return C0Es.A00;
            case 14:
                C0AY c0ay11 = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay11) {
                    return c0ay11;
                }
                D3R.A01((D3R) this.A02, false);
                return C0Es.A00;
            case 15:
            case 16:
            default:
                C0AY c0ay12 = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                } else if (A00(objAAi, this) == c0ay12) {
                    return c0ay12;
                }
                ((FutureTask) this.A02).run();
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objAAi);
                    Function2 function2 = (Function2) this.A02;
                    C39275Il4 c39275Il4 = new C39275Il4();
                    c39275Il4.A00 = this.A01;
                    this.A00 = 1;
                    objA06 = function2.invoke(c39275Il4, this);
                    break;
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi);
                long j9 = this.A01;
                C37450Hqr c37450Hqr = (C37450Hqr) this.A02;
                C0WC c0wc = c37450Hqr.A09;
                do {
                    value = c0wc.getValue();
                    jzy = (JZY) value;
                } while (!c0wc.AH4(value, JZY.A00(jzy.A04, jzy.A01, jzy.A00, jzy.A02, AbstractC066207a.A05(new C21500rl(c37450Hqr.A01, c37450Hqr.A00), j9), jzy.A05)));
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objAAi);
                    InterfaceC12030Wt interfaceC12030Wt = ((C37450Hqr) this.A02).A08;
                    Long l = new Long(this.A01);
                    this.A00 = 1;
                    objA06 = interfaceC12030Wt.emit(l, this);
                    break;
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43330KdX(InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.f2520$t = 1;
        this.A01 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43330KdX(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f2520$t = i;
        this.A01 = j;
        this.A02 = obj;
    }
}

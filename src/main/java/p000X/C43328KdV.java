package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdV */
/* loaded from: classes8.dex */
public final class C43328KdV extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2518$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43328KdV(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2518$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C43328KdV c43328KdV, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C43261Kbq c43261Kbq = new C43261Kbq(obj, i);
        c43328KdV.A00 = 1;
        return interfaceC12090Wz.collect(c43261Kbq, c43328KdV);
    }

    public static void A01(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C43328KdV(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        int i2;
        switch (this.f2518$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                break;
            case 1:
                obj2 = this.A01;
                i = 1;
                break;
            case 2:
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                i = 8;
                break;
            case 9:
                obj2 = this.A01;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                i = 14;
                break;
            case 15:
                obj2 = this.A01;
                i = 15;
                break;
            case 16:
                obj2 = this.A01;
                i = 16;
                break;
            case 17:
                obj2 = this.A01;
                i = 17;
                break;
            case 18:
                obj2 = this.A01;
                i = 18;
                break;
            case 19:
                i2 = 19;
                C43328KdV c43328KdV = new C43328KdV(i2, interfaceC09350Kg);
                c43328KdV.A01 = obj;
                return c43328KdV;
            case 20:
                obj2 = this.A01;
                i = 20;
                break;
            case 21:
                obj2 = this.A01;
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i = 22;
                break;
            case 23:
                obj2 = this.A01;
                i = 23;
                break;
            case 24:
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj2 = this.A01;
                i = 25;
                break;
            case 26:
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj2 = this.A01;
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i = 28;
                break;
            case 29:
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj2 = this.A01;
                i = 30;
                break;
            case 31:
                obj2 = this.A01;
                i = 31;
                break;
            case 32:
                i2 = 32;
                C43328KdV c43328KdV2 = new C43328KdV(i2, interfaceC09350Kg);
                c43328KdV2.A01 = obj;
                return c43328KdV2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i2 = 33;
                C43328KdV c43328KdV22 = new C43328KdV(i2, interfaceC09350Kg);
                c43328KdV22.A01 = obj;
                return c43328KdV22;
            case 34:
                i2 = 34;
                C43328KdV c43328KdV222 = new C43328KdV(i2, interfaceC09350Kg);
                c43328KdV222.A01 = obj;
                return c43328KdV222;
            default:
                i2 = 35;
                C43328KdV c43328KdV2222 = new C43328KdV(i2, interfaceC09350Kg);
                c43328KdV2222.A01 = obj;
                return c43328KdV2222;
        }
        return new C43328KdV(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f2518$t) {
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj2;
                if (interfaceC09350Kg != null) {
                    interfaceC09350Kg.getContext();
                }
                C0AX.A01(C0Es.A00);
                return obj;
            default:
                return ((C43328KdV) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:588:0x05b7 A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.List] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objRepeatOnLifecycle;
        int i;
        Lifecycle lifecycleA0R;
        Lifecycle.State state;
        Object obj2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        int i3;
        Fragment fragmentA00;
        Lifecycle.State state2;
        Object obj3;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i4;
        ArrayList arrayList;
        C39705ItX c39705ItX;
        String str;
        int iOrdinal;
        Object obj4;
        boolean z;
        Object objA04 = obj;
        switch (this.f2518$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                ((WriteSuggestionsRepository) this.A01).A03.A06();
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA04);
                    C39652Isg c39652Isg = (C39652Isg) this.A01;
                    C37465HrF c37465HrF = c39652Isg.A02;
                    if (c37465HrF != null) {
                        if (A00(c39652Isg, this, c37465HrF.A0C, 31) == c0ay2) {
                            return c0ay2;
                        }
                    }
                    C24750yX.A0O("nuxViewModel");
                    throw C0RU.createAndThrow();
                }
                if (i5 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                throw AbstractC22352AkD.A0t();
            case 2:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Lifecycle lifecycleA0R2 = AbstractC36436HSr.A0R((Fragment) this.A01);
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                C43328KdV c43328KdV = new C43328KdV(this.A01, null, 1);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R2, state3, c43328KdV, this);
                if (objRepeatOnLifecycle == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 3:
                C0AY c0ay3 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(objA04);
                    if (A00(this.A01, this, ((C39652Isg) this.A01).A0K().A0C, 32) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                throw AbstractC22352AkD.A0t();
            case 4:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                i = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                lifecycleA0R = AbstractC36436HSr.A0R((Fragment) this.A01);
                state = Lifecycle.State.CREATED;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 3;
                C43328KdV c43328KdV2 = new C43328KdV(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43328KdV2, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 5:
                C0AY c0ay4 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA04);
                    if (A00(this.A01, this, ((C39652Isg) this.A01).A0K().A0B, 33) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                throw AbstractC22352AkD.A0t();
            case 6:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                i = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                lifecycleA0R = AbstractC36436HSr.A0R((Fragment) this.A01);
                state = Lifecycle.State.CREATED;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 5;
                C43328KdV c43328KdV22 = new C43328KdV(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43328KdV22, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay5 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA04);
                    if (A00(this.A01, this, ((C39652Isg) this.A01).A0J().A07, 34) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                throw AbstractC22352AkD.A0t();
            case 8:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                i = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                lifecycleA0R = AbstractC36436HSr.A0R((Fragment) this.A01);
                state = Lifecycle.State.CREATED;
                obj2 = this.A01;
                interfaceC09350Kg = null;
                i2 = 7;
                C43328KdV c43328KdV222 = new C43328KdV(obj2, interfaceC09350Kg, i2);
                this.A00 = i;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43328KdV222, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 9:
                C0AY c0ay6 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA04);
                    C39658Ism c39658Ism = (C39658Ism) this.A01;
                    WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
                    if (writeWithAICreationViewModel != null) {
                        if (A00(c39658Ism, this, writeWithAICreationViewModel.A0C, 35) == c0ay6) {
                            return c0ay6;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i13 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                throw AbstractC22352AkD.A0t();
            case 10:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i3 = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                fragmentA00 = C41969Jsg.A00((AbstractC41978Jt9) this.A01);
                state2 = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 9;
                C43328KdV c43328KdV3 = new C43328KdV(obj3, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state2, c43328KdV3, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay7 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objA04);
                    C39658Ism c39658Ism2 = (C39658Ism) this.A01;
                    C37465HrF c37465HrF2 = c39658Ism2.A03;
                    if (c37465HrF2 != null) {
                        if (A00(c39658Ism2, this, c37465HrF2.A0C, 36) == c0ay7) {
                            return c0ay7;
                        }
                    }
                    C24750yX.A0O("nuxViewModel");
                    throw C0RU.createAndThrow();
                }
                if (i15 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                throw AbstractC22352AkD.A0t();
            case 12:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                i3 = 1;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                fragmentA00 = C41969Jsg.A00((AbstractC41978Jt9) this.A01);
                state2 = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 11;
                C43328KdV c43328KdV32 = new C43328KdV(obj3, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state2, c43328KdV32, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 13:
                C0AY c0ay8 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA04);
                    C39658Ism c39658Ism3 = (C39658Ism) this.A01;
                    WriteWithAICreationViewModel writeWithAICreationViewModel2 = c39658Ism3.A06;
                    if (writeWithAICreationViewModel2 != null) {
                        if (A00(c39658Ism3, this, writeWithAICreationViewModel2.A0B, 37) == c0ay8) {
                            return c0ay8;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i17 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                throw AbstractC22352AkD.A0t();
            case 14:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                i3 = 1;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                fragmentA00 = C41969Jsg.A00((AbstractC41978Jt9) this.A01);
                state2 = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 13;
                C43328KdV c43328KdV322 = new C43328KdV(obj3, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state2, c43328KdV322, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 15:
                C0AY c0ay9 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(objA04);
                    C39658Ism c39658Ism4 = (C39658Ism) this.A01;
                    C37463HrA c37463HrA = c39658Ism4.A02;
                    if (c37463HrA == null) {
                        C24750yX.A0O("feedbackViewModel");
                        throw C0RU.createAndThrow();
                    }
                    if (A00(c39658Ism4, this, c37463HrA.A07, 38) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                throw AbstractC22352AkD.A0t();
            case 16:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                i3 = 1;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                fragmentA00 = C41969Jsg.A00((AbstractC41978Jt9) this.A01);
                state2 = Lifecycle.State.CREATED;
                obj3 = this.A01;
                interfaceC09350Kg2 = null;
                i4 = 15;
                C43328KdV c43328KdV3222 = new C43328KdV(obj3, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state2, c43328KdV3222, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay10 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(objA04);
                    WriteWithAICreationViewModel writeWithAICreationViewModel3 = (WriteWithAICreationViewModel) this.A01;
                    List list = writeWithAICreationViewModel3.A06.A0C;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj5 : list) {
                        AbstractC22358AkJ.A1V(((KPZ) obj5).A03, writeWithAICreationViewModel3.A06.A02.A02, obj5, arrayListA0t);
                    }
                    WriteWithAICreationViewModel writeWithAICreationViewModel4 = (WriteWithAICreationViewModel) this.A01;
                    boolean zIsEmpty = arrayListA0t.isEmpty();
                    arrayList = arrayListA0t;
                    if (zIsEmpty) {
                        WriteSuggestionsRepository writeSuggestionsRepository = writeWithAICreationViewModel4.A04;
                        C40971Ja0 c40971Ja0 = writeWithAICreationViewModel4.A06;
                        this.A00 = 1;
                        objA04 = writeSuggestionsRepository.A04(c40971Ja0, this);
                        if (objA04 == c0ay10) {
                            return c0ay10;
                        }
                    }
                    C0WC c0wc = ((WriteWithAICreationViewModel) this.A01).A0A;
                    C40959JZo c40959JZoA1F = AbstractC36435HSq.A1F(c0wc);
                    C41757Jn2 c41757Jn2 = AbstractC36435HSq.A1F(((WriteWithAICreationViewModel) this.A01).A0A).A02;
                    boolean z2 = c41757Jn2.A03;
                    boolean z3 = c41757Jn2.A01;
                    C24750yX.A0G(arrayList, 3);
                    C41757Jn2 c41757Jn22 = new C41757Jn2(arrayList, z2, false, z3);
                    InterfaceC44627Kzl interfaceC44627Kzl = c40959JZoA1F.A04;
                    String str2 = c40959JZoA1F.A06;
                    String str3 = c40959JZoA1F.A07;
                    String str4 = c40959JZoA1F.A05;
                    c0wc.D60(C40959JZo.A00(c40959JZoA1F.A00, c40959JZoA1F.A01, c41757Jn22, c40959JZoA1F.A03, interfaceC44627Kzl, str2, str3, str4, c40959JZoA1F.A08, c40959JZoA1F.A09));
                    return C0Es.A00;
                }
                if (i21 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                arrayList = ((C40922JYb) objA04).A00;
                C0WC c0wc2 = ((WriteWithAICreationViewModel) this.A01).A0A;
                C40959JZo c40959JZoA1F2 = AbstractC36435HSq.A1F(c0wc2);
                C41757Jn2 c41757Jn23 = AbstractC36435HSq.A1F(((WriteWithAICreationViewModel) this.A01).A0A).A02;
                boolean z22 = c41757Jn23.A03;
                boolean z32 = c41757Jn23.A01;
                C24750yX.A0G(arrayList, 3);
                C41757Jn2 c41757Jn222 = new C41757Jn2(arrayList, z22, false, z32);
                InterfaceC44627Kzl interfaceC44627Kzl2 = c40959JZoA1F2.A04;
                String str22 = c40959JZoA1F2.A06;
                String str32 = c40959JZoA1F2.A07;
                String str42 = c40959JZoA1F2.A05;
                c0wc2.D60(C40959JZo.A00(c40959JZoA1F2.A00, c40959JZoA1F2.A01, c41757Jn222, c40959JZoA1F2.A03, interfaceC44627Kzl2, str22, str32, str42, c40959JZoA1F2.A08, c40959JZoA1F2.A09));
                return C0Es.A00;
            case 18:
                C0AY c0ay11 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA04);
                    C39705ItX.A00.mo0d(((C42893KPs) this.A01).A08, "Starting link switching job");
                    C42893KPs c42893KPs = (C42893KPs) this.A01;
                    C0WF c0wf = c42893KPs.A0U;
                    C0WF c0wf2 = c42893KPs.A0V;
                    C0WC c0wc3 = c42893KPs.A0J;
                    C0WC c0wc4 = c42893KPs.A0K;
                    C0WC c0wc5 = c42893KPs.A0S;
                    C0WF c0wf3 = c42893KPs.A0T;
                    C0WC c0wc6 = c42893KPs.A0H;
                    C0WC c0wc7 = c42893KPs.A0I;
                    C0WC c0wc8 = c42893KPs.A0O;
                    C0WC c0wc9 = c42893KPs.A0P;
                    C0WC c0wc10 = c42893KPs.A0M;
                    C0WC c0wc11 = c42893KPs.A0N;
                    C0WC c0wc12 = c42893KPs.A0Q;
                    C43766Kko c43766Kko = C43766Kko.A00;
                    InterfaceC17500kW[] interfaceC17500kWArr = {c0wf, c0wf2, c0wc3, c0wc4, c0wc5, c0wf3, c0wc6, c0wc7, c0wc8, c0wc9, c0wc10, c0wc11, c0wc12};
                    C43261Kbq c43261Kbq = new C43261Kbq(c42893KPs, 42);
                    this.A00 = 1;
                    if (C0BF.A00(this, new C43228KbF(interfaceC17500kWArr, 6), new C29057DmO(c43766Kko, (InterfaceC09350Kg) null, 25), c43261Kbq, interfaceC17500kWArr) == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                c39705ItX = C39705ItX.A00;
                str = ((C42893KPs) this.A01).A08;
                c39705ItX.mo0d(str, "Link switching job finished");
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                return AbstractC42006Jte.A02(this.A01);
            case 20:
                C0AY c0ay12 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C0AX.A01(objA04);
                    C39705ItX.A00.mo0d(((C42892KPr) this.A01).A06, "Starting link switching job");
                    C42892KPr c42892KPr = (C42892KPr) this.A01;
                    C0WC c0wc13 = c42892KPr.A0I;
                    C0WC c0wc14 = c42892KPr.A0J;
                    C0WC c0wc15 = c42892KPr.A0H;
                    C0WF c0wf4 = c42892KPr.A0K;
                    C0WC c0wc16 = c42892KPr.A0G;
                    C0WC c0wc17 = c42892KPr.A0F;
                    E56 e56 = E56.A00;
                    InterfaceC17500kW[] interfaceC17500kWArr2 = {c0wc13, c0wc14, c0wc15, c0wf4, c0wc16, c0wc17};
                    C59879TzB c59879TzB = new C59879TzB(c42892KPr, 1);
                    this.A00 = 1;
                    if (C0BF.A00(this, new C43228KbF(interfaceC17500kWArr2, 7), new C29057DmO(e56, (InterfaceC09350Kg) null, 26), c59879TzB, interfaceC17500kWArr2) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                c39705ItX = C39705ItX.A00;
                str = ((C42892KPr) this.A01).A06;
                c39705ItX.mo0d(str, "Link switching job finished");
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                C51251OoY c51251OoY = (C51251OoY) this.A01;
                C51251OoY.A06(c51251OoY, new C55043RYg(c51251OoY, 13));
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                C36564HYr c36564HYr = new C36564HYr(this.A01, (InterfaceC09350Kg) null, 48, 42);
                this.A00 = 1;
                objRepeatOnLifecycle = AbstractC42831uN.A00(this, c36564HYr);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 == 1) {
                        C0AX.A01(objA04);
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Device.A0A((Device) this.A01, "Stopped connections and waiting 500ms before retry");
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, 500L) == c0ay) {
                    return c0ay;
                }
                Device device = (Device) this.A01;
                device.A0C = null;
                EnumC39827IvY enumC39827IvY = device.A0S;
                if (enumC39827IvY != null && ((iOrdinal = enumC39827IvY.ordinal()) == 4 || iOrdinal == 5)) {
                    Device device2 = (Device) this.A01;
                    this.A00 = 2;
                    objRepeatOnLifecycle = Device.A01(device2, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Device device3 = (Device) this.A01;
                this.A00 = 1;
                objRepeatOnLifecycle = Device.A01(device3, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Device device4 = (Device) this.A01;
                this.A00 = 1;
                objRepeatOnLifecycle = Device.A03(device4, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 26:
                C0AY c0ay13 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    C0AX.A01(objA04);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 10000L) == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                }
                JUI jui = (JUI) this.A01;
                if (jui.A06) {
                    C08Q c08q = jui.A03;
                    if (c08q != null) {
                        c08q.invoke("[SNAM] Timeout error", "SNAM Timeout", true, "[SNAM] Timeout error");
                    }
                } else {
                    WarpLog.Companion.m481e("WARP.SnamServiceLauncher", "[SNAM] Start app timed out.", new String[0]);
                }
                ((JUI) this.A01).A05 = null;
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Device device5 = (Device) this.A01;
                device5.A0B = null;
                device5.A0A = null;
                device5.A09 = null;
                device5.A08 = null;
                this.A00 = 1;
                objRepeatOnLifecycle = device5.A0I(this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 28:
            case 29:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Transport transport = (Transport) this.A01;
                this.A00 = 1;
                objRepeatOnLifecycle = Transport.A00(transport, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA04);
                    return C0Es.A00;
                }
                C0AX.A01(objA04);
                Transport transport2 = (Transport) this.A01;
                this.A00 = 1;
                objRepeatOnLifecycle = Transport.A01(transport2, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                new C37029HhO(null, 1);
                throw AnonymousClass001.A0R("accessTokenChangedListener");
            case 32:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                obj4 = this.A01;
                z = true;
                return AbstractC22357AkI.A13(obj4, z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                obj4 = this.A01;
                z = false;
                return AbstractC22357AkI.A13(obj4, z);
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA04);
                return this.A01;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43328KdV(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2518$t = i;
    }
}

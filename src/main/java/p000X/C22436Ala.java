package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ala */
/* loaded from: classes6.dex */
public final class C22436Ala extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f909$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22436Ala(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f909$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C22436Ala c22436Ala) {
        C0AX.A01(obj);
        return c22436Ala.A01;
    }

    public static Object A01(Object obj, C22436Ala c22436Ala, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C22412AlC c22412AlC = new C22412AlC(obj, i);
        c22436Ala.A00 = 1;
        return interfaceC12090Wz.collect(c22412AlC, c22436Ala);
    }

    public static C22434AlY A02(Object obj, C22436Ala c22436Ala, int i) {
        C22434AlY c22434AlY = new C22434AlY(obj, null, i);
        c22436Ala.A00 = 1;
        return c22434AlY;
    }

    public static void A03(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22436Ala(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C22436Ala(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f909$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22436Ala) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:919:0x0a3c, code lost:
    
        if (A01(r4, r22, ((p000X.C23127Axe) r4.A08.getValue()).A05, 23) == r1) goto L920;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:642:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0897 A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v55, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Lifecycle lifecycle;
        Object objRepeatOnLifecycle;
        InterfaceC17500kW interfaceC17500kWA01;
        Lifecycle lifecycle2;
        InterfaceC17500kW interfaceC17500kWA012;
        String str;
        String str2;
        HT4 ht4A0J;
        boolean z;
        C17700kr c17700kr;
        C0WC c0wc;
        Object value;
        InterfaceC60216UDy interfaceC60216UDyA00;
        boolean z2;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J2;
        Object c25860CHg;
        Object objA01 = obj;
        switch (this.f909$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(objA01, this);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C29037Dlz c29037Dlz = new C29037Dlz(fragment, null, 49);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz, this);
                if (objRepeatOnLifecycle == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                B5U b5u = (B5U) A00(objA01, this);
                objRepeatOnLifecycle = C0B1.A00(this, A02(b5u, this, 9), AbstractC22353AkE.A0Z(b5u.A06).A0U);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(objA01, this);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22436Ala c22436Ala = new C22436Ala(fragment2, null, 1);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22436Ala, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C23357B5d c23357B5d = (C23357B5d) A00(objA01, this);
                objRepeatOnLifecycle = C0B1.A00(this, A02(c23357B5d, this, 12), AbstractC22353AkE.A0Z(c23357B5d.A0A).A0f);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A00(objA01, this);
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                C22436Ala c22436Ala2 = new C22436Ala(fragment3, null, 3);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c22436Ala2, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((AbstractC25831CFz) A00(objA01, this)).A1d();
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C71 c71 = (C71) A00(objA01, this);
                C0WF c0wf = ((C23138Axp) c71.A02.getValue()).A06;
                C22436Ala c22436Ala3 = new C22436Ala(c71, null, 5);
                this.A00 = 1;
                objRepeatOnLifecycle = C0B1.A00(this, c22436Ala3, c0wf);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23138Axp c23138Axp = (C23138Axp) A00(objA01, this);
                long j = C23138Axp.A07;
                C0WC c0wc2 = c23138Axp.A05;
                c0wc2.D60(C46119Lqo.A00((C46119Lqo) c0wc2.getValue(), new D5V(null, C25873CHt.A00, null, C17700kr.A00), null, null, null, null, null, 126));
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C23138Axp c23138Axp2 = (C23138Axp) A00(objA01, this);
                long j2 = C23138Axp.A07;
                C0WC c0wc3 = c23138Axp2.A05;
                D5R d5r = new D5R(((C46119Lqo) c0wc3.getValue()).A03, ((C46119Lqo) c0wc3.getValue()).A06);
                if (!C24750yX.areEqual(c23138Axp2.A03, d5r)) {
                    MetaAiCustomizationRepository metaAiCustomizationRepository = c23138Axp2.A04;
                    this.A00 = 1;
                    if (metaAiCustomizationRepository.A01.A01(d5r, this) != c0ay) {
                        objRepeatOnLifecycle = C0Es.A00;
                        if (objRepeatOnLifecycle == c0ay) {
                        }
                    }
                    return c0ay;
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C27633Cz0 c27633Cz0 = (C27633Cz0) A00(objA01, this);
                C23119AxV c23119AxV = (C23119AxV) c27633Cz0.A02.getValue();
                objRepeatOnLifecycle = C0B1.A00(this, A02(c27633Cz0, this, 18), C0BB.A01(new C29055DmI(1, null), c23119AxV.A03, c23119AxV.A04));
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C27633Cz0 c27633Cz02 = (C27633Cz0) A00(objA01, this);
                Fragment fragment4 = c27633Cz02.A00;
                Lifecycle.State state4 = Lifecycle.State.STARTED;
                C22436Ala c22436Ala4 = new C22436Ala(c27633Cz02, null, 9);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment4, state4, c22436Ala4, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                MetaAiDigestFragment metaAiDigestFragment = (MetaAiDigestFragment) A00(objA01, this);
                objRepeatOnLifecycle = C0B1.A00(this, A02(metaAiDigestFragment, this, 19), ((C23127Axe) metaAiDigestFragment.A08.getValue()).A07);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    MetaAiDigestFragment metaAiDigestFragment2 = (MetaAiDigestFragment) A00(objA01, this);
                    break;
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 13:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment5 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment5, Lifecycle.State.STARTED, A02(fragment5, this, 20), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 14:
                C0AY c0ay2 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    B3Z b3z = (B3Z) A00(objA01, this);
                    if (A01(b3z, this, ((C23127Axe) b3z.A05.getValue()).A06, 24) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 15:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment6 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment6, Lifecycle.State.STARTED, A02(fragment6, this, 21), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                MetaAiDigestComposerLayout metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) A00(objA01, this);
                CYX cyx = metaAiDigestComposerLayout.A01;
                if (cyx == null) {
                    C24750yX.A0O("metaAiDigestMessageHandler");
                    throw C0RU.createAndThrow();
                }
                String str3 = metaAiDigestComposerLayout.A0C;
                if (str3 != null) {
                    return cyx.A00(str3);
                }
                C24750yX.A0O("userId");
                throw C0RU.createAndThrow();
            case 17:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt = ((C23127Axe) A00(objA01, this)).A02;
                DKL dkl = DKL.A00;
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC12030Wt.emit(dkl, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt2 = ((C23127Axe) A00(objA01, this)).A02;
                DKK dkk = DKK.A00;
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC12030Wt2.emit(dkk, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt3 = ((C23127Axe) A00(objA01, this)).A02;
                DKM dkm = DKM.A00;
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC12030Wt3.emit(dkm, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt4 = ((C23127Axe) A00(objA01, this)).A02;
                DKO dko = DKO.A00;
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC12030Wt4.emit(dko, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt5 = ((C23127Axe) A00(objA01, this)).A02;
                DKN dkn = DKN.A00;
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC12030Wt5.emit(dkn, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 == 1) {
                        C0AX.A01(objA01);
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                CSB csb = (CSB) ((C28432DaP) A00(objA01, this)).A03.getValue();
                this.A00 = 1;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                FbUserSession fbUserSession = csb.A01;
                graphQlQueryParamSetA0U.A06("user_id", ((FbUserSessionImpl) fbUserSession).A02);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23462B9f.class, null, "HasMEmuProfile", null, "fbandroid", null, 960380420, 0, 2641914863L, 2641914863L, false, true));
                C24750yX.A0G(fbUserSession, 0);
                C79W c79wA00 = AbstractC99564kv.A00(csb.A00, fbUserSession, C0RG.A0C);
                ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
                c84793wtA0F.A04 = 0L;
                objA01 = C28018DIp.A00(c84793wtA0F, c79wA00, AbstractC22360AkL.A0w(this), 9);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                JGU jgu = (JGU) objA01;
                Object obj2 = this.A01;
                if (!(jgu instanceof C25860CHg)) {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    return C0Es.A00;
                }
                Object obj3 = ((C25860CHg) jgu).A00;
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C22434AlY c22434AlY = new C22434AlY(obj3, obj2, null, 22);
                this.A00 = 2;
                objRepeatOnLifecycle = AbstractC42681u7.A00(this, abstractC63382trA00, c22434AlY);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 23:
                C0AY c0ay3 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C6Z c6z = (C6Z) A00(objA01, this);
                    if (A01(c6z, this, ((C23137Axo) c6z.A05.getValue()).A04, 25) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 24:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment7 = (Fragment) A00(objA01, this);
                Lifecycle.State state5 = Lifecycle.State.CREATED;
                C22436Ala c22436Ala5 = new C22436Ala(fragment7, null, 23);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment7, state5, c22436Ala5, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 25:
                C0AY c0ay4 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    MemuSettingFragment memuSettingFragment = (MemuSettingFragment) A00(objA01, this);
                    if (A01(memuSettingFragment, this, ((C23098Ax4) memuSettingFragment.A09.getValue()).A08, 26) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 26:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment8 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment8, Lifecycle.State.CREATED, A02(fragment8, this, 25), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 27:
                C0AY c0ay5 = C0AY.A02;
                int i25 = this.A00;
                if (i25 == 0) {
                    MemuSettingFragment memuSettingFragment2 = (MemuSettingFragment) A00(objA01, this);
                    if (A01(memuSettingFragment2, this, ((C23098Ax4) memuSettingFragment2.A09.getValue()).A07, 27) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 28:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment9 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment9, Lifecycle.State.CREATED, A02(fragment9, this, 26), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 29:
                C0AY c0ay6 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C25717C6o c25717C6o = (C25717C6o) A00(objA01, this);
                    if (A01(c25717C6o, this, ((C23098Ax4) c25717C6o.A04.getValue()).A08, 28) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 30:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment10 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment10, Lifecycle.State.CREATED, A02(fragment10, this, 27), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 31:
                C0AY c0ay7 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    CSB csb2 = (CSB) ((C23098Ax4) A00(objA01, this)).A04.getValue();
                    this.A00 = 1;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    FbUserSession fbUserSession2 = csb2.A01;
                    graphQlQueryParamSetA0U2.A06("user_id", ((FbUserSessionImpl) fbUserSession2).A02);
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(B9Y.class, "DeleteMEmuProfile", null, null, "fbandroid", -129595987, 0, 4115430240L, 4115430240L, false, true));
                    C24750yX.A0G(fbUserSession2, 0);
                    objA01 = C28018DIp.A00(c99824lLA02, AbstractC99564kv.A00(csb2.A00, fbUserSession2, C0RG.A0C), AbstractC22360AkL.A0w(this), 6);
                    if (objA01 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i29 != 1) {
                        C0AX.A01(objA01);
                        c25860CHg = new C25860CHg(C0Es.A00);
                        C23098Ax4 c23098Ax4 = (C23098Ax4) this.A01;
                        if (!(c25860CHg instanceof C25860CHg)) {
                            if (!(c25860CHg instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            C23098Ax4.A00(c23098Ax4, null, U5H.A01, true, true);
                            str = "MemuSettingFragmentViewModel";
                            str2 = "failed to delete MEmu profile";
                            C18960nH.A0E(str, str2);
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA01);
                }
                c25860CHg = (JGU) objA01;
                Object obj4 = this.A01;
                if (!(c25860CHg instanceof C25860CHg)) {
                    if (!(c25860CHg instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C23098Ax4 c23098Ax42 = (C23098Ax4) this.A01;
                    if (!(c25860CHg instanceof C25860CHg)) {
                    }
                    return C0Es.A00;
                }
                Object obj5 = ((C25860CHg) c25860CHg).A00;
                AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                C22434AlY c22434AlY2 = new C22434AlY(obj5, obj4, null, 28);
                this.A00 = 2;
                if (AbstractC42681u7.A00(this, abstractC63382trA002, c22434AlY2) == c0ay7) {
                    return c0ay7;
                }
                c25860CHg = new C25860CHg(C0Es.A00);
                C23098Ax4 c23098Ax422 = (C23098Ax4) this.A01;
                if (!(c25860CHg instanceof C25860CHg)) {
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay8 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    CSB csb3 = (CSB) ((C23098Ax4) A00(objA01, this)).A04.getValue();
                    this.A00 = 1;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                    FbUserSession fbUserSession3 = csb3.A01;
                    graphQlQueryParamSetA0U3.A06("user_id", ((FbUserSessionImpl) fbUserSession3).A02);
                    C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U3, new C84783ws(C23460B9d.class, null, "FetchMEmuProfile", null, "fbandroid", null, 588931201, 0, 2051773317L, 2051773317L, false, true));
                    C24750yX.A0G(fbUserSession3, 0);
                    C79W c79wA002 = AbstractC99564kv.A00(csb3.A00, fbUserSession3, C0RG.A0C);
                    ((AbstractC91064Mx) c84793wtA0F2).A03 = 0L;
                    c84793wtA0F2.A04 = 0L;
                    objA01 = C28018DIp.A00(c84793wtA0F2, c79wA002, AbstractC22360AkL.A0w(this), 8);
                    if (objA01 == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                Object c25860CHg2 = (JGU) objA01;
                C23098Ax4 c23098Ax43 = (C23098Ax4) this.A01;
                if (c25860CHg2 instanceof C25860CHg) {
                    HT4 ht4 = (HT4) ((C25860CHg) c25860CHg2).A00;
                    if (ht4 == null || (ht4A0J2 = C18N.A0J(ht4, C23459B9c.class, 1976869878, -652574822)) == null) {
                        ht4A0J = null;
                    } else {
                        ht4A0J = C18N.A0J(ht4A0J2, C23458B9b.class, -309425751, 1761352525);
                        if (ht4A0J != null) {
                            ImmutableList immutableListA0c = ht4A0J.A0c(-1185250696, B9Z.class, -390083994);
                            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                            Iterator it = immutableListA0c.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                HT4 ht42 = (HT4) next;
                                if (ht42.A0m() != null && ht42.A0t(-1385596168) != null && ht42.A0h(CMW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1439500848) == CMW.CAMERA_ROLL) {
                                    arrayListA0y.add(next);
                                }
                            }
                            ?? A1R = AnonymousClass177.A1R(arrayListA0y);
                            Iterator it2 = arrayListA0y.iterator();
                            while (it2.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                String strA0m = ht4A0V.A0m();
                                if (strA0m == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0t = ht4A0V.A0t(-1385596168);
                                if (strA0t == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                A1R.add(new C23944BRv(strA0m, strA0t));
                            }
                            z = true;
                            c17700kr = A1R;
                        }
                        c0wc = c23098Ax43.A06;
                        do {
                            value = c0wc.getValue();
                            interfaceC60216UDyA00 = TSj.A00(c17700kr);
                            if (ht4A0J != null || (treeJNIA0L = ht4A0J.A0L(1434631203, C23457B9a.class, -1778127966)) == null) {
                                z2 = false;
                            } else {
                                z2 = true;
                                if (!treeJNIA0L.getBooleanValue(76603392)) {
                                }
                            }
                            return C0Es.A00;
                        } while (!c0wc.AH4(value, new BTG(interfaceC60216UDyA00, 10, z, false, z2)));
                        AbstractC22357AkI.A0Q(c23098Ax43.A02).A0H(z);
                        c25860CHg2 = new C25860CHg(C0Es.A00);
                    }
                    z = false;
                    c17700kr = C17700kr.A00;
                    c0wc = c23098Ax43.A06;
                    do {
                        value = c0wc.getValue();
                        interfaceC60216UDyA00 = TSj.A00(c17700kr);
                        if (ht4A0J != null) {
                            z2 = false;
                        }
                        return C0Es.A00;
                    } while (!c0wc.AH4(value, new BTG(interfaceC60216UDyA00, 10, z, false, z2)));
                    AbstractC22357AkI.A0Q(c23098Ax43.A02).A0H(z);
                    c25860CHg2 = new C25860CHg(C0Es.A00);
                } else if (!(c25860CHg2 instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                if (!(c25860CHg2 instanceof C25860CHg)) {
                    if (!(c25860CHg2 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    str = "MemuSettingFragmentViewModel";
                    str2 = "failed to query MEmu profile status";
                    C18960nH.A0E(str, str2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay9 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    long j3 = ((C27370Ctc) A00(objA01, this)).A00;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j3) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i31 != 1) {
                        C0AX.A01(objA01);
                        if (AnonymousClass001.A1U(objA01)) {
                            C27370Ctc c27370Ctc = (C27370Ctc) this.A01;
                            C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(c27370Ctc.A04);
                            long jA00 = C273418w.A00(c27370Ctc.A05);
                            C48c c48cA02 = C45401z8.A02(c45401z8A0Q);
                            c48cA02.CkB(C45401z8.A05(c45401z8A0Q).A00("meta_ai_last_nudge_trigger_timestamp"), jA00);
                            c48cA02.commit();
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA01);
                }
                C27370Ctc c27370Ctc2 = (C27370Ctc) this.A01;
                c27370Ctc2.A07 = false;
                AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = c27370Ctc2.A06;
                C273418w.A0G(c27370Ctc2.A03);
                boolean zA1X = C18N.A1X(C1CO.A0B(c27370Ctc2.A02, 0), 36324849114830790L);
                this.A00 = 2;
                objA01 = aiBotProactiveNudgingRepository.A01(this, zA1X);
                if (objA01 == c0ay9) {
                    return c0ay9;
                }
                if (AnonymousClass001.A1U(objA01)) {
                }
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C43021uj c43021uj = (C43021uj) A00(objA01, this);
                objRepeatOnLifecycle = C0B1.A00(this, A02(c43021uj, this, 34), c43021uj.A0R);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(((C43021uj) this.A01).A0A);
                return C0Es.A00;
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(((C43021uj) this.A01).A0A);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay10 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C23332B4b c23332B4b = (C23332B4b) A00(objA01, this);
                    if (A01(c23332B4b, this, C23332B4b.A02(c23332B4b).A0S, 30) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23332B4b.A03((C23332B4b) A00(objA01, this));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C23332B4b c23332B4b2 = (C23332B4b) A00(objA01, this);
                objRepeatOnLifecycle = C0B1.A00(this, A02(c23332B4b2, this, 39), C23332B4b.A02(c23332B4b2).A0R);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay11 = C0AY.A02;
                int i35 = this.A00;
                if (i35 == 0) {
                    C23332B4b c23332B4b3 = (C23332B4b) A00(objA01, this);
                    if (A01(c23332B4b3, this, C23332B4b.A02(c23332B4b3).A0Z, 31) == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                Fragment fragment11 = (Fragment) A00(objA01, this);
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(fragment11, Lifecycle.State.CREATED, A02(fragment11, this, 40), this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i37 = this.A00;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = ((InterfaceC30131E9r) ((C23332B4b) A00(objA01, this)).A09.getValue()).Ahw();
                if (metaAiRsysSdkRealTimeSessionAhw != null) {
                    this.A00 = 1;
                    objRepeatOnLifecycle = metaAiRsysSdkRealTimeSessionAhw.A00(null, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                int i38 = this.A00;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                DQS dqs = (DQS) A00(objA01, this);
                InterfaceC17500kW interfaceC17500kW = ((C43021uj) C273418w.A0D(dqs.A03)).A0D;
                C22412AlC c22412AlCA00 = C22412AlC.A00(dqs, 32);
                this.A00 = 1;
                objRepeatOnLifecycle = interfaceC17500kW.collect(c22412AlCA00, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i39 = this.A00;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                DQS dqs2 = (DQS) A00(objA01, this);
                Lifecycle lifecycle3 = dqs2.A02.getLifecycle();
                Lifecycle.State state6 = Lifecycle.State.STARTED;
                C22436Ala c22436Ala6 = new C22436Ala(dqs2, null, 44);
                this.A00 = 1;
                objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle3, state6, c22436Ala6, this);
                if (objRepeatOnLifecycle == c0ay) {
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i40 = this.A00;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb = (C28358DWb) A00(objA01, this);
                C25859CHf c25859CHf = (C25859CHf) c28358DWb.A03;
                if (c25859CHf != null && (interfaceC17500kWA012 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf).A0X, 17))) != null) {
                    C22412AlC c22412AlCA002 = C22412AlC.A00(c28358DWb, 33);
                    this.A00 = 1;
                    objRepeatOnLifecycle = interfaceC17500kWA012.collect(c22412AlCA002, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i41 = this.A00;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb2 = (C28358DWb) A00(objA01, this);
                Fragment fragment12 = c28358DWb2.A03;
                if (fragment12 != null && (lifecycle2 = fragment12.getLifecycle()) != null) {
                    Lifecycle.State state7 = Lifecycle.State.STARTED;
                    C22436Ala c22436Ala7 = new C22436Ala(c28358DWb2, null, 46);
                    this.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle2, state7, c22436Ala7, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i42 = this.A00;
                if (i42 != 0) {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb3 = (C28358DWb) A00(objA01, this);
                C25859CHf c25859CHf2 = (C25859CHf) c28358DWb3.A03;
                if (c25859CHf2 != null && (interfaceC17500kWA01 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf2).A0X, 18))) != null) {
                    C22412AlC c22412AlCA003 = C22412AlC.A00(c28358DWb3, 34);
                    this.A00 = 1;
                    objRepeatOnLifecycle = interfaceC17500kWA01.collect(c22412AlCA003, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i43 = this.A00;
                if (i43 != 0) {
                    if (i43 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C28358DWb c28358DWb4 = (C28358DWb) A00(objA01, this);
                Fragment fragment13 = c28358DWb4.A03;
                if (fragment13 != null && (lifecycle = fragment13.getLifecycle()) != null) {
                    Lifecycle.State state8 = Lifecycle.State.STARTED;
                    C22436Ala c22436Ala8 = new C22436Ala(c28358DWb4, null, 48);
                    this.A00 = 1;
                    objRepeatOnLifecycle = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state8, c22436Ala8, this);
                    if (objRepeatOnLifecycle == c0ay) {
                    }
                }
                return C0Es.A00;
        }
    }
}

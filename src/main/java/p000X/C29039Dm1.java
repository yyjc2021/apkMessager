package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm1 */
/* loaded from: classes6.dex */
public final class C29039Dm1 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1459$t;
    public int A00;
    public Object A01;
    public boolean A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29039Dm1(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1459$t = i;
        this.A01 = obj;
        this.A02 = z;
        this.A03 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        boolean z2;
        int i2;
        switch (this.f1459$t) {
            case 0:
                z = this.A02;
                obj2 = this.A03;
                obj3 = this.A01;
                i = 0;
                break;
            case 1:
                obj3 = this.A01;
                z = this.A02;
                obj2 = this.A03;
                i = 1;
                break;
            case 2:
                obj3 = this.A01;
                z = this.A02;
                obj2 = this.A03;
                i = 2;
                break;
            case 3:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 3;
                break;
            case 4:
                C29039Dm1 c29039Dm1 = new C29039Dm1((InterfaceC30159EAt) this.A01, (C43021uj) this.A03, interfaceC09350Kg);
                c29039Dm1.A02 = AnonymousClass001.A1U(obj);
                return c29039Dm1;
            case 5:
                obj4 = this.A03;
                z2 = this.A02;
                i2 = 5;
                C29039Dm1 c29039Dm12 = new C29039Dm1(obj4, interfaceC09350Kg, i2, z2);
                c29039Dm12.A01 = obj;
                return c29039Dm12;
            case 6:
                obj3 = this.A01;
                obj2 = this.A03;
                z = this.A02;
                i = 6;
                break;
            case 7:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 7;
                break;
            case 8:
                return new C29039Dm1(this.A03, interfaceC09350Kg, 8, this.A02);
            case 9:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 9;
                break;
            case 10:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 10;
                break;
            case 11:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 11;
                break;
            case 12:
                obj2 = this.A03;
                obj3 = this.A01;
                z = this.A02;
                i = 12;
                break;
            case 13:
                obj4 = this.A03;
                z2 = this.A02;
                i2 = 13;
                C29039Dm1 c29039Dm122 = new C29039Dm1(obj4, interfaceC09350Kg, i2, z2);
                c29039Dm122.A01 = obj;
                return c29039Dm122;
            default:
                obj4 = this.A03;
                z2 = this.A02;
                i2 = 14;
                C29039Dm1 c29039Dm1222 = new C29039Dm1(obj4, interfaceC09350Kg, i2, z2);
                c29039Dm1222.A01 = obj;
                return c29039Dm1222;
        }
        return new C29039Dm1(obj3, obj2, interfaceC09350Kg, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29039Dm1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:293:0x0240, code lost:
    
        if (r0 != r6) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x032c, code lost:
    
        if (r1 == r2) goto L338;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0159 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0242 A[PHI: r6
      0x0242: PHI (r6v7 ??) = (r6v5 ??), (r6v10 ??) binds: [B:293:0x0240, B:258:0x0157] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.0WC, X.0Wt] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        MusicPickerBottomSheetFragment musicPickerBottomSheetFragment;
        String str;
        Object value;
        BTG btg;
        HT4 ht4A0J;
        TreeJNI treeJNIA0L;
        Object objA05;
        C0WC c0wc;
        Object objA00;
        ?? A1S;
        C4D0 c4d0;
        List list;
        List list2;
        Object value2;
        int iIntValue;
        JZE jze;
        Object objA002 = obj;
        switch (this.f1459$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                boolean z = this.A02;
                C37634Hu9 c37634Hu9 = (C37634Hu9) this.A03;
                List list3 = C44C.A0J;
                InterfaceC44596KzG interfaceC44596KzG = c37634Hu9.A03;
                if (z) {
                    interfaceC44596KzG.CTA(AbstractC93734aB.A0B(c37634Hu9.A02), (C37635HuA) this.A01);
                } else {
                    interfaceC44596KzG.C0k((C37635HuA) this.A01);
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                Object obj2 = this.A01;
                boolean z2 = this.A02;
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A03;
                (z2 ? aiBotCreationViewModel.A0Z : aiBotCreationViewModel.A0a).D60(obj2);
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                HT4 ht4 = (HT4) this.A01;
                boolean zA1V = false;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C23464B9h.class, -1414644877, -863993295)) != null && (treeJNIA0L = ht4A0J.A0L(1434631203, C23463B9g.class, 758933405)) != null) {
                    zA1V = AbstractC165627oS.A1V(treeJNIA0L.getBooleanValue(76603392) ? 1 : 0);
                }
                if (zA1V != this.A02) {
                    C18960nH.A0E("MemuSettingFragmentViewModel", "updating MEmu in Feed settings was not completely successful");
                }
                C23098Ax4 c23098Ax4 = (C23098Ax4) this.A03;
                C0WC c0wc2 = c23098Ax4.A06;
                do {
                    value = c0wc2.getValue();
                    btg = (BTG) value;
                } while (!c0wc2.AH4(value, BTG.A00((InterfaceC60216UDy) btg.A00, btg.A02, btg.A03, btg.A04, zA1V)));
                C0WC c0wc3 = c23098Ax4.A05;
                boolean z3 = this.A02;
                C23891BPs c23891BPs = new C23891BPs();
                c23891BPs.A00 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA00 = c23891BPs;
                c0wc = c0wc3;
                c0wc.D60(objA00);
                return C0Es.A00;
            case 3:
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                MetaAiRepository metaAiRepositoryA05 = C143036mS.A05((C143036mS) this.A03);
                boolean z4 = this.A02;
                this.A00 = 1;
                objA05 = metaAiRepositoryA05.A05(this, z4);
                A1S = c0ay2;
                break;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                if (this.A02) {
                    ((InterfaceC30159EAt) this.A01).ChT();
                    ((C43021uj) this.A03).A0B.A00();
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA002);
                    c4d0 = (C4D0) this.A01;
                    Object obj3 = this.A03;
                    this.A01 = c4d0;
                    this.A00 = 1;
                    objA002 = AbstractC42831uN.A00(this, new C22429AlT(obj3, null, 34));
                    if (objA002 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i2 != 1) {
                        Object obj4 = this.A01;
                        if (i2 != 2) {
                            C0AX.A01(objA002);
                            return obj4;
                        }
                        list2 = (List) obj4;
                        C0AX.A01(objA002);
                        list = list2;
                        C27352CtE c27352CtE = (C27352CtE) this.A03;
                        A1S = AnonymousClass177.A1S(list);
                        for (Object obj5 : list) {
                            Object obj6 = c27352CtE.A06.get(AbstractC22352AkD.A0k(obj5.hashCode()));
                            if (obj6 != null) {
                                obj5 = obj6;
                            }
                            A1S.add(obj5);
                        }
                        ?? r0 = c27352CtE.A07;
                        this.A01 = A1S;
                        this.A00 = 3;
                        return r0.emit(A1S, this) != c0ay ? c0ay : A1S;
                    }
                    c4d0 = (C4D0) this.A01;
                    C0AX.A01(objA002);
                }
                list = (List) objA002;
                if (this.A02) {
                    C27352CtE c27352CtE2 = (C27352CtE) this.A03;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj7 : list) {
                        if (c27352CtE2.A06.get(AbstractC22352AkD.A0k(obj7.hashCode())) == null) {
                            arrayListA0t.add(obj7);
                        }
                    }
                    ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
                    Iterator it = arrayListA0t.iterator();
                    while (it.hasNext()) {
                        arrayListA1S.add(AbstractC22356AkH.A11(new C29046Dm8(it.next(), c27352CtE2, null, 12), c4d0));
                    }
                    this.A01 = list;
                    this.A00 = 2;
                    if (AbstractC126935yV.A00(arrayListA1S, this) != c0ay) {
                        list2 = list;
                        list = list2;
                    }
                    return c0ay;
                }
                C27352CtE c27352CtE3 = (C27352CtE) this.A03;
                A1S = AnonymousClass177.A1S(list);
                while (r4.hasNext()) {
                }
                ?? r02 = c27352CtE3.A07;
                this.A01 = A1S;
                this.A00 = 3;
                if (r02.emit(A1S, this) != c0ay) {
                }
            case 6:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                AvatarCoinFlipRepository avatarCoinFlipRepository = (AvatarCoinFlipRepository) this.A01;
                C25169Bra c25169Bra = (C25169Bra) this.A03;
                int[] iArr = C25169Bra.A06;
                String str2 = c25169Bra.A03;
                boolean z5 = this.A02;
                CJJ cjj = c25169Bra.A01;
                this.A00 = 1;
                objA05 = avatarCoinFlipRepository.A00(cjj, str2, this, z5);
                A1S = c0ay3;
                break;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                NuxLoadingViewData nuxLoadingViewData = (NuxLoadingViewData) this.A03;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
                boolean z6 = this.A02;
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) AbstractC22361AkM.A0v(nuxLoadingViewData.A03).getValue();
                this.A00 = 1;
                objA05 = NuxLoadingViewData.A02(lifecycleOwner, interfaceC89114Dn, nuxLoadingViewData, this, z6);
                A1S = c0ay4;
                break;
            case 8:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA002);
                    musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this.A03;
                    C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                    MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = musicPickerBottomSheetFragment.A05;
                    if (musicListGraphQLOptimalFetcher == null) {
                        C24750yX.A0O("musicListGraphQLOptimalFetcher");
                        throw C0RU.createAndThrow();
                    }
                    musicPickerBottomSheetFragment.requireContext();
                    String str3 = musicPickerBottomSheetFragment.A0H;
                    int iIntValue2 = musicPickerBottomSheetFragment.A07.intValue();
                    if (iIntValue2 == 0) {
                        str = "MSGR_STORIES";
                    } else if (iIntValue2 == 1) {
                        str = "MSGR_NOTES";
                    } else {
                        if (iIntValue2 != 2) {
                            throw C18N.A16();
                        }
                        str = "MSGR_DIRECT_MUSIC_STICKER";
                    }
                    String str4 = musicPickerBottomSheetFragment.A08;
                    String str5 = str4.length() != 0 ? str4 : null;
                    boolean z7 = this.A02;
                    this.A01 = musicPickerBottomSheetFragment;
                    this.A00 = 1;
                    objA002 = musicListGraphQLOptimalFetcher.A00(str3, str, str5, this, 20, z7);
                    break;
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    musicPickerBottomSheetFragment = (MusicPickerBottomSheetFragment) this.A01;
                    C0AX.A01(objA002);
                }
                C27421Cun c27421Cun2 = MusicPickerBottomSheetFragment.A0K;
                musicPickerBottomSheetFragment.A09 = (List) objA002;
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment2 = (MusicPickerBottomSheetFragment) this.A03;
                musicPickerBottomSheetFragment2.A0C = musicPickerBottomSheetFragment2.A09.isEmpty();
                MusicPickerBottomSheetFragment.A06(musicPickerBottomSheetFragment2, EnumC25902CJa.A02);
                return C0Es.A00;
            case 9:
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                ReactionsRepository reactionsRepository = ((C23132Axj) this.A03).A00;
                reactionsRepository.A06 = reactionsRepository.A04((ImmutableList) this.A01, C18N.A0c(), this.A02);
                C0WC c0wc4 = reactionsRepository.A08;
                objA00 = ReactionsRepository.A00(reactionsRepository, 0, 50);
                c0wc = c0wc4;
                c0wc.D60(objA00);
                return C0Es.A00;
            case 11:
            case 12:
                C0AY c0ay5 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA002);
                    return C0Es.A00;
                }
                C0AX.A01(objA002);
                ReactionsRepository reactionsRepository2 = ((C23132Axj) this.A03).A00;
                ImmutableList immutableList = (ImmutableList) this.A01;
                boolean z8 = this.A02;
                this.A00 = 1;
                objA05 = reactionsRepository2.A05(immutableList, this, z8);
                A1S = c0ay5;
                break;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                C03R c03r = (C03R) this.A01;
                C0WC c0wc5 = ((ImagineGenerationImageRepository) this.A03).A0A;
                boolean z9 = this.A02;
                do {
                    value2 = c0wc5.getValue();
                    JZE jze2 = (JZE) value2;
                    if (jze2 == null) {
                        jze = null;
                    } else {
                        C40957JZm c40957JZm = (C40957JZm) c03r.first;
                        J15 j15 = (J15) c03r.second;
                        Integer numValueOf = Integer.valueOf(c40957JZm.A00);
                        if (!z9) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            Iterator it2 = jze2.A02.iterator();
                            iIntValue = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    iIntValue = -1;
                                } else if (((C41754Jmz) it2.next()).A02 != C0RG.A00) {
                                    iIntValue++;
                                }
                            }
                        }
                        C41754Jmz c41754JmzA01 = ImagineGenerationImageRepository.A01(j15, c40957JZm.A02, c40957JZm.A04);
                        ArrayList arrayListA0g = AbstractC12100Xa.A0g(jze2.A02);
                        if (iIntValue != -1) {
                            arrayListA0g.set(iIntValue, c41754JmzA01);
                        } else {
                            arrayListA0g.add(c41754JmzA01);
                        }
                        jze = new JZE(jze2.A01, arrayListA0g, jze2.A00, jze2.A03);
                    }
                } while (!c0wc5.AH4(value2, jze));
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29039Dm1(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1459$t = i;
        this.A03 = obj;
        this.A02 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29039Dm1(InterfaceC30159EAt interfaceC30159EAt, C43021uj c43021uj, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1459$t = 4;
        this.A01 = interfaceC30159EAt;
        this.A03 = c43021uj;
    }
}

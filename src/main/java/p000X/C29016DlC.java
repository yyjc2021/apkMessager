package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memory.graphql.ManageAiMemoryService;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DlC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29016DlC extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1436$t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29016DlC(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.f1436$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        String str;
        int i;
        int i2 = this.f1436$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                str = this.A02;
                z = this.A03;
                i = 0;
                break;
            case 1:
                str = this.A02;
                z = this.A03;
                i = 1;
                break;
            case 2:
                z = this.A03;
                str = this.A02;
                i = 2;
                break;
            default:
                str = this.A02;
                z = this.A03;
                i = 3;
                break;
        }
        return new C29016DlC(obj2, str, interfaceC09350Kg, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29016DlC) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0103, code lost:
    
        if (r0 == r4) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0AY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.Alv, java.lang.Object] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object value;
        BSU bsu;
        Object obj2;
        List list;
        C0WC c0wc;
        Set setA0w;
        Object value2;
        BSU bsu2;
        Object value3;
        BSU bsu3;
        Object value4;
        BSU bsu4;
        Object objA02;
        Object obj3;
        Object next;
        C27352CtE c27352CtE;
        ConcurrentHashMap concurrentHashMap;
        Object objA05 = obj;
        switch (this.f1436$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA05);
                    CTB ctb = ((C23137Axo) this.A01).A00;
                    String str = this.A02;
                    boolean z = this.A03;
                    this.A00 = 1;
                    ManageAiMemoryService manageAiMemoryService = (ManageAiMemoryService) C273418w.A0D(ctb.A01);
                    FbUserSession fbUserSession = ctb.A00;
                    objA05 = z ? ManageAiMemoryService.A05(fbUserSession, manageAiMemoryService, str, this) : ManageAiMemoryService.A04(fbUserSession, manageAiMemoryService, str, this);
                    if (objA05 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                List list2 = (List) objA05;
                C0WC c0wc2 = ((C23137Axo) this.A01).A02;
                do {
                    value = c0wc2.getValue();
                    bsu = (BSU) value;
                } while (!c0wc2.AH4(value, BSU.A01(C0RG.A0C, bsu.A01, list2, bsu.A02, bsu.A03, bsu.A05, bsu.A06)));
                return C0Es.A00;
            case 1:
                obj2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA05);
                    C23137Axo c23137Axo = (C23137Axo) this.A01;
                    Integer num = C0RG.A0N;
                    C0WC c0wc3 = c23137Axo.A02;
                    do {
                        value4 = c0wc3.getValue();
                        bsu4 = (BSU) value4;
                    } while (!c0wc3.AH4(value4, BSU.A00(bsu4, num, bsu4.A01, bsu4.A05, bsu4.A06)));
                    C0WC c0wc4 = c23137Axo.A02;
                    int size = ((BSU) c0wc4.getValue()).A05.size();
                    int size2 = ((BSU) c0wc4.getValue()).A04.size();
                    CTB ctb2 = c23137Axo.A00;
                    String str2 = this.A02;
                    boolean z2 = this.A03;
                    if (size == size2) {
                        this.A00 = 1;
                        ManageAiMemoryService manageAiMemoryService2 = (ManageAiMemoryService) C273418w.A0D(ctb2.A01);
                        FbUserSession fbUserSession2 = ctb2.A00;
                        if (z2) {
                            objA02 = ManageAiMemoryService.A03(fbUserSession2, manageAiMemoryService2, str2, this);
                            break;
                        } else {
                            objA02 = ManageAiMemoryService.A02(fbUserSession2, manageAiMemoryService2, str2, this);
                            break;
                        }
                    } else {
                        ImmutableList immutableListA00 = AbstractC07670Bu.A00(((BSU) c0wc4.getValue()).A05);
                        this.A00 = 2;
                        ManageAiMemoryService manageAiMemoryService3 = (ManageAiMemoryService) C273418w.A0D(ctb2.A01);
                        FbUserSession fbUserSession3 = ctb2.A00;
                        objA05 = z2 ? ManageAiMemoryService.A01(fbUserSession3, manageAiMemoryService3, immutableListA00, this) : ManageAiMemoryService.A00(fbUserSession3, manageAiMemoryService3, immutableListA00, str2, this);
                        if (objA05 == obj2) {
                            return obj2;
                        }
                        list = (List) objA05;
                        C23137Axo c23137Axo2 = (C23137Axo) this.A01;
                        c0wc = c23137Axo2.A02;
                        Set setA0w2 = AbstractC12100Xa.A0w(((BSU) c0wc.getValue()).A04);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        while (r2.hasNext()) {
                        }
                        setA0w = AbstractC12100Xa.A0w(arrayListA0t);
                        do {
                            value2 = c0wc.getValue();
                            bsu2 = (BSU) value2;
                        } while (!c0wc.AH4(value2, BSU.A01(C0RG.A0C, bsu2.A01, AbstractC12100Xa.A0m(setA0w), bsu2.A02, bsu2.A03, C18170lm.A00, false)));
                        if (list.size() == 1) {
                        }
                    }
                } else if (i2 != 1) {
                    C0AX.A01(objA05);
                    list = (List) objA05;
                    C23137Axo c23137Axo22 = (C23137Axo) this.A01;
                    c0wc = c23137Axo22.A02;
                    Set setA0w22 = AbstractC12100Xa.A0w(((BSU) c0wc.getValue()).A04);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj4 : setA0w22) {
                        if (!list.contains(((MemoryData) obj4).A00)) {
                            arrayListA0t2.add(obj4);
                        }
                    }
                    setA0w = AbstractC12100Xa.A0w(arrayListA0t2);
                    do {
                        value2 = c0wc.getValue();
                        bsu2 = (BSU) value2;
                    } while (!c0wc.AH4(value2, BSU.A01(C0RG.A0C, bsu2.A01, AbstractC12100Xa.A0m(setA0w), bsu2.A02, bsu2.A03, C18170lm.A00, false)));
                    if (list.size() == 1) {
                        C0WC c0wc5 = c23137Axo22.A03;
                        String strA0w = C18N.A0w(list, 0);
                        C24750yX.A0G(strA0w, 1);
                        BV5 bv5 = new BV5();
                        bv5.A00 = strA0w;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c0wc5.DG3(bv5);
                    }
                } else {
                    C0AX.A01(objA05);
                    C0WC c0wc6 = ((C23137Axo) this.A01).A02;
                    do {
                        value3 = c0wc6.getValue();
                        bsu3 = (BSU) value3;
                    } while (!c0wc6.AH4(value3, BSU.A01(C0RG.A0C, bsu3.A01, C17700kr.A00, bsu3.A02, bsu3.A03, C18170lm.A00, false)));
                }
                return C0Es.A00;
            case 2:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA05);
                    Object obj5 = this.A01;
                    this.A00 = 1;
                    objA05 = AbstractC42831uN.A00(this, new C22429AlT(obj5, null, 34));
                    if (objA05 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                String str3 = this.A02;
                Iterator it = ((List) objA05).iterator();
                while (true) {
                    obj3 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (C24750yX.areEqual(((C22455Alv) next).A05, str3)) {
                        }
                    } else {
                        next = null;
                    }
                }
                obj2 = (C22455Alv) next;
                if (obj2 == 0 || (obj3 = (concurrentHashMap = (c27352CtE = (C27352CtE) this.A01).A06).get(AbstractC22352AkD.A0k(obj2.hashCode()))) != null) {
                    return obj3;
                }
                if (this.A03) {
                    C27579Cxx c27579CxxA00 = ((C27626Cys) C273418w.A0D(c27352CtE.A04)).A00(C0RG.A0u);
                    C22455Alv c22455AlvA00 = C27352CtE.A00(obj2, c27352CtE);
                    c27579CxxA00.A00();
                    concurrentHashMap.put(AbstractC22352AkD.A0k(obj2.hashCode()), c22455AlvA00);
                    return c22455AlvA00;
                }
                return obj2;
            default:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA05);
                    ReactionsRepository reactionsRepository = ((C23132Axj) this.A01).A00;
                    String str4 = this.A02;
                    boolean z3 = this.A03;
                    this.A00 = 1;
                    if (reactionsRepository.A06(str4, this, z3) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                return C0Es.A00;
        }
    }
}

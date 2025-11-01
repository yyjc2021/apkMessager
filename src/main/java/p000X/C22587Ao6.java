package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.oculus.auth.libraries.accountauth.AccountAuthProviderImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ao6 */
/* loaded from: classes6.dex */
public final class C22587Ao6 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f977$t;
    public int A00;
    public int A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22587Ao6(D8T d8t, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f977$t = 11;
        this.A02 = d8t;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2;
        Object obj2;
        int i3;
        int i4;
        switch (this.f977$t) {
            case 0:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 0;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 1:
                i = this.A00;
                i2 = 1;
                break;
            case 2:
                i = this.A00;
                i2 = 2;
                break;
            case 3:
                i = this.A00;
                i2 = 3;
                break;
            case 4:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 4;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 5:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 5;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 6:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 6;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 7:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 7;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 8:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 8;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 9:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 9;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 10:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 10;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 11:
                return new C22587Ao6((D8T) this.A02, interfaceC09350Kg);
            case 12:
                obj2 = this.A02;
                i3 = (short) this.A00;
                i4 = 12;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 13:
                obj2 = this.A02;
                i3 = (short) this.A00;
                i4 = 13;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 14:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 14;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 15:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 15;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            case 16:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 16;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
            default:
                obj2 = this.A02;
                i3 = this.A00;
                i4 = 17;
                return new C22587Ao6(obj2, interfaceC09350Kg, i3, i4);
        }
        C22587Ao6 c22587Ao6 = new C22587Ao6(interfaceC09350Kg, i, i2);
        c22587Ao6.A02 = obj;
        return c22587Ao6;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22587Ao6) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:243:0x0105, code lost:
    
        if (r0 != r5) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x02e5, code lost:
    
        if (r1 != 0) goto L337;
     */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0107 A[PHI: r5
      0x0107: PHI (r5v8 java.lang.Object) = (r5v4 java.lang.Object), (r5v9 java.lang.Object) binds: [B:243:0x0105, B:212:0x007f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x030d A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:342:0x030b -> B:336:0x02e5). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0K4 c0k4;
        long jA00;
        int i;
        String str;
        Object next;
        String str2;
        Object objA00;
        Object objEmit;
        C0AY c0ay;
        int i2;
        int i3;
        long jA02;
        Object obj2;
        int i4;
        InterfaceC09350Kg interfaceC09350Kg;
        int i5;
        switch (this.f977$t) {
            case 0:
                objA00 = C0AY.A02;
                int i6 = this.A01;
                if (i6 == 0) {
                    C0AX.A01(obj);
                    InterfaceC60060U5u interfaceC60060U5u = ((S6G) this.A02).A01;
                    int i7 = this.A00;
                    this.A01 = 1;
                    LazyListState lazyListState = ((TZR) interfaceC60060U5u).A00;
                    U9A u9a = LazyListState.A0O;
                    objEmit = lazyListState.Cu8(EnumC39729Ity.A02, this, new C29013Dl9(lazyListState, null, i7, 0, 0));
                    if (objEmit != objA00) {
                        objEmit = C0Es.A00;
                    }
                    if (objEmit != objA00) {
                        objEmit = C0Es.A00;
                        break;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                break;
            case 1:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((List) this.A02).size();
                return C0Es.A00;
            case 2:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 3:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((List) this.A02).size();
                return C0Es.A00;
            case 4:
                objA00 = C0AY.A02;
                int i8 = this.A01;
                if (i8 == 0) {
                    C0AX.A01(obj);
                    InterfaceC12030Wt interfaceC12030Wt = ((C23127Axe) this.A02).A02;
                    BV2 bv2 = new BV2(this.A00);
                    this.A01 = 1;
                    objEmit = interfaceC12030Wt.emit(bv2, this);
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 5:
                C0AY c0ay2 = C0AY.A02;
                int i9 = this.A01;
                boolean z = true;
                if (i9 == 0) {
                    C0AX.A01(obj);
                    CuckooApiManager.A01("update_folder_organization", null, null);
                    C4AO c4ao = CuckooApiManager.A00((CuckooApiManager) this.A02).A02(this.A00).A01;
                    C24750yX.A0C(c4ao);
                    this.A01 = 1;
                    obj = C2C2.A00(c4ao, this);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C5RU c5ru = (C5RU) obj;
                if (c5ru.A00 == 0) {
                    str2 = "update_folder_organization_success";
                } else {
                    z = false;
                    str2 = "update_folder_organization_failure";
                }
                CuckooApiManager.A01(str2, c5ru.A01, c5ru.A02);
                return Boolean.valueOf(z);
            case 6:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                UserFlowLogger userFlowLogger = (UserFlowLogger) this.A02;
                return new C27583Cy1(userFlowLogger, userFlowLogger.generateNewFlowId(this.A00));
            case 7:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22G c22gA0G = AbstractC22357AkI.A0G(((C23078Awj) this.A02).A03);
                MutableLiveData mutableLiveData = ((C23078Awj) this.A02).A01;
                int i10 = this.A00;
                Iterator<E> it = EnumC25942CKo.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((EnumC25942CKo) next).value == i10) {
                            if (next == null) {
                            }
                        }
                    }
                }
                next = EnumC25942CKo.A02;
                c22gA0G.A00(mutableLiveData, next);
                return C0Es.A00;
            case 8:
                Object obj3 = C0AY.A02;
                int i11 = this.A01;
                if (i11 == 0) {
                    C0AX.A01(obj);
                    ((AbstractC37439Hqf) this.A02).A0C("Fetching IG Auth Data");
                    Object obj4 = this.A02;
                    this.A01 = 1;
                    Object objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22494AmY(obj4, null, 30));
                    if (objA002 != obj3) {
                        objA002 = C0Es.A00;
                    }
                    if (objA002 == obj3) {
                        return obj3;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C30034E5x c30034E5x = (C30034E5x) this.A02;
                int i12 = this.A00;
                int iA02 = AbstractC30035E5y.A02(c30034E5x, i12);
                C41795Jni c41795JniA05 = AbstractC30035E5y.A05("IG Accounts", new JRA("Fetch IG Auth Data", new C22457Alx(iA02, 11, c30034E5x)), iA02);
                if (i12 > 0) {
                    C30034E5x.A01(c30034E5x, c41795JniA05);
                    List list = c30034E5x.A03;
                    if (list == null) {
                        str = "igActiveAccounts";
                    } else {
                        AbstractC30035E5y.A07("ACTIVE_ACCOUNT", list, c41795JniA05);
                        List list2 = c30034E5x.A05;
                        if (list2 == null) {
                            str = "igSavedAccounts";
                        } else {
                            AbstractC30035E5y.A07("SAVED_ACCOUNTS", list2, c41795JniA05);
                            List list3 = c30034E5x.A04;
                            if (list3 == null) {
                                str = "igInactiveAccounts";
                            } else {
                                AbstractC30035E5y.A07("INACTIVE_LOGGED_IN_ACCOUNTS", list3, c41795JniA05);
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Iterator it2 = C24750yX.A07(c41795JniA05).iterator();
                while (it2.hasNext()) {
                    c30034E5x.A0E((C41795Jni) it2.next());
                }
                return C0Es.A00;
            case 9:
                C0AY c0ay3 = C0AY.A02;
                int i13 = this.A01;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                MutationEngineLoggerImpl mutationEngineLoggerImpl = (MutationEngineLoggerImpl) this.A02;
                int i14 = this.A00;
                this.A01 = 1;
                if (MutationEngineLoggerImpl.A01(mutationEngineLoggerImpl, this, i14) == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 10:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C27600CyN c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A02).A04;
                C22397Akx c22397Akx = new C22397Akx(this.A00, 14);
                InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
                if (interfaceC186928qq != null) {
                    c22397Akx.invoke(interfaceC186928qq);
                } else {
                    C27600CyN.A00(C78333kU.A00, c27600CyN, c22397Akx, "SendVoiceStateEvent called before call object is available. Caching the action to execute later");
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay4 = C0AY.A02;
                int i15 = this.A01;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    this.A01 = 1;
                    if (AbstractC43261vF.A00(this) == c0ay4) {
                        return c0ay4;
                    }
                    jA00 = D8T.A00((D8T) this.A02);
                    ?? A1T = C18O.A1T((jA00 > 0L ? 1 : (jA00 == 0L ? 0 : -1)));
                    this.A00 = A1T;
                    this.A01 = 2;
                    i = A1T;
                    if (AbstractC43451vZ.A01(this, jA00) == c0ay4) {
                    }
                } else if (i15 != 1) {
                    int i16 = this.A00;
                    C0AX.A01(obj);
                    i = i16;
                    break;
                } else {
                    C0AX.A01(obj);
                    jA00 = D8T.A00((D8T) this.A02);
                    ?? A1T2 = C18O.A1T((jA00 > 0L ? 1 : (jA00 == 0L ? 0 : -1)));
                    this.A00 = A1T2;
                    this.A01 = 2;
                    i = A1T2;
                    if (AbstractC43451vZ.A01(this, jA00) == c0ay4) {
                        return c0ay4;
                    }
                }
                break;
            case 12:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C39562Ir3 c39562Ir3 = (C39562Ir3) this.A02;
                c39562Ir3.A04.A04(CNK.FAIL, c39562Ir3.A0Q);
                C39562Ir3 c39562Ir32 = (C39562Ir3) this.A02;
                c39562Ir32.A02 = EnumC40068Izi.DISMISS_UPLOAD_FAIL;
                C0WC c0wc = c39562Ir32.A0L;
                while (!c0wc.AH4(c0wc.getValue(), EnumC39835Ivg.A08)) {
                }
                c0k4 = ((C39562Ir3) this.A02).A0D;
                ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(164823041, (short) this.A00);
                return C0Es.A00;
            case 13:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C39563Ir4 c39563Ir4 = (C39563Ir4) this.A02;
                c39563Ir4.A04.A04(CNK.FAIL, c39563Ir4.A0P);
                C39563Ir4 c39563Ir42 = (C39563Ir4) this.A02;
                c39563Ir42.A02 = EnumC40068Izi.DISMISS_UPLOAD_FAIL;
                C0WC c0wc2 = c39563Ir42.A0K;
                while (!c0wc2.AH4(c0wc2.getValue(), EnumC39835Ivg.A08)) {
                }
                c0k4 = ((C39563Ir4) this.A02).A0D;
                ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(164823041, (short) this.A00);
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i17 = this.A01;
                i2 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                this.A01 = i2;
                objA00 = AccountAuthProviderImpl.A00(this);
                return objA00 != c0ay ? c0ay : objA00;
            case 15:
                c0ay = C0AY.A02;
                int i18 = this.A01;
                i3 = 1;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                jA02 = AbstractC065506r.A02(C06q.A08, 15);
                obj2 = this.A02;
                i4 = this.A00;
                interfaceC09350Kg = null;
                i5 = 14;
                C22587Ao6 c22587Ao6 = new C22587Ao6(obj2, interfaceC09350Kg, i4, i5);
                this.A01 = i3;
                objA00 = C5U2.A00(this, c22587Ao6, AbstractC43451vZ.A00(jA02));
                if (objA00 != c0ay) {
                }
                break;
            case 16:
                c0ay = C0AY.A02;
                int i19 = this.A01;
                i2 = 1;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                this.A01 = i2;
                objA00 = AccountAuthProviderImpl.A00(this);
                if (objA00 != c0ay) {
                }
                break;
            default:
                c0ay = C0AY.A02;
                int i20 = this.A01;
                i3 = 1;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                jA02 = AbstractC065506r.A02(C06q.A08, 15);
                obj2 = this.A02;
                i4 = this.A00;
                interfaceC09350Kg = null;
                i5 = 16;
                C22587Ao6 c22587Ao62 = new C22587Ao6(obj2, interfaceC09350Kg, i4, i5);
                this.A01 = i3;
                objA00 = C5U2.A00(this, c22587Ao62, AbstractC43451vZ.A00(jA02));
                if (objA00 != c0ay) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22587Ao6(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f977$t = i2;
        this.A02 = obj;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22587Ao6(InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f977$t = i2;
        this.A00 = i;
    }
}

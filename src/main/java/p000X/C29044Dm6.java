package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29044Dm6 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1464$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29044Dm6(Context context, C0X0 c0x0, C2ON c2on, EnumC25928CKa enumC25928CKa, C166767qn c166767qn, ThreadKey threadKey, EnumC170477xf enumC170477xf, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) {
        super(2, interfaceC09350Kg);
        this.f1464$t = 2;
        this.A09 = c166767qn;
        this.A07 = context;
        this.A01 = c0x0;
        this.A04 = threadKey;
        this.A08 = c2on;
        this.A06 = enumC25928CKa;
        this.A03 = enumC170477xf;
        this.A02 = interfaceC09530Lf;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        int i;
        switch (this.f1464$t) {
            case 0:
                C29044Dm6 c29044Dm6 = new C29044Dm6((EnumC39729Ity) this.A07, (C27084Cob) this.A09, this.A08, interfaceC09350Kg, (Function2) this.A06);
                c29044Dm6.A01 = obj;
                return c29044Dm6;
            case 1:
                obj2 = this.A09;
                obj3 = this.A08;
                obj4 = this.A02;
                obj5 = this.A05;
                obj6 = this.A01;
                obj7 = this.A07;
                obj8 = this.A04;
                obj9 = this.A03;
                obj10 = this.A06;
                i = 1;
                break;
            case 2:
                C166767qn c166767qn = (C166767qn) this.A09;
                C29044Dm6 c29044Dm62 = new C29044Dm6((Context) this.A07, (C0X0) this.A01, (C2ON) this.A08, (EnumC25928CKa) this.A06, c166767qn, (ThreadKey) this.A04, (EnumC170477xf) this.A03, interfaceC09350Kg, (InterfaceC09530Lf) this.A02);
                c29044Dm62.A05 = obj;
                return c29044Dm62;
            default:
                obj2 = this.A09;
                obj4 = this.A02;
                obj10 = this.A06;
                obj3 = this.A08;
                obj8 = this.A04;
                obj5 = this.A05;
                obj9 = this.A03;
                obj6 = this.A01;
                obj7 = this.A07;
                i = 3;
                break;
        }
        return new C29044Dm6(obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29044Dm6) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x01c6: INVOKE (r2 I:X.48M), (r3 I:java.lang.Object) INTERFACE call: X.48M.DGa(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:65:0x01c6 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C48M c48mDGa;
        C27084Cob c27084Cob;
        AtomicReference atomicReference;
        C26093CRm c26093CRm;
        C48M c48m;
        Function2 function2;
        Object obj2;
        Object obj3;
        Object obj4;
        C0AY c0ay;
        C4KY c4ky;
        Object objA00;
        switch (this.f1464$t) {
            case 0:
                Object objInvoke = obj;
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                try {
                    try {
                        if (i == 0) {
                            C0AX.A01(obj);
                            C4D0 c4d0 = (C4D0) this.A01;
                            EnumC39729Ity enumC39729Ity = (EnumC39729Ity) this.A07;
                            C0LZ c0lz = c4d0.getCoroutineContext().get(InterfaceC880948m.A00);
                            C24750yX.A0F(c0lz);
                            C26093CRm c26093CRm2 = new C26093CRm();
                            c26093CRm2.A00 = enumC39729Ity;
                            c26093CRm2.A01 = (InterfaceC880948m) c0lz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c27084Cob = (C27084Cob) this.A09;
                            do {
                                atomicReference = c27084Cob.A00;
                                c26093CRm = (C26093CRm) atomicReference.get();
                                if (c26093CRm != null && c26093CRm2.A00.compareTo(c26093CRm.A00) < 0) {
                                    throw new CancellationException(AbstractC36434HSp.A00(198));
                                }
                            } while (!C1GT.A00(atomicReference, c26093CRm, c26093CRm2));
                            if (c26093CRm != null) {
                                c26093CRm.A01.ADv(new AwR());
                            }
                            c48m = c27084Cob.A01;
                            function2 = (Function2) this.A06;
                            obj2 = this.A08;
                            this.A01 = c26093CRm2;
                            this.A02 = c48m;
                            this.A03 = function2;
                            this.A04 = obj2;
                            this.A05 = c27084Cob;
                            this.A00 = 1;
                            obj3 = c26093CRm2;
                            if (c48m.Bej(this) == c0ay2) {
                                return c0ay2;
                            }
                        } else {
                            if (i != 1) {
                                c27084Cob = (C27084Cob) this.A03;
                                c48m = (C48M) this.A02;
                                obj3 = this.A01;
                                try {
                                    C0AX.A01(obj);
                                    obj4 = obj3;
                                    C1GT.A00(c27084Cob.A00, obj4, null);
                                    c48m.DGa(null);
                                    return objInvoke;
                                } catch (Throwable th) {
                                    th = th;
                                    C1GT.A00(c27084Cob.A00, obj3, null);
                                    throw th;
                                }
                            }
                            c27084Cob = (C27084Cob) this.A05;
                            obj2 = this.A04;
                            function2 = (Function2) this.A03;
                            c48m = (C48M) this.A02;
                            Object obj5 = this.A01;
                            C0AX.A01(obj);
                            obj3 = obj5;
                        }
                        this.A01 = obj3;
                        this.A02 = c48m;
                        this.A03 = c27084Cob;
                        this.A04 = null;
                        this.A05 = null;
                        this.A00 = 2;
                        objInvoke = function2.invoke(obj2, this);
                        obj4 = obj3;
                        if (objInvoke == c0ay2) {
                            return c0ay2;
                        }
                        C1GT.A00(c27084Cob.A00, obj4, null);
                        c48m.DGa(null);
                        return objInvoke;
                    } catch (Throwable th2) {
                        th = th2;
                        C1GT.A00(c27084Cob.A00, obj3, null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    c48mDGa.DGa(null);
                    throw th3;
                }
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C166767qn c166767qn = (C166767qn) this.A09;
                Context context = (Context) this.A08;
                C0X0 c0x0 = (C0X0) this.A02;
                Object obj6 = this.A03;
                EnumC170477xf enumC170477xf = (EnumC170477xf) this.A04;
                C22368AkU c22368AkU = new C22368AkU(38, this.A06, enumC170477xf, c166767qn, obj6);
                C29346Dr9 c29346Dr9 = C29346Dr9.A00;
                ThreadKey threadKey = (ThreadKey) this.A05;
                C2ON c2on = (C2ON) this.A01;
                EnumC25928CKa enumC25928CKa = (EnumC25928CKa) this.A07;
                C273418w.A0G(c166767qn.A02);
                Object obj7 = this.A04;
                C24750yX.A0G(obj7, 1);
                if (obj7 == EnumC170477xf.A03) {
                    boolean z = C18N.A1X(C1CO.A03(), 2378185922225513742L);
                    c166767qn.A02(context, c0x0, c2on, enumC25928CKa, threadKey, enumC170477xf, c22368AkU, c29346Dr9, z);
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 == 1) {
                        c4ky = (C4KY) this.A05;
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                c4ky = (C4KY) this.A05;
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C29044Dm6 c29044Dm6 = new C29044Dm6(this.A09, this.A07, this.A01, this.A04, this.A08, this.A06, this.A03, this.A02, c4ky, null, 1);
                this.A05 = c4ky;
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, abstractC63382trA00, c29044Dm6) == c0ay) {
                    return c0ay;
                }
                C29347DrA c29347DrA = C29347DrA.A00;
                this.A05 = null;
                this.A00 = 2;
                objA00 = AbstractC85313yE.A00(this, c29347DrA, c4ky);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                QPBottomSheet qPBottomSheet = (QPBottomSheet) this.A09;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                Activity activity = (Activity) this.A06;
                C41681s6 c41681s6 = (C41681s6) this.A08;
                C4D0 c4d02 = (C4D0) this.A04;
                InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A05;
                DialogInterface.OnShowListener onShowListener = (DialogInterface.OnShowListener) this.A03;
                InterfaceC121625o4 interfaceC121625o4 = (InterfaceC121625o4) this.A01;
                InterfaceC121615o3 interfaceC121615o3 = (InterfaceC121615o3) this.A07;
                this.A00 = 1;
                objA00 = qPBottomSheet.A02(activity, onShowListener, fbUserSession, interfaceC121625o4, interstitialTrigger, c41681s6, interfaceC121615o3, this, c4d02);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29044Dm6(EnumC39729Ity enumC39729Ity, C27084Cob c27084Cob, Object obj, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        super(2, interfaceC09350Kg);
        this.f1464$t = 0;
        this.A07 = enumC39729Ity;
        this.A09 = c27084Cob;
        this.A06 = function2;
        this.A08 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29044Dm6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1464$t = i;
        this.A09 = obj;
        this.A08 = obj2;
        this.A02 = obj3;
        this.A05 = obj4;
        this.A01 = obj5;
        this.A07 = obj6;
        this.A04 = obj7;
        this.A03 = obj8;
        this.A06 = obj9;
    }
}

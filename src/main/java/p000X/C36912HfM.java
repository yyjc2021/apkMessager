package p000X;

import android.content.Context;
import androidx.credentials.CredentialManager;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HfM */
/* loaded from: classes8.dex */
public final class C36912HfM extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f2187$t;
    public int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36912HfM(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f2187$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f2187$t;
        Object obj = this.A02;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            default:
                i = 5;
                break;
        }
        return new C36912HfM(obj, obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C36912HfM) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0033 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA06;
        Object objA00;
        long jBD4;
        InterfaceC44143Krn interfaceC44143Krn;
        Object obj2;
        Object objCreateCredential = obj;
        int i = this.f2187$t;
        C0AY c0ay = C0AY.A02;
        switch (i) {
            case 0:
                if (this.A00 == 0) {
                    C0AX.A01(objCreateCredential);
                    C79B c79b = (C79B) this.A02;
                    C44821L7c c44821L7c = new C44821L7c(c79b, null, (Function1) this.A01, 1, true, false);
                    this.A00 = 1;
                    objA06 = c79b.A06(this, c44821L7c, false);
                    return objA06 != c0ay ? c0ay : objA06;
                }
                C0AX.A01(objCreateCredential);
                return obj;
            case 1:
                if (this.A00 == 0) {
                    if (objCreateCredential instanceof C0AK) {
                        C0AX.A01(objCreateCredential);
                    }
                    PasskeyService passkeyService = (PasskeyService) this.A02;
                    C44961LEk c44961LEk = PasskeyService.A08;
                    CredentialManager credentialManager = passkeyService.A01;
                    Context context = passkeyService.A00;
                    LEU leu = (LEU) this.A01;
                    this.A00 = 1;
                    objA06 = credentialManager.getCredential(context, leu, this);
                    if (objA06 != c0ay) {
                    }
                }
                C0AX.A01(objCreateCredential);
                return obj;
            case 2:
                if (this.A00 != 0) {
                    C0AX.A01(objCreateCredential);
                } else {
                    C0AX.A01(objCreateCredential);
                    PasskeyService passkeyService2 = (PasskeyService) this.A02;
                    C44961LEk c44961LEk2 = PasskeyService.A08;
                    CredentialManager credentialManager2 = passkeyService2.A01;
                    Context context2 = passkeyService2.A00;
                    MTF mtf = (MTF) this.A01;
                    this.A00 = 1;
                    objCreateCredential = credentialManager2.createCredential(context2, mtf, this);
                    if (objCreateCredential == c0ay) {
                        return c0ay;
                    }
                }
                C24750yX.A0K(objCreateCredential, "null cannot be cast to non-null type androidx.credentials.CreatePublicKeyCredentialResponse");
                return objCreateCredential;
            case 3:
                if (this.A00 == 0) {
                    C0AX.A01(objCreateCredential);
                    MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A02;
                    byte[] bArr = (byte[]) this.A01;
                    this.A00 = 1;
                    ArrayList arrayListA00 = mDCoreDeltaHandlingOrchestrator.A00.A00(bArr);
                    C10700Qz c10700Qz = new C10700Qz();
                    c10700Qz.element = -1L;
                    Iterator it = arrayListA00.iterator();
                    while (it.hasNext()) {
                        AbstractC40741JQk abstractC40741JQk = (AbstractC40741JQk) it.next();
                        C03G c03gA0x = AbstractC22352AkD.A0x();
                        if (abstractC40741JQk instanceof C56636SMt) {
                            interfaceC44143Krn = (InterfaceC44143Krn) ((C56636SMt) abstractC40741JQk).A00;
                            if (interfaceC44143Krn == null) {
                                continue;
                            } else {
                                if (interfaceC44143Krn instanceof InterfaceC60201UDg) {
                                    jBD4 = ((InterfaceC60201UDg) interfaceC44143Krn).AzE().BD4();
                                } else {
                                    if (!(interfaceC44143Krn instanceof C59247Tkq)) {
                                        throw C18N.A16();
                                    }
                                    jBD4 = ((C59247Tkq) interfaceC44143Krn).A00;
                                }
                                c10700Qz.element = jBD4;
                            }
                        } else {
                            if (abstractC40741JQk instanceof AbstractC39276Il5) {
                                jBD4 = abstractC40741JQk.A00;
                                interfaceC44143Krn = null;
                            }
                            obj2 = c03gA0x.element;
                            if (obj2 == null) {
                                C40875JWb c40875JWb = mDCoreDeltaHandlingOrchestrator.A06;
                                c40875JWb.A00(new C43336Kdd(new C22684Apk(c03gA0x, mDCoreDeltaHandlingOrchestrator, c10700Qz, bArr, (InterfaceC09350Kg) null, 41, 42), c40875JWb, obj2, (InterfaceC09350Kg) null, 3));
                            }
                        }
                        c03gA0x.element = new BSM(jBD4, interfaceC44143Krn, 4);
                        obj2 = c03gA0x.element;
                        if (obj2 == null) {
                        }
                    }
                    objA00 = C0Es.A00;
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objCreateCredential);
                return C0Es.A00;
            case 4:
                if (this.A00 == 0) {
                    C0AX.A01(objCreateCredential);
                    Object obj3 = this.A02;
                    C50368OOe c50368OOe = new C50368OOe(obj3, 35);
                    C43336Kdd c43336KddA00 = C43336Kdd.A00(obj3, this.A01, null, 6);
                    this.A00 = 1;
                    objA00 = AnchoredDraggableKt.A00(this, c50368OOe, c43336KddA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objCreateCredential);
                return C0Es.A00;
            default:
                if (this.A00 == 0) {
                    C0AX.A01(objCreateCredential);
                    C27550CxI c27550CxI = (C27550CxI) this.A02;
                    C4JT c4jt = c27550CxI.A00;
                    InterfaceC89604Fx interfaceC89604Fx = (InterfaceC89604Fx) this.A01;
                    C24750yX.A0F(interfaceC89604Fx);
                    C0G7 c0g7A02 = AbstractC41827JoK.A02(c4jt, interfaceC89604Fx);
                    HT9 ht9 = new HT9(c27550CxI, 14);
                    this.A00 = 1;
                    objA00 = c0g7A02.collect(ht9, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objCreateCredential);
                return C0Es.A00;
        }
    }
}

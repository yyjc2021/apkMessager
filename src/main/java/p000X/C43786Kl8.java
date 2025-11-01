package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxNullable;
import java.lang.ref.Reference;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kl8 */
/* loaded from: classes8.dex */
public final class C43786Kl8 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2595$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43786Kl8(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(1);
        this.f2595$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A00 = obj4;
        this.A04 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        String str;
        C2J8 c2j8A01;
        C2ON c2onA00;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        int i;
        String str2;
        String str3;
        boolean z;
        View decorView;
        switch (this.f2595$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                C143036mS c143036mS = (C143036mS) AbstractC165617oR.A0o(this.A00);
                Context context = (Context) this.A01;
                C0X0 c0x0 = (C0X0) this.A02;
                C22410AlA c22410AlA = new C22410AlA(this.A04, obj, 5);
                C22392Aks c22392Aks = new C22392Aks(obj, 6);
                ThreadKey threadKey2 = (ThreadKey) this.A03;
                c143036mS.A0M(context, c0x0, threadKey2.A1H() ? C2ON.A0I : C2ON.A0Q, threadKey2, c22410AlA, c22392Aks);
                return C0Es.A00;
            case 1:
                String str4 = this.A04;
                Bundle bundle = (Bundle) this.A02;
                CBG cbg = (CBG) this.A01;
                C27603CyQ c27603CyQ = (C27603CyQ) this.A00;
                C123075qq c123075qq = (C123075qq) this.A03;
                C24750yX.A0G(str4, 1);
                AbstractC22361AkM.A0y(3, cbg, c27603CyQ, c123075qq);
                C23153Ay5 c23153Ay5 = new C23153Ay5();
                c23153Ay5.A04 = str4;
                c23153Ay5.A00 = bundle;
                c23153Ay5.A02 = cbg;
                c23153Ay5.A01 = c27603CyQ;
                c23153Ay5.A03 = c123075qq;
                C0VW c0vwA00 = AbstractC07270Ab.A00(C23153Ay5.A07);
                c23153Ay5.A05 = c0vwA00;
                c23153Ay5.A06 = AbstractC22352AkD.A0z(c0vwA00);
                AbstractC42681u7.A02(null, null, new C22378Ake(c23153Ay5, null, 36), ViewModelKt.getViewModelScope(c23153Ay5), 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23153Ay5;
            case 2:
                str = (String) obj;
                c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A03);
                c2onA00 = AnonymousClass804.A00((C70z) this.A00);
                fbUserSession = (FbUserSession) this.A01;
                threadKey = (ThreadKey) this.A02;
                i = 48;
                str2 = this.A04;
                str3 = "get_started";
                c2j8A01.A0V(c2onA00, fbUserSession, threadKey, str3, str2, str, i);
                return C0Es.A00;
            case 3:
                str = (String) obj;
                c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A03);
                c2onA00 = AnonymousClass804.A00((C70z) this.A00);
                fbUserSession = (FbUserSession) this.A01;
                threadKey = (ThreadKey) this.A02;
                i = 69;
                str2 = this.A04;
                str3 = "apply";
                c2j8A01.A0V(c2onA00, fbUserSession, threadKey, str3, str2, str, i);
                return C0Es.A00;
            case 4:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs == null || ecs.mResultSet.getCount() <= 0) {
                    z = true;
                } else {
                    int integer = ecs.mResultSet.getInteger(0, 1);
                    int integer2 = ecs.mResultSet.getInteger(0, 2);
                    long j = ecs.mResultSet.getLong(0, 0);
                    String string = ecs.mResultSet.getString(0, 44);
                    String string2 = ecs.mResultSet.getString(0, 23);
                    String strA00 = AbstractC157667aQ.A00((InterstitialTriggerContext) this.A02, ecs.mResultSet.getString(0, 41));
                    z = ecs.mResultSet.getBoolean(0, 42);
                    C32940FfY c32940FfY = (C32940FfY) AbstractC165627oS.A12((Context) this.A00, 101177);
                    C23Q c23q = (C23Q) this.A03;
                    C48262MyE c48262MyE = (C48262MyE) C273418w.A0D(c23q.A01);
                    FbUserSession fbUserSession2 = c23q.A00;
                    C24750yX.A0F(string);
                    c48262MyE.A00(fbUserSession2, string, string2, this.A04, (Map) this.A01, integer, integer2, j, z);
                    if (strA00 != null) {
                        c32940FfY.A00(AbstractC93734aB.A0F(strA00), fbUserSession2);
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                List listA0x = AbstractC22355AkG.A0x(obj);
                Reference reference = (Reference) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A03;
                String str5 = this.A04;
                Integer num = (Integer) this.A01;
                CharSequence charSequence = (CharSequence) this.A02;
                C137236bs c137236bs = (C137236bs) reference.get();
                if (c137236bs != null) {
                    A65.A03(c137236bs, charSequence, listA0x, A65.A00(threadKey3, num, str5, true));
                }
                return C0Es.A00;
            default:
                KKK kkk = (KKK) obj;
                C24750yX.A0G(kkk, 0);
                C41969Jsg c41969Jsg = (C41969Jsg) this.A03;
                KP3 kp3 = c41969Jsg.A03;
                if (kp3 == null) {
                    String str6 = this.A04;
                    C41781JnR c41781JnR = (C41781JnR) this.A00;
                    Function1 function1 = c41969Jsg.A07;
                    C36838He7 c36838He7 = new C36838He7();
                    C36837He6 c36837He6 = (C36837He6) this.A02;
                    Function0 function0 = c41969Jsg.A05;
                    AbstractC93764aE.A0k(2, str6, c41781JnR, function1);
                    C24750yX.A0G(function0, 7);
                    kp3 = new KP3();
                    kp3.A06 = function1;
                    kp3.A02 = c36838He7;
                    kp3.A01 = c36837He6;
                    kp3.A05 = function0;
                    C06E c06e = new C06E();
                    kp3.A03 = c06e;
                    kp3.A08 = AnonymousClass001.A1P(c41781JnR.A01, 48);
                    kp3.A09 = c41781JnR.A0B;
                    kp3.A00 = kkk;
                    if (c41781JnR.A0A) {
                        C40323J9s c40323J9s = new C40323J9s();
                        c40323J9s.A02 = str6;
                        c40323J9s.A00 = c41781JnR;
                        c40323J9s.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c06e.addLast(c40323J9s);
                    }
                    C44944LDo c44944LDo = kp3.A00.A03;
                    Window windowA06 = c44944LDo.A01.A06(c44944LDo.A00.requireContext());
                    if (windowA06 != null && (decorView = windowA06.getDecorView()) != null && (kp3.A08 || kp3.A09)) {
                        KKK kkk2 = kp3.A00;
                        if (!(kkk2 instanceof InterfaceC44490KxX)) {
                            kkk2 = null;
                        }
                        C37412Hq5 c37412Hq5 = new C37412Hq5(decorView, kkk2, kp3);
                        C0B9.A00(decorView, c37412Hq5);
                        C0VV.A01(decorView, c37412Hq5);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c41969Jsg.A03 = kp3;
                    function0.invoke();
                }
                C03R[] c03rArr = {C18N.A17(AbstractC41194Jdi.A00, kp3.A02), C18N.A17(c41969Jsg.A01, new KL5(kkk))};
                Function1 function12 = (Function1) this.A01;
                C0WF c0wf = c41969Jsg.A08;
                KP3 kp3A01 = C41969Jsg.A01(c41969Jsg);
                C24750yX.A0G(c0wf, 1);
                C24750yX.A0G(function12, 2);
                IM0 im0 = new IM0();
                im0.A02 = c0wf;
                im0.A01 = function12;
                im0.A00 = kp3A01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22352AkD.A0V(im0, null, c03rArr);
        }
    }
}

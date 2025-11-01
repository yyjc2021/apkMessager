package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import java.util.concurrent.Executor;

/* renamed from: X.Nsv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49661Nsv implements MailboxCallback {

    /* renamed from: $t */
    public final int f2932$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;

    public C49661Nsv(C4GJ c4gj, LBO lbo, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str, int i) {
        this.f2932$t = i;
        this.A05 = lbo;
        this.A04 = c4gj;
        if (2 - i != 0) {
            this.A02 = interfaceC44543KyP;
            this.A01 = interfaceC44543KyP2;
            this.A03 = interfaceC44543KyP3;
            this.A07 = str;
            this.A06 = interfaceC44543KyP4;
        } else {
            this.A06 = interfaceC44543KyP;
            this.A03 = interfaceC44543KyP2;
            this.A02 = interfaceC44543KyP3;
            this.A01 = interfaceC44543KyP4;
            this.A07 = str;
        }
        this.A00 = c36624HaZ;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int integer;
        Executor executorA0E;
        Runnable runnableC50125ODl;
        int integer2;
        Executor executorA0E2;
        Runnable runnableC50128ODo;
        switch (this.f2932$t) {
            case 0:
                C5RU c5ru = (C5RU) obj;
                C208689vq c208689vq = (C208689vq) this.A04;
                final FbUserSession fbUserSession = (FbUserSession) this.A01;
                final ThreadKey threadKey = (ThreadKey) this.A05;
                c208689vq.A00(threadKey, AbstractC165597oP.A00(423));
                if (c5ru.A00 != 0) {
                    C0M4 c0m4 = c208689vq.A00.A00;
                    ((C179708cY) c0m4.get()).A02();
                    ((C179708cY) c0m4.get()).A0D(false, c5ru.A02);
                    Context context = (Context) this.A00;
                    Fragment fragment = (Fragment) this.A02;
                    View view = fragment.mView;
                    if (fragment.isVisible() && view != null) {
                        ((C93834aM) C273318u.A05(context, 67082)).A03(view, (MigColorScheme) C273318u.A05(context, 66203), C18N.A0t(context, 2132022332));
                    }
                    ((C52750Psl) this.A06).A00(threadKey, null);
                    break;
                } else {
                    C22369AkV.A00.A0A(threadKey.A04, this.A07);
                    C273418w.A0G((C273418w) this.A03);
                    final C273418w c273418wA00 = C273518x.A00(16730);
                    AbstractC165627oS.A0N().A06(new Runnable() { // from class: X.3Yw
                        public static final String __redex_internal_original_name = "MessengerNavigationTimeSpentLogger$logOpenThread$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((C25U) C273418w.A0D(c273418wA00)).A00(fbUserSession, threadKey, AnonymousClass001.A0K(), C18N.A0g());
                        }
                    });
                    c208689vq.A00(threadKey, AbstractC165597oP.A00(583));
                    ((C179708cY) C273418w.A0D(c208689vq.A00)).A0D(true, null);
                    break;
                }
            case 1:
                if (AbstractC22359AkK.A1Y(AbstractC22359AkK.A0z(obj))) {
                    Object obj2 = this.A06;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A03;
                    Object obj3 = this.A01;
                    String str = this.A07;
                    Object obj4 = this.A04;
                    Object obj5 = this.A05;
                    AbstractC42681u7.A02(null, null, new C29051DmD(obj4, obj2, obj3, this.A02, obj5, str, null, 8), AbstractC43061un.A00(lifecycleOwner, AbstractC22353AkE.A14()), 3);
                    break;
                }
                break;
            case 2:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0 && (integer = ecsA0e.mResultSet.getInteger(0, 1)) != 0) {
                    LBO lbo = (LBO) this.A05;
                    C4GJ c4gj = (C4GJ) this.A04;
                    if (integer != 2) {
                        N90.A00(c4gj, lbo);
                        String strA0q = AbstractC22357AkI.A0q(ecsA0e, 0);
                        C03G c03gA0x = AbstractC22352AkD.A0x();
                        Object obj6 = this.A02;
                        c03gA0x.element = obj6;
                        if (strA0q != null) {
                            if (AbstractC061004r.A0I(strA0q, new String[]{"1834126", "1834025", "1834115"})) {
                                obj6 = this.A01;
                            } else if (AbstractC061004r.A0I(strA0q, new String[]{"1834105"})) {
                                obj6 = this.A03;
                            }
                        }
                        c03gA0x.element = obj6;
                        executorA0E = C273418w.A0E(N90.A00);
                        runnableC50125ODl = new RunnableC50126ODm((C36624HaZ) this.A00, this.A07, c03gA0x);
                    } else {
                        N90.A00(c4gj, lbo);
                        C03G c03gA0x2 = AbstractC22352AkD.A0x();
                        c03gA0x2.element = this.A06;
                        String strA0q2 = AbstractC22357AkI.A0q(ecsA0e, 0);
                        if (strA0q2 != null && AbstractC061004r.A0I(strA0q2, new String[]{"1834105"})) {
                            c03gA0x2.element = this.A03;
                        }
                        executorA0E = C273418w.A0E(N90.A00);
                        runnableC50125ODl = new RunnableC50125ODl((C36624HaZ) this.A00, this.A07, c03gA0x2);
                    }
                    executorA0E.execute(runnableC50125ODl);
                    break;
                }
                break;
            default:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null && C18N.A04(ecsA0e2) != 0 && (integer2 = ecsA0e2.mResultSet.getInteger(0, 1)) != 0) {
                    LBO lbo2 = (LBO) this.A05;
                    C4GJ c4gj2 = (C4GJ) this.A04;
                    if (integer2 != 2) {
                        N91.A00(c4gj2, lbo2);
                        String strA0q3 = AbstractC22357AkI.A0q(ecsA0e2, 0);
                        C03G c03gA0x3 = AbstractC22352AkD.A0x();
                        Object obj7 = this.A02;
                        c03gA0x3.element = obj7;
                        if (strA0q3 != null) {
                            if (AbstractC061004r.A0I(strA0q3, new String[]{"1834126", "1834025", "1834115"})) {
                                obj7 = this.A01;
                            } else if (AbstractC061004r.A0I(strA0q3, new String[]{"1834105"})) {
                                obj7 = this.A03;
                            }
                        }
                        c03gA0x3.element = obj7;
                        executorA0E2 = C273418w.A0E(N91.A00);
                        runnableC50128ODo = new RunnableC50129ODp((C36624HaZ) this.A00, this.A07, c03gA0x3);
                    } else {
                        N91.A00(c4gj2, lbo2);
                        executorA0E2 = C273418w.A0E(N91.A00);
                        runnableC50128ODo = new RunnableC50128ODo((C36624HaZ) this.A00, (InterfaceC44543KyP) this.A06, this.A07);
                    }
                    executorA0E2.execute(runnableC50128ODo);
                    break;
                }
                break;
        }
    }

    public C49661Nsv(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, String str, int i) {
        this.f2932$t = i;
        this.A04 = obj6;
        this.A01 = obj3;
        this.A05 = obj5;
        this.A07 = str;
        this.A00 = obj;
        this.A02 = obj2;
        this.A06 = obj7;
        this.A03 = obj4;
    }
}

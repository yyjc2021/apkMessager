package p000X;

import android.accounts.Account;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.inject.FbInjector;
import com.google.common.base.Platform;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Deprecated
/* renamed from: X.56S */
/* loaded from: classes4.dex */
public final class C56S {
    public final Context A00;
    public final SsoSource A01;
    public final C39511nr A02 = (C39511nr) C272118f.A01(67322);
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A01, new C63842us(this, 6));
    public final C0M4 A04;

    public C56S() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A04 = new C271818c(131142);
        this.A01 = new SsoSource(1);
    }

    public static ArrayList A00(C56S c56s) {
        ArrayList arrayList = new ArrayList();
        try {
            Context context = c56s.A00;
            context.getPackageName();
            Iterator it = new ArrayList((Collection) C2AA.A00(new InterfaceC878647k() { // from class: X.57G
                @Override // p000X.InterfaceC878647k
                public final ListenableFuture A8o(Object obj) {
                    List list = (List) obj;
                    if (list != null) {
                        return C1E6.A09(C57D.A00(list));
                    }
                    Throwable th = new Throwable(AbstractC36434HSp.A00(230));
                    FJ2 fj2 = new FJ2();
                    fj2.setException(th);
                    return fj2;
                }
            }, AbstractC33121bL.A03(context, "", AbstractC1082156d.A00("account_manager", C1F0.A00(new Object[]{EnumC1081956b.A03, EnumC1081956b.A04}), C1F0.A00(new Object[]{EnumC1082056c.A02, EnumC1082056c.A03}))), C1E5.A01).get()).iterator();
            while (it.hasNext()) {
                C57E c57e = ((C58F) it.next()).A01;
                String str = c57e.A01.A02;
                if (!AbstractC29281Ij.A0A(str)) {
                    String str2 = c57e.A00;
                    if (!AbstractC29281Ij.A0A(str2)) {
                        arrayList.add(new FirstPartySsoSessionInfo(new SsoSource(1, "com.facebook.auth.login"), str, "", str2, null, "", null));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static ArrayList A01(C56S c56s, boolean z, boolean z2) {
        SsoSource ssoSource;
        ArrayList arrayList = new ArrayList();
        if (((Boolean) c56s.A04.get()).booleanValue()) {
            ssoSource = new SsoSource(0, "com.facebook.work");
        } else {
            if (z) {
                arrayList.add(new SsoSource(1, "com.facebook.messenger"));
            }
            arrayList.addAll(Arrays.asList(new SsoSource(1, "com.facebook.lite"), new SsoSource(1, "com.facebook.mlite"), new SsoSource(0, "com.facebook.lite")));
            ssoSource = z2 ? c56s.A01 : new SsoSource(0);
        }
        arrayList.add(ssoSource);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x003a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0014 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FirstPartySsoSessionInfo A02() {
        FirstPartySsoSessionInfo firstPartySsoSessionInfoA00;
        ArrayList arrayListA0v = AnonymousClass001.A0v(A01(this, true, false));
        Context context = this.A00;
        List listEmptyList = Collections.emptyList();
        Iterator it = arrayListA0v.iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                SsoSource ssoSource = (SsoSource) it.next();
                if (ssoSource.A01 == 0) {
                    ArrayList arrayListA02 = C56X.A02(context.getContentResolver(), context, ssoSource);
                    if (arrayListA02.isEmpty()) {
                        continue;
                    } else {
                        firstPartySsoSessionInfoA00 = (FirstPartySsoSessionInfo) arrayListA02.get(0);
                        if (firstPartySsoSessionInfoA00 == null) {
                            Iterator it2 = listEmptyList.iterator();
                            while (it2.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it2);
                                if (strA0h == null || !strA0h.equals(firstPartySsoSessionInfoA00.A08)) {
                                }
                            }
                            break loop0;
                        }
                        continue;
                    }
                } else {
                    Account accountA00 = AbstractC156027To.A00(context, ssoSource.A03);
                    if (accountA00 != null) {
                        firstPartySsoSessionInfoA00 = C56X.A00(accountA00, context, ssoSource);
                        if (firstPartySsoSessionInfoA00 == null) {
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                ArrayList arrayListA00 = A00(this);
                if (!arrayListA00.isEmpty()) {
                    firstPartySsoSessionInfoA00 = (FirstPartySsoSessionInfo) arrayListA00.get(0);
                    if (firstPartySsoSessionInfoA00 != null) {
                        break loop0;
                    }
                } else {
                    return null;
                }
            }
        }
        String str = firstPartySsoSessionInfoA00.A09;
        if (Platform.stringIsNullOrEmpty(str) || firstPartySsoSessionInfoA00.A08.equals(str)) {
            ((C34599GcB) C272118f.A01(99717)).A00 = firstPartySsoSessionInfoA00.A04;
        }
        return firstPartySsoSessionInfoA00;
    }

    public ListenableFuture A03(FbUserSession fbUserSession, boolean z, boolean z2) {
        C0K4 c0k4 = this.A03;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c0k4.getValue();
        return C1E6.A08((scheduledExecutorService instanceof AnonymousClass451 ? (AnonymousClass469) scheduledExecutorService : MoreExecutors.listeningDecorator(scheduledExecutorService)).submit(new Callable() { // from class: X.56U
            public final /* synthetic */ FbUserSession A01;
            public final /* synthetic */ boolean A02;
            public final /* synthetic */ boolean A03;

            public C56U(FbUserSession fbUserSession2, boolean z3, boolean z22) {
                z = z3;
                z = z22;
                fbUserSession = fbUserSession2;
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                C56S c56s = this.A00;
                ArrayList arrayList = new ArrayList(C56S.A01(c56s, z, z));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(C56X.A03(c56s.A00, arrayList));
                arrayList2.addAll(C56S.A00(c56s));
                return arrayList2;
            }
        }), (ScheduledExecutorService) c0k4.getValue(), TimeUnit.SECONDS, 5L);
    }
}

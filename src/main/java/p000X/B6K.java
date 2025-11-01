package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class B6K extends C45I {
    public final Context A00;
    public final FbUserSession A01;
    public final C27172Cq3 A02;
    public final /* synthetic */ CUG A03;

    public B6K(Context context, FbUserSession fbUserSession, CUG cug, C27172Cq3 c27172Cq3) {
        C24750yX.A0G(context, 3);
        this.A03 = cug;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = c27172Cq3;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e2  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        boolean z;
        HT4 ht4A0K;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0K2;
        HT4 ht4A0K3;
        String strA0o;
        String strA0k;
        boolean z2;
        HT4 ht4A0J5;
        TreeJNI treeJNIA0W;
        TreeJNI treeJNIA0L;
        HT4 ht42;
        String strA0n;
        Bundle extras;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, BL7.class, 1026442562, -602162534)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BL6.class, -1221176959, -1979157355)) == null) {
            C27555CxQ.A00(this.A02.A01);
            return;
        }
        C27172Cq3 c27172Cq3 = this.A02;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        ImmutableList immutableListA0d = C18N.A0d(AbstractC22353AkE.A0p(ht4A0J2, BL4.class, -44093173));
        HT4 ht43 = (HT4) ht4A0J2.A0S(BL5.class, -388329630);
        C24750yX.A0H(fbUserSession, 1, context);
        String strA0t = null;
        if (ht43 != null) {
            ht43.A0t(-439748141);
            strA0t = ht43.A0t(-77796550);
        }
        if (ht43 != null) {
            ht43.getBooleanValue(1547858418);
            z = AbstractC22353AkE.A1Y(ht43) && strA0t != null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA0d.iterator();
        while (it.hasNext()) {
            HT4 ht4A0O = AbstractC22353AkE.A0O(AbstractC93734aB.A0V(it), BL3.class, 1210205055, -1974040164, -1148150846);
            Uri uriA04 = null;
            if (ht4A0O != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0O, BL2.class, -1990214333, -2123702047)) != null && (ht4A0J3 = C18N.A0J(ht4A0K, C23768BKz.class, 244603111, -13388594)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C23767BKy.class, -1606223187, -12411601)) != null && (ht4A0K2 = AbstractC165647oU.A0K(ht4A0J4, C23766BKx.class, 1258512360, -1540826637)) != null && (ht4A0K3 = AbstractC165647oU.A0K(ht4A0K2, C23765BKw.class, -556204033, -884503989)) != null && (strA0o = ht4A0K3.A0o()) != null) {
                try {
                    Uri uriA042 = C0C4.A04(strA0o);
                    if (uriA042 == null) {
                        continue;
                    } else {
                        if (NPS.A06(uriA042)) {
                            Intent intentA00 = NPS.A00(context, uriA042);
                            C272118f.A01(131140);
                            if (!"256002347743983".equals(String.valueOf((intentA00 == null || (extras = intentA00.getExtras()) == null) ? null : AbstractC22356AkH.A0j(extras, "app_id"))) || (intentA00 != null && (uriA042 = intentA00.getData()) != null)) {
                            }
                        }
                        HT4 ht4A0J6 = C18N.A0J(ht4A0K3, C23764BKv.class, 281035123, 1548181051);
                        String strA0k2 = ht4A0J6 != null ? ht4A0J6.A0k() : null;
                        if (strA0k2 == null) {
                            strA0k2 = "";
                        }
                        HT4 ht4A0J7 = C18N.A0J(ht4A0K3, C23763BKu.class, -896505829, 1210500571);
                        if (ht4A0J7 == null || (strA0k = ht4A0J7.A0k()) == null) {
                            strA0k = "";
                        }
                        HT4 ht4A0J8 = C18N.A0J(ht4A0K3, C23762BKt.class, 103772132, 490574748);
                        if (ht4A0J8 != null && (ht42 = (HT4) ht4A0J8.A0R(C23761BKs.class, -1355008734)) != null && (strA0n = ht42.A0n()) != null) {
                            uriA04 = C0C4.A04(strA0n);
                        }
                        long millis = TimeUnit.SECONDS.toMillis(ht4A0K.getTimeValue(55126294));
                        HT4 ht4A0J9 = C18N.A0J(ht4A0K, C23768BKz.class, 244603111, -13388594);
                        boolean z3 = true;
                        if (ht4A0J9 == null || (treeJNIA0L = ht4A0J9.A0L(-1606223187, C23767BKy.class, -12411601)) == null) {
                            z2 = false;
                            ht4A0J5 = C18N.A0J(ht4A0K, BL1.class, -616808, 1262374694);
                            if ((ht4A0J5 != null || (treeJNIA0W = ht4A0J5.A0W(BL0.class, -1112030346, -2061388657, 863923861)) == null || !treeJNIA0W.getBooleanValue(-2024077166)) && !z2) {
                                z3 = false;
                            }
                            arrayListA0t.add(new C23948BRz(uriA042, uriA04, Boolean.valueOf(z3), strA0k2, strA0k, millis));
                        } else {
                            z2 = true;
                            if (!treeJNIA0L.getBooleanValue(-2024077166)) {
                            }
                            ht4A0J5 = C18N.A0J(ht4A0K, BL1.class, -616808, 1262374694);
                            if (ht4A0J5 != null) {
                                z3 = false;
                                arrayListA0t.add(new C23948BRz(uriA042, uriA04, Boolean.valueOf(z3), strA0k2, strA0k, millis));
                            } else {
                                z3 = false;
                                arrayListA0t.add(new C23948BRz(uriA042, uriA04, Boolean.valueOf(z3), strA0k2, strA0k, millis));
                            }
                        }
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                    continue;
                }
            }
        }
        C27555CxQ c27555CxQ = c27172Cq3.A01;
        FbUserSession fbUserSession2 = c27172Cq3.A00;
        c27555CxQ.A06.addAll(arrayListA0t);
        String str = z ? strA0t : null;
        c27555CxQ.A08 = str;
        if (c27555CxQ.A04 != null) {
            if (c27555CxQ.A05 == null || str == null || c27555CxQ.A06.build().size() >= 10) {
                c27555CxQ.A07.addAll(c27555CxQ.A06.build());
                c27555CxQ.A06 = AbstractC93734aB.A0x();
                C27493Cw3 c27493Cw3 = c27555CxQ.A04;
                if (c27493Cw3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c27493Cw3.A00(C1C4.A01(c27555CxQ.A07));
            } else {
                ThreadKey threadKey = c27555CxQ.A05;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c27555CxQ.A01(fbUserSession2, threadKey);
            }
            c27555CxQ.A09 = false;
        }
        arrayListA0t.size();
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C27172Cq3 c27172Cq3 = this.A02;
        C18960nH.A0H("ThreadSettingsSharedLinkLoader", "fetching group link history failed", th);
        C27555CxQ.A00(c27172Cq3.A01);
    }
}

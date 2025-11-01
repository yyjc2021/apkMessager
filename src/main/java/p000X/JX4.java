package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JX4 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JU5 A01;
    public final /* synthetic */ C41629Jkk A02;
    public final /* synthetic */ Function0 A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ Function0 A05;
    public final /* synthetic */ Function0 A06;

    public JX4(FbUserSession fbUserSession, JU5 ju5, C41629Jkk c41629Jkk, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        this.A02 = c41629Jkk;
        this.A00 = fbUserSession;
        this.A01 = ju5;
        this.A05 = function0;
        this.A03 = function02;
        this.A04 = function03;
        this.A06 = function04;
    }

    public void A00() {
        String str;
        C41629Jkk c41629Jkk = this.A02;
        FbUserSession fbUserSession = this.A00;
        JU5 ju5 = this.A01;
        Function0 function0 = this.A05;
        Function0 function02 = this.A03;
        Cursor cursorA01 = C09J.A01(((Context) C273418w.A0D(c41629Jkk.A04)).getContentResolver(), c41629Jkk.A00, "\"primary\" = 1", null, c41629Jkk.A06, null, 1817140627);
        if (cursorA01 != null) {
            try {
                if (cursorA01.getCount() == 0) {
                    function02.invoke();
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    while (cursorA01.moveToNext()) {
                        long j = cursorA01.getLong(0);
                        String string = cursorA01.getString(1);
                        int i = cursorA01.getInt(2);
                        String string2 = cursorA01.getString(3);
                        C24750yX.A0F(string2);
                        C24750yX.A0G(string2, 4);
                        C40207J4v c40207J4v = new C40207J4v();
                        c40207J4v.A01 = j;
                        c40207J4v.A03 = string;
                        c40207J4v.A00 = i;
                        c40207J4v.A02 = string2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (string == null || !AbstractC18130li.A0V(string, "@", false)) {
                            arrayListA0t2.add(c40207J4v);
                        } else {
                            arrayListA0t.add(c40207J4v);
                        }
                    }
                    arrayListA0t.addAll(arrayListA0t2);
                    if (arrayListA0t.size() == 1) {
                        C40207J4v c40207J4v2 = (C40207J4v) AbstractC12100Xa.A0U(arrayListA0t);
                        C41804Jnv c41804Jnv = new C41804Jnv((Context) C273418w.A0D(c41629Jkk.A04));
                        c41804Jnv.A03(2132022398);
                        Resources resources = ((Context) C273418w.A0D(c41629Jkk.A04)).getResources();
                        String str2 = c40207J4v2.A03;
                        if (str2 == null || str2.length() == 0) {
                            str2 = c40207J4v2.A02;
                        }
                        c41804Jnv.A0A(resources.getString(2132022437, str2));
                        c41804Jnv.A01.A0I = true;
                        c41804Jnv.A05(new NQk(0, c40207J4v2, ju5, c41629Jkk, function0, fbUserSession), 2132021597);
                        c41804Jnv.A04(new GTN(), 2132021593);
                        c41804Jnv.A01();
                    } else {
                        Activity activityA00 = C0A0.A00((Context) C273418w.A0D(c41629Jkk.A04));
                        if (activityA00 != null) {
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L((Context) C273418w.A0D(c41629Jkk.A04));
                            JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                            jyrA00.A01 = activityA00;
                            I11 i11A00 = JCG.A00(c41681s6A0L);
                            i11A00.A0r(((Context) C273418w.A0D(c41629Jkk.A04)).getString(2132022440));
                            jyrA00.A0B = new C40600JKr(i11A00);
                            I0d i0dA00 = JCH.A00(c41681s6A0L);
                            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                C40207J4v c40207J4v3 = (C40207J4v) it.next();
                                I1E i1eA00 = JCF.A00(c41681s6A0L);
                                String str3 = c40207J4v3.A03;
                                if (str3 == null || str3.length() == 0) {
                                    str3 = c40207J4v3.A02;
                                }
                                i1eA00.A0s(str3);
                                AbstractC42040JuP.A0E(SY2.A4T, i1eA00, JCI.A00(c41681s6A0L));
                                String str4 = c40207J4v3.A02;
                                if (C24750yX.areEqual(c40207J4v3.A03, str4) || (str = c40207J4v3.A03) == null || str.length() == 0 || str4 == null) {
                                    str4 = "";
                                }
                                C37934I1e c37934I1e = new C37934I1e();
                                c37934I1e.A02 = str4;
                                i1eA00.A04 = c37934I1e;
                                i1eA00.A02 = new ViewOnClickListenerC42242Jzz(0, ju5, c41629Jkk, function0, fbUserSession, c40207J4v3);
                                arrayListA1R.add(new C40599JKq(i1eA00));
                            }
                            jyrA00.A0C = i0dA00.A0Q(AbstractC07670Bu.A00(arrayListA1R));
                            jyrA00.A01(c41629Jkk.A01).A02();
                        }
                    }
                }
                cursorA01.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(cursorA01, th);
                    throw th2;
                }
            }
        }
    }
}

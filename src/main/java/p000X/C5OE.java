package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5OE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OE extends C7M2 implements InterfaceC165477o2 {
    public Handler A00;
    public LiveLocationSession A01;
    public List A02;
    public Future A03;
    public final C273418w A05;
    public final C1737089f A07;
    public final ThreadKey A08;
    public final Runnable A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final AnonymousClass289 A0D;
    public final C273418w A04 = C273518x.A00(66011);
    public final C273418w A06 = C273518x.A00(16398);

    public C5OE(Context context, ThreadKey threadKey) {
        this.A08 = threadKey;
        this.A05 = C273318u.A01(context, 66827);
        Integer num = C0RG.A0C;
        this.A0A = AnonymousClass016.A00(num, new C22445All(context, 44));
        this.A0C = AnonymousClass016.A00(num, new C22445All(this, 46));
        this.A0B = AnonymousClass016.A00(num, new C22445All(this, 45));
        this.A02 = C17700kr.A00;
        FbUserSession fbUserSessionA05 = C273418w.A05(this.A04);
        C24750yX.A0G(fbUserSessionA05, 1);
        C1737089f c1737089f = new C1737089f();
        c1737089f.A00 = context;
        c1737089f.A02 = AbstractC29061Hl.A00(context, fbUserSessionA05, 82898);
        c1737089f.A01 = AbstractC29061Hl.A00(context, fbUserSessionA05, 100963);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c1737089f;
        this.A09 = new Runnable() { // from class: X.89g
            public static final String __redex_internal_original_name = "LiveLocationDataSource$liveLocationExpirationRunnable$1";

            @Override // java.lang.Runnable
            public void run() {
                C5OE c5oe = this.A00;
                C5OE.A00(c5oe);
                Handler handler = c5oe.A00;
                if (handler != null) {
                    handler.postDelayed(this, 10000L);
                }
            }
        };
        this.A0D = AbstractC1737289h.A00;
    }

    public static final void A00(C5OE c5oe) {
        String string;
        int i;
        int i2;
        Object[] objArrA1a;
        C143796nm c143796nm;
        int i3;
        Object[] objArr;
        Object obj;
        Object obj2;
        Object[] objArr2;
        int size;
        LiveLocationSession liveLocationSession = c5oe.A01;
        boolean zA00 = liveLocationSession != null ? JDI.A00(liveLocationSession) : false;
        boolean zIsEmpty = c5oe.A02.isEmpty();
        if (zA00 || !zIsEmpty) {
            C26077CQu c26077CQu = (C26077CQu) c5oe.A0A.getValue();
            LiveLocationSession liveLocationSession2 = c5oe.A01;
            long j = liveLocationSession2 != null ? liveLocationSession2.A01 : 0L;
            List list = c5oe.A02;
            C24750yX.A0G(list, 2);
            Context context = c26077CQu.A00;
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Drawable drawableA00 = AbstractC210069z9.A00(migColorScheme);
            C2N6.A07(drawableA00, "background");
            C2N6.A07(migColorScheme, "colorScheme");
            Resources resources = c26077CQu.A00.getResources();
            String strA0k = AbstractC93744aC.A0k(resources, 2132024721);
            int size2 = list.size();
            if (size2 == 0) {
                if (zA00) {
                    if (j == -1) {
                        string = c26077CQu.A00.getString(2132024729);
                    } else {
                        long jCurrentTimeMillis = j - System.currentTimeMillis();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        long hours = timeUnit.toHours(jCurrentTimeMillis);
                        long minutes = timeUnit.toMinutes(jCurrentTimeMillis - TimeUnit.HOURS.toMillis(hours));
                        if (hours > 0) {
                            Resources resources2 = c26077CQu.A00.getResources();
                            if (minutes > 0) {
                                i = R.plurals._name_removed__res_0x7f12005f;
                                i2 = (int) hours;
                                objArrA1a = AbstractC93754aD.A1a(hours, minutes);
                            } else {
                                i = R.plurals._name_removed__res_0x7f12005e;
                                i2 = (int) hours;
                                objArrA1a = C18N.A1a(hours);
                            }
                            string = resources2.getQuantityString(i, i2, objArrA1a);
                        } else if (minutes > 0) {
                            int i4 = (int) minutes;
                            string = c26077CQu.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120060, i4, AnonymousClass001.A1Z(i4));
                        } else {
                            string = c26077CQu.A00.getString(2132024759);
                        }
                    }
                    C24750yX.A0F(string);
                } else {
                    string = "";
                }
                C2N6.A07(string, "text");
                c143796nm = new C143796nm(null, null, new C174088Ay(drawableA00, null, null, null, C29V.A09, C29T.A03, migColorScheme, null, null, null, null, null, null, null, null, null, null, "", "", "", "", "", string, hashSetA0x, 10003, false), "ls://circleicon?icon=location&iconColor=staticwhite&circleColor=blue", null, C18N.A0t(context, 2132024719), null);
            } else if (size2 != 1) {
                if (size2 != 2) {
                    if (size2 != 3) {
                        int size3 = list.size();
                        if (zA00) {
                            size3++;
                            objArr2 = new Object[3];
                            objArr2[0] = strA0k;
                            objArr2[1] = list.get(0);
                            size = list.size() - 1;
                        } else {
                            objArr2 = new Object[3];
                            objArr2[0] = list.get(0);
                            objArr2[1] = list.get(1);
                            size = list.size() - 2;
                        }
                        objArr2[2] = Integer.valueOf(size);
                        string = resources.getQuantityString(R.plurals._name_removed__res_0x7f12005d, size3, objArr2);
                    } else if (zA00) {
                        string = resources.getQuantityString(R.plurals._name_removed__res_0x7f12005d, 4, C18O.A1a(strA0k, list.get(0), 2));
                    } else {
                        i3 = 2132024718;
                        objArr = new Object[3];
                        objArr[0] = list.get(0);
                        objArr[1] = list.get(1);
                        obj2 = list.get(2);
                    }
                } else if (zA00) {
                    i3 = 2132024718;
                    objArr = new Object[3];
                    objArr[0] = strA0k;
                    objArr[1] = list.get(0);
                    obj2 = list.get(1);
                } else {
                    i3 = 2132024720;
                    objArr = new Object[2];
                    objArr[0] = list.get(0);
                    obj = list.get(1);
                    objArr[1] = obj;
                    string = resources.getString(i3, objArr);
                }
                objArr[2] = obj2;
                string = resources.getString(i3, objArr);
            } else if (zA00) {
                i3 = 2132024720;
                objArr = new Object[2];
                objArr[0] = strA0k;
                obj = list.get(0);
                objArr[1] = obj;
                string = resources.getString(i3, objArr);
            } else {
                i3 = 2132024717;
                objArr = new Object[]{list.get(0)};
                string = resources.getString(i3, objArr);
            }
            C24750yX.A0C(string);
            C2N6.A07(string, "text");
            c143796nm = new C143796nm(null, null, new C174088Ay(drawableA00, null, null, null, C29V.A09, C29T.A03, migColorScheme, null, null, null, null, null, null, null, null, null, null, "", "", "", "", "", string, hashSetA0x, 10003, false), "ls://circleicon?icon=location&iconColor=staticwhite&circleColor=blue", null, C18N.A0t(context, 2132024719), null);
        } else {
            c143796nm = null;
        }
        c5oe.A09(c143796nm);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i != 1) {
            A00(this);
        }
    }
}

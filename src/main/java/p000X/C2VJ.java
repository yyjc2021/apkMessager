package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.2VJ */
/* loaded from: classes2.dex */
public final class C2VJ {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;

    public C2VJ(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = C273518x.A00(65554);
        this.A02 = C273518x.A00(131160);
    }

    public static final int A00(C2VJ c2vj, long j) {
        return (int) ((((InterfaceC17960lN) c2vj.A02.A00.get()).now() - j) / 86400000);
    }

    public static final String A01(C2VJ c2vj, long j, boolean z) {
        Context context;
        int i;
        Object[] objArr;
        SimpleDateFormat simpleDateFormatA04;
        String string;
        Date date = new Date(j);
        if (A02(j)) {
            string = DateFormat.getTimeFormat(c2vj.A00).format(date);
        } else {
            int iA00 = A00(c2vj, j);
            if (iA00 < 4) {
                context = c2vj.A00;
                i = 2132021336;
                objArr = new Object[2];
                C56862gg c56862gg = (C56862gg) c2vj.A01.A00.get();
                simpleDateFormatA04 = z ? c56862gg.A07() : c56862gg.A03();
            } else {
                context = c2vj.A00;
                i = 2132021336;
                objArr = new Object[2];
                C56862gg c56862gg2 = (C56862gg) c2vj.A01.A00.get();
                simpleDateFormatA04 = iA00 < 180 ? c56862gg2.A04() : c56862gg2.A05();
            }
            objArr[0] = simpleDateFormatA04.format(date);
            objArr[1] = DateFormat.getTimeFormat(context).format(date);
            string = context.getString(i, objArr);
        }
        C24750yX.A0C(string);
        return string;
    }

    public static final boolean A02(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public final String A03(long j) {
        SimpleDateFormat simpleDateFormatA05;
        String str;
        int iNow = (int) ((((InterfaceC17960lN) this.A02.A00.get()).now() - j) / 3600000);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317801088562136L) ? iNow >= 24 : !A02(j)) {
            String str2 = DateFormat.getTimeFormat(this.A00).format(Long.valueOf(j));
            C24750yX.A0C(str2);
            return str2;
        }
        Date date = new Date(j);
        int iA00 = A00(this, j);
        if (iA00 < 4) {
            simpleDateFormatA05 = ((C56862gg) this.A01.A00.get()).A07();
            synchronized (simpleDateFormatA05) {
                str = simpleDateFormatA05.format(date);
            }
        } else {
            C56862gg c56862gg = (C56862gg) this.A01.A00.get();
            if (iA00 < 180) {
                simpleDateFormatA05 = c56862gg.A04();
                synchronized (simpleDateFormatA05) {
                    str = simpleDateFormatA05.format(date);
                }
            } else {
                simpleDateFormatA05 = c56862gg.A05();
                synchronized (simpleDateFormatA05) {
                    str = simpleDateFormatA05.format(date);
                }
            }
        }
        C24750yX.A0C(str);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.text.DateFormat] */
    public final String A04(long j) {
        SimpleDateFormat simpleDateFormatA09;
        String str;
        long jA00 = A00(this, j);
        Date date = new Date(j);
        if (jA00 < 1) {
            str = "";
        } else {
            C56862gg c56862gg = (C56862gg) this.A01.A00.get();
            if (jA00 < 180) {
                simpleDateFormatA09 = c56862gg.A09();
            } else {
                C56872gh c56872gh = c56862gg.A00;
                ThreadLocal threadLocal = c56872gh.A0F;
                ?? r2 = (java.text.DateFormat) threadLocal.get();
                simpleDateFormatA09 = r2;
                if (r2 == 0) {
                    SimpleDateFormat simpleDateFormatA00 = C56872gh.A00(c56872gh);
                    simpleDateFormatA00.applyPattern(DateFormat.getBestDateTimePattern(c56872gh.A0G, "EEEE, MMMM d, yyyy"));
                    threadLocal.set(simpleDateFormatA00);
                    simpleDateFormatA09 = simpleDateFormatA00;
                }
            }
            str = simpleDateFormatA09.format(date);
        }
        String[] strArr = {str, DateFormat.getTimeFormat(this.A00).format(date)};
        StringBuilder sb = new StringBuilder(100);
        String str2 = strArr[0];
        if (str2.length() != 0) {
            sb.append(str2);
            sb.append(", ");
        }
        sb.append(strArr[1]);
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    public final String A05(long j, long j2) throws Resources.NotFoundException {
        String quantityString;
        Resources resources;
        int i;
        C0M4 c0m4 = this.A02.A00;
        int iNow = (int) ((((InterfaceC17960lN) c0m4.get()).now() - j) / 3600000);
        Date date = new Date(j);
        if (((InterfaceC17960lN) c0m4.get()).now() - j < j2) {
            return "";
        }
        long j3 = iNow;
        long jNow = ((InterfaceC17960lN) c0m4.get()).now();
        if (j3 < 24) {
            if (((int) ((jNow - j) / 1000)) < 60) {
                return "";
            }
            int iNow2 = (int) ((((InterfaceC17960lN) c0m4.get()).now() - j) / 60000);
            if (iNow2 < 60) {
                resources = this.A00.getResources();
                i = R.plurals._name_removed__res_0x7f120138;
            } else {
                iNow2 = (int) ((((InterfaceC17960lN) c0m4.get()).now() - j) / 3600000);
                resources = this.A00.getResources();
                i = R.plurals._name_removed__res_0x7f120137;
            }
            quantityString = resources.getQuantityString(i, iNow2, String.valueOf(iNow2));
        } else {
            if (j > jNow || jNow - j > 604800000) {
                return A04(j);
            }
            quantityString = ((C56862gg) this.A01.A00.get()).A07().format(date);
        }
        C24750yX.A0C(quantityString);
        return quantityString;
    }
}

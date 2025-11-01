package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.3ks */
/* loaded from: classes3.dex */
public final class C78543ks {
    public Calendar A00;
    public Calendar A01;
    public C0NH A02;
    public final Context A03;
    public final C56862gg A04;
    public final InterfaceC17960lN A05;
    public final C1D3 A06;
    public final InterfaceC12750aj A07;

    public C78543ks() {
        Context contextA00 = FbInjector.A00();
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C90884Ma c90884Ma = new C90884Ma(this, 0);
        C56862gg c56862gg = (C56862gg) C272118f.A01(65554);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A03 = contextA00;
        this.A05 = interfaceC17960lN;
        this.A02 = c0nh;
        this.A07 = c90884Ma;
        this.A04 = c56862gg;
        this.A06 = c1d3;
        TimeZone timeZone = (TimeZone) c90884Ma.get();
        this.A00 = Calendar.getInstance(timeZone);
        this.A01 = Calendar.getInstance(timeZone);
    }

    private synchronized long A00(long j, long j2) {
        long timeInMillis;
        C0NH c0nh;
        Calendar calendarA0S = A0S(this.A00, j);
        this.A00 = calendarA0S;
        calendarA0S.set(11, 23);
        this.A00.set(12, 59);
        this.A00.set(13, 59);
        this.A00.set(14, 0);
        Calendar calendarA0S2 = A0S(this.A01, j2);
        this.A01 = calendarA0S2;
        calendarA0S2.setTimeInMillis(j2);
        this.A01.set(11, 23);
        this.A01.set(12, 59);
        this.A01.set(13, 59);
        this.A01.set(14, 0);
        timeInMillis = (this.A01.getTimeInMillis() - this.A00.getTimeInMillis()) + ((this.A01.get(15) + this.A01.get(16)) - (this.A00.get(15) + this.A00.get(16)));
        long j3 = timeInMillis % 86400000;
        if (j3 != 0 && (c0nh = this.A02) != null) {
            TimeZone timeZone = (TimeZone) this.A07.get();
            String name = C78543ks.class.getName();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("getDayAlignedDiffMs result isn't aligned to day. It's off by ");
            sbA0k.append(String.valueOf(j3));
            sbA0k.append(", Now: ");
            sbA0k.append(j);
            sbA0k.append(", Time: ");
            sbA0k.append(j2);
            sbA0k.append(", Now Timestamp: ");
            sbA0k.append(this.A00.getTimeInMillis());
            sbA0k.append(", CalendarTimestamp: ");
            sbA0k.append(this.A01.getTimeInMillis());
            sbA0k.append(", Current Timezone: ");
            c0nh.DBI(name, AnonymousClass001.A0e(timeZone.getDisplayName(), sbA0k));
        }
        return timeInMillis;
    }

    @NeverInline
    public static long A01(C78543ks c78543ks, long j) {
        return c78543ks.A05.now() - j;
    }

    private Integer A02(long j) {
        long jNow = this.A05.now();
        return A03(jNow - j, j, jNow);
    }

    private synchronized Integer A03(long j, long j2, long j3) {
        Integer num;
        if (j < 60000) {
            num = C0RG.A00;
        } else if (j < 300000) {
            num = C0RG.A01;
        } else if (j < 3600000) {
            num = C0RG.A0C;
        } else if (j < 86400000) {
            A0T(j2, j3);
            num = this.A00.get(5) == this.A01.get(5) ? C0RG.A0N : C0RG.A0Y;
        } else if (j < 345600000) {
            num = C0RG.A0j;
        } else if (j < 604800000) {
            num = C0RG.A0u;
        } else {
            A0T(j2, j3);
            num = this.A00.get(1) == this.A01.get(1) ? C0RG.A15 : j < 31536000000L ? C0RG.A1G : C0RG.A1O;
        }
        return num;
    }

    private String A04(long j) {
        Context context;
        int i;
        Object[] objArr;
        C56862gg c56862gg;
        SimpleDateFormat simpleDateFormatA04;
        int i2;
        Resources resources;
        int i3;
        long jA01 = A01(this, j);
        switch (A02(j).intValue()) {
            case 0:
                return this.A03.getString(2132034556);
            case 1:
            case 2:
                i2 = (int) (jA01 / 60000);
                resources = this.A03.getResources();
                i3 = R.plurals._name_removed__res_0x7f12012c;
                return resources.getQuantityString(i3, i2, AnonymousClass001.A1Z(i2));
            case 3:
                i2 = (int) (jA01 / 3600000);
                resources = this.A03.getResources();
                i3 = R.plurals._name_removed__res_0x7f120124;
                return resources.getQuantityString(i3, i2, AnonymousClass001.A1Z(i2));
            case 4:
                return C18O.A0f(this.A03, this.A04.A00().format(Long.valueOf(j)), 2132034584);
            case 5:
                context = this.A03;
                i = 2132034578;
                objArr = new Object[2];
                c56862gg = this.A04;
                simpleDateFormatA04 = c56862gg.A07();
                Long lValueOf = Long.valueOf(j);
                objArr[0] = simpleDateFormatA04.format(lValueOf);
                objArr[1] = c56862gg.A00().format(lValueOf);
                return context.getString(i, objArr);
            case 6:
            case 7:
                context = this.A03;
                i = 2132034540;
                objArr = new Object[2];
                c56862gg = this.A04;
                simpleDateFormatA04 = c56862gg.A04();
                Long lValueOf2 = Long.valueOf(j);
                objArr[0] = simpleDateFormatA04.format(lValueOf2);
                objArr[1] = c56862gg.A00().format(lValueOf2);
                return context.getString(i, objArr);
            default:
                return A0F(this, j);
        }
    }

    private String A05(long j) {
        int i;
        int i2;
        long jA01 = A01(this, j);
        Integer numA02 = A02(j);
        Context context = this.A03;
        Resources resources = context.getResources();
        switch (numA02.intValue()) {
            case 0:
                return context.getString(2132034556);
            case 1:
            case 2:
                i = (int) (jA01 / 60000);
                if (i <= 0) {
                    i = 1;
                }
                i2 = 2132034560;
                break;
            case 3:
            case 4:
                i = (int) (jA01 / 3600000);
                if (i == 0) {
                    i = 1;
                }
                i2 = 2132034551;
                break;
            case 5:
            case 6:
                i = (int) (jA01 / 86400000);
                if (i == 0) {
                    i = 1;
                }
                i2 = 2132034544;
                break;
            default:
                i = (int) (jA01 / 604800000);
                if (i != 0) {
                    if (i > 52) {
                        i = (int) (jA01 / 31536000000L);
                        if (i == 0) {
                            i = 1;
                        }
                        i2 = 2132034581;
                        break;
                    }
                } else {
                    i = 1;
                }
                i2 = 2132034580;
                break;
        }
        return resources.getString(i2, AnonymousClass001.A1Z(i));
    }

    private String A06(long j) {
        int i;
        int i2;
        long jA01 = A01(this, j);
        Integer numA02 = A02(j);
        Context context = this.A03;
        Resources resources = context.getResources();
        switch (numA02.intValue()) {
            case 0:
                return context.getString(2132034556);
            case 1:
            case 2:
                i = (int) (jA01 / 60000);
                if (i <= 0) {
                    i = 1;
                }
                i2 = R.plurals._name_removed__res_0x7f120118;
                break;
            case 3:
            case 4:
                i = (int) (jA01 / 3600000);
                if (i == 0) {
                    i = 1;
                }
                i2 = R.plurals._name_removed__res_0x7f120117;
                break;
            case 5:
            case 6:
                i = (int) (jA01 / 86400000);
                if (i == 0) {
                    i = 1;
                }
                i2 = R.plurals._name_removed__res_0x7f120116;
                break;
            default:
                i = (int) (jA01 / 604800000);
                if (i != 0) {
                    if (i > 52) {
                        i = (int) (jA01 / 31536000000L);
                        if (i == 0) {
                            i = 1;
                        }
                        i2 = R.plurals._name_removed__res_0x7f120123;
                        break;
                    }
                } else {
                    i = 1;
                }
                i2 = R.plurals._name_removed__res_0x7f12011b;
                break;
        }
        return resources.getQuantityString(i2, i, AnonymousClass001.A1Z(i));
    }

    private String A07(long j) {
        int i;
        int i2;
        InterfaceC17960lN interfaceC17960lN = this.A05;
        if (j - interfaceC17960lN.now() <= 0) {
            return A04(j);
        }
        Context context = this.A03;
        Resources resources = context.getResources();
        long jNow = j - interfaceC17960lN.now();
        if (jNow < 60000) {
            return context.getString(2132034556);
        }
        if (jNow < 3600000) {
            i = (int) (jNow / 60000);
            i2 = R.plurals._name_removed__res_0x7f12012a;
        } else {
            if (jNow >= 86400000) {
                return context.getString(2132034540, DateUtils.formatDateTime(context, j, 65556), DateUtils.formatDateTime(context, j, 2561));
            }
            if (new Date(j).getDate() != new Date().getDate()) {
                return C18O.A0f(context, DateUtils.formatDateTime(context, j, 2561), 2132034575);
            }
            i = (int) (jNow / 3600000);
            i2 = R.plurals._name_removed__res_0x7f120129;
        }
        return resources.getQuantityString(i2, i, AnonymousClass001.A1Z(i));
    }

    private synchronized String A08(long j) {
        A0T(j, this.A05.now());
        return this.A00.get(1) == this.A01.get(1) ? DateUtils.formatDateTime(this.A03, j, 65560) : DateUtils.formatDateTime(this.A03, j, 65556);
    }

    private String A09(long j, int i) {
        int i2;
        int i3;
        long jAbs = Math.abs(j);
        Resources resources = this.A03.getResources();
        if (jAbs < 60000) {
            i2 = (int) (jAbs / 1000);
            i3 = R.plurals._name_removed__res_0x7f12011a;
        } else if (jAbs < 3600000) {
            i2 = (int) (jAbs / 60000);
            i3 = R.plurals._name_removed__res_0x7f120118;
        } else if (jAbs < 86400000 || i == 10) {
            i2 = (int) (jAbs / 3600000);
            i3 = R.plurals._name_removed__res_0x7f120117;
        } else if (jAbs < 604800000) {
            i2 = (int) (jAbs / 86400000);
            i3 = R.plurals._name_removed__res_0x7f120116;
        } else if (jAbs < 2592000000L) {
            i2 = (int) (jAbs / 604800000);
            i3 = R.plurals._name_removed__res_0x7f12011b;
        } else if (jAbs < 31536000000L || i == 2) {
            i2 = (int) (jAbs / 2592000000L);
            i3 = R.plurals._name_removed__res_0x7f120119;
        } else {
            i2 = (int) (jAbs / 31536000000L);
            i3 = R.plurals._name_removed__res_0x7f120123;
        }
        return resources.getQuantityString(i3, i2, AnonymousClass001.A1Z(i2));
    }

    private String A0A(long j, int i, int i2) {
        long jA00 = A00(this.A05.now(), j) / 86400000;
        if (jA00 == 0) {
            Context context = this.A03;
            return C18O.A0f(context, DateUtils.formatDateTime(context, j, 18945), i);
        }
        if (jA00 == 1) {
            Context context2 = this.A03;
            return C18O.A0f(context2, DateUtils.formatDateTime(context2, j, 18945), i2);
        }
        Context context3 = this.A03;
        return jA00 < 7 ? DateUtils.formatDateTime(context3, j, 51715) : DateUtils.formatDateTime(context3, j, 84497);
    }

    private String A0B(long j, boolean z) {
        int i;
        Resources resources;
        int i2;
        long jA01 = A01(this, j);
        switch (A02(j).intValue()) {
            case 0:
                return this.A03.getResources().getString(2132034556);
            case 1:
            case 2:
                i = (int) (jA01 / 60000);
                resources = this.A03.getResources();
                i2 = R.plurals._name_removed__res_0x7f12012d;
                if (z) {
                    i2 = R.plurals._name_removed__res_0x7f12012e;
                    break;
                }
                break;
            case 3:
            case 4:
                i = (int) (jA01 / 3600000);
                resources = this.A03.getResources();
                i2 = R.plurals._name_removed__res_0x7f120125;
                if (z) {
                    i2 = R.plurals._name_removed__res_0x7f120126;
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                return A0G(this, j);
            default:
                return A0F(this, j);
        }
        return resources.getQuantityString(i2, i, AnonymousClass001.A1Z(i));
    }

    private String A0C(long j, boolean z) {
        int iCeil;
        int i;
        int i2;
        InterfaceC17960lN interfaceC17960lN = this.A05;
        long jNow = interfaceC17960lN.now();
        Integer numA03 = A03(j - jNow, j, jNow);
        Resources resources = this.A03.getResources();
        long jNow2 = j - interfaceC17960lN.now();
        int iIntValue = numA03.intValue();
        double d = jNow2;
        switch (iIntValue) {
            case 0:
            case 1:
            case 2:
                iCeil = (int) Math.ceil(d / 60000.0d);
                if (iCeil <= 0) {
                    iCeil = 1;
                }
                if (!z) {
                    i = 2132034558;
                    break;
                } else {
                    i2 = R.plurals._name_removed__res_0x7f120118;
                    return resources.getQuantityString(i2, iCeil, AnonymousClass001.A1Z(iCeil));
                }
            case 3:
            case 4:
                iCeil = (int) Math.ceil(d / 3600000.0d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                if (!z) {
                    i = 2132034552;
                    break;
                } else {
                    i2 = R.plurals._name_removed__res_0x7f120117;
                    return resources.getQuantityString(i2, iCeil, AnonymousClass001.A1Z(iCeil));
                }
            case 5:
            case 6:
            case 7:
                iCeil = (int) Math.ceil(d / 8.64E7d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                if (!z) {
                    i = 2132034545;
                    break;
                } else {
                    i2 = R.plurals._name_removed__res_0x7f120116;
                    return resources.getQuantityString(i2, iCeil, AnonymousClass001.A1Z(iCeil));
                }
            default:
                iCeil = (int) Math.ceil(d / 3.1536E10d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                if (!z) {
                    i = 2132034582;
                    break;
                } else {
                    i2 = R.plurals._name_removed__res_0x7f120123;
                    return resources.getQuantityString(i2, iCeil, AnonymousClass001.A1Z(iCeil));
                }
        }
        return resources.getString(i, AnonymousClass001.A1Z(iCeil));
    }

    public static String A0D(C78543ks c78543ks, int i, long j) {
        String strA07;
        switch (i) {
            case 0:
                return DateUtils.formatDateTime(c78543ks.A03, j, 2561);
            case 1:
                return DateUtils.formatDateTime(c78543ks.A03, j, 32770);
            case 2:
            case 7:
            case 18:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                break;
            case 5:
                return c78543ks.A05(j);
            case 6:
                return c78543ks.A06(j);
            case 8:
                synchronized (c78543ks) {
                    strA07 = c78543ks.A07(j);
                }
                return strA07;
            case 9:
                if (c78543ks.A02(j) == C0RG.A00) {
                    int iA01 = (int) (A01(c78543ks, j) / 1000);
                    Context context = c78543ks.A03;
                    return iA01 < 0 ? context.getString(2132034556) : context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120130, iA01, AnonymousClass001.A1Z(iA01));
                }
                break;
            case 10:
                return c78543ks.A0B(j, false);
            case 11:
                long jNow = j - c78543ks.A05.now();
                Context context2 = c78543ks.A03;
                return jNow < 86400000 ? DateUtils.formatDateTime(context2, j, 2561) : DateUtils.formatDateTime(context2, j, 65560).toUpperCase(Locale.US);
            case 13:
                return c78543ks.A08(j);
            case 14:
                return DateUtils.formatDateTime(c78543ks.A03, j, 20);
            case 15:
                return DateUtils.formatDateTime(c78543ks.A03, j, 16);
            case 16:
                return DateUtils.formatDateTime(c78543ks.A03, j, 52);
            case 17:
                return DateUtils.formatDateTime(c78543ks.A03, j, 131092);
            default:
                throw new IllegalArgumentException("Unknown style");
        }
        return c78543ks.A07(j);
    }

    public static String A0E(C78543ks c78543ks, int i, long j) {
        switch (i) {
            case 19:
                return A0J(c78543ks, j);
            case 20:
                return A01(c78543ks, j) < 60000 ? c78543ks.A03.getString(2132034560, AnonymousClass001.A1Z(1)) : c78543ks.A05(j);
            case 21:
                return A01(c78543ks, j) < 60000 ? c78543ks.A03.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120118, 1, AnonymousClass001.A1Z(1)) : c78543ks.A06(j);
            default:
                return A0D(c78543ks, i, j);
        }
    }

    @NeverInline
    public static String A0F(C78543ks c78543ks, long j) {
        return c78543ks.A04.A00.A01().format(Long.valueOf(j));
    }

    @NeverInline
    public static String A0G(C78543ks c78543ks, long j) {
        Context context = c78543ks.A03;
        C56862gg c56862gg = c78543ks.A04;
        SimpleDateFormat simpleDateFormatA04 = c56862gg.A04();
        Long lValueOf = Long.valueOf(j);
        return context.getString(2132034540, simpleDateFormatA04.format(lValueOf), c56862gg.A00().format(lValueOf));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0H(C78543ks c78543ks, long j) {
        int i;
        Resources resources;
        int i2;
        int i3;
        Resources resources2;
        int i4;
        InterfaceC17960lN interfaceC17960lN = c78543ks.A05;
        long jNow = interfaceC17960lN.now() - j;
        if (jNow < 60000) {
            return c78543ks.A03.getString(2132035330);
        }
        if (jNow < 3600000) {
            i3 = (int) ((jNow + LocationComponentOptions.STALE_STATE_DELAY_MS) / 60000);
            if (i3 >= 60) {
                if (jNow < 86400000) {
                    i = (int) ((jNow + 1800000) / 3600000);
                    if (i < 24) {
                        resources = c78543ks.A03.getResources();
                        i2 = R.plurals._name_removed__res_0x7f12014a;
                    }
                    return resources.getQuantityString(i2, i, AnonymousClass001.A1Z(i));
                }
                long j2 = -c78543ks.A00(interfaceC17960lN.now(), j);
                if (j2 < 604800000) {
                    i3 = (int) ((j2 + 43200000) / 86400000);
                    if (i3 < 7) {
                        resources2 = c78543ks.A03.getResources();
                        i4 = R.plurals._name_removed__res_0x7f120149;
                    }
                }
                if (j2 < 2592000000L) {
                    i = (int) ((j2 + 302400000) / 604800000);
                    resources = c78543ks.A03.getResources();
                    i2 = R.plurals._name_removed__res_0x7f12014d;
                } else {
                    if (j2 < 31536000000L) {
                        i3 = (int) ((j2 + 1296000000) / 2592000000L);
                        if (i3 < 12) {
                            resources2 = c78543ks.A03.getResources();
                            i4 = R.plurals._name_removed__res_0x7f12014c;
                        }
                    }
                    i = (int) ((j2 + 15768000000L) / 31536000000L);
                    resources = c78543ks.A03.getResources();
                    i2 = R.plurals._name_removed__res_0x7f12014e;
                }
                return resources.getQuantityString(i2, i, AnonymousClass001.A1Z(i));
            }
            resources2 = c78543ks.A03.getResources();
            i4 = R.plurals._name_removed__res_0x7f12014b;
        }
        return resources2.getQuantityString(i4, i3, Integer.valueOf(i3));
    }

    public static String A0I(C78543ks c78543ks, long j) {
        DateFormat dateFormatA05;
        long jNow = c78543ks.A05.now() - j;
        switch (c78543ks.A02(j).intValue()) {
            case 0:
                return c78543ks.A03.getString(2132034556);
            case 1:
            case 2:
                int i = (int) (jNow / 60000);
                return c78543ks.A03.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12012d, i, Integer.valueOf(i));
            case 3:
            case 4:
                dateFormatA05 = c78543ks.A04.A00();
                break;
            case 5:
                dateFormatA05 = c78543ks.A04.A07();
                break;
            case 6:
            case 7:
            case 8:
            default:
                dateFormatA05 = c78543ks.A04.A04();
                break;
            case 9:
                dateFormatA05 = c78543ks.A04.A05();
                break;
        }
        return dateFormatA05.format(Long.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0J(C78543ks c78543ks, long j) {
        DateFormat dateFormatA01;
        Context context;
        int i;
        long jA00 = c78543ks.A00(c78543ks.A05.now(), j) / 86400000;
        if (jA00 >= 0) {
            if (jA00 == 0) {
                context = c78543ks.A03;
                i = 2132034569;
            } else if (jA00 == 1) {
                context = c78543ks.A03;
                i = 2132034574;
            } else if (jA00 < 7) {
                dateFormatA01 = c78543ks.A04.A03();
            }
            return context.getString(i);
        }
        dateFormatA01 = c78543ks.A04.A00.A01();
        return dateFormatA01.format(Long.valueOf(j));
    }

    public static String A0K(C78543ks c78543ks, long j) {
        int i;
        InterfaceC17960lN interfaceC17960lN = c78543ks.A05;
        if (j - interfaceC17960lN.now() <= 0) {
            return c78543ks.A04(j);
        }
        Context context = c78543ks.A03;
        Resources resources = context.getResources();
        long jNow = j - interfaceC17960lN.now();
        int iCeil = (int) Math.ceil(jNow / 60000.0f);
        if (iCeil == 0) {
            return context.getString(2132034556);
        }
        if (jNow < 3600000) {
            i = R.plurals._name_removed__res_0x7f12012a;
        } else {
            if (jNow >= 86400000) {
                return context.getString(2132034540, DateUtils.formatDateTime(context, j, 65556), DateUtils.formatDateTime(context, j, 2561));
            }
            long jNow2 = interfaceC17960lN.now();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(jNow2);
            if (calendar.get(6) != calendar2.get(6) || calendar.get(1) != calendar2.get(1)) {
                return context.getString(2132034575, DateUtils.formatDateTime(context, j, 2561));
            }
            iCeil = (int) (jNow / 3600000);
            i = R.plurals._name_removed__res_0x7f120129;
        }
        return resources.getQuantityString(i, iCeil, Integer.valueOf(iCeil));
    }

    public static String A0L(C78543ks c78543ks, long j) {
        int iCeil;
        int i;
        InterfaceC17960lN interfaceC17960lN = c78543ks.A05;
        long jNow = interfaceC17960lN.now();
        Integer numA03 = c78543ks.A03(j - jNow, j, jNow);
        Resources resources = c78543ks.A03.getResources();
        long jNow2 = j - interfaceC17960lN.now();
        switch (numA03.intValue()) {
            case 0:
            case 1:
                return resources.getString(2132034557);
            case 2:
                iCeil = (int) Math.ceil(jNow2 / 60000.0d);
                if (iCeil <= 0) {
                    iCeil = 1;
                }
                i = 2132034561;
                break;
            case 3:
            case 4:
                iCeil = (int) Math.ceil(jNow2 / 3600000.0d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                i = 2132034552;
                break;
            case 5:
            case 6:
            case 7:
                iCeil = (int) Math.ceil(jNow2 / 8.64E7d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                i = 2132034545;
                break;
            default:
                iCeil = (int) Math.ceil(jNow2 / 3.1536E10d);
                if (iCeil == 0) {
                    iCeil = 1;
                }
                i = 2132034582;
                break;
        }
        return resources.getString(i, Integer.valueOf(iCeil));
    }

    public static String A0M(C78543ks c78543ks, long j) {
        Resources resources = c78543ks.A03.getResources();
        if (j <= 0) {
            return resources.getQuantityString(R.plurals._name_removed__res_0x7f12011a, 0, 0);
        }
        if (j % 1000 != 0) {
            j += 1000;
        }
        ArrayList arrayList = new ArrayList();
        if (j > 3600000) {
            int i = (int) (j / 3600000);
            j -= i * 3600000;
            arrayList.add(resources.getQuantityString(R.plurals._name_removed__res_0x7f120117, i, Integer.valueOf(i)));
        }
        if (j > 60000) {
            int i2 = (int) (j / 60000);
            j -= i2 * 60000;
            arrayList.add(resources.getQuantityString(R.plurals._name_removed__res_0x7f120118, i2, Integer.valueOf(i2)));
        }
        if (j > 1000) {
            int i3 = (int) (j / 1000);
            arrayList.add(resources.getQuantityString(R.plurals._name_removed__res_0x7f12011a, i3, Integer.valueOf(i3)));
        }
        return TextUtils.join(", ", arrayList);
    }

    public static String A0N(C78543ks c78543ks, long j) {
        int i;
        int i2;
        long jAbs = Math.abs(j);
        Resources resources = c78543ks.A03.getResources();
        if (jAbs < 60000) {
            i = (int) (jAbs / 1000);
            i2 = R.plurals._name_removed__res_0x7f120120;
        } else if (jAbs < 3600000) {
            i = (int) (jAbs / 60000);
            i2 = R.plurals._name_removed__res_0x7f12011e;
        } else if (jAbs < 86400000) {
            i = (int) (jAbs / 3600000);
            i2 = R.plurals._name_removed__res_0x7f12011d;
        } else if (jAbs < 604800000) {
            i = (int) (jAbs / 86400000);
            i2 = R.plurals._name_removed__res_0x7f12011c;
        } else if (jAbs < 2592000000L) {
            i = (int) (jAbs / 604800000);
            i2 = R.plurals._name_removed__res_0x7f120121;
        } else if (jAbs >= 31536000000L) {
            i = (int) (jAbs / 31536000000L);
            i2 = R.plurals._name_removed__res_0x7f120122;
        } else {
            i = (int) (jAbs / 2592000000L);
            i2 = R.plurals._name_removed__res_0x7f12011f;
        }
        return resources.getQuantityString(i2, i, Integer.valueOf(i));
    }

    public static String A0O(C78543ks c78543ks, long j) {
        InterfaceC17960lN interfaceC17960lN = c78543ks.A05;
        long jNow = interfaceC17960lN.now();
        Integer numA03 = c78543ks.A03(j - jNow, j, jNow);
        Resources resources = c78543ks.A03.getResources();
        long jNow2 = j - interfaceC17960lN.now();
        int iIntValue = numA03.intValue();
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 2) {
            int iCeil = (int) Math.ceil(jNow2 / 60000.0d);
            if (iCeil == 0) {
                iCeil = 1;
            }
            return resources.getString(2132034561, Integer.valueOf(iCeil));
        }
        if (iIntValue != 3 && iIntValue != 4) {
            return c78543ks.A08(j);
        }
        int iRound = (int) Math.round(jNow2 / 3600000.0d);
        if (iRound == 0) {
            iRound = 1;
        }
        return resources.getQuantityString(R.plurals._name_removed__res_0x7f120127, iRound, Integer.valueOf(iRound));
    }

    public static String A0P(C78543ks c78543ks, long j) {
        Context context;
        String dateTime;
        int i;
        InterfaceC17960lN interfaceC17960lN = c78543ks.A05;
        long jA00 = c78543ks.A00(interfaceC17960lN.now(), j) / 86400000;
        if (jA00 == 0) {
            context = c78543ks.A03;
            i = 2132034569;
        } else {
            if (jA00 != 1) {
                c78543ks.A0T(j, interfaceC17960lN.now());
                int i2 = c78543ks.A00.get(1);
                int i3 = c78543ks.A01.get(1);
                context = c78543ks.A03;
                dateTime = DateUtils.formatDateTime(context, j, i2 == i3 ? 98322 : 98326);
                return context.getString(2132034541, dateTime, DateUtils.formatDateTime(context, j, 2561));
            }
            context = c78543ks.A03;
            i = 2132034574;
        }
        dateTime = context.getString(i);
        return context.getString(2132034541, dateTime, DateUtils.formatDateTime(context, j, 2561));
    }

    public static String A0Q(C78543ks c78543ks, long j) {
        int i;
        Context context;
        int i2;
        long jNow = c78543ks.A05.now() - j;
        if (jNow < 60000) {
            return c78543ks.A03.getString(2132034556);
        }
        if (jNow < 3600000) {
            i = (int) (jNow / 60000);
            context = c78543ks.A03;
            i2 = 2132034559;
        } else if (jNow < 86400000) {
            i = (int) (jNow / 3600000);
            context = c78543ks.A03;
            i2 = 2132034550;
        } else if (jNow < 604800000) {
            i = (int) (jNow / 86400000);
            context = c78543ks.A03;
            i2 = 2132034543;
        } else {
            i = (int) (jNow / 604800000);
            context = c78543ks.A03;
            i2 = 2132034579;
        }
        return context.getString(i2, Integer.valueOf(i));
    }

    public static String A0R(C78543ks c78543ks, long j) {
        int i;
        int i2;
        long jNow = c78543ks.A05.now() - j;
        Integer numA02 = c78543ks.A02(j);
        Context context = c78543ks.A03;
        Resources resources = context.getResources();
        switch (numA02.intValue()) {
            case 0:
                i = (int) (jNow / 1000);
                if (i > 0) {
                    i2 = R.plurals._name_removed__res_0x7f12011a;
                    break;
                } else {
                    return context.getString(2132034556);
                }
            case 1:
            case 2:
                i = (int) (jNow / 60000);
                i2 = R.plurals._name_removed__res_0x7f12012d;
                break;
            case 3:
            case 4:
                i = (int) (jNow / 3600000);
                i2 = R.plurals._name_removed__res_0x7f120125;
                break;
            case 5:
            case 6:
                i = (int) (jNow / 86400000);
                i2 = R.plurals._name_removed__res_0x7f120116;
                break;
            default:
                return A0F(c78543ks, j);
        }
        return resources.getQuantityString(i2, i, Integer.valueOf(i));
    }

    private Calendar A0S(Calendar calendar, long j) {
        TimeZone timeZone = (TimeZone) this.A07.get();
        if (calendar.getTimeZone() != timeZone) {
            calendar = Calendar.getInstance(timeZone);
        }
        calendar.setTimeInMillis(j);
        return calendar;
    }

    @NeverInline
    private void A0T(long j, long j2) {
        this.A00 = A0S(this.A00, j2);
        this.A01 = A0S(this.A01, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:436:0x034b, code lost:
    
        if (r5 != 4) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0479, code lost:
    
        if (r5 < 60) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x049f, code lost:
    
        if (r5 < 24) goto L481;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:333:0x00a5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:379:0x021e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:437:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x03fc A[PHI: r9
      0x03fc: PHI (r9v6 int A[IMMUTABLE_TYPE]) = (r9v2 int), (r9v5 int), (r9v7 int) binds: [B:457:0x03ea, B:376:0x020e, B:367:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x040a A[PHI: r9
      0x040a: PHI (r9v4 int A[IMMUTABLE_TYPE]) = (r9v2 int), (r9v5 int) binds: [B:457:0x03ea, B:376:0x020e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x044c A[PHI: r3
      0x044c: PHI (r3v30 long) = (r3v16 long), (r3v32 long) binds: [B:457:0x03ea, B:389:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0452 A[PHI: r3
      0x0452: PHI (r3v28 long) = (r3v16 long), (r3v32 long) binds: [B:457:0x03ea, B:389:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0665  */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.text.Format] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A0U(Integer num, long j) {
        Context context;
        int i;
        long jA01;
        long j2;
        Context context2;
        int i2;
        int i3;
        int i4;
        Resources resources;
        long jNow;
        int iRound;
        long j3;
        long j4;
        int i5;
        long jNow2;
        int i6;
        SimpleDateFormat simpleDateFormatA03;
        long jNow3;
        int i7;
        double dCeil;
        int i8;
        Context context3;
        int i9;
        Object[] objArr;
        C56862gg c56862gg;
        Context context4;
        int i10;
        Object[] objArr2;
        C56862gg c56862gg2;
        SimpleDateFormat simpleDateFormatA07;
        Resources resources2;
        int i11;
        Context context5;
        int i12;
        SimpleDateFormat simpleDateFormatA04;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 12:
                return DateUtils.formatDateTime(this.A03, j, 65556);
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 47:
            default:
                return A0E(this, iIntValue, j);
            case 22:
                InterfaceC17960lN interfaceC17960lN = this.A05;
                long jNow4 = interfaceC17960lN.now() - j;
                if (jNow4 >= 60000) {
                    if (jNow4 < 3600000) {
                        i5 = (int) ((jNow4 + LocationComponentOptions.STALE_STATE_DELAY_MS) / 60000);
                        break;
                    }
                    if (jNow4 < 86400000) {
                        i5 = (int) ((jNow4 + 1800000) / 3600000);
                        break;
                    }
                    j3 = -A00(interfaceC17960lN.now(), j);
                    if (j3 < 172800000) {
                        return this.A03.getString(2132034583);
                    }
                    j4 = 604800000;
                    if (j3 < 604800000) {
                        return this.A04.A03().format(Long.valueOf(j));
                    }
                    if (j3 >= 2592000000L) {
                        i5 = (int) ((j3 + 302400000) / j4);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120131;
                    } else if (j3 < 31536000000L) {
                        i5 = (int) ((j3 + 1296000000) / 2592000000L);
                        if (i5 < 12) {
                            resources2 = this.A03.getResources();
                            i11 = R.plurals._name_removed__res_0x7f12012f;
                        } else {
                            i5 = (int) ((j3 + 15768000000L) / 31536000000L);
                            resources2 = this.A03.getResources();
                            i11 = R.plurals._name_removed__res_0x7f120134;
                        }
                    }
                    return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                }
                return this.A03.getString(2132034556);
            case 23:
                return A0A(j, 2132034570, 2132034575);
            case 24:
                return A0A(j, 2132034571, 2132034576);
            case 25:
                return A0A(j, 2132034573, 2132034577);
            case 26:
                return DateUtils.formatDateTime(this.A03, j, 98326);
            case 27:
                long jA00 = A00(this.A05.now(), j) / 86400000;
                if (jA00 >= 0) {
                    if (jA00 == 0) {
                        context = this.A03;
                        i = 2132034569;
                    } else if (jA00 == 1) {
                        context = this.A03;
                        i = 2132034574;
                    }
                    return context.getString(i);
                }
                return DateUtils.formatDateTime(this.A03, j, 65560);
            case 28:
                jA01 = A01(this, j);
                if (jA01 < 86400000) {
                    context2 = this.A03;
                    i2 = 2561;
                } else if (jA01 < 345600000) {
                    context2 = this.A03;
                    i2 = 32770;
                } else {
                    j2 = 15552000000L;
                    context2 = this.A03;
                    i2 = 65556;
                    if (jA01 < j2) {
                        i2 = 65560;
                    }
                }
                return DateUtils.formatDateTime(context2, j, i2);
            case 29:
                Integer numA02 = A02(j);
                Resources resources3 = this.A03.getResources();
                long jNow5 = this.A05.now() - j;
                switch (numA02.intValue()) {
                    case 0:
                    case 1:
                    case 2:
                        i3 = (int) (jNow5 / 60000);
                        if (i3 <= 0) {
                            i3 = 1;
                        }
                        i4 = 2132034560;
                        break;
                    case 3:
                    case 4:
                        i3 = (int) (jNow5 / 3600000);
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i4 = 2132034551;
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        i3 = (int) (jNow5 / 86400000);
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i4 = 2132034544;
                        break;
                    default:
                        i3 = (int) (jNow5 / 31536000000L);
                        if (i3 == 0) {
                            i3 = 1;
                        }
                        i4 = 2132034581;
                        break;
                }
                return resources3.getString(i4, Integer.valueOf(i3));
            case 30:
                return A0L(this, j);
            case 31:
                return A0C(j, false);
            case 32:
                return A0C(j, true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC17960lN interfaceC17960lN2 = this.A05;
                long jNow6 = interfaceC17960lN2.now();
                Integer numA03 = A03(j - jNow6, j, jNow6);
                resources = this.A03.getResources();
                jNow = j - interfaceC17960lN2.now();
                int iIntValue2 = numA03.intValue();
                if (iIntValue2 == 0 || iIntValue2 == 1 || iIntValue2 == 2 || iIntValue2 == 3 || iIntValue2 == 4) {
                    iRound = (int) Math.round(jNow / 3600000.0d);
                    if (iRound == 0) {
                        iRound = 1;
                    }
                    i7 = R.plurals._name_removed__res_0x7f120127;
                    return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
                }
                iRound = (int) Math.round(jNow / 8.64E7d);
                if (iRound == 0) {
                    iRound = 1;
                }
                i7 = R.plurals._name_removed__res_0x7f120115;
                return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
            case 34:
                return A0O(this, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C18M.A00(279), Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                return simpleDateFormat.format(new Date(j));
            case 36:
                return A09(j, 1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0M(this, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return DateUtils.formatDateTime(this.A03, j, 25);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                jNow2 = this.A05.now() - j;
                i6 = 2;
                switch (A02(j).intValue()) {
                    case 0:
                        return this.A03.getString(2132034556);
                    case 1:
                    case 2:
                        i5 = (int) (jNow2 / 60000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f12012c;
                        return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                    case 3:
                        i5 = (int) (jNow2 / 3600000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120124;
                        return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                    case 4:
                        return this.A03.getString(2132034584, this.A04.A00().format(Long.valueOf(j)));
                    case 5:
                        context4 = this.A03;
                        i10 = 2132034578;
                        objArr2 = new Object[i6];
                        c56862gg2 = this.A04;
                        simpleDateFormatA07 = c56862gg2.A07();
                        Long lValueOf = Long.valueOf(j);
                        objArr2[0] = simpleDateFormatA07.format(lValueOf);
                        objArr2[1] = c56862gg2.A00().format(lValueOf);
                        return context4.getString(i10, objArr2);
                    case 6:
                    case 7:
                        context4 = this.A03;
                        i10 = 2132034540;
                        objArr2 = new Object[i6];
                        c56862gg2 = this.A04;
                        simpleDateFormatA07 = c56862gg2.A04();
                        Long lValueOf2 = Long.valueOf(j);
                        objArr2[0] = simpleDateFormatA07.format(lValueOf2);
                        objArr2[1] = c56862gg2.A00().format(lValueOf2);
                        return context4.getString(i10, objArr2);
                    default:
                        return this.A04.A02().format(Long.valueOf(j));
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A0Q(this, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A0I(this, j);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                switch (A02(j).intValue()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        break;
                    case 4:
                        context = this.A03;
                        i = 2132034583;
                        return context.getString(i);
                    case 5:
                    case 6:
                        simpleDateFormatA03 = this.A04.A03();
                        return simpleDateFormatA03.format(Long.valueOf(j));
                    default:
                        simpleDateFormatA03 = this.A04.A05();
                        return simpleDateFormatA03.format(Long.valueOf(j));
                }
            case 44:
                return A09(j, 10);
            case 45:
                long jA002 = A00(this.A05.now(), j) / 86400000;
                if (jA002 != 0) {
                    if (jA002 != -1) {
                        return DateUtils.formatDateTime(this.A03, j, 18);
                    }
                    context = this.A03;
                    i = 2132034583;
                    return context.getString(i);
                }
                context = this.A03;
                i = 2132034569;
                return context.getString(i);
            case 46:
                return A0H(this, j);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                int i13 = (int) (j / 86400000);
                return this.A03.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120116, i13, Integer.valueOf(i13));
            case 49:
                return A0N(this, j);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                jNow3 = this.A05.now() - j;
                int iIntValue3 = A02(j).intValue();
                if (iIntValue3 != 0) {
                    if (iIntValue3 != 1 && iIntValue3 != 2) {
                        if (iIntValue3 != 3) {
                            break;
                        }
                        i5 = (int) (jNow3 / 3600000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120128;
                        return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                    }
                    i5 = (int) (jNow3 / 60000);
                    resources2 = this.A03.getResources();
                    i11 = R.plurals._name_removed__res_0x7f12012b;
                    return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                }
                return this.A03.getString(2132034556);
            case 51:
                InterfaceC17960lN interfaceC17960lN3 = this.A05;
                long jNow7 = interfaceC17960lN3.now() - j;
                if (jNow7 < 60000) {
                    context = this.A03;
                    i = 2132034556;
                    return context.getString(i);
                }
                if (jNow7 < 3600000) {
                    i5 = (int) ((jNow7 + LocationComponentOptions.STALE_STATE_DELAY_MS) / 60000);
                    if (i5 < 60) {
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f12012c;
                    }
                    return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                }
                if (jNow7 < 86400000) {
                    i5 = (int) ((jNow7 + 1800000) / 3600000);
                    if (i5 < 24) {
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120124;
                    }
                    return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                }
                j3 = -A00(interfaceC17960lN3.now(), j);
                if (j3 >= 172800000) {
                    j4 = 604800000;
                    if (j3 < 604800000) {
                        i5 = (int) ((j3 + 43200000) / 86400000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120114;
                    } else if (j3 >= 2592000000L) {
                    }
                    return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                }
                context = this.A03;
                i = 2132034583;
                return context.getString(i);
            case 52:
                InterfaceC17960lN interfaceC17960lN4 = this.A05;
                long jNow8 = interfaceC17960lN4.now();
                Integer numA032 = A03(j - jNow8, j, jNow8);
                resources = this.A03.getResources();
                jNow = j - interfaceC17960lN4.now();
                int iIntValue4 = numA032.intValue();
                if (iIntValue4 == 0 || iIntValue4 == 1 || iIntValue4 == 2 || iIntValue4 == 3 || iIntValue4 == 4) {
                    double d = jNow / 3600000.0d;
                    iRound = d >= 23.0d ? 23 : (int) Math.ceil(d);
                    i7 = R.plurals._name_removed__res_0x7f120127;
                    return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
                }
                iRound = (int) Math.round(jNow / 8.64E7d);
                if (iRound == 0) {
                }
                i7 = R.plurals._name_removed__res_0x7f120115;
                return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
            case 53:
                InterfaceC17960lN interfaceC17960lN5 = this.A05;
                long jNow9 = interfaceC17960lN5.now();
                Integer numA033 = A03(j - jNow9, j, jNow9);
                resources = this.A03.getResources();
                jNow = j - interfaceC17960lN5.now();
                int iIntValue5 = numA033.intValue();
                if (iIntValue5 != 0 && iIntValue5 != 1 && iIntValue5 != 2) {
                    if (iIntValue5 == 3 || iIntValue5 == 4) {
                        double d2 = jNow / 3600000.0d;
                        dCeil = d2 < 23.0d ? Math.ceil(d2) : 23.0d;
                        i7 = R.plurals._name_removed__res_0x7f120132;
                    }
                    iRound = (int) Math.round(jNow / 8.64E7d);
                    if (iRound == 0) {
                    }
                    i7 = R.plurals._name_removed__res_0x7f120115;
                    return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
                }
                double d3 = jNow / 60000.0d;
                dCeil = d3 < 59.0d ? Math.ceil(d3) : 59.0d;
                i7 = R.plurals._name_removed__res_0x7f120133;
                iRound = (int) dCeil;
                return resources.getQuantityString(i7, iRound, Integer.valueOf(iRound));
            case 54:
            case 64:
                return A0B(j, true);
            case 55:
                int iIntValue6 = A02(j).intValue();
                i8 = 2;
                context3 = this.A03;
                switch (iIntValue6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        i9 = 2132034572;
                        objArr = new Object[]{this.A04.A00().format(Long.valueOf(j))};
                        break;
                    case 4:
                        i9 = 2132034585;
                        objArr = new Object[]{this.A04.A00().format(Long.valueOf(j))};
                        break;
                    case 5:
                    case 6:
                    case 7:
                        i9 = 2132034540;
                        objArr = new Object[2];
                        c56862gg = this.A04;
                        simpleDateFormatA04 = c56862gg.A04();
                        Long lValueOf3 = Long.valueOf(j);
                        objArr[0] = simpleDateFormatA04.format(lValueOf3);
                        objArr[1] = c56862gg.A00().format(lValueOf3);
                        break;
                    default:
                        i9 = 2132034540;
                        objArr = new Object[i8];
                        c56862gg = this.A04;
                        simpleDateFormatA04 = c56862gg.A01();
                        Long lValueOf32 = Long.valueOf(j);
                        objArr[0] = simpleDateFormatA04.format(lValueOf32);
                        objArr[1] = c56862gg.A00().format(lValueOf32);
                        break;
                }
                return context3.getString(i9, objArr);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return A0P(this, j);
            case 57:
                return DateUtils.formatDateTime(this.A03, j, 84501);
            case 58:
                jNow3 = this.A05.now() - j;
                i6 = 2;
                switch (A02(j).intValue()) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                        i5 = (int) (jNow3 / 60000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f12012b;
                        return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                    case 3:
                        i5 = (int) (jNow3 / 3600000);
                        resources2 = this.A03.getResources();
                        i11 = R.plurals._name_removed__res_0x7f120128;
                        return resources2.getQuantityString(i11, i5, AnonymousClass001.A1Z(i5));
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                    case 7:
                        break;
                    default:
                        return A0F(this, j);
                }
            case 59:
                return A0R(this, j);
            case 60:
                i6 = 2;
                switch (A02(j).intValue()) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                        int iNow = (int) ((this.A05.now() - j) / 60000);
                        return this.A03.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12012c, iNow, Integer.valueOf(iNow));
                    case 3:
                        context5 = this.A03;
                        i12 = 2132034572;
                        return context5.getString(i12, this.A04.A00().format(Long.valueOf(j)));
                    case 4:
                        context5 = this.A03;
                        i12 = 2132034585;
                        return context5.getString(i12, this.A04.A00().format(Long.valueOf(j)));
                    case 5:
                    case 6:
                    case 7:
                        break;
                    default:
                        context4 = this.A03;
                        i10 = 2132034540;
                        objArr2 = new Object[2];
                        c56862gg2 = this.A04;
                        simpleDateFormatA07 = c56862gg2.A01();
                        Long lValueOf22 = Long.valueOf(j);
                        objArr2[0] = simpleDateFormatA07.format(lValueOf22);
                        objArr2[1] = c56862gg2.A00().format(lValueOf22);
                        return context4.getString(i10, objArr2);
                }
            case 61:
                jA01 = this.A05.now() - j;
                if (jA01 >= 86400000) {
                    if (jA01 < 345600000) {
                        context2 = this.A03;
                        i2 = 2;
                    } else {
                        j2 = 31536000000L;
                        context2 = this.A03;
                        i2 = 65556;
                        if (jA01 < j2) {
                        }
                    }
                }
                return DateUtils.formatDateTime(context2, j, i2);
            case 62:
                return A0K(this, j);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                i8 = 2;
                switch (A02(j).intValue()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                        context3 = this.A03;
                        i9 = 2132034570;
                        objArr = new Object[]{this.A04.A00().format(Long.valueOf(j))};
                        break;
                    case 4:
                    case 5:
                    case 6:
                        long jA003 = A00(this.A05.now(), j) / 86400000;
                        context3 = this.A03;
                        i9 = 2132034584;
                        if (jA003 != -1) {
                            i9 = 2132034578;
                            objArr = new Object[2];
                            c56862gg = this.A04;
                            simpleDateFormatA04 = c56862gg.A03();
                            Long lValueOf322 = Long.valueOf(j);
                            objArr[0] = simpleDateFormatA04.format(lValueOf322);
                            objArr[1] = c56862gg.A00().format(lValueOf322);
                            break;
                        }
                        objArr = new Object[]{this.A04.A00().format(Long.valueOf(j))};
                        break;
                    case 7:
                        context3 = this.A03;
                        i9 = 2132034540;
                        objArr = new Object[2];
                        c56862gg = this.A04;
                        C56872gh c56872gh = c56862gg.A00;
                        ThreadLocal threadLocal = c56872gh.A01;
                        ?? r10 = (Format) threadLocal.get();
                        simpleDateFormatA04 = r10;
                        if (r10 == 0) {
                            Object objClone = c56872gh.A01().clone();
                            C24750yX.A0K(objClone, C18M.A00(516));
                            SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) objClone;
                            simpleDateFormat2.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMMMd"));
                            threadLocal.set(simpleDateFormat2);
                            simpleDateFormatA04 = simpleDateFormat2;
                        }
                        Long lValueOf3222 = Long.valueOf(j);
                        objArr[0] = simpleDateFormatA04.format(lValueOf3222);
                        objArr[1] = c56862gg.A00().format(lValueOf3222);
                        break;
                    default:
                        context3 = this.A03;
                        i9 = 2132034540;
                        objArr = new Object[i8];
                        c56862gg = this.A04;
                        simpleDateFormatA04 = c56862gg.A01();
                        Long lValueOf32222 = Long.valueOf(j);
                        objArr[0] = simpleDateFormatA04.format(lValueOf32222);
                        objArr[1] = c56862gg.A00().format(lValueOf32222);
                        break;
                }
                return context3.getString(i9, objArr);
            case 65:
                jNow2 = A01(this, j);
                switch (A02(j).intValue()) {
                    case 0:
                        return this.A03.getResources().getString(2132034556);
                    case 5:
                    case 6:
                    case 7:
                        return A0G(this, j);
                }
        }
    }
}

package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.1I7 */
/* loaded from: classes2.dex */
public final class C1I7 {
    public AnonymousClass469 A00;
    public Runnable A01;
    public String A02;
    public String A03;
    public String A04;
    public Callable A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;

    public C1I7() {
        C273418w c273418wA00 = C273518x.A00(16406);
        this.A06 = c273418wA00;
        this.A00 = (AnonymousClass469) c273418wA00.A00.get();
        this.A03 = "Other";
        this.A0D = C273518x.A00(16434);
        this.A0B = C273518x.A00(65729);
        this.A0A = C273518x.A00(16407);
        this.A09 = C273518x.A00(16397);
        this.A0C = C273518x.A00(16433);
        this.A0E = C273318u.A00(16405);
        this.A08 = C273518x.A00(65728);
        this.A07 = C273518x.A00(67030);
    }

    @NeverInline
    public static C1IR A00(C1I7 c1i7, String str) {
        c1i7.A02 = str;
        c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
        return c1i7.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0Fu] */
    public final C1IR A01() {
        C1E4 c1e4;
        ?? linkedHashMap;
        if (this.A02 == null) {
            throw AnonymousClass001.A0P("No taskname was given. Use setTaskName(String) to resolve.");
        }
        Runnable runnable = this.A01;
        Callable callable = this.A05;
        if (runnable != null ? callable != null : callable == null) {
            throw AnonymousClass001.A0P("Either a Runnable or Callable should be given.");
        }
        if (runnable != null) {
            c1e4 = new C1E4(runnable, null);
        } else {
            if (callable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c1e4 = new C1E4(callable);
        }
        C1I9 c1i9 = (C1I9) this.A07.A00.get();
        String str = this.A02;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c1i9.A01 == null) {
            synchronized (c1i9) {
                if (c1i9.A01 == null) {
                    C0M4 c0m4 = c1i9.A00.A00;
                    int[] iArr = ((C1IB) ((C1IA) c0m4.get()).A00.A00.get()).A05;
                    int length = iArr.length;
                    if (length == 0) {
                        linkedHashMap = C05A.A0E();
                    } else {
                        linkedHashMap = new LinkedHashMap();
                        int i = 0;
                        do {
                            int i2 = iArr[i];
                            C4EG c4eg = (C4EG) ((C1IB) ((C1IA) c0m4.get()).A00.A00.get()).A03.get(Integer.valueOf(i2));
                            for (String str2 : c4eg != null ? ((C1IE) c4eg).A01 : C1ID.A01) {
                                if (!AbstractC18130li.A0Q(str2)) {
                                    Locale locale = Locale.US;
                                    C24750yX.A0D(locale);
                                    String lowerCase = str2.toLowerCase(locale);
                                    C24750yX.A0C(lowerCase);
                                    Object c1il = linkedHashMap.get(lowerCase);
                                    if (c1il == null) {
                                        c1il = new C1IL();
                                        linkedHashMap.put(lowerCase, c1il);
                                    }
                                    ((C1IL) c1il).A00.append(i2, true);
                                }
                            }
                            i++;
                        } while (i < length);
                    }
                    c1i9.A01 = linkedHashMap;
                }
            }
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase2);
        Map map = c1i9.A01;
        if (map == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C4J5 c1iq = (C1IL) map.get(lowerCase2);
        if (c1iq == null) {
            c1iq = new C1IQ();
        }
        return new C1IR(this, c1iq, c1e4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void A02(String str) {
        AnonymousClass469 anonymousClass469;
        C273418w c273418w;
        switch (str.hashCode()) {
            case -1762245464:
                if (str.equals("UiIdle")) {
                    anonymousClass469 = (AbstractC89874Hd) this.A0B.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case -1085510111:
                if (str.equals(ServerW3CShippingAddressConstants.DEFAULT)) {
                    c273418w = this.A09;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case -317045405:
                if (str.equals("Foreground")) {
                    c273418w = this.A0A;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case -57068941:
                if (str.equals("UrgentSingleThread")) {
                    c273418w = this.A0E;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case 661270862:
                if (str.equals("Background")) {
                    c273418w = this.A06;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case 1230580117:
                if (str.equals("DefaultIdle")) {
                    c273418w = this.A08;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case 1593244482:
                if (str.equals("ForNonUiThread")) {
                    c273418w = this.A0C;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
            case 1850902919:
                if (str.equals("ForUiThread")) {
                    c273418w = this.A0D;
                    anonymousClass469 = (AnonymousClass469) c273418w.A00.get();
                    this.A00 = anonymousClass469;
                    break;
                }
                break;
        }
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 0);
        this.A02 = str;
    }
}

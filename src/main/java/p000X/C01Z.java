package p000X;

import android.util.Log;
import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.01Z */
/* loaded from: classes.dex */
public final class C01Z {
    public static AbstractC24970zY A00;
    public static volatile boolean A01;

    public static synchronized AbstractC24970zY A01() {
        AbstractC24970zY c06k;
        c06k = A00;
        if (c06k == null) {
            c06k = A01 ? new AbstractC24970zY() { // from class: X.0zc
                public final C25000zb A00;

                public static C0zX A00(String str, String str2) {
                    C0zX c0zX = new C0zX();
                    c0zX.A00 = System.currentTimeMillis();
                    c0zX.A05 = str;
                    c0zX.A04 = str2;
                    return c0zX;
                }

                @Override // p000X.AbstractC24970zY
                public String A01() {
                    boolean zA1O;
                    ArrayList arrayListA0u;
                    String strLocaleSafe;
                    C25000zb c25000zb = this.A00;
                    synchronized (c25000zb) {
                        zA1O = AnonymousClass001.A1O(c25000zb.A01);
                    }
                    if (zA1O) {
                        return "";
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    synchronized (c25000zb) {
                        int i = c25000zb.A01;
                        arrayListA0u = AnonymousClass001.A0u(i);
                        for (int i2 = 0; i2 < i; i2++) {
                            C0zX[] c0zXArr = c25000zb.A03;
                            arrayListA0u.add(c0zXArr[(c25000zb.A02 + i2) % c0zXArr.length]);
                        }
                    }
                    Iterator it = arrayListA0u.iterator();
                    while (it.hasNext()) {
                        C0zX c0zX = (C0zX) it.next();
                        try {
                            Object obj = c0zX.A01;
                            if (obj == null) {
                                strLocaleSafe = c0zX.A04;
                            } else {
                                Object obj2 = c0zX.A02;
                                if (obj2 == null) {
                                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(c0zX.A04, obj);
                                } else {
                                    Object obj3 = c0zX.A03;
                                    strLocaleSafe = obj3 == null ? StringFormatUtil.formatStrLocaleSafe(c0zX.A04, obj, obj2) : StringFormatUtil.formatStrLocaleSafe(c0zX.A04, obj, obj2, obj3);
                                }
                            }
                            sbA0k.append(simpleDateFormat.format(new Date(c0zX.A00)));
                            sbA0k.append(": [");
                            sbA0k.append(c0zX.A05);
                            sbA0k.append("] ");
                            AnonymousClass001.A1I(sbA0k, strLocaleSafe);
                        } catch (RuntimeException e) {
                            sbA0k.append("Log format error: ");
                            sbA0k.append(e.getMessage());
                            sbA0k.append("; format string: ");
                            sbA0k.append(c0zX.A04);
                            Log.e("ProfiloInternalRecorder", e.getMessage(), e);
                        }
                    }
                    return sbA0k.toString();
                }

                @Override // p000X.AbstractC24970zY
                public void A02(Object obj, Object obj2, Object obj3, String str, String str2) {
                    C25000zb c25000zb = this.A00;
                    C0zX c0zXA00 = A00(str, str2);
                    c0zXA00.A01 = obj;
                    c0zXA00.A02 = obj2;
                    c0zXA00.A03 = obj3;
                    c25000zb.A00(c0zXA00);
                }

                @Override // p000X.AbstractC24970zY
                public void A03(Object obj, Object obj2, String str, String str2) {
                    C25000zb c25000zb = this.A00;
                    C0zX c0zXA00 = A00(str, str2);
                    c0zXA00.A01 = obj;
                    c0zXA00.A02 = obj2;
                    c25000zb.A00(c0zXA00);
                }

                @Override // p000X.AbstractC24970zY
                public void A04(Object obj, String str, String str2) {
                    C25000zb c25000zb = this.A00;
                    C0zX c0zXA00 = A00(str, str2);
                    c0zXA00.A01 = obj;
                    c25000zb.A00(c0zXA00);
                }

                @Override // p000X.AbstractC24970zY
                public void A05(String str, String str2) {
                    this.A00.A00(A00(str, str2));
                }

                {
                    C25000zb c25000zb = new C25000zb();
                    c25000zb.A01 = 0;
                    c25000zb.A02 = 0;
                    c25000zb.A00 = 0;
                    c25000zb.A03 = new C0zX[128];
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c25000zb;
                }
            } : new C06K();
            A00 = c06k;
        }
        return c06k;
    }

    @NeverInline
    public static synchronized void A02() {
        if (A00 != null) {
            throw AnonymousClass001.A0P("Enable is called after recorder initialization");
        }
        A01 = true;
    }

    public static boolean A03() {
        return A01;
    }

    public static AbstractC24970zY A00() {
        return A01();
    }
}

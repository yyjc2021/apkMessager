package com.facebook.secure.intentlogger;

import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0HY;
import p000X.C0Q4;
import p000X.C0Q5;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C46a;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class IntentLoggerMobileConfigListener implements C46a {
    public C0HY A02 = null;
    public C0HY A01 = null;
    public C0Q5 A00 = null;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener) */
    public static synchronized void A04(IntentLoggerMobileConfigListener intentLoggerMobileConfigListener) {
        C0Q5 c0q5;
        synchronized (intentLoggerMobileConfigListener) {
            intentLoggerMobileConfigListener.A02 = C0HY.A00(A03(), 2);
            intentLoggerMobileConfigListener.A01 = C0HY.A00(A01(), 3);
            try {
                JSONArray jSONArray = new JSONArray(A02());
                ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i) == null ? new JSONArray() : jSONArray.getJSONArray(i);
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(jSONArray2.length());
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONObject jSONObject = jSONArray2.getJSONObject(i2);
                        if (jSONObject != null && jSONObject.has("field_name")) {
                            String string = jSONObject.getString("field_name");
                            String string2 = jSONObject.has("regex") ? jSONObject.getString("regex") : null;
                            C0Q4 c0q4 = new C0Q4();
                            c0q4.A00 = string;
                            c0q4.A01 = string2 == null ? null : Pattern.compile(string2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0u2.add(c0q4);
                        }
                    }
                    arrayListA0u.add(arrayListA0u2);
                }
                c0q5 = new C0Q5();
                c0q5.A00 = arrayListA0u;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } catch (JSONException unused) {
                c0q5 = null;
            }
            intentLoggerMobileConfigListener.A00 = c0q5;
        }
    }

    public synchronized C0Q5 A05() {
        return this.A00;
    }

    public synchronized C0HY A06() {
        return this.A01;
    }

    public synchronized C0HY A07() {
        return this.A02;
    }

    public static final IntentLoggerMobileConfigListener A00() {
        return new IntentLoggerMobileConfigListener();
    }

    @Override // p000X.C46a
    public int Afn() {
        return 1792;
    }

    public static String A01() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873793180074194L);
    }

    public static String A02() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873793180205268L);
    }

    public static String A03() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873793180139731L);
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        InterfaceC90164Io interfaceC90164IoA07 = C1CO.A07();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA07;
        mobileConfigUnsafeContext.BGU(c1do, 36873793180139731L);
        mobileConfigUnsafeContext.BGU(c1do, 36873793180074194L);
        mobileConfigUnsafeContext.BGU(c1do, 36873793180205268L);
        A04(this);
    }
}

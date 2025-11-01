package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.13j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC259913j implements C12D {
    public C07750Cc A00;
    public final Context A01;
    public final C0NB A02;
    public final Integer A03;
    public final C0NH A04;
    public final C07870Cq A05;
    public volatile String A06;
    public volatile String A07;

    public abstract String A00();

    public abstract String A01();

    public abstract void A05(String str, String str2);

    public final boolean A06(String str) {
        if (str == null) {
            return true;
        }
        if (!str.startsWith("https://")) {
            str = AbstractC10760Rg.A0Z("https://", str);
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            Iterator it = A02().iterator();
            while (it.hasNext()) {
                if (C0C4.A08(uriA04, AnonymousClass001.A0h(it))) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public Set A02() {
        return Collections.unmodifiableSet(AnonymousClass001.A0y(new String[]{"facebook.com", "workplace.com", "pushnotifs.com", "instagram.com"}));
    }

    public void A03() {
        if (this.A00 == null) {
            C07750Cc c07750Cc = new C07750Cc(new InterfaceC09600Lq() { // from class: X.0D3
                @Override // p000X.InterfaceC09600Lq
                public ArrayList Aty() {
                    return new ArrayList(Collections.singletonList(new IntentFilter(this.A00.A00())));
                }

                @Override // p000X.InterfaceC09600Lq
                public void CO9(Context context, Intent intent, C0NL c0nl) {
                    String strA01;
                    Object[] objArr;
                    String str;
                    String stringExtra = intent.getStringExtra("extra_mqtt_endpoint");
                    String stringExtra2 = intent.getStringExtra("extra_analytics_endpoint");
                    String stringExtra3 = intent.getStringExtra("extra_fbns_endpoint");
                    String stringExtra4 = intent.getStringExtra("extra_fbns_analytics_endpoint");
                    AbstractC259913j abstractC259913j = this.A00;
                    C061604x c061604x = new C061604x();
                    c061604x.A01();
                    c061604x.A04("MQTT_CONFIG_CHANGE_DOMAIN");
                    if (!c061604x.A00().A04(context, intent, null)) {
                        strA01 = abstractC259913j.A01();
                        objArr = new Object[]{stringExtra, stringExtra2, stringExtra3, stringExtra4};
                        str = "ignore unauthorized sender %s, %s, %s, %s";
                    } else {
                        if (abstractC259913j.A06(stringExtra) && abstractC259913j.A06(stringExtra3)) {
                            Integer num = abstractC259913j.A03;
                            if (num == C0RG.A01 || num == C0RG.A0C) {
                                if (!TextUtils.isEmpty(stringExtra3)) {
                                    stringExtra = stringExtra3;
                                }
                                if (!TextUtils.isEmpty(stringExtra4)) {
                                    stringExtra2 = stringExtra4;
                                }
                            }
                            String str2 = abstractC259913j.A07;
                            if (str2 != null ? str2.equals(stringExtra) : stringExtra == null) {
                                String str3 = abstractC259913j.A06;
                                if (str3 == null) {
                                    if (stringExtra2 == null) {
                                        return;
                                    }
                                } else if (str3.equals(stringExtra2)) {
                                    return;
                                }
                            }
                            if (!TextUtils.isEmpty(stringExtra)) {
                                abstractC259913j.A07 = stringExtra;
                            }
                            if (!TextUtils.isEmpty(stringExtra2)) {
                                abstractC259913j.A06 = stringExtra2;
                            }
                            if (TextUtils.isEmpty(stringExtra) && TextUtils.isEmpty(stringExtra2)) {
                                return;
                            }
                            abstractC259913j.A05(stringExtra, stringExtra2);
                            abstractC259913j.A02.A05();
                            return;
                        }
                        strA01 = abstractC259913j.A01();
                        objArr = new Object[]{stringExtra, stringExtra2, stringExtra3, stringExtra4};
                        str = "ignore illegal target endpoint switch %s, %s, %s, %s";
                    }
                    C18960nH.A0O(strA01, str, objArr);
                }
            });
            this.A00 = c07750Cc;
            Context context = this.A01;
            IntentFilter intentFilter = (IntentFilter) ((C0L5) c07750Cc).A00.get(0);
            String packageName = context.getPackageName();
            C03Z.A01(c07750Cc, context, intentFilter, null, (packageName.contains("com.instagram.android") || packageName.contains("com.instagram.lite")) ? null : "com.facebook.permission.prod.FB_APP_COMMUNICATION", false);
        }
    }

    public void A04() {
        C07750Cc c07750Cc = this.A00;
        if (c07750Cc != null) {
            try {
                this.A01.unregisterReceiver(c07750Cc);
            } catch (IllegalArgumentException e) {
                C18960nH.A0R(A01(), e, "Failed to unregister broadcast receiver");
            }
            this.A00 = null;
        }
    }

    @Override // p000X.C12D
    public String AYt() {
        return this.A06;
    }

    @Override // p000X.C12D
    public Integer AxY() {
        return null;
    }

    @Override // p000X.C12D
    public Integer AxZ() {
        return null;
    }

    @Override // p000X.C12D
    public Integer Axa() {
        return null;
    }

    @Override // p000X.C12D
    public Integer Axb() {
        return null;
    }

    @Override // p000X.C12D
    public String B1B() {
        return this.A07;
    }

    @Override // p000X.C12D
    public Integer B5i() {
        return null;
    }

    public AbstractC259913j(Context context, C0NH c0nh, C07870Cq c07870Cq, C0NB c0nb, Integer num) {
        this.A01 = context;
        this.A02 = c0nb;
        this.A03 = num;
        this.A04 = c0nh;
        this.A05 = c07870Cq;
    }
}

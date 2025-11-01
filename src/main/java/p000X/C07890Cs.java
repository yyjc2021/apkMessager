package p000X;

import android.content.Intent;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Cs */
/* loaded from: classes.dex */
public final class C07890Cs {
    public final C071809s A00;
    public final C071809s A01;
    public final C071809s A02;
    public final C071809s A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final Map A07;
    public final Set A08;
    public final Set A09;
    public final Set A0A;
    public final C071809s A0B;
    public final Map A0C;

    public C07890Cs(C071809s c071809s, C071809s c071809s2, C071809s c071809s3, C071809s c071809s4, C071809s c071809s5, Map map, Map map2, Set set, Set set2, Set set3) {
        this.A06 = "com.facebook.services";
        this.A05 = "com.facebook.services.dev";
        this.A04 = "com.facebook.oxygen.services.fbns.PreloadedFbnsService";
        this.A09 = set2;
        this.A07 = map;
        this.A08 = set;
        this.A0C = map2;
        this.A0B = c071809s;
        this.A02 = c071809s5;
        this.A01 = c071809s4;
        this.A00 = c071809s2;
        this.A03 = c071809s3;
        this.A0A = set3;
    }

    public AnonymousClass116 A00(Intent intent, C0N9 c0n9) {
        Object obj = this.A0B.A00;
        if (obj == null) {
            throw AnonymousClass001.A0T("IntentConfigProvider not bound in Fbns Config Manager");
        }
        C0MV c0mv = (C0MV) ((C07830Cm) obj).A00.get(0);
        if (c0mv == null) {
            throw new NullPointerException();
        }
        c0mv.A01 = c0n9;
        c0mv.A00 = intent;
        return c0mv.A00();
    }

    public AnonymousClass116 A01(Intent intent, C0N9 c0n9) {
        Object obj = this.A0B.A00;
        if (obj == null) {
            throw AnonymousClass001.A0T("IntentConfigProvider not bound in Fbns Config Manager");
        }
        C0MV c0mv = (C0MV) ((C07830Cm) obj).A00.get(0);
        if (c0mv == null) {
            throw new NullPointerException();
        }
        c0mv.A01 = c0n9;
        c0mv.A00 = intent;
        return c0mv.A00();
    }

    public C07870Cq A02() {
        Object obj = this.A01.A00;
        if (obj != null) {
            return (C07870Cq) obj;
        }
        throw AnonymousClass001.A0T("mPreferencesManagerProvider not bound in Fbns Config Manager");
    }

    public C07890Cs() {
    }
}

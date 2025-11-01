package com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C182778iv;
import p000X.C182788iw;
import p000X.C18N;
import p000X.C18Q;
import p000X.C209309xK;
import p000X.C21j;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30379EKm;
import p000X.C50962Nh;
import p000X.C51012Nm;
import p000X.EnumC79923nS;

/* loaded from: classes5.dex */
public final class ReadOnlyFeatureLimitHintCardImplementation {
    public static final List A0D = AbstractC16250gj.A1H(C21j.A03, C21j.A04, C21j.A05);
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final ThreadSummary A0A;
    public final String A0B;
    public final C0K4 A0C;

    public ReadOnlyFeatureLimitHintCardImplementation(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str) {
        C18Q.A0W(context, fbUserSession, str);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0B = str;
        this.A0A = threadSummary;
        this.A06 = C273518x.A00(67605);
        this.A04 = C273518x.A00(66542);
        this.A07 = AbstractC165607oQ.A0Q();
        this.A05 = C273518x.A00(67536);
        this.A03 = C273318u.A00(67133);
        this.A08 = C273318u.A00(68342);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68548);
        this.A02 = C273318u.A00(68298);
        this.A0C = AnonymousClass016.A01(new C30379EKm(this, 24));
    }

    public static final List A00(ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation, EnumC79923nS enumC79923nS) {
        List list = (List) ((C50962Nh) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A09)).A00.getValue();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            C51012Nm c51012Nm = (C51012Nm) obj;
            if (A0D.contains(c51012Nm.A04) && c51012Nm.A05 == enumC79923nS && c51012Nm.A00 * 1000 >= ((C182788iw) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A04)).now()) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }

    public static final void A01(ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation, C51012Nm... c51012NmArr) {
        if (C18N.A1X(AbstractC165637oT.A0f(readOnlyFeatureLimitHintCardImplementation.A03), 36317461772972571L)) {
            C182778iv c182778iv = (C182778iv) readOnlyFeatureLimitHintCardImplementation.A0C.getValue();
            int length = c51012NmArr.length;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (C51012Nm c51012Nm : c51012NmArr) {
                arrayListA0u.add(Long.valueOf(c51012Nm.A01));
            }
            long[] jArrA19 = AbstractC12100Xa.A19(arrayListA0u);
            c182778iv.A00(Arrays.copyOf(jArrA19, jArrA19.length));
            ((C209309xK) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A08)).A01(readOnlyFeatureLimitHintCardImplementation.A00, (C51012Nm[]) Arrays.copyOf(c51012NmArr, length));
        }
    }

    public static final boolean A02(ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation, List list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C51012Nm) it.next()).A04 == C21j.A04) {
                return C18N.A1X(AbstractC165637oT.A0f(readOnlyFeatureLimitHintCardImplementation.A03), 36317461773038108L);
            }
        }
        return false;
    }

    public static final boolean A03(List list) {
        if (list.isEmpty()) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C51012Nm) it.next()).A04 != C21j.A03) {
                return false;
            }
        }
        return true;
    }
}

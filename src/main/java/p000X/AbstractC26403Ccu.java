package p000X;

import android.net.Uri;

/* renamed from: X.Ccu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26403Ccu {
    public static final Uri A00(Pi6 pi6, String str, long j) {
        Uri uriA0A = AbstractC22356AkH.A0A(AbstractC93734aB.A0G(AbstractC10760Rg.A0W("https://www.facebook.com/events/", j)).buildUpon().appendQueryParameter("event_ref_mechanism", pi6.toString()), "event_ref_surface", str);
        C24750yX.A0C(uriA0A);
        return uriA0A;
    }
}

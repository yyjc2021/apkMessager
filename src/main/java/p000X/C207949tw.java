package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.9tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C207949tw {
    public long A00;
    public long A01;
    public EnumC77263iL A02;
    public FbUserSession A03;
    public String A04;
    public boolean A05;

    public static final void A00(FOV fov, C207949tw c207949tw) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(596));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("user_id", Long.valueOf(c207949tw.A01));
            c62112rgA0A.A6X("other_user", Long.valueOf(c207949tw.A00));
            c62112rgA0A.A7f("thread_id", c207949tw.A04);
            AbstractC93734aB.A1K(c207949tw.A02, c62112rgA0A);
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(c207949tw.A05));
            c62112rgA0A.A5q(FO7.DISPLAYED_ON_INBOX_ENTRY, "entry_point");
            c62112rgA0A.A5q(fov, TraceFieldType.AdhocEventName);
            c62112rgA0A.Beo();
        }
    }
}

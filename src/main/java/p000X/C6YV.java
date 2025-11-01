package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6YV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YV {
    public final Context A00;
    public final View A01;
    public final EAJ A02;
    public final C93784aG A03 = (C93784aG) AbstractC272018e.A05(68401);
    public final C93834aM A04;
    public final FbUserSession A05;

    public C6YV(Context context, View view, FbUserSession fbUserSession, EAJ eaj) {
        this.A05 = fbUserSession;
        this.A00 = context;
        this.A02 = eaj;
        this.A01 = view;
        this.A04 = (C93834aM) AbstractC272018e.A07(context, 67082);
    }
}

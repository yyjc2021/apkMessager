package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.6Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130266Az {
    public final C273418w A00;
    public final C6B0 A01;
    public final List A02;
    public final Context A03;
    public final FbUserSession A04;

    public C130266Az(Context context, FbUserSession fbUserSession, ImmutableList immutableList, List list) {
        this.A04 = fbUserSession;
        this.A03 = context;
        this.A02 = list;
        this.A00 = C273318u.A01(context, 67172);
        this.A01 = new C6B0(immutableList);
    }
}

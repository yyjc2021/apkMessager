package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bump.plugins.bump.bumpmessagerowsupplier.BumpMessageRowSupplierImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.plugins.interfaceextensions.loadmorerows.MsysLoadMoreRowsImplementation;

/* renamed from: X.8YT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YT {
    public BumpMessageRowSupplierImplementation A00;
    public MsysLoadMoreRowsImplementation A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Context A08;
    public final FbUserSession A09;
    public final Message A0B;
    public final C181248fy A0D;
    public final C4H2 A0A = C1Y9.A02;
    public final C1YE A0C = C1YE.A01;

    public C8YT(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy) {
        this.A08 = context;
        this.A0B = message;
        this.A0D = c181248fy;
        this.A09 = fbUserSession;
    }
}

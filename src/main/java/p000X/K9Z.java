package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.java2js.JSExecutionScope;
import com.facebook.java2js.LocalJSRef;

/* loaded from: classes8.dex */
public final class K9Z implements InterfaceC44255Ktc {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41855Jqa A02;

    public K9Z(Context context, FbUserSession fbUserSession, C41855Jqa c41855Jqa) {
        this.A02 = c41855Jqa;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC44255Ktc
    public LocalJSRef BUc(JSExecutionScope jSExecutionScope, LocalJSRef[] localJSRefArr) {
        LocalJSRef localJSRef = new LocalJSRef(-4222124650659839L);
        if (localJSRefArr.length != 0) {
            String strAsString = localJSRefArr[0].escape(jSExecutionScope).asString();
            C41855Jqa.A01(this.A01, this.A02, "info", strAsString);
        }
        return localJSRef;
    }
}

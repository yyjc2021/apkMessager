package p000X;

import com.facebook.java2js.JSExecutionScope;
import com.facebook.java2js.LocalJSRef;

/* loaded from: classes8.dex */
public final class K9Y implements InterfaceC44255Ktc {
    public final /* synthetic */ C41855Jqa A00;

    public K9Y(C41855Jqa c41855Jqa) {
        this.A00 = c41855Jqa;
    }

    @Override // p000X.InterfaceC44255Ktc
    public LocalJSRef BUc(JSExecutionScope jSExecutionScope, LocalJSRef[] localJSRefArr) {
        String strAsString;
        LocalJSRef localJSRef = new LocalJSRef(-4222124650659839L);
        if (localJSRefArr.length != 0 && (strAsString = localJSRefArr[0].escape(jSExecutionScope).asString()) != null) {
            this.A00.A04.add(strAsString);
        }
        return localJSRef;
    }
}

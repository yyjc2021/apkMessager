package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.push.fbns.ipc.FbnsAIDLRequest;
import com.facebook.push.fbns.ipc.FbnsAIDLResult;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Nhu */
/* loaded from: classes9.dex */
public final class C49170Nhu implements InterfaceC876346d {
    public final C0Q9 A00;
    public final Context A01;
    public final C0G3 A02;

    public C49170Nhu() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A02 = (C0G3) C272118f.A01(13);
        this.A00 = new C0Q9(contextA0D);
    }

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        MMV lvo;
        C24750yX.A0I(fbUserSession, file);
        if (!this.A02.A04(fbUserSession)) {
            return new LVO("FBNSLite is not enabled (neither separate process nor preloaded)");
        }
        FileWriter fileWriter = new FileWriter(file, false);
        try {
            Bundle bundle = Bundle.EMPTY;
            int i = C0QB.GET_FLYTRAP_REPORT.mOperationType;
            FbnsAIDLRequest fbnsAIDLRequest = new FbnsAIDLRequest(bundle);
            fbnsAIDLRequest.A00 = i;
            C0Q9 c0q9 = this.A00;
            Future futureSubmit = c0q9.A05.submit(new C0QD(fbnsAIDLRequest, c0q9));
            C24750yX.A0C(futureSubmit);
            Bundle bundle2 = ((FbnsAIDLResult) futureSubmit.get(3L, TimeUnit.SECONDS)).A00;
            if (bundle2 == null) {
                bundle2 = Bundle.EMPTY;
                C24750yX.A0D(bundle);
            }
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("flytrap");
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                lvo = new LVO("GET_FLYTRAP_REPORT returned null or empty lines");
            } else {
                Iterator itA0z = C18N.A0z(stringArrayList);
                while (itA0z.hasNext()) {
                    fileWriter.write(AbstractC10760Rg.A0M(AnonymousClass001.A0h(itA0z), '\n'));
                }
                lvo = LVP.A00;
            }
            fileWriter.close();
            return lvo;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "fbnslite.txt";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "FbnsLite";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}

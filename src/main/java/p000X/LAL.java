package p000X;

import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.graphqlrealtimeservice.interfaces.StreamStatus;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.tigon.TigonErrorException;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LAL implements GraphQLRealtimeService.RealtimeDataCallbacks {
    public final LAM A00;

    public LAL(C118805ie c118805ie) {
        this.A00 = new LAM(c118805ie);
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onError(TigonErrorException tigonErrorException, Summary summary) {
        this.A00.onError(tigonErrorException);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0013  */
    @Override // com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService.RealtimeDataCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStatusChange(StreamStatus streamStatus, Summary summary) {
        C44884LAb c44884LAb;
        boolean zEquals;
        LAM lam = this.A00;
        String str = streamStatus.code;
        switch (str.hashCode()) {
            case -1928775461:
                if (!str.equals("RESUMPTION_IS_FULLY_RESUMABLE")) {
                    c44884LAb = new C44884LAb("STREAM_CONNECTED");
                    break;
                } else {
                    c44884LAb = new C44884LAb("RESUMPTION_IS_FULLY_RESUMABLE");
                    break;
                }
            case 562258457:
                zEquals = str.equals("STREAM_RETRYING");
                if (!zEquals) {
                    c44884LAb = new C44884LAb("STREAM_CLOSED");
                    break;
                }
                break;
            case 1474717775:
                if (str.equals("RESUMPTION_IS_NOT_FULLY_RESUMABLE")) {
                    c44884LAb = new C44884LAb("RESUMPTION_IS_NOT_FULLY_RESUMABLE");
                    break;
                }
                break;
            case 1610981131:
                zEquals = str.equals("STREAM_CLOSED");
                if (!zEquals) {
                }
                break;
            case 2132205673:
                if (str.equals("STREAM_ERROR")) {
                    c44884LAb = new C44884LAb("STREAM_ERROR");
                    break;
                }
                break;
        }
        C118805ie c118805ie = lam.A00;
        c118805ie.A00 = c44884LAb;
        Set set = c118805ie.A03;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC50458OTo) it.next()).CWO(c44884LAb);
            }
        }
    }

    @Override // com.facebook.graphservice.interfaces.GraphQLService.DataCallbacks
    public void onUpdate(Tree tree, Summary summary) {
        this.A00.onUpdate(tree, summary);
    }
}

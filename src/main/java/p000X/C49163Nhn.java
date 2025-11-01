package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Nhn */
/* loaded from: classes9.dex */
public final class C49163Nhn implements InterfaceC876346d {
    public final C273418w A00 = C273518x.A00(131880);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C24750yX.A0G(file, 1);
        N2B n2b = (N2B) C273418w.A0D(this.A00);
        StringBuilder sb = n2b.A02;
        sb.setLength(0);
        Map mapSnapshot = n2b.A00.snapshot();
        Iterator itA0v = C18O.A0v(mapSnapshot);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            Map map = (Map) mapSnapshot.get(strA0h);
            sb.append("===============VideoId ");
            sb.append(strA0h);
            sb.append("===============\n");
            if (map != null) {
                Iterator itA0v2 = C18O.A0v(map);
                while (itA0v2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(itA0v2);
                    String strA0c = AnonymousClass001.A0c(strA0h2, map);
                    if (strA0c != null && strA0c.length() != 0) {
                        AbstractC44811L6q.A1S(sb, strA0h2);
                        sb.append(strA0c);
                        sb.append("\n");
                    }
                }
            }
        }
        AnonymousClass001.A1H(sb, n2b.A01);
        String strA03 = C24750yX.A03(sb);
        if (strA03.length() == 0) {
            return new LVO("No video player data available");
        }
        Writer outputStreamWriter = new OutputStreamWriter(AbstractC44810L6p.A0b(file), AnonymousClass062.A05);
        if (!(outputStreamWriter instanceof BufferedWriter)) {
            outputStreamWriter = new BufferedWriter(outputStreamWriter, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        }
        PrintWriter printWriter = new PrintWriter(outputStreamWriter);
        try {
            printWriter.println(strA03);
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "video_player_tracker.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "VideoPlayerTracker";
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

package p000X;

import android.text.format.Time;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.GcO */
/* loaded from: classes7.dex */
public final class C34612GcO implements InterfaceC876346d {
    public final C96554fg A00 = (C96554fg) C272118f.A01(49571);

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GDR gdrA00 = GDR.A00(FLP.MESSAGES_QUEUE_TYPE, (String) AbstractC93744aC.A0b(66270));
        C32972FgO c32972FgO = (C32972FgO) C1C7.A04(fbUserSession, 100364);
        GE5 ge5 = (GE5) C1C7.A04(fbUserSession, 100363);
        HashMap map = new HashMap(3);
        map.put("sequence_id", String.valueOf(c32972FgO.A00()));
        map.put("sync_token", ge5.A01(AbstractC101554oX.A08));
        C96554fg c96554fg = this.A00;
        map.put("SyncConnectionStateManager.isConnectedAndUpToDate", String.valueOf(c96554fg.A03(gdrA00)));
        map.put("SyncConnectionStateManager.isQueueTemporarilyUnavailable", String.valueOf(c96554fg.A04(gdrA00)));
        GE5 ge52 = (GE5) C1C7.A04(fbUserSession, 100363);
        C4GG it = EnumC28011By.A02.iterator();
        while (it.hasNext()) {
            EnumC28011By enumC28011By = (EnumC28011By) it.next();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("thread_client_time_ms.%s", enumC28011By);
            long jA00 = ge52.A00(AbstractC101554oX.A01(enumC28011By));
            String str = "n/a";
            if (jA00 > 0) {
                Time time = new Time();
                time.set(jA00);
                if (time.format3339(false) != null) {
                    str = time.format3339(false);
                }
            }
            map.put(strLocaleSafe, str);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0t = C18O.A0t(map);
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            sbA0k.append(strA0h);
            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA0k.append(AbstractC93734aB.A17(strA0h, map));
            sbA0k.append("\n");
        }
        String string = sbA0k.toString();
        if (string == null || string.isEmpty()) {
            return new LVO("No messages sync debug data available");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            printWriter.write(string);
            printWriter.close();
            return LVP.A00;
        } catch (Throwable th) {
            try {
                printWriter.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "messages_sync.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return ECG.A1a(C1CO.A08(), 36310581235352205L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "MessagesSync";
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

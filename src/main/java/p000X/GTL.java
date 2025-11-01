package p000X;

import android.content.DialogInterface;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GTL implements DialogInterface.OnCancelListener {
    public final /* synthetic */ EnumC52332Tp A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C34384GKz A03;
    public final /* synthetic */ Integer A04;

    public GTL(EnumC52332Tp enumC52332Tp, FbUserSession fbUserSession, ThreadKey threadKey, C34384GKz c34384GKz, Integer num) {
        this.A03 = c34384GKz;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A00 = enumC52332Tp;
        this.A04 = num;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C34384GKz c34384GKz = this.A03;
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        EnumC52332Tp enumC52332Tp = this.A00;
        Integer num = this.A04;
        String str = c34384GKz.A03;
        long j = threadKey.A04;
        if (C2TH.A03(enumC52332Tp, threadKey, num)) {
            String str2 = "thread_details";
            switch (str.hashCode()) {
                case -855114483:
                    if (!str.equals(str2)) {
                    }
                    C273418w.A0G(c34384GKz.A02);
                    C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 190, 2, MinidumpReader.MODULE_FULL_SIZE, 51, C30185ECc.A00(str2));
                    break;
                case -348845384:
                    if (!str.equals("thread_settings")) {
                    }
                    C273418w.A0G(c34384GKz.A02);
                    C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 190, 2, MinidumpReader.MODULE_FULL_SIZE, 51, C30185ECc.A00(str2));
                    break;
                case 1930819188:
                    if (str.equals("thread_menu")) {
                        C273418w.A0G(c34384GKz.A02);
                        str2 = "long_press_menu";
                        C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 190, 2, MinidumpReader.MODULE_FULL_SIZE, 51, C30185ECc.A00(str2));
                        break;
                    }
                    break;
                case 1931090874:
                    str2 = "thread_view";
                    if (!str.equals(str2)) {
                    }
                    C273418w.A0G(c34384GKz.A02);
                    C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 190, 2, MinidumpReader.MODULE_FULL_SIZE, 51, C30185ECc.A00(str2));
                    break;
            }
        }
    }
}

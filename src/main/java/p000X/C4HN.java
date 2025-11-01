package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;

/* renamed from: X.4HN */
/* loaded from: classes3.dex */
public interface C4HN {
    public static final C92584Uz A00 = C92584Uz.A00;

    DialogInterfaceC37358Hog ALz(Context context, EnumC28011By enumC28011By, ThreadKey threadKey, HNM hnm, int i);

    MuteNotificationsDialogFragment AM0(ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu);

    MuteNotificationsDialogFragment AM1(EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu, MigColorScheme migColorScheme, String str, String str2, String str3);

    boolean Bkv(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu, Integer num);

    void DGh();

    void DGi(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, String str, String str2);
}

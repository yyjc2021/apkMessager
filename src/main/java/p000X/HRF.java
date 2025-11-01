package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public interface HRF {
    void ABD(MessagingNotification messagingNotification);

    void AFK(String str);

    void AFV();

    void AFZ(String str);

    void AFe();

    void AFf(ImmutableList immutableList);

    void AFh(List list);

    void AFj(EnumC83273tb enumC83273tb);

    void AFm();

    void AFv();

    void AFx(ThreadKey threadKey);

    void AFy(FbUserSession fbUserSession, ThreadKey threadKey, String str);

    void Blc(FbUserSession fbUserSession, MessagingNotification messagingNotification);

    String getName();
}

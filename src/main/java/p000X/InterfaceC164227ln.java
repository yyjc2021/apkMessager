package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC164227ln {
    void Bd5(Context context, FbUserSession fbUserSession, BSV bsv, ThreadKey threadKey, CKZ ckz, PromptParams promptParams, String str, Function1 function1, boolean z);

    void BdI(Context context, FbUserSession fbUserSession, ThreadKey threadKey, CKZ ckz, String str, Function1 function1);

    void BdJ(Context context, FbUserSession fbUserSession, BSV bsv, ThreadKey threadKey, CKZ ckz, String str, Function1 function1);
}

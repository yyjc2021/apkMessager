package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.7tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC167847tG {
    public static final Map A00 = new LinkedHashMap();

    public static final void A00(FbUserSession fbUserSession, C146096ru c146096ru, ThreadKey threadKey, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C130886Ds c130886Ds) {
        String str = c130886Ds != null ? c130886Ds.A02 : null;
        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) ((InterfaceC77103i2) C272118f.A01(66287)), str);
        if (c130886Ds != null && c130886Ds.A00 != null && basicEmojiA03 != null && c146096ru.A09.get()) {
            c146096ru.A03(new AJ1(fbUserSession, c146096ru, basicEmojiA03, c137236bs), str);
        } else {
            A00.remove(threadKey);
            interfaceC1518978u.Cvj(new C1509870t(null, null, null));
        }
    }
}

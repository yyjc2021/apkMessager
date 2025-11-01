package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;

/* renamed from: X.9jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202709jS {
    public static final void A00(C0X0 c0x0, ThreadKey threadKey, C70z c70z, String str) {
        C24750yX.A0I(c0x0, str);
        if (c0x0.A0a("WriteWithAiDialogFragment") == null) {
            WriteWithAiDialogFragment writeWithAiDialogFragment = new WriteWithAiDialogFragment();
            writeWithAiDialogFragment.setArguments(AbstractC071909t.A00(C18N.A17("WriteWithAiDialogFragment.arg_original_text", str), C18N.A17("WriteWithAiDialogFragment.arg_entry_point", c70z), C18N.A17(AbstractC22351AkC.A00(123), threadKey), C18N.A17("WriteWithAiDialogFragment.arg_send_to_user", null)));
            if (C0A8.A01(c0x0)) {
                writeWithAiDialogFragment.A0x(c0x0, "WriteWithAiDialogFragment");
            }
        }
    }
}

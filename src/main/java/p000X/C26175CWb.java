package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.contextmenu.WriteWithAiContextMenuFragment;

/* renamed from: X.CWb */
/* loaded from: classes6.dex */
public final class C26175CWb {
    public Context A00;
    public C273418w A01;

    public final void A00(C0X0 c0x0, ThreadKey threadKey, C70z c70z, Integer num, String str, int i) {
        AbstractC93754aD.A1L(c0x0, c70z);
        if (C0A8.A01(c0x0) && c0x0.A0a("WriteWithAiContextMenuFragment_tag") == null) {
            WriteWithAiContextMenuFragment writeWithAiContextMenuFragment = new WriteWithAiContextMenuFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("WriteWithAiDialogFragment.arg_response_id", str);
            bundleA0G.putParcelable("WriteWithAiDialogFragment.arg_thread_key", threadKey);
            bundleA0G.putSerializable(AbstractC165597oP.A00(73), c70z);
            writeWithAiContextMenuFragment.setArguments(bundleA0G);
            writeWithAiContextMenuFragment.A1V(c0x0, num, "WriteWithAiContextMenuFragment_tag", i);
        }
    }
}

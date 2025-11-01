package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.memories.model.MemoryPresendMessageModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.CdZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26442CdZ {
    public static final void A00(InterfaceC875145m interfaceC875145m, String str, long j, long j2) {
        C24750yX.A0G(str, 1);
        MemoryPresendMessageModel memoryPresendMessageModel = new MemoryPresendMessageModel();
        memoryPresendMessageModel.A01 = str;
        memoryPresendMessageModel.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MemoryPresendViewerFragment memoryPresendViewerFragment = new MemoryPresendViewerFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_memory_message_model", new OpaqueParcelable(memoryPresendMessageModel));
        bundleA0G.putLong("arg_memory_entrypoint", j2);
        memoryPresendViewerFragment.setArguments(bundleA0G);
        if (interfaceC875145m.Baj()) {
            interfaceC875145m.DA5(memoryPresendViewerFragment, "memory_pre_send_viewer_fragment");
        }
    }
}

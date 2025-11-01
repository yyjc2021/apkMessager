package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.DQr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28219DQr implements InterfaceC50463OTx {
    public final /* synthetic */ C23338B4i A00;
    public final /* synthetic */ Capabilities A01;

    public C28219DQr(C23338B4i c23338B4i, Capabilities capabilities) {
        this.A00 = c23338B4i;
        this.A01 = capabilities;
    }

    @Override // p000X.InterfaceC50463OTx
    public ImmutableList Az2() {
        String str;
        C23338B4i c23338B4i = this.A00;
        FbUserSession fbUserSession = c23338B4i.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext = c23338B4i.requireContext();
            Capabilities capabilities = this.A01;
            ThreadKey threadKey = c23338B4i.A0C;
            if (threadKey != null) {
                ArrayList arrayListA00 = ((TEU) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistactionitem_MemberListActionItemInterfaceSpec", "All", new Object[]{fbUserSession, contextRequireContext, capabilities, threadKey, c23338B4i.getParentFragmentManager(), c23338B4i.A0D})).A00();
                ImmutableList immutableListCopyOf = !arrayListA00.isEmpty() ? ImmutableList.copyOf((Collection) arrayListA00) : ImmutableList.m410of();
                C24750yX.A0E(immutableListCopyOf);
                return immutableListCopyOf;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

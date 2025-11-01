package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;

/* renamed from: X.FpM */
/* loaded from: classes7.dex */
public abstract class AbstractC33421FpM {
    public static final BlockMemberFragment A00(ThreadKey threadKey, FNA fna) {
        C24750yX.A0G(threadKey, 0);
        BlockMemberFragment blockMemberFragment = new BlockMemberFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("group_thread_key", threadKey);
        blockMemberFragment.setArguments(bundleA0G);
        bundleA0G.putString("select_user_action", "BLOCK_ONLY");
        bundleA0G.putString("entrypoint", fna.name());
        bundleA0G.putParcelable("block_member_data_override", EnumC0183xc6a3c454.A03);
        return blockMemberFragment;
    }
}

package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.blocking.AskToUnblockDialogFragment;
import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

@Deprecated
/* renamed from: X.6bI */
/* loaded from: classes4.dex */
public final class C136906bI implements CallerContextable {
    public static final String __redex_internal_original_name = "BlockingUtils";
    public InterfaceC76673fl A00;
    public final Context A01 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 67775);

    public C136906bI(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static boolean A00(C0X0 c0x0, InterfaceC36272HLy interfaceC36272HLy, User user) {
        if (user == null || user.A02() != C2MA.BLOCKED_ON_MESSENGER) {
            return false;
        }
        GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = new GroupCreateAskToUnblockDialog();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("blockee", user);
        groupCreateAskToUnblockDialog.setArguments(bundleA0G);
        groupCreateAskToUnblockDialog.A02 = interfaceC36272HLy;
        groupCreateAskToUnblockDialog.A0x(c0x0, "groupCreateAskToUnblockDialog");
        return true;
    }

    public boolean A01(C0X0 c0x0, ThreadKey threadKey, ThreadSummary threadSummary, User user) {
        boolean z;
        if (threadKey != null && !threadKey.A1L() && !threadKey.A1P() && !threadKey.A18() && user != null) {
            if (user.A02() == C2MA.BLOCKED_ON_MESSENGER) {
                Name name = user.A0a;
                String strA00 = name.A00();
                C2N6.A07(strA00, "displayNameOrFullName");
                String strA03 = name.A03();
                C2N6.A07(strA03, "shortDisplayName");
                UserKey userKey = user.A0n;
                C2N6.A07(userKey, "userKey");
                BlockUnblockParams blockUnblockParams = new BlockUnblockParams(userKey, strA00, strA03);
                AskToUnblockDialogFragment askToUnblockDialogFragment = new AskToUnblockDialogFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("params", blockUnblockParams);
                askToUnblockDialogFragment.setArguments(bundleA0G);
                askToUnblockDialogFragment.A0x(c0x0, "askToUnblockDialog");
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (((C182648ig) this.A02.get()).A01(threadSummary, user)) {
                    boolean zA0F = user.A0F();
                    Context context = this.A01;
                    Resources resources = context.getResources();
                    String string = zA0F ? resources.getString(2132019319) : AbstractC93744aC.A0l(resources, user.A0a.displayName, 2132019311);
                    C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(context, 49309);
                    GD1 gd1A00 = GRP.A00(context);
                    gd1A00.A04 = string;
                    c125865w9.A02(new GRP(gd1A00));
                }
            }
            return true;
        }
        return false;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import kotlin.enums.EnumEntries;

/* renamed from: X.25U */
/* loaded from: classes2.dex */
public final class C25U {
    public ThreadKey A00;
    public Integer A01;
    public String A02;
    public final C25V A03;

    public C25U() {
        EnumEntries enumEntries = EnumC34711eb.A00;
        this.A02 = AbstractC10760Rg.A0Z("tab_", "INBOX");
        C25V c25v = (C25V) C272118f.A01(68120);
        String str = this.A02;
        C24750yX.A0G(str, 0);
        c25v.A00 = str;
        this.A03 = c25v;
    }

    public void A00(FbUserSession fbUserSession, ThreadKey threadKey, Boolean bool, Boolean bool2) {
        this.A00 = threadKey;
        A01(fbUserSession, AbstractC140986ic.A00(threadKey, bool, bool2, null));
    }

    public void A01(FbUserSession fbUserSession, String str) {
        C25V c25v = this.A03;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        Integer num = this.A01;
        if (num != null) {
            builder.put("badge_count", Integer.toString(num.intValue()));
        }
        ThreadKey threadKey = this.A00;
        if (threadKey != null) {
            builder.put("thread_key", threadKey.toString());
            if (this.A00.A1I()) {
                builder.put("is_subthread", ConstantsKt.CAMERA_ID_BACK);
            }
        }
        this.A01 = null;
        this.A00 = null;
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str, 1);
        c25v.A02.A06(fbUserSession, c25v.A00, str, immutableMapBuild);
        c25v.A00 = str;
    }
}

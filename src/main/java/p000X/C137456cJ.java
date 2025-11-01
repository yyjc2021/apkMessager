package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.6cJ */
/* loaded from: classes4.dex */
public final class C137456cJ {
    public long A00;
    public C137466cK A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C137506cO A0B;
    public final Map A0C;
    public final C137476cL A0D;

    public C137456cJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A00 = -1L;
        this.A0C = new WeakHashMap();
        this.A01 = C137466cK.A02;
        this.A0A = C273318u.A00(67880);
        C137476cL c137476cL = new C137476cL(this);
        this.A0D = c137476cL;
        this.A0B = new C137506cO((C137486cM) C1Y5.A00("com_facebook_messaging_composer_quickreply_plugins_interfaces_quickreplydataloader_QuickReplyDataLoaderInterfaceSpec", "Core", new Object[]{FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, fbUserSession, c137476cL}));
    }

    public static final void A00(C137456cJ c137456cJ) {
        if (c137456cJ.A00 != -1) {
            c137456cJ.A01 = C137466cK.A02;
            c137456cJ.A00 = -1L;
            c137456cJ.A05 = null;
            c137456cJ.A07 = false;
            c137456cJ.A02 = "";
            c137456cJ.A03 = "";
            c137456cJ.A04 = "";
            Iterator itA0u = C18O.A0u(c137456cJ.A0C);
            while (itA0u.hasNext()) {
                ((C137516cP) itA0u.next()).A01.A02();
            }
        }
    }

    public final C137466cK A01(ThreadKey threadKey) {
        ThreadKey threadKey2 = this.A01.A01;
        return (threadKey2 == null || !threadKey2.equals(threadKey)) ? C137466cK.A02 : this.A01;
    }

    public final boolean A02(C8Y2 c8y2, ThreadKey threadKey) {
        if (A03(threadKey)) {
            ImmutableList immutableList = this.A01.A00;
            if (immutableList == null) {
                throw AnonymousClass001.A0O();
            }
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (((QuickReplyItem) it.next()).A02 == c8y2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean A03(ThreadKey threadKey) {
        ImmutableList immutableList;
        ImmutableList immutableList2;
        ThreadKey threadKey2 = this.A01.A01;
        return (threadKey2 == null || !threadKey2.equals(threadKey) || (immutableList = this.A01.A00) == null || Boolean.valueOf(immutableList.isEmpty()) == null || ((immutableList2 = this.A01.A00) != null && immutableList2.isEmpty())) ? false : true;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.message.multiselect.event.DeleteBulkDeleteMessageEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.DYv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28384DYv implements InterfaceC164527mK {
    public FbUserSession A00;
    public ThreadKey A01;
    public String A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(DeleteBulkDeleteMessageEvent.class);
        this.A03 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotSurveyPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DeleteBulkDeleteMessageEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            DeleteBulkDeleteMessageEvent deleteBulkDeleteMessageEvent = (DeleteBulkDeleteMessageEvent) composerEvent;
            FbUserSession fbUserSession = this.A00;
            ThreadKey threadKey = this.A01;
            String str = this.A02;
            C24750yX.A0G(c137236bs, 0);
            AbstractC22363AkO.A1U(deleteBulkDeleteMessageEvent, fbUserSession, threadKey, str);
            List list = deleteBulkDeleteMessageEvent.A00;
            if (list.isEmpty()) {
                return;
            }
            if (((C34781ei) C272118f.A01(67762)).A1T(C18O.A0g(threadKey))) {
                HashMap mapA0w = AnonymousClass001.A0w();
                EnumC28021Bz enumC28021BzValueOf = EnumC28021Bz.A1r;
                try {
                    enumC28021BzValueOf = EnumC28021Bz.valueOf(str);
                } catch (IllegalArgumentException unused) {
                }
                mapA0w.put("entrypoint", AbstractC165617oR.A0r(AbstractC70593Md.A00(enumC28021BzValueOf).mValue));
                mapA0w.put("deletion_delta_time", String.valueOf(((C0Js) C272118f.A01(65750)).now() - ((AbstractC187088rA) ((InterfaceC164647mX) list.get(0))).A02));
                GJZ.A00.A00(c137236bs.A00, "1184598343152501", mapA0w);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}

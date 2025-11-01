package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Cv5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27437Cv5 {
    public final /* synthetic */ C23337B4h A00;

    public C27437Cv5(C23337B4h c23337B4h) {
        this.A00 = c23337B4h;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        String str;
        C23337B4h c23337B4h = this.A00;
        int i = C23337B4h.A0i;
        LithoView lithoView = c23337B4h.A02;
        if (lithoView != null) {
            lithoView.clearFocus();
            str = "contentViewManager";
            if (C23337B4h.A0A(c23337B4h) || C23337B4h.A09(c23337B4h)) {
                C27387Cu9 c27387Cu9 = C23350B4w.A0H;
                if (c23337B4h.A00 != null) {
                    InterfaceC875145m interfaceC875145m = c23337B4h.A01;
                    if (interfaceC875145m != null) {
                        c23337B4h.requireContext();
                        String str2 = c23337B4h.A0B;
                        c27387Cu9.A00(interfaceC875145m, CJM.A02, c23337B4h.A09, str2);
                        return;
                    }
                }
                C24750yX.A0O("fbUserSession");
            } else {
                String str3 = c23337B4h.A0E;
                if (str3 == null) {
                    str = "channelEditingVersion";
                } else {
                    if (!str3.equals("EDIT")) {
                        return;
                    }
                    ThreadSummary threadSummary = c23337B4h.A06;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (C2TH.A08(threadSummary)) {
                        C273418w.A0G(c23337B4h.A0e);
                        FbUserSession fbUserSession = c23337B4h.A00;
                        if (fbUserSession != null) {
                            C30185ECc.A05(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), 86, 4, 5);
                            Cu8 cu8 = C23335B4f.A0L;
                            if (c23337B4h.A00 != null) {
                                InterfaceC875145m interfaceC875145m2 = c23337B4h.A01;
                                if (interfaceC875145m2 != null) {
                                    c23337B4h.requireContext();
                                    cu8.A00(interfaceC875145m2, AbstractC22352AkD.A0b(threadSummary), c23337B4h.A0K);
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    } else {
                        Cu8 cu82 = C23335B4f.A0L;
                        if (c23337B4h.A00 != null) {
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        str = "lithoView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

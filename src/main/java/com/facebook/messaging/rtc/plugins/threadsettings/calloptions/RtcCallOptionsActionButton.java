package com.facebook.messaging.rtc.plugins.threadsettings.calloptions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC18180ln;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33530Fr9;
import p000X.AnonymousClass463;
import p000X.C125125um;
import p000X.C18O;
import p000X.C209469xc;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2M9;
import p000X.C34209GCn;
import p000X.C9UY;
import p000X.EnumC34141dR;
import p000X.GJU;
import p000X.ViewOnClickListenerC34480GaA;

/* loaded from: classes7.dex */
public final class RtcCallOptionsActionButton {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public User A06;
    public Capabilities A07;

    public final C209469xc A00() {
        boolean zA01 = AbstractC33530Fr9.A00.A01(this.A00, this.A01, this.A04, this.A05, this.A07, true);
        return new C209469xc(null, new ViewOnClickListenerC34480GaA(1, this, zA01), zA01 ? EnumC34141dR.A0i : EnumC34141dR.A2h, 2132034383, 2132034384, true, false, false);
    }

    public final void A01(boolean z) {
        String str;
        Long lA0g;
        String str2;
        Long lA0g2;
        ThreadSummary threadSummary;
        C2M9 c2m9 = this.A04.A06;
        if (c2m9 != null) {
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal == 0) {
                User user = this.A06;
                if (user == null || (str = user.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) {
                    return;
                }
                long jLongValue = lA0g.longValue();
                FbUserSession fbUserSession = this.A01;
                ((AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124)).A0F(this.A00, fbUserSession, new C9UY(this.A04, null, C18O.A0e(), z ? "thread_settings_menu_video" : "thread_settings_menu", null, "thread_details_header", null, jLongValue, z, true, false, false));
                return;
            }
            if (iOrdinal == 1) {
                ThreadSummary threadSummary2 = this.A05;
                if (threadSummary2 != null) {
                    ((C34209GCn) C273418w.A0D(this.A03)).A01(this.A00, this.A01, this.A04, threadSummary2, null, z ? "mulitway_call_thread_settings_menu_video" : "multiway_call_thread_settings_menu", null, z);
                    return;
                }
                return;
            }
            if (iOrdinal == 12) {
                User user2 = this.A06;
                if (user2 == null || (str2 = user2.A17) == null || (lA0g2 = AbstractC18180ln.A0g(str2)) == null) {
                    return;
                }
                ((C125125um) C273418w.A0D(this.A02)).A05(this.A00, this.A01, this.A04, z ? "sc_thread_settings_menu_button_video" : "sc_thread_settings_menu_button", lA0g2.longValue(), z);
                return;
            }
            if (iOrdinal != 13 || (threadSummary = this.A05) == null) {
                return;
            }
            C125125um c125125um = (C125125um) C273418w.A0D(this.A02);
            Context context = this.A00;
            FbUserSession fbUserSession2 = this.A01;
            ThreadKey threadKey = this.A04;
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            c125125um.A04(context, fbUserSession2, threadKey, GJU.A00(immutableList), z ? "sc_thread_settings_menu_button_video" : "sc_thread_settings_menu_button", false, z);
        }
    }
}

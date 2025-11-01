package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GaU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34496GaU implements View.OnClickListener {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final ThreadSummary A06;
    public final HRZ A07;
    public final User A08;
    public final C5TV A09;

    public ViewOnClickListenerC34496GaU(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, User user) {
        C18Q.A0W(context, fbUserSession, threadKey);
        C24750yX.A0G(hrz, 6);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A06 = threadSummary;
        this.A08 = user;
        this.A07 = hrz;
        this.A02 = C273318u.A00(66084);
        this.A03 = C273318u.A00(66873);
        this.A09 = (C5TV) C1C7.A05(fbUserSession, 49281);
        this.A04 = ECG.A0H();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        Long lA0g;
        String str2;
        Long lA0g2;
        ThreadSummary threadSummary;
        int iA05 = C0DX.A05(-550184869);
        C5TV c5tv = this.A09;
        if (c5tv.A0P() && ECH.A0R(this.A04).A0G(this.A01)) {
            c5tv.A04();
        }
        ThreadKey threadKey = this.A05;
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal == 0) {
                User user = this.A08;
                if (user != null && (str = user.A17) != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
                    long jLongValue = lA0g.longValue();
                    FbUserSession fbUserSession = this.A01;
                    AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124);
                    this.A07.BhK(fbUserSession, FND.A0d);
                    anonymousClass463.A0F(this.A00, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), AbstractC165597oP.A00(754), null, "thread_details_header", null, jLongValue, true, true, false, false));
                }
            } else if (iOrdinal == 1) {
                ThreadSummary threadSummary2 = this.A06;
                if (threadSummary2 != null) {
                    HRZ hrz = this.A07;
                    FbUserSession fbUserSession2 = this.A01;
                    hrz.BhK(fbUserSession2, FND.A0e);
                    ((C34209GCn) C273418w.A0D(this.A03)).A01(this.A00, fbUserSession2, threadKey, threadSummary2, null, AbstractC165597oP.A00(639), null, true);
                }
            } else if (iOrdinal == 12) {
                User user2 = this.A08;
                if (user2 != null && (str2 = user2.A17) != null && (lA0g2 = AbstractC18180ln.A0g(str2)) != null) {
                    long jLongValue2 = lA0g2.longValue();
                    HRZ hrz2 = this.A07;
                    FbUserSession fbUserSession3 = this.A01;
                    hrz2.BhK(fbUserSession3, FND.A0d);
                    ((C125125um) C273418w.A0D(this.A02)).A05(this.A00, fbUserSession3, threadKey, "sc_thread_settings_button_video", jLongValue2, true);
                }
            } else if (iOrdinal == 13 && (threadSummary = this.A06) != null) {
                HRZ hrz3 = this.A07;
                FbUserSession fbUserSession4 = this.A01;
                hrz3.BhK(fbUserSession4, FND.A0e);
                C125125um c125125um = (C125125um) C273418w.A0D(this.A02);
                Context context = this.A00;
                ImmutableList immutableList = threadSummary.A1B;
                C24750yX.A0C(immutableList);
                c125125um.A04(context, fbUserSession4, threadKey, GJU.A00(immutableList), "sc_thread_settings_button_video", false, true);
            }
        }
        C0DX.A0B(-269294099, iA05);
    }
}

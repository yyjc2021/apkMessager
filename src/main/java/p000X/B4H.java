package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4H extends C62082rd {
    public static final String __redex_internal_original_name = "ShowChannelInPersonalInboxSettingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public ThreadSummary A03;
    public String A04;
    public boolean A05;
    public MigColorScheme A06;
    public InterfaceC78183kB A07;
    public final C273418w A09 = AbstractC22354AkF.A0C();
    public final C273418w A08 = AbstractC22354AkF.A0I();
    public final C273418w A0A = C273318u.A00(98344);
    public final C273418w A0B = AbstractC22354AkF.A0N();
    public final C273418w A0C = C273518x.A00(69438);

    public B4H() {
        String str;
        String str2 = "";
        if (!AnonymousClass001.A1U(C273418w.A0D(this.A0A)) && (str = ((User) C273418w.A0D(this.A0B)).A0a.displayName) != null) {
            str2 = str;
        }
        this.A04 = str2;
    }

    public static final void A01(B4H b4h) {
        String str;
        LithoView lithoView = b4h.A02;
        if (lithoView != null) {
            FbUserSession fbUserSession = b4h.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = b4h.A06;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C28260DSg c28260DSgA00 = C28260DSg.A00(b4h, 19);
                    boolean z = b4h.A05;
                    InterfaceC78183kB interfaceC78183kB = b4h.A07;
                    if (interfaceC78183kB == null) {
                        str = "threadImageTileData";
                    } else {
                        C26977Cmf c26977Cmf = new C26977Cmf(b4h);
                        ThreadSummary threadSummary = b4h.A03;
                        if (threadSummary != null) {
                            ImmutableList immutableList = threadSummary.A1B;
                            C24750yX.A0C(immutableList);
                            String str2 = ((ThreadParticipant) AbstractC12100Xa.A0U(AbstractC68863Dj.A00(immutableList))).A05.A0A.A00;
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str3 = b4h.A04;
                            boolean zA1U = AnonymousClass001.A1U(C273418w.A0D(b4h.A0A));
                            AbstractC22360AkL.A1Q(str2, str3);
                            C24770Bl9 c24770Bl9 = new C24770Bl9();
                            c24770Bl9.A00 = fbUserSession;
                            c24770Bl9.A02 = migColorScheme;
                            c24770Bl9.A03 = c28260DSgA00;
                            c24770Bl9.A04 = interfaceC78183kB;
                            c24770Bl9.A08 = z;
                            c24770Bl9.A01 = c26977Cmf;
                            c24770Bl9.A05 = str2;
                            c24770Bl9.A06 = str3;
                            c24770Bl9.A07 = zA1U;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24770Bl9);
                            return;
                        }
                        str = "threadSummary";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = AbstractC22361AkM.A0C(this, this.A09);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1872377719);
        LithoView lithoViewA0N = AbstractC22364AkP.A0N(this);
        this.A02 = lithoViewA0N;
        C0DX.A08(339812934, iA02);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(251263158);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-336309181, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
            ThreadSummary threadSummary = this.A03;
            if (threadSummary != null) {
                this.A07 = c36571hz.A0P(threadSummary);
                this.A06 = AbstractC22362AkN.A0k(this);
                A01(this);
                String str2 = this.A04;
                if (str2 != null && str2.length() != 0) {
                    return;
                }
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession2, 68617);
                    ThreadSummary threadSummary2 = this.A03;
                    if (threadSummary2 != null) {
                        long jA0x = threadSummary2.A0i.A0x();
                        C22388Ako c22388AkoA00 = C22388Ako.A00(this, 112);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
                        if (interfaceExecutorC879147rA0P.CtE(new C28276DSw(23, jA0x, mailboxFeatureA0Z, mailboxFutureImplA06))) {
                            return;
                        }
                        mailboxFutureImplA06.cancel(false);
                        return;
                    }
                }
                str = "fbUserSession";
            }
            str = "threadSummary";
        } else {
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

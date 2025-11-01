package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Preconditions;

/* renamed from: X.22e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C463622e implements InterfaceC30531Og {
    public C4EB A00;
    public C4EB A01;
    public final Context A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A04;
    public final C463822g A05;

    public C463622e(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        this.A04 = abstractC90674Kz;
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A05 = (C463822g) C1C7.A01(null, null, fbUserSession, 65769);
    }

    public static final void A00(final EnumC680638i enumC680638i, ThreadKey threadKey, final C463622e c463622e) {
        AbstractC90674Kz abstractC90674Kz = c463622e.A04;
        C24750yX.A0K(abstractC90674Kz, "null cannot be cast to non-null type com.facebook.common.surfacescope.fragment.FragmentSurface");
        Fragment fragment = (Fragment) ((C34921ew) abstractC90674Kz).A01.get();
        LifecycleOwner viewLifecycleOwner = fragment != null ? fragment.getViewLifecycleOwner() : null;
        Preconditions.checkNotNull(viewLifecycleOwner);
        final LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey);
        liveDataAU7.observe(viewLifecycleOwner, new Observer() { // from class: X.3NN
            @Override // androidx.lifecycle.Observer
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                liveDataAU7.removeObserver(this);
                ThreadSummary threadSummary = threadSummaryDataModel.A00;
                if (threadSummary != null) {
                    C463622e c463622e2 = c463622e;
                    EnumC680638i enumC680638i2 = enumC680638i;
                    boolean zA0C = C2P5.A0C(threadSummary);
                    int iOrdinal = enumC680638i2.ordinal();
                    if (zA0C) {
                        switch (iOrdinal) {
                            case 0:
                                C34P c34p = (C34P) AbstractC29061Hl.A06(c463622e2.A03, 82760);
                                ThreadKey threadKey2 = threadSummary.A0i;
                                if (threadKey2 != null) {
                                    c34p.A00(threadKey2.A04);
                                    break;
                                }
                                break;
                            case 1:
                                ((C52742Wq) AbstractC29061Hl.A06(c463622e2.A03, 65699)).A06(threadSummary.A0i.A0w());
                                break;
                            case 2:
                                throw C18P.A0d(enumC680638i2, "Unsupported button type for communities: ", AnonymousClass001.A0k());
                            case 3:
                                throw C18P.A0d(enumC680638i2, "Unsupported button type for communities: ", AnonymousClass001.A0k());
                            case 4:
                                ((C52742Wq) AbstractC29061Hl.A06(c463622e2.A03, 65699)).A07(threadSummary.A0i.A0w());
                                break;
                            case 5:
                                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(c463622e2.A03, 65699);
                                long jA0w = threadSummary.A0i.A0w();
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28276DSw(5, jA0w, mailboxFeature, mailboxFutureImplA04), false);
                                AbstractC35411fv.A03(c463622e2.A02, false);
                                break;
                            default:
                                throw C18N.A16();
                        }
                    } else {
                        switch (iOrdinal) {
                            case 0:
                                if (C2P5.A0H(threadSummary)) {
                                    C117575fp.A01(threadSummary, (C117575fp) AbstractC29061Hl.A06(c463622e2.A03, 49297), true, true);
                                    break;
                                }
                                break;
                            case 1:
                                if (!C2P5.A0H(threadSummary)) {
                                    C117575fp.A01(threadSummary, (C117575fp) AbstractC29061Hl.A06(c463622e2.A03, 49297), false, true);
                                    break;
                                }
                                break;
                            case 2:
                                C18960nH.A0G("InboxMultiSelectEventHandler", "Bulk action delete: erroneous flow for thread or BC");
                                break;
                            case 3:
                                ThreadKey threadKey3 = threadSummary.A0i;
                                C24750yX.A0C(threadKey3);
                                if (!threadKey3.A1J()) {
                                    ((AnonymousClass299) AbstractC29061Hl.A06(c463622e2.A03, 67865)).A02(null, threadSummary, true);
                                    break;
                                } else {
                                    long j = threadKey3.A04;
                                    MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A06(c463622e2.A03, 68617);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature2, 0);
                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C28276DSw(24, j, mailboxFeature2, mailboxFutureImplA042), false);
                                    break;
                                }
                            case 4:
                                throw AnonymousClass002.A05(enumC680638i2, "Unsupported button type for Thread/BC: ", AnonymousClass001.A0k());
                            case 5:
                                ThreadKey threadKey4 = threadSummary.A0i;
                                C24750yX.A0C(threadKey4);
                                if (!threadKey4.A1J()) {
                                    throw AnonymousClass002.A05(enumC680638i2, "Unsupported button type for Thread: ", AnonymousClass001.A0k());
                                }
                                c463622e2.A05.A04(threadKey4);
                                if (((C37311jI) c463622e2.A04.A00(68240)).A01) {
                                    AbstractC35411fv.A03(c463622e2.A02, false);
                                    break;
                                }
                                break;
                            default:
                                throw C18N.A16();
                        }
                    }
                    GS7.A00.A03(FNi.SUCCESS, enumC680638i2, threadSummary.A1Y);
                }
            }
        });
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                throw C18P.A0c(str);
            }
            C4EB c4eb = this.A01;
            if (c4eb != null) {
                c4eb.DGl();
            }
            this.A01 = null;
            C4EB c4eb2 = this.A00;
            if (c4eb2 != null) {
                c4eb2.DGl();
            }
            this.A00 = null;
            return;
        }
        if (this.A01 == null) {
            C28301Dr c28301DrA00 = AbstractC35411fv.A00(this.A02, new C61792r9(this, 38));
            this.A01 = c28301DrA00;
            c28301DrA00.Cm1();
        }
        if (this.A00 == null) {
            Context context = this.A02;
            C61792r9 c61792r9 = new C61792r9(this, 37);
            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(context, 65619)));
            c1Dq.A05(new C63632uO(c61792r9, 3), "INBOX_MULTI_SELECT_BULK_ACTION_BUTTON_CLICKED");
            C28301Dr c28301DrA02 = c1Dq.A02();
            this.A00 = c28301DrA02;
            c28301DrA02.Cm1();
        }
    }
}

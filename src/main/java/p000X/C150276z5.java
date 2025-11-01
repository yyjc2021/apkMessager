package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6z5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150276z5 implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final Fragment A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final ThreadKey A06;
    public final C146906tL A07 = new C146906tL();

    /* JADX WARN: Multi-variable type inference failed */
    public C150276z5(C150266z4 c150266z4) {
        Fragment fragment = c150266z4.A00;
        Fragment fragment2 = fragment;
        if (fragment != null) {
            this.A03 = fragment;
            ThreadKey threadKey = c150266z4.A03;
            fragment2 = threadKey;
            if (threadKey != 0) {
                this.A06 = threadKey;
                C0X0 c0x0 = c150266z4.A01;
                fragment2 = c0x0;
                if (c0x0 != 0) {
                    this.A04 = c0x0;
                    FbUserSession fbUserSession = c150266z4.A02;
                    fragment2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A05 = fbUserSession;
                        this.A01 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(fragment2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 82766);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AboveComposerBannerDeleteHandlerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Object obj;
        Object next;
        int i;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj2 = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj2 instanceof C60X) {
                A00(c137236bs);
                C146906tL c146906tL = this.A07;
                C24750yX.A0G(obj2, 0);
                C24750yX.A0G(c146906tL, 1);
                c146906tL.A00 = obj2;
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            A00(c137236bs);
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            C0X0 c0x0 = this.A04;
            ThreadKey threadKey = this.A06;
            FbUserSession fbUserSession = this.A05;
            Fragment fragment = this.A03;
            CZQ czq = (CZQ) this.A00.get();
            C60X c60xA00 = C146906tL.A00(this.A07, ctaClickEvent);
            C18Q.A0J(1, c0x0, threadKey, fbUserSession, fragment);
            AbstractC93764aE.A14(c137236bs, czq, c60xA00);
            C6FS c6fsA00 = InterfaceC1519178w.A00(ctaClickEvent);
            if (c6fsA00 == C6FS.A0i || c6fsA00 == C6FS.A0j) {
                if (fragment instanceof InterfaceC89624Gb) {
                    czq.A04 = new C28232DRe(fragment);
                }
                String strA0i = C18P.A0i();
                if (threadKey.A1O()) {
                    ThreadSummary threadSummaryA00 = C7UH.A00(threadKey, c60xA00);
                    Context context = c137236bs.A00;
                    EN0 en0 = (EN0) C273418w.A0D(czq.A03);
                    ThreadKey threadKey2 = threadSummaryA00.A0i;
                    C24750yX.A0C(threadKey2);
                    en0.A05(EnumC28011By.A0N, threadKey2, strA0i, 8);
                    C273318u.A06(czq.A00.A00.A00, 148030);
                    new GBT(context, c0x0, fbUserSession, CallerContext.A0B(AbstractC22351AkC.A00(353))).A00(threadSummaryA00, new DP2(threadSummaryA00, czq, strA0i), null);
                    return;
                }
                ImmutableList immutableList = c60xA00.A04;
                C24750yX.A0C(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (C24750yX.areEqual(((C5W0) next).A06, ((FbUserSessionImpl) fbUserSession).A02)) {
                            break;
                        }
                    }
                }
                if (c6fsA00 != C6FS.A0j || next != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                    Iterator<E> it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(((C5W0) it2.next()).A06);
                    }
                    Iterator it3 = arrayListA1R.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        if (!C24750yX.areEqual(next2, ((FbUserSessionImpl) fbUserSession).A02)) {
                            obj = next2;
                            break;
                        }
                    }
                    String str = (String) obj;
                    if (str == null) {
                        str = "-1";
                    }
                    czq.A00(c137236bs.A00, c0x0, fbUserSession, EnumC28011By.A0V, threadKey, "thread", strA0i, str);
                    return;
                }
                Context context2 = c137236bs.A00;
                ThreadSummary threadSummaryA002 = C7UH.A00(threadKey, c60xA00);
                String string = null;
                String strA0t = null;
                ThreadKey threadKey3 = threadSummaryA002.A0i;
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(threadKey3);
                C24750yX.A0C(threadKey3);
                if (threadKey3.A12()) {
                    strA0t = C18N.A0t(context2, 2132018724);
                    string = C18O.A0f(context2, threadSummaryA002.A1s, 2132018723);
                } else {
                    if (!threadKey3.A11()) {
                        if (threadKey3.A1L() && C18N.A1X(C1CO.A03(), 72341147779078742L)) {
                            strA0t = C18N.A0t(context2, 2132029584);
                            i = 2132029583;
                        }
                        DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListA0y, null, null, null, null, null, "thread", null, string, null, strA0t));
                        deleteThreadDialogFragmentA00.A05 = new DP1(fragment);
                        deleteThreadDialogFragmentA00.A0x(c0x0, ECE.A00(484));
                        ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, threadKey3, ECE.A00(494));
                    }
                    strA0t = C18N.A0t(context2, 2132018724);
                    i = 2132018722;
                    string = context2.getString(i);
                }
                C24750yX.A0C(string);
                DeleteThreadDialogFragment deleteThreadDialogFragmentA002 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListA0y, null, null, null, null, null, "thread", null, string, null, strA0t));
                deleteThreadDialogFragmentA002.A05 = new DP1(fragment);
                deleteThreadDialogFragmentA002.A0x(c0x0, ECE.A00(484));
                ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, threadKey3, ECE.A00(494));
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}

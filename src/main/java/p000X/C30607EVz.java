package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.R;
import com.facebook.sdk.mca.MailboxSDK$OpenThreadCreationOptions;
import com.facebook.user.model.User;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVz */
/* loaded from: classes7.dex */
public class C30607EVz extends C62082rd implements InterfaceC880348f {
    public static final NavigationTrigger A1A = new NavigationTrigger(C51R.A9L, null, "omni_picker", null, null, null, null, null, null, true);
    public static final EnumC32536FOm A1B = EnumC32536FOm.A09;
    public static final String __redex_internal_original_name = "OmniPickerFragment";
    public int A01;
    public int A03;
    public Context A04;
    public View A05;
    public AbstractC89334Eq A06;
    public FbUserSession A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public LithoView A0F;
    public C2BJ A0G;
    public C34665GdJ A0H;
    public ThreadKey A0I;
    public ThreadSummary A0J;
    public C34229GDq A0K;
    public G8I A0L;
    public GLJ A0M;
    public HRH A0N;
    public C2BO A0O;
    public C35508GtX A0Q;
    public User A0R;
    public Integer A0U;
    public String A0X;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public C4EB A0g;
    public C49Y A0h;
    public C44101wk A0i;
    public C51S A0j;
    public C34418GQk A0k;
    public C93784aG A0l;
    public boolean A0n;
    public final C0M4 A0u = AbstractC93744aC.A0G();
    public final C0M4 A0s = C271818c.A00(99885);
    public final C0M4 A0z = ECG.A0D();
    public final C0M4 A0p = ECF.A0V(this, 49365);
    public final C0M4 A14 = C271918d.A00(49374);
    public final C41321rL A18 = (C41321rL) C272118f.A01(66086);
    public final C0M4 A15 = C271918d.A00(99211);
    public final C0M4 A19 = C271918d.A00(712);
    public final C0M4 A13 = C271818c.A00(16494);
    public final C0M4 A10 = C271918d.A00(99849);
    public final C0M4 A0v = C271918d.A00(67495);
    public final C0M4 A0q = C271918d.A00(99214);
    public final C0M4 A17 = C271818c.A00(65894);
    public final C0M4 A12 = C271918d.A00(148029);
    public final C0M4 A0r = C271818c.A00(82842);
    public final C0M4 A11 = C271918d.A00(99373);
    public final C0M4 A0w = C271818c.A00(99847);
    public final C0M4 A0x = C271918d.A00(68349);
    public final C0M4 A0y = C271818c.A00(65825);
    public final C0M4 A16 = C271918d.A00(82949);
    public final C0M4 A0o = C271818c.A00(99854);
    public final C0M4 A0t = C271918d.A00(99197);
    public ImmutableList A0S = ImmutableList.m410of();
    public ImmutableList A0T = ImmutableList.m410of();
    public String A0W = "";
    public String A0V = "";
    public boolean A0Z = false;
    public EnumC32536FOm A0P = A1B;
    public boolean A0a = false;
    public boolean A0m = false;
    public boolean A0Y = false;
    public int A00 = Integer.MAX_VALUE;
    public int A02 = 0;

    public static M4OmnipickerParam A01(C30607EVz c30607EVz) {
        GRU gru = (GRU) AbstractC272018e.A05(99862);
        FbUserSession fbUserSession = c30607EVz.A07;
        ECH.A1V(fbUserSession);
        GLM glmA01 = GRU.A01(FLD.A0B);
        glmA01.A03 = 2132029494;
        glmA01.A0L = true;
        C273418w.A0G(((C30403ELm) C273418w.A0D(((C33861Fx8) C273418w.A0D(gru.A00)).A00)).A00);
        glmA01.A0U = C182508iO.A00(fbUserSession);
        return new M4OmnipickerParam(glmA01);
    }

    public static User A02(C30607EVz c30607EVz) {
        C30391Nn c30391Nn = (C30391Nn) c30607EVz.A0x.get();
        new ArrayList(c30607EVz.A0S);
        User userA00 = C30391Nn.A00(c30391Nn, C0RG.A00);
        Preconditions.checkNotNull(userA00);
        return userA00;
    }

    private void A03() {
        ImmutableList immutableListM410of;
        boolean zIsEmpty = this.A0S.isEmpty();
        C34418GQk c34418GQkA1X = A1X();
        if (zIsEmpty) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            List listA01 = C30391Nn.A01((C30391Nn) this.A0x.get());
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA01.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(C18N.A0Z(it).A0n);
            }
            immutableListM410of = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        c34418GQkA1X.A02(immutableListM410of);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A04() {
        A05();
        ((GQG) this.A0B.get()).A03(this.A0S);
        A03();
        if (this.A0S.isEmpty()) {
            if (this.A0I != null) {
                this.A0I = null;
                A0N(false);
                G8I g8i = this.A0L;
                if (g8i != null) {
                    OmnipickerActivity.A1A(null, g8i.A00);
                }
            }
            A0E(this);
        }
        Integer num = C0RG.A01;
        this.A0H.A01();
        if (this.A0S.isEmpty()) {
            return;
        }
        A0K(this, num);
        if (this.A0S.size() == 1) {
            SettableFuture settableFutureA04 = ((C112695Px) AbstractC272018e.A07(this.A04, 82912)).A04(this.A07, (User) this.A0S.get(0), false);
            settableFutureA04.addListener(new RunnableC36035HCd(this, settableFutureA04), C18N.A14(this.A0z));
        } else {
            C34665GdJ c34665GdJ = this.A0H;
            User userA02 = A02(this);
            ImmutableList immutableList = this.A0S;
            c34665GdJ.A02(this.A07, AbstractC33099Fjv.A00(userA02, immutableList, false, immutableList.size() > 1 && ((G6u) this.A0v.get()).A00(this.A07, immutableList)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002f A[PHI: r2
      0x002f: PHI (r2v1 X.GQk) = (r2v0 X.GQk), (r2v3 X.GQk) binds: [B:28:0x002a, B:21:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A05() {
        C34418GQk c34418GQkA1X;
        Integer num;
        if (this.A0S.isEmpty()) {
            c34418GQkA1X = A1X();
            num = !this.A0n ? C0RG.A00 : C0RG.A1G;
        } else {
            if (this.A0S.size() <= 0) {
                return;
            }
            c34418GQkA1X = A1X();
            this.A0S.get(0);
            if (!this.A0n) {
                num = C0RG.A0N;
            }
        }
        c34418GQkA1X.A04(num);
    }

    public static void A06(DialogInterface.OnClickListener onClickListener, C30607EVz c30607EVz) {
        Context context = c30607EVz.A04;
        MigColorScheme migColorSchemeA0V = ECH.A0V(context);
        C24750yX.A0I(context, migColorSchemeA0V);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0V);
        c23061AwO.A0M(2132020539);
        c23061AwO.A05(2132020537);
        c23061AwO.A0B(null, 2132020538);
        c23061AwO.A0D(onClickListener, 2132020536);
        c23061AwO.A03();
    }

    public static void A07(RankingLoggingItem rankingLoggingItem, ThreadSummary threadSummary, C30607EVz c30607EVz, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, int i, int i2) {
        Long lA0j;
        C51b c51b2 = c51b;
        dataSourceIdentifier.BJC();
        C2BJ c2bj = c30607EVz.A0G;
        String str = c30607EVz.A0V;
        ECF.A0f(c30607EVz.A0E).A04(threadSummary);
        ThreadKey threadKey = threadSummary.A0i;
        String strA0g = threadKey == null ? null : C18O.A0g(threadKey);
        ThreadKey threadKey2 = threadSummary.A0g;
        if (threadKey2 == null || (lA0j = AbstractC165617oR.A0j(threadKey2)) == null || !C1289065j.A01(lA0j, threadSummary.A06)) {
            c51b2 = C51b.A05;
        }
        c2bj.A06(rankingLoggingItem, threadSummary, dataSourceIdentifier, c51b2, interfaceC36423HSd, Integer.valueOf(i), Integer.valueOf(i2), ECF.A1A(threadSummary), strA0g, str, null, null, true);
        c30607EVz.A0M.A03(false);
        A0L(c30607EVz, c30607EVz.A0V);
        A0A(threadKey, c30607EVz, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A08(ThreadKey threadKey, C30607EVz c30607EVz) {
        if (Objects.equal(c30607EVz.A0I, threadKey)) {
            return;
        }
        if (threadKey != null) {
            c30607EVz.A0e = false;
            C0M4 c0m4 = c30607EVz.A16;
            c0m4.get();
            FbUserSession fbUserSession = c30607EVz.A07;
            Preconditions.checkNotNull(fbUserSession);
            if (!C140996id.A02(fbUserSession)) {
                A09(threadKey, c30607EVz);
                return;
            }
            C0M4 c0m42 = c30607EVz.A0o;
            if (((AuthLockChatState) c0m42.get()).A01.get()) {
                return;
            }
            ((AuthLockChatState) c0m42.get()).A01.set(true);
            C140996id c140996id = (C140996id) c0m4.get();
            Context context = c30607EVz.A04;
            FbUserSession fbUserSession2 = c30607EVz.A07;
            Preconditions.checkNotNull(fbUserSession2);
            c140996id.A03(context, fbUserSession2, threadKey, new C51175Ola(threadKey, c30607EVz, 1), new C36152HGq(c30607EVz, 2));
            return;
        }
        c30607EVz.A0e = true;
        Preconditions.checkArgument(c30607EVz.A0S.size() >= 2);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) A02(c30607EVz));
        ImmutableList immutableListA02 = C1C4.A02(builder, c30607EVz.A0S);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36326356648221755L);
        GKE gke = (GKE) c30607EVz.A0C.get();
        if (!zA1X) {
            A09(GKE.A00(gke, immutableListA02, AbstractC33014Fhr.A00(C0RG.A1O), null), c30607EVz);
            return;
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        C877146l c877146l = (C877146l) C1C7.A04(gke.A00, 65701);
        ArrayList arrayListA0u = AnonymousClass001.A0u(immutableListA02.size());
        for (int i = 0; i < immutableListA02.size(); i++) {
            C18N.A1R(arrayListA0u, Long.parseLong(((User) immutableListA02.get(i)).A17));
        }
        MailboxSDK$OpenThreadCreationOptions mailboxSDK$OpenThreadCreationOptions = new MailboxSDK$OpenThreadCreationOptions();
        mailboxSDK$OpenThreadCreationOptions.createGroupAuthoritatively = false;
        mailboxSDK$OpenThreadCreationOptions.createGroupThreadWithAdminText = false;
        c877146l.A02(mailboxSDK$OpenThreadCreationOptions, null, null, arrayListA0u).addResultCallback(new ECr(settableFutureA0f, 90));
        C1E6.A0E(EDM.A00(c30607EVz, 58), settableFutureA0f, ECH.A17());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A09(ThreadKey threadKey, C30607EVz c30607EVz) {
        c30607EVz.A0I = threadKey;
        Preconditions.checkNotNull(threadKey);
        Integer num = C0RG.A01;
        A0K(c30607EVz, num);
        G8I g8i = c30607EVz.A0L;
        if (g8i != null) {
            OmnipickerActivity.A1A(c30607EVz.A0I, g8i.A00);
        }
        if (ThreadKey.A0W(threadKey)) {
            if (c30607EVz.A0S.size() != 1 || (!((User) c30607EVz.A0S.get(0)).A08() && !((User) c30607EVz.A0S.get(0)).A09())) {
                num = C0RG.A0C;
            }
            A0K(c30607EVz, num);
        }
        c30607EVz.A0N(c30607EVz.A0U == num);
    }

    public static void A0A(ThreadKey threadKey, C30607EVz c30607EVz, boolean z) {
        if (!z) {
            ((E9N) c30607EVz.A17.get()).AU7(threadKey).observe(c30607EVz, new C34559GbW(c30607EVz, threadKey, 8));
        }
        G8I g8i = c30607EVz.A0L;
        if (g8i != null) {
            OmnipickerActivity.A1A(threadKey, g8i.A00);
            OmnipickerActivity.A1B(c30607EVz.A0L.A00);
        }
    }

    public static void A0B(C30607EVz c30607EVz) {
        if (c30607EVz.A0I == null) {
            c30607EVz.A0G.A09(null, false);
        } else {
            ((E9N) c30607EVz.A17.get()).AU7(c30607EVz.A0I).observe(c30607EVz, new C34570Gbh(c30607EVz));
        }
    }

    public static void A0C(C30607EVz c30607EVz) {
        if (c30607EVz.A0G != null) {
            if (c30607EVz.A0T.isEmpty()) {
                c30607EVz.A0M(ImmutableList.m410of());
            } else {
                c30607EVz.A0M(c30607EVz.A0T);
                c30607EVz.A0T = ImmutableList.m410of();
            }
        }
    }

    public static void A0D(C30607EVz c30607EVz) {
        C34229GDq c34229GDq = c30607EVz.A0K;
        Preconditions.checkNotNull(c34229GDq.A0N);
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c34229GDq.A0N;
        tokenizedAutoCompleteTextView.A0G.clear();
        Editable editableText = tokenizedAutoCompleteTextView.getEditableText();
        AbstractC37191Hk9[] abstractC37191Hk9Arr = (AbstractC37191Hk9[]) TokenizedAutoCompleteTextView.A0A(tokenizedAutoCompleteTextView, AbstractC37191Hk9.class);
        for (AbstractC37191Hk9 abstractC37191Hk9 : abstractC37191Hk9Arr) {
            editableText.removeSpan(abstractC37191Hk9);
        }
        editableText.clear();
        C4GG it = c30607EVz.A0S.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            C34229GDq c34229GDq2 = c30607EVz.A0K;
            Preconditions.checkNotNull(c34229GDq2.A0N);
            AbstractC22357AkI.A1P(userA0Z);
            FGA fga = new FGA();
            ((AbstractC39269Iky) fga).A00 = userA0Z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34229GDq2.A0N.A0D(fga);
        }
    }

    public static void A0E(C30607EVz c30607EVz) {
        boolean z = !AbstractC29281Ij.A09(c30607EVz.A0V);
        String strA02 = c30607EVz.A0K.A02();
        if (strA02 == null) {
            strA02 = "";
        }
        c30607EVz.A0V = strA02;
        boolean zA09 = AbstractC29281Ij.A09(strA02);
        if ((!zA09) != z) {
            A0J(c30607EVz, ImmutableList.m410of(), false);
        }
        A0K(c30607EVz, (!zA09 || c30607EVz.A0S.isEmpty()) ? C0RG.A00 : C0RG.A01);
        c30607EVz.A1X().A03(c30607EVz.A0S, strA02);
        c30607EVz.A0c = c30607EVz.A1X().A02;
    }

    public static void A0F(C30607EVz c30607EVz, M4OmnipickerParam m4OmnipickerParam) {
        C18O.A0M().A0D(((HRX) AbstractC272018e.A05(99865)).B3A(c30607EVz.A04, m4OmnipickerParam, ImmutableList.m410of()), c30607EVz, 1001);
        c30607EVz.A0m = true;
    }

    public static void A0G(C30607EVz c30607EVz, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2) {
        c30607EVz.A0G.A0A(ECF.A0t(user), interfaceC36423HSd, user.A17, i, i2);
        c30607EVz.A0S = ImmutableList.copyOf(AbstractC53412Zr.A00(new C35921H7l(user, c30607EVz, 2), c30607EVz.A0S));
        if (!C2BO.A01(user)) {
            c30607EVz.A01--;
        } else if (user.A0C()) {
            c30607EVz.A03--;
        }
        c30607EVz.A02 = 0;
        C4GG it = c30607EVz.A0S.iterator();
        while (it.hasNext()) {
            if (!C18N.A0Z(it).A0A()) {
                c30607EVz.A02++;
            }
        }
        c30607EVz.A04();
    }

    public static void A0H(C30607EVz c30607EVz, C4SQ c4sq) {
        if (c30607EVz.A0I == null || c30607EVz.A0S.isEmpty() || c30607EVz.A0I == null) {
            return;
        }
        if (c30607EVz.A0S.size() != 0) {
            c30607EVz.A0S.size();
        }
        C2BJ c2bj = c30607EVz.A0G;
        ImmutableList immutableListA06 = c30607EVz.A0O.A06(c30607EVz.A0S);
        ThreadKey threadKey = c30607EVz.A0I;
        c2bj.A0C(c30607EVz.A0O.A03(threadKey), c4sq, immutableListA06, null, C2BO.A00(threadKey), false, ECF.A0f(c30607EVz.A0E).A05(c30607EVz.A0S));
    }

    public static void A0I(C30607EVz c30607EVz, User user) {
        ThreadKey threadKeyA0S;
        if (C18P.A1Q(98344)) {
            C51S c51s = c30607EVz.A0j;
            if (c51s == null || (threadKeyA0S = ECG.A0S(c51s, user.A0n)) == null) {
                return;
            }
            A0A(threadKeyA0S, c30607EVz, false);
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(c30607EVz.A0S);
        c30607EVz.A0S = ECF.A14(builder, user);
        c30607EVz.A0f = true;
        c30607EVz.A04();
        C34229GDq c34229GDq = c30607EVz.A0K;
        Preconditions.checkNotNull(c34229GDq.A0N);
        C24750yX.A0F(user);
        C24750yX.A0G(user, 1);
        FGA fga = new FGA();
        ((AbstractC39269Iky) fga).A00 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34229GDq.A0N.A0D(fga);
        if (!user.A0A()) {
            c30607EVz.A02++;
        }
        if (!C2BO.A01(user)) {
            c30607EVz.A01++;
        } else if (user.A0C()) {
            c30607EVz.A03++;
        }
    }

    public static void A0J(C30607EVz c30607EVz, ImmutableList immutableList, boolean z) {
        C0M4 c0m4 = c30607EVz.A14;
        ((C145286qN) c0m4.get()).A0A(c30607EVz.A04);
        LithoView lithoView = c30607EVz.A0F;
        C2GO c2goA00 = C2GL.A00(c30607EVz.A0i);
        C145286qN c145286qN = (C145286qN) c0m4.get();
        C2Sd c2SdA01 = C145286qN.A01(null, c145286qN.A01, new C34959GiC(c30607EVz, immutableList, z), c145286qN);
        c2SdA01.A2a(true);
        c2SdA01.A2R(c30607EVz.A06);
        c2SdA01.A2U(new C479929i());
        c2SdA01.A29(c30607EVz.A0K.A02());
        c2SdA01.A2A("omnipicker_home_suggestions_list");
        c2goA00.A2P(c2SdA01.A2N());
        lithoView.A11(c2goA00.A2N());
    }

    public static void A0K(C30607EVz c30607EVz, Integer num) {
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView;
        if (c30607EVz.A0U != num) {
            c30607EVz.A0U = num;
            boolean zA1Q = C18P.A1Q(98344);
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                c30607EVz.A0O(true, !c30607EVz.A0S.isEmpty());
                if (!AbstractC879047q.A00(c30607EVz.A04) && (tokenizedAutoCompleteTextView = c30607EVz.A0K.A0N) != null) {
                    tokenizedAutoCompleteTextView.requestFocus();
                }
                C34229GDq c34229GDq = c30607EVz.A0K;
                c34229GDq.A0P = false;
                c34229GDq.A0E.setVisibility(4);
                return;
            }
            if (iIntValue == 1) {
                TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2 = c30607EVz.A0K.A0N;
                if (tokenizedAutoCompleteTextView2 != null) {
                    tokenizedAutoCompleteTextView2.requestFocus();
                }
                C34229GDq c34229GDq2 = c30607EVz.A0K;
                if (zA1Q) {
                    c34229GDq2.A0P = false;
                    c34229GDq2.A0E.setVisibility(4);
                } else {
                    c34229GDq2.A0P = true;
                    c34229GDq2.A0E.setVisibility(0);
                }
                c30607EVz.A0O(false, true);
                return;
            }
            C34229GDq c34229GDq3 = c30607EVz.A0K;
            if (zA1Q) {
                c34229GDq3.A0P = false;
                c34229GDq3.A0E.setVisibility(4);
            } else {
                c34229GDq3.A0P = true;
                c34229GDq3.A0E.setVisibility(0);
            }
            c30607EVz.A0O(false, true);
            G8I g8i = c30607EVz.A0L;
            if (g8i != null) {
                OmnipickerActivity.A1B(g8i.A00);
                A0H(c30607EVz, C4SQ.A09);
            }
        }
    }

    public static void A0L(C30607EVz c30607EVz, String str) {
        if (c30607EVz.A0G.A0H()) {
            ImmutableList immutableListA02 = c30607EVz.A0M.A02();
            C2BJ c2bj = c30607EVz.A0G;
            C24750yX.A0G(immutableListA02, 1);
            if (c2bj.A07) {
                C2BJ.A00(c2bj).A02(immutableListA02, str);
            }
            c30607EVz.A0M.A0B.clear();
        }
    }

    private void A0M(ImmutableList immutableList) {
        if (this.A0S.equals(immutableList)) {
            return;
        }
        this.A0S = immutableList;
        A0D(this);
        this.A02 = 0;
        this.A01 = 0;
        this.A03 = 0;
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            if (!userA0Z.A0A()) {
                this.A02++;
            }
            if (!C2BO.A01(userA0Z)) {
                this.A01++;
            } else if (userA0Z.A0C()) {
                this.A03++;
            }
        }
        A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0N(boolean z) {
        boolean z2;
        C34229GDq c34229GDq;
        boolean z3;
        ThreadKey threadKey = this.A0I;
        if (ThreadKey.A0q(threadKey) || ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0t(threadKey)) {
            z2 = true;
        } else {
            z2 = false;
            if (ThreadKey.A0s(threadKey)) {
            }
        }
        Object objA05 = AbstractC272018e.A05(66967);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (!z) {
            c34229GDq = this.A0K;
            z3 = false;
        } else if (ThreadKey.A0q(this.A0I) && C18N.A1X(interfaceC90164IoA08, 36324750330976122L)) {
            ((E9N) this.A17.get()).AU7(this.A0I).observe(this, new C34560GbX(4, interfaceC90164IoA08, this, objA05));
            return;
        } else if (z2) {
            c34229GDq = this.A0K;
            z3 = true;
        }
        c34229GDq.A0Q = z3;
        C34229GDq.A00(c34229GDq);
    }

    private void A0O(boolean z, boolean z2) {
        C0X0 c0x0 = this.mFragmentManager;
        LithoView lithoView = this.A0F;
        if (lithoView == null || c0x0 == null) {
            return;
        }
        lithoView.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        if (this.A0N != null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0);
            Fragment fragmentBJG = this.A0N.BJG();
            if (z2) {
                c0a7A0F.A0N(fragmentBJG);
            } else {
                c0a7A0F.A0K(fragmentBJG);
            }
            c0a7A0F.A07();
        }
    }

    public static boolean A0P(C30607EVz c30607EVz) {
        return c30607EVz.A0U == C0RG.A00 && c30607EVz.A0S.isEmpty() && AbstractC29281Ij.A0A(c30607EVz.A0V);
    }

    public static boolean A0Q(C30607EVz c30607EVz) {
        if (!A0P(c30607EVz)) {
            return false;
        }
        C41321rL c41321rL = c30607EVz.A18;
        FbUserSession fbUserSession = c30607EVz.A07;
        C24750yX.A0G(fbUserSession, 0);
        return !AbstractC93754aD.A1Y(c41321rL.A04) && C41321rL.A00(c41321rL).A17(fbUserSession);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0e;
        this.A07 = ECJ.A09(this);
        Context contextRequireContext = requireContext();
        this.A04 = contextRequireContext;
        this.A0j = (C51S) C28231Dh.A01(contextRequireContext, 65901);
        this.A0H = (C34665GdJ) AbstractC272018e.A07(this.A04, 99924);
        this.A0h = (C49Y) C28231Dh.A01(this.A04, 65619);
        this.A0C = AbstractC93734aB.A0L(this.A07, 99856);
        this.A0l = ECH.A0U();
        FbUserSession fbUserSession = this.A07;
        this.A0E = ECF.A0J(fbUserSession, 49244);
        this.A0B = ECF.A0J(fbUserSession, 99375);
        this.A0D = ECF.A0J(fbUserSession, 82339);
        this.A08 = ECF.A0J(fbUserSession, 99855);
        C0M4 c0m4 = this.A14;
        ((C145286qN) c0m4.get()).A0A(this.A04);
        ((C145286qN) c0m4.get()).A0D(LoggingConfiguration.A00("OmnipickerFragment").A00());
        A1T(((C145286qN) c0m4.get()).A0A);
        C33861Fx8 c33861Fx8 = (C33861Fx8) AbstractC272018e.A05(99186);
        FbUserSession fbUserSession2 = this.A07;
        C24750yX.A0G(fbUserSession2, 0);
        C273418w.A0G(((C30403ELm) C273418w.A0D(c33861Fx8.A00)).A00);
        this.A0n = C18O.A1T(C182508iO.A00(fbUserSession2) ? 5 : 0);
        if (bundle != null) {
            this.A0P = EnumC32536FOm.values()[bundle.getInt("omnipicker_entry_surface")];
        }
        C4MP c4mp = (C4MP) this.A19.get();
        FbUserSession fbUserSession3 = this.A07;
        Context context = this.A04;
        C33860Fx7 c33860Fx7 = new C33860Fx7(this);
        AbstractC272018e.A0F(c4mp);
        try {
            C34229GDq c34229GDq = new C34229GDq();
            c34229GDq.A0G = new C33855Fwy(c34229GDq);
            c34229GDq.A08 = C271918d.A00(99214);
            c34229GDq.A07 = (C45761zk) AbstractC22354AkF.A0u();
            c34229GDq.A0B = C271918d.A00(66966);
            c34229GDq.A09 = C271918d.A00(147892);
            c34229GDq.A0D = new C49332Fj(new C36153HGr(c34229GDq, 7));
            c34229GDq.A06 = fbUserSession3;
            c34229GDq.A04 = (InputMethodManager) C28231Dh.A01(context, 131209);
            c34229GDq.A0A = AbstractC22352AkD.A0J(context, 66965);
            c34229GDq.A0I = (C33862FxB) AbstractC272018e.A05(99913);
            c34229GDq.A0K = (C33949Fyi) AbstractC272018e.A05(99912);
            c34229GDq.A00 = context;
            c34229GDq.A0C = AbstractC22352AkD.A0L(context);
            c34229GDq.A0H = c33860Fx7;
            c34229GDq.A05 = fbUserSession3;
            c34229GDq.A0O = context.getResources().getString(((C1tQ) AbstractC272018e.A05(67912)).A01(fbUserSession3, true) ? 2132029512 : 2132029513);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0K = c34229GDq;
            if (bundle != null) {
                Bundle bundle2 = bundle.getBundle("typeahead_state");
                C34229GDq c34229GDq2 = this.A0K;
                c34229GDq2.A0Q = bundle2.getBoolean("KEY_SHOW_RTC_BUTTON");
                c34229GDq2.A0P = bundle2.getBoolean("KEY_SHOW_ADD_BUTTON");
                strA0e = bundle.getString("session_id");
            } else {
                strA0e = C18O.A0e();
            }
            this.A0X = strA0e;
            this.A06 = new C30471EOy(this, 7);
            this.A0H.A02 = new EXl(this, 9);
            C1Dq c1Dq = new C1Dq((C4DX) this.A0h);
            c1Dq.A05(new EGR(this, 12), C18M.A00(364));
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(c1Dq, new EGR(this, 11), "com.facebook.orca.ACTION_SERVER_KEY_FAILED_FOR_PENDING_THREAD");
            this.A0g = c28301DrA0N;
            c28301DrA0N.Cm1();
            AbstractC272018e.A05(67335);
            C2B8 c2b8 = C2B8.A0M;
            C2BJ c2bjA00 = C2B3.A00(this.A04, this.A07, c2b8);
            this.A0G = c2bjA00;
            if (!c2bjA00.A0H()) {
                this.A0G.A0D(this.A0P);
            }
            FbUserSession fbUserSession4 = this.A07;
            this.A09 = ECF.A0J(fbUserSession4, 99846);
            this.A0A = ECF.A0J(fbUserSession4, 99850);
            final C33328Fni c33328Fni = (C33328Fni) AbstractC272018e.A05(99436);
            C18N.A14(this.A0z).execute(new Runnable() { // from class: X.HCb
                public static final String __redex_internal_original_name = "OmniPickerFragment$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    C30607EVz c30607EVz = this.A00;
                    FbUserSession fbUserSession5 = c30607EVz.A07;
                    Context context2 = c30607EVz.A04;
                    C18P.A1I(fbUserSession5, context2);
                    C273418w c273418wA00 = C273518x.A00(49390);
                    AbstractC33327Fnh.A00(context2, fbUserSession5, C273318u.A01(context2, 99294), C273318u.A01(context2, 66044), C273318u.A01(context2, 99426), c273418wA00, C2B8.A0M);
                }
            });
            GLJ gljA00 = ((G8L) C272118f.A01(99747)).A00(getContext(), c2b8);
            this.A0M = gljA00;
            gljA00.A03(false);
            ((C2BR) AbstractC272018e.A07(this.A04, 66826)).A00(this.A04, this.A07, ECH.A0h().A0n).A01(new C21188ABs(this, 2));
            AbstractC272018e.A05(99848);
            this.A0O = new C2BO(this.A07, AbstractC93734aB.A1C(requireContext()));
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public C34418GQk A1X() {
        if (!(this instanceof F2n)) {
            if (this.A0k == null) {
                GoY goY = new GoY(this, 2);
                AbstractC272018e.A05(99210);
                C34418GQk c34418GQk = new C34418GQk(requireContext(), this.A07, C2B8.A0M, C2BJ.A00(this.A0G).A04);
                this.A0k = c34418GQk;
                c34418GQk.A01(this.A07, goY);
            }
            return this.A0k;
        }
        F2n f2n = (F2n) this;
        C34418GQk c34418GQk2 = f2n.A00;
        if (c34418GQk2 != null) {
            return c34418GQk2;
        }
        AbstractC272018e.A05(99210);
        C34418GQk c34418GQk3 = new C34418GQk(f2n.requireContext(), f2n.A07, C2B8.A0N, null);
        f2n.A00 = c34418GQk3;
        return c34418GQk3;
    }

    public void A1Y(Bundle bundle) {
        this.A0d = true;
        this.A0W = bundle.getString("search_text", "");
        this.A0S = ImmutableList.copyOf((Collection) bundle.getParcelableArrayList("picked_users_key"));
        A05();
        A03();
        A08(AbstractC22352AkD.A0a(bundle, "selected_thread_key"), this);
        this.A0e = bundle.getBoolean("should_create_pending_thread_key", false);
        this.A0X = bundle.getString("session_id", "");
        this.A02 = bundle.getInt("num_unconnected_users_selected", 0);
        this.A01 = bundle.getInt("num_group_xac_ineligible_users_selected", 0);
        this.A03 = bundle.getInt("num_xac_users_selected", 0);
    }

    public void A1Z(boolean z) {
        HRH hrh;
        if (!z && (hrh = this.A0N) != null) {
            if (!hrh.BW1()) {
                A06(GUS.A00(this, 73), this);
                return;
            }
            if (this.A0S.size() >= 2 && (this.A0e || this.A0b)) {
                GUS gusA00 = GUS.A00(this, 74);
                GUS gusA002 = GUS.A00(this, 75);
                Context context = this.A04;
                MigColorScheme migColorSchemeA0V = ECH.A0V(context);
                C24750yX.A0I(context, migColorSchemeA0V);
                C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0V);
                c23061AwO.A0M(2132030541);
                c23061AwO.A05(2132030539);
                c23061AwO.A0B(gusA002, 2132030540);
                c23061AwO.A0D(gusA00, 2132030538);
                c23061AwO.A03();
                return;
            }
            if (this.A0N.Bqr()) {
                return;
            }
            C34229GDq c34229GDq = this.A0K;
            TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c34229GDq.A0N;
            if (tokenizedAutoCompleteTextView != null) {
                AbstractC22359AkK.A1A(tokenizedAutoCompleteTextView, c34229GDq.A04);
            }
        }
        G8I g8i = this.A0L;
        if (g8i != null) {
            OmnipickerActivity.A1C(g8i.A00);
            this.A0M.A03(false);
            if (this.A0S.isEmpty() && this.A0T.isEmpty()) {
                A0L(this, this.A0V);
            }
            D8Q d8q = (D8Q) this.A0r.get();
            FbUserSession fbUserSession = this.A07;
            C24750yX.A0G(fbUserSession, 0);
            D8Q.A01(d8q, new C22408Al8(4, fbUserSession, d8q));
            if (this.A0I != null) {
                ((E9N) this.A17.get()).AU7(this.A0I).observe(this, new C34570Gbh(this, 7));
            } else {
                C2BJ c2bj = this.A0G;
                if (this.A0S.size() != 0) {
                    this.A0S.size();
                }
                c2bj.A07(null, this.A0O.A03(this.A0I), this.A0O.A06(this.A0S), C2BO.A00(this.A0I), false, ECF.A0f(this.A0E).A05(this.A0S));
            }
            if (C18N.A1X(C1CO.A08(), 36326356648221755L)) {
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(this.A07, 99116);
                PrivacyContext privacyContextA00 = ((C48272Au) C272118f.A01(68574)).A00(String.valueOf(335955284259625L));
                ECr eCrA00 = ECr.A00(this, 82);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA00 = AbstractC62092re.A00(eCrA00, c1070751eA07, "runCleanUpEmptyOptimisticThread");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new EG9(iA00, 1, mailboxFeature, privacyContextA00, c1070751eA07), false), iA00);
            }
        }
    }

    @Override // p000X.InterfaceC880348f
    public CustomKeyboardLayout AiH() {
        return (CustomKeyboardLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b061b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1318788139);
        super.onActivityCreated(bundle);
        if (bundle != null) {
            A1Y(bundle);
        }
        C0DX.A08(-680651176, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        G8I g8i;
        if (i2 == -1 && i == 1001 && (g8i = this.A0L) != null) {
            g8i.A00.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) throws Resources.NotFoundException {
        if (!z || i2 == 0) {
            return null;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i2);
        animationLoadAnimation.setAnimationListener(new FFx(this, 0));
        return animationLoadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(443884921);
        LinearLayout linearLayout = new LinearLayout(this.A04);
        AbstractC22355AkG.A15(linearLayout, -1);
        linearLayout.setOrientation(1);
        LithoView lithoView = new LithoView(this.A04, (AttributeSet) null);
        this.A0F = lithoView;
        ECF.A1L(lithoView, (MigColorScheme) AbstractC272018e.A07(this.A04, 66203));
        this.A0i = new C44101wk(this.A0F.A0A);
        linearLayout.addView(this.A0K.A01(layoutInflater, linearLayout));
        linearLayout.addView(this.A0F, new ViewGroup.LayoutParams(-1, -1));
        this.A0F.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC27933DFg(C272118f.A01(99852), this, 3));
        A0J(this, ImmutableList.m410of(), false);
        if (C18N.A1X(C41321rL.A01(this.A18), 36321421731776094L)) {
            ((ThirdPartyAppsSettingsRepository) this.A0D.get()).A00.observe(this, new C34570Gbh(this, 9));
        }
        C1tQ c1tQ = (C1tQ) AbstractC272018e.A05(67912);
        FbUserSession fbUserSession = this.A07;
        Preconditions.checkNotNull(fbUserSession);
        if (c1tQ.A01(fbUserSession, false)) {
            C34369GKf c34369GKf = (C34369GKf) AbstractC272018e.A05(99869);
            Preconditions.checkNotNull(this.A07);
            CLQ clq = CLQ.A0F;
            c34369GKf.A02(clq);
            C24750yX.A0G(this.A07, 0);
            if (C18N.A1X(C1CO.A08(), 36325355921299766L)) {
                ((C48707NLu) C1C7.A04(this.A07, 132479)).A05(requireContext(), clq);
            }
        }
        C0DX.A08(1821270743, iA02);
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(453817572);
        super.onDestroy();
        AbstractC22356AkH.A1W(((Ffg) this.A0A.get()).A07);
        this.A0g.DGl();
        HRH hrh = this.A0N;
        if (hrh != null && !this.A0a) {
            hrh.CxU(null);
        }
        ((C145286qN) this.A14.get()).A06();
        C0DX.A08(-2098096068, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1785867858);
        super.onDestroyView();
        this.A05 = null;
        C0DX.A08(-105773002, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView;
        int iA02 = C0DX.A02(-148981594);
        super.onPause();
        C35508GtX c35508GtX = this.A0Q;
        if (c35508GtX != null) {
            c35508GtX.dismiss();
        }
        C34229GDq c34229GDq = this.A0K;
        if (c34229GDq != null && (tokenizedAutoCompleteTextView = c34229GDq.A0N) != null) {
            AbstractC22359AkK.A1A(tokenizedAutoCompleteTextView, c34229GDq.A04);
        }
        HRH hrh = this.A0N;
        if (hrh != null) {
            hrh.BSQ();
        }
        C0DX.A08(115557445, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        G8I g8i;
        int iA02 = C0DX.A02(1585425635);
        super.onResume();
        C2BJ c2bj = this.A0G;
        if (!c2bj.A0H() && !C2BJ.A00(c2bj).A06 && (g8i = this.A0L) != null) {
            g8i.A00.finish();
        }
        C0DX.A08(1608305208, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("selected_thread_key", this.A0I);
        bundle.putParcelableArrayList("picked_users_key", AnonymousClass001.A0v(this.A0S));
        bundle.putInt("omnipicker_entry_surface", this.A0P.ordinal());
        bundle.putBoolean("should_create_pending_thread_key", this.A0e);
        bundle.putString("session_id", this.A0X);
        bundle.putInt("num_unconnected_users_selected", this.A02);
        bundle.putInt("num_group_xac_ineligible_users_selected", this.A01);
        bundle.putInt("num_xac_users_selected", this.A03);
        Bundle bundleA0G = C18N.A0G();
        C34229GDq c34229GDq = this.A0K;
        bundleA0G.putBoolean("KEY_SHOW_RTC_BUTTON", c34229GDq.A0Q);
        bundleA0G.putBoolean("KEY_SHOW_ADD_BUTTON", c34229GDq.A0P);
        bundle.putBundle("typeahead_state", bundleA0G);
        bundle.putString("search_text", this.A0K.A02());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1199742742);
        super.onStart();
        this.A0M.A03(true);
        C0DX.A08(1589654911, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1663895591);
        super.onStop();
        if (!this.A0m) {
            this.A0M.A03(false);
        }
        this.A0m = false;
        C0DX.A08(-880371075, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C18N.A0V(this.A13).markerStart(26425574);
        A1X();
        C34229GDq c34229GDq = this.A0K;
        FG9 fg9 = new FG9(this, 0);
        Preconditions.checkNotNull(c34229GDq.A0N);
        c34229GDq.A0N.addTextChangedListener(fg9);
        A1X().A03(this.A0S, "");
        if (bundle == null) {
            A0C(this);
        }
        C34229GDq c34229GDq2 = this.A0K;
        C33859Fx5 c33859Fx5 = new C33859Fx5(this);
        Preconditions.checkNotNull(c34229GDq2.A0N);
        c34229GDq2.A0N.A09 = new C34022G0n(c34229GDq2, c33859Fx5);
        C34229GDq c34229GDq3 = this.A0K;
        Fx6 fx6 = new Fx6(this);
        Preconditions.checkNotNull(c34229GDq3.A0N);
        c34229GDq3.A0N.A0A = new G0o(c34229GDq3, fx6);
        C34229GDq c34229GDq4 = this.A0K;
        c34229GDq4.A03 = ViewOnClickListenerC34510Gai.A00(this, 110);
        c34229GDq4.A02 = ViewOnClickListenerC34510Gai.A00(this, 111);
        c34229GDq4.A01 = ViewOnClickListenerC34510Gai.A00(this, 112);
        A0K(this, C0RG.A00);
    }
}

package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class F2m extends EVP implements C4AH, InterfaceC34511e5 {
    public static final String __redex_internal_original_name = "M4OmnipickerGroupCentricFragment";
    public int A01;
    public int A02;
    public int A04;
    public Context A05;
    public FbUserSession A06;
    public InterfaceC875145m A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public LithoView A0E;
    public C2BJ A0F;
    public ThreadKey A0G;
    public ThreadSummary A0H;
    public GLJ A0I;
    public FLD A0J;
    public FLD A0K;
    public M4OmnipickerParam A0L;
    public C2BO A0M;
    public C2B8 A0O;
    public ImmutableList A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public Map A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public C0M4 A0i;
    public GLS A0j;
    public C34418GQk A0k;
    public ImmutableList A0l;
    public String A0m;
    public String A0n;
    public boolean A0o;
    public boolean A0p;
    public final C0M4 A0q;
    public final C0M4 A0r;
    public final C0M4 A0t;
    public final C0M4 A0x;
    public final C0M4 A0y;
    public final ArrayList A1A;
    public final C0M4 A1G;
    public final ArrayList A1Q;
    public static final Predicate A1S = new C35919H7j(1);
    public static final Function A1R = new H75(8);
    public final C52082Sn A13 = new C52082Sn();
    public final C41321rL A18 = (C41321rL) C272118f.A01(66086);
    public final C0M4 A1H = C271918d.A00(99211);
    public final C0M4 A1J = C271918d.A00(67523);
    public final C0M4 A0v = C271918d.A00(99849);
    public final C0M4 A0u = C271918d.A00(99187);
    public final C0M4 A0s = C271918d.A00(68485);
    public final C0M4 A0z = ECF.A0V(this, 82912);
    public final C0M4 A12 = ECK.A0N();
    public final C0M4 A1E = C271818c.A00(67656);
    public final C0M4 A1C = C271918d.A00(99197);
    public final C0M4 A0w = C271918d.A00(99373);
    public final C0M4 A1I = C271818c.A00(65894);
    public final C0M4 A1D = C271918d.A00(67495);
    public final C0M4 A1F = C271818c.A00(99847);
    public EnumC25946CKs A0N = null;
    public boolean A0a = false;
    public final InterfaceC30117E9d A14 = new GoU(this, 4);
    public final EAF A1M = new C35246Gof(this, 3);
    public final InterfaceC30118E9e A1L = new C35244God(this, 3);
    public final InterfaceC36398HQy A16 = new C35247Gog(this, 4);
    public final C45J A1N = new C35287GpU(this, 5);
    public final InterfaceC82763se A17 = new C35292GpZ(this, 5);
    public final Runnable A19 = new RunnableC35983HAd(this);
    public final Fx3 A1K = new Fx3(this);
    public final AbstractC89334Eq A1B = new C30471EOy(this, 6);
    public final HNN A15 = new GoY(this, 1);
    public final InterfaceC36305HNg A1O = new C35420Grk(this, 2);
    public final Runnable A1P = new RunnableC35984HAe(this);
    public int A00 = Integer.MAX_VALUE;
    public int A03 = 0;
    public final C0M4 A11 = new C27801Bb(this, 65901);
    public final C0M4 A10 = ECF.A0V(this, 99924);

    public F2m() {
        new C27801Bb(this, 131209);
        this.A0t = C271918d.A00(66265);
        this.A1G = C271818c.A00(65750);
        this.A0r = C271818c.A00(82842);
        this.A0y = C271818c.A00(67655);
        this.A0x = C271818c.A00(82811);
        this.A0X = false;
        this.A0q = ECF.A0V(this, 66203);
        this.A07 = null;
        this.A0l = ImmutableList.m410of();
        this.A0P = ImmutableList.m410of();
        this.A1Q = AnonymousClass001.A0t();
        this.A1A = AnonymousClass001.A0t();
    }

    private C2B8 A04() {
        M4OmnipickerParam m4OmnipickerParam = this.A0L;
        return m4OmnipickerParam.A01 == FLD.A0B ? C2B8.A0M : m4OmnipickerParam.A0X ? m4OmnipickerParam.A0Y ? C2B8.A0L : C2B8.A0K : m4OmnipickerParam.A0O ? C2B8.A0H : C2B8.A0O;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Integer A05(F2m f2m) {
        if (f2m.A0Z) {
            return C0RG.A01;
        }
        if (!Platform.stringIsNullOrEmpty(f2m.A0Q)) {
            return C0RG.A0u;
        }
        if (!f2m.A0L.A0Q) {
            ArrayList arrayList = f2m.A1A;
            if (!arrayList.isEmpty()) {
                if (AbstractC29311Iu.A00(A1S, arrayList.iterator()) != -1) {
                    return C0RG.A0C;
                }
                if (!f2m.A0g) {
                    return C0RG.A0N;
                }
            } else if (!f2m.A0g) {
                return C0RG.A0Y;
            }
        } else if (!f2m.A0g) {
        }
        return C0RG.A1G;
    }

    public static String A06(F2m f2m) {
        if (!f2m.A0e) {
            return null;
        }
        try {
            EditText editText = (EditText) JD8.A00(f2m.A0E, "omnipicker_search_bar_tag");
            if (editText != null) {
                return AbstractC22356AkH.A0p(editText);
            }
        } catch (NullPointerException unused) {
        }
        return null;
    }

    private void A07() {
        A1Y().A02(!this.A1A.isEmpty() ? ImmutableList.m411of((Object) ((User) this.A0t.get()).A0n) : ImmutableList.m410of());
    }

    private void A08() {
        ArrayList arrayList = this.A1A;
        if (arrayList.size() < 2) {
            this.A0G = null;
            return;
        }
        C0M4 c0m4 = this.A10;
        ((C34665GdJ) c0m4.get()).A01();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        ((C34665GdJ) c0m4.get()).A02(this.A06, AbstractC33099Fjv.A00((User) this.A0t.get(), immutableListCopyOf, false, A0b(this, immutableListCopyOf)));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(RankingLoggingItem rankingLoggingItem, F2m f2m, DataSourceIdentifier dataSourceIdentifier, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2, boolean z) {
        FbUserSession fbUserSession;
        if (f2m.A0Z) {
            C2BJ c2bj = f2m.A0F;
            String str = user.A17;
            C51b c51bA0t = ECF.A0t(user);
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i2);
            String strA06 = A06(f2m);
            AbstractC272018e.A05(66955);
            fbUserSession = f2m.A06;
            Preconditions.checkNotNull(fbUserSession);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36313403027037332L)) {
            }
            ECF.A0f(f2m.A0D).A05(ImmutableList.m411of((Object) user));
            c2bj.A06(rankingLoggingItem, null, dataSourceIdentifier, c51bA0t, interfaceC36423HSd, numValueOf, numValueOf2, null, str, strA06, str, user.A1S, z);
        } else {
            Iterator it = f2m.A1A.iterator();
            while (it.hasNext()) {
                String strA14 = ECG.A14(it);
                String str2 = user.A17;
                if (strA14.equals(str2)) {
                    f2m.A0F.A0B(ECF.A0t(user), interfaceC36423HSd, str2, A06(f2m), i, i2);
                    break;
                }
            }
            C2BJ c2bj2 = f2m.A0F;
            String str3 = user.A17;
            C51b c51bA0t2 = ECF.A0t(user);
            Integer numValueOf3 = Integer.valueOf(i);
            Integer numValueOf22 = Integer.valueOf(i2);
            String strA062 = A06(f2m);
            AbstractC272018e.A05(66955);
            fbUserSession = f2m.A06;
            Preconditions.checkNotNull(fbUserSession);
            if (C18N.A1X(C1CO.A0A(fbUserSession), 36313403027037332L)) {
                ((EFI) AbstractC272018e.A05(99236)).A00(user.A0n);
            }
            ECF.A0f(f2m.A0D).A05(ImmutableList.m411of((Object) user));
            c2bj2.A06(rankingLoggingItem, null, dataSourceIdentifier, c51bA0t2, interfaceC36423HSd, numValueOf3, numValueOf22, null, str3, strA062, str3, user.A1S, z);
        }
        f2m.A0I.A03(false);
        A0P(f2m, f2m.A0F.A00);
    }

    public static void A0A(CreateCustomizableGroupParams createCustomizableGroupParams, F2m f2m, Throwable th) {
        List list = (List) f2m.A1A.clone();
        list.add(f2m.A0t.get());
        C78643l3 c78643l3 = (C78643l3) f2m.A08.get();
        FOW fowA00 = AbstractC33234FmA.A00(f2m.A0K);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        c78643l3.A02(createCustomizableGroupParams.A0K ? EnumC77263iL.A02 : EnumC77263iL.A0C, fowA00, immutableListCopyOf, Long.valueOf(createCustomizableGroupParams.A00), null, createCustomizableGroupParams.A0E, th);
    }

    public static void A0B(ThreadKey threadKey, F2m f2m, User user, boolean z, boolean z2, boolean z3) {
        if (!z) {
            A0D(threadKey, f2m, f2m.A0M.A06(ImmutableList.m411of((Object) user)), ECF.A0f(f2m.A0D).A05(ImmutableList.m411of((Object) user)), z2);
        }
        f2m.A0s.get();
        if (C31481Sx.A00() || user.A0B()) {
            f2m.A1b(threadKey, z3);
            return;
        }
        SettableFuture settableFutureA04 = ((C112695Px) f2m.A0z.get()).A04(f2m.A06, user, false);
        C1E6.A0C(f2m.A12, new C35958H8w(4, threadKey, f2m, z3), settableFutureA04);
    }

    public static void A0C(ThreadKey threadKey, F2m f2m, ImmutableList immutableList, Long l, Long l2) {
        ((C78643l3) f2m.A08.get()).A02(AbstractC77253iK.A00(threadKey), AbstractC33234FmA.A00(f2m.A0K), immutableList, l, l2, f2m.A0R, ECF.A1I("An existing group was found. No new group was created"));
    }

    public static void A0D(ThreadKey threadKey, F2m f2m, ImmutableList immutableList, boolean z, boolean z2) {
        C2BJ c2bj = f2m.A0F;
        C4SQ c4sq = z2 ? C4SQ.A0A : C4SQ.A06;
        String strA00 = C2BO.A00(threadKey);
        C51b c51bA03 = f2m.A0M.A03(threadKey);
        ThreadSummary threadSummary = f2m.A0H;
        c2bj.A0C(c51bA03, c4sq, immutableList, threadSummary != null ? ECF.A1A(threadSummary) : null, strA00, false, z);
    }

    private void A0E(ThreadKey threadKey, ImmutableList immutableList) {
        if (threadKey.A11()) {
            ((C112715Pz) C1C7.A04(this.A06, 66406)).A01(null, threadKey.A01).addResultCallback(new EDN(28, immutableList, this, threadKey));
        } else {
            A0C(threadKey, this, immutableList, null, AbstractC165607oQ.A12(threadKey));
        }
    }

    private void A0F(ThreadKey threadKey, boolean z) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(this.A1A);
        hashSetA0x.addAll(this.A1Q);
        A0D(threadKey, this, this.A0M.A06(hashSetA0x), ECF.A0f(this.A0D).A05(ImmutableList.copyOf((Collection) hashSetA0x)), z);
    }

    public static void A0G(F2m f2m) {
        if (f2m.A0e) {
            if (f2m.A0S != null) {
                f2m.A0S = null;
            }
            TextView textView = (TextView) JD8.A00(f2m.A0E, "omnipicker_search_bar_tag");
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = (TextView) JD8.A00(f2m.A0E, "search_bar_tag");
            if (textView2 != null) {
                textView2.setText("");
            }
            f2m.A1Z();
        }
    }

    public static void A0H(F2m f2m) {
        if (f2m.A0e) {
            f2m.A0h = true;
            JD8.A00(f2m.A0E, "omnipicker_search_bar_tag");
            A0G(f2m);
            f2m.A0e = false;
            if (f2m.A0Y) {
                GLJ glj = f2m.A0I;
                glj.A08 = false;
                GLJ.A00(glj);
            }
            A0I(f2m);
        }
    }

    public static void A0I(F2m f2m) {
        f2m.A0c = true;
        f2m.A1Y().A04(A05(f2m));
        C34418GQk c34418GQkA1Y = f2m.A1Y();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) f2m.A1A);
        C24750yX.A0G(immutableListCopyOf, 0);
        c34418GQkA1Y.A03(immutableListCopyOf, null);
    }

    public static void A0J(F2m f2m, User user) {
        boolean z;
        ArrayList arrayList = f2m.A1A;
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                String strA14 = ECG.A14(it);
                String str = user.A17;
                if (strA14.equals(str)) {
                    A0Q(f2m, str);
                    break;
                }
            } else if (!f2m.A0Z || arrayList.size() < C5QC.A00() - 1) {
                AbstractC272018e.A07(f2m.requireContext(), 49365);
                if (!C136906bI.A00(f2m.getChildFragmentManager(), new C35002Giu(f2m, 2), ((C48332Ba) C1C7.A04(f2m.A06, 65744)).A00(user.A0n))) {
                    A0K(f2m, user);
                    z = true;
                }
            } else {
                ((GE4) f2m.A0v.get()).A01(f2m.requireContext());
            }
        }
        z = false;
        A0H(f2m);
        A0N(f2m, f2m.A0P, true);
        A0I(f2m);
        if (z) {
            f2m.A0E.post(f2m.A19);
        }
    }

    public static void A0K(F2m f2m, User user) {
        if (f2m.A0c) {
            return;
        }
        if (user.A1k) {
            A0L(f2m, user, false, true, false);
            return;
        }
        if (!user.A0A()) {
            f2m.A03++;
        }
        if (!C2BO.A01(user)) {
            f2m.A02++;
        } else if (user.A0C()) {
            f2m.A04++;
        }
        f2m.A1A.add(user);
        f2m.A0X(false);
        f2m.A07();
        f2m.A08();
    }

    public static void A0L(F2m f2m, User user, boolean z, boolean z2, boolean z3) {
        ((C51S) f2m.A11.get()).A07(new Gm7(f2m, user, z, z2, z3), user.A0n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x00ce, code lost:
    
        if (r1.equals(r0) != false) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0M(F2m f2m, ImmutableList immutableList) {
        boolean z;
        ThreadSummary threadSummary;
        C5TN c5tnA04;
        ThreadSummary threadSummary2;
        ThreadSummary threadSummary3;
        if (f2m.A0d) {
            return;
        }
        ArrayList arrayList = f2m.A1A;
        if (arrayList.isEmpty()) {
            z = Platform.stringIsNullOrEmpty(f2m.A0Q) ^ true;
        }
        Preconditions.checkArgument(z);
        ((C35261ff) C272118f.A01(16661)).A01(arrayList.size() == 1 ? "android_omnipicker_group_centric_finish_one_to_one" : "android_omnipicker_group_centric_finish_group");
        f2m.A0d = true;
        if (arrayList.size() == 1 && !(!Platform.stringIsNullOrEmpty(f2m.A0Q)) && !(f2m instanceof F2l)) {
            M4OmnipickerParam m4OmnipickerParam = f2m.A0L;
            if (!m4OmnipickerParam.A0X || m4OmnipickerParam.A02() != 1) {
                A0L(f2m, (User) arrayList.get(0), false, false, false);
                return;
            }
        }
        if ((f2m.A0J == FLD.A02 || A0a(f2m)) && !f2m.A0Z) {
            if (f2m.A0G != null) {
                if (arrayList.size() <= 1 || (threadSummary2 = f2m.A0H) == null || !threadSummary2.A2V) {
                    String str = f2m.A0R;
                    if ((str == null || str.isEmpty()) && (threadSummary = f2m.A0H) != null) {
                        String str2 = threadSummary.A1s;
                        if (str2 != null && (c5tnA04 = ((C5TM) C1C7.A04(f2m.A06, 65584)).A04(threadSummary)) != null) {
                            ArrayList arrayListA0v = AnonymousClass001.A0v(c5tnA04.A02);
                            List listAsList = Arrays.asList(str2.split(", "));
                            Collections.sort(arrayListA0v);
                            Collections.sort(listAsList);
                        }
                        ThreadKey threadKey = f2m.A0H.A0i;
                        List list = (List) arrayList.clone();
                        list.add(f2m.A0t.get());
                        f2m.A0E(threadKey, ImmutableList.copyOf((Collection) list));
                        boolean z2 = f2m.A0L.A0g;
                        ThreadKey threadKey2 = f2m.A0H.A0i;
                        if (z2) {
                            f2m.A1c(threadKey2, false);
                        } else {
                            f2m.A0F(threadKey2, false);
                        }
                        HR1 hr1 = ((EVP) f2m).A00;
                        if (hr1 != null) {
                            hr1.C60(f2m.A0H);
                            return;
                        }
                        return;
                    }
                } else {
                    f2m.A0u.get();
                    FbUserSession fbUserSession = f2m.A06;
                    Preconditions.checkNotNull(fbUserSession);
                    if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342154135910746897L)) {
                    }
                }
            }
        } else if (!(f2m instanceof F2l) && f2m.A0G != null && Platform.stringIsNullOrEmpty(f2m.A0R)) {
            if (arrayList.size() > 1 && (threadSummary3 = f2m.A0H) != null) {
                ThreadKey threadKey3 = threadSummary3.A0i;
                FOW fowA00 = AbstractC33234FmA.A00(f2m.A0K);
                if (f2m.A0H.A2V) {
                    long jA0x = threadKey3.A0x();
                    ((C78643l3) f2m.A08.get()).A03(AbstractC77253iK.A00(threadKey3), fowA00, immutableList, f2m.A0R, jA0x);
                    ((C78643l3) f2m.A08.get()).A04(fowA00, jA0x);
                    f2m.A0u.get();
                    if (C18N.A1X(C1CO.A0B(f2m.A06, 0), 2342154135910746897L)) {
                        f2m.A1d(false);
                        return;
                    }
                } else {
                    f2m.A0E(threadKey3, immutableList);
                }
            }
            f2m.A1c(f2m.A0G, false);
            return;
        }
        f2m.A1d(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0N(F2m f2m, ImmutableList immutableList, boolean z) {
        boolean z2;
        if (!z) {
            z2 = f2m.A0a;
        }
        f2m.A0a = z2;
        f2m.A0o = f2m.A1Y().A02;
        f2m.A0P = immutableList;
        G8M g8m = (G8M) f2m.A1H.get();
        C24750yX.A0G(immutableList, 0);
        f2m.A0E.A11(f2m.A1X(g8m.A00(immutableList, null, false), z).A2N());
    }

    public static void A0O(F2m f2m, String str) {
        if (str != null) {
            if (A0a(f2m) || FLD.A0B.equals(f2m.A0K)) {
                f2m.A0B.get();
                ImmutableList.copyOf((Collection) f2m.A1A);
            }
        }
    }

    public static void A0P(F2m f2m, String str) {
        if (f2m.A0F.A0H()) {
            ImmutableList immutableListA02 = f2m.A0I.A02();
            C2BJ c2bj = f2m.A0F;
            C24750yX.A0G(immutableListA02, 1);
            if (c2bj.A07) {
                C2BJ.A00(c2bj).A02(immutableListA02, str);
            }
            f2m.A0I.A0B.clear();
        }
    }

    public static void A0Q(F2m f2m, String str) {
        LithoView lithoView;
        StringBuilder sbA0k;
        if (f2m.A0c) {
            return;
        }
        ArrayList arrayList = f2m.A1A;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            if (userA0Z.A17.equals(str)) {
                if (!userA0Z.A0A()) {
                    f2m.A03--;
                }
                if (!C2BO.A01(userA0Z)) {
                    f2m.A02--;
                } else if (userA0Z.A0C()) {
                    f2m.A04--;
                }
                arrayList.remove(userA0Z);
                f2m.A0X(false);
                f2m.A07();
                if (arrayList.isEmpty()) {
                    C4GG it2 = f2m.A0P.iterator();
                    while (it2.hasNext()) {
                        FSz fSz = (FSz) it2.next();
                        if (fSz instanceof F2s) {
                            lithoView = f2m.A0E;
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("two_line_list_item_view_tag");
                            sbA0k.append(C18P.A06(((F2s) fSz).A05.A17) + 31);
                        }
                    }
                    f2m.A08();
                    return;
                }
                lithoView = f2m.A0E;
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC22351AkC.A00(546));
                sbA0k.append(((User) arrayList.get(ECF.A06(arrayList))).A17);
                View viewA00 = JD8.A00(lithoView, sbA0k.toString());
                if (viewA00 != null) {
                    viewA00.sendAccessibilityEvent(8);
                }
                f2m.A08();
                return;
            }
        }
    }

    public static void A0R(F2m f2m, String str) {
        String str2 = f2m.A0F.A00;
        boolean zA09 = AbstractC29281Ij.A09(str2);
        boolean zA092 = AbstractC29281Ij.A09(str);
        if (zA09 != zA092) {
            f2m.A0I.A03(false);
            A0P(f2m, str2);
        }
        if (zA09 && zA092) {
            return;
        }
        boolean z = f2m.A0h;
        C2BJ c2bj = f2m.A0F;
        if (z) {
            c2bj.A00 = str;
        } else {
            c2bj.A0F(str);
        }
    }

    private void A0X(boolean z) {
        GQG gqg;
        ImmutableList immutableListCopyOf;
        FO1 fo1;
        if (!z && !this.A0e) {
            GLR glr = (GLR) this.A0w.get();
            FbUserSession fbUserSession = this.A06;
            Preconditions.checkNotNull(fbUserSession);
            if (GLR.A00(fbUserSession, glr) && C18N.A1X(C1CO.A08(), 36313948488409062L)) {
                return;
            }
        }
        if (A0a(this)) {
            gqg = (GQG) this.A0B.get();
            immutableListCopyOf = ImmutableList.copyOf((Collection) this.A1A);
            C24750yX.A0G(immutableListCopyOf, 0);
            GLR glr2 = (GLR) C273418w.A0D(gqg.A02);
            FbUserSession fbUserSession2 = gqg.A00;
            if (!glr2.A01(fbUserSession2) || !((GLR) C273418w.A0D(gqg.A02)).A03(fbUserSession2) || !((GLR) C273418w.A0D(gqg.A02)).A04(fbUserSession2)) {
                return;
            } else {
                fo1 = FO1.ONE_TO_ONE_THREAD_DETAIL_CREATE_GROUP_WITH;
            }
        } else {
            if (!FLD.A0B.equals(this.A0K)) {
                return;
            }
            gqg = (GQG) this.A0B.get();
            immutableListCopyOf = ImmutableList.copyOf((Collection) this.A1A);
            C24750yX.A0G(immutableListCopyOf, 0);
            GLR glr3 = (GLR) C273418w.A0D(gqg.A02);
            FbUserSession fbUserSession3 = gqg.A00;
            if (!glr3.A01(fbUserSession3) || !((GLR) C273418w.A0D(gqg.A02)).A05(fbUserSession3) || !((GLR) C273418w.A0D(gqg.A02)).A04(fbUserSession3)) {
                return;
            } else {
                fo1 = FO1.OMNIPICKER_CREATE_NEW_GROUP;
            }
        }
        GQG.A01(fo1, gqg, immutableListCopyOf);
    }

    public static boolean A0Y(F2m f2m) {
        if (f2m.A0p) {
            ArrayList arrayList = f2m.A1A;
            if (arrayList.size() < 2) {
                return false;
            }
            ArrayList arrayList2 = f2m.A1Q;
            if (arrayList2.size() == arrayList.size()) {
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList2);
                Function function = A1R;
                if (ImmutableList.copyOf(AbstractC53412Zr.A01(function, immutableListCopyOf)).containsAll(ImmutableList.copyOf(AbstractC53412Zr.A01(function, ImmutableList.copyOf((Collection) arrayList))))) {
                    return false;
                }
            }
        } else if (!(!Platform.stringIsNullOrEmpty(f2m.A0Q))) {
            M4OmnipickerParam m4OmnipickerParam = f2m.A0L;
            boolean z = m4OmnipickerParam.A0X;
            ArrayList arrayList3 = f2m.A1A;
            if (!z) {
                return !arrayList3.isEmpty();
            }
            if (arrayList3.size() < m4OmnipickerParam.A02()) {
                return false;
            }
        } else if (Platform.stringIsNullOrEmpty(f2m.A0R) || f2m.A1A.size() < 1) {
            return false;
        }
        return true;
    }

    public static boolean A0Z(F2m f2m) {
        return ((G8O) f2m.A1F.get()).A00(f2m.getContext(), f2m.A06, f2m.A0J, f2m.A0L, f2m.A0Q);
    }

    public static boolean A0a(F2m f2m) {
        FLD fld = FLD.A0F;
        FLD fld2 = f2m.A0K;
        return fld.equals(fld2) || FLD.A0G.equals(fld2);
    }

    public static boolean A0b(F2m f2m, ImmutableList immutableList) {
        if (immutableList.size() >= 1) {
            if (immutableList.size() != 1) {
                G6u g6u = (G6u) f2m.A1D.get();
                FbUserSession fbUserSession = f2m.A06;
                Preconditions.checkNotNull(fbUserSession);
                return g6u.A00(fbUserSession, immutableList);
            }
            if (f2m.A0Z) {
                f2m.A1J.get();
                if (C30341Nf.A02()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = getContext();
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A06 = fbUserSessionA09;
        this.A0B = AbstractC93734aB.A0L(fbUserSessionA09, 99375);
        this.A0D = ECF.A0J(fbUserSessionA09, 49244);
        this.A08 = ECF.A0J(fbUserSessionA09, 99855);
        this.A0C = ECF.A0J(fbUserSessionA09, 99213);
        M4OmnipickerParam m4OmnipickerParam = (M4OmnipickerParam) requireArguments().getParcelable("omnipicker_param");
        this.A0L = m4OmnipickerParam;
        Preconditions.checkNotNull(m4OmnipickerParam);
        M4OmnipickerParam m4OmnipickerParam2 = this.A0L;
        FLD fld = m4OmnipickerParam2.A01;
        this.A0K = fld;
        this.A0R = m4OmnipickerParam2.A0I;
        this.A0p = m4OmnipickerParam2.A0f;
        this.A0Q = m4OmnipickerParam2.A0F;
        this.A0T = m4OmnipickerParam2.A0K;
        this.A0V = m4OmnipickerParam2.A0M;
        this.A0U = m4OmnipickerParam2.A0L;
        this.A0J = fld;
        this.A0m = m4OmnipickerParam2.A0G;
        this.A0g = m4OmnipickerParam2.A0Z;
        this.A0Z = m4OmnipickerParam2.A0T;
        this.A0b = m4OmnipickerParam2.A0V;
        this.A0O = A04();
        this.A0A = C271818c.A00(65825);
        AbstractC272018e.A05(99848);
        this.A0M = new C2BO(this.A06, AbstractC93734aB.A1C(requireContext()));
        FbUserSession fbUserSession = this.A06;
        this.A09 = ECF.A0J(fbUserSession, 99846);
        this.A0i = ECF.A0J(fbUserSession, 99850);
        M4OmnipickerParam m4OmnipickerParam3 = this.A0L;
        ImmutableList immutableListA03 = m4OmnipickerParam3.A03();
        if (immutableListA03 != null) {
            this.A0l = immutableListA03;
        }
        if (m4OmnipickerParam3.A0P) {
            this.A0Y = true;
        }
        if (bundle != null) {
            this.A1A.addAll(bundle.getParcelableArrayList("picked_user_list_key"));
            this.A1Q.addAll(bundle.getParcelableArrayList("prepicked_users"));
            this.A0Z = bundle.getBoolean("is_encrypted_thread");
            this.A0G = AbstractC22352AkD.A0a(bundle, "participants_thread_key");
            this.A0R = !Platform.stringIsNullOrEmpty(bundle.getString("group_name")) ? bundle.getString("group_name") : null;
            this.A0S = Platform.stringIsNullOrEmpty(bundle.getString("search_text")) ? null : bundle.getString("search_text");
            this.A0n = bundle.getString("session_id");
            this.A03 = bundle.getInt("num_unconnected_users_selected");
            this.A02 = bundle.getInt("num_group_xac_ineligible_users_selected");
            this.A04 = bundle.getInt("num_xac_users_selected");
            this.A0N = AbstractC26480CeF.A00(bundle.getString("public_group_chat_creation_last_selected_audience_type"));
        } else {
            ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("prepicked_users");
            this.A0S = requireArguments().getString("query_text");
            this.A1Q.addAll(parcelableArrayList);
            ArrayList arrayList = this.A1A;
            arrayList.addAll(parcelableArrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                if (!userA0Z.A0A()) {
                    this.A03++;
                }
                if (userA0Z.A0C()) {
                    this.A04++;
                } else if (!C2BO.A01(userA0Z)) {
                    this.A02++;
                }
            }
            this.A0n = C18O.A0e();
        }
        String str = this.A0S;
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str);
        boolean z = !zStringIsNullOrEmpty;
        this.A0e = z;
        this.A0h = !z;
        if (zStringIsNullOrEmpty) {
            A0X(true);
        } else {
            A0O(this, str);
        }
        C1XT c1xt = (C1XT) C1C7.A04(this.A06, 65548);
        if (c1xt != null) {
            C1E6.A0E(EDM.A00(this, 57), c1xt.A03(), C26G.A01);
        } else {
            this.A01 = 25;
        }
        AbstractC272018e.A05(67335);
        C2BJ c2bjA00 = C2B3.A00(getContext(), this.A06, this.A0O);
        this.A0F = c2bjA00;
        if (!c2bjA00.A0H()) {
            C2BJ c2bj = this.A0F;
            M4OmnipickerParam m4OmnipickerParam4 = this.A0L;
            FLD fld2 = m4OmnipickerParam4.A01;
            EnumC32536FOm enumC32536FOm = EnumC32536FOm.A09;
            if (fld2 == FLD.A0F && m4OmnipickerParam4.A0X) {
                enumC32536FOm = EnumC32536FOm.A0D;
            } else if (fld2 == FLD.A06 && m4OmnipickerParam4.A0X) {
                enumC32536FOm = EnumC32536FOm.A06;
            } else if (fld2 == FLD.A0G) {
                enumC32536FOm = EnumC32536FOm.A0B;
            }
            c2bj.A0D(enumC32536FOm);
        }
        this.A0I = ((G8L) C272118f.A01(99747)).A00(this.A05, this.A0O);
        if (this.A0Y) {
            C4MP c4mp = (C4MP) AbstractC272018e.A05(711);
            FbUserSession fbUserSession2 = this.A06;
            AbstractC272018e.A0F(c4mp);
            try {
                C34971GiP c34971GiP = new C34971GiP();
                c34971GiP.A01 = C271918d.A00(99970);
                c34971GiP.A00 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                GLS gls = new GLS();
                this.A0j = gls;
                gls.A03(c34971GiP, 1, 0L);
                GLJ glj = this.A0I;
                C0Js c0Js = (C0Js) this.A1G.get();
                String str2 = this.A0L.A0C;
                String strA0e = C18O.A0e();
                M4OmnipickerParam m4OmnipickerParam5 = this.A0L;
                String str3 = m4OmnipickerParam5.A0B;
                String str4 = m4OmnipickerParam5.A0A;
                String str5 = m4OmnipickerParam5.A0D;
                String str6 = m4OmnipickerParam5.A0E;
                synchronized (glj) {
                    glj.A01 = gls;
                    glj.A00 = c0Js;
                    glj.A05 = str2;
                    glj.A04 = strA0e;
                    glj.A03 = str3;
                    glj.A02 = str4;
                    glj.A06 = str5;
                    glj.A07 = str6;
                    glj.A08 = false;
                    GLJ.A00(glj);
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        GwR.A00(this, (C40461pg) C272118f.A01(65982), 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Ev0 A1X(ImmutableList immutableList, boolean z) {
        boolean z2;
        String string;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C4GG it2 = ((C31751Eru) it.next()).A01.iterator();
            while (it2.hasNext()) {
                hashSetA0x.add(((FSz) it2.next()).A00);
            }
        }
        Iterator it3 = hashSetA0x.iterator();
        while (it3.hasNext()) {
            ECF.A0d(this.A1C).A01((C31768EsK) it3.next(), "render started");
        }
        ArrayList arrayList = this.A1A;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        Ev0 ev0A05 = C32054EyE.A05(this.A0E.A0A);
        FbUserSession fbUserSession = this.A06;
        Preconditions.checkNotNull(fbUserSession);
        ev0A05.A2Q(fbUserSession);
        ev0A05.A2Z(immutableList);
        ev0A05.A2a(immutableListCopyOf);
        ev0A05.A2e(z);
        C41321rL c41321rL = this.A18;
        FbUserSession fbUserSession2 = this.A06;
        Preconditions.checkNotNull(fbUserSession2);
        boolean zA0H = c41321rL.A0H(fbUserSession2);
        C32054EyE c32054EyE = ev0A05.A01;
        c32054EyE.A1G = zA0H;
        ev0A05.A2V(this.A16);
        c32054EyE.A0D = this.A1K;
        ev0A05.A2S(this.A14);
        ev0A05.A2U(this.A1M);
        c32054EyE.A0Q = new EEX(this, 14);
        c32054EyE.A0O = Gv5.A03(this, 67);
        boolean z3 = false;
        ev0A05.A02.set(21);
        boolean zA00 = ((C1YA) this.A1E.get()).A00();
        C32054EyE c32054EyE2 = ev0A05.A01;
        c32054EyE2.A1F = zA00;
        c32054EyE2.A0w = C18O.A1T(this.A02);
        c32054EyE2.A0x = C18O.A1T(this.A04);
        boolean z4 = false;
        if (this.A0Z && arrayList.size() >= C5QC.A00() - 1) {
            z4 = true;
        }
        ev0A05.A01.A0v = z4;
        if (this.A0Z) {
            this.A1J.get();
            z2 = C30341Nf.A00();
        }
        ev0A05.A01.A0z = z2;
        ev0A05.A2T(this.A1L);
        ev0A05.A2h(this.A0e);
        ev0A05.A01.A00 = A0b(this, immutableListCopyOf) ? this.A01 : 100;
        if (!this.A0L.A0a && !A0Z(this)) {
            z3 = true;
        }
        ev0A05.A01.A1D = z3;
        ev0A05.A2d(((C126125wc) this.A0A.get()).A00.A0T());
        ev0A05.A2i(this.A0o);
        ev0A05.A2g(!this.A0e ? false : Platform.stringIsNullOrEmpty(A06(this)));
        ev0A05.A01.A0e = this.A0R;
        ev0A05.A01.A1C = this.A0M.A09(arrayList);
        boolean zA08 = this.A0M.A08(arrayList);
        C32054EyE c32054EyE3 = ev0A05.A01;
        c32054EyE3.A1B = zA08;
        c32054EyE3.A10 = !Platform.stringIsNullOrEmpty(this.A0Q);
        c32054EyE3.A0Z = this.A0m;
        ev0A05.A2c(this.A0S);
        ev0A05.A2W(this.A1N);
        ev0A05.A2R(this.A13);
        ev0A05.A2P(this.A1B);
        c32054EyE3.A0L = this.A1O;
        c32054EyE3.A06 = this.A0F;
        ev0A05.A2f(A0Y(this));
        ev0A05.A01.A0n = this.A0n;
        ev0A05.A01.A07 = this.A0I.A01();
        Context context = this.A0E.getContext();
        if (this.A0L.A0a) {
            string = AbstractC93744aC.A0l(context.getResources(), AbstractC22360AkL.A0q(context), this.A0L.A01());
        } else if (!Platform.stringIsNullOrEmpty(this.A0Q)) {
            string = this.A0R;
            Preconditions.checkNotNull(string);
        } else {
            string = context.getResources().getString(this.A0L.A01());
        }
        ev0A05.A2b(string);
        Context context2 = this.A0E.getContext();
        String strA0l = null;
        if ((!Platform.stringIsNullOrEmpty(this.A0Q)) && !arrayList.isEmpty()) {
            strA0l = AbstractC93744aC.A0l(context2.getResources(), ECH.A0s(arrayList), 2132029497);
        }
        ev0A05.A01.A0W = strA0l;
        M4OmnipickerParam m4OmnipickerParam = this.A0L;
        int iA00 = m4OmnipickerParam.A00();
        if (m4OmnipickerParam.A06 != null && A0Z(this)) {
            iA00 = this.A0L.A06.intValue();
        }
        ev0A05.A01.A0V = ((AbstractC88894Cm) ev0A05).A02.A0C(iA00);
        ev0A05.A02.set(3);
        ev0A05.A01.A0J = this.A17;
        ev0A05.A2Y(ECF.A0v(this.A0q));
        ev0A05.A2X(this.A0O);
        boolean z5 = this.A0L.A0X;
        C32054EyE c32054EyE4 = ev0A05.A01;
        c32054EyE4.A14 = z5;
        c32054EyE4.A0Y = this.A1P;
        Iterator it4 = hashSetA0x.iterator();
        while (it4.hasNext()) {
            ECF.A0d(this.A1C).A01((C31768EsK) it4.next(), "render ended");
        }
        return ev0A05;
    }

    public C34418GQk A1Y() {
        if (!(this instanceof F2k)) {
            C34418GQk c34418GQk = this.A0k;
            if (c34418GQk != null) {
                return c34418GQk;
            }
            AbstractC272018e.A05(99210);
            C34418GQk c34418GQk2 = new C34418GQk(requireContext(), this.A06, this.A0J == FLD.A0B ? C2B8.A0O : this.A0O, C2BJ.A00(this.A0F).A04);
            this.A0k = c34418GQk2;
            return c34418GQk2;
        }
        F2k f2k = (F2k) this;
        C34418GQk c34418GQk3 = f2k.A00;
        if (c34418GQk3 != null) {
            return c34418GQk3;
        }
        AbstractC272018e.A05(99210);
        C34418GQk c34418GQk4 = new C34418GQk(f2k.requireContext(), f2k.A06, f2k.A0J == FLD.A0B ? C2B8.A0P : f2k.A0O, null);
        f2k.A00 = c34418GQk4;
        return c34418GQk4;
    }

    public void A1Z() {
        G8M g8m = (G8M) this.A1H.get();
        ImmutableList immutableList = this.A0P;
        C24750yX.A0G(immutableList, 0);
        this.A0E.A11(A1X(g8m.A00(immutableList, null, false), false).A2N());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1a(C34820Gfu c34820Gfu, GDZ gdz, ThreadSummary threadSummary) {
        boolean z;
        ThreadKey threadKey = threadSummary == null ? null : threadSummary.A0i;
        C2BJ c2bj = this.A0F;
        C4SQ c4sq = C4SQ.A06;
        ArrayList arrayList = this.A1A;
        arrayList.size();
        ImmutableList immutableListA06 = this.A0M.A06(arrayList);
        String strA00 = C2BO.A00(threadKey);
        C51b c51bA04 = this.A0M.A04(threadSummary);
        if (threadSummary != null) {
            z = threadSummary.A1s != null;
        }
        c2bj.A0C(c51bA04, c4sq, immutableListA06, threadSummary != null ? ECF.A1A(threadSummary) : null, strA00, z, ECF.A0f(this.A0D).A04(threadSummary));
        c34820Gfu.DDQ();
        C0M4 c0m4 = this.A0r;
        D8Q d8q = (D8Q) c0m4.get();
        D8Q.A01(d8q, new C22457Alx(arrayList.size(), 5, d8q));
        if (threadSummary != null && this.A0L.A0g) {
            ThreadKey threadKey2 = threadSummary.A0i;
            if (threadKey2 != null) {
                gdz.A04.A05(threadKey2, null, null, "group_create_redirect");
            }
            D8Q d8q2 = (D8Q) c0m4.get();
            FbUserSession fbUserSession = this.A06;
            C24750yX.A0G(fbUserSession, 0);
            D8Q.A01(d8q2, new C22408Al8(5, fbUserSession, d8q2));
        }
        HR1 hr1 = super.A00;
        if (hr1 != null) {
            hr1.C5y(threadSummary);
        }
    }

    public void A1b(ThreadKey threadKey, boolean z) {
        C22367AkT c22367AkTA0G;
        C41321rL c41321rL = this.A18;
        if (c41321rL.A09() && this.A05 != null) {
            Long lA02 = c41321rL.A02(this.A06);
            if (lA02 == null) {
                lA02 = ((C2KY) C1C7.A04(this.A06, 68231)).A01();
            }
            if (Objects.equal(AbstractC165617oR.A0j(threadKey), lA02) && (c22367AkTA0G = C18O.A0G()) != null) {
                c22367AkTA0G.A0F(this.A05, getParentFragmentManager(), EnumC28021Bz.A1p.toString());
                return;
            }
        }
        ((C1289265n) C28231Dh.A01(this.A05, 68269)).A05(threadKey, null, EnumC28021Bz.A1p, "M4 group-centric Omnipicker");
        D8Q d8q = (D8Q) this.A0r.get();
        FbUserSession fbUserSession = this.A06;
        Preconditions.checkNotNull(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        D8Q.A01(d8q, new C22408Al8(6, fbUserSession, d8q));
        if (z) {
            LiveData liveDataAU7 = ((E9N) this.A1I.get()).AU7(threadKey);
            liveDataAU7.observe(this, new C34559GbW(this, liveDataAU7, 7));
        } else {
            HR1 hr1 = super.A00;
            if (hr1 != null) {
                hr1.onFinish();
            }
        }
    }

    public void A1c(ThreadKey threadKey, boolean z) {
        A0F(threadKey, z);
        A1b(threadKey, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d(boolean z) {
        boolean z2;
        int iA00;
        boolean z3 = z;
        Executor executorA17 = ECH.A17();
        GDZ gdz = (GDZ) AbstractC165617oR.A0l(this, 99877);
        C51X c51x = (C51X) C272118f.A01(68224);
        ArrayList arrayList = this.A1A;
        if (A0b(this, ImmutableList.copyOf((Collection) arrayList))) {
            z2 = this.A0L.A0b ? false : true;
        }
        FOW fowA00 = AbstractC33234FmA.A00(this.A0K);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        HashSet hashSetA0m = ECJ.A0m(immutableListCopyOf, "participants", hashSetA0x, hashSetA0x);
        long jA02 = c51x.A02();
        FLD fld = this.A0K;
        if (fld == null) {
            fld = FLD.A0E;
        }
        String strName = fld.name();
        String str = fowA00.mValue;
        boolean zA0A = AbstractC29281Ij.A0A(this.A0R);
        String string = this.A0R;
        if (!zA0A) {
            string = AbstractC29281Ij.A03(string, true).toString();
        }
        CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams(null, null, null, null, null, null, null, null, null, immutableListCopyOf, strName, this.A0Q, null, string, str, this.A0T, this.A0U, this.A0V, hashSetA0m, jA02, z2, this.A0L.A0b, false, false);
        if (createCustomizableGroupParams.A0K) {
            iA00 = ECG.A00();
            AbstractC34434GRt.A00(iA00);
            AbstractC34434GRt.A01(iA00, "group_size", createCustomizableGroupParams.A05().size() + 1);
            AbstractC34434GRt.A03(iA00, "is_optimistic_group", false);
            AbstractC34434GRt.A02(iA00, "group_type", C2M9.A01.toString());
            z3 = false;
        } else {
            iA00 = -1;
        }
        FbUserSession fbUserSession = this.A06;
        Preconditions.checkNotNull(fbUserSession);
        ListenableFuture listenableFutureA01 = gdz.A01(fbUserSession, createCustomizableGroupParams, z3);
        Preconditions.checkNotNull(this.A06);
        Context context = this.A05;
        C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(context, 82473)).A01(context, 2132021135);
        c34820GfuA01.ABM();
        C34446GSu c34446GSu = (C34446GSu) this.A0C.get();
        if (C34446GSu.A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerStart(948054019, iA00);
            C273418w.A0C(c34446GSu.A02).markerPoint(948054019, iA00, "GROUP_CHAT_CREATION_START");
            C34446GSu.A04(c34446GSu, "OmnipickerGroupCentricFrag", 948054019, iA00);
        }
        C1E6.A0E(new H8U(iA00, 1, createCustomizableGroupParams, this, gdz, c34820GfuA01), listenableFutureA01, executorA17);
    }

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        this.A07 = interfaceC875145m;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        LithoView lithoView = this.A0E;
        if (lithoView != null) {
            lithoView.setImportantForAccessibility(4);
        }
        if (fragment instanceof F2k) {
            ((EVP) fragment).A00 = super.A00;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1201904489);
        this.A0E = new LithoView(this.A05, (AttributeSet) null);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(this.A05);
        AbstractC22359AkK.A19(fbFrameLayout);
        fbFrameLayout.addView(this.A0E);
        fbFrameLayout.setId(R.id._name_removed__res_0x7f0b0fca);
        C0DX.A08(-926322566, iA02);
        return fbFrameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        FragmentActivity activity;
        int iA02 = C0DX.A02(-564288350);
        A1Y();
        A1Y();
        C2B8 c2b8 = this.A0O;
        C2B8 c2b82 = C2B8.A0M;
        if (c2b8 != c2b82 || this.A1A.isEmpty()) {
            A0P(this, this.A0F.A00);
        }
        if (A0Z(this) && (activity = getActivity()) != null) {
            C0X0 c0x0BH4 = activity.BH4();
            C24750yX.A0G(c0x0BH4, 0);
            C0LP c0lp = (C0LP) c0x0BH4.A0X.remove("OmnipickerPublicGroupChatCreationScreenFragment_fragmentResult");
            if (c0lp != null) {
                c0lp.A00.removeObserver(c0lp.A01);
            }
        }
        AbstractC22356AkH.A1W(((Ffg) this.A0i.get()).A07);
        if (this.A0F.A0H() && this.A0O != c2b82) {
            C2BJ c2bj = this.A0F;
            C4SQ c4sq = C4SQ.A02;
            ImmutableList immutableListA06 = this.A0M.A06(this.A1A);
            ThreadSummary threadSummary = this.A0H;
            c2bj.A0C(null, c4sq, immutableListA06, threadSummary != null ? ECF.A1A(threadSummary) : null, null, false, false);
        }
        this.A0E.removeCallbacks(this.A19);
        super.onDestroy();
        C0DX.A08(-2027112945, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        GLS gls;
        int iA00 = ECL.A00(this, -1397205746);
        super.onPause();
        this.A0E.setImportantForAccessibility(4);
        if (this.A0Y && (gls = this.A0j) != null) {
            gls.A05(Long.valueOf(C18P.A0E(this.A1G)));
        }
        C0DX.A08(-1087018371, iA00);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        GLS gls;
        int iA02 = C0DX.A02(949626420);
        super.onResume();
        LithoView lithoView = this.A0E;
        if (lithoView != null) {
            lithoView.setImportantForAccessibility(1);
        }
        if (this.A0Y && (gls = this.A0j) != null) {
            gls.A02();
        }
        C0DX.A08(-50531434, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("picked_user_list_key", this.A1A);
        bundle.putParcelableArrayList("prepicked_users", this.A1Q);
        bundle.putBoolean("is_encrypted_thread", this.A0Z);
        bundle.putParcelable("participants_thread_key", this.A0G);
        bundle.putInt("num_unconnected_users_selected", this.A03);
        bundle.putInt("num_group_xac_ineligible_users_selected", this.A02);
        bundle.putInt("num_xac_users_selected", this.A04);
        bundle.putString("session_id", this.A0n);
        String str = this.A0R;
        if (!Platform.stringIsNullOrEmpty(str)) {
            bundle.putString("group_name", str);
        }
        String strA06 = A06(this);
        if (!Platform.stringIsNullOrEmpty(strA06)) {
            bundle.putString("search_text", strA06);
        }
        EnumC25946CKs enumC25946CKs = this.A0N;
        if (enumC25946CKs != null) {
            bundle.putString("public_group_chat_creation_last_selected_audience_type", enumC25946CKs.strVal);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        GLS gls;
        int iA02 = C0DX.A02(99561127);
        super.onStart();
        this.A0I.A03(true);
        if (this.A0Y && (gls = this.A0j) != null) {
            gls.A02();
        }
        C0DX.A08(-2081303241, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        GLS gls;
        int iA02 = C0DX.A02(-1057731084);
        this.A0E.A0m();
        super.onStop();
        this.A0I.A03(false);
        if (this.A0Y && (gls = this.A0j) != null) {
            gls.A05(Long.valueOf(C18P.A0E(this.A1G)));
        }
        C0DX.A08(147301296, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        super.onViewCreated(view, bundle);
        ((Ffg) this.A0i.get()).A00(new C35612Gvn(this));
        A1Y().A01(this.A06, this.A15);
        A1Y().A04(A05(this));
        A1Y().A03(ImmutableList.m410of(), this.A0S);
        A07();
        ((C34665GdJ) this.A10.get()).A02 = new EXl(this, 8);
        A08();
        if (((C34421dv) this.A0y.get()).A02()) {
            C34446GSu c34446GSu = (C34446GSu) C1C7.A04(this.A06, 99213);
            C32852FdP c32852FdP = (C32852FdP) C1C7.A04(this.A06, 99077);
            c34446GSu.A09(A04()._loggingName);
            c32852FdP.A00(new C36154HGs(c34446GSu, this, 0));
        }
        if (!A0Z(this) || (activity = getActivity()) == null) {
            return;
        }
        C0X0 c0x0BH4 = activity.BH4();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        C33858Fx4 c33858Fx4 = new C33858Fx4(this);
        C24750yX.A0G(c0x0BH4, 0);
        c0x0BH4.A1M(new C34550GbN(c33858Fx4, 5), viewLifecycleOwner, "OmnipickerPublicGroupChatCreationScreenFragment_fragmentResult");
    }
}

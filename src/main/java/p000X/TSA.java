package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TSA {
    public Context A00;
    public LifecycleOwner A01;
    public LiveData A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public PollingInputParams A07;
    public C56483S9v A08;
    public Capabilities A09;
    public ImmutableList A0A;
    public String A0B;
    public List A0C;
    public List A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public static final void A00(TSA tsa) {
        String str;
        C56483S9v c56483S9v = tsa.A08;
        if (c56483S9v == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = c56483S9v.getContext();
        if (context != null) {
            Fe7 fe7 = c56483S9v.A04;
            if (fe7 == null) {
                str = "dialogUtil";
            } else {
                if (c56483S9v.A00 != null) {
                    fe7.A00(context, c56483S9v.A09, c56483S9v.getString(2132030609), c56483S9v.getString(2132030610));
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A01(TSA tsa) {
        E9N e9n = (E9N) C272118f.A01(65894);
        PollingInputParams pollingInputParams = tsa.A07;
        if (pollingInputParams == null) {
            C24750yX.A0O("pollingInputParams");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = pollingInputParams.A01;
        C24750yX.A0C(threadKey);
        LiveData liveDataAU7 = e9n.AU7(threadKey);
        LifecycleOwner lifecycleOwner = tsa.A01;
        if (lifecycleOwner == null) {
            throw AnonymousClass001.A0O();
        }
        liveDataAU7.observe(lifecycleOwner, new HUD(new C22404Al4(tsa, 1), 21));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(TSA tsa, List list) {
        PollingPublishedOption pollingPublishedOption;
        List list2 = tsa.A0D;
        list2.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PollDetails pollDetails = (PollDetails) it.next();
            if (pollDetails.A03 != 0) {
                long j = pollDetails.A02;
                if (j != 0) {
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    String strValueOf = String.valueOf(j);
                    C2N6.A07(strValueOf, "optionId");
                    String str = pollDetails.A08;
                    C2N6.A07(str, "optionText");
                    String strValueOf2 = String.valueOf(pollDetails.A07);
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) pollDetails.A04);
                    C2N6.A07(immutableListCopyOf, "voterIds");
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) pollDetails.A06);
                    C2N6.A07(immutableListCopyOf2, "voterUri");
                    boolean z = pollDetails.A0B;
                    pollingPublishedOption = new PollingPublishedOption(immutableListCopyOf, immutableListCopyOf2, strValueOf2, strValueOf, str, pollDetails.A01, z, z);
                } else {
                    pollingPublishedOption = null;
                }
            }
            list2.add(pollingPublishedOption);
        }
        tsa.A0G = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[EDGE_INSN: B:99:0x0047->B:19:0x0047 BREAK  A[LOOP:3: B:26:0x0064->B:101:?]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03() {
        String str;
        Boolean boolValueOf;
        LithoView lithoView;
        String str2;
        C56483S9v c56483S9v = this.A08;
        if (c56483S9v == null || (str = this.A0B) == null || !this.A0G) {
            return false;
        }
        ImmutableList immutableListA0d = C18N.A0d(this.A0D);
        ImmutableList immutableListA0d2 = C18N.A0d(this.A0C);
        ImmutableList immutableList = this.A0A;
        PollingInputParams pollingInputParams = this.A07;
        if (pollingInputParams == null) {
            str2 = "pollingInputParams";
        } else {
            boolean z = pollingInputParams.A06;
            List<PollingPublishedOption> list = this.A0D;
            if ((list instanceof Collection) && list.isEmpty()) {
                if (AbstractC1072852c.A00(AbstractC57797SvJ.A00, this.A0C).isEmpty()) {
                }
                boolean z2 = this.A0F;
                boolean z3 = this.A0H;
                C24750yX.A0G(str, 0);
                C24750yX.A0G(immutableList, 3);
                lithoView = c56483S9v.A01;
                if (lithoView != null) {
                }
            } else {
                for (PollingPublishedOption pollingPublishedOption : list) {
                    Boolean boolValueOf2 = null;
                    if (pollingPublishedOption != null) {
                        boolValueOf = Boolean.valueOf(pollingPublishedOption.A07);
                        boolValueOf2 = Boolean.valueOf(pollingPublishedOption.A06);
                    } else {
                        boolValueOf = null;
                    }
                    if (!C24750yX.areEqual(boolValueOf, boolValueOf2)) {
                        break;
                    }
                }
                boolean z4 = AbstractC1072852c.A00(AbstractC57797SvJ.A00, this.A0C).isEmpty() ? false : true;
                boolean z22 = this.A0F;
                boolean z32 = this.A0H;
                C24750yX.A0G(str, 0);
                C24750yX.A0G(immutableList, 3);
                lithoView = c56483S9v.A01;
                if (lithoView != null) {
                    return true;
                }
                C57198SiY c57198SiY = c56483S9v.A07;
                if (c57198SiY != null) {
                    boolean z5 = true;
                    boolean zA1U = AbstractC93754aD.A1U(AbstractC165637oT.A04(c56483S9v), 2);
                    if (z22 && C18P.A1O()) {
                        if (c56483S9v.A00 == null) {
                            str2 = "fbUserSession";
                        } else if (!C18N.A1X(C1CO.A08(), 2342163120979460107L)) {
                        }
                    } else if (!z32) {
                        z5 = false;
                    }
                    MigColorScheme migColorScheme = c56483S9v.A08;
                    if (migColorScheme == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C26u c26uA00 = C26D.A00(c57198SiY.A01);
                    boolean z6 = !zA1U;
                    FbUserSession fbUserSession = c57198SiY.A00;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C24750yX.A0F(builder);
                    C58U c58u = new C58U();
                    c58u.A01 = str;
                    c58u.A00 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c58u);
                    boolean z7 = false;
                    if (!(immutableListA0d instanceof Collection) || !immutableListA0d.isEmpty()) {
                        Iterator<E> it = immutableListA0d.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            PollingPublishedOption pollingPublishedOption2 = (PollingPublishedOption) it.next();
                            if (pollingPublishedOption2 != null && pollingPublishedOption2.A07) {
                                z7 = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        CharSequence text = c57198SiY.A01.A0C.getResources().getText(2132030616);
                        C24750yX.A0C(text);
                        C1085458a c1085458a = new C1085458a();
                        c1085458a.A01 = text;
                        c1085458a.A00 = migColorScheme;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c1085458a);
                    }
                    int size = immutableListA0d.size();
                    for (int i = 0; i < size; i++) {
                        PollingPublishedOption pollingPublishedOption3 = (PollingPublishedOption) immutableListA0d.get(i);
                        if (pollingPublishedOption3 != null) {
                            if (!z7) {
                                boolean z8 = z;
                                E80 e80 = c57198SiY.A05;
                                C58345TAt c58345TAt = c57198SiY.A06;
                                AbstractC22360AkL.A1P(e80, c58345TAt);
                                C58W c58w = new C58W();
                                c58w.A00 = i;
                                c58w.A05 = z8;
                                c58w.A06 = z5;
                                c58w.A04 = migColorScheme;
                                c58w.A01 = e80;
                                c58w.A03 = c58345TAt;
                                c58w.A02 = pollingPublishedOption3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) c58w);
                            }
                        }
                    }
                    if (!z5) {
                        int size2 = immutableListA0d2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            PollingDraftOption pollingDraftOption = (PollingDraftOption) immutableListA0d2.get(i2);
                            EAY eay = c57198SiY.A03;
                            E80 e802 = c57198SiY.A04;
                            boolean zA1P = AnonymousClass001.A1P(i2, immutableListA0d2.size() - 1);
                            AbstractC22361AkM.A0y(2, pollingDraftOption, eay, e802);
                            C58Y c58y = new C58Y();
                            c58y.A00 = i2;
                            c58y.A04 = migColorScheme;
                            c58y.A01 = eay;
                            c58y.A02 = e802;
                            c58y.A05 = zA1P;
                            c58y.A03 = pollingDraftOption;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) c58y);
                        }
                    }
                    if (z6) {
                        String strA0P = c57198SiY.A01.A0P(2132030622);
                        S2B s2b = c57198SiY.A07;
                        C24750yX.A0G(s2b, 4);
                        C1085758e c1085758e = new C1085758e();
                        c1085758e.A02 = strA0P;
                        c1085758e.A03 = z4;
                        c1085758e.A01 = migColorScheme;
                        c1085758e.A00 = s2b;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c1085758e);
                    }
                    C31881Euy c31881EuyA05 = C32014Exa.A05(c57198SiY.A01);
                    c31881EuyA05.A2R(fbUserSession);
                    c31881EuyA05.A2S(builder.build());
                    c31881EuyA05.A01.A04 = c57198SiY.A02;
                    c31881EuyA05.A0K();
                    c26uA00.A2O(c31881EuyA05);
                    if (zA1U) {
                        IHP ihpA05 = C38655ITw.A05(c57198SiY.A01);
                        ihpA05.A01.A00 = fbUserSession;
                        ihpA05.A02.set(0);
                        String strA0P2 = c57198SiY.A01.A0P(2132030622);
                        C38655ITw c38655ITw = ihpA05.A01;
                        c38655ITw.A03 = strA0P2;
                        ihpA05.A02.set(1);
                        c38655ITw.A04 = z4;
                        c38655ITw.A01 = c57198SiY.A07;
                        c38655ITw.A02 = migColorScheme;
                        c26uA00.A2O(ihpA05);
                    }
                    lithoView.A11(c26uA00.A00);
                    return true;
                }
                str2 = "viewCreator";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
